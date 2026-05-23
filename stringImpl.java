public class stringImpl {
    public static void main(String[] args) {
        String name = "niku";
        StringBuilder sb1 = new StringBuilder("niku");
        StringBuilder sb2 = new StringBuilder("niku");
        System.out.println("Stringbuilder  :" + sb1 );
        sb2.append("2004");
        System.out.println("string after append :" + sb2);
    }
}
