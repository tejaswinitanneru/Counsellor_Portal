package in.ashokit.service;

import in.ashokit.dto.DashboardResponseDto;
import in.ashokit.entity.Counsellor;

public interface CounsellorService {
	public boolean saveCounsellor(Counsellor counsellor);
	public Counsellor login(String email,String pwd);
	public DashboardResponseDto getDashboardInfo(Integer counsellorId);
	

}
