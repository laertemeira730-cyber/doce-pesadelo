# Doce Pesadelo 🍬🌙

Mod de terror fofo para **Minecraft Java 1.20.1 + Forge**.

De dia, os **Fofinhos** — criaturinhas de pelúcia rosadas — aparecem em campos e florestas.
Eles seguem quem carrega doces e podem ser domesticados. Mas quando a noite cai...
cuidado: um Fofinho pode se corromper e virar o **Pesadelo**, uma criatura alta e escura
com olhos brilhantes que caça jogadores e aplica **Escuridão**. De dia, o Pesadelo volta
a ser um Fofinho inofensivo.

## Conteúdo

| Item / Entidade | Descrição |
|---|---|
| **Fofinho** | Criatura fofo e passiva; doméstique com Doce Fofo; spawna de dia em campos e florestas |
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
