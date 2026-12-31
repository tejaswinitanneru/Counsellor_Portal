package in.ashokit.dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class DashboardResponseDto {
	private Integer totalEnqs;
	
	private Integer newEnqs;
	
	private Integer enrolledEnqs;
	
	private Integer lostEnqs;
	

}
