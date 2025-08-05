public class StringAnalyzer {

    public static String reverseString(String s1){
        StringBuilder sb= new StringBuilder(s1);
        return sb.reverse().toString();
    }

    public static void demonstrateStringMutability() {
        String str = "HDFC";
        StringBuilder sb = new StringBuilder("HDFC");
        StringBuffer sbf = new StringBuffer("HDFC");

        System.out.println("String is immutable: " + (str != sb.toString()));
        System.out.println("StringBuilder is mutable: " + sb.append(" Life"));
        System.out.println("StringBuffer is mutable: " + sbf.append(" Life"));
    }

    public static void compareStrings(String s1, String s2) {
        System.out.println("String Comparison: " + s1 + " equals " + s2 + " → " + s1.equals(s2));
        System.out.println("String Comparison: " + s1 + " compareTo " + s2 + " → " + s1.compareTo(s2));
    }

    public static void performStringOperations(String sample) {
        System.out.println("Character at index 3: " + sample.charAt(3));
        System.out.println("Substring from index 3: " + sample.substring(3));
        System.out.println("Index of 'D': " + sample.indexOf('D'));
    }
}
