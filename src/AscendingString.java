import java.util.Objects;
import java.util.Scanner;

public class AscendingString {
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);
        System.out.print("Nhập chuỗi: ");
        String inputString = scanner.nextLine();

        ascendingString(inputString);
    }

    public static void ascendingString(String string){
        char[] charArr = string.toCharArray();
        StringBuilder resultBuilder = compareChar(charArr);
        System.out.println(resultBuilder);
    }

    public static StringBuilder compareChar(char[] array){
        StringBuilder result = new StringBuilder();
        result.append(array[0]);
        char charMax = array[0];
        for (int i = 1; i < array.length; i++){
            if (array[i] > charMax){
                result.append(array[i]);
                charMax = array[i];
            }
        }
        return result;
    }
}
