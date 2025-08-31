package com.anshul.cloudVendorAPI.controller;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.anshul.cloudVendorAPI.cloudVendorService.CloudVendorService;
import com.anshul.cloudVendorAPI.model.CloudVendor;

@RestController
@RequestMapping("/cloudvendor")
public class CloudVendorController {
	
	CloudVendorService cloudVendorService;
	

	
	public CloudVendorController(CloudVendorService cloudVendorService) {
		super();
		this.cloudVendorService = cloudVendorService;
	}

	
	@PostMapping("/addVendor")
	public String createNewCloudVendor(@RequestBody CloudVendor cloudVendor)
	{
		cloudVendorService.createCloudVendor(cloudVendor);
		return "CloudVendor add successfully";
	}
	
	@PutMapping("/updateVendor")
	public String updateCloudVendor(@RequestBody CloudVendor cloudVendor)
	{
		cloudVendorService.updateCloudVendor(cloudVendor);
		return "Cloud Vendor update successfully";
	}
	
	@DeleteMapping("/deleteVendor/{clId}")
	public String deleteCloudVendor(@PathVariable String clId)
	{
		cloudVendorService.deleteCloudVendor(clId);
		return "cloud vendor delete successfully";
	}
	
	@GetMapping("/getVendor/{clId}")
	public CloudVendor getCloudVendor(@PathVariable String clId)
	{
		CloudVendor cloudVendor = cloudVendorService.getCloudVendor(clId);
		return cloudVendor;
	}
	
	

}
