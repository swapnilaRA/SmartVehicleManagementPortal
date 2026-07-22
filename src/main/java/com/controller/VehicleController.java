package com.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.entity.Vehicle;
import com.service.VehicleService;

@RestController
@CrossOrigin
public class VehicleController {
	@Autowired
	VehicleService ser;
	
	@PostMapping("/addcardetails")
	public String addrecord(@RequestBody Vehicle v) {
		return ser.save(v);
	}
	
	@GetMapping("/getallcar")
	public List<Vehicle> findAll(){
		return ser.findAllCars();
	}
	
	@GetMapping("/findbyvehicleId")
	public Vehicle findById(@RequestParam int vehicleId) {
		return ser.findById(vehicleId);
	}
	
	@DeleteMapping("/deletebyvehicleId")
	public String deleteById(@RequestParam int vehicleId) {
		return ser.deleteById(vehicleId);
	}
	
	@PutMapping("/updatecarrecord")
	public String update(@RequestParam int vehicleId,@RequestBody Vehicle newvehicle) {
		return ser.update(vehicleId, newvehicle);
		
	}
	
	@GetMapping("/findbyvehicletype")
	public List<Vehicle> findByVehicleType(@RequestParam String vehicleType){
		return ser.findByVehicleType(vehicleType);
	}
	
	@GetMapping("/findbyfueltype")
	public List<Vehicle> findByFuelType(@RequestParam String fuelType){
		return ser.findByFuelType(fuelType);
	}
	
	@GetMapping("/findbycity")
	public List<Vehicle> findByCity(@RequestParam String city){
		return ser.findByCity(city);
	}

}
