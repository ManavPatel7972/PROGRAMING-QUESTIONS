import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;

public class FindDuplicateFileInSystem {
    public static void main(String[] args) {

        String[] paths = { "root/a 1.txt(abcd) 2.txt(efgh)",
                "root/c 3.txt(abcd)",
                "root/c/d 4.txt(efgh)",
                "root 4.txt(efgh)" };

        System.out.println("Res = " + findDuplicate(paths));
    }

    public static List<List<String>> findDuplicate(String[] paths) {

        HashMap<String, List<String>> map = new HashMap<>();

        for (String s : paths) {

            String[] arr = s.split(" ");

            String dir = arr[0];

            for (int i = 1; i < arr.length; i++) {

                String file = arr[i];

                int index = file.indexOf('(');

                String fileName = file.substring(0, index);

                String content = file.substring(index + 1, file.length() - 1);

                String fullPath = dir + "/" + fileName;

                map.putIfAbsent(content, new ArrayList<>());

                map.get(content).add(fullPath);
            }
        }

        List<List<String>> res = new ArrayList<>();

        for (List<String> list : map.values()) {

            if (list.size() > 1) {
                res.add(list);
            }
        }

        return res;
    }
}
