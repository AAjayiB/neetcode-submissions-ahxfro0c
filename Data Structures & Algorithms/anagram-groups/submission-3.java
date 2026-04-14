class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        List<List<String>> groups = new ArrayList<>();
        HashMap<String,ArrayList<String>> map = new HashMap<>();

        for(String str:strs){
            String key = getCount(str);
            map.computeIfAbsent(key, k-> new ArrayList<>()).add(str);
        }

        for(var entry: map.values()){
            groups.add(entry);
        }
        return groups;
    }

    private String getCount(String str){
        int[] freq = new int[26];

        for(int i=0;i<str.length();i++){
            freq[str.charAt(i)-'a']++;
        }

        StringBuilder key = new StringBuilder();

        for(int f: freq){
            key.append(f + "#");
        }
        
        System.out.println(key);

        return key.toString();
    }
}
