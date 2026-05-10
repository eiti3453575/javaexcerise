import java.util.Scanner;
public class Summery {
public static void main(String[] args) {
Scanner in = new Scanner(System.in);
int[] database = new int[50];
int count = 0;
int choice;
System.out.println("Enter 0 to add a new classroom.");
System.out.println("Enter 1 to delete a hybrid classroom.");
System.out.println("Enter 2 to search for a specific classroom.");
System.out.println("Enter 3 to print all the classrooms for a specific Machon.");
System.out.println("Enter 4 to print all the hybrid classrooms.");
System.out.println("Enter 5 to exit.");
do {
    System.out.print("\nEnter your choice: ");
    choice = in.nextInt();
    switch (choice) {
    case 0:
    System.out.print("Enter the code of the classroom to add: ");
    int newCode = in.nextInt();
    if (isValidCode(newCode)) {
    count = newClass(database, count, newCode);
    printAll(database, count);
    } else {
           System.out.println("ERROR");
    }
      break;
    case 1:
    System.out.print("Enter the code of the classroom to delete: ");
    int delCode = in.nextInt();
    count = delClass(database, count, delCode);
    printAll(database, count);
      break;
    case 2:
    System.out.print("Enter the code of the classroom to search for: ");
    int searchCode = in.nextInt();
    if (searchClass(database, count, searchCode) != -1)
    System.out.println("Found");
    else
    System.out.println("Not found");
      break;
    case 3:
    System.out.print("Enter the code of the Machon: ");
    int machonCode = in.nextInt();
    if (machonCode >= 10 && machonCode <= 99)
    printCode(database, count, machonCode);
    else
    System.out.println("ERROR");
      break;
    case 4:
    printAll(database, count);
      break;
    case 5:
    System.out.println("יציאה מהתוכנית...");
      break;
       default:
    System.out.println("ERROR");
                }
    if (choice != 5)
        System.out.print("Enter your next choice: ");
            } while (choice != 5);
        }
public static int newClass(int[] db, int count, int code) {
    if (searchClass(db, count, code) != -1)
        return count;
    if (count >= db.length)
        return count;
    int i = count - 1;
    while (i >= 0 && db[i] > code) {
        db[i + 1] = db[i];
        i--;
    }
    db[i + 1] = code;
    return count + 1;
}
public static int delClass(int[] db, int count, int code) {
            int index = searchClass(db, count, code);
            if (index == -1)
                return count;
            for (int i = index; i < count - 1; i++) {
                db[i] = db[i + 1];
            }
            return count - 1;
        }
public static void printAll(int[] db, int count) {
            for (int i = 0; i < count; i++) {
                System.out.print(db[i] + " ");
            }
            System.out.println();
        }
public static int searchClass(int[] db, int count, int code) {
            for (int i = 0; i < count; i++) {
                if (db[i] == code) return i;
            }
            return -1;
        }
public static void printCode(int[] db, int count, int machon) {
    for (int i = 0; i < count; i++) {
        if (db[i] / 1000 == machon) {
            System.out.print(db[i] + " ");
        }
    }
    System.out.println();
}
public static boolean isValidCode(int code) {
    return code >= 10000 && code <= 99999;
        }
    }

