class Solution {
    public int maxArea(int[] heights) {
        int sum = 0,max = 0;
        int l =0,r = heights.length-1;
    
            while(l<r){
                if(heights[l] < heights[r]){
                    sum = (r-l) * heights[l];
                    if(sum > max){
                    max = sum;
                }
                    l++;
                }
                else{
                    sum = (r-l) * heights[r];
                    if(sum > max){
                    max = sum;
                }
                    r--;
                }
              
            }return max;
        }
    }

