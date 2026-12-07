class Solution {
    public int lastStoneWeight(int[] stones) {
        // if(stones.length == 1){
        //     return stones[0];
        // }
        // if(stones.length == 2){
        //     return Math.abs(stones[0] - stones[1]);
        // }
        PriorityQueue<Integer> pq = new PriorityQueue<>(Collections.reverseOrder());
        for(int i=0; i < stones.length;i++){
            pq.add(stones[i]);
        }
        while(pq.size() > 1){
            int s1 = pq.poll();
            int s2 = pq.poll();
            int remains = Math.abs(s1 - s2);
            if(remains == 0){
                continue;
            } else {
                pq.add(remains);
            }
        }
        System.out.println(pq);
        if(pq.isEmpty()){
            return 0;
        } else {
            return Math.abs(pq.poll());
        }
    }
}
