package services;

import entities.Member;
import entities.Post;

import java.util.*;
import java.util.concurrent.ConcurrentHashMap;

public class NewsFeedService {
    private final Map<UUID, List<Post>> allPosts;

    public NewsFeedService() {
        allPosts = new ConcurrentHashMap<>();
    }

    public void addPost(Post post, Member fromMember) {
        UUID memberId = fromMember.getId();
        if(allPosts.containsKey(memberId)) {
            allPosts.get(memberId).add(post);
        }
        else {
            List<Post> posts = new ArrayList<>();
            posts.add(post);
            allPosts.put(memberId, posts);
        }
    }

    public List<Post> getPosts(UUID memberId) {
        return allPosts.getOrDefault(memberId, new ArrayList<>());
    }


}
