import java.util.Scanner;
public class menu {
public static void main(String[] args) {
Scanner in = new Scanner(System.in);
int[]arr = new int[20];
int choice;
do {
System.out.println("\n--- תפריט פעולות במחסן ---");
System.out.println("1)"+"הכנסת סחורה");
System.out.println("2)"+"הוצאת סחורה");
System.out.println("3)"+"הצגת המלאי");
System.out.println("4)"+"סיום");
System.out.print("בחר פעולה:");
choice = in.nextInt();
switch (choice) {
  case 1:
  System.out.print("הכנס מספר פריט (1-20): ");
  int itemAdd = in.nextInt();
  System.out.print("הכנס כמות להוספה: ");
  int amountAdd =in.nextInt();
  arr[itemAdd - 1] = arr[itemAdd - 1] + amountAdd;
  System.out.println("פעולת הוספה בוצעה. הכמות במלאי היא: " + arr[itemAdd - 1]);
  break;
  case 2:
  System.out.print("הכנס מספר פריט (1-20): ");
  int itemSub = in.nextInt();
  System.out.print("הכנס כמות להוצאה: ");
  int amountSub = in.nextInt();
  if (arr[itemSub - 1] >= amountSub) {
  arr[itemSub - 1] = arr[itemSub - 1] - amountSub;
  System.out.println("פעולת הוצאה בוצעה. הכמות במלאי היא: " + arr[itemSub - 1]);

  if (arr[itemSub - 1] < 10) {
  System.out.println("*** יש להזמין פריט! ***");
   }
    } else {
  System.out.println("אין כמות מספקת במלאי, פעולה לא בוצעה.");
                    }
  break;
  case 3:
  int missingCount = 0;
  System.out.println("\nמצב המלאי הנוכחי:");
  for (int i = 0; i < arr.length; i++) {
  System.out.print("פריט " + (i + 1) + ": " + arr[i]);
  if (arr[i] < 10) {
  System.out.print(" - ***");
                        }
   System.out.println();
  if (arr[i] == 0) {
     missingCount = missingCount + 1;
                        }
                    }
  System.out.println("מספר הפריטים החסרים (כמות 0): " + missingCount);
  break;

  case 4:
  int totalItems = 0;
   for (int i = 0; i < arr.length; i++) {
   totalItems = totalItems +arr[i];
                    }
   System.out.println("כמות הפריטים הכוללת במחסן: " + totalItems);
   System.out.println("יציאה מהתוכנית...");
   break;
      default:
    System.out.println("בחירה לא חוקית, נסה שוב.");
            }
        } while (choice != 4);
    }
}