import java.util.*;
class Solution {
    public String kthDistinct(String[] arr, int k) {
       HashMap<String,Integer> map=new HashMap<>();
        int n=arr.length;

        for(int i=0;i<n;i++){
           
                map.put(arr[i],map.getOrDefault(arr[i],0)+1);
            

        }
    
        for(String st:arr){
            if(map.get(st)==1){
                k--;

            }
            if(k==0) return st;

        }
        return "";
      
        
    }
}