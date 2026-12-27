# Mage Boss — Un jefe mago para Minecraft 1.20.1

Un mod para Minecraft Java **1.20.1** con Forge **47.2.0**: un jefe mago que ataca **solo con magia**.

## El jefe: El Archimago Oscuro

| Dato | Valor |
|---|---|
| Vida | 350 |
| Armadura | 4 |
| Velocidad | 0.5 |
| Tamaño | 1.5x (un evocador gigante) |
| Barra de jefe | Morada |
| Inmune al fuego | Sí |
| Experiencia al morir | 150 |

## Sus ataques (todos mágicos)

1. **Colmillos mágicos**: como el evocador, hace aparecer colmillos desde el suelo bajo tus pies.
2. **Invoca vexes**: llama vexes que vuelan y te atacan.
3. **Rayo mágico**: cada 3 segundos dispara un orbe morado de aliento de dragón si estás a menos de 32 bloques y a la vista.

No tiene ataque cuerpo a cuerpo: si te acercas, se aleja y te sigue lanzando magia.

## Loot al derrotarlo

- 1 Tótem de inmortalidad (siempre)
- 1–2 lingotes de netherite
- 3–5 varas de blaze
- 1 manzana dorada encantada
- 3–5 frascos de experiencia

## Cómo invocarlo

- **Tótem del Archimago**: úsalo en el suelo (está en la pestaña creativa "Mage Boss").
- **Huevo generador**: desde el inventario creativo.
- **Comando** (con trucos activados):
  - `/summon mageboss:archmage`

## Instalar

1. Instala Minecraft Java 1.20.1 con Forge 47.2.0.
2. Compila el mod (ver abajo) y copia el `.jar` a la carpeta `mods`.
3. Entra al juego: el tótem y el huevo están en la pestaña creativa "Mage Boss".

## Compilar (en tu PC)

1. Instala Temurin JDK 17 desde adoptium.net (marca "Set JAVA_HOME variable").
2. Descomprime este zip.
3. Abre una terminal en la carpeta del proyecto.
4. Ejecuta `gradlew.bat build`.
5. El jar queda en `build\libs\mageboss-1.0.0.jar`.

> ⚠️ El código fuente de este mod **aún no ha sido compilado**. Si al compilar te sale algún error, mándame el mensaje y lo corrijo.
