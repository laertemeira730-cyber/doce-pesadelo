#!/usr/bin/env python3
"""Sintetiza todos os sons do mod Doce Pesadelo em OGG Vorbis (100% gerados, sem samples)."""
import math
import random
import os
import soundfile as sf

SR = 44100
OUT = os.path.join(os.path.dirname(__file__), "..", "src", "main", "resources", "assets", "docepesadelo", "sounds")
rng = random.Random(666)


def silence(dur):
    return [0.0] * int(SR * dur)


def env(i, n, attack=0.01, release=0.3):
    """Envelope simples com ataque e release proporcionais."""
    t = i / n
    a = min(1.0, t / max(attack, 1e-6))
    r = min(1.0, (1.0 - t) / max(release, 1e-6))
    return max(0.0, min(a, r))


def lowpass(samples, alpha=0.2):
    out = []
    prev = 0.0
    for s in samples:
        prev += alpha * (s - prev)
        out.append(prev)
    return out


def distort(x, drive=3.0):
    return math.tanh(drive * x)


def write(name, samples, gain=0.8):
    data = [max(-1.0, min(1.0, s * gain)) for s in samples]
    os.makedirs(OUT, exist_ok=True)
    sf.write(os.path.join(OUT, name), data, SR, format="OGG", subtype="VORBIS")
    print("som:", name, f"{len(data)/SR:.2f}s")


def cute_chirp(dur=0.5):
    n = int(SR * dur)
    out = []
    seg = [(0.00, 0.18, 900, 1500), (0.25, 0.45, 1100, 1700)]
    for i in range(n):
        t = i / SR
        v = 0.0
        for start, end, f0, f1 in seg:
            if start <= t <= end:
                p = (t - start) / (end - start)
                f = f0 + (f1 - f0) * p + math.sin(t * 2 * math.pi * 28) * 40
                e = env(i % int(SR * (end - start)) if False else int((t - start) * SR),
                        int((end - start) * SR), 0.05, 0.5)
                v += math.sin(2 * math.pi * f * t) * e
        out.append(v * 0.6)
    return out


def gen_fofinho_ambient():
    write("fofinho_ambient.ogg", cute_chirp(0.5))


def gen_fofinho_hurt():
    n = int(SR * 0.3)
    out = []
    for i in range(n):
        t = i / SR
        f = 1200 - 2000 * t
        e = env(i, n, 0.02, 0.5)
        v = math.sin(2 * math.pi * max(f, 300) * t) + 0.3 * rng.uniform(-1, 1)
        out.append(v * e)
    write("fofinho_hurt.ogg", out, 0.6)


def gen_fofinho_death():
    n = int(SR * 0.7)
    out = []
    for i in range(n):
        t = i / SR
        f = 1000 - 900 * (t / 0.7)
        wob = math.sin(t * 2 * math.pi * 12) * 60
        e = env(i, n, 0.02, 0.6)
        out.append(math.sin(2 * math.pi * (f + wob) * t) * e)
    write("fofinho_death.ogg", out, 0.6)


def gen_fofinho_tame():
    dur = 0.6
    n = int(SR * dur)
    out = silence(dur)
    for k, f in enumerate([660, 880, 1100]):
        start = int(SR * 0.12 * k)
        seg = int(SR * 0.14)
        for i in range(seg):
            if start + i < n:
                t = i / SR
                out[start + i] += math.sin(2 * math.pi * f * t) * env(i, seg, 0.1, 0.6) * 0.6
    write("fofinho_tame.ogg", out)


def rumble(dur, f0, f1, am_hz=3.0, noise_amt=0.4):
    n = int(SR * dur)
    out = []
    for i in range(n):
        t = i / SR
        p = t / dur
        f = f0 + (f1 - f0) * p
        v = (math.sin(2 * math.pi * f * t) + 0.6 * math.sin(2 * math.pi * f * 0.5 * t)
             + 0.4 * math.sin(2 * math.pi * f * 1.5 * t + 1.0))
        v += noise_amt * rng.uniform(-1, 1)
        am = 0.7 + 0.3 * math.sin(2 * math.pi * am_hz * t)
        out.append(v * am * env(i, n, 0.08, 0.4))
    return distort_list(out, 2.0)


def distort_list(samples, drive):
    return [distort(s, drive) for s in samples]


def gen_pesadelo_ambient():
    write("pesadelo_ambient.ogg", rumble(1.5, 55, 45, 3.0, 0.35), 0.7)


def gen_pesadelo_hurt():
    n = int(SR * 0.4)
    out = []
    for i in range(n):
        t = i / SR
        v = 0.8 * rng.uniform(-1, 1) * math.exp(-t * 8)
        v += 0.7 * math.sin(2 * math.pi * (90 - 40 * t) * t) * env(i, n, 0.02, 0.6)
        out.append(v)
    write("pesadelo_hurt.ogg", lowpass(out, 0.4), 0.7)


def gen_pesadelo_death():
    write("pesadelo_death.ogg", rumble(1.2, 80, 30, 5.0, 0.5), 0.7)


def gen_transform_horror():
    dur = 2.0
    n = int(SR * dur)
    out = []
    for i in range(n):
        t = i / SR
        if t < 1.2:
            p = t / 1.2
            f = 100 + 700 * p * p
            v = (math.sin(2 * math.pi * f * t) + math.sin(2 * math.pi * f * 1.02 * t + 0.5)) * 0.5
            v += 0.3 * rng.uniform(-1, 1) * p
            out.append(v * env(i, int(SR * 1.2), 0.2, 0.3))
        else:
            t2 = t - 1.2
            p = t2 / 0.8
            f = 1200 - 800 * p
            vib = math.sin(t2 * 2 * math.pi * 35) * 120
            v = math.sin(2 * math.pi * (f + vib) * t2)
            v += 0.4 * math.sin(2 * math.pi * (f * 0.505) * t2)
            out.append(distort(v, 4.0) * env(int(t2 * SR), int(SR * 0.8), 0.02, 0.4))
    write("transform_horror.ogg", out, 0.7)


def gen_whisper():
    dur = 2.0
    n = int(SR * dur)
    raw = [rng.uniform(-1, 1) for _ in range(n)]
    out = []
    t_syll = 0.0
    on = True
    for i in range(n):
        t = i / SR
        if t >= t_syll:
            on = not on
            t_syll = t + (rng.uniform(0.08, 0.22) if on else rng.uniform(0.04, 0.12))
        out.append(raw[i] if on else 0.0)
    out = lowpass(out, 0.5)
    for i in range(n):
        out[i] *= env(i, n, 0.1, 0.25)
    write("whisper.ogg", out, 0.55)


def gen_step_creep():
    dur = 0.25
    n = int(SR * dur)
    out = []
    for i in range(n):
        t = i / SR
        v = math.sin(2 * math.pi * 70 * t) * math.exp(-t * 30)
        v += 0.4 * rng.uniform(-1, 1) * math.exp(-t * 60)
        out.append(v)
    write("step_creep.ogg", out, 0.8)


def gen_mae_roar():
    dur = 2.5
    n = int(SR * dur)
    out = []
    for i in range(n):
        t = i / SR
        p = t / dur
        f = 45 + 15 * math.sin(p * math.pi) - 10 * p
        v = (math.sin(2 * math.pi * f * t) + 0.8 * math.sin(2 * math.pi * f * 1.5 * t)
             + 0.5 * math.sin(2 * math.pi * f * 2.5 * t + 1.3))
        v += 0.5 * rng.uniform(-1, 1) * (0.3 + p)
        am = 0.75 + 0.25 * math.sin(2 * math.pi * 8 * t)
        out.append(v * am * env(i, n, 0.15, 0.35))
    write("mae_roar.ogg", distort_list(out, 2.5), 0.75)


gen_fofinho_ambient()
gen_fofinho_hurt()
gen_fofinho_death()
gen_fofinho_tame()
gen_pesadelo_ambient()
gen_pesadelo_hurt()
gen_pesadelo_death()
gen_transform_horror()
gen_whisper()
gen_step_creep()
gen_mae_roar()
print("Sons gerados com sucesso.")
