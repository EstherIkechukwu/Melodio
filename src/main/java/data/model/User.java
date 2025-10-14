package data.model;

import lombok.Data;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.DBRef;

import java.util.List;

@Data
public class User {
    @Id
    private String id;

    private String spotifyId;

    private String email;

    private String password;

    private String profile;

    @DBRef
    private List<Playlist> playlists;
}
