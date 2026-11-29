# DISCRETE-MATHEMATICS
## Отчет по Заданиям

#### № группы: `ПМ-2602`

#### Выполнил: `Касьянов Максим Дмитриевич`


### Cодержание:

- [Задание 1](#1-Задание-1)
- [Входные и выходные данные](#2-входные-и-выходные-данные)
- [Выбор структуры данных](#3-выбор-структуры-данных)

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
   то есть к 2 и там смотрим. Как только находим нужный блок, смотрим следующий, то есть для следующей цифре в нашей перестановке( то есть второй)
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

               // Если да, то смотрим следующую цифру в перестановке( под вторым номером)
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
        int k = 8; // Мой номер - 8
        int m = 181440 + 1000 * k; // мой номер перестановки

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

