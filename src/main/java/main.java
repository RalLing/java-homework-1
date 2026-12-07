public class main {

    public static class MyArraySizeException extends Exception {
        public MyArraySizeException(String message) {
            super(message);
        }
    }

    public static class MyArrayDataException extends Exception {
        public MyArrayDataException(int row, int col, String value) {
            super(String.format("Ошибка преобразования в ячейке [%d][%d]: значение \"%s\" не является целым числом", row, col, value));
        }
    }

    public static int sumArrayElements(String[][] array) throws MyArraySizeException, MyArrayDataException {

        if (array == null || array.length != 4) {
            throw new MyArraySizeException("Неверный размер массива: ожидалось 4 строки.");
        }

        for (int i = 0; i < array.length; i++) {
            if (array[i] == null || array[i].length != 4) {
                throw new MyArraySizeException("Неверный размер строки " + i + ": ожидалось 4 столбца.");
            }
        }

        int sum = 0;
        for (int i = 0; i < 4; i++) {
            for (int j = 0; j < 4; j++) {
                try {
                    sum += Integer.parseInt(array[i][j]);
                } catch (NumberFormatException e) {
                    throw new MyArrayDataException(i, j, array[i][j]);
                }
            }
        }
        return sum;
    }

    public static void demonstrateArrayIndexOutOfBounds() {
        System.out.println("\n--- Покозать результат ArrayIndexOutOfBoundsException ---");
        int[] numbers = {10, 20, 30}; // Индексы: 0, 1, 2
        try {

            System.out.println(numbers[5]);
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Найдено исключение: выход за пределы массива! (" + e.getMessage() + ")");
        }
    }

    public static void main(String[] args) {

        String[][] validArray = {
                {"1", "2", "3", "4"},
                {"5", "6", "7", "8"},
                {"9", "10", "11", "12"},
                {"13", "14", "15", "16"}
        };


        String[][] wrongSizeArray = {
                {"1", "2", "3", "4"},
                {"5", "6", "7", "8"},
                {"9", "10", "11", "12"}
        };


        String[][] invalidDataArray = {
                {"1", "2", "3", "4"},
                {"5", "6", "7", "8"},
                {"9", "ошибка", "11", "12"},
                {"13", "14", "15", "16"}
        };


        testSum(validArray, "Тест 1 (корректный массив)");
        testSum(wrongSizeArray, "Тест 2 (неверный размер)");
        testSum(invalidDataArray, "Тест 3 (неверные данные)");

        demonstrateArrayIndexOutOfBounds();
    }

    private static void testSum(String[][] array, String testName) {
        System.out.println("--- " + testName + " ---");
        try {
            int result = sumArrayElements(array);
            System.out.println("Сумма элементов массива: " + result);
        } catch (MyArraySizeException | MyArrayDataException e) {
            System.out.println("Исключени обработано: " + e.getMessage());
        }
    }
}
