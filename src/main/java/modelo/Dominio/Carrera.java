package modelo.Dominio;


public class Carrera {

    // Declaración de los atributos (en el mismo orden que en Entidades.json)
    private String codigo;
    private String especialidad;
    private String facultad;
    private String descripcion;
    private String titulo_otorgado;
    private String total_creditos;
    private String modalidad;

    // Constructor
    public Carrera(String codigo, String especialidad, String facultad,
            String descripcion, String titulo_otorgado,
            String total_creditos, String modalidad) {

        this.codigo = codigo;
	this.especialidad = especialidad;
        this.facultad = facultad;
        this.descripcion = descripcion;
        this.titulo_otorgado = titulo_otorgado;
        this.total_creditos = total_creditos;
        this.modalidad = modalidad;
    }

    // Getters y Setters (no se repiten id ni codigo porque ya se heredan de EntidadBase)
    public String getCodigo(){
	return codigo;
    }
    public void setCodigo(String codigo){
	this.codigo = codigo;
    }

    public String getEspecialidad() {
        return especialidad;
    }

    public void setEspecialidad(String especialidad) {
        this.especialidad = especialidad;
    }

    public String getFacultad() {
        return facultad;
    }

    public void setFacultad(String facultad) {
        this.facultad = facultad;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public String getTitulo_otorgado() {
        return titulo_otorgado;
    }

    public void setTitulo_otorgado(String titulo_otorgado) {
        this.titulo_otorgado = titulo_otorgado;
    }

    public String getTotal_creditos() {
        return total_creditos;
    }

    public void setTotal_creditos(String total_creditos) {
        this.total_creditos = total_creditos;
    }

    public String getModalidad() {
        return modalidad;
    }

    public void setModalidad(String modalidad) {
        this.modalidad = modalidad;
    }

}
