class Solution {
    public int countPrimes(int n) {
        if(n==1 || n==0) return 0;
        boolean[] isPrime = new boolean[n];
        Arrays.fill(isPrime,true);
        isPrime[0] = false;
        isPrime[1] = false;
        for(int i=2;i*i<n;i++){
            if(isPrime[i]){
                for(int j=i*i;j<n;j+=i){
                    isPrime[j] = false;
                }
            }
        }
        int cnt = 0;
        for(boolean b:isPrime){
            if(b){
                cnt++;
            }
        }
        return cnt;
    }
}