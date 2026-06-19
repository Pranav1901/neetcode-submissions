class Solution {
    public String foreignDictionary(String[] words) {
      HashMap<Character,Integer> indegree = new HashMap<>();
      HashMap<Character,Set<Character>> graph = new HashMap<>();
      
      for(String w : words){
        for(char c: w.toCharArray()){
            indegree.putIfAbsent(c,0);
            graph.putIfAbsent(c,new HashSet<>());
        }
      }

      for(int i = 0;i<words.length-1;i++){
        String w1 = words[i];
        String w2 = words[i+1];

        if(w1.length() > w2.length() && w1.startsWith(w2)) return "";

        for(int j = 0; j< Math.min(w1.length(),w2.length());j++){
            char c1 = w1.charAt(j);
            char c2 = w2.charAt(j);

            if(c1 != c2){
                if(graph.get(c1).add(c2)){
                    indegree.put(c2,indegree.get(c2)+1);
                }
                break;
            }
        }
      }


      Queue<Character> q = new LinkedList<>();
      for(Character ch : indegree.keySet()){
        if(indegree.get(ch) == 0)q.add(ch);
      }


      StringBuilder res = new StringBuilder();

      while(!q.isEmpty()){
        char cur = q.poll();
        res.append(cur);

        for(char next : graph.get(cur)){
           indegree.put(next,indegree.get(next)-1);
           if(indegree.get(next) == 0)q.add(next);
        }
      }
      return res.length() == indegree.size() ? res.toString() : "";
    }
}
