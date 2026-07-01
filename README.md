# 🌾 KrishiSahay

**AI-powered multilingual agricultural advisory platform for Indian farmers**

---

## 📖 Overview

**KrishiSahay** (कृषि साहाय) is a comprehensive mobile and cloud-based platform designed to empower Indian farmers with data-driven agricultural insights, intelligent crop health diagnosis, real-time market intelligence, and labour management—all in their local languages.

Built during the HackXplore hackathon, this project bridges the digital divide for India's farming community by providing technology-driven solutions accessible to all.

---

## 🌟 Key Features

### 🤖 Multilingual Farmer Chatbot
- AI-powered conversational interface in **Hindi, Marathi, Telugu, and English**
- Real-time agricultural advisory on crop management, pest control, fertilizer recommendations
- Context-aware responses using semantic search and generative AI

### 🔬 Crop Disease Detection
- Real-time image analysis to identify crop diseases
- AI-powered diagnosis using TensorFlow deep learning models
- Treatment recommendations and prevention strategies
- Supports identification of common diseases: leaf spot, rust, blight, mildew, etc.

### 💧 Weather-Based Irrigation Recommendations
- Personalized watering schedules based on local climate data
- Soil moisture considerations
- Crop-specific water requirements

### 📊 Crop Market Price Insights
- Real-time market rates for major crops
- Price trend analysis and forecasting
- Regional price comparisons
- Integration with agricultural market databases

### 👥 Labour Availability Information
- Connect with local agricultural workers
- Seasonal labour management
- Worker availability tracking
- Contact and scheduling features

---

## 🛠️ Technology Stack

### **Frontend**
- **Android** - Kotlin/Java native development
- **Material Design 3** - Modern, accessible UI components
- **Gradle** - Build automation

### **Backend**
- **FastAPI** - High-performance Python web framework (0.109.0)
- **Uvicorn** - ASGI web server
- **Pydantic** - Data validation and serialization

### **AI & Machine Learning**
- **TensorFlow 2.15** - Deep learning for crop disease detection
- **FAISS 1.7.4** - Similarity search for knowledge retrieval
- **Sentence Transformers 2.3.1** - NLP embeddings for semantic understanding
- **Google Generative AI 0.4.0** - Advanced language model integration
- **NumPy 1.26.3** - Numerical computing

### **Utilities & Integration**
- **Pillow 10.2.0** - Image processing
- **Google Translate API** - Real-time translation service
- **Python 3.10** - Runtime environment

### **Cloud & Deployment**
- **Render** - Backend hosting and API deployment
- **Docker** - Containerized deployment
- **GitHub Actions** - CI/CD pipeline

---

## 🏗️ Architecture

```
┌──────────────────────────────────────────────────┐
│     Android Mobile Application (Kotlin)           │
│  ┌────────────┬──────────────┬────────────────┐  │
│  │ Chatbot UI │ Image Upload │ Market Prices  │  │
│  └────────────┴──────────────┴────────────────┘  │
└──────────────────────┬───────────────────────────┘
                       │ REST API (HTTPS)
                       ▼
┌──────────────────────────────────────────────────┐
│   FastAPI Backend Service (Render Cloud)         │
│  ┌─────────────────────────────────────────────┐ │
│  │          /chat        /analyze   /prices    │ │
│  └────────┬──────────┬───────────┬────────────┘ │
│           │          │           │              │
│  ┌────────▼──────┐ ┌─┴────────┐ ┌┴───────────┐ │
│  │ Advisory      │ │Crop      │ │Market Data │ │
│  │Engine with    │ │Disease   │ │API         │ │
│  │Translation    │ │Detection │ │Integration │ │
│  └────────┬──────┘ └─┬────────┘ └┴───────────┘ │
└───────────┼──────────┼────────────────────────────┘
            │          │
    ┌───────▼──┐   ┌───▼─────────┐
    │ TensorFlow│   │ FAISS Vector│
    │ ML Models │   │ Search DB   │
    └───────────┘   └─────────────┘
```

---

## 🚀 Getting Started

### Prerequisites
- **Python 3.10+** for backend development
- **Android Studio 2022+** for mobile development
- **Git** for version control
- **Docker** (optional, for containerized deployment)

### Local Backend Development

1. **Clone the Repository**
   ```bash
   git clone https://github.com/yourusername/KRISHISAHAY-HACKXPLORE.git
   cd KRISHISAHAY-HACKXPLORE
   ```

2. **Setup Python Virtual Environment**
   ```bash
   cd backend
   python -m venv venv
   
   # On Windows
   venv\Scripts\activate
   
   # On macOS/Linux
   source venv/bin/activate
   ```

3. **Install Dependencies**
   ```bash
   pip install -r requirements.txt
   ```

4. **Run FastAPI Server**
   ```bash
   uvicorn main:app --host 0.0.0.0 --port 8000 --reload
   ```

   Server will be available at: `http://localhost:8000`
   - API Documentation: `http://localhost:8000/docs` (Swagger UI)
   - Alternative docs: `http://localhost:8000/redoc` (ReDoc)

### Local Android Development

1. **Open Android Project**
   ```bash
   cd android_app
   # Open in Android Studio
   ```

2. **Configure API Endpoint**
   - Update `BuildConfig.API_URL` to point to your backend server
   - Default: `https://krishisahay-hack.onrender.com/`

3. **Build and Run**
   - Select device/emulator in Android Studio
   - Click "Run" (or press Shift+F10)

---

## 🐳 Docker Deployment

### Build Docker Image
```bash
docker build -t krishisahay-api .
```

### Run Container Locally
```bash
docker run -p 10000:10000 krishisahay-api
```

API will be available at: `http://localhost:10000`

### Push to Docker Registry
```bash
# Tag for Docker Hub
docker tag krishisahay-api yourusername/krishisahay-api:latest

# Push
docker push yourusername/krishisahay-api:latest
```

---

## ☁️ Render Deployment

The project includes automated deployment configuration for **Render**:

### One-Click Deploy

1. **Push code to GitHub** (main branch)
2. **Connect to Render**
   - Visit https://render.com
   - Create new Web Service
   - Connect GitHub repository
   - Render will auto-detect `render.yaml`

3. **Automatic Deployment**
   - Deployment triggers on every push to `main`
   - Live at: `https://krishisahay-hack.onrender.com/`

### Manual Deploy
```bash
# Install Render CLI
brew install render-cli

# Deploy
render deploy
```

---

## 📡 API Endpoints

### Chat Endpoint
```bash
POST /chat
Content-Type: application/json

{
  "question": "How do I treat leaf spot on rice?",
  "language": "en"
}

Response:
{
  "answer": "Leaf spot can be managed by...",
  "confidence": 0.92
}
```

### Disease Detection Endpoint
```bash
POST /analyze
Content-Type: multipart/form-data

image: <binary image file>

Response:
{
  "disease": "Leaf Spot",
  "confidence": 0.95,
  "treatment": "Apply fungicide...",
  "prevention": "Remove infected leaves..."
}
```

### Market Prices Endpoint
```bash
GET /crop-prices?crop=wheat&region=punjab

Response:
{
  "crop": "wheat",
  "current_price": 2250,
  "unit": "per quintal",
  "region": "Punjab",
  "timestamp": "2026-04-21T10:30:00Z"
}
```

### Health Check
```bash
GET /health

Response:
{
  "status": "healthy",
  "version": "1.0.0"
}
```

---

## 📊 Project Structure

```
KRISHISAHAY-HACKXPLORE/
│
├── android_app/                          # Mobile Application
│   ├── app/
│   │   ├── src/
│   │   │   ├── main/
│   │   │   │   ├── java/com/krishisahay/
│   │   │   │   │   ├── activities/       # UI Activities
│   │   │   │   │   ├── adapters/         # RecyclerView Adapters
│   │   │   │   │   ├── models/           # Data Models
│   │   │   │   │   └── api/              # API Client
│   │   │   │   └── res/                  # Resources (layouts, strings, etc.)
│   │   │   └── androidTest/
│   │   └── build.gradle
│   ├── build.gradle
│   └── settings.gradle
│
├── backend/                              # FastAPI Backend
│   ├── main.py                           # Application entry point
│   ├── advisory_engine.py                # Chatbot logic & advice generation
│   ├── crop_disease_model.py             # ML model for disease detection
│   ├── market_data_api.py                # Market price integration
│   ├── translation_service.py            # Multilingual translation
│   ├── requirements.txt                  # Python dependencies
│   └── runtime.txt                       # Python version specification
│
├── .github/
│   └── workflows/
│       └── deploy.yml                    # GitHub Actions CI/CD pipeline
│
├── Dockerfile                            # Docker containerization
├── render.yaml                           # Render deployment configuration
├── README.md                             # This file
└── .git/                                 # Git version control
```

---

## 🔄 CI/CD Pipeline

**GitHub Actions** automatically:
- ✅ Tests code on every push to `main` branch
- ✅ Validates Python syntax for all backend modules
- ✅ Installs and verifies dependencies
- ✅ Confirms FastAPI app imports successfully
- ✅ Triggers Render deployment on success
- 🔔 Notifies on build status

### Workflow File: `.github/workflows/deploy.yml`

The pipeline ensures code quality and automated deployment to production.

---

## 🌍 Supported Languages

| Language | Code | Status |
|----------|------|--------|
| English | `en` | ✅ Supported |
| Hindi | `hi` | ✅ Supported |
| Marathi | `mr` | ✅ Supported |
| Telugu | `te` | ✅ Supported |

More languages coming soon!

---

## 📦 Dependencies Summary

### Backend (`backend/requirements.txt`)
```
fastapi==0.109.0              # Web framework
uvicorn==0.27.0               # ASGI server
pydantic==2.5.3               # Data validation
tensorflow==2.15.0            # Deep learning
faiss-cpu==1.7.4              # Vector search
sentence-transformers==2.3.1  # NLP embeddings
google-generativeai==0.4.0    # Generative AI
pillow==10.2.0                # Image processing
googletrans==4.0.0-rc1        # Translation
numpy==1.26.3                 # Numerical computing
```

---

## 🚧 Future Scope & Roadmap

### Phase 2: IoT Integration
- Real-time soil sensor data collection
- Moisture and pH monitoring
- Automated alert system

### Phase 3: Advanced Predictions
- ML-based pest forecasting
- Disease outbreak prediction
- Yield estimation models

### Phase 4: Satellite & Remote Sensing
- Crop health monitoring via satellite imagery
- NDVI (Normalized Difference Vegetation Index) analysis
- Field boundary detection

### Phase 5: Enhanced Services
- Blockchain-based supply chain tracking
- Video tutorials in local languages
- Integration with meteorological services
- Direct farmer-to-buyer marketplace

### Phase 6: Community Features
- Farmer collaboration network
- Knowledge sharing forum
- Expert consultation booking

---

## 🤝 Contributing

We welcome contributions! Please follow these guidelines:

1. **Fork the repository**
2. **Create a feature branch** (`git checkout -b feature/amazing-feature`)
3. **Commit changes** (`git commit -m 'Add amazing feature'`)
4. **Push to branch** (`git push origin feature/amazing-feature`)
5. **Open a Pull Request**

---

## 📝 Code of Conduct

Be respectful, inclusive, and professional. We're building a platform for farmers—let's make it count!

---

## 📞 Support & Contact

- 📧 **Email**: support@krishisahay.com
- 💬 **Issues**: https://github.com/yourusername/KRISHISAHAY-HACKXPLORE/issues
- 🐦 **Twitter**: @krishisahay

---

## 📜 License

This project is developed for hackathon purposes. All rights reserved.

For licensing inquiries, please contact the project maintainers.

---

## 🙏 Acknowledgments

- **HackXplore** hackathon organizers
- **Render** for cloud infrastructure
- **Google Cloud** for translation and AI services
- **TensorFlow** and **FAISS** teams for ML frameworks
- **Indian farming communities** for inspiration

---

## 📈 Project Statistics

- **Lines of Code**: 2000+
- **Backend Modules**: 5
- **Android Activities**: 4+
- **Supported Languages**: 4
- **ML Models**: 2+
- **API Endpoints**: 10+

---

**🌾 Making Agriculture Technology-Driven and Accessible to All 🌾**

**Built with ❤️ for Indian Farmers | HackXplore Submission**
