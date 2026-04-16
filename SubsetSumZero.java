import java.util.ArrayList;
import java.util.List;

public class SubsetSumZero {

    
    static List<List<Integer>> result = new ArrayList<>();
    public static void findSubsets(int[] arr, int index, List<Integer> currentSubset, int currentSum) {

    
        if (index == arr.length) {

            
            if (currentSum == 0 && currentSubset.size() > 0) {
                result.add(new ArrayList<>(currentSubset));
            }
            return;
        }
        currentSubset.add(arr[index]); 
        findSubsets(arr, index + 1, currentSubset, currentSum + arr[index]);
        currentSubset.remove(currentSubset.size() - 1);
        findSubsets(arr, index + 1, currentSubset, currentSum);
    }
    public static void printSubsets() {
        if (result.size() == 0) {
            System.out.println("No subset with sum 0 found.");
            return;
        }

        System.out.println("Subsets with sum = 0 are:\n");

        int count = 1;
        for (List<Integer> subset : result) {
            System.out.print("Subset " + count++ + ": ");
            System.out.println(subset);
        }

        System.out.println("\nTotal subsets found: " + result.size());
    }

    public static void main(String[] args) {
        int[] arr = {
            3, -1, -2, 5, -3, 1, 2, -5, 4, -4
        };

        System.out.println("Input Array:");
        for (int num : arr) {
            System.out.print(num + " ");
        }

        System.out.println("\n\nFinding subsets...\n");
        findSubsets(arr, 0, new ArrayList<>(), 0);
        printSubsets();
    }
}