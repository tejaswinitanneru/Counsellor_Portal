package in.ashokit.service.impl;

import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import in.ashokit.dto.DashboardResponseDto;
import in.ashokit.entity.Counsellor;
import in.ashokit.entity.Enquiry;
import in.ashokit.repository.CounsellorRepository;
import in.ashokit.repository.EnquiryRepository;
import in.ashokit.service.CounsellorService;

@Service
public class CounsellorServiceImpl implements CounsellorService {
	private CounsellorRepository counsellorRepo;
	private EnquiryRepository enquiryRepo;
	
	public CounsellorServiceImpl(CounsellorRepository counsellorRepo,EnquiryRepository enquiryRepo) {
		this.counsellorRepo=counsellorRepo;
		this.enquiryRepo=enquiryRepo;
	}
	@Override
	public boolean saveCounsellor(Counsellor counsellor) {
		try {
			counsellorRepo.save(counsellor);
			return true;
		}
		catch(Exception e) {
			return false;
		}
	}
	@Override
	public Counsellor login(String email, String pwd) {
		// TODO Auto-generated method stub
		Optional<Counsellor>opt=counsellorRepo.findByEmailAndPwd(email, pwd);
		return opt.orElse(null);
	}
	@Override
	public DashboardResponseDto getDashboardInfo(Integer counsellorId) {
		// TODO Auto-generated method stub
		List<Enquiry> enquiryList=enquiryRepo.findByCounsellorCounsellorId(counsellorId);
		int totalEnqsCount=enquiryList.size();
		
		Map<String,Long> statusWiseCountMap=enquiryList.stream()
				.collect(Collectors.groupingBy(Enquiry::getEnqStatus,Collectors.counting()));
		int newEnqsCount=statusWiseCountMap.getOrDefault("NEW",0L).intValue();
		int enrolledEnqsCount=statusWiseCountMap.getOrDefault("ENROLLED",0L).intValue();
		int lostEnqsCount=statusWiseCountMap.getOrDefault("LOST", 0L).intValue();
		
		DashboardResponseDto dto=new DashboardResponseDto();
		dto.setTotalEnqs(totalEnqsCount);
		dto.setEnrolledEnqs(enrolledEnqsCount);
		dto.setNewEnqs(newEnqsCount);
		dto.setLostEnqs(lostEnqsCount);
	    
		return dto;
	}
	

}
