package practice;

public class SecondLargest {

    public static void main(String[] args)
    {
        int[] nums = {10, 45, 3, 89, 45, 67};

        int largest = Integer.MIN_VALUE;
        int second = Integer.MIN_VALUE;

        for(int num:nums)
        {
            if(num>largest)
            {
                second = largest;
                largest = num;
            }
            if(num>second && num!=largest)
            {
                second =num;
            }
        }

        if(second==Integer.MIN_VALUE)
        {
            System.out.println("There is no second largest");
        }
        else
        {
            System.out.println("Second largest is "+second);
        }

    }
}
