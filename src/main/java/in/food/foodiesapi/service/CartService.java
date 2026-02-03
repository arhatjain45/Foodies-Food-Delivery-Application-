package in.food.foodiesapi.service;

import in.food.foodiesapi.io.CartRequest;
import in.food.foodiesapi.io.CartResponse;

public interface CartService {
	
	CartResponse addToCart(CartRequest request);
	
	CartResponse getCart();
	
	void clearCart();
	
	CartResponse removeFromCart(CartRequest cartRequest);
}
