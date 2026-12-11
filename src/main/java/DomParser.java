import org.w3c.dom.Document;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;
import org.xml.sax.SAXException;

import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;
import javax.xml.parsers.ParserConfigurationException;
import javax.xml.transform.*;
import javax.xml.transform.dom.DOMSource;
import javax.xml.transform.stream.StreamResult;
import java.io.File;
import java.io.IOException;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.LinkedHashMap;


public class DomParser {

    public Document cargarArchivo(String ruta) throws ParserConfigurationException, IOException, SAXException {
        DocumentBuilderFactory factoria = DocumentBuilderFactory.newInstance();
        DocumentBuilder constructor = factoria.newDocumentBuilder();
        File fichero = new File(ruta);
        return constructor.parse(fichero);
    }

    public ArrayList<Contrato> extrarDatos(Document documento) {
        Node elementoRaiz = documento.getDocumentElement();
        NodeList hijos = elementoRaiz.getChildNodes();

        ArrayList<Contrato> listaContactos = new ArrayList<>();

        for (int i = 0; i < hijos.getLength(); i++) {
            NodeList hijosdeContrato;
            LinkedHashMap<String, String> contratoActual = new LinkedHashMap<>();

            if (hijos.item(i).getNodeType() != Node.ELEMENT_NODE) {
                continue;
            }

            Node contrato = hijos.item(i);
            hijosdeContrato = contrato.getChildNodes();

            for (int j = 0; j < hijosdeContrato.getLength(); j++) {

                Node hijo = hijosdeContrato.item(j);
                if (hijo.getNodeType() != Node.ELEMENT_NODE) {
                    continue;
                }
                contratoActual.put(hijo.getNodeName(),  hijo.getTextContent());
            }
            listaContactos.add(new Contrato(contratoActual.get("nif"), contratoActual.get("adjudicatario"),
                    Utilidades.stringVacioANull(contratoActual.get("objetoGenerico")), Utilidades.stringVacioANull(contratoActual.get("objeto")), LocalDateTime.parse(contratoActual.get("fechaAdjudicacion")), Utilidades.parseImporte(contratoActual.get("importe")),
                    Utilidades.stringVacioANull(contratoActual.get("proveedoresConsultados")), Utilidades.stringVacioANull(contratoActual.get("tipoContrato"))));

        }

        return listaContactos;
    }

    public void eliminarNodo(Document documento, String nombreNodo) {
        Node elementoRaiz = documento.getDocumentElement();
        NodeList hijos = elementoRaiz.getChildNodes();

        for (int i = 0; i < hijos.getLength(); i++) {
            NodeList hijosdeContrato;
            if (hijos.item(i).getNodeType() != Node.ELEMENT_NODE) {
                continue;
            }
            Node contrato = hijos.item(i);
            hijosdeContrato = contrato.getChildNodes();
            for (int j = 0; j < hijosdeContrato.getLength(); j++) {
                Node hijoActual = hijosdeContrato.item(j);
                Node anterior = hijoActual.getPreviousSibling();

                if (hijoActual.getNodeType() != Node.ELEMENT_NODE) {
                    continue;
                }
                if (hijoActual.getNodeName().equals(nombreNodo)){
                    contrato.removeChild(hijoActual);
                    if (anterior != null && anterior.getNodeType() == Node.TEXT_NODE
                            && anterior.getTextContent().trim().isEmpty()) {
                        contrato.removeChild(anterior);
                    }
                    break;
                }
            }

        }
    }

    public void crearDocumento(Document documento, String nuevoDoc){
        documento.setXmlStandalone(true);
        TransformerFactory tf = TransformerFactory.newInstance();
        Transformer transformer = null;
        try {
            transformer = tf.newTransformer();
            DOMSource source = new DOMSource(documento);
            StreamResult resultado = new StreamResult(new File(nuevoDoc));

            transformer.transform(source, resultado);

        } catch (TransformerException e) {
            throw new RuntimeException(e);
        }
    }

}
