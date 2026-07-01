const advisoryForm = document.getElementById('advisoryForm');
const resultBlock = document.getElementById('resultBlock');
const cropResult = document.getElementById('cropResult');
const yieldResult = document.getElementById('yieldResult');
const progressBar = document.getElementById('progressBar');
const toastContainer = document.getElementById('toastContainer');
const searchInput = document.getElementById('searchInput');
const historyTableBody = document.getElementById('historyTableBody');

if (advisoryForm) {
    advisoryForm.addEventListener('submit', async (event) => {
        event.preventDefault();
        const request = {
            farmerName: document.getElementById('farmerName').value,
            soilType: document.getElementById('soilType').value,
            season: document.getElementById('season').value,
            budget: document.getElementById('budget').value,
        };
        try {
            const response = await fetch('/api/recommend', {
                method: 'POST',
                headers: {'Content-Type': 'application/json'},
                body: JSON.stringify(request)
            });
            if (!response.ok) {
                const message = await response.text();
                throw new Error(message);
            }
            const data = await response.json();
            cropResult.textContent = data.crop;
            yieldResult.textContent = data.yieldPrediction;
            const width = data.yieldPrediction === 'HIGH' ? 85 : data.yieldPrediction === 'MEDIUM' ? 60 : 35;
            progressBar.style.width = `${width}%`;
            progressBar.textContent = data.yieldPrediction;
            resultBlock.classList.remove('d-none');
            showToast('Recommendation saved successfully', 'success');
        } catch (error) {
            showToast(error.message, 'danger');
        }
    });
}

if (searchInput) {
    searchInput.addEventListener('input', filterHistory);
    loadHistory();
}

async function loadHistory() {
    try {
        const response = await fetch('/api/history');
        const records = await response.json();
        renderHistory(records);
    } catch (error) {
        console.error('History load failed', error);
    }
}

function renderHistory(records) {
    if (!historyTableBody) return;
    historyTableBody.innerHTML = '';
    records.forEach(record => {
        const row = document.createElement('tr');
        row.innerHTML = `
            <td>${record.farmerName}</td>
            <td>${record.soilType}</td>
            <td>${record.season}</td>
            <td>${record.budget}</td>
            <td>${record.crop}</td>
            <td>${record.yieldPrediction}</td>
            <td><button class="btn btn-sm btn-danger" onclick="deleteRecord(${record.id})">Delete</button></td>
        `;
        historyTableBody.appendChild(row);
    });
}

async function deleteRecord(id) {
    if (!confirm('Delete this recommendation?')) return;
    try {
        await fetch(`/api/delete/${id}`, {method: 'DELETE'});
        showToast('Record deleted', 'warning');
        loadHistory();
    } catch (error) {
        showToast('Delete failed', 'danger');
    }
}

function filterHistory() {
    const query = searchInput.value.toLowerCase();
    const rows = historyTableBody.querySelectorAll('tr');
    rows.forEach(row => {
        const text = row.textContent.toLowerCase();
        row.style.display = text.includes(query) ? '' : 'none';
    });
}

function showToast(message, type) {
    if (!toastContainer) return;
    const toastId = `toast-${Date.now()}`;
    toastContainer.innerHTML = `
        <div id="${toastId}" class="toast align-items-center text-bg-${type} border-0 show" role="alert">
            <div class="d-flex">
                <div class="toast-body">${message}</div>
                <button type="button" class="btn-close btn-close-white me-2 m-auto" onclick="document.getElementById('${toastId}').remove()"></button>
            </div>
        </div>
    ` + toastContainer.innerHTML;
    setTimeout(() => {
        const toast = document.getElementById(toastId);
        if (toast) toast.remove();
    }, 4500);
}
