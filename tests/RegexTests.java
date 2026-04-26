import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import java.util.*;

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
    public void WordleTest1(){
        List<List<WordleResponse>> wordles = new LinkedList<>();
        List<WordleResponse> responses1 = new LinkedList<>();
        responses1.add(new WordleResponse('s', 0, LetterResponse.CORRECT_LOCATION));
        responses1.add(new WordleResponse('h', 1, LetterResponse.WRONG_LETTER));
        responses1.add(new WordleResponse('o', 2, LetterResponse.WRONG_LETTER));
        responses1.add(new WordleResponse('u', 3, LetterResponse.WRONG_LOCATION));
        responses1.add(new WordleResponse('t', 4, LetterResponse.WRONG_LETTER));
        List<WordleResponse> responses2 = new LinkedList<>();
        responses2.add(new WordleResponse('s', 0, LetterResponse.CORRECT_LOCATION));
        responses2.add(new WordleResponse('u', 1, LetterResponse.CORRECT_LOCATION));
        responses2.add(new WordleResponse('p', 2, LetterResponse.WRONG_LETTER));
        responses2.add(new WordleResponse('e', 3, LetterResponse.WRONG_LETTER));
        responses2.add(new WordleResponse('r', 4, LetterResponse.CORRECT_LOCATION));
        wordles.add(responses1);
        wordles.add(responses2);
        List<String> correctAnswers = Regex.wordleMatches(wordles);
        System.out.println("=========");
        for (String s: correctAnswers){
            System.out.println(s);
        }
        List<String> guessedAnswers = new ArrayList<>();
        guessedAnswers.add("sugar");
        boolean correct = false;
        if (Objects.equals(correctAnswers, guessedAnswers)){
            correct = true;
        }
        Assertions.assertTrue(correct);
    }
    @Test
    public void WordleTest2(){
        List<List<WordleResponse>> wordles = new LinkedList<>();
        List<WordleResponse> responses1 = new LinkedList<>();
        responses1.add(new WordleResponse('s', 0, LetterResponse.WRONG_LOCATION));
        responses1.add(new WordleResponse('a', 1, LetterResponse.WRONG_LETTER));
        responses1.add(new WordleResponse('s', 2, LetterResponse.WRONG_LETTER));
        responses1.add(new WordleResponse('s', 3, LetterResponse.CORRECT_LOCATION));
        responses1.add(new WordleResponse('y', 4, LetterResponse.WRONG_LETTER));
        List<WordleResponse> responses2 = new LinkedList<>();
        responses2.add(new WordleResponse('g', 0, LetterResponse.CORRECT_LOCATION));
        responses2.add(new WordleResponse('l', 1, LetterResponse.CORRECT_LOCATION));
        responses2.add(new WordleResponse('a', 2, LetterResponse.WRONG_LETTER));
        responses2.add(new WordleResponse('s', 3, LetterResponse.CORRECT_LOCATION));
        responses2.add(new WordleResponse('s', 4, LetterResponse.CORRECT_LOCATION));
        wordles.add(responses1);
        wordles.add(responses2);
        List<String> correctAnswers = Regex.wordleMatches(wordles);
        System.out.println("=========");
        for (String s: correctAnswers){
            System.out.println(s);
        }
        List<String> guessedAnswers = new ArrayList<>();
        guessedAnswers.add("gloss");
        boolean correct = false;
        if (Objects.equals(correctAnswers, guessedAnswers)){
            correct = true;
        }
        Assertions.assertTrue(correct);
    }
    @Test
    public void WordleTest3(){
        List<List<WordleResponse>> wordles = new LinkedList<>();
        List<WordleResponse> responses1 = new LinkedList<>();
        responses1.add(new WordleResponse('a', 0, LetterResponse.WRONG_LETTER));
        responses1.add(new WordleResponse('e', 1, LetterResponse.WRONG_LETTER));
        responses1.add(new WordleResponse('o', 2, LetterResponse.WRONG_LETTER));
        responses1.add(new WordleResponse('n', 3, LetterResponse.WRONG_LETTER));
        responses1.add(new WordleResponse('s', 4, LetterResponse.WRONG_LETTER));
        List<WordleResponse> responses2 = new LinkedList<>();
        responses2.add(new WordleResponse('r', 0, LetterResponse.WRONG_LETTER));
        responses2.add(new WordleResponse('i', 1, LetterResponse.WRONG_LETTER));
        responses2.add(new WordleResponse('t', 2, LetterResponse.WRONG_LETTER));
        responses2.add(new WordleResponse('c', 3, LetterResponse.WRONG_LETTER));
        responses2.add(new WordleResponse('h', 4, LetterResponse.WRONG_LETTER));
        List<WordleResponse> responses3 = new LinkedList<>();
        responses1.add(new WordleResponse('d', 0, LetterResponse.WRONG_LETTER));
        responses1.add(new WordleResponse('u', 1, LetterResponse.WRONG_LETTER));
        responses1.add(new WordleResponse('m', 2, LetterResponse.WRONG_LETTER));
        responses1.add(new WordleResponse('p', 3, LetterResponse.WRONG_LETTER));
        responses1.add(new WordleResponse('y', 4, LetterResponse.WRONG_LETTER));
        wordles.add(responses1);
        wordles.add(responses2);
        wordles.add(responses3);
        List<String> correctAnswers = Regex.wordleMatches(wordles);
        System.out.println("=========");
        for (String s: correctAnswers){
            System.out.println(s);
        }
        Assertions.assertTrue(correctAnswers.isEmpty());
    }
}
