import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

// ============================================================
// Aviso - clase de dominio de Comunify (Sprint 2)
// Autor: Gor Ghazaryan
// Transpilada de docs/class/csharp/Aviso.cs.
//
// En Java solo puede haber una clase pública por archivo, así que
// TipoAviso, Alcance y Destino van DENTRO de Aviso (Aviso.Alcance...).
//
// Los nombres de los enums se escriben igual en los tres lenguajes
// (Comunidad, Bloque...) para que los JSON de prueba sirvan para todos.
// Por eso no van en MAYÚSCULAS como es habitual en Java.
// ============================================================
public class Aviso {

    // Tipo de aviso (PROYECTO.md: avisos, comunicados y recordatorios de pago)
    public enum TipoAviso {
        Aviso,
        Comunicado,
        RecordatorioPago
    }
    
    // Nivel al que va dirigido un aviso
    public enum Alcance {
        Comunidad,  // todos los vecinos
        Bloque,     // los vecinos de un bloque
        Vivienda    // los vecinos de un piso concreto
    }

    // Un destino del aviso: a qué nivel va y a cuál.
    // idDestino es null cuando el alcance es Comunidad.
    public static class Destino {
        private Alcance alcance;
        private Integer idDestino;

        public Destino() { }

        public Destino(Alcance alcance, Integer idDestino) {
            this.alcance = alcance;
            this.idDestino = idDestino;
        }

        public Alcance getAlcance() { return alcance; }
        public void setAlcance(Alcance alcance) { this.alcance = alcance; }
        public Integer getIdDestino() { return idDestino; }
        public void setIdDestino(Integer idDestino) { this.idDestino = idDestino; }
    }
    

    
    private int id;                                       // lo genera la base de datos
    private int idCreador;                                // id del usuario que lo publica
    private String titulo = "";
    private String contenido = "";
    private TipoAviso tipo = TipoAviso.Aviso;
    private boolean destacado;                            // se muestra en el Panel de Inicio
    private List<String> adjuntos = new ArrayList<>();    // URLs de los archivos adjuntos
    
    // DESTINOS - por defecto el aviso va a TODOS los vecinos (Comunidad).
    // Un aviso puede ir a varios sitios a la vez (p. ej. bloques 3 y 4).
    //
    // CUIDADO al limitar los destinos:
    //   aviso.setDestinos(new ArrayList<>(List.of(...Bloque 3...)))  -> SUSTITUYE la lista: solo bloque 3 (correcto)
    //   aviso.getDestinos().add(...Bloque 3...)                      -> AÑADE a la lista: Comunidad + bloque 3, le llegaría a todos (incorrecto)

    private List<Destino> destinos = new ArrayList<>(List.of(new Destino(Alcance.Comunidad, null)));
    
    private LocalDateTime fechaCreacion = LocalDateTime.now();  // se rellena al crear el aviso
    private LocalDateTime fechaExpiracion;                      // null = no caduca
    

    
    public Aviso() { }
    
    

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public int getIdCreador() { return idCreador; }
    public void setIdCreador(int idCreador) { this.idCreador = idCreador; }

    public String getTitulo() { return titulo; }
    public void setTitulo(String titulo) { this.titulo = titulo; }

    public String getContenido() { return contenido; }
    public void setContenido(String contenido) { this.contenido = contenido; }

    public TipoAviso getTipo() { return tipo; }
    public void setTipo(TipoAviso tipo) { this.tipo = tipo; }

    public boolean isDestacado() { return destacado; }
    public void setDestacado(boolean destacado) { this.destacado = destacado; }

    public List<String> getAdjuntos() { return adjuntos; }
    public void setAdjuntos(List<String> adjuntos) { this.adjuntos = adjuntos; }

    public List<Destino> getDestinos() { return destinos; }
    public void setDestinos(List<Destino> destinos) { this.destinos = destinos; }

    public LocalDateTime getFechaCreacion() { return fechaCreacion; }
    public void setFechaCreacion(LocalDateTime fechaCreacion) { this.fechaCreacion = fechaCreacion; }

    public LocalDateTime getFechaExpiracion() { return fechaExpiracion; }
    public void setFechaExpiracion(LocalDateTime fechaExpiracion) { this.fechaExpiracion = fechaExpiracion; }
}

// Ejemplo: aviso solo para los bloques 3 y 4
//
// Aviso aviso = new Aviso();
// aviso.setIdCreador(1);
// aviso.setTitulo("Corte de agua");
// aviso.setContenido("El jueves de 9:00 a 13:00 no habrá agua.");
// aviso.setTipo(Aviso.TipoAviso.Aviso);
// aviso.setDestacado(true);
// aviso.setDestinos(new ArrayList<>(List.of(
//         new Aviso.Destino(Aviso.Alcance.Bloque, 3),
//         new Aviso.Destino(Aviso.Alcance.Bloque, 4))));
// aviso.setFechaExpiracion(LocalDateTime.of(2026, 12, 4, 13, 0));
//
// Filtrar los avisos que ve un vecino (como un WHERE de SQL):
//
// avisos.stream().filter(a -> a.getDestinos().stream().anyMatch(d ->
//         d.getAlcance() == Aviso.Alcance.Comunidad
//      || (d.getAlcance() == Aviso.Alcance.Bloque   && Integer.valueOf(vecino.getIdBloque()).equals(d.getIdDestino()))
//      || (d.getAlcance() == Aviso.Alcance.Vivienda && Integer.valueOf(vecino.getIdVivienda()).equals(d.getIdDestino()))))
//     .toList();
