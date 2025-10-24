# tde3-rpec-sort

Projeto para comparar Comb, Gnome e Bucket Sort contra Bubble com flag, Selection e Cocktail usando os vetores obrigatorios enviados pelo professor.

## Como executar

```bash
javac src/*.java
java -cp src Main
```

## Tabela de métricas

| Algoritmo     | Vetor  | Tempo(ns) | Comparacoes | Trocas | Lacos |
| ------------- | ------ | --------- | ----------- | ------ | ----- |
| Bubble (flag) | vetor1 | 220085    | 199         | 234    | 214   |
| Bubble (flag) | vetor2 | 1105      | 38          | 0      | 39    |
| Bubble (flag) | vetor3 | 18010     | 209         | 570    | 228   |
| Selection     | vetor1 | 8900      | 209         | 54     | 228   |
| Selection     | vetor2 | 6511      | 209         | 0      | 228   |
| Selection     | vetor3 | 6799      | 209         | 30     | 228   |
| Cocktail      | vetor1 | 10063     | 173         | 234    | 179   |
| Cocktail      | vetor2 | 896       | 38          | 0      | 39    |
| Cocktail      | vetor3 | 16260     | 209         | 570    | 219   |
| Comb          | vetor1 | 7150      | 148         | 66     | 157   |
| Comb          | vetor2 | 4096      | 129         | 0      | 137   |
| Comb          | vetor3 | 5617      | 148         | 54     | 157   |
| Gnome         | vetor1 | 9717      | 193         | 234    | 193   |
| Gnome         | vetor2 | 775       | 38          | 0      | 38    |
| Gnome         | vetor3 | 18977     | 399         | 570    | 399   |
| Bucket        | vetor1 | 226280    | 70          | 15     | 140   |
| Bucket        | vetor2 | 5972      | 67          | 0      | 137   |
| Bucket        | vetor3 | 8469      | 104         | 141    | 175   |

## Rankings

### vetor1

- Trocas: 1) Bucket, 2) Selection, 3) Comb, 4) Cocktail, 5) Gnome, 6) Bubble (flag)
- Lacos: 1) Bucket, 2) Comb, 3) Cocktail, 4) Gnome, 5) Bubble (flag), 6) Selection

### vetor2

- Trocas: 1) Bubble (flag), 2) Selection, 3) Cocktail, 4) Comb, 5) Gnome, 6) Bucket
- Lacos: 1) Gnome, 2) Cocktail, 3) Bubble (flag), 4) Comb, 5) Bucket, 6) Selection

### vetor3

- Trocas: 1) Selection, 2) Comb, 3) Bucket, 4) Bubble (flag), 5) Gnome, 6) Cocktail
- Lacos: 1) Comb, 2) Bucket, 3) Cocktail, 4) Bubble (flag), 5) Selection, 6) Gnome

## Observações

- Bucket sort teve o menor numero de comparacoes e lacos no vetor1 por aproveitar a distribuicao uniforme e inserir poucos elementos por balde (mesmo custando mais tempo pela fase de buckets).
- Comb sort foi mais equilibrado: menos comparacoes que bubble/cocktail e lacos baixos nos vetores com elementos em ordem inversa ou crescente.
- Selection manteve trocas baixas (apenas uma por posicao) e brilhou no vetor3 com 30 trocas, mas paga com muitos lacos constantes.
