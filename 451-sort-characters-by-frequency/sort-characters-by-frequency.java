class Solution {
    public String frequencySort(String s) {
       int n = s.length();
       Map<Character,Integer>map = new HashMap<>(); 
       for(int i = 0;i < n;i++){
        char ch = s.charAt(i);
        if(map.containsKey(ch)){
            map.put(ch, map.get(ch) + 1);
        }else{
            map.put(ch, 1);
        }
       }
       List<Character>keys = new ArrayList<>(map.keySet());
       List<Integer>values = new ArrayList<>(map.values());
       Collections.sort(keys , (a,b)-> map.get(b) - map.get(a));
       StringBuilder sb = new StringBuilder();
       for(int i = 0;i < values.size();i++){
         char key = keys.get(i);
         int freq = map.get(key);
         for(int j = 0;j < freq;j++){
            sb.append(key);
         }
       }
       return sb.toString();
    }
}