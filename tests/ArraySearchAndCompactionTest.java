import java.util.Arrays;

class ArraySearchAndCompactionTest {
    public static void main(String[] args) {
        BinarySearch search = new BinarySearch();
        if (search.search(new int[]{}, 1) != -1 ||
            search.search(new int[]{4}, 4) != 0 ||
            search.search(new int[]{-3, 0, 8}, 8) != 2 ||
            search.search(new int[]{-3, 0, 8}, 2) != -1)
            throw new AssertionError("Binary search failed");
        check(new int[]{0, 1, 0, 3, 12}, new int[]{1, 3, 12, 0, 0});
        check(new int[]{0, 0}, new int[]{0, 0});
        check(new int[]{-1, 2}, new int[]{-1, 2});
        check(new int[]{}, new int[]{});
        System.out.println("All eight checks passed");
    }
    private static void check(int[] input, int[] expected) {
        new MoveZeroes().moveZeroes(input);
        if (!Arrays.equals(input, expected)) throw new AssertionError(Arrays.toString(input));
    }
}
