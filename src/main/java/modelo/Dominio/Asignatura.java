
package modelo.Dominio;

public class Asignatura {

    // Atributos
    private String nivel;
    private String credito;
    private double hora_total;
    private String tipo_asignatura;
    private String area_formacion;

    // Constructor
    public Asignatura(
            String codigo,
            String nivel,
            String credito,
            double hora_total,
            String tipo_asignatura,
            String area_formacion) {

        // NOTA: codigo se recibe, pero no se almacena.
        // Revisar si debe enviarse a EntidadBase mediante 

        this.nivel = nivel;
        this.credito = credito;
        this.hora_total = hora_total;
        this.tipo_asignatura = tipo_asignatura;
        this.area_formacion = area_formacion;
    }

    // Getter de nivel
    public String getNivel() {
        return nivel;
    }

    // Setter de nivel
    public void setNivel(String nivel) {
        this.nivel = nivel;
    }

    // Getter de credito
    public String getCredito() {
        return credito;
    }

    // Setter de credito
    public void setCredito(String credito) {
        this.credito = credito;
    }

    // Getter de hora_total
    public double getHora_total() {
        return hora_total;
    }

    // Setter de hora_total
    public void setHora_total(double hora_total) {
        this.hora_total = hora_total;
    }

    // Getter de tipo_asignatura
    public String getTipo_asignatura() {
        return tipo_asignatura;
    }

    // Setter de tipo_asignatura
    public void setTipo_asignatura(String tipo_asignatura) {
        this.tipo_asignatura = tipo_asignatura;
    }

    // Getter de area_formacion
    public String getArea_formacion() { // CORREGIDO
        return area_formacion;
    }

    // Setter de area_formacion
    public void setArea_formacion(String area_formacion) { // CORREGIDO
        this.area_formacion = area_formacion; // CORREGIDO
    }

    // Métodos anteriores conservados por compatibilidad
    public String getTipo_area_formacion() {
        return area_formacion;
    }

    public void setTipo_area_formacion(String area_formacion) {
        this.area_formacion = area_formacion;
    }
}
