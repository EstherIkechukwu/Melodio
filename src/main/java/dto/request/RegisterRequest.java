package dto.request;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;
import lombok.Getter;
import lombok.Setter;

@Data
public class RegisterRequestDto {
    @Email
    @NotBlank
    private String email;

    @NotBlank
    private String password;
}
