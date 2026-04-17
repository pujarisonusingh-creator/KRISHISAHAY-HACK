try:
    from googletrans import Translator
    translator = Translator()
    TRANSLATION_AVAILABLE = True
except ImportError:
    TRANSLATION_AVAILABLE = False

def translate_text(text: str, target_lang: str) -> str:
    if not TRANSLATION_AVAILABLE:
        return text
    try:
        result = translator.translate(text, src='en', dest=target_lang)
        return result.text
    except Exception:
        return text
