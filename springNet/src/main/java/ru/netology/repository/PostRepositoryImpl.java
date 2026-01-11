package ru.netology.repository;

import ru.netology.exception.NotFoundException;
import ru.netology.model.Post;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;

public class PostRepositoryImpl implements PostRepository {
    private final ConcurrentHashMap<Long, Post> storage = new ConcurrentHashMap<>();
    private final AtomicLong nextId = new AtomicLong(1);

    @Override
    public List<Post> all() {
        return new ArrayList<>(storage.values());
    }

    @Override
    public Post getById(long id) {
        final var post = storage.get(id);
        if (post == null) {
            throw new NotFoundException("Post with id=" + id + " not found");
        }
        return post;
    }

    @Override
    public Post save(Post post) {
        if (post.getId() == 0) {
            final var id = nextId.getAndIncrement();
            final var created = new Post(id, post.getContent());
            storage.put(id, created);
            return created;
        }

        // update
        final var id = post.getId();
        if (!storage.containsKey(id)) {
            throw new NotFoundException("Post with id=" + id + " not found");
        }
        storage.put(id, post);
        return post;
    }

    @Override
    public void removeById(long id) {
        if (storage.remove(id) == null) {
            throw new NotFoundException("Post with id=" + id + " not found");
        }
    }
}
