package co.com.bancolombia.domain.model.user;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public class User {
    private final String id;
    private final UserEmail email;
    private final UserPassword password;    
}
