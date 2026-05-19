import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class SelectionSort {
    private ArrayList<Integer> listOfNumbers;



    public SelectionSort(ArrayList<Integer> list){
        this.listOfNumbers = new ArrayList<>(List.copyOf(list));
        this.sort();
        this.printNumbers();
    }

    private void printNumbers() {
        for (var num : this.listOfNumbers){
            System.out.println(num);
        }
    }

    public void sort(){
        int lowestNumber = Integer.MAX_VALUE;
        int lowestNumberIndex = Integer.MAX_VALUE;


        for (int i = 0; i < this.listOfNumbers.size(); i++){
            for (int j = i; j < this.listOfNumbers.size(); j++) {
                if (this.listOfNumbers.get(j) < lowestNumber) {
                    lowestNumberIndex = j;
                    lowestNumber = this.listOfNumbers.get(j);
                }
            }
            Collections.swap(this.listOfNumbers,i,lowestNumberIndex);
            lowestNumber = Integer.MAX_VALUE;
        }
    }


}
