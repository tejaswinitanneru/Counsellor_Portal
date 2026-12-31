package in.ashokit.service.impl;

import java.util.List;

import org.springframework.beans.BeanUtils;
import org.springframework.data.domain.Example;
import org.springframework.stereotype.Service;

import in.ashokit.dto.EnqFilterRequestDto;
import in.ashokit.dto.EnquiryDto;
import in.ashokit.entity.Counsellor;
import in.ashokit.entity.Course;
import in.ashokit.entity.Enquiry;
import in.ashokit.repository.CounsellorRepository;
import in.ashokit.repository.CourseRepository;
import in.ashokit.repository.EnquiryRepository;
import in.ashokit.service.EnquiryService;

@Service
public class EnquiryServiceImpl implements EnquiryService{
	private EnquiryRepository enquiryRepo;
	private CounsellorRepository counsellorRepo;
	private CourseRepository courseRepo;
	
	public EnquiryServiceImpl(EnquiryRepository enquiryRepo,CounsellorRepository counsellorRepo, CourseRepository courseRepo) {
		this.enquiryRepo=enquiryRepo;
		this.counsellorRepo=counsellorRepo;
		this.courseRepo=courseRepo;
	}
	
	@Override
	public boolean addEnquiry(EnquiryDto enqDto,Integer counsellorId) {
		Enquiry enquiry=new Enquiry();
		BeanUtils.copyProperties(enqDto,enquiry);
		
		Course course=courseRepo.findById(enqDto.courseId()).get();
		Counsellor counsellor=counsellorRepo.findById(counsellorId).get();
		
		enquiry.setCourse(course);
		enquiry.setCounsellor(counsellor);
		
		try {
			enquiryRepo.save(enquiry);
			return true;
		}
		catch(Exception e) {
			return false;
		}
	}
	@Override
	public List<Enquiry> getAllEnquiries(Integer counsellorId){
		return enquiryRepo.findByCounsellorCounsellorId(counsellorId);
	}
	
	@Override
	public List<Enquiry> getEnquiriesWithFilters(EnqFilterRequestDto reqDto,Integer counsellorId){
		Enquiry enqEntity=new Enquiry();
		if(reqDto.getClassMode()!=null)
			enqEntity.setClassMode(reqDto.getClassMode());
			
		if(reqDto.getEnqStatus()!=null)
			enqEntity.setEnqStatus(reqDto.getEnqStatus());
		if(reqDto.getCourseId()!=null) {
			Course course= courseRepo.findById(reqDto.getCourseId()).get();
			enqEntity.setCourse(course);
		}
		Counsellor counsellor=counsellorRepo.findById(counsellorId).get();
		enqEntity.setCounsellor(counsellor);
		
		return enquiryRepo.findAll(Example.of(enqEntity));
	}
	
	@Override
	public EnquiryDto editEnquiry(Integer enqId) {
		Enquiry enquiry=enquiryRepo.findById(enqId).get();
		EnquiryDto enquiryDto=EnquiryDto.entityToDto(enquiry);
		return enquiryDto;
	}
	
	@Override
	public boolean updateEnquiry(EnquiryDto enquiryDto) {
		Enquiry enquiry=enquiryRepo.findById(enquiryDto.enqId()).get();
		enquiry.setClassMode(enquiryDto.classMode());
		enquiry.setEnqStatus(enquiryDto.enqStatus());
		enquiry.setStuName(enquiryDto.stuName());
		enquiry.setStuPhno(enquiryDto.stuPhno());
		Course course=courseRepo.findById(enquiryDto.courseId()).get();
		enquiry.setCourse(course);
		enquiryRepo.save(enquiry);
		return true;
		
		
		
	}
	

	
	

}
