package modelo.Dominio;

// Clase padre abstracta para todas las entidades del sistema
public abstract class EntidadBase {

    // Contador compartido para generar identificadores
    private static int contadorIds = 0;

    // Atributos
    private int id;
    private String codigo;

    // Constructor
    public EntidadBase(String codigo) {
        this.id = ++contadorIds;
        setCodigo(codigo);
    }

    // Actualiza el contador al cargar registros existentes
    public static void actualizarContador(int ultimoIdRegistrado) {
        if (ultimoIdRegistrado > contadorIds) {
            contadorIds = ultimoIdRegistrado;
        }
    }

    // Getter del ID
    public int getId() {
        return id;
    }

    // Setter del ID
    public void setId(int id) {
        if (id <= 0) {
            throw new IllegalArgumentException(
                "El ID debe ser mayor que cero."
            );
   