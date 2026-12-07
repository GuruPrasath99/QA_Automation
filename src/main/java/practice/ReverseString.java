package practice;

public class ReverseString {

    public static void main(String[] args) {
        String input = "madam";
        StringBuilder output = new StringBuilder();
        for (int i = input.length()-1;i>=0 ;i--)
        {
            output.append(input.charAt(i));
        }

        if(input.equalsIgnoreCase(String.valueOf(output)))
            System.out.println(output +" is a palindrome");
        else
            System.out.println(output + " and "+ input +" are not palindrome");
    }
}
