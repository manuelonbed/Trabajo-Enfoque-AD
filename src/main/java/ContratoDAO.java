import java.math.BigDecimal;
import java.sql.*;
import java.time.LocalDateTime;
import java.util.ArrayList;

public class ContratoDAO {
    private final DbConexion db = new DbConexion();

    public void crearTabla(){
            try (Connection cn = db.empezarConexion();
                 Statement stmt = cn.createStatement()) {

                stmt.executeUpdate("CREATE TABLE IF NOT EXISTS CONTRATOS"
                        + "("
                        + " NIF varchar(20) NOT NULL,"
                        + " ADJUDICATARIO varchar(150) NOT NULL,"
                        + " objetoGenerico varchar(150),"
                        + " OBJETO text,"
                        + " fechaAdjudicacion timestamp,"
                        + " IMPORTE numeric(15, 2),"
                        + " proveedoresConsultados text,"
                        + " tipoContrato varchar(50),"
                        + " PRIMARY KEY (NIF)"
                        + ")");

            } catch (SQLException e) {
                throw new RuntimeException(e);
            }
        }


    public void insertarFila(Contrato contrato) {
        try (Connection cn = db.empezarConexion();
             PreparedStatement pstmt = cn.prepareStatement("INSERT IGNORE INTO CONTRATOS(NIF, ADJUDICATARIO, objetoGenerico, OBJETO, fechaAdjudicacion," +
                     " IMPORTE, proveedoresConsultados, tipoContrato) "

                     + "VALUES (?, ?, ?, ?, ?, ?, ?, ?)")) {

            pstmt.setString(1, contrato.getNif());
            pstmt.setString(2, contrato.getAdjudicatario());
            pstmt.setString(3, contrato.getObjetoGenerico());
            pstmt.setString(4, contrato.getObjeto());
            pstmt.setObject(5, contrato.getFechaAdjudicacion());
            pstmt.setBigDecimal(6, contrato.getImporte());
            pstmt.setString(7, contrato.getProveedoresConsultados());
            pstmt.setString(8, contrato.getTipoContrato());

            pstmt.executeUpdate();

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }


    public void insertarBatchFilas(ArrayList<Contrato> contratos) {

        try (Connection cn = db.empezarConexion();
        PreparedStatement pstmt = cn.prepareStatement("INSERT IGNORE INTO CONTRATOS(NIF, ADJUDICATARIO, objetoGenerico, OBJETO, fechaAdjudicacion," +
                " IMPORTE, proveedoresConsultados, tipoContrato) "

                + "VALUES (?, ?, ?, ?, ?, ?, ?, ?)")) {
            cn.setAutoCommit(false);
           try {
               for (Contrato c : contratos) {
                   pstmt.setString(1, c.getNif());
                   pstmt.setString(2, c.getAdjudicatario());
                   pstmt.setString(3, c.getObjetoGenerico());
                   pstmt.setString(4, c.getObjeto());
                   pstmt.setObject(5, c.getFechaAdjudicacion());
                   pstmt.setBigDecimal(6, c.getImporte());
                   pstmt.setString(7, c.getProveedoresConsultados());
                   pstmt.setString(8, c.getTipoContrato());
                   pstmt.addBatch();
               }

               pstmt.executeBatch();
               cn.commit();

           } catch (SQLException e) {
               cn.rollback();
           }

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }


    public ArrayList<Contrato> leerTodosContratos() {

        ArrayList<Contrato> contratos = new ArrayList<>();
        try (Connection cn = db.empezarConexion();
             PreparedStatement pstmt = cn.prepareStatement("SELECT NIF, ADJUDICATARIO, objetoGenerico, OBJETO, fechaAdjudicacion," +
                     " IMPORTE, proveedoresConsultados, tipoContrato FROM CONTRATOS"
                    )) {


            ResultSet result = pstmt.executeQuery();
            while (result.next()) {
                contratos.add(extraerContrato(result));
            }
            return contratos;


        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }


    public Contrato leer(String nif) {

        try (Connection cn = db.empezarConexion();
             PreparedStatement pstmt = cn.prepareStatement("SELECT NIF, ADJUDICATARIO, objetoGenerico, OBJETO, fechaAdjudicacion," +
                     " IMPORTE, proveedoresConsultados, tipoContrato FROM CONTRATOS"
                     + " WHERE NIF=?")) {

            pstmt.setString(1, nif);
            ResultSet result = pstmt.executeQuery();
            if (result.next()) {
                return extraerContrato(result);
            }
            return null;
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public Contrato extraerContrato(ResultSet result) throws SQLException {

                String nifResultado = result.getString("NIF");
                String adjudicatario = result.getString("ADJUDICATARIO");
                String objetoGenerico = result.getString("objetoGenerico");
                String objeto = result.getString("OBJETO");
                LocalDateTime fechaAdjudicacion = result.getObject("fechaAdjudicacion", LocalDateTime.class);
                BigDecimal importe = result.getBigDecimal("IMPORTE");
                String proveedoresConsultados = result.getString("proveedoresConsultados");
                String tipoContrato = result.getString("tipoContrato");
                return new Contrato(
                        nifResultado,
                        adjudicatario,
                        objetoGenerico,
                        objeto,
                        fechaAdjudicacion,
                        importe,
                        proveedoresConsultados,
                        tipoContrato
                );

    }

    public boolean actualizar(String nif, String adjudicatario, String objetoGenerico, String objeto,
                              LocalDateTime fechaAdjudicacion, BigDecimal importe,
                              String proveedoresConsultados, String tipoContrato) {

        try (Connection cn = db.empezarConexion();
             PreparedStatement pstmt = cn.prepareStatement(
                     "UPDATE CONTRATOS SET "
                             + "ADJUDICATARIO = COALESCE(?, ADJUDICATARIO), "
                             + "objetoGenerico = COALESCE(?, objetoGenerico), "
                             + "OBJETO = COALESCE(?, OBJETO), "
                             + "fechaAdjudicacion = COALESCE(?, fechaAdjudicacion), "
                             + "IMPORTE = COALESCE(?, IMPORTE), "
                             + "proveedoresConsultados = COALESCE(?, proveedoresConsultados), "
                             + "tipoContrato = COALESCE(?, tipoContrato) "
                             + "WHERE NIF = ?")) {


            pstmt.setString(1, adjudicatario);
            pstmt.setString(2, objetoGenerico);
            pstmt.setString(3, objeto);
            pstmt.setObject(4, fechaAdjudicacion);
            pstmt.setBigDecimal(5, importe);
            pstmt.setString(6, proveedoresConsultados);
            pstmt.setString(7, tipoContrato);
            pstmt.setString(8, nif);

            return pstmt.executeUpdate() > 0;

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public boolean eliminar(String nif) {
        try (Connection cn = db.empezarConexion();
             PreparedStatement pstmt = cn.prepareStatement("DELETE FROM CONTRATOS WHERE NIF = ?")) {
            pstmt.setString(1, nif);
            return pstmt.executeUpdate() > 0;
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }
}






