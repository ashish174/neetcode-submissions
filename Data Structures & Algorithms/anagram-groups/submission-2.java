class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        Map<String, List<String>> anagramMap = new HashMap<>();
        for(String str : strs){
            char[] chars = str.toCharArray();
            Arrays.sort(chars);
            String sortedStr = new String(chars);
            if(!anagramMap.containsKey(sortedStr)){
                anagramMap.put(sortedStr, new ArrayList<>());
            } 
            anagramMap.get(sortedStr).add(str);

        }
        List<List<String>> anagrams = new ArrayList<>();
        anagramMap.keySet().stream().forEach(key -> anagrams.add(anagramMap.get(key)));
        return anagrams;
    }
}
