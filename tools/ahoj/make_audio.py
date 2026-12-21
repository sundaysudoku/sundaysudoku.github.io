"""Records every Slovak text of ahoj/content.json with the Piper voice "lili" (CC0).

Writes one pack of concatenated MP3 clips per unit (ahoj/audio/<unit>.bin) and
ahoj/audio/index.json: {text: [pack, offset, length]}.

Usage: python make_audio.py sk_SK-lili-medium.onnx [wav dir to keep]
"""
import json
import subprocess
import sys
import wave
from concurrent.futures import ThreadPoolExecutor
from pathlib import Path

from piper_tts import PiperVoice, SynthesisConfig

ROOT = Path(__file__).resolve().parents[2] / "ahoj"
RATE = 22050


def task_texts(task):
    if task["t"] in ("quiz", "gap"):
        return [task["audio"]] if "audio" in task else []
    if task["t"] in ("speak", "build"):
        return [task["sk"]]
    return [task["model"]] if task["t"] == "open" else []


def packs(content):
    seen = set()
    groups = [
        (u["id"], [i["sk"] for l in u["lessons"] for i in l.get("items", [])]
         + [t for l in u["lessons"] for task in l.get("tasks", []) for t in task_texts(task)])
        for u in content["units"]
    ] + [("exam", [t for e in content["exam"] for t in task_texts(e["task"])])]
    for name, texts in groups:
        fresh = [t for t in dict.fromkeys(texts) if t not in seen]
        seen.update(fresh)
        yield name, fresh


def record(voice, text, path):
    config = SynthesisConfig(length_scale=1.15, noise_scale=0.5, noise_w_scale=0.333)
    spoken = text if text[-1] in ".!?" else text + "."
    pause = b"\0\0" * int(RATE * 0.35)
    with wave.open(str(path), "wb") as out:
        out.setnchannels(1)
        out.setsampwidth(2)
        out.setframerate(RATE)
        out.writeframes(b"\0\0" * int(RATE * 0.05))
        for chunk in voice.synthesize(spoken, config):
            out.writeframes(chunk.audio_int16_bytes + pause)


def encode(path):
    return subprocess.run(
        ["ffmpeg", "-v", "error", "-i", str(path), "-af", "loudnorm=I=-18:TP=-2", "-ar", str(RATE), "-ac", "1",
         "-b:a", "32k", "-write_xing", "0", "-id3v2_version", "0", "-f", "mp3", "-"],
        check=True, capture_output=True).stdout


def main():
    voice = PiperVoice.load(sys.argv[1])
    wavs = Path(sys.argv[2] if len(sys.argv) > 2 else "/tmp/ahoj-wav")
    wavs.mkdir(parents=True, exist_ok=True)
    index = {}
    for name, texts in packs(json.loads((ROOT / "content.json").read_text("utf-8"))):
        paths = [wavs / f"{name}-{i:03}.wav" for i in range(len(texts))]
        for text, path in zip(texts, paths):
            record(voice, text, path)
        blob = b""
        with ThreadPoolExecutor(4) as pool:
            for text, mp3 in zip(texts, pool.map(encode, paths)):
                index[text] = [name, len(blob), len(mp3)]
                blob += mp3
        (ROOT / "audio" / f"{name}.bin").write_bytes(blob)
        print(name, len(texts), len(blob))
    (ROOT / "audio" / "index.json").write_text(json.dumps(index, ensure_ascii=False, indent=0), "utf-8")


main()
