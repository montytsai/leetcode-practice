class Twitter {

    private final Map<Integer, PriorityQueue<Post>> postsByUser;
    private final Map<Integer, Set<Integer>> followersByUser;
    private int time;

    private final class Post {
        private int userId;
        private int tweetId;
        private int postTime;

        private Post(int userId, int tweetId, int postTime) {
            this.userId = userId;
            this.tweetId = tweetId;
            this.postTime = postTime;
        }

        private int compare(Post other) {
            return -Integer.compare(this.postTime, other.postTime);
        }
    }

    public Twitter() {
        postsByUser = new HashMap<>();
        followersByUser = new HashMap<>();
    }

    public void postTweet(int userId, int tweetId) {
        Post post = new Post(userId, tweetId, time++);

        PriorityQueue<Post> posts = postsByUser.getOrDefault(userId, new PriorityQueue<Post>((a, b) -> a.compare(b)));
        posts.offer(post);
        postsByUser.put(userId, posts);

        if (!followersByUser.containsKey(userId)) {
            followersByUser.put(userId, getFollowers(userId));
        }
    }

    public List<Integer> getNewsFeed(int userId) {
        List<Integer> feeds = new ArrayList<>();

        Set<Integer> followers = getFollowers(userId);

        PriorityQueue<Post> posts = new PriorityQueue<>((a, b) -> a.compare(b));

        for (Integer followId : followers) {
            posts.addAll(postsByUser.getOrDefault(followId, new PriorityQueue<>()));
        }

        for (int i = 0; i < 10 && !posts.isEmpty(); i++) {
            feeds.add(posts.poll().tweetId);
        }

        return feeds;
    }

    public void follow(int followerId, int followeeId) {
        Set<Integer> set = getFollowers(followerId);
        set.add(followeeId);
        followersByUser.put(followerId, set);
    }

    public void unfollow(int followerId, int followeeId) {
        Set<Integer> set = getFollowers(followerId);
        set.remove(followeeId);
        followersByUser.put(followerId, set);
    }

    private Set<Integer> getFollowers(int followerId) {
        Set<Integer> set = followersByUser.getOrDefault(followerId, new HashSet<>());
        set.add(followerId);
        return set;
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