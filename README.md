<img src="https://github.com/user-attachments/assets/7010b280-f622-4695-a3e3-9f3451059f31" align=right width="120px">

# NNCA
Creada por **los 3.1416/2/II**
- Eduardo Carreño
- Alexis Chacon



## Descripción general del prototipo
El prototipo demuestra la navegación simple en una aplicación de Android con un diseño **minimalista en modo oscuro**. La aplicación consta de una única actividad (`MainActivity`) que aloja un `NavHostFragment` para gestionar la navegación entre diferentes pantallas.

La navegación se implementa utilizando el componente de navegación de Android. El flujo de navegación se define en un gráfico de navegación (`nav_graph.xml`) y es el siguiente:

1.  La aplicación se inicia en una pantalla de menú principal (`mainMenuFragment`) con diseño minimalista oscuro.
2.  Desde el menú principal, el usuario puede navegar a dos pantallas de perfil diferentes:
    *   Perfil de Eduardo (`fragment_eduardo_profile`) - Con acento púrpura
    *   Perfil de Alexis (`fragment_alexis_profile`) - Con acento teal
    *   Peticiones HTTP (`fragment_http_requests`) - Con acento gris neutro

## Instrucciones básicas para ejecutar la app
1. Clona el repositorio.
2. Abre el proyecto en Android Studio.
3. Ejecuta la aplicación en un emulador o dispositivo físico.

## Demostración
<div align="center">
   <video src="https://github.com/user-attachments/assets/38897b29-b7ac-4b79-9c2f-d8e75d914fce">
</div>

