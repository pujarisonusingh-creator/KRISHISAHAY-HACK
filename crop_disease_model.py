from PIL import Image
import numpy as np

DISEASE_CLASSES = [
    "Healthy",
    "Leaf Blight",
    "Powdery Mildew",
    "Rust",
    "Mosaic Virus",
]

TREATMENT_MAP = {
    "Healthy": {
        "treatment": "No disease detected. Keep monitoring.",
        "fertilizer": "Use balanced NPK 10-10-10 monthly.",
        "irrigation": "Maintain regular schedule, 2-3 times per week."
    },
    "Leaf Blight": {
        "treatment": "Remove infected leaves. Apply copper fungicide spray.",
        "fertilizer": "Reduce nitrogen, increase potassium.",
        "irrigation": "Water at base only. Avoid wetting leaves."
    },
    "Powdery Mildew": {
        "treatment": "Spray sulfur-based fungicide every 7 days.",
        "fertilizer": "Avoid excess nitrogen fertilizer.",
        "irrigation": "Improve air circulation. Reduce humidity."
    },
}

def preprocess_image(image: Image.Image) -> np.ndarray:
    image = image.resize((224, 224))
    img_array = np.array(image) / 255.0
    return np.expand_dims(img_array, axis=0)

def detect_disease(image: Image.Image) -> dict:
    disease_name = "Leaf Blight"
    info = TREATMENT_MAP.get(disease_name, TREATMENT_MAP["Healthy"])
    return {
        "disease": disease_name,
        "treatment": info["treatment"],
        "fertilizer": info["fertilizer"],
        "irrigation": info["irrigation"],
    }
