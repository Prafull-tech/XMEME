package com.crio.starter.repository;

import com.crio.starter.model.Meme;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface MemeRepository extends MongoRepository<Meme, String> {
    boolean existsByNameAndUrlAndCaption(String name, String imageUrl, String caption);
}
