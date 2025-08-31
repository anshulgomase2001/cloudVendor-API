package com.anshul.cloudVendorAPI.serviceImpl;

import java.util.List;

import org.springframework.stereotype.Service;

import com.anshul.cloudVendorAPI.cloudVendorService.CloudVendorService;
import com.anshul.cloudVendorAPI.model.CloudVendor;
import com.anshul.cloudVendorAPI.repo.CloudVendorRepository;

@Service
public class CloudVendorServiceImpl implements CloudVendorService {

	
	CloudVendorRepository cloudVendorRepository;
	
	public CloudVendorServiceImpl(CloudVendorRepository cloudVendorRepository) {
		super();
		this.cloudVendorRepository = cloudVendorRepository;
	}

	@Override
	public String createCloudVendor(CloudVendor cloudVendor) {
		cloudVendorRepository.save(cloudVendor);
		return "Success";
	}

	@Override
	public String updateCloudVendor(CloudVendor cloudVendor) {
		cloudVendorRepository.save(cloudVendor);
		return "Success";
	}

	@Override
	public String deleteCloudVendor(String clId) {
		
		cloudVendorRepository.deleteById(clId);
		return "success";
	}

	@Override
	public CloudVendor getCloudVendor(String clId) {
		
		return cloudVendorRepository.findById(clId).get();
	}

	@Override
	public List<CloudVendor> getAllCloudVendor() {
		
		return cloudVendorRepository.findAll();
	}

}
