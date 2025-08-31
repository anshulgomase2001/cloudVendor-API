package com.anshul.cloudVendorAPI.cloudVendorService;

import java.util.List;

import com.anshul.cloudVendorAPI.model.CloudVendor;

public interface CloudVendorService {
	
	public String createCloudVendor(CloudVendor cloudVendor);
	public String updateCloudVendor(CloudVendor cloudVendor);
	public String deleteCloudVendor(String clId);
	public CloudVendor getCloudVendor(String clId);
	public List<CloudVendor>getAllCloudVendor();

}
