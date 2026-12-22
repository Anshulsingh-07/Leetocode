class Solution {
    public int minDeletion(String s, int k) {
        HashMap<Character,Integer>map  = new HashMap<>();
       
        for(int i = 0;i<s.length();i++){
            map.put(s.charAt(i),map.getOrDefault(s.charAt(i),0)+1);
        }
        PriorityQueue<Integer>pq = new PriorityQueue<>();
        for(char ch:map.keySet()){
            pq.add(map.get(ch));
            if(pq.size()>k){
                pq.poll();
            }
        }
        int sum = 0;
        while(pq.size()>0){
            sum+=pq.poll();
        }
      
        return s.length()-sum;
    }
}