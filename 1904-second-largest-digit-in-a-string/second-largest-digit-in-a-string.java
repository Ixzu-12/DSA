class Solution {
    public int secondHighest(String s) {
        char ch[]=s.toCharArray();
        int n=ch.length;
        int max1=-1;
        int max2=-1;
        for(char c :ch){
            if(Character.isDigit(c)){
                int v=c-'0';
                if(v>max1){
                    max2=max1;
                    max1=v;

                }
                else if(v!=max1 &&v>max2){
                    max2=v;
                }

            }
        }
        return max2;
        
    }
}