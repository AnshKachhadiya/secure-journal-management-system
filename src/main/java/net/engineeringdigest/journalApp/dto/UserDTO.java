package net.engineeringdigest.journalApp.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import javax.validation.constraints.NotEmpty;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class UserDTO {

    @Schema(description = "The user's username", example = "ansh123")
    @NotEmpty
    private String userName;

    @Schema(description = "User email", example = "ansh@gmail.com")
    private String email;

    @Schema(description = "Enable sentiment analysis", example = "true")
    private boolean sentimentAnalysis;

    @Schema(description = "User password", example = "Ansh@123")
    @NotEmpty
    private String password;

}
