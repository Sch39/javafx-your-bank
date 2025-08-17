package dev.sch.yourbank.Utils;

import javafx.beans.binding.Bindings;
import javafx.beans.binding.StringBinding;
import javafx.beans.property.ObjectProperty;
import javafx.beans.value.ObservableValue;

import java.math.BigDecimal;
import java.text.NumberFormat;
import java.util.Locale;

public class CurrencyFormatter {
    private static final NumberFormat rupiahFormat = NumberFormat.getCurrencyInstance(Locale.of("id", "ID"));

    public static StringBinding asRupiah(ObjectProperty<BigDecimal> balanceProperty){
        return Bindings.createStringBinding(() -> {
            if (balanceProperty.get() == null)
                return "Rp0,00";

            return rupiahFormat.format(balanceProperty.get());
        }, balanceProperty);
    }

    public static StringBinding asRupiah(ObservableValue<BigDecimal> balanceProperty) {
        return Bindings.createStringBinding(() -> {
            BigDecimal value = balanceProperty.getValue();
            if (value == null)
                return "Rp0,00";

            return rupiahFormat.format(value);
        }, balanceProperty);
    }
}
