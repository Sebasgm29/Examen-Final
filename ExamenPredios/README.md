# Examen Final - Búsqueda de predios (Catastro de Antioquia)

Aplicación Java (Swing) con arquitectura MVC.

- `modelos/Predio`: datos de un predio (NPN, municipio, dirección, ficha).
- `servicios/PredioServicio`: carga el archivo plano.
- `servicios/OrdenamientoServicio`: ordenamiento por Mezcla (recursivo).
- `servicios/BusquedaServicio`: búsqueda binaria por prefijo.
- `servicios/CronometroServicio`: mide el tiempo.
- `vistas/PredioVista`: ventana. `controladores/PredioControlador`: une todo.

Ejecutar: abrir esta carpeta en VS Code, abrir `src/App.java` y pulsar Run.
