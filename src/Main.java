import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

public class Main {
    public static void main(String[] args) {

        /**
         * Вывести список
         * Создайте список из 5 целых чисел. Выведите его элементы через пробел.
         */
        List<Integer> listInt = new ArrayList<>(List.of(5, 7, 9, 40, 7, 7, 7, 7, 7, 7, 50));
        printListWithSeparator (listInt, " ");

        /**
         * Доступ по индексу
         * Выведите третий элемент списка
         */
        System.out.printf("Третий элемент из списка равен: %s\n", listInt.get(2));

        /**
         * Удаление элемента
         * Удалите второй элемент списка и выведите оставшиеся
         */
        listInt.remove(1);
        printListWithSeparator (listInt, " ");

        /**
         * Сумма элементов
         * Найдите сумму всех чисел в списке
         */
        System.out.println("Cумма всех чисел в списке = " + sumListElements(listInt, 1));

        /**
         * Подсчёт количества
         * Подсчитайте, сколько раз в списке встречается число 7
         */
        System.out.printf("Число 7 встречается в списке %s раз\n", findCountOfValue(listInt, 7));

        /**
         * Поиск элемента
         * Проверьте, содержится ли число 42 в списке
         */
        System.out.println("Содержится ли число 42 в списке: " + listInt.contains(42));

        /**
         * Минимум и максимум
         * Найдите и выведите минимальное и максимальное число в списке
         */
        System.out.printf("Минимальное число в списке = %s; максимальное = %s\n", Collections.min(listInt), Collections.max(listInt));

        /**
         * Удалить все чётные числа
         * Удалите из списка все числа, делящиеся на 2.
         */
        listInt.removeIf(element -> element % 2 == 0);
        System.out.print("Cписок после удаления: ");
        printListWithSeparator (listInt, ",");

        /**
         * Создание списка из массива
         * Создайте список из массива int[] arr = {1, 2, 3, 4}.
         */
        int[] arr = {1, 2, 3, 4};
        List<Integer> integerList = new ArrayList<>(Arrays.stream(arr).boxed().toList());
        printListWithSeparator (integerList, ",");

        /**
         * Количество элементов > N
         * Найдите количество элементов, больше чем число N
         */
        int N = 2;
        System.out.printf("Количество элементов, больше чем %s = %s\n", N, countOfMaxValue(integerList, N));

        /**
         * Создание списка строк и фильтрация
         * Создайте список строк. Выведите строки, длина которых больше 5
         */
        List<String> stringList = new ArrayList<>(List.of("Король", "Ферзь", "Ладья", "Слон", "Конь", "Пешка"));
        System.out.print("Строки, длина которых больше 5: ");
        for (String str : stringList) {
            if (str.length() > 5) {
                System.out.print(str + " ");
            }
        }
        System.out.println();

        /**
         * Инвертировать список
         * Напишите метод, который возвращает список в обратном порядке
         */
        reverseList(stringList);
        System.out.print("Инвертированный список: ");
        printListWithSeparator (stringList, ",");

        /**
         * Объединение двух списков без дубликатов
         * Даны два списка. Объедините их в один, не добавляя повторы
         */
        List<String> listString1 = new ArrayList<>(List.of("Вена", "Брюссель", "Минск", "София", "Ватикан", "Будапешт", "Берлин", "Афины", "Амстердам"));
        List<String> listString2 = new ArrayList<>(List.of("Минск", "Берлин", "Копенгаген", "Афины", "Мадрид"));

        List<String> listResult = new ArrayList<>();
        for (String str : listString1) {
            if (!listResult.contains(str)) {
                listResult.add(str);
            }
        }
        for (String str : listString2) {
            if (!listResult.contains(str)) {
                listResult.add(str);
            }
        }
        System.out.print("Первый список: ");
        printListWithSeparator (listString1, ",");
        System.out.print("Второй список: ");
        printListWithSeparator (listString2, ",");
        System.out.print("Объединённый список: ");
        printListWithSeparator (listResult, ",");

        /**
         * Сумма только нечётных чисел
         * Считайте listInt<Integer> и посчитайте сумму только нечётных чисел
         */
        System.out.printf("Сумма нечётных чисел = %s \n", sumEvenElements(integerList));

        /**
         * Фильтр по первой букве
         * Дан список строк. Верните новый список, содержащий только строки, начинающиеся с буквы "А"
         */
        List<String> list3 = createListWithFilter(listResult, "А");
        System.out.print("Список столиц на 'А': ");
        printListWithSeparator (list3, ",");
    }

    public static void printListWithSeparator(List list, String separator) {
        for (int i = 0; i < list.size(); i++) {
            if (i < list.size() - 1) {
                System.out.print(list.get(i) + separator);
            } else {
                System.out.print(list.get(i) + "\n");
            }
        }
    }

    public static long sumListElements(List<Integer> list, int divider) {
        long sum = 0;
        for (int i : list) {
            if (i % divider == 0) {
                sum += i;
            }
        }
        return sum;
    }

    public static int findCountOfValue(List<Integer> list, int value) {
    /**    int count = 0;
        for (int i : list) {
            if (i == value) {
                count++;
            }
        }
        return count;
     */
        return Collections.frequency(list, value);
    }

    public static int countOfMaxValue(List<Integer> list, int n) {
        int count = 0;
        for (int i : list) {
            if (i > n) {
                count++;
            }
        }
        return count;
    }

    public static void reverseList(List list) {
        Collections.reverse(list);
    }

    public static int sumEvenElements(List<Integer> list) {
        int sum = 0;
        for (int i : list) {
            if (i % 2 != 0) {
                sum += i;
            }
        }
        return sum;
    }

    public static List<String> createListWithFilter(List<String> stringList, String prefix) {
        List<String> filteredList = new ArrayList<>();
        for (String str : stringList) {
            if (str.startsWith(prefix)) {
                filteredList.add(str);
            }
        }
        return filteredList;
    }

}