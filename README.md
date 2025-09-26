# Nombre del proyecto
NNKC

# Nombre del equipo y sus integrantes
Los 3.1416/2/II
- Eduardo Carreño
- Alexis Chacon

# Descripción general del prototipo
El prototipo demuestra la navegación simple en una aplicación de Android. La aplicación consta de una única actividad (`MainActivity`) que aloja un `NavHostFragment` para gestionar la navegación entre diferentes pantallas.

La navegación se implementa utilizando el componente de navegación de Android. El flujo de navegación se define en un gráfico de navegación (`nav_graph.xml`) y es el siguiente:

1.  La aplicación se inicia en una pantalla de menú principal (`mainMenuFragment`).
2.  Desde el menú principal, el usuario puede navegar a dos pantallas de perfil diferentes:
    *   Perfil de Eduardo (`eduardoProfileFragment`)
    *   Perfil de Alexis (`alexisProfileFragment`)

# Instrucciones básicas para ejecutar la app
1. Clona el repositorio.
2. Abre el proyecto en Android Studio.
3. Ejecuta la aplicación en un emulador o dispositivo físico.
