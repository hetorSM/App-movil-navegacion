# App-movil-navegacion
## Descripción

App-movil-navegacion es una aplicación Android que demuestra navegación entre pantallas (fragments/activities) y manejo de rutas dentro de una aplicación móvil. Está orientada a mostrar patrones comunes de navegación, paso de argumentos entre pantallas y uso de la barra de navegación.

## Qué hace

- Permite navegar entre varias pantallas utilizando el Navigation Component.
- Muestra ejemplos de navegación explícita e implícita (deep links/acciones).
- Pasa datos entre pantallas mediante argumentos seguros (Safe Args).
- Gestiona la pila de navegación y el comportamiento de la barra de retroceso.
- Contiene UI básica para ilustrar transiciones y estados.

## Características principales

- Navigation Component (NavController, NavHostFragment, Graph).
- Safe Args para transferencia segura de argumentos.
- Manejo de fragmentos y actividades.
- Ejemplos de acciones y destinos en el grafo de navegación.
- Soporte para configuraciones locales y rotación de pantalla.

## Requisitos

- Android Studio (versión recomendada: Arctic Fox o superior).
- JDK 11+.
- Gradle compatible con el proyecto.
- Dispositivo o emulador con Android API 21+.

## Instalación

1. Clona el repositorio:
    git clone <url-del-repositorio>
2. Abre el proyecto en Android Studio.
3. Sincroniza Gradle y espera a que se construyan los artefactos.
4. Ejecuta la app en un emulador o dispositivo.

## Uso

- Ejecuta la app y usa la interfaz para navegar entre pantallas.
- Observa cómo se transfieren argumentos entre destinos.
- Prueba la navegación hacia atrás y deep links si están configurados.

## Estructura del proyecto (resumen)

- app/src/main/java/... — código fuente (Activities, Fragments, ViewModels).
- app/src/main/res/navigation — grafos de navegación (nav_graph.xml).
- app/src/main/res/layout — layouts de pantallas.
- app/build.gradle — dependencias y configuración de Android.

## Tecnologías

- Kotlin/Java (según implementación).
- Android Jetpack: Navigation Component, ViewModel, LiveData.
- Gradle.
