import java.io.*;
import java.util.*;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class Regex {
    public static boolean properName(String s){
        // A proper name:
        // 1. Will start with a capital letter.
        // 2. Can be (but does not need to be) followed by lowercased or uppercased letters.
        Pattern p = Pattern.compile("^[A-Z][a-zA-Z]*$");
        Matcher match = p.matcher(s);
        return match.matches();// This could be find() also, since I have ^ and $
    }
    public static boolean number(String s){
        Pattern p = Pattern.compile("^[-+]?(((0?\\.)?|[1-9]\\d*\\.)[1-9]((\\d*)[1-9])?|[1-9]\\d+)$");
        Matcher match = p.matcher(s);
        return match.matches();
    }
    public static boolean ancestor(String s){
        Pattern p = Pattern.compile("^(great-)*(grand)?(fa|mo)ther$");
        Matcher match = p.matcher(s);
        return match.matches();
    }
    public static boolean palindrome(String s){
        Pattern p = Pattern.compile("^([a-z])([a-z])([a-z])([a-z])([a-z])\\5\\4\\3\\2\\1$", Pattern.CASE_INSENSITIVE);
        Matcher match = p.matcher(s);
        return  match.matches();
    }
    public static List<String> wordleMatches(List<List<WordleResponse>> responses){
        ArrayList<String> words = new ArrayList<>();
        // This will hold the words that are matches.
        try (
                FileReader fr = new FileReader("words.txt");
                BufferedReader br = new BufferedReader(fr);
                // BufferedReader is far faster. I used try with resources.
        ) {
            List<Character> notIncludedList = new LinkedList<>();
            // This will hold all letters that returned grey.
            List<Character> repeated = new LinkedList<>();
            LinkedList<Pattern> patterns = new LinkedList<>();
            // This will hold all the Regex patterns.
            char[] correctList = {'1', '1', '1', '1', '1'};
            // This will hold all the letters that returned green, in their place.
            HashMap<Character, Integer> includedList = new HashMap<>();
            // This will hold all the variables that returned yellow,
            // as well as the amount of times each variable is found.
            LinkedList<Character>[] wrongSpotList = (LinkedList<Character>[]) new LinkedList[5];
            for (int i = 0; i < wrongSpotList.length; i++) {
                wrongSpotList[i] = new LinkedList<>();
            }
            // This will hold all the variables that returned yellow,
            // together with their incorrect locations.
            fillUpLists(responses, correctList, notIncludedList, includedList, wrongSpotList);
            Pattern fiveLetters = Pattern.compile("^[a-z]{5}", Pattern.CASE_INSENSITIVE);
            String correctString = getCorrectString(correctList);
            Pattern hasCorrectList = Pattern.compile(correctString, Pattern.CASE_INSENSITIVE);
            patterns.add(hasCorrectList);
            String incorrectLettersString = getIncorrectLettersString(notIncludedList, includedList, repeated);
            Pattern doesNotHaveIncorrectLetters = Pattern.compile(incorrectLettersString, Pattern.CASE_INSENSITIVE);
            patterns.add(doesNotHaveIncorrectLetters);
            String hasWrongSpots = getWrongSpotsString(wrongSpotList);
            Pattern doesNotHaveWrongSpots = Pattern.compile(hasWrongSpots, Pattern.CASE_INSENSITIVE);
            patterns.add(doesNotHaveWrongSpots);
            for (Character c: repeated){
                String tooMany = "^[a-z]*";
                for (int i = 0; i < 5 - includedList.get(c); i++) {
                    tooMany += "[^" + c + "][a-z]*";
                }
                tooMany += "$";
                patterns.add(Pattern.compile(tooMany, Pattern.CASE_INSENSITIVE));
            }
            getOtherPatterns(includedList, patterns);
            fillArrayList(br, fiveLetters, words);
            removeWrongWords(words, patterns);
        } catch (IOException e){
            // The catch wraps everything, because the whole method is useless if there is an IO Exception.
            System.out.println("Word list not found.");
        }
        return words;
    }

    private static void getOtherPatterns(HashMap<Character, Integer> includedList, LinkedList<Pattern> patterns) {
        for (Character key: includedList.keySet()){
            String pat = "[a-z]*";
            for (int i = 0; i < includedList.get(key); i++) {
                pat += key + "[a-z]*";
            }
            patterns.add(Pattern.compile(pat, Pattern.CASE_INSENSITIVE));
        }
    }

    private static void removeWrongWords(ArrayList<String> words, LinkedList<Pattern> patterns) {
        for (int i = words.size() - 1; i >= 0; i--) {
            for (Pattern p: patterns){
//                System.out.println("Testing: '" + words.get(i) + "' against pattern: " + p);
                Matcher match = p.matcher(words.get(i));
                if (!match.matches()){
                    words.remove(i);
//                    System.out.println("False");
                    break;
                }
//                System.out.println("True");
            }
        }
    }

    private static void fillArrayList(BufferedReader br, Pattern fiveLetters, ArrayList<String> words) throws IOException {
        String line;
        while ((line = br.readLine()) != null){
            line = line.trim();
            Matcher match = fiveLetters.matcher(line);
            if (match.matches()){
                words.add(line);
            }
        }
    }

    private static String getWrongSpotsString(LinkedList<Character>[] wrongSpotList) {
        String hasWrongSpots = "^";
        for (int i = 0; i < 5; i++) {
            if (wrongSpotList[i].isEmpty()){
                hasWrongSpots += "[a-z]";
            } else {
                hasWrongSpots += "[^";
                for (Character c: wrongSpotList[i]){
                    hasWrongSpots += c;
                }
                hasWrongSpots += "]";
            }
        }
        hasWrongSpots += "$";
        return hasWrongSpots;
    }

    private static String getIncorrectLettersString(List<Character> notIncludedList, HashMap<Character, Integer> includedList, List<Character> repeated) {
        String incorrectLettersString;
        if (notIncludedList.isEmpty()){
            incorrectLettersString = "^[a-z]*$";
        }
        else {
            String incorrectLetterBlock = "[^";
            for (Character c: notIncludedList) {
                if (!includedList.containsKey(c)) {
                    incorrectLetterBlock += c;
                }
                else {
                    repeated.add(c);
                }
            }
            incorrectLetterBlock += "]";
            incorrectLettersString = "^" + incorrectLetterBlock + "{5}$";
        }
        return incorrectLettersString;
    }

    private static String getCorrectString(char[] correctList) {
        String correctString = "^";
        for (int i = 0; i < 5; i++) {
            if (correctList[i] == '1'){
                correctString += "[a-z]";
            } else {
                correctString += correctList[i];
            }
        }
        correctString += "$";
        return correctString;
    }

    private static void fillUpLists(List<List<WordleResponse>> responses, char[] correctList, List<Character> notIncludedList, HashMap<Character, Integer> includedList, LinkedList<Character>[] wrongSpotList) {
        for (List<WordleResponse> l: responses){
            HashMap<Character, Integer> tempIncludedList = new HashMap<>();
            for (WordleResponse response: l){
                if (response.resp == LetterResponse.CORRECT_LOCATION){
                    correctList[response.index] = response.c;
                }
                if (response.resp == LetterResponse.WRONG_LOCATION || response.resp == LetterResponse.CORRECT_LOCATION){
                    if (tempIncludedList.containsKey(response.c)){
                        tempIncludedList.put(response.c, tempIncludedList.get(response.c) + 1);
                    } else {
                        tempIncludedList.put(response.c, 1);
                    }
                    if (response.resp == LetterResponse.WRONG_LOCATION) {
                        wrongSpotList[response.index].add(response.c);
                    }
                }
                else if (response.resp == LetterResponse.WRONG_LETTER){
                    notIncludedList.add(response.c);
                }
            }
            if (tempIncludedList.isEmpty()){
                continue;
            }
            for (Character c: tempIncludedList.keySet()){
                if (!includedList.containsKey(c)){
                    includedList.put(c, tempIncludedList.get(c));
                }
                else if (includedList.get(c) < tempIncludedList.get(c)){
                    includedList.put(c, tempIncludedList.get(c));
                }
            }
        }
    }
}