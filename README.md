# Doce Pesadelo 🍬🌙

Mod de terror fofo para **Minecraft Java 1.20.1 + Forge**.

De dia, os **Fofinhos** — criaturinhas de pelúcia rosadas — aparecem em campos e florestas.
Eles seguem quem carrega doces e podem ser domesticados. Mas quando a noite cai...
cuidado: um Fofinho pode se corromper e virar o **Pesadelo**, uma criatura alta e escura
com olhos brilhantes que caça jogadores e aplica **Escuridão**. De dia, o Pesadelo volta
a ser um Fofinho inofensivo.

## História e missões 📖

O **Fofinho nasce com você**: no primeiro login do mundo, ele aparece ao seu lado,
já domesticado, e começa a falar com você. Os diálogos são de mão única — ele fala,
você não pode responder (e talvez seja melhor assim).

A cadeia de missões, progressiva e perturbadora:

1. **Primeira Amizade** — dê um Doce Fofo ao Fofinho
2. **Doce Tesouro** — junte 5 Doces Fofos no inventário
3. **A Primeira Noite** — sobreviva a uma noite ao lado dele
4. **O Que Eu Viro** — testemunhe uma transformação
5. **Misericórdia** — mate o Pesadelo... que pode ser o seu próprio Fofinho

Ao terminar, a maldição se quebra: Fofinhos domesticados nunca mais se transformam
à noite, e um **Fofinho Renascido** aparece no lugar do Pesadelo derrotado. Recompensa:
Pelúcia do Fofinho + 8 Doces Fofos.

O progresso é salvo por jogador (sobrevive a relogins). Se perder seu Fofinho,
fabrique uma nova Pelúcia: 6 lãs brancas + 1 Doce Fofo.

## Conteúdo

| Item / Entidade | Descrição |
|---|---|
| **Fofinho** | Criatura fofa e falante; nasce com você no início do mundo; conduz a história por missões |
| **Pesadelo** | Monstro hostil; aplica Escuridão ao atacar; spawna à noite; vira Fofinho de dia |
| **Doce Fofo** | Comida rápida; domestica Fofinhos |
| **Doce Maldito** | Comer à noite invoca um Pesadelo e aplica Escuridão |
| **Pelúcia do Fofinho** | Usa no chão para invocar um Fofinho já domesticado |
| **Bloco de Doce Mofado** | Quebrá-lo à noite... bom, tente descobrir |

Extras: aba criativa própria, ovos de spawn, sons fofos (raposa) e assustadores (Warden),
tabelas de loot, spawns por bioma e configuração (`transformChance` no `docepesadelo-common.toml`).

## Como compilar

Requisitos: **JDK 17** e **Gradle 8.x**.

```bash
gradle build
```

O jar fica em `build/libs/docepesadelo-1.0.0.jar`.

Ou simplesmente abra a pasta no **IntelliJ IDEA** — ele importa o projeto ForgeGradle
automaticamente e cria as configurações de execução (`runClient`).

## Como instalar

1. Instale o [Forge 1.20.1 (47.2.0+)](https://files.minecraftforge.net/net/minecraftforge/forge/index_1.20.1.html).
2. Copie o jar para a pasta `mods` do seu jogo.
3. Divirta-se... se conseguir dormir depois. 😴

## Estrutura

```
src/main/java/com/docepesadelo/
  ├─ DocePesadelo.java          # classe principal
  ├─ Config.java                # config (chance de transformação)
  ├─ entity/                    # FofinhoEntity, PesadeloEntity
  ├─ item/                      # DoceMalditoItem, PeluciaItem
  ├─ block/                     # MoldyCandyBlock
  ├─ client/                    # modelos e renderers
  ├─ events/                    # atributos e regras de spawn
  └─ registry/                  # registros Forge
src/main/resources/
  ├─ assets/docepesadelo/       # texturas, lang (pt_br/en_us), sons, modelos
  └─ data/docepesadelo/         # loot, tags de bioma, biome modifiers
tools/gen_textures.py           # regenera as texturas pixel-art
```

## Licença

MIT
