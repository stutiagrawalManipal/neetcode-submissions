class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        String k;
        int l=0;
        List<List<String>> results=new ArrayList<>();
        boolean[] visited=new boolean[strs.length];
        HashMap<Character, Integer> target=new HashMap<>();
        HashMap<Character, Integer> map[]=new HashMap[strs.length];
        for(int i=0;i<strs.length;i++){
            k=strs[i];
            map[i]=new HashMap<>();
            for(int j=0;j<k.length();j++){
                map[i].put(k.charAt(j), map[i].getOrDefault(k.charAt(j), 0)+1);
            }
        }
        for(int i=0;i<strs.length;i++){
            List<String> group=new ArrayList<>();
            target=map[i];
            if(visited[i]){
                continue;
            }
            for(int j=0;j<strs.length;j++){
                if(map[j].equals(target)){ 
                    group.add(strs[j]);
                    visited[j]=true;
                }
                else if(visited[j]){
                    continue;
                }
            }
         results.add(group);
        }
        return results;
    }
}