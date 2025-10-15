import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

import java.time.LocalDate;
import java.util.*;

import co.edu.uniquindio.poo.veterinariajavafx.viewcontroller.*;

public class ClinicaVeterinariaTest {

    private Propietario propietario1;
    private Propietario propietario2;
    private Perro perro;
    private Gato gato;
    private Ave ave;
    private Reptil reptil;
    private List<ConsultaVeterinaria> consultas;

    @BeforeEach
    public void setUp() {
        propietario1 = new Propietario("Juan Pérez", "3001234567", "Calle 10 #45", 5);
        propietario2 = new Propietario("Ana Ruiz", "3019991111", "Av. 7 #12", 8);

        perro = new Perro("P01", "Rocky", "Perro", "Labrador", 24, 20.0, propietario1, "Grande", "Avanzado", true);
        gato = new Gato("G01", "Misu", "Gato", "Siames", 96, 5.0, propietario2, true, 14, "Media");
        ave = new Ave("A01", "Piolin", "Ave", "Canario", 36, 0.2, propietario1, "Colorido", true, 20);
        reptil = new Reptil("R01", "Drako", "Reptil", "Iguana", 60, 4.0, propietario2, "Terrestre", 30.0, "Medio");

        consultas = new ArrayList<>();
    }

    @Test
    public void testCostoConsultaGeneralPerroJoven() {
        ConsultaVeterinaria consulta = new ConsultaVeterinaria("C001", LocalDate.now(), perro, "general", 50000);
        double costo = consulta.calcularCostoConsulta();
        assertEquals(50000, costo, 0.01, "El costo base de la consulta general para un perro joven debe ser 50000");
    }

    @Test
    public void testCostoUrgenciaGatoSenior() {
        ConsultaVeterinaria consulta = new ConsultaVeterinaria("C002", LocalDate.now(), gato, "urgencia", 50000);
        double costo = consulta.calcularCostoConsulta();
        assertTrue(costo > 50000, "Debe incluir recargos por edad senior y tipo urgencia");
    }


    @Test
    public void testDescuentoControlAveAdulta() {
        ConsultaVeterinaria consulta = new ConsultaVeterinaria("C003", LocalDate.now(), ave, "control", 40000);
        double costo = consulta.calcularCostoConsulta();
        assertTrue(costo < 40000, "Las aves adultas deben tener descuento en controles rutinarios");
    }

    @Test
    public void testCostoVacunacionReptilAdulto() {
        ConsultaVeterinaria consulta = new ConsultaVeterinaria("C004", LocalDate.now(), reptil, "vacunacion", 45000);
        double costo = consulta.calcularCostoConsulta();
        assertTrue(costo >= 45000, "Los reptiles adultos deben mantener o aumentar el costo por vacunación");
    }

    @Test
    public void testCalculoDosis() {
        double dosis = perro.calcularDosis(2.0); // 2 mg/kg
        assertEquals(40.0, dosis, 0.01, "La dosis debe ser peso × mgPorKg");
    }

    @Test
    public void testDosisInvalida() {
        assertThrows(IllegalArgumentException.class, () -> {
            perro.calcularDosis(-3.0);
        }, "Debe lanzar excepción si el parámetro es negativo");
    }

    @Test
    public void testProximaVacunacionPerro() {
        LocalDate proxima = perro.sugerirProximaVacunacion(LocalDate.of(2025, 1, 1));
        assertEquals(LocalDate.of(2026, 1, 1), proxima);
    }

    @Test
    public void testProximaVacunacionAve() {
        LocalDate proxima = ave.sugerirProximaVacunacion(LocalDate.of(2025, 1, 1));
        assertEquals(LocalDate.of(2025, 9, 1), proxima);
    }

    @Test
    public void testPrioridadUrgencia() {
        ConsultaVeterinaria consulta = new ConsultaVeterinaria("C009", LocalDate.now(), gato, "urgencia", 50000);
        assertEquals(1, consulta.calcularPrioridadAtencion());
    }

    @Test
    public void testRankingPropietarios() {
        consultas.add(new ConsultaVeterinaria("C010", LocalDate.now(), perro, "general", 50000));
        consultas.add(new ConsultaVeterinaria("C011", LocalDate.now(), ave, "control", 40000));
        consultas.add(new ConsultaVeterinaria("C012", LocalDate.now(), gato, "urgencia", 60000));
        consultas.add(new ConsultaVeterinaria("C013", LocalDate.now(), reptil, "vacunacion", 45000));
        consultas.add(new ConsultaVeterinaria("C014", LocalDate.now(), ave, "general", 40000));

        Map<Propietario, Integer> ranking = ConsultaVeterinaria.obtenerRankingPropietarios(consultas);
        Propietario top = ranking.entrySet().stream()
                .max(Map.Entry.comparingByValue())
                .get().getKey();

        assertEquals(propietario1, top, "El propietario con más consultas debe ser el #1");
    }
}
