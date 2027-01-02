class Solution {
    public int secondHighest(String s) {
        PriorityQueue<Integer>pq = new PriorityQueue<>();
        HashSet<Integer>set =  new HashSet<>();
        for(int i = 0;i<s.length();i++){
            if(s.charAt(i)<'a'|| s.charAt(i)>'z'){
                set.add(s.charAt(i)-'0');
            }       
        }
        for(int num:set){
            pq.add(num);
                
                if(pq.size()>2){
                    pq.poll();
                }
        }
        return pq.size()<2?-1:pq.poll();
    }
}