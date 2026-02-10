#include <iostream>
#include <fstream>
#include <vector>

using namespace std;

void selectionSort(int arr[], int n)
{
    for (int i = 0; i <= n - 2; i++)
    {
        int min = i;
        for (int j = i + 1; j <= n - 1; j++)
        {
            if (arr[j] < arr[min])
                min = j;
        }
        int temp = arr[i];
        arr[i] = arr[min];
        arr[min] = temp;
    }
}
void bubbleSort(int arr[], int n)
{
    for (int i = n - 1; i >= 0; i--)
    {
        int didSwap = 0;
        for (int j = 0; j < i; j++)
        {
            if (arr[j] > arr[j + 1])
            {
                swap(arr[j], arr[j + 1]);
                didSwap++;
            }
        }
        if(didSwap==0)
            break;
    }
}

void insertionSort(int arr[], int n){
    for (int i = 0; i <= n - 1;i++){
        int j = i;
        while(j>0 && arr[j-1]>arr[j]){
            swap(arr[j - 1], arr[j]);
            j--;
        }
    }
}



int main()
{
    int arr[] = {36, 31, 46, 23, 77};
    int n = sizeof(arr) / sizeof(arr[0]);
    cout << "Original Array: ";
    // for (int it : arr) //Only in Vectors
    for (int i = 0; i < n; i++)
        // cout << " " << it;
        cout << " " << arr[i];
    cout << endl;
    // selectionSort(arr, n);
    // bubbleSort(arr, n);
    insertionSort(arr, n);
    cout
        << "Sorted Array: ";
    // for (int it : arr)
    for (int i = 0; i < n; i++)
        // cout << " " << it;
        cout << " " << arr[i];
    cout << endl;
}