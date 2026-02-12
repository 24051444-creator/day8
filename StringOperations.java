import java.util.*;
public class StringOperations{
    public static void main(String[] args)
    {
       Scanner sc=new Scanner(System.in);
       System.out.println("enter string");
       String nm=sc.nextLine();
       String rev="";
       for(int i=0;i<nm.length();i++){
           char ch=nm.charAt(i);
           if(Character.isUpperCase(ch)) {
               rev += Character.toLowerCase(ch);
           }
               else if(Character.isLowerCase(ch)){
               rev+=Character.toUpperCase(ch);
               }
               else{
                   rev+=ch;
           }
    }
System.out.println("The string after changing case is"+rev);
System.out.print("The reversed string is");
String rev1="";
for(int i=nm.length()-1;i>=0;i--)
{
    rev1+=nm.charAt(i);
}
System.out.println(rev1);
        StringBuffer sb = new StringBuffer(nm);
        System.out.println("Reverse using function: " + sb.reverse());
        System.out.print("\nEnter the second string for comparison : ");
        String str2 = sc.nextLine();
        int result = nm.compareTo(str2);
        System.out.println("The difference between ASCII value is " + result);
        System.out.print("\nEnter the string to be inserted into first string : ");
        String insert = sc.nextLine();
        String combined = nm + " " + insert;
        System.out.println("The string after insertion is : " + combined);
        System.out.println("\nUppercase: " + nm.toUpperCase());
        System.out.println("Lowercase: " + nm.toLowerCase());
        System.out.print("\nEnter a character : ");
        char checkChar = sc.next().charAt(0);
        int pos = nm.indexOf(checkChar);
        if (pos != -1)
            System.out.println("Position of entered character: " + pos);
        else
            System.out.println("Entered character is not present");
        sc.nextLine();

        if (nm.equals(rev1))
            System.out.println("\nEntered string is palindrome");
        else
            System.out.println("\nEntered string is not a palindrome");
        System.out.print("\nEnter a new String : ");
        String sentence = sc.nextLine();

        int words = sentence.trim().split("\\s+").length;
        int vowels = 0, consonants = 0;

        for (int i = 0; i < sentence.length(); i++) {
            char ch = Character.toLowerCase(sentence.charAt(i));

            if (Character.isLetter(ch)) {
                if ("aeiou".indexOf(ch) != -1)
                    vowels++;
                else
                    consonants++;
            }
        }
        System.out.println("No. of words: " + words);
        System.out.println("No. of vowels: " + vowels);
        System.out.println("No. of consonants: " + consonants);


    }
}
