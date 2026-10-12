class Solution {
    public boolean isAnagram(String s, String t) {
        if(s.length()!=t.length()){
            return false;
        }
        boolean isTrue=false;
        HashMap<Character, Integer> map1=new HashMap<>();
        HashMap<Character, Integer> map2=new HashMap<>();
        for(int i=0;i<s.length();i++){
      map1.put(s.charAt(i),map1.getOrDefault(s.charAt(i),0)+1);
      map2.put(t.charAt(i),map2.getOrDefault(t.charAt(i),0)+1);
        }
    //     for(int i=0;i<t.length();i++){
    //   map2.put(t.charAt(i),map2.getOrDefault(t.charAt(i),0)+1);
    //     }
        if(map1.size()==map2.size()){
            //for(int i=0;i<s.length();i++){
                // if(map2.containsKey(s.charAt(i)) && map1.get(s.charAt(i)).equals(map2.get(s.charAt(i))))
                if(map1.equals(map2)){
                    isTrue=true;
                }
                else{
                    isTrue=false;
                }

            }
        return isTrue;
    }
}
