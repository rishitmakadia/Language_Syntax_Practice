#include <iostream>
#include <fstream>
#include <string>
#include <cmath>

using namespace std;

int add(int a, int b)
{
    return a + b;
}
int factorial(int n)
{
    if (n == 0)
        return 1;
    else
        return n * factorial(n - 1);
}

class Student
{
private:
    string name;
    int age;

public:
    Student()
    {
        name = "Name";
        age = 0;
    }
    void setDetail(string n, int a)
    {
        name = n;
        age = a;
    }
    void showDetail() const
    {
        cout << "Name = " << name << "\nAge = " << age << endl;
    }
};

int main()
{
    cout << "Hello World" << endl;
    string date;
    cout << "Enter Date : ";
    cin >> date;

    int num = 34;
    double numd = 35.43f;
    float numf = (float)numd;

    string firstN = "Rishit";
    string fullN = firstN.append(" Makadia");
    fullN[6] = '5';
    cout << "\n = " << fullN << endl;
    cout << "Length = " << fullN.length() << endl;

    cout << " 2 power 3 = " << pow(2, 3) << endl;
    cout << " sqrt of 3 = " << sqrt(2) << endl;
    cout << " max of 3, 7 = " << max(7, 3) << endl;

    if (fullN[6] < 5)
        cout << "less" << endl;
    else if (fullN[6] > 5)
        cout << "more" << endl;
    else
        cout << "yahoo! DOB no." << endl;

    string result = (num < 50) ? "less than 50" : "more than 50";
    cout << "Conditional Result = " << result << endl;

    switch (num)
    {
    case 34:
        cout << "It's 34" << endl;
        break;
    default:
        cout << "Default statement" << endl;
        break;
    }

    for (int i = 0; i < 3; i++)
    {
        cout << " " << i;
    }

    int i = 3;
    while (i < 6)
    {
        cout << " " << i;
        i++;
    }

    do
    {
        cout << " " << i;
        i++;
    } while (i < 9);
    cout << endl;
    int val = 624;
    int &ref = val;
    cout << "From Reference = " << ref << endl;

    int *ptr = &val;
    cout << "From Pointer = " << *ptr << endl; 

    cout << "Add function : " << add(5, 3) << endl;
    cout << "Factorial function: " << factorial(5) << endl;

    Student s1;
    s1.setDetail("Kia", 1);
    s1.showDetail();

    ofstream outFile("example.txt");
    outFile << "This is demo\nLine 2";
    outFile.close();

    string line;
    ifstream inFile("example.txt");
    if (inFile.is_open())
    {
        cout << "Contents of File \n"<< endl;
        while (getline(inFile, line))
            cout <<line<<endl;
        inFile.close();
    }
    try
    {
        int x = 0;
        if (x == 0)
            throw runtime_error("x is zero");
        cout << "num/0 invalid" << endl;
    }
    catch (exception e)
    {
        cout << "Caught Exception :" << e.what() << endl;
    }

    return 0;
}