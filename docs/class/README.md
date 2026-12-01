# Clases de dominio (Sprint 2)

Cada uno sube aquí su clase de dominio en los tres lenguajes, cada versión en la carpeta de su lenguaje:

```
docs/class/
├── csharp/   → <Clase>.cs    (versión original en C#)
├── kotlin/   → <Clase>.kt    (data class transpilada a Kotlin)
└── java/     → <Clase>.java  (transpilada a Java)
```

Ejemplo con `Aviso`:

- `docs/class/csharp/Aviso.cs`
- `docs/class/kotlin/Aviso.kt`
- `docs/class/java/Aviso.java`

Normas:

- El nombre del archivo es el nombre de la clase, en singular y con la primera letra en mayúscula (`Gasto`, `Cuota`, `Incidencia`...).
- Cada uno sube solo su clase y no toca las de los demás.
- Cuando existan los proyectos de `backend/`, `frontend-wpf/` y `frontend-android/`, las clases se moverán a su proyecto.
