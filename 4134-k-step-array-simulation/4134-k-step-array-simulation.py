class Solution(object):
    def simulateArray(self, nums, k):
        """
        :type nums: List[int]
        :type k: int
        :rtype: List[int]
        """
        n=len(nums)
        for j in range(k):
            updated = nums[:]
            for i in range(n):
                if i > 0 and nums[i] > nums[i-1]:
                    updated[i] += 1
                if i < n-1 and nums[i] <= nums[i+1]:
                    updated[i] -= 1

            nums = updated        
        return nums
