package com.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.entity.Booking;

import com.repository.BookingRepository;

@Service
public class BookingService {
	@Autowired
	BookingRepository  repository;
	
	public String Applyforbooking(Booking b) {
		b.setStatus("pending");
		repository.save(b);
		return "Booking applied successfully";
	}
	
	public List<Booking> findallbooking(){
		return repository.findAll();
	}
	//          
	public List<Booking> getBookingByUserId(int vehicleId){
		return repository.getBookingByUserId(vehicleId);
	}
	
	public String CancelBookingById(int id) {
	Booking existingrecord=repository.findById(id) .orElse(null);
	if(existingrecord==null) {
		return "No record found in the given id";
	}else {
		repository.deleteById(id);
		return "Booking record deleted successfully for given Id";
	}
	}
	
	public String updateBookingrecord(int id,Booking newbk) {
		       Booking existingrecord=repository.findById(id) .orElse(null);
		       if(existingrecord==null) {
		    	   return "No record found for given id";
		       }
		       if(newbk.getFirstname()==null && newbk.getLastname()==null && newbk.getCity()==null && newbk.getBrand()==null
		    		   && newbk.getBranchName()==null && newbk.getModel()==null && newbk.getFromdate()==null && newbk.getTodate()==null
		    		   && newbk.getStatus()==null) {
		    	         return "No record found for the updation";
		       }
		       if(newbk.getFirstname()!=null) {
		    	   existingrecord.setFirstname(newbk.getFirstname());
		       }
		       if(newbk.getLastname()!=null) {
		    	   existingrecord.setLastname(newbk.getLastname());
		       }
		       if(newbk.getBranchName()!=null) {
		    	   existingrecord.setBranchName(newbk.getBranchName());
		       }
		       if(newbk.getCity()!=null) {
		    	   existingrecord.setCity(newbk.getCity());
		       }
		       if(newbk.getBrand()!=null) {
		    	   existingrecord.setBrand(newbk.getBrand());
		       }
		       if(newbk.getModel()!=null) {
		    	   existingrecord.setModel(newbk.getModel());
		       }
		       if(newbk.getFromdate()!=null) {
		    	   existingrecord.setFromdate(newbk.getFromdate());
		       }
		       if(newbk.getTodate()!=null) {
		    	   existingrecord.setTodate(newbk.getTodate());
		       }
		       if(newbk.getStatus()!=null) {
		    	   existingrecord.setStatus(newbk.getStatus());
		       }
		       repository.save(newbk);
		       return "Booking record updated successfully";
	}
	
	public String Updatebookingstatus(int id ,String status)
	{
		Booking existingLeave=repository.findById(id).orElse(null);
		if(existingLeave==null)
		{
			return "No leave record found for given id";
		}
		
		existingLeave.setStatus(status);
		repository.save(existingLeave);
		return "Booking status updated sucesfully";
	}
	
		

}
