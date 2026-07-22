package com.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.entity.Vehicle;
import com.repository.VehicleRepository;

@Service
public class VehicleService {
	@Autowired
	VehicleRepository reposi;
	
	public String save(Vehicle v) {
		reposi.save(v);
		return "Car record added successfully";
	}
	
	public List<Vehicle> findAllCars(){
		return reposi.findAll();
	}
	
	public Vehicle findById(int vehicleId) {
		return reposi.findById(vehicleId) .orElse(null);
	}
	public String deleteById(int vehicleId) {
		     Vehicle existingrecord= reposi.findById(vehicleId) .orElse(null) ;
		if(existingrecord==null) {
			return "No record found given id";
		}else {
			reposi.deleteById(vehicleId);
			return "Car record deleted successfully";
		}
	}
	public String update(int vehicleId,Vehicle newvehicle) {
		        Vehicle existingrecord=reposi.findById(vehicleId) .orElse(null);
		        if(existingrecord==null) {
		        	    return "No record found for given vehicleId";
		        }
		        if(newvehicle.getBrand()==null && newvehicle.getModel()==null && newvehicle.getVehicleType()==null && newvehicle.getFuelType()==null &&
		        		newvehicle.getColor()==null && newvehicle.getCity()==null && newvehicle.getBranchName()==null && newvehicle.getPricePerDay()==0 && newvehicle.getStatus()==null
		        		&& newvehicle.getSeatingCapacity()==0 && newvehicle.getCreatedDate()==null && newvehicle.getUpdatedDate()==null && newvehicle.getAddress()==null) {
		        	     return "Record found for the updation";
		        }
		        if(newvehicle.getBrand()!=null) {
		        	existingrecord.setBrand(newvehicle.getBrand());
		        }
		        if(newvehicle.getModel()!=null) {
		        	existingrecord.setModel(newvehicle.getModel());
		        }
		        if(newvehicle.getVehicleType()!=null) {
		        	existingrecord.setVehicleType(newvehicle.getVehicleType());
		        }
		        if(newvehicle.getFuelType()!=null) {
		        	existingrecord.setFuelType(newvehicle.getFuelType());
		        }
		        if(newvehicle.getColor()!=null) {
		        	existingrecord.setColor(newvehicle.getColor());
		        }
		        if(newvehicle.getCity()!=null) {
		        	existingrecord.setCity(newvehicle.getCity());
		        }
		        if(newvehicle.getBranchName()!=null) {
		        	existingrecord.setBranchName(newvehicle.getBranchName());
		        }
		        if(newvehicle.getPricePerDay()!=0) {
		        	existingrecord.setPricePerDay(newvehicle.getPricePerDay());
		        }
		        if(newvehicle.getStatus()!=null) {
		        	existingrecord.setStatus(newvehicle.getStatus());
		        }
		        if(newvehicle.getSeatingCapacity()!=0) {
		        	existingrecord.setSeatingCapacity(newvehicle.getSeatingCapacity());
		        }
		        if(newvehicle.getCreatedDate()!=null) {
		        	existingrecord.setCreatedDate(newvehicle.getCreatedDate());
		        }
		        if(newvehicle.getUpdatedDate()!=null) {
		        	existingrecord.setUpdatedDate(newvehicle.getUpdatedDate());
		        }
		        if(newvehicle.getAddress()!=null) {
		        	existingrecord.setAddress(newvehicle.getAddress());
		        }
		        reposi.save(existingrecord);
		        return "Vehicle record updated successfully";
	}
	public List<Vehicle> findByVehicleType(String vehicleType){
		return reposi.findByVehicleType(vehicleType);
	}
	
	public List<Vehicle> findByFuelType(String fuelType){
		return reposi.findByFuelType(fuelType);
	}
	
	public List<Vehicle> findByCity(String city){
		return reposi.findByCity(city);
	}
}
