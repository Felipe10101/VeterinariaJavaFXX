package co.edu.uniquindio.poo.veterinariajavafx.model;
import java.time.LocalDate;


public class Consulta {
    private String numeroConsulta;
    private LocalDate Fecha;

    private Mascota mascota;
    private TipoConsulta tipoConsulta;

//------------------ CONSTRUCTOR ------------------------
    public Consulta(String numeroConsulta, LocalDate fecha, Mascota mascota, TipoConsulta tipoConsulta) {
        this.numeroConsulta = numeroConsulta;
        Fecha = fecha;
        this.mascota = mascota;
        this.tipoConsulta = tipoConsulta;
    }
//------------------ GET AND SET ------------------------
    public String getNumeroConsulta() {
        return numeroConsulta;
    }

    public LocalDate getFecha() {
        return Fecha;
    }

    public Mascota getMascota() {
        return mascota;
    }
    public void setMascota(Mascota mascota) {
        this.mascota = mascota;
    }

    public TipoConsulta getTipoConsulta() {
        return tipoConsulta;
    }
    public void setTipoConsulta(TipoConsulta tipoConsulta) {
        this.tipoConsulta = tipoConsulta;
    }


    public double calcularCostoConsulta() {
        double costo = valorBase;

        // Recargo por especie
        String especie = mascota.getEspecie().toLowerCase();
        if (especie.equals("ave") || especie.equals("reptil")) {
            costo *= 1.10; // +10%
        }

        // Recargo por edad senior
        if (mascota.getCategoriaEdad().equals("senior")) {
            costo *= 1.15; // +15%
        }

        // Tipo de consulta
        switch (tipoConsulta.toLowerCase()) {
            case "urgencia":
                costo *= 1.50; // +50%
                break;
            case "control":
                if (especie.equals("ave")) costo *= 0.90; // descuento aves
                break;
            case "vacunacion":
                costo *= 1.05; // pequeño incremento
                break;
        }

        return costoFinal = costo;
    }
    public int calcularPrioridadAtencion() {
        switch (tipoConsulta.toLowerCase()) {
            case "urgencia":
                return 1;
            case "general":
                return 2;
            case "control":
                return 3;
            case "vacunacion":
                return 4;
            default:
                return 5;
        }
    }

    public static Map<Propietario, Integer> obtenerRankingPropietarios(List<ConsultaVeterinaria> consultas) {
        Map<Propietario, Integer> conteo = new HashMap<>();
        for (ConsultaVeterinaria c : consultas) {
            Propietario p = c.getMascota().getPropietario();
            conteo.put(p, conteo.getOrDefault(p, 0) + 1);
        }
        return conteo;
    }

}
