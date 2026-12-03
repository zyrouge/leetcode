class Twitter {
    private int tweetCounter = 0;
    private Map<Integer, List<int[]>> userTweetsMap;
    private Map<Integer, Set<Integer>> userFollowersMap;

    public Twitter() {
        userTweetsMap = new HashMap<>();
        userFollowersMap = new HashMap<>();
    }
    
    public void postTweet(int userId, int tweetId) {
        userTweetsMap.computeIfAbsent(userId, k -> new ArrayList<>()).add(new int[] { tweetId, tweetCounter++ });
    }

    public List<Integer> getNewsFeed(int userId) {
        PriorityQueue<int[]> tweets = new PriorityQueue<>((a, b) -> b[1] - a[1]);
        getUserTweetAt(userId, Integer.MAX_VALUE, tweets::offer);
        if (userFollowersMap.containsKey(userId)) {
            for (int x : userFollowersMap.get(userId)) {
                getUserTweetAt(x, Integer.MAX_VALUE, tweets::offer);
            }
        }
        List<Integer> result = new ArrayList<>();
        while (result.size() < 10 && !tweets.isEmpty()) {
            int[] tweet = tweets.poll();
            result.add(tweet[0]);
            getUserTweetAt(tweet[2], tweet[3] - 1, tweets::offer);
        }
        return result;
    }

    // [tweetId, tweetCount, userId, userPostMapIndex]
    private void getUserTweetAt(int userId, int index, java.util.function.Consumer<int[]> consumer) {
        List<int[]> tweets = userTweetsMap.get(userId);
        if (tweets == null || tweets.isEmpty()) {
            return;
        }
        if (index == Integer.MAX_VALUE) {
            index = tweets.size() - 1;
        }
        if (index < 0 || index >= tweets.size()) {
            return;
        }
        int[] tweet = tweets.get(index);
        consumer.accept(new int[] { tweet[0], tweet[1], userId, index });
    }
    
    public void follow(int followerId, int followeeId) {
        userFollowersMap.computeIfAbsent(followerId, k -> new HashSet<>()).add(followeeId);
    }
    
    public void unfollow(int followerId, int followeeId) {
        if (userFollowersMap.containsKey(followerId)) {
            userFollowersMap.get(followerId).remove(followeeId);
        }
    }
}