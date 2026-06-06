import java.util.*;

public static List<String> letterCasePermutation(String s) {
    List<String> result = new ArrayList<>();
    backtrack(s.toCharArray(), 0, result);
    return result;
}

private static void backtrack(char[] arr, int index, List<String> result) {
    if (index == arr.length) {
        result.add(new String(arr));
        return;
    }

    if (Character.isLetter(arr[index])) {
        // choice 1: lowercase
        arr[index] = Character.toLowerCase(arr[index]);
        backtrack(arr, index + 1, result);

        // choice 2: uppercase
        arr[index] = Character.toUpperCase(arr[index]);
        backtrack(arr, index + 1, result);
    } else {
        // if digit, no choice
        backtrack(arr, index + 1, result);
    }
}