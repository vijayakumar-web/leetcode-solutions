class Solution {
    public int alternateDigitSum(int n) {
        String s=String.valueOf(n);
        int sum=0;
        int digit=0;
        for(int i=0;i<s.length();i++)
        {
             digit = s.charAt(i) - '0';
            if(i % 2 ==0)
            {
                sum+=digit;
            }
            else
            {
                sum-=digit;
            }
        }
        return sum;
    }
}
       