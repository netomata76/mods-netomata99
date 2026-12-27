# Dimensional Bosses — Mod para Minecraft Java 1.20.1 (Forge)

Un jefe por cada dimensión de Minecraft.

## Jefes

| Dimensión | Jefe | Vida | Ataques | Loot al derrotarlo |
|---|---|---|---|---|
| Overworld | **Rey Terráneo** | 300 | Golpes cuerpo a cuerpo muy fuertes, persigue al jugador | 8-12 diamantes y 1 estrella del Nether |
| Nether | **Señor Ígneo** | 250 | Lanza bolas de fuego, inmune al fuego | 8-12 varas de blaze, 2-3 lingotes de netherita y 1 estrella del Nether |
| End | **Devorador del Vacío** | 300 | Se teletransporta como un enderman y ataca cuerpo a cuerpo | 16 perlas de ender y 1 huevo de dragón |

Los tres tienen barra de jefe en pantalla, no desaparecen aunque te alejes y sueltan su loot al morir.

## Cómo invocarlos

- **Tótem** (pestaña creativa "Dimensional Bosses"): usa el Tótem Terráneo, el Tótem Ígneo o el Tótem del Vacío sobre un bloque del suelo para invocar al jefe.
- **Huevo de aparición**: también hay un huevo por jefe, úsalo como cualquier huevo de aparición.
- **Comando** (con trucos activados):
  - `/summon dimensionalbosses:terranean_king`
  - `/summon dimensionalbosses:igneous_lord`
  - `/summon dimensionalbosses:void_devourer`

## Instalación

1. Instala **Minecraft Java 1.20.1** con **Forge 47.2.0** (o superior de la serie 47.x).
2. Copia el archivo `dimensionalbosses-1.0.0.jar` en la carpeta `mods` de tu instalación de Minecraft.
3. Entra a un mundo y busca los tótems y huevos en la pestaña creativa **Dimensional Bosses**.

## Compilar desde el código fuente

Requiere JDK 17 y Gradle 8.1.1:

```
./gradlew build
```

El archivo queda en `build/libs/dimensionalbosses-1.0.0.jar`.

## Archivos

- `src/main/java/com/neto/dimensionalbosses/` — código del mod
  - `DimensionalBosses.java` — clase principal
  - `ModEntities.java`, `ModItems.java`, `ModCreativeTab.java` — registros
  - `entity/` — los 3 jefes (Rey Terráneo, Señor Ígneo, Devorador del Vacío)
  - `item/BossTotemItem.java` — tótems invocadores
  - `client/` — renderizadores (modelos vanilla escalados)
- `src/main/resources/assets/dimensionalbosses/lang/` — textos en español (`es_es.json`, `es_mx.json`) e inglés (`en_us.json`)
