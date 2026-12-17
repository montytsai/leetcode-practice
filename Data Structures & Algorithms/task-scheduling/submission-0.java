class Solution {
    private final class Task {
        private char name;
        private int cnt;
        private int index;

        private Task(char name, int cnt, int index) {
            this.name = name;
            this.cnt = cnt;
            this.index = index;
        }
    }

    public int leastInterval(char[] tasks, int n) {
        // 計算所有任務的次數
        int[] cnts = new int[26];
        for (char task : tasks) {
            cnts[task - 'A']++;
        }

        // 按照出現頻率排序
        PriorityQueue<Task> heap = new PriorityQueue<>((a, b) -> - Integer.compare(a.cnt, b.cnt));
        for (int i = 0; i < cnts.length; i++) {
            if (cnts[i] > 0) {
                heap.offer(new Task((char) (i + 'A'), cnts[i], -n));
            }
        }

        // 開始排任務
        List<Character> cycles = new ArrayList<>();
        Queue<Task> cooldown = new ArrayDeque<>(); // 冷卻的queue

        while (!heap.isEmpty() || !cooldown.isEmpty()) {
            while (!cooldown.isEmpty() && cooldown.peek().index < cycles.size() - n) {
                heap.offer(cooldown.poll());
            }

            if (heap.isEmpty()) {
                cycles.add('#');
            } else {
                Task task = heap.poll();
                cycles.add(task.name);
                if (task.cnt > 1) {
                    task.cnt -= 1;
                    task.index = cycles.size() - 1;
                    cooldown.offer(task);
                }
            }
        }

        return cycles.size();
    }
}
