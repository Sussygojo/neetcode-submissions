class Solution {
    public int carFleet(int target, int[] position, int[] speed) {
        if(position.length == 0){
            return 0;
        }
        int n = position.length;
        int carFleet = 0;
        int[][] cars = new int[n][2];
        for(int i=0; i<n;i++){
            cars[i][0] = position[i];
            cars[i][1] = speed[i];
        }
        Arrays.sort(cars,(a,b) -> b[0] - a[0]);
        //time = distance/speed. ==> (target - pos)/speed, this is the arrival time.
        double maxTime = 0;
        for(int i=0; i < n; i++){
            double time = (double)(target - cars[i][0])/cars[i][1];
            if(time > maxTime){
                maxTime = time;
                carFleet++;
            } 
        }
        return carFleet;
    }
}
