package in.ashokit.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import in.ashokit.entity.Enquiry;

public interface EnquiryRepository extends JpaRepository<Enquiry,Integer>{
	public List<Enquiry> findByCounsellorCounsellorId(Integer counsellorId);
    
}
