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
        List<Integer> List = new ArrayList<Integer>();
        List.add(5);
        List.add(7);
        List.add(9);
        List.add(40);
        List.add(7);
        List.add(7);
        List.add(7);
        List.add(7);
        List.add(7);
        List.add(7);
        List.add(50);
        printListWithSeparator (List, " ");

        /**
         * Доступ по индексу
         * Выведите третий элемент списка
         */
        System.out.printf("Третий элемент из списка равен: %s\n", List.get(2));

        /**
         * Удаление элемента
         * Удалите второй элемент списка и выведите оставшиеся
         */
        List.remove(1);
        printListWithSeparator (List, " ");

        /**
         * Сумма элементов
         * Найдите сумму всех чисел в списке
         */
        System.out.println("Cумма всех чисел в списке = " + sumListElements(List, 1));

        /**
         * Подсчёт количества
         * Подсчитайте, сколько раз в списке встречается число 7
         */
        System.out.printf("Число 7 встречается в списке %s раз\n", findCountOfValue(List, 7));

        /**
         * Поиск элемента
         * Проверьте, содержится ли число 42 в списке
         */
        System.out.println("Содержится ли число 42 в списке: " + List.contains(42));

        /**
         * Минимум и максимум
         * Найдите и выведите минимальное и максимальное число в списке
         */
        System.out.printf("Минимальное число в списке = %s; максимальное = %s\n", Collections.min(List), Collections.max(List));

        /**
         * Удалить все чётные числа
         * Удалите из списка все числа, делящиеся на 2.
         */
        List.removeIf(element -> element % 2 == 0);

        /**
         * Создание списка из массива
         * Создайте список из массива int[] arr = {1, 2, 3, 4}.
         */
        int[] arr = {1, 2, 3, 4};
        List<Integer> List2 = new ArrayList<>(Arrays.stream(arr).boxed().toList());
        printListWithSeparator (List2, ",");

        /**
         * Количество элементов > N
         * Найдите количество элементов, больше чем число N
         */
        int N = 2;
        System.out.printf("Количество элементов, больше чем %s = %s\n", N, countOfMaxValue(List2, N));

        /**
         * Создание списка строк и фильтрация
         * Создайте список строк. Выведите строки, длина которых больше 5
         */
        List<String> lstString = new ArrayList<>() {{
            add("Король");
            add("Ферзь");
            add("Ладья");
            add("Слон");
            add("Конь");
            add("Пешка");
        }};
        System.out.print("Строки, длина которых больше 5: ");
        for (String str : lstString) {
            if (str.length() > 5) {
                System.out.print(str+" ");
            }
        }
        System.out.println();

        /**
         * Инвертировать список
         * Напишите метод, который возвращает список в обратном порядке
         */
        reverseList(lstString);
        System.out.print("Инвертированный список: ");
        printListWithSeparator (lstString, ",");

        /**
         * Объединение двух списков без дубликатов
         * Даны два списка. Объедините их в один, не добавляя повторы
         */
        List<String> list1 = new ArrayList<>() {{
            add("Вена");
            add("Брюссель");
            add("Минск");
            add("София");
            add("Ватикан");
            add("Будапешт");
            add("Берлин");
            add("Афины");
            add("Амстердам");
        }};

        List<String> list2 = new ArrayList<>() {{
            add("Минск");
            add("Берлин");
            add("Копенгаген");
            add("Афины");
            add("Мадрид");
        }};
        List<String> listResult = new ArrayList<>();
        for (String str : list1) {
            if (!listResult.contains(str)) {
                listResult.add(str);
            }
        }
        for (String str : list2) {
            if (!listResult.contains(str)) {
                listResult.add(str);
            }
        }
        System.out.print("Первый список: ");
        printListWithSeparator (list1, ",");
        System.out.print("Второй список: ");
        printListWithSeparator (list2, ",");
        System.out.print("Объединённый список: ");
        printListWithSeparator (listResult, ",");

        /**
         * Сумма только нечётных чисел
         * Считайте List<Integer> и посчитайте сумму только нечётных чисел
         */
        System.out.printf("Сумма нечётных чисел = %s \n", sumEvenElements(List2));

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
                System.out.print(list.get(i)+"\n");
            }
        }
    }

    public static int sumListElements(List<Integer> list, int divider) {
        int sum = 0;
        for (int i : list) {
            if (i % divider == 0) {
                sum += i;
            }
        }
        return sum;
    }

    public static int findCountOfValue(List<Integer> list, int value) {
        int count = 0;
        for (int i : list) {
            if (i == value) {
                count++;
            }
        }
        return count;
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