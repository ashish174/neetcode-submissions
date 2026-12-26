class Solution {
    public int ladderLength(String beginWord, String endWord, List<String> wordList) {
        Set<String> wordSet = new HashSet<>(wordList);
        if(!wordSet.contains(endWord)){
            return 0;
        }
        Queue<String> queue = new LinkedList<>();
        Set<String> visited = new HashSet<>();
        int level = 1;
        queue.add(beginWord);
        visited.add(beginWord);
        while(!queue.isEmpty()){
            int levelSize = queue.size();
            for(int levelElem=0; levelElem<levelSize; levelElem++){
                String word = queue.remove();
                if(word.equals(endWord)){
                    return level;
                }
                for(int i=0; i<word.length(); i++){
                    char[] wordChars = word.toCharArray();
                    for(char ch ='a'; ch <= 'z'; ch++){
                        if (wordChars[i] == ch) continue;
                        wordChars[i] = ch;
                        String newWord = new String(wordChars);
                        if(wordSet.contains(newWord) && !visited.contains(newWord)){
                            queue.add(newWord);
                            visited.add(newWord);
                        }
                    }
                }
                
            }
            level++; 
        }

        return 0;
    }
}
