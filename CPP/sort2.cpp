#include <iostream>
#include <fstream>
#include <vector>
#include<list>

using namespace std;

void merge(vector<int> &arr, int low, int mid, int high){
    vector<int> temp;
    int left = low;
    int right = mid+1;
    while (left<= mid && right<= high){
        if(arr[left]<=arr[right]){
            temp.push_back(arr[left]);
            left++;
        }
        else{
            temp.push_back(arr[right]);
            right++;
        }
    }
    while(left<=mid ){
        temp.push_back(arr[left]);
        left++;
    }
    while(right<=high){
        temp.push_back(arr[right]);
        right++;
    }
    for (int i = low; i <= high;i++){
        arr[i] = temp[i - low];
    }
}

void mergeSort(vector<int> &arr, int low, int high){
    if(low<high){
        int mid = (low + high) / 2;
        mergeSort(arr, low, mid);
        mergeSort(arr, mid+1, high);
        merge(arr, low, mid, high);
    }
}

int partition(vector<int> &arr, int low, int high){
    int pivot = arr[low];
    int i = low, j = high;
    while(i<j){
        while(arr[i]<=pivot&&i<=high-1)
            i++;
        while(arr[j]>pivot&&j>=low+1)
            j--;
        if (i<j)
            swap(arr[i], arr[j]);
    }
    swap(arr[low], arr[j]);
    return j;
}

void quickSort(vector<int> &arr, int low, int high){
    if(low<high){
        int par = partition(arr, low, high);
        quickSort(arr, low, par - 1);
        quickSort(arr, par + 1, high);
    }
}


int main(){
    vector<int> arr = {2, 5, 3, 4, 1};
    // int n = sizeof(arr) / sizeof(arr[0]);  // in array
    int n = arr.size();
    cout << "Original Array: ";
    for(int itt: arr)
        cout << " " << itt;
    cout << endl;

    mergeSort(arr, 0, n-1);
    quickSort(arr, 0, n - 1);

    cout
        << "Sorted Array: ";
    for(int itt: arr)
        cout << " " << itt;
    cout << endl;
}