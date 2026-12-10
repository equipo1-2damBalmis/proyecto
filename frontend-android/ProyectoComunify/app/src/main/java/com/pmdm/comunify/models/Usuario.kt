import jakarta.persistence.Column
import jakarta.persistence.Entity
import jakarta.persistence.EnumType
import jakarta.persistence.Enumerated
import jakarta.persistence.GeneratedValue
import jakarta.persistence.GenerationType
import jakarta.persistence.Id
import jakarta.persistence.Table
import java.time.LocalDate

@Entity
@Table(name = "usuarios")
data class Usuario(
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    val id: Int = 0,

    @Column(name = "nombre_completo", nullable = false, length = 120)
    val nombreCompleto: String = "",

    @Column(nullable = false, unique = true, length = 150)
    val email: String = "",

    @Column(length = 20)
    val telefono: String? = null,

    @Column(length = 50)
    val vivienda: String? = null,

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 20)
    val rol: Rol = Rol.VECINO,

    @Column(nullable = false)
    val activo: Boolean = true,

    @Column(name = "fecha_alta", nullable = false)
    val fechaAlta: LocalDate = LocalDate.now()
) {
    enum class Rol {
        VECINO,
        PRESIDENTE,
        ADMINISTRADOR
    }

    fun tienePermisosGestion(): Boolean =
        activo && (rol == Rol.ADMINISTRADOR || rol == Rol.PRESIDENTE)

    fun darDeBaja(): Usuario = copy(activo = false)

    fun reactivar(): Usuario = copy(activo = true)
}