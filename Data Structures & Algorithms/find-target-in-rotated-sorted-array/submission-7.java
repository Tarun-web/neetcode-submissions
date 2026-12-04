class Solution {
    public int search(int[] nums, int target) {
        int n = nums.length;
        int pivotIndex = findPivot(nums, n);

        if(pivotIndex == -1){
            return binarySearch(nums, 0, n-1, target);
        }
        else if(target <= nums[pivotIndex] && target >= nums[0]){
            return binarySearch(nums, 0, pivotIndex, target);
        }
        else if(target < nums[pivotIndex] && target <= nums[n-1]){
            return binarySearch(nums, pivotIndex+1, n-1, target);
        }
        else return -1;
    }

    int findPivot(int[] nums, int n){
        int s = 0, e = n-1;
        int pivot = -1;
        while(s <= e){
            int mid = s + (e-s)/2;

            if(nums[mid] > nums[n-1]){
                pivot = mid;
                s = mid+1;
            }
            else{
                e = mid-1;
            }
        }
        return pivot;
    }
    int binarySearch(int[] nums, int s, int e, int target){
        System.out.println(s + " " + e);
        while(s <= e){
            int mid = s + (e-s)/2;

            if(nums[mid] == target){
                return mid;
            }
            else if(target > nums[mid]) s = mid+1;
            else e = mid-1;
            
        }
        return -1;
    }
}
