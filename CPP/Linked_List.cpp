#include <iostream>
using namespace std;

struct Node {
    int data;
    Node* next;
};

void insertBeg(Node** head, int val) {
    Node* newNode = new Node;
    newNode->data = val;
    newNode->next = *head;
    *head = newNode;
}

void insertEnd(Node** head, int val) {
    Node* newNode = new Node;
    newNode->data = val;
    newNode->next = nullptr;

    if (*head == nullptr) {
        *head = newNode;
        return;
    }

    Node* temp = *head;
    while (temp->next != nullptr) {
        temp = temp->next;
    }
    temp->next = newNode;
}

void insertPos(Node** head, int val, int pos) {
    Node* newNode = new Node;
    newNode->data = val;

    if (pos == 0) {
        newNode->next = *head;
        *head = newNode;
        return;
    }

    Node* temp = *head;
    for (int i = 0; temp != nullptr && i < pos - 1; i++) {
        temp = temp->next;
    }

    if (temp == nullptr) {
        cout << "Out of Range\n";
        delete newNode;
        return;
    }

    newNode->next = temp->next;
    temp->next = newNode;
}

void deleteBeg(Node** head) {
    if (*head == nullptr) {
        cout << "Empty LL\n";
        return;
    }
    Node* temp = *head;
    *head = (*head)->next;
    delete temp;
}

void deleteEnd(Node** head) {
    if (*head == nullptr) {
        cout << "Empty LL\n";
        return;
    }

    Node* temp = *head;

    if (temp->next == nullptr) {
        delete temp;
        *head = nullptr;
        return;
    }

    while (temp->next->next != nullptr) {
        temp = temp->next;
    }

    delete temp->next;
    temp->next = nullptr;
}

void deleteVal(Node** head, int val) {
    if (*head == nullptr) {
        cout << "Empty LL\n";
        return;
    }

    Node* temp = *head;

    if (temp->data == val) {
        *head = temp->next;
        delete temp;
        return;
    }

    while (temp->next != nullptr && temp->next->data != val) {
        temp = temp->next;
    }

    if (temp->next == nullptr) {
        cout << "Value not present in LL\n";
        return;
    }

    Node* toDelete = temp->next;
    temp->next = toDelete->next;
    delete toDelete;
}

void display(Node** head) {
    if (*head == nullptr) {
        cout << "Empty LL\n";
        return;
    }

    cout << "Queue = ";
    Node* temp = *head;
    while (temp != nullptr) {
        cout << "\t" << temp->data;
        temp = temp->next;
    }
    cout << endl;
}

int main() {
    Node* head = nullptr;
    int choice, data, pos;

    cout << "\n1. Insert at beginning\t2. Insert at end\t3. Insert at position\n"
         << "4. Delete from beginning\t5. Delete from end\t6. Delete by Value\n"
         << "7. Display\t8. Exit\n";

    while (true) {
        cout << "\nEnter your choice: ";
        cin >> choice;

        switch (choice) {
            case 1:
                cout << "Enter value: ";
                cin >> data;
                insertBeg(&head, data);
                break;
            case 2:
                cout << "Enter value: ";
                cin >> data;
                insertEnd(&head, data);
                break;
            case 3:
                cout << "Enter value & position: ";
                cin >> data >> pos;
                insertPos(&head, data, pos);
                break;
            case 4:
                deleteBeg(&head);
                break;
            case 5:
                deleteEnd(&head);
                break;
            case 6:
                cout << "Enter value to delete: ";
                cin >> data;
                deleteVal(&head, data);
                break;
            case 7:
                display(&head);
                break;
            case 8:
                return 0;
            default:
                cout << "Invalid choice!\n";
        }
    }
    return 0;
}
