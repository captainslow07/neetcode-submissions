class Twitter {

    HashMap<Integer, HashSet<Integer>> followersMap;
    HashMap<Integer, List<Pair<Integer, Integer>>> tweetMap;
    int count;

    public Twitter() {
        followersMap = new HashMap<>();
        tweetMap = new HashMap<>();
        count = 1;
    }
    
    public void postTweet(int userId, int tweetId) {
        Pair<Integer, Integer> tweet = new Pair(count, tweetId);
        List<Pair<Integer, Integer>> tweetList = tweetMap.getOrDefault(userId, new ArrayList<>());
        tweetList.add(tweet);
        tweetMap.put(userId, tweetList);
        count++;
    }
    
    public List<Integer> getNewsFeed(int userId) {
        PriorityQueue<Pair<Integer, Integer>> pq = new PriorityQueue<>(
            (a, b) -> Integer.compare(b.getKey(), a.getKey())
        );
        // Get followersList for {userId}
        HashSet<Integer> followeeList = followersMap.getOrDefault(userId, new HashSet<>());
        // Get self-tweets
        followeeList.add(userId);
        // Insert all tweets into PriorityQueue
        // Iterate over all users
        for (int user:followeeList) {
            // Get tweets for user
            if (tweetMap.containsKey(user)) {
                List<Pair<Integer, Integer>> tweetList = tweetMap.get(user);
                // Push all tweets into PriorityQueue
                for (Pair<Integer, Integer> tweet: tweetList) {
                    pq.add(tweet);
                }
            }
        }
        // Build news feed of top 10 tweets
        int feedSize = 10;
        List<Integer> newsFeed = new ArrayList<>();
        for(int i=0; i<feedSize; i++) {
            if (!pq.isEmpty()) {
                Pair<Integer, Integer> tweet = pq.poll();
                newsFeed.add(tweet.getValue());
            }
        }
        return newsFeed;
    }
    
    public void follow(int followerId, int followeeId) {
        if (followerId != followeeId) {
            HashSet<Integer> followeeList = followersMap.getOrDefault(followerId, new HashSet<>());
            followeeList.add(followeeId);
            followersMap.put(followerId, followeeList);
        }
    }
    
    public void unfollow(int followerId, int followeeId) {
        if (followerId != followeeId && followersMap.containsKey(followerId)) {
            HashSet<Integer> followeeList = followersMap.get(followerId);
            followeeList.remove(followeeId);
        }
    }
}
