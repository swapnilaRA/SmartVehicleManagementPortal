package com.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.entity.Booking;
import com.service.BookingService;

@RestController
public class BookingController {
	
	BookingService service;
	@Autowired
	public BookingController( BookingService service) {
		this.service=service;
	}
	
	@PostMapping("/applybooking")
	public String Applyforbooking(@RequestBody Booking b) {
		return service.Applyforbooking(b);
	}
	
	@GetMapping("/findallbooking")
	public List<Booking> findallbooking(){
		return service.findallbooking();
	}
	
	@GetMapping("/getBookingByUserId")
	public List<Booking> getBookingByUserId(int vehicleId){
		return service.getBookingByUserId(vehicleId);
	}
	
	@DeleteMapping("/CancelBookingById")
	public String CancelBookingById(int id) {
		return service.CancelBookingById(id);
	}
	
	@PutMapping("/updateBookingrecord")
	public String updateBookingrecord(int id,Booking newbk) {
		return service.updateBookingrecord(id, newbk);
	}

	@PutMapping("/Updatebookingstatus")
	public String Updatebookingstatus(int id ,String status)
	{
		return service.Updatebookingstatus(id, status);
	}
}
