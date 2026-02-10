#include <iostream>
#include <fstream>
#include <string>
#include <cmath>
#include <list>

using namespace std;

bool comp(pair<int, int> p1, pair<int, int> p2)
{
    if (p1.second < p2.second)
        return true;
    if (p1.second > p2.second)
        return false;
    if (p1.first > p2.first)  //bcz of descending in first type
        return true;
    return false;
}

void explainExtra()
{
    int a[] = {1, 3, 5, 2};
    sort(a, a + 4);
    sort(a, a + 4, greater<int>()); // Descending Order
    vector<int> v = {4, 2, 5, 1};
    sort(v.begin(), v.end());

    pair<int, int> a1[]={{1, 2}, {2, 1}, {4, 1}};
    // Sort it according to same element and if same then according to first element in descending orden
    sort(a1, a1 + 4, comp);

    int num = 7;
    int cnt = __builtin_popcount(num); // returns no. of 1's in n
    cout << "Number of 1s in binary of " << num << " is: " << cnt << endl;

    string s = "123"; // To print all permutation, start from all sorted
    // sort(s.begin(), s.end()); // make sure it's sorted for next_permutation
    do{
        cout << s << endl;
    } while (next_permutation(s.begin(), s.end()));

    int maxi = *max_element(a, a + 4);
    int mini = *min_element(a, a + 4);
    cout << "Max element: " << maxi << endl;
    cout << "Min element: " << mini << endl;
}

int main()
{
    explainExtra();
}