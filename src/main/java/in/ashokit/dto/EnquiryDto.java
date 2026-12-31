package in.ashokit.dto;

import in.ashokit.entity.Enquiry;

public record EnquiryDto(Integer enqId, String stuName, String stuPhno, String classMode, Integer courseId, String enqStatus) {
	
	public EnquiryDto() {
		this(null,null,null,null,null,null);
	}
	public static EnquiryDto entityToDto(Enquiry enquiry) {
		return new EnquiryDto(enquiry.getEnqId(),enquiry.getStuName(),enquiry.getStuPhno(),enquiry.getClassMode(),enquiry.getCourse().getCourseId(),enquiry.getEnqStatus());
	}

}
