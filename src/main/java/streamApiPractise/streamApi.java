package streamApiPractise;

import java.text.ParseException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;

import static java.util.stream.Collectors.toList;

public class streamApi {
    public static void main(String []args) throws ParseException{

        List<Integer> list= Arrays.asList(10,55,22,33,43);
        List<Integer> filterList= list.stream().filter(i-> i%2==0).toList();
        System.out.println(filterList);

        List<Integer> mapList= list.stream().map(i-> i*2).toList();
        System.out.println(mapList);

        List<Integer> marks= Arrays.asList(10,55,22,33,43);
        List<Integer> passed= marks.stream().filter(i-> i>35).toList();
        System.out.println(passed);

        List<Integer> graceMarks= marks.stream().filter(i-> i<35).map(j->j+5).toList();
        System.out.println(graceMarks);

        long failedStudent=marks.stream().filter(i-> i<35).count();
        System.out.println(failedStudent);

        List<Integer> sortedMarks= marks.stream().sorted().toList();
        System.out.println(sortedMarks);

        List<Integer> sortMarks= marks.stream().sorted((a,b)->(a<b) ? 1 : (a>b) ? -1 :0).toList();
        System.out.println(sortMarks);

        List<Integer> sortingMarks= marks.stream().sorted((a,b)-> a.compareTo(b)).toList();
        System.out.println(sortingMarks);

        List<Integer> reverseMarks= marks.stream().sorted((a,b)-> -a.compareTo(b)).toList();
        System.out.println(reverseMarks);

        List<String> strings= Arrays.asList("A","AAA","BB","BBBB","AAAAA","BBBBBB");
        List<String> sortedString=strings.stream().sorted().toList();
        System.out.println(sortedString);

        Comparator<String> c=(a,b)->{
            int l1 = a.length();
            int l2 = b.length();
//            if(l1<l2)return -1;
//            else if (l1>l2)return 1;
//            else return 0;
            return Integer.compare(l1, l2);
        };
        List<String> sortString=strings.stream().sorted(c).toList();
        System.out.println(sortString);

        String  minString=strings.stream().min(c).get();
        System.out.println(minString);

        String  maxString=strings.stream().max(c).get();
        System.out.println(maxString);

        Integer minInteger=marks.stream().min((a,b)-> Integer.compare(a,b)).get();
        System.out.println(minInteger);

        Integer maxInteger=marks.stream().max((a,b)-> Integer.compare(a,b)).get();
        System.out.println(maxInteger);
    }
}
