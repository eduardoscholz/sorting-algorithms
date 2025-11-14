import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.Arrays;
import java.util.List;

public class SortEfficiencyTester {

    public static void main(String[] args) {

        String[] algorithms = {"Bubble Sort", "Insertion Sort", "Quick Sort"};
        int[] sizes = {100, 1000, 10000};

        String[] orders = {"crescente", "decrescente", "aleatorio"};

        for (int size : sizes) {
            for (String order : orders) {

                String filename = String.format("%s_%d.csv", order, size);

                try {
                    int[] originalData = FileLoader.loadArrayFromFile(filename);
                    System.out.println("------------------------------------------------------");
                    System.out.printf("Arquivo: %s (Tamanho: %d)\n", filename, originalData.length);
                    System.out.println("------------------------------------------------------");

                    for (String alg : algorithms) {
                        int[] dataToSort = Arrays.copyOf(originalData, originalData.length);

                        long startTime = System.nanoTime();

                        try {
                            switch (alg) {
                                case "Bubble Sort":
                                    SortingAlgorithms.bubbleSort(dataToSort);
                                    break;
                                case "Insertion Sort":
                                    SortingAlgorithms.insertionSort(dataToSort);
                                    break;
                                case "Quick Sort":
                                    SortingAlgorithms.quickSort(dataToSort, 0, dataToSort.length - 1);
                                    break;
                            }

                            long endTime = System.nanoTime();

                            double durationMs = (endTime - startTime) / 1_000_000.0;
                            System.out.printf("  %-16s: %.4f ms\n", alg, durationMs);

                        } catch (StackOverflowError e) {
                            System.out.printf("  %-16s: ESTOURO DE PILHA (StackOverflowError)\n", alg);
                            System.out.println("    -> Isso é esperado para o Quick Sort 'ingênuo' em dados já ordenados/invertidos.");
                        }
                    }
                    System.out.println();

                } catch (IOException e) {
                    System.err.println("!!! ERRO AO LER O ARQUIVO: " + filename + " !!!");
                    System.err.println("    Verifique se o arquivo existe no mesmo diretório do programa.");
                    System.err.println("    Mensagem: " + e.getMessage() + "\n");
                }
            }
        }
        System.out.println("Testes concluídos.");
    }
}

class FileLoader {

    public static int[] loadArrayFromFile(String filename) throws IOException {
        List<String> lines = Files.readAllLines(Paths.get(filename));

        return lines.stream()
                .mapToInt(Integer::parseInt)
                .toArray();
    }
}

class SortingAlgorithms {

    /**
     * -------------------------------------------------------------------
     * ALGORITMO: Bubble Sort
     * FONTE: GeeksforGeeks
     * LINK: https://www.geeksforGeeks.org/bubble-sort/
     * -------------------------------------------------------------------
     */
    public static void bubbleSort(int[] arr) {
        int n = arr.length;
        for (int i = 0; i < n - 1; i++) {
            for (int j = 0; j < n - i - 1; j++) {
                if (arr[j] > arr[j + 1]) {
                    int temp = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = temp;
                }
            }
        }
    }

    /**
     * -------------------------------------------------------------------
     * ALGORITMO: Insertion Sort
     * FONTE: GeeksforGeeks
     * LINK: https://www.geeksforGeeks.org/insertion-sort/
     * -------------------------------------------------------------------
     */
    public static void insertionSort(int[] arr) {
        int n = arr.length;
        for (int i = 1; i < n; ++i) {
            int key = arr[i];
            int j = i - 1;

            while (j >= 0 && arr[j] > key) {
                arr[j + 1] = arr[j];
                j = j - 1;
            }
            arr[j + 1] = key;
        }
    }

    /**
     * -------------------------------------------------------------------
     * ALGORITMO: Quick Sort
     * FONTE: GeeksforGeeks
     * LINK: https://www.geeksforGeeks.org/quick-sort/
     * -------------------------------------------------------------------
     */
    private static int partition(int[] arr, int low, int high) {
        int pivot = arr[high];
        int i = (low - 1);
        for (int j = low; j < high; j++) {
            if (arr[j] <= pivot) {
                i++;
                int temp = arr[i];
                arr[i] = arr[j];
                arr[j] = temp;
            }
        }

        int temp = arr[i + 1];
        arr[i + 1] = arr[high];
        arr[high] = temp;

        return i + 1;
    }

    public static void quickSort(int[] arr, int low, int high) {
        if (low < high) {
            int pi = partition(arr, low, high);

            quickSort(arr, low, pi - 1);
            quickSort(arr, pi + 1, high);
        }
    }
}