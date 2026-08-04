public class Sorting {
    public static void main(String args[]) {
        int n1[]={6,5,2,8,9,4};

        // bubble sort T=O(n^2) [continuous swapping]
        System.out.print("Bubble Sort : ");
        bubbleSort(n1);
        System.out.println();

        // selection sort T=O(n^2) [fixed swapping n]
        System.out.print("Selection Sort : ");
        selectionSort(n1);
        System.out.println();

        // insertion sort T=O(n^2) [shifting]
        System.out.print("Insertion Sort : ");
        insertionSort(n1);
        System.out.println();

        // quick sort
        // Time Complexity: Best = O(n log n), Average = O(n log n), Worst = O(n^2)
        // Space Complexity: Best/Average = O(log n), Worst = O(n)
        System.out.print("Quick Sort : ");
        quickSort(n1, 0, n1.length-1);
        for(int j=0;j<n1.length;j++){
            System.out.print(n1[j]+" ");
        }
        System.out.println();

        // merge sort
        // Time Complexity: Best = O(n log n), Average = O(n log n), Worst = O(n log n)
        // Space Complexity: O(n)
        System.out.print("Merge Sort : ");
        mergeSort(n1, 0, n1.length-1);
        for (int i = 0; i < n1.length; i++) {
            System.out.print(n1[i] + " ");
        }
        System.out.println();
    }

    private static void mergeSort(int[] arr, int left, int right) {
        if(left<right){
            int mid = (left+right)/2;
            mergeSort(arr, left, mid);
            mergeSort(arr, mid+1, right);
            merge(arr, left, mid, right );
        }
    }
    public static void merge(int[] arr, int left, int mid, int right) {
        int[] temp = new int[right - left + 1];

        int i = left;
        int j = mid + 1;
        int k = 0;

        while (i <= mid && j <= right) {
            if (arr[i] <= arr[j]) {
                temp[k++] = arr[i++];
            } else {
                temp[k++] = arr[j++];
            }
        }
        while (i <= mid) {
            temp[k++] = arr[i++];
        }
        while (j <= right) {
            temp[k++] = arr[j++];
        }

        for (i = 0; i < temp.length; i++) {
            arr[left + i] = temp[i];
        }
    }

    public static void quickSort(int[] arr, int low, int high) {
        if (low < high) {
            int par = partition(arr, low, high);
            quickSort(arr, low, par-1);
            quickSort(arr, par+1, high);
        }
    }

    private static int partition(int[] arr, int low, int high) {
        int pivot = arr[high];
        int i = low - 1;
        for (int j = low; j < high; j++) {
            if (arr[j] <= pivot) {
                i++;
                int temp = arr[i];
                arr[i] = arr[j];
                arr[j] = temp;
            }
        }
        int temp = arr[i+1];
        arr[i+1] = arr[high];
        arr[high] = temp;
        return i+1;
    }

    public static void bubbleSort(int[] num){
        for(int i=0;i<num.length;i++){
            for(int j=i+1;j<num.length;j++){
                if(num[i]>num[j]){
                    int temp=num[i];
                    num[i]=num[j];
                    num[j]=temp;
                }
            }
        }
        for(int i=0;i<num.length;i++){
            System.out.print(num[i]+" ");
        }
    }

    public static void selectionSort(int[] num){
        for (int i = 0; i < num.length - 1; i++) {
            int min = i;
            for (int j = i + 1; j < num.length; j++) {
                if (num[j] < num[min]) {
                    min = j;
                }
            }
            int temp = num[min];
            num[min] = num[i];
            num[i] = temp;
        }
        for (int i = 0; i < num.length; i++) {
            System.out.print(num[i]+" ");
        }
    }
    public static void insertionSort(int[] num){
        for (int i = 1; i < num.length; i++) {
            int key = num[i];
            int j = i-1;
            while (j>=0 && num[j] > key) {
                num[j + 1] = num[j];
                j--;
            }
            num[j+1] = key;
        }
        for (int i = 0; i < num.length; i++) {
            System.out.print(num[i]+" ");
        }
    }
}
