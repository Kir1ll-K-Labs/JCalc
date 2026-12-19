
import com.kir1llklabs.jcalc.formula.Formula;
import com.kir1llklabs.jcalc.interfaces.formattable.string.parameters.Notations;
import com.kir1llklabs.jcalc.interfaces.formattable.string.parameters.StringFormatParameters;

public class Main {

    public static void main(String[] args) {
        Formula a = new Formula("(2+2)*(2+2)");

        String responceText = a.formatString(StringFormatParameters.getBuilder().setParsingNotation(Notations.POSTFIX).build());
        System.out.println(responceText);
        
    }
}
