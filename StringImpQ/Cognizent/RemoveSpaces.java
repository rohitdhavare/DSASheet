package Cognizent;

public class RemoveSpaces
{
    public static void main(String[] args) {
        String str = "Rohit  Dil i p";

        System.out.println(str.replaceAll("\\s",""));
    }
}
