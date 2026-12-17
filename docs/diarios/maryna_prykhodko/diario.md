# Diario de Trabajo Individual
**Maryna Prykhodko**  
*2DAMB*

---

## Índice de Meses
* [Octubre 2026](#octubre-2026)
* [Noviembre 2026](#noviembre-2026)
* [Diciembre 2026](#diciembre-2026)

---

## Octubre 2026

| Fecha | Sesión | Tareas Realizadas | Tiempo | Problemas Encontrados | Soluciones Aplicadas | Reflexión/Aprendizaje |
| :---: | :---: | :--- | :---: | :--- | :--- | :--- |
| 15/10 | S1 | Clonación del repositorio base, configuración inicial del entorno de desarrollo C# y análisis de requisitos. | 1.5 h | No se encontraba el repositorio inicial por falta de permisos en la organización. | El gestor del equipo otorgó acceso de colaborador y se configuraron credenciales. | Importancia de comprobar los accesos antes de arrancar el sprint para no demorar el inicio. |
| 20/10 | S2 | T2: Implementación del menú de consola interactivo y flujo de añadir tarea (`TaskItem`). | 2.5 h | Incompatibilidad de tipos al usar expresión `switch` para métodos `void` y errores con `int.Parse`. | Sustitución por `switch` tradicional con sentencias `case` y lectura segura mediante `int.TryParse`. | Es fundamental separar la lectura y validación de consola de la lógica de negocio. |
| 23/10 | S3 | T3 y T5: Soporte en la lógica de listar tareas y marcar tareas como completadas. | 2.0 h | Pérdida de estado en memoria por instanciar la lista dentro del método en lugar de a nivel de clase. | Refactorización de la colección `ListaTareas` como variable estática de clase. | Prestar atención al alcance (*scope*) y ciclo de vida de los datos en memoria. |
| 25/10 | S4 | Integración en Git, subida de rama remota, resolución de conflictos y apertura de Pull Request. | 3.0 h | Error `fatal: not a git repository`, ausencia de `.gitignore` en `main` que subió `bin/obj` y conflictos al fusionar. | Creación y posicionamiento en la ruta correcta, preparación del `.gitignore` y resolución manual de conflictos en VS Code antes del merge. | La integración continua y el `.gitignore` son críticos; resolver problemas de Git llevó más tiempo que programar en C#. |

<br>

### Resumen del mes:
* **Total de horas:** 9 h
* **Principales logros:**
  * Implementación completa del menú por consola y el registro de nuevas tareas en C#.
  * Superación de incidencias de Git, subida exitosa de rama y apertura de Pull Request revisada.
* **Área de mejora:** Dominio avanzado de Git/GitHub (manejo preventivo de ramas, comandos locales y `.gitignore`).
* **Próximos objetivos:** Modularizar la aplicación separando servicios de presentación y preparar la persistencia JSON/SQL.

[Volver al índice](#índice-de-meses)

---

## Noviembre 2026

| Fecha | Sesión | Tareas Realizadas | Tiempo | Problemas Encontrados | Soluciones Aplicadas | Reflexión/Aprendizaje |
| :---: | :---: | :--- | :---: | :--- | :--- | :--- |
| 03/11 | S5 | Práctica de metodología SCRUM en equipo y creación de un proyecto de prueba para aplicar la dinámica de sprints. | 2.0 h | Dificultad inicial para estimar tiempos y dividir tareas de forma equilibrada entre los roles del equipo. | Definición clara de criterios de aceptación y división del trabajo en tareas pequeñas y medibles. | Practicar SCRUM en un proyecto de prueba facilita la coordinación antes de abordar el desarrollo real. |
| 12/11 | S6 | Preparación y redacción de prompts detallados para el prototipado de pantallas del proyecto Comunify. | 2.0 h | Ambigüedad en las primeras descripciones visuales, provocando elementos desalineados o etiquetas genéricas. | Estructuración detallada por contenedores, jerarquía clara y fijación exacta de los textos de la interfaz. | Un prompt bien estructurado y sin ambigüedades reduce iteraciones y mantiene la coherencia visual entre vistas. |
| 17/11 | S7 | Reparto de las clases del modelo de dominio entre los miembros del equipo y estudio del uso de la IA aplicada al desarrollo. | 2.0 h | Posibles solapamientos en atributos y relaciones entre clases asignadas a distintos compañeros. | Revisión conjunta de la estructura del dominio y definición de convenciones comunes antes de apoyarnos en IA. | La IA agiliza la generación y adaptación de código, pero requiere una arquitectura previa bien definida por el equipo. |

<br>

### Resumen del mes:
* **Total de horas:** 6 h
* **Principales logros:**
  * Aplicación práctica de la metodología SCRUM mediante un proyecto de entrenamiento en equipo.
  * Elaboración de prompts estructurados para el prototipado UI/UX del proyecto Comunify.
  * Reparto organizado de las clases del modelo de dominio e integración responsable de herramientas de IA.
* **Área de mejora:** Afinar la precisión en las especificaciones técnicas compartidas entre los distintos módulos del equipo.
* **Próximos objetivos:** Desarrollar las clases asignadas del modelo de dominio, preparar datos mock y avanzar en las pantallas de la aplicación.

[Volver al índice](#índice-de-meses)

---

## Diciembre 2026

| Fecha | Sesión | Tareas Realizadas | Tiempo | Problemas Encontrados | Soluciones Aplicadas | Reflexión/Aprendizaje |
| :---: | :---: | :--- | :---: | :--- | :--- | :--- |
| 01/12 | S8 | Reajuste del reparto de clases del modelo de dominio en equipo, asignación de nueva clase y definición de sus atributos, tipos de datos y relaciones. | 2.0 h | Necesidad de adaptar las responsabilidades entre clases tras reorganizar la estructura del proyecto. | Revisión conjunta de la estructura del proyecto. | Mantener el modelo de dominio flexible y bien documentado antes de codificar evita refactorizaciones costosas más adelante. |
| 10/12 | S9 | Retrospectiva del Sprint 2 y daily para planificar el trabajo de hoy, el Sprint 3 (pantallas móviles con la paleta de colores definida, Jetpack Compose y Material 3) y repartir tareas. Descarga del proyecto creado en el repo con el `.gitignore` e inicio de mi tarea: crear la vista de la Screen principal de la app (pendiente de terminar). | 2.0 h | Errores del grupo en la gestión de commits y Pull Requests (cada uno subía lo suyo sin revisión) y un error propio en el nombre de un archivo de clase. | Acordamos asignar los Pull Requests a dos compañeros para revisarlos y hacer commits correctamente. Corregí el nombre del archivo de clase y empecé a desarrollar la Screen principal sobre el proyecto descargado. | La retrospectiva sirve para detectar fallos de flujo a tiempo; revisar los Pull Requests entre compañeros y cuidar los nombres de archivos mejora la calidad del trabajo en equipo. |
| 17/12 | S10 | Realizamos la daily del equipo para organizar el trabajo, terminé de crear la vista de la pantalla Principal de la app móvil (con Jetpack Compose, Material 3 y el tema del proyecto) y subí el logo de la aplicación a los recursos (`res/drawable`). Después comprobé que toda mi parte funcionara y se viera correctamente, y preparé el Pull Request para la revisión de mis compañeros. | 2.0 h | Pequeñas dudas al integrar la vista con el tema global del proyecto (`ui/theme`) y un fallo al intentar iniciar sesión para hacer el push desde el botón de Android Studio. | Adapté los componentes para reutilizar directamente `Theme` y los mocks disponibles, subí el código y el logo por terminal a mi rama `Maryna`, y verifiqué en GitHub que el Pull Request incluyera correctamente todos mis archivos. | Comprobar tanto el resultado visual en el Preview como los archivos y recursos incluidos en el Pull Request garantiza que mi parte esté correcta y facilita la integración con el resto del equipo. |

<br>

### Resumen del mes:
- **Total de horas:** 6.0 h
- **Principales logros:** Reajuste del modelo de dominio, mejora del flujo de trabajo en Git tras la retrospectiva del Sprint 2 e implementación completa de la vista de la pantalla Principal en Android (con Jetpack Compose, Material 3, integración con el tema global, mocks y subida del logo a `res/drawable`), dejándola lista en Pull Request.
- **Área de mejora:** Mantener la disciplina en la revisión de Pull Requests, cuidar los nombres de archivos desde el inicio y aprovechar directamente los recursos globales del proyecto (`ui/theme`) para evitar retrabajo.
- **Próximos objetivos:** Integrar la pantalla Principal en la navegación de la aplicación junto con las vistas del resto del equipo y conectar los datos con los repositorios y mocks definitivos.

[Volver al índice](#índice-de-meses)