package org.zadints.zadintsapi.dto.project.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.Size;
import org.hibernate.validator.constraints.URL;

public record CollaboratorRequest(

        @NotBlank
        @Size(max = 100)
        String name,

        @NotBlank
        @URL
        String link,

        @NotBlank
        @Size(max = 500)
        String description,

        @NotEmpty
        byte[] image
) {


}
