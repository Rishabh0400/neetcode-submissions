class Solution {
    public int[] maxSlidingWindow(int[] nums, int k) {

        PriorityQueue<int[]> pq = new PriorityQueue<>(
            (a, b) -> Integer.compare(b[0], a[0])
        );

        int left = 0;
        int right = k - 1;

        int[] result = new int[nums.length - k + 1];
        int index = 0;

        for (int i = 0; i < nums.length; i++) {

            pq.offer(new int[]{nums[i], i});

            if (i >= k - 1) {

                while (pq.peek()[1] < left) {
                    pq.poll();
                }

                result[index++] = pq.peek()[0];

                left++;
                right++;
            }
        }

        return result;
    }
}