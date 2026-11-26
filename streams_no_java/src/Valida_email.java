import java.util.List;
import java.util.function.Predicate;

public class Valida_email {
    static void main() {
        Predicate<String> valida_email =
                (email -> !email.isBlank() && email.contains("@") && email.contains("."));
        List<String> emaillist = List.of("gfiauxreis@gmail.com","", "gfiauxreis@hotmail.com", "","");

        Predicate<String> isgmail = (email->email.contains("gmail.com"));

        Predicate<String> valida_gmail = valida_email.and(isgmail);

        emaillist = emaillist.stream().filter(valida_gmail).toList();
        for (String e : emaillist) {
            System.out.println(e);
        }

    }
}
