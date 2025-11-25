public class FenwickTreeDemo {
    public static void main(String[] args) {
        int[] arr = {1, 3, 2, 5, 6, 4, 7, 8};
        FenwickTree fenwick = new FenwickTree(arr.length);
        fenwick.build(arr);

        System.out.println("prefixSum(3) = " + fenwick.prefixSum(3));
        System.out.println("rangeSum(2, 5) = " + fenwick.rangeSum(2, 5));

        fenwick.update(3, 2);
        System.out.println("rangeSum(2, 5) after update = " + fenwick.rangeSum(2, 5));
    }
}