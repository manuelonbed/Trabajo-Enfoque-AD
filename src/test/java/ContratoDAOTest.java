import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.w3c.dom.Document;

import java.math.BigDecimal;
import java.sql.*;
import java.time.LocalDateTime;
import java.util.ArrayList;

import static org.junit.jupiter.api.Assertions.*;

public class ContratoDAOTest {
    private final ContratoDAO contratoDAO = new ContratoDAO();
    private final DbConexion db = new DbConexion();
    private final DomParser dp = new DomParser();


    @BeforeEach
    void borrarTabla() throws Exception {
        try (Connection cn = db.empezarConexion();
             Statement stmt = cn.createStatement()) {
            stmt.executeUpdate("DROP TABLE IF EXISTS CONTRATOS");
        }
    }

    @Test
    void crearTablaLaCreaVacia() throws Exception {
        contratoDAO.crearTabla();
        try (Connection cn = db.empezarConexion();
             Statement stmt = cn.createStatement();
             ResultSet result = stmt.executeQuery("SELECT COUNT(*) FROM CONTRATOS")) {
            assertTrue(result.next());
            assertEquals(0, result.getInt(1));
        }
    }

    @Test
    void insertarBatchFilasInsertaTodasLasFilas() throws Exception {
        contratoDAO.crearTabla();

        Document documento = dp.cargarArchivo("contratos.xml");
        ArrayList<Contrato> contactos = dp.extrarDatos(documento);
        contratoDAO.insertarBatchFilas(contactos);

        try (Connection cn = db.empezarConexion();
            Statement stmt = cn.createStatement();
            ResultSet result = stmt.executeQuery("SELECT COUNT(*) FROM CONTRATOS")) {
            assertTrue(result.next());
            assertEquals(50, result.getInt(1));
        }

    }

    @Test
    void insertarNIFDuplicadoSoloGuardaElPrimero() throws Exception {
        contratoDAO.crearTabla();

        Contrato c1 = new Contrato(
                "B00000000", "Empresa Uno", "Suministros", "Compra de material",
                LocalDateTime.of(2025, 1, 15, 10, 0), new BigDecimal("1500.00"),
                "Empresa Uno, Empresa Dos", "Suministro");

        Contrato c2 = new Contrato(
                "B00000000", "Empresa Dos", "Servicios", "Mantenimiento",
                LocalDateTime.of(2025, 2, 20, 12, 30), new BigDecimal("2300.50"),
                "Empresa Dos", "Servicio");

        ArrayList<Contrato> duplicados = new ArrayList<>();

        duplicados.add(c1);
        duplicados.add(c2);

        contratoDAO.insertarBatchFilas(duplicados);
        try (Connection cn = db.empezarConexion();
             Statement stmt = cn.createStatement();
             ResultSet result = stmt.executeQuery("SELECT COUNT(*) FROM CONTRATOS")) {
            assertTrue(result.next());
            assertEquals(1, result.getInt(1));
        }

        contratoDAO.eliminar("B00000000");
    }


}
