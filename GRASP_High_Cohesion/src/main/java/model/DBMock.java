package model;

import java.util.HashMap;
import java.util.Map;

public class DBMock {

    // cada produto possui: descrição, preço, estoque
    private final static Map<String, String[]> products = new HashMap<>();

    private final static Map<String, Payment> payments = new HashMap<>();

    static {
        products.put("pn", new String[]{"Pileco Nobre", "30", "50"});          // estoque 50
        products.put("fm", new String[]{"Feijão", "25", "20"});               // estoque 20
        products.put("ms", new String[]{"Macarrão Santa Amália", "8", "100"});// estoque 100

        payments.put("cc", new CreditCard(5));
        payments.put("dc", new DebitCard(0));
        payments.put("pc", new Cash(5.0));
    }

    public static String[] selectProduct(String code) {
        return products.get(code);
    }

    // pega estoque atual
    public static int getStock(String code) {
        String[] data = products.get(code);
        return Integer.parseInt(data[2]);
    }

    // atualiza estoque
    public static void updateStock(String code, int newStock) {
        String[] data = products.get(code);
        data[2] = String.valueOf(newStock);
    }

    public static Payment selectPayment(String code) {
        return payments.get(code);
    }
}
