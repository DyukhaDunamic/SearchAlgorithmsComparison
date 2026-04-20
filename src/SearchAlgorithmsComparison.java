import java.util.Arrays;
import java.util.Random;

public class SearchAlgorithmsComparison {

    // Для подсчёта итераций
    static class SearchResult {
        int index;
        int iterations;
        long timeMillis;

        SearchResult(int index, int iterations, long timeMillis) {
            this.index = index;
            this.iterations = iterations;
            this.timeMillis = timeMillis;
        }
    }

    public static void main(String[] args) {
        int size = 1000000; // 10^6 элементов, можно менять в диапазоне
        int[] array = generateSortedArray(size);
        int targetPresent = array[size / 2]; // существующий элемент
        int targetAbsent = array[size - 1] + 10; // отсутствующий элемент

        System.out.println("Массив размера: " + size);
        System.out.println("Поиск существующего элемента (" + targetPresent + "):");
        performSearches(array, targetPresent);
        System.out.println("\nПоиск отсутствующего элемента (" + targetAbsent + "):");
        performSearches(array, targetAbsent);
    }

    private static int[] generateSortedArray(int size) {
        int[] arr = new int[size];
        int step = 10; // равномерное распределение
        for (int i = 0; i < size; i++) {
            arr[i] = i * step;
        }
        return arr;
    }

    private static void performSearches(int[] array, int target) {
        // Двоичный поиск
        SearchResult binaryResult = binarySearch(array, target);
        System.out.printf("Двоичный поиск: итерации = %d, время = %d мс, индекс = %d%n",
                binaryResult.iterations, binaryResult.timeMillis, binaryResult.index);

        // Интерполяционный поиск
        SearchResult interpolateResult = interpolationSearch(array, target);
        System.out.printf("Интерполяционный поиск: итерации = %d, время = %d мс, индекс = %d%n",
                interpolateResult.iterations, interpolateResult.timeMillis, interpolateResult.index);

        // Поиск с помощью золотого сечения (адаптированный для массива)
        SearchResult goldenResult = goldenSectionSearch(array, target);
        System.out.printf("Золотое сечение поиск: итерации = %d, время = %d мс, индекс = %d%n",
                goldenResult.iterations, goldenResult.timeMillis, goldenResult.index);
    }

    private static SearchResult binarySearch(int[] arr, int target) {
        int left = 0;
        int right = arr.length - 1;
        int iterations = 0;
        long startTime = System.currentTimeMillis();

        while (left <= right) {
            iterations++;
            int mid = left + (right - left) / 2;
            if (arr[mid] == target) {
                long time = System.currentTimeMillis() - startTime;
                return new SearchResult(mid, iterations, time);
            } else if (arr[mid] < target) {
                left = mid + 1;
            } else {
                right = mid - 1;
            }
        }

        long time = System.currentTimeMillis() - startTime;
        return new SearchResult(-1, iterations, time);
    }

    private static SearchResult interpolationSearch(int[] arr, int target) {
        int low = 0;
        int high = arr.length - 1;
        int iterations = 0;
        long startTime = System.currentTimeMillis();

        while (low <= high && target >= arr[low] && target <= arr[high]) {
            iterations++;
            // Интерполяционная формула
            int pos = low + ((target - arr[low]) * (high - low)) / (arr[high] - arr[low]);

            // Проверка границ
            if (pos < low || pos > high) {
                break;
            }

            if (arr[pos] == target) {
                long time = System.currentTimeMillis() - startTime;
                return new SearchResult(pos, iterations, time);
            }

            if (arr[pos] < target) {
                low = pos + 1;
            } else {
                high = pos - 1;
            }
        }

        long time = System.currentTimeMillis() - startTime;
        return new SearchResult(-1, iterations, time);
    }

    private static SearchResult goldenSectionSearch(int[] arr, int target) {
        int left = 0;
        int right = arr.length - 1;
        int iterations = 0;
        long startTime = System.currentTimeMillis();

        // Метод поиска с помощью золотого сечения
        double phi = (1 + Math.sqrt(5)) / 2; // золотое сечение
        double resphi = 2 - phi;

        double c = right - (int)((right - left) / phi);
        double d = left + (int)((right - left) / phi);
        int cIdx = (int) c;
        int dIdx = (int) d;

        while (left <= right) {
            iterations++;
            if (cIdx < arr.length && arr[cIdx] == target) {
                long time = System.currentTimeMillis() - startTime;
                return new SearchResult(cIdx, iterations, time);
            }
            if (dIdx < arr.length && arr[dIdx] == target) {
                long time = System.currentTimeMillis() - startTime;
                return new SearchResult(dIdx, iterations, time);
            }

            if (cIdx >= arr.length || dIdx >= arr.length) break;

            if (arr[cIdx] < target) {
                left = cIdx + 1;
            } else {
                right = dIdx - 1;
            }

            c = right - (right - left) / (int) phi;
            d = left + (right - left) / (int) phi;
            cIdx = (int) c;
            dIdx = (int) d;
        }

        // Если нашли
        for (int i = left; i <= right; i++) {
            if (arr[i] == target) {
                long time = System.currentTimeMillis() - startTime;
                return new SearchResult(i, iterations, time);
            }
        }

        long time = System.currentTimeMillis() - startTime;
        return new SearchResult(-1, iterations, time);
    }
}