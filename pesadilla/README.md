# Pesadilla — Mod de terror para Minecraft Java 1.20.1 (Forge 47.2.0)

Mod de terror: de noche, en el Overworld, las criaturas de la pesadilla te
acechan en la oscuridad. No necesitas invocarlas para que aparezcan: el
director de terror las manda solas cuando estás a oscuras. Y si te acorralan,
la Vela Bendita las repele.

## Las criaturas

- **El Acechador** (120 de vida, daño 9): una figura alta y oscura que te
  observa y te caza siempre. Tiene barra de jefe. Si lo miras fijamente,
  se esfuma con un susurro y te deja a oscuras. Suelta perlas de ender y
  Ojo Oscuro.
- **Alma en Pena** (40 de vida, daño 6): un fantasma que atraviesa
  paredes, vuela y grita. Al golpearte te deja a oscuras. Suelta Esencia
  Espectral y lágrima de ghast.
- **La Sombra** (60 de vida, daño 7): rápida, caza en la oscuridad y al
  golpearte te deja ciego. Suelta hilo y Fragmento de Sombra.

## Cómo aparecen

El director de terror funciona solo: cada 10 segundos, de noche, si estás
en el Overworld y a oscuras (nivel de luz 4 o menos), hay susurros y una
probabilidad de que aparezca una criatura a 12-20 bloques de ti (sombra
50%, alma 30%, acechador 20%). No aparece más de una a la vez cerca de ti
y no aparece en Pacífico. Lleva antorchas si no quieres visitas.

También las puedes invocar cuando quieras con sus tótems (úsalos en el
suelo), sus huevos de aparición, o con comandos:

```
/summon pesadilla:stalker
/summon pesadilla:wailing_spirit
/summon pesadilla:shade
```

## Objetos

- **Vela Bendita**: clic derecho repele a las criaturas en 12 bloques
  (les hace 10 de daño y aleja al Acechador). Tiene 8 usos y 5 segundos
  de enfriamiento. Está en la pestaña creativa "Pesadilla".
- **Tótems**: Tótem del Acechador, Tótem del Alma y Tótem de la Sombra.
- **Botines**: Ojo Oscuro, Esencia Espectral y Fragmento de Sombra.

## Instalar

1. Instala Minecraft Forge 1.20.1 versión 47.2.0.
2. Copia el archivo `pesadilla-1.0.0.jar` a la carpeta `mods`.
3. Juega de noche y con el volumen alto. No mires atrás.

## Compilar el .jar (si tienes solo la fuente)

Necesitas JDK 17. En la carpeta del proyecto ejecuta:

```
./gradlew build        (Linux/Mac)
gradlew.bat build      (Windows)
```

El .jar queda en `build/libs/pesadilla-1.0.0.jar`.

## Advertencia

El código está revisado pero todavía no se ha compilado en ningún lado.
Si la compilación marca algún error, mándame el mensaje de error y lo corrijo.
