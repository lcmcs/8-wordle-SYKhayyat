import java.util.LinkedList;
import java.util.List;

public class Main {
    public static void main(String[] args){
        List<List<WordleResponse>> wordles = new LinkedList<>();
        List<WordleResponse> responses1 = new LinkedList<>();
        responses1.add(new WordleResponse('s', 0, LetterResponse.CORRECT_LOCATION));
        responses1.add(new WordleResponse('h', 1, LetterResponse.WRONG_LETTER));
        responses1.add(new WordleResponse('o', 2, LetterResponse.WRONG_LETTER));
        responses1.add(new WordleResponse('u', 3, LetterResponse.WRONG_LOCATION));
        responses1.add(new WordleResponse('t', 4, LetterResponse.WRONG_LETTER));
        List<WordleResponse> responses2 = new LinkedList<>();
        responses1.add(new WordleResponse('s', 0, LetterResponse.CORRECT_LOCATION));
        responses1.add(new WordleResponse('u', 1, LetterResponse.CORRECT_LOCATION));
        responses1.add(new WordleResponse('p', 2, LetterResponse.WRONG_LETTER));
        responses1.add(new WordleResponse('e', 3, LetterResponse.WRONG_LETTER));
        responses1.add(new WordleResponse('r', 4, LetterResponse.CORRECT_LOCATION));
        wordles.add(responses1);
        wordles.add(responses2);
        List<String> correctAnswers = Regex.wordleMatches(wordles);
        for (String s: correctAnswers){
            System.out.println(s);
        }
    }
}
