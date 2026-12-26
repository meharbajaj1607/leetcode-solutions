class Solution {
    public int[][] intervalIntersection(int[][] firstList, int[][] secondList) {

        ArrayList<ArrayList<Integer>> res = new ArrayList<>();

        for (int i = 0; i < firstList.length; i++) {
            for (int j = 0; j < secondList.length; j++) {

                if (firstList[i][1] >= secondList[j][0] &&
                    secondList[j][1] >= firstList[i][0]) {

                    int t1 = Math.max(firstList[i][0], secondList[j][0]);
                    int t2 = Math.min(firstList[i][1], secondList[j][1]);

                    res.add(new ArrayList<>(Arrays.asList(t1, t2)));
                }
            }
        }

        int[][] ans = new int[res.size()][2];

        for (int i = 0; i < res.size(); i++) {
            ans[i][0] = res.get(i).get(0);
            ans[i][1] = res.get(i).get(1);
        }

        return ans;
    }
}