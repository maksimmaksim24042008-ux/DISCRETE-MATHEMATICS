# DISCRETE-MATHEMATICS
## Отчет по Заданиям

#### № группы: `ПМ-2602`

#### Выполнил: `Касьянов Максим Дмитриевич`


### 1. Задание 1

#### Отчёт:

1. **Сделано рекурсией:**  
   Выводится 24 перестановки в порядке, что сначала все перестановки с первой 1, затем с первой 2 и т.д
   Самая первая строго возрастающая, а последняя строго убывающая
   
   

### 2. Программа Для задания 1

```java 
import java.io.PrintStream;
import java.util.Scanner;
import java.util.Arrays;

public class Main {
    public static Scanner in = new Scanner(System.in);
    public static PrintStream out = System.out;

    static void generate(int index, int n, int[] current, boolean[] was){

//   Выход из рекурсии
        if(index== n){
            out.println((Arrays.toString(current)));
            return;
        }

//     Здесь идет перебор всех вариантов
//     Если первое место не занято, то его занимаем и затем отмечаем,
//     Что заняли это место и затем занимаем следующее место
        for (int i = 1; i<= n; i++){
            if( !was[i]){
                current[index]= i;
                was[i] = true;
                
                generate(index+1,n , current, was); // сама рекурсия к следующему не занятому месту
                was[i] = false; // как только мы заняли все места для первого случая,
                                // мы освобождаем это место, чтобы оно стало свободно, для случая
                                // когда на первом месте стоит другая цифра 
            }
        }
    }


   // входные данные для n = 4;
    public static void main(String[] args) {
        int n = 4;
        int[] current = new int[n];
        boolean[] was= new boolean[n+1];

        generate(0,n, current, was); // вызываем реркусию

    }
}

```
### 3. Output Задания 1 
 ```
[1, 2, 3, 4]
[1, 2, 4, 3]
[1, 3, 2, 4]
[1, 3, 4, 2]
[1, 4, 2, 3]
[1, 4, 3, 2]
[2, 1, 3, 4]
[2, 1, 4, 3]
[2, 3, 1, 4]
[2, 3, 4, 1]
[2, 4, 1, 3]
[2, 4, 3, 1]
[3, 1, 2, 4]
[3, 1, 4, 2]
[3, 2, 1, 4]
[3, 2, 4, 1]
[3, 4, 1, 2]
[3, 4, 2, 1]
[4, 1, 2, 3]
[4, 1, 3, 2]
[4, 2, 1, 3]
[4, 2, 3, 1]
[4, 3, 1, 2]
[4, 3, 2, 1]
 ```

### 4. Задание 2

#### Отчёт:

1. **:**  
   Тот же самый алгоритм, но более рационально пробегающий перестановки,
   то есть он игнорирует блоки, которые явно нам не подойдут.
   При первой цифре 1, блок с ней состоит из 8! перестановок, а это меньше чем m
   следовательно не здесь наш номер, а значит пропускаем и переходим к следующему номеру,
   то есть к 2 и там смотрим. Как только находим нужный блок, смотрим следующий, то есть для следующей цифры в нашей перестановке
   и там так же смотрим, меньше ли m или нет.
   
   

### 5. Программа Для задания 2
```java
import java.io.PrintStream;
import java.util.Scanner;
import java.util.Arrays;

public class Main {
    public static Scanner in = new Scanner(System.in);
    public static PrintStream out = System.out;

   // Функция, которая считает факториал
    static int fac(int n){
        if( n==0)
            return 1;

        int result = 1;
        for( int i = 1; i<=n;i++)
            result *=i;

        return result;
    }

    static void generate(int index, int n, int m, int[] current, boolean[] was){
        if(index== n){
            out.println((Arrays.toString(current)));
            return;
        }

        int maxSizeForCurrentN = fac(n-1-index);
        for (int i = 1; i<= n; i++){
            if( !was[i]) {
               // здесь происходит проверка, на то меньше ли m

               // Если да, то смотрим следующую цифру в перестановке
                if (m < maxSizeForCurrentN) {
                    current[index] = i;
                    was[i] = true;

                    generate(index + 1, n, m, current, was);
                    return;
                }
               // Если нет, то уменьшаем m, то есть увеличиваем первую цифру перестановки
                else
                    m -=maxSizeForCurrentN;
            }
        }
    }

    public static void main(String[] args) {
        int k = 8; // Мой номер в списке группы- 8
        int m = 181440 + 1000 * k; // Мой номер перестановки

        int n = 9;
        int[] current = new int[n];
        boolean[] was= new boolean[n+1];

        generate(0,n,m, current, was);

    }
}
```

### 6. Output Задания 2 
 ```
[5, 7, 6, 1, 8, 3, 4, 2, 9]

 ```

### 7. Задание 3( используется прошлая перестановка [5, 7, 6, 1, 8, 3, 4, 2, 9])

#### 1) Сортировка пузырьком( простым )


```java

import java.io.PrintStream;
import java.util.Scanner;

public class Main {
    public static Scanner in = new Scanner(System.in);
    public static PrintStream out = System.out;


   // счетчик обменов и сравнений
    static int swaps = 0;
    static int comparisons = 0;


   // для сокращения кода, функция, которая делает обмены
    static void swap(int[] a, int i, int j) {
        int t = a[i];
        a[i] = a[j];
        a[j] = t;
        swaps++;
    }

   // сам алгоритм сортировки 
    static void bubbleSort(int[] a) {
        for (int i = 1; i < a.length; i++) {
            for (int j = 0; j < a.length - i; j++) {
                comparisons++;
                if (a[j] > a[j + 1])
                    swap(a, j, j + 1);
            }
        }
    }

    public static void main(String[] args) {
        int[] a = {5, 7, 6, 1, 8, 3, 4, 2, 9};

        bubbleSort(a); // сортируем

        for (int i = 0; i < a.length; i++) { // вывод отсортированной перестановки
            out.print(a[i] + " ");
        }
        out.println();
        out.println("Количество обменов " + swaps);
        out.println("Количество сравнений " + comparisons);
    }
}

```

###  Output Задания 3(обычный пузырёк) 
 ```
1 2 3 4 5 6 7 8 9 
Количество обменов 18
Количество сравнений 36

 ```
#### 2) Сортировка пузырьком( модифицированным)
```java

import java.io.PrintStream;
import java.util.Scanner;

public class Main {
    public static Scanner in = new Scanner(System.in);
    public static PrintStream out = System.out;


   // счетчик обменов и сравнений
    static int swaps = 0;
    static int comparisons = 0;


   // для сокращения кода, функция, которая делает обмены
    static void swap(int[] a, int i, int j) {
        int t = a[i];
        a[i] = a[j];
        a[j] = t;
        swaps++;
    }

   // сам алгоритм сортировки
   // добавляется флаг, который остановит цикл, когда уже всё отсортируется
   // не делая лишнюю итерацию( поэтому у нас уже 35 сравнений, так как изначально
   // 9 на своём месте
    static void bubbleSortMod(int[] a) {
        for (int i = 1; i < a.length; i++) {
            boolean flag = true;
            for (int j = 0; j < a.length - i; j++) {
                comparisons++;
                if (a[j] > a[j + 1]) {
                    swap(a, j, j + 1);
                    flag = false;
                }
            }
            if (flag)
                break;
        }
    }

    public static void main(String[] args) {
        int[] a = {5, 7, 6, 1, 8, 3, 4, 2, 9};

        bubbleSortMod(a); // сортируем

        for (int i = 0; i < a.length; i++) { // вывод отсортированной перестановки
            out.print(a[i] + " ");
        }
        out.println();
        out.println("Количество обменов " + swaps);
        out.println("Количество сравнений " + comparisons);
    }
}

```

### 6. Output Задания 3 ( модицифированный пузырёк)
 ```
1 2 3 4 5 6 7 8 9 
Количество обменов 18
Количество сравнений 35

 ```
#### 3) Сортировка выбора максимума
```java

import java.io.PrintStream;
import java.util.Scanner;

public class Main {
    public static Scanner in = new Scanner(System.in);
    public static PrintStream out = System.out;


   // счетчик обменов и сравнений
    static int swaps = 0;
    static int comparisons = 0;


   // для сокращения кода, функция, которая делает обмены
    static void swap(int[] a, int i, int j) {
        int t = a[i];
        a[i] = a[j];
        a[j] = t;
        swaps++;
    }

   // сам алгоритм сортировки
   // обмены здесь сразу на конечную отсортированную позицию, поэтому их здесь меньше

    static void selectionSort(int[] a) {
        for (int i = a.length - 1; i > 0; i--) {
            int maxId = 0;
            for (int j = 1; j <= i; j++) {
                comparisons++;
                if (a[j] > a[maxId]) {
                    maxId = j;
                }
            }
            swap(a, i, maxId);
        }
    }

    public static void main(String[] args) {
        int[] a = {5, 7, 6, 1, 8, 3, 4, 2, 9};

        selectionSort(a); // сортируем

        for (int i = 0; i < a.length; i++) { // вывод отсортированной перестановки
            out.print(a[i] + " ");
        }
        out.println();
        out.println("Количество обменов " + swaps);
        out.println("Количество сравнений " + comparisons);
    }
}

```

### 6. Output Задания 3 ( выбора максимума )
 ```
1 2 3 4 5 6 7 8 9 
Количество обменов 8
Количество сравнений 36

 ```

#### 4) Сортировка встваками
```java

import java.io.PrintStream;
import java.util.Scanner;

public class Main {
    public static Scanner in = new Scanner(System.in);
    public static PrintStream out = System.out;


   // счетчик обменов и сравнений
    static int swaps = 0;
    static int comparisons = 0;


   // для сокращения кода, функция, которая делает обмены
    static void swap(int[] a, int i, int j) {
        int t = a[i];
        a[i] = a[j];
        a[j] = t;
        swaps++;
    }

   // сам алгоритм сортировки
   // обменов здесь больше чем в выборе максимума, но меньше сравнений
   // так как перестановка частично упорядочена

    static void insertionSort(int[] a) {
        for (int i = 1; i < a.length; i++) {
            int t = a[i];
            int j = i - 1;
            while (j >= 0) {
                comparisons++;
                if (a[j] > t) {
                    swaps++;
                    a[j + 1] = a[j];
                    j--;
                } else break;
            }
            a[j + 1] = t;
        }
    }

    public static void main(String[] args) {
        int[] a = {5, 7, 6, 1, 8, 3, 4, 2, 9};

        insertionSort(a); // сортируем

        for (int i = 0; i < a.length; i++) { // вывод отсортированной перестановки
            out.print(a[i] + " ");
        }
        out.println();
        out.println("Количество обменов " + swaps);
        out.println("Количество сравнений " + comparisons);
    }
}

```

### 6. Output Задания 3 ( вставками )
 ```
1 2 3 4 5 6 7 8 9 
Количество обменов 18
Количество сравнений 25

 ```
#### 4) Сортировка слиянием

java
```
import java.io.PrintStream;
import java.util.Scanner;

public class Main {
    public static Scanner in = new Scanner(System.in);
    public static PrintStream out = System.out;


   // счетчик обменов и сравнений
    static int swaps = 0;
    static int comparisons = 0;


   // для сокращения кода, функция, которая делает обмены
    static void swap(int[] a, int i, int j) {
        int t = a[i];
        a[i] = a[j];
        a[j] = t;
        swaps++;
    }

   // сам алгоритм сортировки
   // вышло больше обменов, однако это не обмены, а копирования, а они
   // легче компьютеру

    static void mergeSort(int[] a, int left, int right) {
        if (left < right) {
            int mid = left + (right - left) / 2;

            mergeSort(a, left, mid);
            mergeSort(a, mid + 1, right);

            merge(a, left, mid, right);
        }
    }

    static void merge(int[] a, int left, int mid, int right) {
        int[] t = new int[right - left + 1];
        int i = left;
        int j = mid + 1;
        int k = 0;

        while (i <= mid && j <= right) {
            comparisons++;
            if (a[i] <= a[j])
                t[k++] = a[i++];
            else
                t[k++] = a[j++];
        }

        while (i <= mid)
            t[k++] = a[i++];
        while (j <= right)
            t[k++] = a[j++];
        for (i = 0; i < t.length; i++) {
            a[left + i] = t[i];
            swaps++;
        }
    }
    public static void main(String[] args) {
        int[] a = {5, 7, 6, 1, 8, 3, 4, 2, 9};

        mergeSort(a,0,a.length-1); // сортируем

        for (int i = 0; i < a.length; i++) { // вывод отсортированной перестановки
            out.print(a[i] + " ");
        }
        out.println();
        out.println("Количество обменов " + swaps);
        out.println("Количество сравнений " + comparisons);
    }
}
```
### 6. Output Задания 3 ( слиянием )
 ```
1 2 3 4 5 6 7 8 9 
Количество обменов 29
Количество сравнений 21

 ```
#### 5) Сортировка быстрая сортировка
```java

import java.io.PrintStream;
import java.util.Scanner;

public class Main {
    public static Scanner in = new Scanner(System.in);
    public static PrintStream out = System.out;


   // счетчик обменов и сравнений
    static int swaps = 0;
    static int comparisons = 0;


   // для сокращения кода, функция, которая делает обмены
    static void swap(int[] a, int i, int j) {
        int t = a[i];
        a[i] = a[j];
        a[j] = t;
        swaps++;
    }

   // сам алгоритм сортировки

    public static void quickSort(int[] a, int low, int high) {
        if (low < high) {

            int middle = low + (high - low) / 2;
            int pivot = a[middle];


            int i = low, j = high;
            while (i <= j) {
                while (a[i] < pivot) {
                    i++;
                    comparisons++;
                }
                while (a[j] > pivot) {
                    j--;
                    comparisons++;
                }
                comparisons++;
                if (i <= j) {
                    swap(a, i, j);
                    i++;
                    j--;
                }
            }

            quickSort(a, low, j);
            quickSort(a, i, high);
        }
    }
    public static void main(String[] args) {
        int[] a = {5, 7, 6, 1, 8, 3, 4, 2, 9};

        quickSort(a, 0 ,a.length-1); // сортируем

        for (int i = 0; i < a.length; i++) { // вывод отсортированной перестановки
            out.print(a[i] + " ");
        }
        out.println();
        out.println("Количество обменов " + swaps);
        out.println("Количество сравнений " + comparisons);
    }
}

```

### 6. Output Задания 3 ( быстрая сортировка )
 ```
1 2 3 4 5 6 7 8 9 
Количество обменов 9
Количество сравнений 26

 ```

####  6) Сортировка двоичной кучкой
```java

import java.io.PrintStream;
import java.util.Scanner;

public class Main {
    public static Scanner in = new Scanner(System.in);
    public static PrintStream out = System.out;


   // счетчик обменов и сравнений
    static int swaps = 0;
    static int comparisons = 0;


   // для сокращения кода, функция, которая делает обмены
    static void swap(int[] a, int i, int j) {
        int t = a[i];
        a[i] = a[j];
        a[j] = t;
        swaps++;
    }

   // сам алгоритм сортировки
   // вышло больше сравнений, но алгоритм не требует дополнительной памяти
   
    static void heapSort(int[] a) {
        int n = a.length;

        for (int i = n / 2 - 1; i >= 0; i--) {
            heapify(a, n, i);
        }

        for (int i = n - 1; i > 0; i--) {
            swap(a, 0, i);
            heapify(a, i, 0);
        }
    }

    static void heapify(int[] a, int n, int i) {
        int largest = i;
        int l = 2 * i + 1;
        int r = 2 * i + 2;

        if (l < n) {
            comparisons++;
            if (a[l] > a[largest])
                largest = l;
        }
        if (r < n) {
            comparisons++;
            if (a[r] > a[largest])
                largest = r;
        }
        if (largest != i) {
            swap(a, i, largest);
            heapify(a, n, largest);
        }
    }
    public static void main(String[] args) {
        int[] a = {5, 7, 6, 1, 8, 3, 4, 2, 9};

        heapSort(a); // сортируем

        for (int i = 0; i < a.length; i++) { // вывод отсортированной перестановки
            out.print(a[i] + " ");
        }
        out.println();
        out.println("Количество обменов " + swaps);
        out.println("Количество сравнений " + comparisons);
    }
}

```

### 6. Output Задания 3 ( двоичной кучкой )
 ```
1 2 3 4 5 6 7 8 9 
Количество обменов 22
Количество сравнений 33

 ```
