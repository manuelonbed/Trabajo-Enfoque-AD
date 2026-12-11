import org.junit.jupiter.api.Test;
import org.w3c.dom.Document;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;

import static org.junit.jupiter.api.Assertions.*;


public class DomParserTest {
    private final DomParser dp = new DomParser();

    @Test
    void archivoInexistenteLanzaIOException() {
        assertThrows(IOException.class,
                () -> dp.cargarArchivo("noexiste.xml"));
    }
    @Test
    void cargarArchivoDevuelveDoc() throws Exception{
        Document doc = dp.cargarArchivo("src/test/resources/contratos.xml");
        assertNotNull(doc);
        assertEquals("contratos", doc.getDocumentElement().getTagName());
    }

    @Test
    void extraerDatosDevuelveTodosLosContratos() throws Exception {
        Document doc = dp.cargarArchivo("src/test/resources/contratos.xml");
        ArrayList<Contrato> contratos = dp.extrarDatos(doc);
        assertEquals(50, contratos.size());
    }

    @Test
    void eliminarNodoNoDejaNingunNodo() throws Exception {
        Document doc = dp.cargarArchivo("src/test/resources/contratos.xml");
        dp.eliminarNodo(doc, "tipoContrato");
        assertEquals(0, doc.getElementsByTagName("tipoContrato").getLength());
    }

    @Test
    void crearDocumentoGuardaElArchivoSinElNodo() throws Exception {
        // Carga la ruta en archivo
        File archivo = new File("src/test/resources/nuevosContratos.xml");
        // Elimina el archivo de pruebas anteriores
        archivo.delete();

        Document doc = dp.cargarArchivo("src/test/resources/contratos.xml");
        dp.eliminarNodo(doc, "tipoContrato");
        dp.crearDocumento(doc, "src/test/resources/nuevosContratos.xml");

        assertTrue(archivo.exists());

        // Cargar el nuevo archivo
        Document docNuevo = dp.cargarArchivo("src/test/resources/nuevosContratos.xml");
        // Comprobar que el nuevo archivo no tiene el nodo tipoContrato
        assertEquals(0, docNuevo.getElementsByTagName("tipoContrato").getLength());

    }
}
