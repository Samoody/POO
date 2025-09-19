public class Recursivas {

    public static int somaDigitos(int n) {
        n = Math.abs(n);
        if (n == 0) return 0;
        return (n % 10) + somaDigitos(n / 10);
    }

    public static long potencia(long base, int exp) {
        if (exp < 0) throw new IllegalArgumentException("Expoente negativo não suportado.");
        if (exp == 0) return 1;
        return base * potencia(base, exp - 1);
    }

    public static String inverterString(String s) {
        if (s == null || s.length() <= 1) return (s == null) ? null : s;
        return inverterString(s.substring(1)) + s.charAt(0);
    }

    public static int maiorElemento(int[] arr) {
        if (arr == null || arr.length == 0) throw new IllegalArgumentException("Array vazio.");
        return maiorElementoRec(arr, arr.length);
    }
    private static int maiorElementoRec(int[] arr, int n) {
        if (n == 1) return arr[0];
        return Math.max(arr[n-1], maiorElementoRec(arr, n-1));
    }

    public static int somaArray(int[] arr) {
        if (arr == null) return 0;
        return somaArrayRec(arr, arr.length);
    }
    private static int somaArrayRec(int[] arr, int n) {
        if (n == 0) return 0;
        return arr[n-1] + somaArrayRec(arr, n-1);
    }

    public static boolean ehPalindromo(String s) {
        if (s == null) return false;
        String limp = s.replaceAll("\s+", "").toLowerCase();
        return ehPalindromoRec(limp, 0, limp.length()-1);
    }
    private static boolean ehPalindromoRec(String s, int i, int j) {
        if (i >= j) return true;
        if (s.charAt(i) != s.charAt(j)) return false;
        return ehPalindromoRec(s, i+1, j-1);
    }

    public static int mdc(int a, int b) {
        a = Math.abs(a); b = Math.abs(b);
        if (b == 0) return a;
        return mdc(b, a % b);
    }

    public static int contarPares(int[] arr) {
        if (arr == null) return 0;
        return contarParesRec(arr, arr.length);
    }
    private static int contarParesRec(int[] arr, int n) {
        if (n == 0) return 0;
        int c = (arr[n-1] % 2 == 0) ? 1 : 0;
        return c + contarParesRec(arr, n-1);
    }

    public static int somaNaturais(int n) {
        if (n < 0) throw new IllegalArgumentException("n deve ser >= 0");
        if (n == 0) return 0;
        return n + somaNaturais(n - 1);
    }

    public static String decimalParaBinario(int n) {
        if (n < 0) throw new IllegalArgumentException("Somente não-negativos.");
        if (n == 0) return "0";
        return decimalParaBinarioRec(n);
    }
    private static String decimalParaBinarioRec(int n) {
        if (n == 0) return "";
        return decimalParaBinarioRec(n / 2) + (n % 2);
    }

    public static void main(String[] args) {
        System.out.println("1. somaDigitos(1234) = " + somaDigitos(1234));
        System.out.println("2. potencia(2,5) = " + potencia(2,5));
        System.out.println("3. inverterString('java') = " + inverterString("java"));
        int[] arr = {3, 8, 1, 6, 2, 9};
        System.out.println("4. maiorElemento = " + maiorElemento(arr));
        System.out.println("5. somaArray = " + somaArray(arr));
        System.out.println("6. ehPalindromo('radar') = " + ehPalindromo("radar"));
        System.out.println("7. mdc(48, 18) = " + mdc(48, 18));
        System.out.println("8. contarPares = " + contarPares(arr));
        System.out.println("9. somaNaturais(10) = " + somaNaturais(10));
        System.out.println("10. decimalParaBinario(25) = " + decimalParaBinario(25));
    }
}
