final class Algorithms {
  private Algorithms() {
  }

  static Metrics combSort(int[] array, int size) {
    Metrics metrics = new Metrics();
    return metrics;
  }

  static Metrics gnomeSort(int[] array, int size) {
    Metrics metrics = new Metrics();
    return metrics;
  }

  static Metrics bucketSort(int[] array, int size) {
    Metrics metrics = new Metrics();
    return metrics;
  }

  static Metrics bubbleFlag(int[] array, int size) {
    Metrics metrics = new Metrics();
    if (size <= 1) {
      return metrics;
    }

    int last = size - 1;
    int swapped = 1;

    while (swapped == 1 && last > 0) {
      metrics.loops++;
      swapped = 0;

      int index = 0;
      while (index < last) {
        metrics.loops++;
        metrics.comparisons++;

        if (array[index] > array[index + 1]) {
          swap(array, index, index + 1, metrics);
          swapped = 1;
        }

        index = index + 1;
      }

      last = last - 1;
    }

    return metrics;
  }

  static Metrics selectionSort(int[] array, int size) {
    Metrics metrics = new Metrics();
    if (size <= 1) {
      return metrics;
    }

    int pivot = 0;
    while (pivot < size - 1) {
      metrics.loops++;
      int minIndex = pivot;
      int scan = pivot + 1;

      while (scan < size) {
        metrics.loops++;
        metrics.comparisons++;

        if (array[scan] < array[minIndex]) {
          minIndex = scan;
        }

        scan = scan + 1;
      }

      if (minIndex != pivot) {
        swap(array, pivot, minIndex, metrics);
      }

      pivot = pivot + 1;
    }

    return metrics;
  }

  static Metrics cocktailSort(int[] array, int size) {
    Metrics metrics = new Metrics();
    if (size <= 1) {
      return metrics;
    }

    int start = 0;
    int end = size - 1;
    int swapped = 1;

    while (swapped == 1) {
      metrics.loops++;
      swapped = 0;

      int i = start;
      while (i < end) {
        metrics.loops++;
        metrics.comparisons++;

        if (array[i] > array[i + 1]) {
          swap(array, i, i + 1, metrics);
          swapped = 1;
        }

        i = i + 1;
      }

      if (swapped == 0) {
        break;
      }

      swapped = 0;
      end = end - 1;

      int j = end;
      while (j > start) {
        metrics.loops++;
        metrics.comparisons++;

        if (array[j - 1] > array[j]) {
          swap(array, j - 1, j, metrics);
          swapped = 1;
        }

        j = j - 1;
      }

      start = start + 1;
    }

    return metrics;
  }

  private static void swap(int[] array, int left, int right, Metrics metrics) {
    int temp = array[left];
    array[left] = array[right];
    array[right] = temp;
    metrics.swaps = metrics.swaps + 3L;
  }
}
