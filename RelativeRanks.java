
class Pair {
    int index;
    int val;

    Pair(int index, int val) {
        this.index = index;
        this.val = val;
    }
}

class Solution {
    public String[] findRelativeRanks(int[] score) {

        PriorityQueue<Pair> pq = new PriorityQueue<>(
            (a, b) -> Integer.compare(b.val, a.val)
        );

        String[] answer = new String[score.length];
        int n = score.length;

        for (int i = 0; i < n; i++) {
            pq.add(new Pair(i, score[i]));
        }

        for (int i = 1; i <= n; i++) {

            Pair p = pq.poll();

            if (i <= 3) {
                if (i == 1) {
                    answer[p.index] = "Gold Medal";
                } else if (i == 2) {
                    answer[p.index] = "Silver Medal";
                } else {
                    answer[p.index] = "Bronze Medal";
                }
            } else {
                answer[p.index] = String.valueOf(i);
            }
        }

        return answer;
    }
}
