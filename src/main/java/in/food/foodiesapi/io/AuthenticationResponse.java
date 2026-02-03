package in.food.foodiesapi.io;

import lombok.*;

@Getter
@Setter
@AllArgsConstructor


public class AuthenticationResponse {
	private String email;
	private String token;
	
}
