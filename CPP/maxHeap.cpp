#include <iostream>
#include <vector>
#include <algorithm>
#include <stdexcept>
#include <queue>      // priority_queue

using namespace std;

class MaxHeap{
private:
    vector<int> heap;

public:
    // Utility Func
    int parent(int i){
        return (i-1)/2;
    }

    int leftChild(int i){
        return 2*i+1;
    }
    
    int rightChild(int i){
        return 2*i+2;
    }

    bool empty(){           // STL -> pq.empty()
        return heap.empty();
    }

    int size(){             // STL -> pq.size()
        return heap.size();
    }

    int top(){              // STL -> pq.top()
        if(heap.empty()) throw runtime_error("Heap is empty");
        return heap[0];
    }

    void printHeap(){
        for(int x:heap){
            cout<<x<<" ";
        } 
        cout<<"\n";
    }

    // Heapify Up (used for Insertion)
    // STL automatically performs this when using pq.push()
    void heapifyUp(int idx){
        while(idx>0){
            int p=parent(idx);
            if(heap[p]>=heap[idx]) break;
            swap(heap[p], heap[idx]);
            idx=p;
        }
    }

    // Heapify Down (used for Deletion)
    // STL automatically performs this when using pq.pop()
    void heapifyDown(int idx){
        int n=heap.size();
        while(true){
            int left=leftChild(idx);
            int right=rightChild(idx);
            int largest=idx;

            if(left<n && heap[left]>heap[largest]){
                largest=left;
            }
            if(right<n && heap[right]>heap[largest]){
                largest=right;
            }
            if(largest==idx) break;

            swap(heap[idx], heap[largest]);
            idx=largest;
        }
    }

    void push(int val){         // STL -> pq.push(val)
        heap.push_back(val);
        heapifyUp(heap.size()-1);
    }

    void insert(int val){       // mannual
        heap.push_back(val);
        int index=heap.size()-1;
        while(index>0){
            int p=(index-1)/2;
            if(heap[p]>=heap[index]) break;
            swap(heap[p], heap[index]);
            index=p;
        }
    }

    void pop(){             // STL -> pq.pop()
        if(heap.empty()) return;
        heap[0]=heap.back();
        heap.pop_back();
        if(!heap.empty()){
            heapifyDown(0);
        }
    }

    void deleteRoot(){           // STL -> pq.pop()
        if(heap.empty()) return;
        swap(heap[0], heap[heap.size()-1]);
        heap.pop_back();
        int index=0;
        while(true){
            int left=2* index +1;
            int right= 2*index+2;
            int largest=index;
            if(left<heap.size() && heap[left]>heap[largest]){
                largest = left;
            }
            if(right<heap.size() && heap[right]>heap[largest]){
                largest=right;
            }
            if(largest==index) break;
            swap (heap[index], heap[largest]);
            index=largest;
        }
    }

    // STL constructor: priority_queue<int> pq(arr.begin(), arr.end());
    void buildHeap(vector<int> arr){
        heap=arr;
        for(int i=heap.size()/2-1;i>=0;i--){
            heapifyDown(i);
        }
    }

    vector<int> heapSort(){
        vector<int> temp=heap;
        vector<int> ans;
        while(!heap.empty()){
            ans.push_back(top());
            pop();
        }
        reverse(ans.begin(), ans.end());
        heap=temp;
        return ans;
    }
};

int main(){

    MaxHeap h;

    // ============================================================
    // STL PRIORITY QUEUE IMPORTANT SYNTAX
    // ============================================================

    priority_queue<int> pq;      // Max Heap (default)

    priority_queue<int, vector<int>, greater<int>> minPQ;   // Min Heap

    vector<int> nums={4,10,3,5,1};

    priority_queue<int> pq2(nums.begin(), nums.end()); // Build heap from vector

    // ---------- Important Methods ----------

    pq.push(40);          // Insert element
    pq.push(20);
    pq.push(80);

    pq.top();             // Returns largest element

    pq.pop();             // Removes largest element

    pq.empty();           // true if empty

    pq.size();            // Number of elements

    // ============================================================


    cout<<"Insertion\n";

    h.insert(40);
    h.insert(10);
    h.insert(50);
    h.insert(20);
    h.insert(60);
    h.insert(15);

    h.printHeap();

    cout<<"\nTop = "<<h.top()<<"\n";

    cout<<"\nDelete Root\n";

    h.deleteRoot();

    h.printHeap();

    cout<<"\nPush 100\n";

    h.push(100);

    h.printHeap();

    cout<<"\nPop\n";

    h.pop();

    h.printHeap();

    cout<<"\nBuild Heap\n";

    vector<int> arr={4,10,3,5,1,20,15};

    h.buildHeap(arr);

    h.printHeap();

    cout<<"\nHeap Sort\n";

    vector<int> sorted=h.heapSort();

    for(int x:sorted)
        cout<<x<<" ";

    cout<<endl;

    return 0;
}