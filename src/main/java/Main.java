import org.w3c.dom.Document;
import org.xml.sax.SAXException;

import javax.xml.parsers.ParserConfigurationException;
import java.io.IOException;
import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {

        DomParser dp = new DomParser();
        ContratoDAO dao = new ContratoDAO();
        try {
            Document documento = dp.cargarArchivo("contratos.xml");
            ArrayList<Contrato> contactos = dp.extrarDatos(documento);
            dao.crearTabla();
            dao.insertarBatchFilas(contactos);
            dp.eliminarNodo(documento, "tipoContrato");
            dp.crearDocumento(documento, "nuevoDocumento.xml");
        }
        catch (ParserConfigurationException e) {
            throw new RuntimeException(e);
        } catch (IOException e) {
            throw new RuntimeException(e);
        } catch (SAXException e) {
            throw new RuntimeException(e);
        }
    }
}
