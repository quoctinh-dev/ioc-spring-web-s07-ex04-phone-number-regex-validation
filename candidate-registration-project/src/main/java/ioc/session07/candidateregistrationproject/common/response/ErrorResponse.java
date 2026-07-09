package ioc.session07.candidateregistrationproject.common.response;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;

@Setter @Getter
@AllArgsConstructor
@NoArgsConstructor
public class ErrorResponse<T> {
    private T Error;
    private String Path;
    private LocalDateTime createAt;

}
