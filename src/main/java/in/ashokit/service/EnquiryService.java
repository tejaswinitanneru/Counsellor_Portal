package in.ashokit.service;

import java.util.List;

import in.ashokit.dto.EnqFilterRequestDto;
import in.ashokit.dto.EnquiryDto;
import in.ashokit.entity.Enquiry;

public interface EnquiryService {
	public boolean addEnquiry(EnquiryDto enq,Integer counsellorId);
	public List<Enquiry> getAllEnquiries(Integer counsellorId);
	public List<Enquiry> getEnquiriesWithFilters(EnqFilterRequestDto reqDto,Integer counsellorId );
	public EnquiryDto editEnquiry(Integer enqId);
	public boolean updateEnquiry(EnquiryDto enquiryDto);

}
