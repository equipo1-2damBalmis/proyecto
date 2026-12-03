import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

// ============================================================
// AvisoMock - clase para los mocks de Aviso (Sprint 2)
// Autor: Gor Ghazaryan
// Transpilada de frontend-wpf/AvisoMock.cs.
// Mismos atributos y constructor que Aviso. Usa TipoAviso, Alcance
// y Destino, que están anidados en Aviso (Aviso.TipoAviso...).
// ============================================================
public class AvisoMock {

    private int id;                                       // lo genera la base de datos
    private int idCreador;                                // id del usuario que lo publica
    private String titulo = "";
    private String contenido = "";
    private Aviso.TipoAviso tipo = Aviso.TipoAviso.Aviso;
    private boolean destacado;                            // se muestra en el Panel de Inicio
    private List<String> adjuntos = new ArrayList<>();    // URLs de los archivos adjuntos

    // DESTINOS - por defecto el aviso va a TODOS los vecinos (Comunidad).
    // Un aviso puede ir a varios sitios a la vez (p. ej. bloques 3 y 4).
    //
    // CUIDADO al limitar los destinos:
    //   aviso.setDestinos(new ArrayList<>(List.of(...Bloque 3...)))  -> SUSTITUYE la lista: solo bloque 3 (correcto)
    //   aviso.getDestinos().add(...Bloque 3...)                      -> AÑADE a la lista: Comunidad + bloque 3, le llegaría a todos (incorrecto)
    private List<Aviso.Destino> destinos = new ArrayList<>(List.of(new Aviso.Destino(Aviso.Alcance.Comunidad, null)));

    private LocalDateTime fechaCreacion = LocalDateTime.now();  // se rellena al crear el aviso
    private LocalDateTime fechaExpiracion;                      // null = no caduca

    public AvisoMock() { }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public int getIdCreador() { return idCreador; }
    public void setIdCreador(int idCreador) { this.idCreador = idCreador; }

    public String getTitulo() { return titulo; }
    public void setTitulo(String titulo) { this.titulo = titulo; }

    public String getContenido() { return contenido; }
    public void setContenido(String contenido) { this.contenido = contenido; }

    public Aviso.TipoAviso getTipo() { return tipo; }
    public void setTipo(Aviso.TipoAviso tipo) { this.tipo = tipo; }

    public boolean isDestacado() { return destacado; }
    public void setDestacado(boolean destacado) { this.destacado = destacado; }

    public List<String> getAdjuntos() { return adjuntos; }
    public void setAdjuntos(List<String> adjuntos) { this.adjuntos = adjuntos; }

    public List<Aviso.Destino> getDestinos() { return destinos; }
    public void setDestinos(List<Aviso.Destino> destinos) { this.destinos = destinos; }

    public LocalDateTime getFechaCreacion() { return fechaCreacion; }
    public void setFechaCreacion(LocalDateTime fechaCreacion) { this.fechaCreacion = fechaCreacion; }

    public LocalDateTime getFechaExpiracion() { return fechaExpiracion; }
    public void setFechaExpiracion(LocalDateTime fechaExpiracion) { this.fechaExpiracion = fechaExpiracion; }
}
