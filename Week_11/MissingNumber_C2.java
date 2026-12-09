import java.io.*;
import java.math.*;
import java.security.*;
import java.text.*;
import java.util.*;
import java.util.concurrent.*;
import java.util.function.*;
import java.util.regex.*;
import java.util.stream.*;
import static java.util.stream.Collectors.joining;
import static java.util.stream.Collectors.toList;

class MissingNumber_C2 {

    public static List<Integer> missingNumbers(List<Integer> arr, List<Integer> brr) {
        Collections.sort(arr);
        Collections.sort(brr);

        List<Integer> res = new ArrayList<>();
        int i = 0, j = 0;
        int n = arr.size(), m = brr.size();

        while (i < n && j < m) {
            int a = arr.get(i);
            int b = brr.get(j);

            if (a == b) {
                i++;
                j++;
            } else if (a < b) {
                i++;
            } else {
                if (res.isEmpty() || res.get(res.size() - 1) != b) {
                    res.add(b);
                }
                j++;
            }
        }

        while (j < m) {
            int b = brr.get(j);
            if (res.isEmpty() || res.get(res.size() - 1) != b) {
                res.add(b);
            }
            j++;
        }

        return res;
    }

    public static void main(String[] args) throws IOException {
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(System.in));
        BufferedWriter bufferedWriter = new BufferedWriter(new FileWriter(System.getenv("OUTPUT_PATH")));

        int n = Integer.parseInt(bufferedReader.readLine().trim());

        List<Integer> arr = Stream.of(bufferedReader.readLine().replaceAll("\\s+$", "").split(" "))
            .map(Integer::parseInt)
            .collect(toList());

        int m = Integer.parseInt(bufferedReader.readLine().trim());

        List<Integer> brr = Stream.of(bufferedReader.readLine().replaceAll("\\s+$", "").split(" "))
            .map(Integer::parseInt)
            .collect(toList());

        List<Integer> result = MissingNumber_C2.missingNumbers(arr, brr);

        bufferedWriter.write(
            result.stream()
                .map(Object::toString)
                .collect(joining(" "))
            + "\n"
        );

        bufferedReader.close();
        bufferedWriter.close();
    }
}
