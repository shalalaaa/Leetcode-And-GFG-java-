
public class KthElement {

    static int selectionSort(int[] arr, int k) {
        int n = arr.length;

        for (int i = 0; i < k; i++) {

            int min = Integer.MAX_VALUE;
            int mindx = -1;

            for (int j = i; j < n; j++) {
                if (arr[j] < min) {
                    min = arr[j];
                    mindx = j;
                }
            }

            // Swap
            int temp = arr[i];
            arr[i] = arr[mindx];
            arr[mindx] = temp;
        }

        return arr[k - 1];
    }

    public static void main(String[] args) {
        int[] arr = {7, 10, 4, 3, 20, 15};
        int k = 3;

        System.out.println(selectionSort(arr, k));
    }
}


//Arrays.sort(arr);
//System.out.print(arr[k-1]);       
//This is far better than any other methord its T.C. is O(nlogn)