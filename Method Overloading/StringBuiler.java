public class StringBuiler {
    public static void main(String[] args) {
        String name = "Chak de india!";
        StringBuilder sb = new StringBuilder();
        for(int i = 0; i<name.length();i++){
            char ch = name.charAt(i);
            if(ch =='A' || ch == 'a'||ch=='e'||ch=='E'||ch== 'i' || ch == 'I' || ch== 'O' || ch == 'o'||ch =='U' || ch == 'u' ){
                continue;
            }
            else{
                sb.append(ch);
            }
        }
        System.out.println(sb);
    }
}
