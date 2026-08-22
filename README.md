# PvzWiki 🧟‍♂️🌱

Aplicación móvil nativa para Android diseñada para la visualización, filtrado y consulta estructurada de datos del juego Plants vs Zombies. El objetivo principal de este proyecto fue dominar el desarrollo UI moderno con Jetpack Compose y la arquitectura limpia en Android.

## 📐 Arquitectura y Decisiones de Diseño

El proyecto está estructurado bajo el patrón de arquitectura **MVVM (Model-View-ViewModel)** para asegurar la separación de responsabilidades y facilitar el testing:

- **UI Layer (Views):** Construida 100% de forma declarativa con Jetpack Compose, utilizando estados reactivos para actualizar la interfaz ante cambios de datos.
- **Domain Layer (ViewModels):** Encargada de gestionar el estado de la UI y conectar la vista con los repositorios de datos de forma segura frente a cambios de configuración (rotación de pantalla).
- **Data Layer (Repositories):** Punto único de acceso a datos que decide si la información se consume de manera local o mediante peticiones de red.

## 🛠️ Stack Tecnológico

- **Kotlin:** Lenguaje principal de desarrollo.
- **Jetpack Compose:** Toolkit moderno para la interfaz de usuario nativa.
- **Coroutines & Flow:** Para el manejo asíncrono y reactivo de datos en segundo plano.
- **MySQL / Cloud Database:** Conexión con base de datos remota para el almacenamiento persistente de la información.

## 🚀 Cómo ejecutar el proyecto localmente

1. Clona este repositorio:
   ```bash
   git clone https://github.com/NaibafGP/PvzWiki.git
