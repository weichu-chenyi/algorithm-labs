import java.math.BigInteger;
public class M11 {
    static String convert(String value,int from,int to) {
        if(from<2||from>36||to<2||to>36)throw new IllegalArgumentException();
        return new BigInteger(value,from).toString(to);
    }
    public static void main(String[] args) throws Exception {
        System.out.println(convert("ff",16,2));
    }
}
