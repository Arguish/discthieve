# DiscThieve - Guia completa (de clonar a jugar)

Esta guia cubre el flujo completo en Windows para pasar de un repo recien descargado a jugar en Minecraft con el mod.

## 1) Requisitos

- Git
- Java 21 (JDK)
- Gradle Wrapper (ya incluido en el repo)
- ffmpeg en PATH (solo necesario si vas a usar archivos distintos a .ogg, por ejemplo .mp3/.flac/.wav/.m4a/.aac/.opus)

Comprobaciones rapidas:

```powershell
git --version
java -version
ffmpeg -version
```

Si no usaras formatos no-OGG, ffmpeg no es obligatorio.

## 2) Clonar el repositorio

```powershell
git clone <URL_DEL_REPO>
cd discthieve
```

## 3) Estructura importante

- `musica/`: carpeta de entrada de canciones
- `elements/`: elementos de MCreator (items/discos)
- `src/main/resources/assets/discthieve/sounds/`: audios finales .ogg usados por el mod
- `src/main/resources/data/discthieve/jukebox_song/`: definiciones de canciones para jukebox
- `src/main/resources/data/discthieve/loot_table/entities/discs_loot.json`: loot de discos

## 4) Preparar canciones

1. Copia tus canciones dentro de `musica/`.
2. Se recomienda mantener tags de metadata (TITLE, ARTIST) para mejores nombres.
3. El repo trae una pista base libre de derechos (`Road Trip Loop 1.ogg`) para que el mod nunca quede vacio.

## 5) Generar/sincronizar discos automaticamente

```powershell
./gradlew generateDiscs
```

Que hace este comando:

- Crea/actualiza discos a partir de `musica/`.
- Convierte a OGG si hace falta (con ffmpeg).
- Sincroniza `elements`, `sounds.json`, `lang`, `jukebox_song` y loot table.
- Elimina discos viejos que ya no estan en `musica/`.

## 6) Compilar el mod

```powershell
./gradlew clean build
```

JAR final:

- `build/libs/discthieve-1.0.0-neoforge-1.21.1.jar`

## 7) Ejecutar Minecraft

Dentro del juego:

- En creativo, busca la pestaña del mod `Disc Thieve`.
- La pestana siempre muestra al menos `Random Disc` y luego los discos generados.
- Si usas `Random Disc`, obtendras discos desde la loot table del mod.

## 8) Flujo recomendado para actualizar musica

Cada vez que cambies canciones en `musica/`:

```powershell
./gradlew generateDiscs
./gradlew clean build
```

## 9) Problemas comunes

### Error de ffmpeg no encontrado

Si tienes archivos no-OGG y falta ffmpeg, `generateDiscs` ahora te preguntara si quieres instalarlo automaticamente.

- Si respondes `si`, intentara ejecutar:

```powershell
winget install Gyan.FFmpeg
```

- Si respondes `no`, la tarea se detiene y puedes instalarlo manualmente o usar solo `.ogg`.

### La pestaña del mod no aparece o queda vacia

- Ejecuta de nuevo:

```powershell
./gradlew generateDiscs
./gradlew clean build
```

- Verifica que exista al menos un archivo de musica en `musica/`.

### Cambios no reflejados en MCreator

- Cierra y vuelve a abrir el workspace de MCreator despues de sincronizar.
