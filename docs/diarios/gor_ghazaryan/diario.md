# Diario de Trabajo Individual
**Gor Ghazaryan**  
*2DAMB* · Rol H.A.D.A.: **Analista**

---

## Índice de Meses
* [Septiembre 2026](#septiembre-2026)
* [Octubre 2026](#octubre-2026)
* [Noviembre 2026](#noviembre-2026)
* [Diciembre 2026](#diciembre-2026)
* [Leyenda](#leyenda)

---

## Septiembre 2026

| Fecha | Sesión | Tareas Realizadas | Tiempo | Problemas Encontrados | Soluciones Aplicadas | Reflexión/Aprendizaje |
| :---: | :---: | :--- | :---: | :--- | :--- | :--- |
| 17/09 | :books: S1 | Test de roles H.A.D.A. para formar los equipos. | 25 min | - | - | Me tocó el rol de **Analista**: revisar y corregir más que construir. |
| 24/09 | :books: S2 | *Iniciándose con Git*: comandos básicos (`init`, `add`, `commit`, `status`, `log`). | 3 h | Muchos comandos nuevos de golpe. | Practicar cada comando en repositorios de prueba. | La base de todo lo demás; hay que tenerla clara. |
| 29/09 | :dart: S3 | *Git con GitHub*: clonar `proyecto-colaborativo`, crear `marco.md` en mi rama, fusionar con `main` y añadir la línea sobre Pull Requests. | 2 h | Primer contacto con ramas y merges de otros compañeros. | Hacer `pull` antes de fusionar mi rama. | Trabajar varios en el mismo repositorio obliga a actualizar siempre antes de subir. |

<br>

### Resumen del mes:
* **Total de horas:** 5 h 25 min
* **Principales logros:** Primeros commits y primera fusión de rama en el repositorio del equipo.
* **Área de mejora:** Soltura con los comandos de Git sin tener que consultarlos.
* **Próximos objetivos:** Trabajar con ramas y Pull Requests desde VS Code.

[Volver al índice](#índice-de-meses)

---

## Octubre 2026

| Fecha | Sesión | Tareas Realizadas | Tiempo | Problemas Encontrados | Soluciones Aplicadas | Reflexión/Aprendizaje |
| :---: | :---: | :--- | :---: | :--- | :--- | :--- |
| 08/10 | :books: S4 | *Git, GitHub y VS Code*: trabajo en ramas (`Izan`, `marco`) en `proyecto-colaborativo`, sección de hobbies en `marco.md` y merges. | 3 h | Varios merges entre ramas de compañeros a la vez. | Integrar la rama de `main` en la mía antes de subir. | VS Code agiliza mucho el ciclo `pull` → `commit` → `push`. |
| 13/10 | :dart: S5 | HADA Task Tracker (C#): creación de la clase `TaskItem` y esqueleto de `TaskManager`. Pull Request #2 fusionada en `main`. | 2 h | - | - | Separar las clases permite repartir el trabajo sin pisarse. |
| 22/10 | :warning: S6 | HADA: limpieza del repositorio (borrado de `bin/`, `obj/` y `Program` vacío) y diario de retrospectiva HADA. | 3 h | Se habían subido ficheros compilados por no tener un buen `.gitignore`. | Borrarlos del repositorio y usar el `.gitignore` del equipo. | El `.gitignore` tiene que estar en `main` antes de empezar a programar. |
| 25/10 | :bug: S7 | HADA: corrección de errores, integración de todas las funciones y testeo final. Capturas de funcionamiento para la entrega. | ~2 h | El programa no compilaba al juntar las partes. | Corregir los errores tras la integración y probar todas las opciones del menú. | Las estimaciones fueron cortas; las partes largas mejor entre dos personas. |
| 29/10 | :fire: S8 | **Comunify** – `PROYECTO.md`: apartado **Riesgos y mitigación** (12 riesgos técnicos y de equipo). | 3 h | No tenía claro qué apartado me tocaba. | Revisar el reparto en el chat del grupo y el documento: era el único apartado vacío y encaja con el rol de Analista. Redacción con apoyo de IA. | Apuntar la tarea en cuanto se reparte y no dejarla para el último día. |

<br>

### Resumen del mes:
* **Total de horas:** 13 h
* **Principales logros:**
  * Clase `TaskItem` del HADA Task Tracker integrada en `main` mediante Pull Request.
  * Apartado de riesgos del documento del proyecto Comunify.
* **Área de mejora:** Organización: empezar antes las tareas del grupo y confirmar el reparto.
* **Próximos objetivos:** Aprender Scrum y gestionar las tareas del proyecto con GitHub Projects.

[Volver al índice](#índice-de-meses)

---

## Noviembre 2026

| Fecha | Sesión | Tareas Realizadas | Tiempo | Problemas Encontrados | Soluciones Aplicadas | Reflexión/Aprendizaje |
| :---: | :---: | :--- | :---: | :--- | :--- | :--- |
| 05/11 | :books: S9 | Tutorial de Scrum y test de Scrum. | ~1 h | Muchos términos nuevos (Product Backlog, DoD, Velocity…). | Repasar el tutorial antes del test. | Scrum organiza el trabajo en sprints cortos con entregas revisables. |
| Nov. | :dart: S10 | *Hackathon Express de Redes Sociales* (campaña para una protectora con Scrum): títulos de Adoptar perro, Colaborador y Veterinario, y anuncio completo de Voluntariado. | ~2 h | Mantener el mismo estilo que los anuncios ya hechos por el equipo. | Usar las imágenes del equipo como referencia de formato y paleta. | Un buen gancho y una llamada a la acción clara pesan más que el texto largo. |
| Nov. | :dart: S11 | Actividad Scrum en clase con folio y pósits (backlog, sprints e incrementos). | ~2 h | - | - | Ver el tablero en físico ayuda a entender cómo se mueven las tareas. |
| 10/11 | :books: S12 | Práctica Scrum con GitHub Projects en mi organización: tipo de issue `User Story` y proyecto *SungJinBot* con la plantilla *Team planning*. | 2 h | Confundía **User Story** con **Task**. | Repasar la teoría: la US es lo que quiere el usuario («Como… quiero… para…»); la Task, el trabajo del equipo. | GitHub Projects permite llevar el tablero de Scrum junto al código. |
| 19/11 | :dart: S13 | **Comunify – Sprint 1 (Prototipado UI/UX)**: tarea 1.3, prompt de la pantalla **Chats** de la app móvil (issue #26). Dos pantallas: lista de los 4 canales fijos (Presidente, Bloque, Comunidad, Avisos) y conversación. | ~1 h | La issue no tenía descripción y no estaba claro qué incluir. | Basarme en el caso de uso *Sistema de Chats* de `PROYECTO.md` y en el boceto del equipo. | Partir del boceto común hace que todas las pantallas encajen. |
| 19/11 | :arrows_counterclockwise: S14 | Diario de trabajo: puesta al día de septiembre a noviembre, subida a `docs/diarios` del repositorio del proyecto. | ~1 h | El diario estaba sin empezar. | Reconstruir las sesiones a partir de mis commits, entregas y la retrospectiva HADA, siguiendo el formato del ejemplo de la profesora. | Hay que rellenarlo al acabar cada sesión, no al final. |

<br>

### Resumen del mes (parcial):
* **Total de horas:** ~9 h
* **Principales logros:**
  * Base de Scrum: roles, backlog, User Stories y sprints.
  * Prompt de la pantalla de Chats para el Sprint 1 de Comunify.
* **Área de mejora:** Diferenciar bien User Story y Task al planificar.
* **Próximos objetivos:** Sprint 2: modelo de dominio en C# y mocks.

[Volver al índice](#índice-de-meses)

---

## Diciembre 2026

| Fecha | Sesión | Tareas Realizadas | Tiempo | Problemas Encontrados | Soluciones Aplicadas | Reflexión/Aprendizaje |
| :---: | :---: | :--- | :---: | :--- | :--- | :--- |
| 01/12 | :dart: S15 | **Comunify – Sprint 2**: estudio con la profesora de la viabilidad técnica de las notificaciones y del alojamiento de la API y la base de datos en mi servidor privado de Oracle (Japón). Inicio de la data class `Aviso` en C#, Kotlin y Java. Estructura de `docs/class/` para las clases de dominio: una carpeta por lenguaje (`csharp/`, `kotlin/`, `java/`), donde cada uno sube su clase. | ~2 h | Para que las notificaciones funcionen, la app tiene que estar escuchando al servidor en segundo plano. No estaba decidido dónde iban las clases de dominio. | Contrastar las opciones con la profesora antes de programar y proponer mi servidor de Oracle para alojar la API y la base de datos. Crear en `main` la estructura `docs/class/<lenguaje>/<Clase>` mientras no existan los proyectos de código. | Comprobar la viabilidad técnica antes de programar evita rehacer trabajo. |
| 01/12 | :dart: S16 | **Comunify – Sprint 2**: diseño de la clase de dominio `Aviso` y versiones en C# (original), Kotlin (`data class`) y Java, con apoyo de IA. Campos: `Id`, `IdCreador`, `Titulo`, `Contenido`, `Tipo` (enum: aviso, comunicado o recordatorio de pago), `Destacado`, `Adjuntos`, `Destinos`, `FechaCreacion` y `FechaExpiracion`. Subida a `docs/class/` en mi rama y fusionada en `main`. | ~2 h | Un aviso puede ir a toda la comunidad, a un bloque o a un piso, y guardar una lista con todos los vecinos no sirve para los vecinos nuevos. | `Destinos` es una lista de `Destino` (alcance Comunidad, Bloque o Vivienda + id) que se filtra como un `WHERE` de SQL. Por defecto va a toda la comunidad, y en el código queda comentado que para limitarla hay que sustituir la lista, no añadir a ella. | Guardar el id del creador en vez del usuario entero evita repetir datos. Los enums se llaman igual en los tres lenguajes para que sirvan los mismos JSON. |
| 03/12 | :arrows_counterclockwise: S17 | **Comunify – Sprint 2** (mini sesión dentro de la hora de PMDM; la profesora es la misma y ese día se dedicó a ejercicios de PMDM): traer `main` a mi rama tras la reorganización de Izan, en la que `docs/class/` desaparece y cada `Aviso` pasa a la carpeta de código de su lenguaje (`frontend-wpf/`, `frontend-android/` y `backend-java/`). Creación de `AvisoMock` en C#, Kotlin y Java, con los mismos atributos y constructor que `Aviso`, para los mocks. Subida a mi rama y fusionada en `main`. | ~30 min | La estructura de `docs/class/` que propuse ya no se sigue. En `AvisoMock` no se ven declarados `TipoAviso`, `Alcance` ni `Destino`. | Merge de `main` en mi rama sin conflictos y `AvisoMock` junto a cada `Aviso`. `AvisoMock` reutiliza los tipos de `Aviso` porque, al estar declarados fuera de la clase, se pueden usar en todo el proyecto (en Java, como `Aviso.TipoAviso`, porque van dentro de la clase). | Igual que `UsuarioMock` en PMDM, la clase mock separa el modelo de la fuente de datos, aunque ahora tengan los mismos campos. Al cambiar el mock por la API, solo se toca la capa de datos. |
| 10/12 | :dart: S18 | **Comunify – Retrospectiva del Sprint 2 y planificación del Sprint 3** con el equipo, antes de empezar a trabajar. Reparto del Sprint 3 (pantallas Android con Jetpack Compose y Material 3): crear el proyecto (yo), organizar el GitHub Project (Izan) y las pantallas Registro (Andrea), Principal (Maryna), Chats (Lucas) e Historial (Marta). Norma del sprint: trabajar con commits y pull requests. | ~1 h | Quedaban errores del Sprint 2 por corregir. | Dedicar el primer día del Sprint 3 a corregirlos y dejar repartido el trabajo antes de programar. | Revisar el sprint anterior antes de planificar el siguiente evita arrastrar los mismos errores. |
| 10/12 | :fire: S19 | **Comunify – Sprint 3**: creación del proyecto Android `frontend-android/ProyectoComunify` a partir del ProyectoBase de PMDM y con su misma arquitectura (`models`, `data/mocks`, `di`, `ui/features`, `ui/composables`, `ui/navigation`, `ui/theme`, `ui/views`), con Hilt y Navigation Compose activados y una carpeta por pantalla. Integración de las clases de dominio y los mocks del Sprint 2. Tema con la paleta y la tipografía Inter de la guía de estilos e icono de la app con el logo. README con la estructura y qué se hace en cada sprint. `.gitignore` en la raíz para Android, Java (NetBeans) y WPF. Todo con apoyo de IA, subido a mi rama y fusionado en `main` con la PR #12. | ~1 h 30 min | `gradle init` no tiene plantilla de Android. Las clases del Sprint 2 tenían cada una un `package` distinto y `Usuario` llevaba anotaciones JPA que no compilan en Android. No había un `.gitignore` para las tres tecnologías. | Partir del ProyectoBase de PMDM, adaptado con la guía de clase. Mover las clases con `git mv` a `models/` y `data/mocks/` con un único paquete y quitar las anotaciones JPA de la versión Android. `.gitignore` con una sección por tecnología, con las reglas de .NET y Java limitadas a su carpeta, y probado con `git check-ignore`. | Dejar la estructura, el tema y el `.gitignore` preparados antes de que el equipo empiece evita que cada uno lo haga a su manera y los conflictos al fusionar. |

<br>

### Resumen del mes (parcial):
* **Total de horas:** ~7 h
* **Principales logros:**
  * Viabilidad de las notificaciones y del servidor revisada con la profesora.
  * Estructura de `docs/class/` para las clases de dominio en C#, Kotlin y Java (sustituida el 03/12 por las carpetas de código de cada lenguaje).
  * Clase de dominio `Aviso` y su `AvisoMock` en C#, Kotlin y Java, en `main`.
  * Proyecto Android del equipo creado y en `main` (PR #12), con la arquitectura de PMDM, el tema de la guía de estilos y el `.gitignore` del repositorio.
* **Área de mejora:** Rellenar el diario al acabar cada sesión.
* **Próximos objetivos:** Evaluaciones individuales de los sprints 1 y 2. Proponer al equipo la navegación y los componentes comunes del Sprint 3. DaoMock y Repository de `Aviso` en el Sprint 4.

[Volver al índice](#índice-de-meses)

---

## Leyenda

:fire: Muy productiva · :warning: Bloqueos · :dart: Objetivo concreto · :arrows_counterclockwise: Refactoring/mejoras · :bug: Debugging · :books: Aprendizaje
