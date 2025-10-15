package co.edu.uniquindio.poo.veterinariajavafx.model;
//hola
public abstract class Mascota {
    protected String id;
    protected String nombre;
    protected String raza;
    protected int edadMeses;
    protected double peso;
    protected CategoriaEdad categoriaEdad;
    protected Propietario propietario;

//------------------ CONSTRUCTOR ------------------------
public Mascota(String id, String nombre, String raza, int edadMeses, double peso,
               CategoriaEdad categoriaEdad, Propietario propietario) {
    this.id = id;
    this.nombre = nombre;
    this.raza = raza;
    this.edadMeses = edadMeses;
    this.peso = peso;
    this.categoriaEdad = categoriaEdad;
    this.propietario = propietario;
}
//------------------ GET AND SET ------------------------
    public String getId() {
        return id;
    }

    public String getNombre() {
        return nombre;
    }
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getRaza() {
        return raza;
    }
    public void setRaza(String raza) {
        this.raza = raza;
    }

    public int getEdadMeses() {
        return edadMeses;
    }
    public void setEdadMeses(int edadMeses) {
        this.edadMeses = edadMeses;
    }

    public double getPeso() {
        return peso;
    }
    public void setPeso(double peso) {
        this.peso = peso;
    }

    public CategoriaEdad getCategoriaEdad() {
        return categoriaEdad;
    }
    public void setCategoriaEdad(CategoriaEdad categoriaEdad) {
        this.categoriaEdad = categoriaEdad;
    }

    public Propietario getPropietario() {
        return propietario;
    }
    public void setPropietario(Propietario propietario) {
        this.propietario = propietario;
    }


//------------------ METODOS ------------------------
    public abstract String getEspecie();


    public CategoriaEdad obtenerCategoriaEdad() {
        if (edadMeses < 12) {
            return CategoriaEdad.CACHORRO_JOVEN;
        } else if (edadMeses < 84) {
            return CategoriaEdad.ADULTO;
        } else {
            return CategoriaEdad.SENIOR;
        }
    }

    //------------------ TO STRING ------------------------
    @Override
    public String toString(){
        return "Mascota {\n Nombre: " + nombre + "\n Especie: " + "\n Raza: " + raza + "\n Edad: " + edadMeses + "\n Id: " + id + "\n Dueño: " + propietario.getNombre() + "\n" + "}";
    }

    public double calcularDosis(double mgPorKg) {
        if (mgPorKg <= 0) {
            throw new IllegalArgumentException("La dosis por kilo debe ser positiva");
        }
        return peso * mgPorKg;
    }

    public LocalDate sugerirProximaVacunacion(LocalDate ultimaVacuna) {
        String especie = this.getEspecie().toLowerCase();
        switch (especie) {
            case "perro":
            case "gato":
                return ultimaVacuna.plusMonths(12);
            case "ave":
                return ultimaVacuna.plusMonths(8);
            case "reptil":
                return ultimaVacuna.plusMonths(18);
            default:
                return ultimaVacuna.plusMonths(12);
        }
    }

    public String getCategoriaEdad() {
        if (edadMeses < 24) return "joven";
        else if (edadMeses < 96) return "adulto";
        else return "senior";
    }


    public double especieRecargo() {
        return (especie.equalsIgnoreCase("ave") || especie.equalsIgnoreCase("reptil")) ? 1.10 : 1.0;
    }


}

