import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import java.util.Arrays;
import java.util.LinkedList;
import java.util.List;

public class RegexTests {
    @Test
    public void checkProperNames(){
        String[] names = {"Bob", "Joe", "JJ", "Jo", " ", " Bob", "bob", "kaNesha", "123", "Ju1", "J", "Bob "};
        boolean[] expectedValues = {true, true, true, true, false, false, false, false, false, false, true, false};
        boolean[]  isProperName = new boolean[names.length];
        for(int i = 0; i < names.length; i++){
            isProperName[i] = Regex.properName(names[i]);
        }
        Assertions.assertTrue(Arrays.equals(expectedValues, isProperName));
    }
    @Test
    public void checkNumbers(){
        String[] names = {"1", "1234321", "-12", "-1.2",
                "+1.2", " 1.2", "--12", ".12", "0.12",
                "023", "Abd", "12a", "12.34", "12.304", "12.340", "12.0", "1240"};
        boolean[] expectedValues = {true, true, true, true,
                true, false, false, true, true,
                false, false, false, true, true, false, false, true};
        boolean[]  isNumber = new boolean[names.length];
        for(int i = 0; i < names.length; i++){
            isNumber[i] = Regex.number(names[i]);
        }
        Assertions.assertTrue(Arrays.equals(expectedValues, isNumber));
    }
    @Test
    public void checkAncestor(){
        String[] names = {"father", "mother", "grandfather", "grandmother",
                "great-grandfather", " great-grandmother", "great-great-grandmother", "great grandmother",
                "greatgrandmother","famother", "grangrandfather"};
        boolean[] expectedValues = {true, true, true, true,
                true, false, true, false,
                false, false, false};
        boolean[] isAncestor = new boolean[names.length];
        for(int i = 0; i < names.length; i++){
            isAncestor[i] = Regex.ancestor(names[i]);
        }
        Assertions.assertTrue(Arrays.equals(expectedValues, isAncestor));
    }
    @Test
    public void checkPalindrome(){
        String[] names = {"abccba", "abcdeedcba", "ABCDEEDCBA", "ABCDEEEDCBA",
                "1234554321", " abcdeedcba", "ABCDEedcba"};
        boolean[] expectedValues = {false, true, true, false,
                false, false, true};
        boolean[] isPalindrome = new boolean[names.length];
        for(int i = 0; i < names.length; i++){
            isPalindrome[i] = Regex.palindrome(names[i]);
        }
        Assertions.assertTrue(Arrays.equals(expectedValues, isPalindrome));
    }
    @Test
    public void WordleTest(){


    }
}
