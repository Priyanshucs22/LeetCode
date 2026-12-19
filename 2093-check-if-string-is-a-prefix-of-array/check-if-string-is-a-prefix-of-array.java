class Solution {
    public boolean isPrefixString(String s, String[] words) {
        String k = "";
        for(String a:words){
            k+=a;
            if(k.equals(s)){
                return true;
            }
        }
        return false;
    }
}