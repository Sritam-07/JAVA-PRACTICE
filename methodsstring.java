public class methodsstring {
    public static void main(String[]args){
        String phrase = "Sritam Das";
        System.out.println(phrase.toUpperCase());
        System.out.println(phrase.toLowerCase());
        System.out.println(phrase.length());
        System.out.println(phrase.charAt(5));
        System.out.println(phrase.indexOf("a"));
        System.out.println(phrase.lastIndexOf("a"));
        System.out.println(phrase.substring(0,phrase.lastIndexOf("s")));
        System.out.println(phrase.contains("Das"));

    }
}
