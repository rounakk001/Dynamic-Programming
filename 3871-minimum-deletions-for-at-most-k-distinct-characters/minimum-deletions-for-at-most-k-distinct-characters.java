class Solution {
    public int minDeletion(String s, int k) {
        HashMap<Character,Integer> map=new HashMap<>();

        for(char ch:s.toCharArray()){
            map.put(ch,map.getOrDefault(ch,0)+1);
        }

        if(map.size()<=k){
            return 0;
        }

        int diff=map.size()-k;
        
        int arr[]=new int[map.size()];
        
        int i=0;

        for(char ch:map.keySet()){
            arr[i]=map.get(ch);
            i++;
        }

        Arrays.sort(arr);
        int min=0;

        for(int j=0;j<diff;j++){
            min+=arr[j];
        }

        return min;

    }
}