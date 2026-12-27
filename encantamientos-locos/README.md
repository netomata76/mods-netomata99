# Encantamientos Locos

Mod para Minecraft Java **1.20.1** con Forge **47.2.0**. Agrega encantamientos
aleatorios de Minecraft a **niveles por encima de 10** (del 11 al 30).

En vainilla, la mesa de encantamientos y el yunque no pasan del nivel máximo
de cada encantamiento (normalmente V). Este mod te deja romper ese límite:
los niveles altos se guardan en el objeto y el juego sí los aplica
(una espada con Filo XXIII pega muchísimo más, Protección XXV casi no te
deja recibir daño, Fortuna XXVIII suelta cantidades absurdas, etc.).

## Cómo se usa

### El Tomo del Caos

- Se fabrica sin forma en la mesa de trabajo: **1 libro + 1 lingote de
  netherita + 1 fragmento de amatista**.
- También está en el inventario creativo, pestaña **Encantamientos Locos**.
- Para usarlo: pon el objeto que quieres encantar **en la otra mano** y haz
  **clic derecho con el tomo**. El tomo se consume y el objeto recibe un
  encantamiento aleatorio compatible de **nivel 11 a 30**.
- Puedes usar varios tomos sobre el mismo objeto: cada uno agrega un
  encantamiento distinto y compatible (no repite los que ya tiene ni pone
  dos que se contradigan, por ejemplo Filo e Infligir daño).
- Las maldiciones (Desvanecimiento, Ligamiento) nunca salen.
- Si el objeto ya no admite más encantamientos, el tomo no se gasta y te
  avisa en el chat.

### Comando

`/randomenchant` encanta el objeto de tu mano con un encantamiento aleatorio
de nivel 11 a 30. También puedes elegir el rango:

- `/randomenchant 11 50` — nivel aleatorio entre 11 y 50.
- `/randomenchant 15 15` — siempre nivel 15.

Necesita trucos activados (nivel de permiso 2).

## Instalación

1. Compila el mod (ver "Cómo compilar" abajo) o usa el `.jar` ya compilado.
2. Instala Forge **1.20.1-47.2.0**.
3. Copia `encantamientoslocos-1.0.0.jar` en la carpeta `mods` de ese perfil.
4. Entra al juego: el tomo está en la pestaña creativa **Encantamientos Locos**.

## Cómo compilar

Igual que los otros mods de Neto: instala Temurin **JDK 17**, descomprime
este zip, abre una terminal en la carpeta y ejecuta:

```
gradlew.bat build
```

El `.jar` queda en `build\libs\encantamientoslocos-1.0.0.jar`.

## Advertencia

El código está revisado pero todavía no se ha compilado en ningún lado.
Si la compilación marca algún error, mándame el mensaje de error y lo corrijo.
