class Solution {
    public int maxArea(int[] heights) {
        //Start wide and check as u go inwards
        //Store biggest result
        //Move the smallest pointer 
        //Return biggest result

        int len = heights.length;
        int p1 = len - 1;
        int p2 = 0;
        int res = 0;
        int i = 0;

        while(i < len){
            int area = (p1 - p2) * (Integer.min(heights[p1], heights[p2]));
            res = Integer.max(res, area);

            if(heights[p2] > heights[p1]){
                p1--;
                i++;
            }else{
                p2++;
                i++;
            }
        }

        return res;
    }
}
