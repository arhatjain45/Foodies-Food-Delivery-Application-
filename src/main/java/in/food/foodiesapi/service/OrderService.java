package in.food.foodiesapi.service;

import java.util.List;
import java.util.Map;

import com.razorpay.RazorpayException;

import in.food.foodiesapi.io.OrderRequest;
import in.food.foodiesapi.io.OrderResponse;

public interface OrderService {
	OrderResponse createOrderWithPayment(OrderRequest request) throws RazorpayException;
	
	void verifyPayment(Map<String,String> paymentData, String status);
	
	List<OrderResponse>getUserOrders();
	
	void removeOrder(String orderId);
	
	List<OrderResponse>getOrdersOfAllUsers();
	
    void updateOrderStatus(String orderId, String status);

}
