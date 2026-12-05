class Solution {
    public boolean isPalindrome(int x) {

        int orijinalSayi = x;
        int ters = 0;

        while(x>0){

            int sonRakam = x % 10;

            ters = ters*10 + sonRakam;

            x = x/10;

        }

        if(ters == orijinalSayi)


            return true;
        else
            return false;






    }
}