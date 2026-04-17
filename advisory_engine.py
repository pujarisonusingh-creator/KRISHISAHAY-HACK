import os
import google.generativeai as genai
import faiss
import numpy as np
from sentence_transformers import SentenceTransformer

genai.configure(api_key=os.getenv("GEMINI_API_KEY", "YOUR_GEMINI_KEY_HERE"))
encoder = SentenceTransformer('all-MiniLM-L6-v2')
KNOWLEDGE_BASE = [
    "Rice needs 1200-1500 mm of water during growing season.",
    "Wheat should be sown in November-December in India.",
    "For better soil health, rotate between legumes and cereals.",
    "NPK fertilizer ratio 4:2:1 works well for most vegetables.",
    "Drip irrigation saves 40-60% water compared to flood irrigation.",
    "Use neem oil spray to control aphids without chemicals.",
    "Tomato blight can be treated with copper-based fungicide.",
    "Soil pH between 6.0-7.0 is ideal for most crops.",
]

def build_faiss_index():
    embeddings = encoder.encode(KNOWLEDGE_BASE)
    dimension = embeddings.shape[1]
    index = faiss.IndexFlatL2(dimension)
    index.add(np.array(embeddings, dtype=np.float32))
    return index

faiss_index = build_faiss_index()

def retrieve_relevant_knowledge(question: str, top_k: int = 3) -> str:
    query_vector = encoder.encode([question])
    distances, indices = faiss_index.search(np.array(query_vector, dtype=np.float32), top_k)
    relevant = [KNOWLEDGE_BASE[i] for i in indices[0] if i < len(KNOWLEDGE_BASE)]
    return "\n".join(relevant)

async def get_advice(question: str) -> str:
    context = retrieve_relevant_knowledge(question)
    prompt = f"""You are KrishiSahay, an expert agricultural assistant for Indian farmers.
Use the following knowledge to help answer the farmer's question.
Give a clear, practical, and beginner-friendly answer in 3-5 sentences.

Knowledge context:
{context}

Farmer's question: {question}

Answer:"""
    try:
        model = genai.GenerativeModel("gemini-pro")
        response = model.generate_content(prompt)
        return response.text
    except Exception:
        return f"Based on our knowledge: {context}"
