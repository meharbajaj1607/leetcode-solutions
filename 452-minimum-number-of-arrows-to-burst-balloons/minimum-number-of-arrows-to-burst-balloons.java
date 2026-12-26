class Solution {
    public int findMinArrowShots(int[][] points) {
        if (points.length == 0) return 0; // Handle empty input safely

        Arrays.sort(points, (a, b) -> Integer.compare(a[1], b[1])); // Overflow-safe sort by end coordinate
        // for(int i=0;i<points.length;i++){
        //     System.out.print(Arrays.toString(points[i])+" ");
        // }
        int arrows = 1; // Shoot first arrow at the earliest end coordinate
        int arrowPos = points[0][1]; // Current arrow x-position

        for (int i = 1; i < points.length; i++) { // Single pass over sorted balloons
            if (points[i][0] > arrowPos) { // Current balloon starts past last arrow
                arrows++; // Need a new arrow
                arrowPos = points[i][1]; // Place it at this balloon's end
            }
        }

        return arrows; // Minimum arrows required
    }
}