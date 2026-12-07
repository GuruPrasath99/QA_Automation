package practice;

public class RemoveDuplicates {

    public static void main(String[] args)
    {
        int[] nums = {1, 2, 2, 3, 4, 4, 5};

//        LinkedHashSet<Integer> lh = new LinkedHashSet<Integer>();
//
//        for(int num:nums)
//        {
//            lh.add(num);
//        }
//        System.out.println(lh);

        int[] uniquenums = new int[nums.length];
        int count = 0;

        for (int num : nums) {
            boolean found = false;
            for (int j = 0; j < count; j++) {
                if (uniquenums[j] == num) {
                    found = true;
                    break;
                }

            }
            if (!found) {
                uniquenums[count++] = num;
            }
        }

        for(int i=0;i< count;i++) {
            System.out.println(uniquenums[i]);
        }

    }
}
