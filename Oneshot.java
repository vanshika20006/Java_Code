
import java.util.Arrays;
public class Oneshot {
    public static void main(String[] args) {
        // This is a placeholder for the main method.
        // You can add your code here to execute when the program runs.
        System.out.println("Hello, World!");

        //variables
        String name = "John Doe";
        int age = 30;

        // Output the variables
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
        //types of variables primitive byte 
        //byte -1 [] -128 to 127
        //short -2
        //int -4
        //long -8
        //float -4
        //double -8
        //char -2
        //boolean -1
        float pi=3.14F;
        //types of variables non-primitive
        //String - reference type
        //Array - reference type
        //Class - reference type
       //strings
       String name2="vanshika sharma";
       //another way to create string object
       String name3=new String("one");
       System.out.println(name2.length());
       
       //operations in string
       //concatenate
         String fullName = name + " " + name2;
         String an=name3+" and "+name2;
        System.out.println("Concatenated String: " + an);
        System.out.println("Full Name: " + fullName);

        //char at
        System.out.println(name.charAt(0));
        //length
        System.out.println("Length of name: " + name.length());
        //replace
        String replacedName = name.replace("John", "Jane");
        System.out.println("Replaced Name: " + replacedName);
        //strings are immutablein java
        //substring
        String subName = name.substring(0, 4);
        System.out.println("Substring of name: " + subName);
        //toUpperCase
        String upperName = name.toUpperCase();
        System.out.println("Uppercase Name: " + upperName);
        //toLowerCase
        String lowerName = name.toLowerCase();
        System.out.println("Lowercase Name: " + lowerName);
        //trim
        String trimmedName = "   " + name + "   ";
        System.out.println("Trimmed Name: " + trimmedName.trim());
        //split
        String[] nameParts = fullName.split(" ");
        System.out.println("First Name: " + nameParts[0]);
        System.out.println("Last Name: " + nameParts[1]);
        //equals
        boolean isEqual = name.equals(name2);
        System.out.println("Are names equal? " + isEqual);
        //equalsIgnoreCase
        boolean isEqualIgnoreCase = name.equalsIgnoreCase(name2);
        System.out.println("Are names equal (ignore case)? " + isEqualIgnoreCase);
        //indexOf
        int index = fullName.indexOf("Doe");
        System.out.println("Index of 'Doe' in full name: " + index);
        //lastIndexOf
        int lastIndex = fullName.lastIndexOf("o");
        System.out.println("Last Index of 'o' in full name: " + lastIndex);

        //contains
        boolean contains = fullName.contains("John");
        System.out.println("Does full name contain 'John'? " + contains);
        //startsWith
        boolean startsWith = fullName.startsWith("John");
        System.out.println("Does full name start with 'John'? " + startsWith);
        //endsWith
        boolean endsWith = fullName.endsWith("Doe");
        System.out.println("Does full name end with 'Doe'? " + endsWith);
        //isEmpty
        boolean isEmpty = name.isEmpty();
        System.out.println("Is name empty? " + isEmpty);
        //isBlank
        boolean isBlank = name.trim().isEmpty();
        System.out.println("Is name blank? " + isBlank);
        //compareTo
        int comparison = name.compareTo(name2);
        System.out.println("Comparison of names: " + comparison);
        //compareToIgnoreCase
        int comparisonIgnoreCase = name.compareToIgnoreCase(name2);
        System.out.println("Comparison of names (ignore case): " + comparisonIgnoreCase);   
        //toString
        String nameToString = name.toString();
        System.out.println("Name as String: " + nameToString);
        //valueOf
        String ageString = String.valueOf(age);
        System.out.println("Age as String: " + ageString);
        //format
        String formattedString = String.format("Name: %s, Age: %d", name, age);
        System.out.println("Formatted String: " + formattedString);
        //join
        String joinedString = String.join(", ", name, name2);
        System.out.println("Joined String: " + joinedString);
        //repeat
        String repeatedString = name.repeat(2);
        System.out.println("Repeated String: " + repeatedString);
        //toCharArray
        char[] nameChars = name.toCharArray();
        System.out.println("Name as Char Array: ");
        for (char c : nameChars) {
            System.out.print(c + " ");
        }
        System.out.println();
        //split
        String[] words = fullName.split(" ");
        System.out.println("Words in Full Name: ");
        for (String word : words) {
            System.out.println(word);
        }
        //hashCode
        int nameHashCode = name.hashCode();
        System.out.println("Hash Code of Name: " + nameHashCode);
        //equals
        boolean isNameEqual = name.equals(name2);
        System.out.println("Is name equal to name2? " + isNameEqual);

        //araays in java
        int[] numbers = {1, 2, 3, 4, 5};
        //non primitive datatype ske liye ham new keyword lagate hai
        String[] fruits = new String[5];
        fruits[0] = "Apple";
        fruits[1] = "Banana";
        fruits[2] = "Orange";
        fruits[3] = "Grapes";
        fruits[4] = "Mango";
        //print array
        System.out.println("Fruits Array: ");
        for (String fruit : fruits) {
            System.out.println(fruit);
        }
        //java me devclare karke chodne pe null value se initialize hoti hai
        //array functions
        //length
        System.out.println("Length of Fruits Array: " + fruits.length);
        //sort
        //Arrays class hai
        Arrays.sort(fruits);
        System.out.println("Sorted Fruits Array: " + Arrays.toString(fruits));
        //copyOf
        String[] copiedFruits = Arrays.copyOf(fruits, fruits.length);
        System.out.println("Copied Fruits Array: " + Arrays.toString(copiedFruits));
        //2D arrays
        int[][] matrix = {
            {1, 2, 3},
            {4, 5, 6},
            {7, 8, 9}
        };
        System.out.println("2D Array (Matrix): ");
        for (int i = 0; i < matrix.length; i++) {
            for (int j = 0; j < matrix[i].length; j++) {
                System.out.print(matrix[i][j] + " ");
            }
            System.out.println();
        }
        
        //casting
        //implicit casting
        int intValue = 10;
        double doubleValue = intValue; // implicit casting
        System.out.println("Implicit Casting (int to double): " + doubleValue);
        //explicit casting
        double anotherDoubleValue = 20.5;
        int anotherIntValue = (int) anotherDoubleValue; // explicit casting
        System.out.println("Explicit Casting (double to int): " + anotherIntValue);
        //47:58 one shot tutorial
    }
}
