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
    private RolUsuario _rol = RolUsuario.Vecino;

    [ObservableProperty]
    private bool _activo = true;

    [ObservableProperty]
    private DateOnly _fechaAlta = DateOnly.FromDateTime(DateTime.Today);
}
