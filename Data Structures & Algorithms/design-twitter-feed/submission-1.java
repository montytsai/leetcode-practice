class Twitter {

    private final class TweetNode {
        private int tweetId;
        private int time;
        private TweetNode next; // 最新的貼文是head

        private TweetNode(int tweetId, int time, TweetNode next) {
            this.tweetId = tweetId;
            this.time = time;
            this.next = next;
        }
    }

    private final Map<Integer, Set<Integer>> followeesByUser;
    private final Map<Integer, TweetNode> lastestPostByUser;
    private int time;

    public Twitter() {
        followeesByUser = new HashMap<>();
        lastestPostByUser = new HashMap<>();
        time = 0;
    }
    
    public void postTweet(int userId, int tweetId) {
        TweetNode currHead = lastestPostByUser.get(userId);
        TweetNode newHead = new TweetNode(tweetId, time++, currHead);
        lastestPostByUser.put(userId, newHead);
    }
    
    public List<Integer> getNewsFeed(int userId) {
        // 找到所有要顯示的 userId
        Set<Integer> ids = new HashSet<>();
        ids.add(userId);
        if (followeesByUser.containsKey(userId)) {
            ids.addAll(followeesByUser.get(userId));
        }
        
        // 建立瀏覽牆
        PriorityQueue<TweetNode> tweets = new PriorityQueue<>((a, b) -> Integer.compare(b.time, a.time)); // 新排到舊
        for (Integer id : ids) {
            if (lastestPostByUser.containsKey(id)) {
                tweets.offer(lastestPostByUser.get(id));
            }                                                                          
        }

        List<Integer> feeds = new ArrayList<>(10);

        while (!tweets.isEmpty() && feeds.size() < 10) {
            TweetNode tweet = tweets.poll();
            feeds.add(tweet.tweetId);
            if (tweet.next != null) {
                tweets.offer(tweet.next);
            }
        }

        return feeds;
    }
    
    public void follow(int followerId, int followeeId) {
        if (followerId == followeeId) return;

        followeesByUser
            .computeIfAbsent(followerId, k -> new HashSet<>())
            .add(followeeId);
    }
    
    public void unfollow(int followerId, int followeeId) {
        if (followerId == followeeId) return;

        if (followeesByUser.containsKey(followerId)) {
            followeesByUser.get(followerId).remove(followeeId);
        }
    }

}

/**
 * Your Twitter object will be instantiated and called as such:
 * Twitter obj = new Twitter();
 * obj.postTweet(userId,tweetId);
 * List<Integer> param_2 = obj.getNewsFeed(userId);
 * obj.follow(followerId,followeeId);
 * obj.unfollow(followerId,followeeId);
 */