class Solution {
    public List<Integer> findClosestElements(int[] arr, int k, int x) {
        PriorityQueue<int[]> pq = new PriorityQueue<>((a, b) -> {
            if(a[1] != b[1])
                return Integer.compare(a[1], b[1]);   // closer first
            return Integer.compare(a[0], b[0]);       // tie: smaller value first
        });

        for(int ele : arr)
            pq.offer(new int[]{ele, Math.abs(ele - x)});

        List<Integer> result = new ArrayList<>();

        for(int i = 0; i < k; i++)
            result.add(pq.poll()[0]);

        Collections.sort(result);
        return result;
    }
}