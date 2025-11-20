package com.crio.starter.model;

import lombok.Data;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Data
@Document(collation = "en")
public class Meme {
    @Id
    private String id;
    private String name;
    private String url;
    private String caption;
}
