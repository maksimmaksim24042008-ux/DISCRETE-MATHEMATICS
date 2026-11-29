# DISCRETE-MATHEMATICS
## Отчет по Заданиям

#### № группы: `ПМ-2602`

#### Выполнил: `Касьянов Максим Дмитриевич`


### Cодержание:

- [Задание 1](#1-Задание 1)
- [Входные и выходные данные](#2-входные-и-выходные-данные)
- [Выбор структуры данных](#3-выбор-структуры-данных)

### 4. Задание 1

#### Отчёт:

1. **Ввод данных:**  
   Программа считывает четыре целых числа, обозначенные как `A`, `B`, `C`, `D`.
   Затем создает счётчик `count` и присваивает ему значение - `1`(так как, когда равны даже все четыре квадрата, мы можем поставить 1 квадрат).
   
3. **Проверяем на равенство стороны:**
     Программа сравнивает сторону A и сторону B, если они различны, то счётчик(`count`) увеличивается на 1.
     Затем программа сравнивает сторону C со стороной A и со стороной B, если они различны, то счётчик(`count`) увеличивается на 1.
     Затем программа сравнивает сторону D со стороной A, и со стороной B, и со стороной C, если они различны, то счётчик(`count`) увеличивается на 1.
     Если стороны одинаковые, то программа не увеличивает счётчик(`count`). 
   
5. **Вывод результата:**  
   На экран выводится число(количество квадратов, которые можно разместить в строго убывающей последовательности).


### 5. Программа Для задания 1

```java 
import java.io.PrintStream;
import java.util.Scanner;
import java.util.Arrays;

public class Main {
    public static Scanner in = new Scanner(System.in);
    public static PrintStream out = System.out;

    static void generate(int index, int n, int[] current, boolean[] was){
        if(index== n){
            out.println((Arrays.toString(current)));
            return;
        }

        for (int i = 1; i<= n; i++){
            if( !was[i]){
                current[index]= i;
                was[i] = true;

                generate(index+1,n , current, was);
                was[i] = false;
            }
        }
    }

    public static void main(String[] args) {
        int n = 4;
        int[] current = new int[n];
        boolean[] was= new boolean[n+1];

        generate(0,n, current, was);

    }
}

```


