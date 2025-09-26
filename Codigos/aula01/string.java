public class string {
    public static void main(String[] args) {
        String s1 = "ricardo";
        String s2 = "Ricardo";

        if (s1.equals(s2)) {
        System.out.println("igual");
        } else {
        System.out.println("diferente");
        }

        if (s1.equalsIgnoreCase(s2)) { // ignora maiusculo/minusculo
        System.out.println("igual");
        } else {
        System.out.println("diferente");
        }

        System.out.println(s1.length()); // tamanho da string

        String a = "Bem-vindo";
        System.out.println(a.substring(0,3)); // pega a substring que vai da casa 0 até a casa (3-1)
    }
}
