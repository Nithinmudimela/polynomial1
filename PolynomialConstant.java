import java.io.*;
import java.math.BigInteger;
import java.nio.file.Files;
import java.nio.file.Paths;
import org.json.JSONObject;

public class PolynomialConstant {
    public static void main(String[] args) {
        try {
            // ---------- Step 1: Read JSON Input from file ----------
            // Place your JSON test case in input.json file
            String jsonText = new String(Files.readAllBytes(Paths.get("input.json")));

            // ---------- Step 2: Parse JSON ----------
            JSONObject obj = new JSONObject(jsonText);
            JSONObject keys = obj.getJSONObject("keys");

            int n = keys.getInt("n");
            int k = keys.getInt("k");

            System.out.println("n (roots count) = " + n);
            System.out.println("k (min required) = " + k);

            // ---------- Step 3: Multiply all roots ----------
            BigInteger product = BigInteger.ONE;

            for (String key : obj.keySet()) {
                if (!key.equals("keys")) {
                    JSONObject root = obj.getJSONObject(key);
                    int base = Integer.parseInt(root.getString("base"));
                    String valueStr = root.getString("value");

                    // Convert to decimal BigInteger
                    BigInteger rootValue = new BigInteger(valueStr, base);
                    product = product.multiply(rootValue);

                    System.out.println("Root " + key + " in base " + base + " = " + rootValue);
                }
            }

            // ---------- Step 4: Apply Vieta's theorem ----------
            BigInteger constant = (n % 2 == 0) ? product : product.negate();
            System.out.println("\nConstant term c = " + constant);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
