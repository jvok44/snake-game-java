import java.util.ArrayList;

import org.jline.terminal.Terminal;
import org.jline.terminal.TerminalBuilder;

public class Program {

    public static void main(String[] args) throws Exception {

        // Cria o terminal do JLine
        Terminal terminal = TerminalBuilder.builder()
                .system(true)
                .build();

        terminal.enterRawMode();

        ArrayList<Posicao> cobra = new ArrayList<>();

        char[][] mapa = new char[15][30];

        // Cobra começa no meio
        cobra.add(new Posicao(7, 15));

        // Posição da maçã
        int linhaMaca = 5;
        int colunaMaca = 20;

        int pontuacao = 0;

        char direcao = 'D';

        boolean jogando = true;

        while (jogando) {

            /*
             * Verifica se alguma tecla foi pressionada.
             * available() não fica esperando.
             */
            if (terminal.reader().ready()) {

                int tecla = terminal.reader().read();

                if (tecla == 'w' || tecla == 'W') {
                    direcao = 'W';
                }

                if (tecla == 's' || tecla == 'S') {
                    direcao = 'S';
                }

                if (tecla == 'a' || tecla == 'A') {
                    direcao = 'A';
                }

                if (tecla == 'd' || tecla == 'D') {
                    direcao = 'D';
                }

                // ESC para sair
                if (tecla == 27) {
                    jogando = false;
                    break;
                }
            }

            // Pega a cabeça
            Posicao cabeca = cobra.get(0);

            int novaLinha = cabeca.linha;
            int novaColuna = cabeca.coluna;

            // Calcula o movimento
            if (direcao == 'W') {
                novaLinha--;
            }

            if (direcao == 'S') {
                novaLinha++;
            }

            if (direcao == 'A') {
                novaColuna--;
            }

            if (direcao == 'D') {
                novaColuna++;
            }

            // Colisão com a parede
            if (novaLinha < 0 ||
                novaLinha >= mapa.length ||
                novaColuna < 0 ||
                novaColuna >= mapa[0].length) {

                jogando = false;
                break;
            }

            // Verifica colisão com o próprio corpo
            boolean bateu = false;

            for (Posicao p : cobra) {

                if (p.linha == novaLinha &&
                    p.coluna == novaColuna) {

                    bateu = true;
                    break;
                }
            }

            if (bateu) {
                jogando = false;
                break;
            }

            // Cria a nova cabeça
            Posicao novaCabeca =
                    new Posicao(novaLinha, novaColuna);

            // Coloca a nova cabeça no começo
            cobra.add(0, novaCabeca);

            // Verifica se comeu a maçã
            if (novaLinha == linhaMaca &&
                novaColuna == colunaMaca) {

                pontuacao++;

                // Nova posição da maçã
                linhaMaca =
                        (int) (Math.random() * mapa.length);

                colunaMaca =
                        (int) (Math.random() * mapa[0].length);

            } else {

                // Não comeu → remove a cauda
                cobra.remove(cobra.size() - 1);
            }

            // Limpa o terminal
            terminal.writer().print("\033[H\033[2J");
            terminal.writer().flush();

            // Limpa o mapa
            for (int i = 0; i < mapa.length; i++) {

                for (int j = 0; j < mapa[i].length; j++) {

                    mapa[i][j] = '.';
                }
            }

            // Coloca a maçã
            mapa[linhaMaca][colunaMaca] = 'M';

            // Coloca a cobra
            for (Posicao p : cobra) {

                mapa[p.linha][p.coluna] = 'C';
            }

            // Mostra pontuação
            terminal.writer()
                    .println("Pontuação: " + pontuacao);

            // Mostra o mapa
            for (int i = 0; i < mapa.length; i++) {

                for (int j = 0; j < mapa[i].length; j++) {

                    terminal.writer().print(mapa[i][j]);
                }

                terminal.writer().println();
            }

            terminal.writer().flush();

            // Velocidade da cobra
            Thread.sleep(150);
        }

        terminal.writer().println();
        terminal.writer().println("GAME OVER!");
        terminal.writer().println("Pontuação final: " + pontuacao);
        terminal.writer().flush();

        terminal.close();
    }
}