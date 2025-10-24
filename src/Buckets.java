final class Buckets {
  static final int BUCKET_COUNT = 10;

  private Buckets() {
  }

  static int findMin(int[] array, int size, Metrics metrics) {
    int min = array[0];
    int index = 1;

    while (index < size) {
      metrics.loops++;
      metrics.comparisons++;

      if (array[index] < min) {
        min = array[index];
      }

      index = index + 1;
    }

    return min;
  }

  static int findMax(int[] array, int size, Metrics metrics) {
    int max = array[0];
    int index = 1;

    while (index < size) {
      metrics.loops++;
      metrics.comparisons++;

      if (array[index] > max) {
        max = array[index];
      }

      index = index + 1;
    }

    return max;
  }

  static int computeWidth(int min, int max) {
    int range = (max - min) + 1;
    int width = (range + BUCKET_COUNT - 1) / BUCKET_COUNT;

    if (width < 1) {
      width = 1;
    }

    return width;
  }

  static void distribute(
      int[] array,
      int size,
      int min,
      int width,
      int[][] buckets,
      int[] sizes,
      Metrics metrics) {
    int index = 0;

    while (index < size) {
      metrics.loops++;
      int value = array[index];

      int bucketIndex = (value - min) / width;
      if (bucketIndex < 0) {
        bucketIndex = 0;
      } else if (bucketIndex >= BUCKET_COUNT) {
        bucketIndex = BUCKET_COUNT - 1;
      }

      int position = sizes[bucketIndex];
      buckets[bucketIndex][position] = value;
      sizes[bucketIndex] = position + 1;

      index = index + 1;
    }
  }

  static void sortBuckets(int[][] buckets, int[] sizes, Metrics metrics) {
    int bucketIndex = 0;

    while (bucketIndex < BUCKET_COUNT) {
      metrics.loops++;
      int currentSize = sizes[bucketIndex];
      int position = 1;

      while (position < currentSize) {
        metrics.loops++;
        int inner = position;

        while (inner > 0) {
          metrics.loops++;
          metrics.comparisons++;

          if (buckets[bucketIndex][inner - 1] <= buckets[bucketIndex][inner]) {
            break;
          }

          swap(buckets[bucketIndex], inner - 1, inner, metrics);
          inner = inner - 1;
        }

        position = position + 1;
      }

      bucketIndex = bucketIndex + 1;
    }
  }

  static void collect(
      int[] array,
      int size,
      int[][] buckets,
      int[] sizes,
      Metrics metrics) {
    int write = 0;
    int bucketIndex = 0;

    while (bucketIndex < BUCKET_COUNT && write < size) {
      metrics.loops++;
      int currentSize = sizes[bucketIndex];
      int position = 0;

      while (position < currentSize && write < size) {
        metrics.loops++;
        array[write] = buckets[bucketIndex][position];
        write = write + 1;
        position = position + 1;
      }

      bucketIndex = bucketIndex + 1;
    }
  }

  private static void swap(int[] bucket, int left, int right, Metrics metrics) {
    int value = bucket[left];
    bucket[left] = bucket[right];
    bucket[right] = value;
    metrics.swaps = metrics.swaps + 3L;
  }
}
