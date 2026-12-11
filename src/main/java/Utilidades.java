import java.math.BigDecimal;

public class Utilidades {
    public static BigDecimal parseImporte(String importe) {
        if (importe == null) {
            return null;
        }
        String nuevoImporte = importe.replaceAll("[^0-9,]", "").replace(",", ".");
        if (nuevoImporte.isEmpty()) {
            return null;
        }
        return new BigDecimal(nuevoImporte);
    }

    public static String stringVacioANull(String s) {
        if (s.isEmpty()) {
            return null;
        }
        return s;
    }
}
