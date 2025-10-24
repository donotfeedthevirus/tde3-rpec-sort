public final class Main {
  private static final int TAMANHO_VETORES = 20;
  private static final int TOTAL_VETORES = 3;
  private static final int TOTAL_ALGORITMOS = 6;

  private Main() {
  }

  public static void main(String[] args) {
    int[] vetor1 = {12, 18, 9, 25, 17, 31, 22, 27, 16, 13, 19, 23, 20, 30, 14, 11, 15, 24, 26, 28};
    int[] vetor2 = {5, 7, 9, 10, 12, 14, 15, 17, 19, 21, 22, 23, 24, 25, 27, 28, 29, 30, 31, 32};
    int[] vetor3 = {99, 85, 73, 60, 50, 40, 35, 30, 25, 20, 15, 14, 13, 12, 11, 10, 9, 8, 7, 6};

    int[][] vetores = new int[TOTAL_VETORES][];
    vetores[0] = vetor1;
    vetores[1] = vetor2;
    vetores[2] = vetor3;

    String[] nomesVetores = {"vetor1", "vetor2", "vetor3"};
    String[] nomesAlgoritmos = {
        "Bubble (flag)",
        "Selection",
        "Cocktail",
        "Comb",
        "Gnome",
        "Bucket"
    };

    Metrics[][] resultados = new Metrics[TOTAL_ALGORITMOS][TOTAL_VETORES];

    int algoritmo = 0;
    while (algoritmo < TOTAL_ALGORITMOS) {
      int vetorIndex = 0;

      while (vetorIndex < TOTAL_VETORES) {
        int[] trabalho = new int[TAMANHO_VETORES];
        copiarVetor(vetores[vetorIndex], trabalho, TAMANHO_VETORES);

        long inicio = System.nanoTime();
        Metrics dados = executarAlgoritmo(algoritmo, trabalho, TAMANHO_VETORES);
        long fim = System.nanoTime();
        dados.timeNs = fim - inicio;

        validarOrdenacao(trabalho, TAMANHO_VETORES, dados);
        resultados[algoritmo][vetorIndex] = dados;

        vetorIndex = vetorIndex + 1;
      }

      algoritmo = algoritmo + 1;
    }

    imprimirTabela(resultados, nomesAlgoritmos, nomesVetores);
    imprimirRankings(resultados, nomesAlgoritmos, nomesVetores);
  }

  private static Metrics executarAlgoritmo(int indice, int[] trabalho, int tamanho) {
    if (indice == 0) {
      return Algorithms.bubbleFlag(trabalho, tamanho);
    } else if (indice == 1) {
      return Algorithms.selectionSort(trabalho, tamanho);
    } else if (indice == 2) {
      return Algorithms.cocktailSort(trabalho, tamanho);
    } else if (indice == 3) {
      return Algorithms.combSort(trabalho, tamanho);
    } else if (indice == 4) {
      return Algorithms.gnomeSort(trabalho, tamanho);
    } else if (indice == 5) {
      return Algorithms.bucketSort(trabalho, tamanho);
    }

    return new Metrics();
  }

  private static void copiarVetor(int[] origem, int[] destino, int tamanho) {
    int index = 0;

    while (index < tamanho) {
      destino[index] = origem[index];
      index = index + 1;
    }
  }

  private static void validarOrdenacao(int[] array, int tamanho, Metrics metrics) {
    if (tamanho <= 1) {
      return;
    }

    int index = 1;
    while (index < tamanho) {
      metrics.loops++;
      metrics.comparisons++;

      if (array[index - 1] > array[index]) {
        System.out.println("Aviso: vetor não ficou em ordem crescente.");
        return;
      }

      index = index + 1;
    }
  }

  private static void imprimirTabela(
      Metrics[][] resultados,
      String[] nomesAlgoritmos,
      String[] nomesVetores) {
    System.out.println("Algoritmo | Vetor | Tempo(ns) | Comparações | Trocas | Laços");

    int algoritmo = 0;
    while (algoritmo < TOTAL_ALGORITMOS) {
      int vetorIndex = 0;

      while (vetorIndex < TOTAL_VETORES) {
        Metrics dados = resultados[algoritmo][vetorIndex];
        System.out.println(
            nomesAlgoritmos[algoritmo]
                + " | "
                + nomesVetores[vetorIndex]
                + " | "
                + dados.timeNs
                + " | "
                + dados.comparisons
                + " | "
                + dados.swaps
                + " | "
                + dados.loops);

        vetorIndex = vetorIndex + 1;
      }

      algoritmo = algoritmo + 1;
    }
  }

  private static void imprimirRankings(
      Metrics[][] resultados,
      String[] nomesAlgoritmos,
      String[] nomesVetores) {
    int vetorIndex = 0;

    while (vetorIndex < TOTAL_VETORES) {
      imprimirRanking(
          "Ranking por trocas", resultados, vetorIndex, true, nomesAlgoritmos, nomesVetores[vetorIndex]);

      imprimirRanking(
          "Ranking por laços", resultados, vetorIndex, false, nomesAlgoritmos, nomesVetores[vetorIndex]);

      vetorIndex = vetorIndex + 1;
    }
  }

  private static void imprimirRanking(
      String titulo,
      Metrics[][] resultados,
      int vetorIndex,
      boolean porTrocas,
      String[] nomesAlgoritmos,
      String nomeVetor) {
    System.out.println(titulo + " - " + nomeVetor);

    int[] indices = new int[TOTAL_ALGORITMOS];
    int pos = 0;
    while (pos < TOTAL_ALGORITMOS) {
      indices[pos] = pos;
      pos = pos + 1;
    }

    int atual = 0;
    while (atual < TOTAL_ALGORITMOS - 1) {
      int menor = atual;
      int candidato = atual + 1;

      while (candidato < TOTAL_ALGORITMOS) {
        long valorCandidato =
            valorRanking(resultados, indices[candidato], vetorIndex, porTrocas);
        long valorMenor = valorRanking(resultados, indices[menor], vetorIndex, porTrocas);

        if (valorCandidato < valorMenor) {
          menor = candidato;
        }

        candidato = candidato + 1;
      }

      if (menor != atual) {
        int auxiliar = indices[atual];
        indices[atual] = indices[menor];
        indices[menor] = auxiliar;
      }

      atual = atual + 1;
    }

    int posicao = 0;
    while (posicao < TOTAL_ALGORITMOS) {
      int algoritmoIndex = indices[posicao];
      long valor = valorRanking(resultados, algoritmoIndex, vetorIndex, porTrocas);
      String etiqueta = porTrocas ? "trocas: " : "laços: ";

      System.out.println(
          (posicao + 1)
              + ") "
              + nomesAlgoritmos[algoritmoIndex]
              + " ("
              + etiqueta
              + valor
              + ")");

      posicao = posicao + 1;
    }
  }

  private static long valorRanking(
      Metrics[][] resultados, int algoritmoIndex, int vetorIndex, boolean porTrocas) {
    if (porTrocas) {
      return resultados[algoritmoIndex][vetorIndex].swaps;
    }

    return resultados[algoritmoIndex][vetorIndex].loops;
  }
}
