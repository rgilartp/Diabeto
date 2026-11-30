# Diabeto

Aplicación móvil educativa para Android en la que **Beto, un riñón con diabetes tipo 1**, enseña de forma lúdica el cuidado y el estilo de vida que necesita una persona con esta condición. *(English summary below.)*

Proyecto desarrollado en 2025 en el programa **COIL** (Collaborative Online International Learning) entre la Universidad Católica de Colombia, el Tecnológico de Monterrey (México) y la University of Florida (EE. UU.). El trabajo entre los equipos se hizo íntegramente en inglés.

## ¿Qué hace?

Beto guía al usuario por tres lugares. Cada minijuego tiene una pantalla de información previa y una pantalla de resultados en la que Beto explica qué significa lo que pasó.

| Lugar | Minijuego | Qué enseña |
|---|---|---|
| Restaurante | **El plato saludable:** elegir los alimentos del plato | Qué alimentos le convienen y cuáles no |
| Hospital | **Chequea la glucosa:** usar el glucómetro | Cuándo la glucosa está normal, un poco alta o muy alta |
| Hospital | **Controla la presión:** inflar el tensiómetro | Qué es la presión arterial y cuándo está baja, normal o muy alta |
| Parque | **Muévete con Beto:** anotar goles | Por qué la actividad física ayuda a cuidarse |

<p align="center">
  <img src="docs/capturas/inicio.jpg" alt="Pantalla de inicio con Beto" width="150">
  <img src="docs/capturas/plato_saludable.jpg" alt="Minijuego del plato saludable" width="150">
  <img src="docs/capturas/glucosa.jpg" alt="Minijuego para chequear la glucosa" width="150">
  <img src="docs/capturas/presion.jpg" alt="Minijuego para controlar la presión" width="150">
  <img src="docs/capturas/movimiento.jpg" alt="Minijuego de movimiento" width="150">
</p>

Además:

- Música y efectos de sonido, con un botón para silenciarlos.
- Botón flotante de información.
- Textos en español e inglés.
- Pantalla de créditos con todo el equipo.

> La información de la aplicación es educativa y no reemplaza la orientación de un profesional de la salud.

## Tecnologías

- Kotlin 2.0 y Jetpack Compose con Material 3
- Navigation Compose para moverse entre pantallas
- Android 7.0 (API 24) o superior; compilada para API 36
- Gradle 8.13 y Android Gradle Plugin 8.13

## Estructura del proyecto

```
app/src/main/
├── java/com/sigmotoa/diabeto/
│   ├── MainActivity.kt
│   ├── navigation/      Navegación entre pantallas
│   ├── screens/         Menú, minijuegos y créditos
│   │   ├── info/        Información previa de cada minijuego
│   │   └── resultados/  Resultado de cada minijuego
│   ├── components/      Botón flotante de información y botón de silencio
│   ├── data/, model/    Alimentos del juego del plato
│   └── ui/theme/        Colores, tipografía y tema
├── java/audio/          Música y efectos de sonido
└── res/                 Imágenes, sonidos y textos en español e inglés
```

## Cómo ejecutarla

1. Clonar el repositorio:

   ```
   git clone https://github.com/rgilartp/Diabeto.git
   ```

2. Abrir la carpeta en Android Studio y esperar a que Gradle sincronice el proyecto.
3. Ejecutar la configuración `app` en un emulador o en un celular con Android 7.0 o superior.

También se puede generar el APK de prueba desde la terminal con `./gradlew assembleDebug` (en Windows, `gradlew.bat assembleDebug`). El APK queda en `app/build/outputs/apk/debug/`.

## Equipo

Desarrollado por un equipo de estudiantes de la Universidad Católica de Colombia, con estudiantes asociados del Tecnológico de Monterrey y la University of Florida, y el acompañamiento de consultores y tutores. Los nombres completos aparecen en la pantalla de créditos de la aplicación.

- **Rodolfo Gilart**: desarrollador.

## English summary

Diabeto is an educational Android app built with Kotlin and Jetpack Compose. Beto, a kidney with type 1 diabetes, teaches healthy habits through four mini-games: building a healthy plate, checking blood glucose, measuring blood pressure and staying active. It was developed in 2025 as a COIL project between Universidad Católica de Colombia, Tecnológico de Monterrey and the University of Florida, with all team collaboration in English. The app is available in Spanish and English.
