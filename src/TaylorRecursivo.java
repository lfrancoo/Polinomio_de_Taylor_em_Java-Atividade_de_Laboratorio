import javax.swing.JOptionPane;

public class TaylorRecursivo {

    public static void main(String[] args) {
        double graus = Double.parseDouble(JOptionPane.showInputDialog("Digite o ângulo em graus:"));

        // conversão manual para radianos (sem Math)
        double pi = 3.141592653589793;
        double x = graus * (pi / 180);

        int termos = 10; // número de termos da série

        double resultado = taylorSenoRec(x, 0, termos);

        JOptionPane.showMessageDialog(null,
                "Seno aproximado de " + graus + "° = " + resultado);
    }

    // ---------------- POTÊNCIA RECURSIVA ----------------
    public static double potenciaRec(double base, int expoente) {
        if (expoente == 0)
            return 1;
        if (expoente < 0)
            return 1 / potenciaRec(base, -expoente); // trata expoente negativo
        return base * potenciaRec(base, expoente - 1);
    }

    // ---------------- FATORIAL RECURSIVO ----------------
    public static double fatorialRec(int n) {
        if (n == 0 || n == 1)
            return 1;
        return n * fatorialRec(n - 1);
    }

    // ---------------- TAYLOR RECURSIVO ----------------
    public static double taylorSenoRec(double x, int n, int termos) {
        // condição de parada
        if (n == termos)
            return 0;

        // termo atual da série: ((-1)^n * x^(2n+1)) / (2n+1)!
        double termo = (potenciaRec(-1, n) * potenciaRec(x, 2 * n + 1)) / fatorialRec(2 * n + 1);

        // soma recursiva: termo atual + próximos termos
        return termo + taylorSenoRec(x, n + 1, termos);
    }
}