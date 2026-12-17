public enum RolUsuario
{
    Vecino,
    Presidente,
    Administrador
}

public partial class Usuario : ObservableObject
{
    [ObservableProperty]
    private int _id;

    [ObservableProperty]
    private string _nombreCompleto = string.Empty;

    [ObservableProperty]
    private string _email = string.Empty;

    [ObservableProperty]
    private string? _telefono;

    [ObservableProperty]
    private string? _vivienda;

    [ObservableProperty]
    [NotifyPropertyChangedFor(nameof(TienePermisosGestion))]
    private RolUsuario _rol = RolUsuario.Vecino;

    [ObservableProperty]
    [NotifyPropertyChangedFor(nameof(TienePermisosGestion))]
    private bool _activo = true;

    [ObservableProperty]
    private DateOnly _fechaAlta = DateOnly.FromDateTime(DateTime.Today);

    public bool TienePermisosGestion =>
        Activo && (Rol == RolUsuario.Administrador || Rol == RolUsuario.Presidente);

    public void DarDeBaja() => Activo = false;

    public void Reactivar() => Activo = true;
}