package proiect.data;

import java.util.UUID;

/// Date de test reutilizabile in scenariile de UI si API.
public class TestData {

    public static final String CUSTOMER_EMAIL = "customer@practicesoftwaretesting.com";
    public static final String CUSTOMER_PASSWORD = "welcome01";

    public static final String ADMIN_EMAIL = "admin@practicesoftwaretesting.com";
    public static final String ADMIN_PASSWORD = "welcome01";

    public static final String NON_EXISTENT_EMAIL = "nobody.qa@example.invalid";


    public static final String DEFAULT_PASSWORD = "V8x@QaTester#2026";

    public static final String DOB = "1995-05-20";
    public static final String HOUSE_NUMBER = "42";
    public static final String STREET = "Strada Testelor 10";
    public static final String CITY = "Bucharest";
    public static final String STATE = "Bucharest";
    public static final String COUNTRY_CODE = "RO";
    public static final String POSTCODE = "010101";
    public static final String PHONE = "0712345678";

    public static final String BANK_NAME = "ING Bank";
    public static final String ACCOUNT_NAME = "QA Tester";
    public static final String ACCOUNT_IBAN = "49000759384000";

    ///  Creaza o adresa de email aleatorie folosind din UUID doar primele 8 caractere.
    public static String uniqueEmail() {
        return "qa.user." + UUID.randomUUID().toString().substring(0, 8) + "@mailinator.com";
    }
}
