from fastapi import FastAPI
from fastapi.middleware.cors import CORSMiddleware
from pydantic import BaseModel
import base64
from io import BytesIO
from PIL import Image

try:
    from backend.advisory_engine import get_advice
    from backend.crop_disease_model import detect_disease
    from backend.market_data_api import get_crop_prices
    from backend.translation_service import translate_text
except ImportError:
    from advisory_engine import get_advice
    from crop_disease_model import detect_disease
    from market_data_api import get_crop_prices
    from translation_service import translate_text

app = FastAPI(title="KrishiSahay API", version="1.0.0")

app.add_middleware(
    CORSMiddleware,
    allow_origins=["*"],
    allow_methods=["*"],
    allow_headers=["*"],
)

class ChatRequest(BaseModel):
    question: str
    language: str = "en"

class ImageRequest(BaseModel):
    image_base64: str

@app.post("/chat")
async def chat(request: ChatRequest):
    answer = await get_advice(request.question)
    if request.language != "en":
        answer = translate_text(answer, target_lang=request.language)
    return {"answer": answer}

@app.post("/detect-disease")
async def detect_disease_endpoint(request: ImageRequest):
    image_bytes = base64.b64decode(request.image_base64)
    image = Image.open(BytesIO(image_bytes))
    result = detect_disease(image)
    return result

@app.get("/")
async def root():
    return {"message": "KrishiSahay API is running", "docs": "/docs"}

@app.get("/crop-prices")
async def crop_prices():
    return get_crop_prices()

@app.get("/health")
async def health_check():
    return {"status": "healthy", "version": "1.0.0"}

@app.get("/labour")
async def labour_list():
    return [
        {"name": "Raju Yadav", "phone": "9876543210", "specialization": "Harvesting", "dailyWage": 450},
        {"name": "Meena Devi", "phone": "9123456780", "specialization": "Planting", "dailyWage": 380},
        {"name": "Suresh Kumar", "phone": "9988776655", "specialization": "Ploughing", "dailyWage": 500},
    ]
