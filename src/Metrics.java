final class Metrics {
  long comparisons;
  long swaps;
  long loops;
  long timeNs;

  void reset() {
    comparisons = 0L;
    swaps = 0L;
    loops = 0L;
    timeNs = 0L;
  }

  void addSwap() {
    swaps = swaps + 3L;
  }

  void addAssignments(int amount) {
    swaps = swaps + amount;
  }
}
