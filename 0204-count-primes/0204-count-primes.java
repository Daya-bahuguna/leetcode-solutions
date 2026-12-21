class Solution {
    public int countPrimes(int n) {
        int count = 0;
        boolean[] yayyy = new boolean[n+1];
        yayyy[0] = false;
        //yayyy[1] = false;
        for (int i = 2; i<n; i++){
            for(long k = (long)i*i;k<n;k+=i){
                yayyy[(int)k]=true;
            }
            if(!yayyy[i]){
                count++;
            }
        }
        return count;
    }

    // public boolean is_prime(int index){
    //     int c=0;
    //     for (int j = 1; j<=index; j++){
    //         while(index%j==0){
    //             c++;
    //         }
    //     }
    //     return c==2;
    // }
}