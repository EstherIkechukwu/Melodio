package dto;
import dto.response.TrackDto;
import lombok.Data;

@Data
public class PlaylistDto {
    private Long id;
    private String name;
    private String description;
    private List<TrackDto> tracks;
}