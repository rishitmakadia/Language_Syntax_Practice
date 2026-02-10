#include <iostream>
#include <fstream>

using namespace std;

// void matrixPattern(){
//     cout << "\nMatrix Pattern"<<endl;
//     for (int i = 0; i < 3; i++)
//     {
//         for (int j = 0; j < 3;j++){
//             cout << " * ";
//         }
//         cout << endl;
//     }
// }
// void trianglePattern(){
//     cout << "\nTriangle Pattern"<<endl;
//     for (int i = 1; i <=3; i++)
//     {
//         for (int j = 0; j < i;j++){
//             cout << " * ";
//         }
//         cout << endl;
//     }
// }
// void triangleNumPattern(){
//     cout << "\nTriangle Number Pattern"<<endl;
//     for (int i = 0; i <3; i++)
//     {
//         for (int j = 1; j <= (i+1);j++){
//             cout << " "<<j<<" ";
//         }
//         cout << endl;
//     }
// }
// void triangleNum1Pattern(){
//     cout << "\nTriangle Number 1 Pattern"<<endl;
//     for (int i = 0; i <3; i++)
//     {
//         for (int j = 0; j <= i;j++){
//             cout << " "<<(i+1)<<" ";
//         }
//         cout << endl;
//     }
// }

// void triangleUlta(){
//     cout << "\nTriangle Ulta Pattern"<<endl;
//     // for (int i = 3; i>0; i--){
//     for (int i = 0; i<3; i++){
//         // for (int j = i; j > 0;j--){
//         for (int j = 0; j < (3-i);j++){
//             cout << " * ";
//         }
//         cout << endl;
//     }
// }
// void triangleNumUlta(){
//     cout << "\nTriangle Numbers Ulta Pattern"<<endl;
//     // for (int i = 3; i>0; i--){
//     for (int i = 0; i<3; i++){
//         // for (int j = i; j > 0;j--){
//         for (int j = 0; j < (3-i);j++){
//             cout << " "<<(j+1)<<" ";
//         }
//         cout << endl;
//     }
// }

// void tree(int n){
//     cout << "\nTree" << endl;
//     for (int i = 0; i < n;i++){
//         for (int j = 0; j<(n-i);j++){
//             cout << "   ";
//         }
//         for (int k = 0; k<(2*i+1);k++){
//             cout << " * ";
//         }
//         cout << endl;
//     }

// }
// void treeUlta(int n){
//     cout << "\nTree Ulta" << endl;
//     for (int i = 0; i < n;i++){
//         for (int j = 0; j<(i+1);j++){
//             cout << "   ";
//         }
//         for (int k = 0; k<(2*(n-i-1)+1);k++){ //2n-(2i+1)
//             cout << " * ";
//         }
//         cout << endl;
//     }
// }
// void treeBoth(int n){
//     tree(n);
//     treeUlta(n);
// }

void pattern10(int n)
{
    cout << endl;
    for (int i = 0; i < (2 * n - 1); i++)
    {
        int start = i + 1;
        if (i >= n)
            start = 2 * n - i;
        for (int j = 0; j < start; j++)
        {
            cout << " * ";
        }
        cout << endl;
    }
}

void triangleBinaryPattern()
{
    cout << "\nTriangle Binary Pattern" << endl;
    bool flag = 1;
    for (int i = 1; i <= 5; i++)
    {
        flag = (i % 2 == 0) ? 0 : 1;
        for (int j = 0; j < i; j++)
        {
            cout << " " << flag << " ";
            flag = flag ? 0 : 1;
        }
        cout << endl;
    }
}

void numPull(int n)
{
    cout << "\nNumerical Pull Pattern" << endl;
    for (int i = 1; i <= n; i++)
    {
        for (int j = 1; j <= i; j++)
        {
            cout << " " << j << " ";
        }
        for (int k = 1; k <= (2 * n - 2 * i); k++)
        {
            cout << "   ";
        }
        for (int n = i; n > 0; n--)
        {
            cout << " " << n << " ";
        }
        cout << endl;
    }
}

void contiNumTriangle()
{
    cout << "\nContinue Number Pattern" << endl;
    int num = 1;
    for (int i = 0; i < 4; i++)
    {
        for (int j = 0; j <= i; j++)
        {
            cout << " " << num << " ";
            num++;
        }
        cout << endl;
    }
}
void charTriangle()
{
    cout << "\nCharacter Triangle Pattern" << endl;
    for (int i = 0; i < 4; i++)
    {
        for (char j = 'A'; j <= 'A' + i; j++)
        {
            cout << " " << j << " ";
        }
        cout << endl;
    }
}

void charTree(int n){
    cout << "\nCharacter Tree" << endl;
    for (int i = 0; i < n;i++){
        for (int j = 0; j<(n-i);j++){
            cout << "   ";
        }
        for (char k = 'A'; k<('A'+i+1);k++){
            cout << " "<<k<<" ";
        }
        for (char l = 'A'+i-1; l>=('A');l--){
            cout << " "<<l<<" ";
        }
        
        cout << endl;
    }
}

void charTri(int n){
    cout << "\nCharacter Tree" << endl;
    for (int i = 0; i < n;i++){
        char ch = 'A' + n - i - 1;
        for (int j = 0; j <= i; j++)
        {
            cout << " " << ch << " ";
            ch++;
        }
        cout << endl;
    }
}

void diamond(int n){
    cout << "\nDiamond" << endl;
    for (int i = 0; i < n;i++){
        for (int j = 0; j < (n-i);j++){
            cout << " * ";
        }
        for (int k = 0; k < (2*i);k++){
            cout << "   ";
        }
        for (int j = 0; j < (n-i);j++){
            cout << " * ";
        }
        cout << endl;
    }
    for (int i = 0; i < n;i++){
        for (int j = 0; j <=i;j++){
            cout << " * ";
        }
        for (int k = 0; k < 2*(n-i-1);k++){
            cout << "   ";
        }
        for (int j = 0; j <=i;j++){
            cout << " * ";
        }
        cout << endl;
    }
}

void diamond2(int n){
    cout << "\nDiamond 2" << endl;
    for (int i = 0; i < n;i++){
        for (int j = 0; j <=i;j++){
            cout << " * ";
        }
        for (int k = 0; k < 2*(n-i-1);k++){
            cout << "   ";
        }
        for (int j = 0; j <=i;j++){
            cout << " * ";
        }
        cout << endl;
    }
    for (int i = 0; i < n-1;i++){
        for (int j = 0; j < ((n-1)-i);j++){
            cout << " * ";
        }
        for (int k = 0; k < (2*(i+1));k++){
            cout << "   ";
        }
        for (int j = 0; j < ((n-1)-i);j++){
            cout << " * ";
        }
        cout << endl;
    }
}
void square(int n){
    cout << "\nSquare" << endl;
    for (int i = 0; i < n;i++){
        for (int j = 0; j < n;j++){
            if(i==0||j==0||i==n-1||j==n-1)
               cout << " * ";
            else
                cout << "   ";
        }
        cout << endl;
    }
}
void mat(int n){
    cout << "\n.  " << endl;
    for (int i = 0; i < (2 * n - 1);i++){
        for(int j = 0; j < (2 * n - 1);j++){
            int top = i,left=j, down=(2*n-1)-1-j, right=(2*n-1)-1-j;
            cout << " "<<(n - min(min(top, down), min(left, right)))<<" ";
        }
        cout << endl;
    }
}

    int main()
{
    // matrixPattern();
    // trianglePattern();
    // triangleNumPattern();
    // triangleNum1Pattern();
    // triangleUlta();
    // triangleNumUlta();
    int n;
    cout << "\nEnter Number: ";
    cin >> n;
    // tree(n);
    // treeUlta(n);
    // treeBoth(n); // Keep it simple, Bro!
    pattern10(n);
    triangleBinaryPattern();
    numPull(n);
    contiNumTriangle();
    charTree(n);
    charTri(n);
    diamond(n);
    diamond2(n);
    square(n);
    mat(n);
}