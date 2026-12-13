#!/usr/bin/env python3
"""Gera todas as texturas pixel-art do mod Doce Pesadelo (PNG RGBA puro)."""
import struct
import zlib
import random
import os

OUT = os.path.join(os.path.dirname(__file__), "..", "src", "main", "resources", "assets", "docepesadelo")


def write_png(path, w, h, pixels):
    rows = b"".join(
        b"\x00" + b"".join(struct.pack("4B", *p) for p in row) for row in pixels
    )
    def chunk(tag, data):
        return struct.pack(">I", len(data)) + tag + data + struct.pack(">I", zlib.crc32(tag + data) & 0xFFFFFFFF)
    png = (b"\x89PNG\r\n\x1a\n"
           + chunk(b"IHDR", struct.pack(">IIBBBBB", w, h, 8, 6, 0, 0, 0))
           + chunk(b"IDAT", zlib.compress(rows, 9))
           + chunk(b"IEND", b""))
    os.makedirs(os.path.dirname(path), exist_ok=True)
    with open(path, "wb") as f:
        f.write(png)


def canvas(w, h, color=(0, 0, 0, 0)):
    return [[color for _ in range(w)] for _ in range(h)]


def rect(px, x0, y0, x1, y1, color):
    for y in range(max(0, y0), min(len(px), y1)):
        for x in range(max(0, x0), min(len(px[0]), x1)):
            px[y][x] = color


def noise_fill(px, x0, y0, x1, y1, colors, rng, alpha=255):
    for y in range(max(0, y0), min(len(px), y1)):
        for x in range(max(0, x0), min(len(px[0]), x1)):
            c = colors[rng.randrange(len(colors))]
            px[y][x] = (c[0], c[1], c[2], alpha)


# Paletas
PINK_PLUSH = [(242, 167, 195), (236, 150, 183), (247, 185, 209), (230, 138, 172)]
BELLY = (252, 224, 234, 255)
WHITE = (255, 255, 255, 255)
BLACK = (20, 12, 16, 255)
DARKS = [(30, 22, 40), (40, 28, 52), (24, 16, 32), (50, 34, 62)]
DARK_PURPLE = (28, 16, 36, 255)
GLOW_RED = (255, 42, 60, 255)
GLOW_WHITE = (240, 220, 235, 255)
MOLD = [(110, 130, 90, 255), (90, 110, 70, 255), (130, 145, 105, 255)]


def gen_fofinho():
    rng = random.Random(7)
    px = canvas(64, 64)
    noise_fill(px, 0, 0, 40, 19, PINK_PLUSH, rng)   # corpo
    rect(px, 10, 10, 20, 19, BELLY)                  # barriga clara
    noise_fill(px, 0, 19, 32, 35, PINK_PLUSH, rng)   # cabeça
    rect(px, 8, 27, 16, 35, (244, 172, 199, 255))    # rosto
    # olhos
    rect(px, 10, 30, 12, 32, WHITE)
    rect(px, 13, 30, 15, 32, WHITE)
    px[30][10], px[30][13] = BLACK, BLACK
    px[31][10], px[31][13] = BLACK, BLACK
    # boquinha
    px[33][11] = (180, 90, 120, 255)
    px[33][12] = (180, 90, 120, 255)
    # orelhas
    noise_fill(px, 40, 0, 46, 3, PINK_PLUSH, rng)
    noise_fill(px, 48, 0, 54, 3, PINK_PLUSH, rng)
    # patinhas
    for x0 in (0, 8, 16, 24):
        noise_fill(px, x0, 36, x0 + 8, 41, PINK_PLUSH, rng)
    write_png(os.path.join(OUT, "textures", "entity", "fofinho.png"), 64, 64, px)


def gen_pesadelo():
    rng = random.Random(13)
    px = canvas(64, 64)
    noise_fill(px, 0, 0, 64, 16, DARKS, rng)      # cabeça + chapéu
    noise_fill(px, 0, 16, 16, 32, DARKS, rng)     # perna direita
    noise_fill(px, 16, 16, 40, 32, DARKS, rng)    # corpo
    noise_fill(px, 40, 16, 56, 32, DARKS, rng)    # braço direito
    noise_fill(px, 0, 32, 16, 48, DARKS, rng)     # perna esquerda
    noise_fill(px, 32, 32, 48, 48, DARKS, rng)    # braço esquerdo
    # rosto: olhos brilhando
    px[12][9] = GLOW_RED
    px[12][10] = GLOW_WHITE
    px[12][13] = GLOW_RED
    px[12][14] = GLOW_WHITE
    # boca rasgada
    for x in (10, 11, 12, 13):
        px[14][x] = (120, 10, 20, 255)
    px[13][11] = (120, 10, 20, 255)
    px[15][12] = (120, 10, 20, 255)
    # "costuras" no corpo
    for y in range(17, 31, 4):
        px[y][27] = (90, 60, 100, 255)
    write_png(os.path.join(OUT, "textures", "entity", "pesadelo.png"), 64, 64, px)


def gen_item_doce(name, base, glow, dark=False):
    rng = random.Random(3 if not dark else 9)
    px = canvas(16, 16)
    # corpo do doce (losango alongado)
    rect(px, 4, 5, 12, 11, base)
    px[4][5] = base; px[4][10] = base
    # brilho
    px[6][6] = glow
    px[7][6] = glow
    px[5][7] = glow
    # pontas de papel
    for i in range(3):
        px[6 + i][2 + i] = WHITE
        px[9 - i][2 + i] = WHITE
        px[6 + i][13 - i] = WHITE
        px[9 - i][13 - i] = WHITE
    if dark:
        px[8][7] = (255, 30, 30, 255)
        px[8][9] = (255, 30, 30, 255)
    write_png(os.path.join(OUT, "textures", "item", name), 16, 16, px)


def gen_pelucia():
    rng = random.Random(21)
    px = canvas(16, 16)
    rect(px, 3, 4, 13, 13, (242, 167, 195, 255))
    rect(px, 4, 3, 12, 4, (242, 167, 195, 255))
    # orelhas
    rect(px, 4, 1, 6, 3, (236, 150, 183, 255))
    rect(px, 10, 1, 12, 3, (236, 150, 183, 255))
    # rosto
    px[6][5] = BLACK
    px[7][5] = BLACK
    px[6][10] = BLACK
    px[7][10] = BLACK
    px[9][7] = (180, 90, 120, 255)
    px[9][8] = (180, 90, 120, 255)
    # pezinhos
    rect(px, 4, 13, 6, 15, (230, 138, 172, 255))
    rect(px, 10, 13, 12, 15, (230, 138, 172, 255))
    write_png(os.path.join(OUT, "textures", "item", "pelucia_fofinho.png"), 16, 16, px)


def gen_bloco():
    rng = random.Random(33)
    px = canvas(16, 16)
    for y in range(16):
        for x in range(16):
            if (x // 4 + y // 4) % 2 == 0:
                c = (236, 150, 183, 255)
            else:
                c = (247, 185, 209, 255)
            px[y][x] = c
    # manchas de mofo
    spots = [(2, 2), (10, 3), (5, 9), (12, 11), (8, 6), (3, 12)]
    for sx, sy in spots:
        for dy in range(-1, 2):
            for dx in range(-1, 2):
                if rng.random() < 0.75:
                    c = MOLD[rng.randrange(len(MOLD))]
                    x, y = sx + dx, sy + dy
                    if 0 <= x < 16 and 0 <= y < 16:
                        px[y][x] = c
    write_png(os.path.join(OUT, "textures", "block", "bloco_doce_mofado.png"), 16, 16, px)


def gen_logo():
    rng = random.Random(77)
    px = canvas(128, 128)
    for y in range(128):
        t = y / 127.0
        r = int(242 + (28 - 242) * t)
        g = int(167 + (16 - 167) * t)
        b = int(195 + (36 - 195) * t)
        for x in range(128):
            px[y][x] = (r, g, b, 255)
    # fofinho x pesadelo: dois pares de olhos
    for ex, ey, col in ((38, 46, BLACK), (44, 46, BLACK), (76, 82, GLOW_RED), (84, 82, GLOW_WHITE)):
        for dy in range(4):
            for dx in range(4):
                if 0 <= ex + dx < 128:
                    px[ey + dy][ex + dx] = col
    write_png(os.path.join(os.path.dirname(__file__), "..", "src", "main", "resources", "docepesadelo_logo.png"),
              128, 128, px)


def gen_mae():
    rng = random.Random(99)
    px = canvas(64, 64)
    MAE_DARKS = [(43, 10, 51), (58, 14, 66), (34, 8, 42), (70, 20, 80)]
    noise_fill(px, 0, 0, 64, 16, MAE_DARKS, rng)     # cabeça + chapéu
    noise_fill(px, 0, 16, 16, 32, MAE_DARKS, rng)    # perna direita
    noise_fill(px, 16, 16, 40, 32, MAE_DARKS, rng)   # corpo
    noise_fill(px, 40, 16, 56, 32, MAE_DARKS, rng)   # braço direito
    noise_fill(px, 0, 32, 16, 48, MAE_DARKS, rng)    # perna esquerda
    noise_fill(px, 32, 32, 48, 48, MAE_DARKS, rng)   # braço esquerdo
    # coroa de doces derretidos
    for x in range(8, 24, 2):
        px[0][x] = (255, 42, 60, 255)
        px[1][x] = (140, 20, 34, 255)
    # quatro olhos magenta brilhando
    for ex in (9, 12, 14, 9):
        pass
    px[11][9] = (255, 60, 220, 255)
    px[11][10] = (255, 200, 250, 255)
    px[11][13] = (255, 60, 220, 255)
    px[11][14] = (255, 200, 250, 255)
    px[13][9] = (255, 60, 220, 255)
    px[13][14] = (255, 60, 220, 255)
    # boca larga rasgada
    for x in range(9, 15):
        px[14][x] = (90, 6, 18, 255)
    # costuras rosas no corpo
    for y in range(17, 31, 3):
        px[y][27] = (236, 150, 183, 255)
    write_png(os.path.join(OUT, "textures", "entity", "mae_pesadelo.png"), 64, 64, px)


def gen_chave():
    px = canvas(16, 16)
    GOLD = (222, 170, 60, 255)
    GOLD_DARK = (160, 115, 35, 255)
    PINK = (255, 120, 190, 255)
    # arco da chave
    for x, y in ((5, 2), (6, 1), (7, 1), (8, 1), (9, 2), (10, 3), (10, 4), (9, 5), (8, 5),
                 (7, 5), (6, 5), (5, 5), (4, 4), (4, 3), (5, 2)):
        px[y][x] = GOLD
    px[3][6] = (0, 0, 0, 0)
    px[3][7] = (0, 0, 0, 0)
    px[3][8] = (0, 0, 0, 0)
    # haste diagonal
    for i in range(6):
        px[6 + i][10 - i] = GOLD_DARK
    # dentes
    px[11][4] = GOLD
    px[12][3] = GOLD
    px[12][5] = GOLD
    px[13][6] = GOLD
    # gema rosa
    px[3][7] = PINK
    px[3][8] = PINK
    px[2][7] = PINK
    write_png(os.path.join(OUT, "textures", "item", "chave_pesadelo.png"), 16, 16, px)


gen_fofinho()
gen_pesadelo()
gen_item_doce("doce.png", (242, 167, 195, 255), (255, 255, 255, 255))
gen_item_doce("doce_maldito.png", DARK_PURPLE, (255, 80, 90, 255), dark=True)
gen_pelucia()
gen_bloco()
gen_mae()
gen_chave()
gen_logo()
print("Texturas geradas com sucesso.")
