import java.util.Arrays;

public class BubbleSort {
    public static void main(String[] args) {
        int[] testArr = new int[]{6,3,8,2,6,9,4,11,1};
        bubbleSort(testArr);
        System.out.println("Ours " + Arrays.toString(bubbleSort(testArr)));
        for (int i : testArr) {
            System.out.println(i);
        }
    }

    static int [] bubbleSort(int[] array) {
        boolean sorted = false;
        int temp, n = 1;
        while(!sorted) {
            sorted = true;
            for (int i = 0; i < array.length - n; i++) {
                if (array[i] > array[i+1]) {
                    temp = array[i];
                    array[i] = array[i+1];
                    array[i+1] = temp;
                    sorted = false;
                }
            }
            n++;
        }
        return array;
    }
}
