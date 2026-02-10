#include <iostream>
using namespace std;

class Node {
public:
    int data;
    Node* next;
    Node* prev;

    Node(int val) {
        data = val;
        next = nullptr;
        prev = nullptr;
    }
};

class DoublyLinkedList {
private:
    Node* head;

public:
    DoublyLinkedList() {
        head = nullptr;
    }

    void createList(int val) {
        head = new Node(val);
    }

    void insertLeft(int find, int val) {
        if (head == nullptr) {
            cout << "No Linked List Exists\n";
            return;
        }

        Node* temp = head;
        Node* newNode = new Node(val);

        while (temp != nullptr && temp->data != find) {
            temp = temp->next;
        }

        if (temp == nullptr) {
            cout << "No node found with value " << find << endl;
            delete newNode;
            return;
        }

        newNode->next = temp;
        newNode->prev = temp->prev;

        if (temp->prev != nullptr)
            temp->prev->next = newNode;
        else
            head = newNode; // inserting before the first node

        temp->prev = newNode;
    }

    void deleteVal(int del) {
        if (head == nullptr) {
            cout << "Linked List doesn't exist\n";
            return;
        }

        Node* temp = head;

        while (temp != nullptr && temp->data != del) {
            temp = temp->next;
        }

        if (temp == nullptr) {
            cout << "No node found with value " << del << endl;
            return;
        }

        if (temp->prev != nullptr)
            temp->prev->next = temp->next;
        else
            head = temp->next; // deleting the first node

        if (temp->next != nullptr)
            temp->next->prev = temp->prev;

        delete temp;
    }

    void display() {
        if (head == nullptr) {
            cout << "Empty Linked List\n";
            return;
        }

        cout << "Linked List = ";
        Node* temp = head;
        while (temp != nullptr) {
            cout << temp->data << "\t";
            temp = temp->next;
        }
        cout << endl;
    }
};

int main() {
    DoublyLinkedList dll;
    int choice, data, pos;

    cout << "\n1. Create a new LL\t2. Insert Left to\t3. Delete by value\t4. Display\t5. Exit\n";

    while (true) {
        cout << "\nEnter your choice: ";
        cin >> choice;

        switch (choice) {
            case 1:
                cout << "Enter value: ";
                cin >> data;
                dll.createList(data);
                break;
            case 2:
                cout << "Enter value: ";
                cin >> data;
                cout << "Enter to the left of value: ";
                cin >> pos;
                dll.insertLeft(pos, data);
                break;
            case 3:
                cout << "Enter value to delete: ";
                cin >> data;
                dll.deleteVal(data);
                break;
            case 4:
                dll.display();
                break;
            case 5:
                return 0;
            default:
                cout << "Invalid choice!" << endl;
        }
    }
}
