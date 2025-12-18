package strategy;

import entities.Post;

import java.util.List;
import java.util.UUID;

public interface FeedSortingStrategy {
    List<Post> sort(List<Post> posts);
}
