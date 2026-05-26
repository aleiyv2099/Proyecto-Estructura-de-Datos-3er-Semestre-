package Controlador;

public class Datos {
    private String nombres;
    private String sexo;
    private String edad;

    public Datos(String nombres) {
        this.nombres = nombres;
    }

    public Datos() {
    }

    public String getNombres() {
        return nombres;
    }

    public void setNombres(String nombres) {
        this.nombres = nombres;
    }

    public String getSexo() {
        return sexo;
    }

    public void setSexo(String sexo) {
        this.sexo = sexo;
    }

    public String getEdad() {
        return edad;
    }

    public void setEdad(String edad) {
        this.edad = edad;
    }

    @Override
    public String toString() {
        return nombres;
    }
}
