// #include <bits/stdc++.h>
#include <iostream>
#include <fstream>
#include <string>
#include <cmath>
#include<list>
#include <queue>
#include <set>
#include <map>

using namespace std;

void explainPair()
{ // utility
    cout << "Pairs" << endl;
    pair<int, int> p1 = {1, 2};
    cout << p1.second << " " << p1.first << endl;
    pair<int, pair<int, int>> p2 = {3, {4, 5}};
    cout << p2.second.second << " " << p2.second.first << " " << p2.first << endl;
    pair<int, int> p3[] = {{6, 7}, {8, 9}};
    cout << p3[0].second << " " << p3[1].first << endl;
}

void explainVector()
{ // container
    cout << "Vectors" << endl;
    vector<int> v1(3, 4);
    v1.push_back(1);
    v1.emplace_back(2);
    // for (int val: v1){
    //     cout << val << " ";
    // }
    v1.erase(v1.begin() + 4);
    v1.erase(v1.begin() + 1, v1.begin() + 3);
    v1.insert(v1.begin() + 1, 9);
    v1.insert(v1.begin(), 3, 10);
    for (vector<int>::iterator itt = v1.begin(); itt != v1.end(); itt++)
        cout << *(itt) << " ";
    cout << "\n\t " << *(v1.begin()) << " " << v1.at(1) << " " << v1.back() << " " << *(--v1.end()) << "\t " << *(--v1.rend()) << " " << *v1.rbegin()<<"\t\t"<<v1.size();
    cout << endl;
    vector<pair<int, int>> v2;
    v2.push_back({3, 4});
    v2.emplace_back(5, 6);
    // for (auto p : v2) {
    //     cout << "(" << p.first << ", " << p.second << ") ";
    // }
    for (auto itt = v2.begin(); itt != v2.end(); itt++)
        cout << "(" << itt->first << ", " << itt->second << ") ";
    cout << endl;
    vector<int> v3(2, 5); // it can be increased even if it is pre-defined to 2
    v3.emplace_back(4);
    v3.insert(v3.end(), v1.begin(), v1.end());
    v3.pop_back();
    // v3.emplace_front(); // Does not exist in Vectors
    for (auto itt : v3)
        cout << itt << " "; // NO pointers required
    cout << endl;
    v1.swap(v3);
    v3.clear();
    cout << "v1 " << v1.empty() << v1.size() << endl;
}

void explainList(){
    cout << "Lists\n";
    list<int> ls1;
    ls1.push_back(5);
    ls1.emplace_back(4);
    cout << "\t" << ls1.front() << "\t"<< ls1.back() << "\t"<<ls1.size() << "\t"<<ls1.empty() << endl;
    list<pair<int, int>> ls2;
    ls2.push_front({3, 2});
    ls2.emplace_front(7, 6);
    // begin, end , rbegin, rend, size, swap, clear, insert
}

void explainDequeue(){
    cout << "Deque\n";
    deque<int> dq;
    dq.push_back(11);
    dq.emplace_back(1);
    dq.push_front(2);
    dq.emplace_front(22);
    dq.pop_back();
    dq.pop_front();
    for(auto itt:dq)
    cout << itt << "  ";
    cout << endl;
    // begin, end , rbegin, rend, size, swap, clear, insert
}

void explainStack(){
    cout << "Stack\n";
    stack<int> st1, st2;
    st1.push(5);
    st1.emplace(6);
    cout << st1.top()<<endl;
    st1.pop();
    st2.swap(st1);
    cout << st2.top() << st2.size() << st2.empty() << endl;
}

void explainQueue(){
    cout << "\nQueue\n";
    queue<int> q1;
    q1.push(1);
    q1.emplace(2);
    q1.push(1);
    q1.pop();
    q1.back() += 3;
    cout << q1.back()<<"   ";
    cout << q1.front()<<endl;
}

void priorityQueue(){
    cout << "\nPriority Queue\n";
    //Max Heap
    priority_queue<int> pq;
    pq.push(5);
    pq.push(1);
    pq.emplace(2);
    pq.push(10); //(10,5,2,1)
    cout << pq.top()<< "    ";
    pq.pop();
    
    //Min Heap
    priority_queue<int, vector<int>, greater<int>> pq1;
    pq1.push(5);
    pq1.push(1);
    pq1.emplace(2);
    pq1.pop();
    pq1.push(10); //(2,5,10)
    cout << pq1.top()<< endl;
}

void explainSet(){ // Sorted and Unique
    cout << "\nSet\n";
    // unordered_set<int> st; // Random Order but Unique element
    set<int> st;
    st.insert(5);
    st.insert(1);
    st.emplace(1);
    st.insert(10); //(10,5,1)
    auto it1 = st.find(5);  // returns 1(index)
    auto it2 = st.find(7);  // if it doesnt exist in set then points to end 
    st.erase(5);
    // st.erase(it1, it3);
    cout << st.count(10)<<endl;  // Bcz of unique always 1 for exist and 0 for doesn't exist
}

void explainMultiSet(){ //same as Set, but stores duplicate elements also
    cout << "\nMulti Set\n";
    multiset<int> ms;
    ms.insert(5);
    ms.insert(1);
    ms.emplace(1);
    ms.insert(10); //(10,5,1,1)
    // ms.erase(1); //(10,5)
    int cnt = ms.count(1);
    ms.erase(ms.find(1)); // only one 1 will be erased
    // ms.erase(ms.find(1), ms.find(1)+2); // both 1 will be erased
    // ⚠️ INVALID: ms.find(1)+2 — You cannot do arithmetic on iterators
    // To erase all 1s:
    ms.erase(1); // removes all 1s
}

void explainMap(){
    cout << "\nMap\n";
    //Keys are Unique but values can be anything (Sorted based on Keys)
    // multimap<int, int> mmmp; //same as map but stores duplicate also
    // unordered_map<int, int> umpp;  // Random Order but Unique element
    map<int, int> mpp1;
    // map<int, pair<int,int>> mpp2;
    map<pair<int,int>, int> mpp3;
    mpp1[1] = 111;
    mpp1.emplace(3, 1);
    mpp1.insert ({2, 122});
    for(auto it: mpp1){
        cout << it.first << " " << it.second << endl;
    }
    auto it = mpp1.find(2);
    // auto it = mpp1.lower_bound(2);
    // auto it = mpp1.upper_bound(3);
    // cout << *(it)->second; //122  Wrong use of -> and * together
    cout << it->second << endl;
    //({1,111}, {2.122}, {3.1}) //If it doesn't exist then it will print 0 or NULL
    mpp3[{2, 3}] = 202;

}

int main()
{
    cout << "Hello" << endl;
    explainPair();
    explainVector();
    explainList();
    explainDequeue();
    explainStack();
    explainQueue();
    priorityQueue();
    explainSet();
    explainMultiSet();
    explainMap();
    return 0;
}