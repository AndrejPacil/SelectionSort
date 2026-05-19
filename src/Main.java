import java.util.ArrayList;
import java.util.List;

public class Main {

    public void main (){

        ArrayList<Integer> list = new ArrayList<>(List.of(
                42, 7, -4, 23, 56, 12, 94, 61, 35, 78,
                3, 50, 67, 18, 82, 45, 99, 11, 29, 74,
                5, 88, 53, 21, 66, 14, 91, 38, 80, 47
        ));
        SelectionSort sort = new SelectionSort(list);
    }
}
