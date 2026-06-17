import java.io.File;
import java.util.Scanner;

public class GrafoCreches {

    static class No {
        String destino;
        double distancia;
        No proximo;

        public No(String destino, double distancia) {
            this.destino = destino;
            this.distancia = distancia;
            this.proximo = null;
        }
    }

    static class ListaLigada {
        No inicio;

        public void inserir(String destino, double distancia) {
            No novo = new No(destino, distancia);

            if (inicio == null) {
                inicio = novo;
            } else {
                No atual = inicio;

                while (atual.proximo != null) {
                    atual = atual.proximo;
                }

                atual.proximo = novo;
            }
        }

        public int contarConexoes() {
            int contador = 0;
            No atual = inicio;

            while (atual != null) {
                contador++;
                atual = atual.proximo;
            }

            return contador;
        }

        public Double buscarDistancia(String destino) {
            No atual = inicio;

            while (atual != null) {
                if (atual.destino.equals(destino)) {
                    return atual.distancia;
                }

                atual = atual.proximo;
            }

            return null;
        }

        public void listarOrdenadoPorDistancia() {
            for (No i = inicio; i != null; i = i.proximo) {
                for (No j = i.proximo; j != null; j = j.proximo) {
                    if (i.distancia > j.distancia) {
                        String tempDestino = i.destino;
                        double tempDistancia = i.distancia;

                        i.destino = j.destino;
                        i.distancia = j.distancia;

                        j.destino = tempDestino;
                        j.distancia = tempDistancia;
                    }
                }
            }

            No atual = inicio;

            while (atual != null) {
                System.out.println(atual.destino + " - " + atual.distancia + " km");
                atual = atual.proximo;
            }
        }
    }

    static String[] creches = {
            "JoanaTimoteo",
            "AmaroCavalcante",
            "AnaReinaldo",
            "JoaoGama",
            "FranciscoPauloDeOliveira",
            "PedroFernandes",
            "HerculanoDeMelo",
            "PorfirioGabrielDosAnjos",
            "HiginoRoberto",
            "AntonioMartins",
            "JoseVicente"
    };

    static int[][] matrizAdjacencia = new int[11][11];

    static ListaLigada[] listas = new ListaLigada[11];

    public static int buscarIndice(String nome) {
        for (int i = 0; i < creches.length; i++) {
            if (creches[i].equals(nome)) {
                return i;
            }
        }

        return -1;
    }

    public static void adicionarConexao(String origem, String destino, double distancia) {
        int indiceOrigem = buscarIndice(origem);
        int indiceDestino = buscarIndice(destino);

        if (indiceOrigem == -1 || indiceDestino == -1) {
            System.out.println("Erro: creche não encontrada.");
            return;
        }

        matrizAdjacencia[indiceOrigem][indiceDestino] = 1;
        matrizAdjacencia[indiceDestino][indiceOrigem] = 1;

        listas[indiceOrigem].inserir(destino, distancia);
        listas[indiceDestino].inserir(origem, distancia);
    }

    public static void lerArquivo() {
        try {
            Scanner arquivo = new Scanner(new File("grafo.txt"));

            while (arquivo.hasNextLine()) {
                String linha = arquivo.nextLine();

                String[] dados = linha.split(";");

                String origem = dados[0];
                String destino = dados[1];
                double distancia = Double.parseDouble(dados[2]);

                adicionarConexao(origem, destino, distancia);
            }

            arquivo.close();

        } catch (Exception e) {
            System.out.println("Erro ao ler o arquivo grafo.txt");
        }
    }

    public static void mostrarQuantidadeConexoes() {
        System.out.println("\n=== QUANTIDADE DE CONEXÕES POR CRECHE ===");

        for (int i = 0; i < creches.length; i++) {
            System.out.println(creches[i] + ": " + listas[i].contarConexoes() + " conexões");
        }
    }

    public static void listarConexoesDeUmaCreche(String nomeCreche) {
        int indice = buscarIndice(nomeCreche);

        if (indice == -1) {
            System.out.println("Creche não encontrada.");
            return;
        }

        System.out.println("\n=== CONEXÕES DE " + nomeCreche + " ===");
        listas[indice].listarOrdenadoPorDistancia();
    }

    public static void informarDistancia(String origem, String destino) {
        int indiceOrigem = buscarIndice(origem);

        if (indiceOrigem == -1) {
            System.out.println("Creche de origem não encontrada.");
            return;
        }

        Double distancia = listas[indiceOrigem].buscarDistancia(destino);

        if (distancia != null) {
            System.out.println("\nDistância entre " + origem + " e " + destino + ": " + distancia + " km");
        } else {
            System.out.println("\nNão existe conexão direta entre " + origem + " e " + destino);
        }
    }

    public static void mostrarMatrizAdjacencia() {
        System.out.println("\n=== MATRIZ DE ADJACÊNCIA ===");

        for (int i = 0; i < creches.length; i++) {
            for (int j = 0; j < creches.length; j++) {
                System.out.print(matrizAdjacencia[i][j] + " ");
            }
            System.out.println();
        }
    }

    public static void menu() {
        Scanner entrada = new Scanner(System.in);
        int opcao;

        do {
            System.out.println("\n========== MENU ==========");
            System.out.println("1 - Mostrar quantidade de conexões por creche");
            System.out.println("2 - Listar conexões de uma creche");
            System.out.println("3 - Informar distância entre duas creches");
            System.out.println("4 - Incluir nova conexão");
            System.out.println("5 - Mostrar matriz de adjacência");
            System.out.println("0 - Sair");
            System.out.print("Escolha uma opção: ");

            opcao = entrada.nextInt();
            entrada.nextLine();

            switch (opcao) {
                case 1:
                    mostrarQuantidadeConexoes();
                    break;

                case 2:
                    System.out.print("Digite o nome da creche: ");
                    String creche = entrada.nextLine();
                    listarConexoesDeUmaCreche(creche);
                    break;

                case 3:
                    System.out.print("Digite a creche de origem: ");
                    String origem = entrada.nextLine();

                    System.out.print("Digite a creche de destino: ");
                    String destino = entrada.nextLine();

                    informarDistancia(origem, destino);
                    break;

                case 4:
                    System.out.print("Digite a creche de origem: ");
                    String novaOrigem = entrada.nextLine();

                    System.out.print("Digite a creche de destino: ");
                    String novoDestino = entrada.nextLine();

                    System.out.print("Digite a distância em km: ");
                    double novaDistancia = entrada.nextDouble();
                    entrada.nextLine();

                    adicionarConexao(novaOrigem, novoDestino, novaDistancia);
                    System.out.println("Nova conexão adicionada com sucesso!");
                    break;

                case 5:
                    mostrarMatrizAdjacencia();
                    break;

                case 0:
                    System.out.println("Programa encerrado.");
                    break;

                default:
                    System.out.println("Opção inválida.");
            }

        } while (opcao != 0);

        entrada.close();
    }

    public static void main(String[] args) {
        for (int i = 0; i < listas.length; i++) {
            listas[i] = new ListaLigada();
        }

        lerArquivo();

        menu();
    }
}