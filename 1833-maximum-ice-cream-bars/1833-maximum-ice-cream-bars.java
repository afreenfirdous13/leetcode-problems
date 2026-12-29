class Solution {
    public int maxIceCream(int[] costs, int coins) {
        Arrays.sort(costs);
        int icecount=0;
        for(int i: costs){
            if(i<=coins){
                icecount++;
                coins=coins-i;
            }
        }
        return icecount;
    }
}