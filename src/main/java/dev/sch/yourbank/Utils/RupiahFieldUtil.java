package dev.sch.yourbank.Utils;

import javafx.scene.control.TextField;
import javafx.scene.control.TextFormatter;

import java.math.BigDecimal;
import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;
import java.util.function.UnaryOperator;

public class RupiahFieldUtil {

    private static final DecimalFormat rupiahFormat;

    static {
        DecimalFormatSymbols symbols = new DecimalFormatSymbols();
        symbols.setGroupingSeparator('.');
        symbols.setDecimalSeparator(',');
        rupiahFormat = new DecimalFormat("#,###", symbols);
    }

    public static void setRupiahFormat(TextField textField) {
        UnaryOperator<TextFormatter.Change> filter = change -> {
            if (change.isContentChange()) {
                String oldText = change.getControlText();
                int oldCaretPos = change.getCaretPosition();

                // Hapus titik lama
                String newTextRaw = change.getControlNewText().replace(".", "");

                // Cegah input non-digit
                if (!newTextRaw.matches("\\d*")) {
                    return null;
                }

                if (newTextRaw.isEmpty()) {
                    return change;
                }

                try {
                    long value = Long.parseLong(newTextRaw);
                    String formatted = rupiahFormat.format(value);

                    // Hitung selisih panjang string
                    int lengthDiff = formatted.length() - oldText.length();

                    // Ganti teks dengan yang terformat
                    change.setText(formatted);
                    change.setRange(0, oldText.length());

                    // Set caret ke posisi lama + selisih panjang
                    int newCaretPos = oldCaretPos + lengthDiff;
                    if (newCaretPos < 0) newCaretPos = 0;
                    if (newCaretPos > formatted.length()) newCaretPos = formatted.length();
                    change.selectRange(newCaretPos, newCaretPos);

                    return change;
                } catch (NumberFormatException e) {
                    return null;
                }
            }
            return change;
        };

        textField.setTextFormatter(new TextFormatter<>(filter));
    }

    public static long getNumericValue(TextField textField) {
        try {
            String raw = textField.getText().replace(".", "");
            if (raw.isEmpty()) return 0;
            return Long.parseLong(raw);
        } catch (NumberFormatException e) {
            return 0;
        }
    }

    public static BigDecimal getBigDecimalValue(TextField textField){
        return new BigDecimal(getNumericValue(textField));
    }
}
