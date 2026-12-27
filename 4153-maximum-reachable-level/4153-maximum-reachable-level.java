class Solution {
    public int maxLevel(int x, int fastRate, int slowRate, int t) {
        int p=x;
        while(p<70 && t>=fastRate){
            t-=fastRate;
            p++;
        }
        while(p<100 && p>=70 && t>=slowRate){
            t-=slowRate;
            p++;
        }
        return p;
    }
}