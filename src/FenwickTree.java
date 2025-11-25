public class FenwickTree
{
    private int[] tree;
    private int size;

    public FenwickTree(int size)
    {
        if (size <= 0)
        {
            throw new IllegalArgumentException("Size must be positive");
        }
        this.size = size;
        this.tree = new int[size + 1];
    }

    public FenwickTree(int[] arr)
    {
        this(arr.length);
        build(arr);
    }

    public void build(int[] arr)
    {
        if (arr == null)
        {
            throw new IllegalArgumentException("Array cannot be null");
        }
        if (arr.length != size)
        {
            throw new IllegalArgumentException("Array size must match tree size");
        }

        java.util.Arrays.fill(tree, 0);

        for (int i = 0; i < size; i++)
        {
            update(i, arr[i]);
        }
    }

    public void update(int index, int delta)
    {
        if (index < 0 || index >= size)
        {
            throw new IllegalArgumentException("Index out of bounds: " + index);
        }

        // В дереве Фенвика индексация начинается с 1
        int pos = index + 1;

        while (pos <= size)
        {
            tree[pos] += delta;
            pos += pos & -pos;
        }
    }

    public int prefixSum(int index)
    {
        if (index < 0 || index >= size)
        {
            throw new IllegalArgumentException("Index out of bounds: " + index);
        }

        int sum = 0;
        int pos = index + 1;

        while (pos > 0)
        {
            sum += tree[pos];
            pos -= pos & -pos;
        }

        return sum;
    }

    public int rangeSum(int left, int right)
    {
        if (left < 0 || right >= size || left > right)
        {
            throw new IllegalArgumentException("Invalid range: [" + left + ", " + right + "]");
        }

        if (left == 0)
        {
            return prefixSum(right);
        }

        return prefixSum(right) - prefixSum(left - 1);
    }
}