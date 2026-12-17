public class XadrezTest {
    public static void main(String[] args) {
        int[] esperados = {20, 400, 8902, 197281};
        for (int nivel = 1; nivel <= esperados.length; nivel++) {
            int total = perft(Xadrez.Posicao.inicial(), nivel);
            int esperado = esperados[nivel - 1];
            if (total != esperado) {
                throw new AssertionError("perft(" + nivel + "): esperado " + esperado
                        + ", obtido " + total);
            }
            System.out.println("perft(" + nivel + ") = " + total);
        }
    }

    // Conta sequências legais de um número fixo de lances individuais.
    private static int perft(Xadrez.Posicao posicao, int nivel) {
        var movimentos = Xadrez.movimentosLegais(posicao);
        if (nivel == 1) {
            return movimentos.size();
        }
        int total = 0;
        for (var movimento : movimentos) {
            total += perft(posicao.aplicar(movimento), nivel - 1);
        }
        return total;
    }
}
