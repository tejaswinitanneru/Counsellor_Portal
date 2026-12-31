package in.ashokit.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import in.ashokit.entity.Counsellor;

public interface CounsellorRepository extends JpaRepository<Counsellor, Integer> {
	
	public Optional<Counsellor> findByEmailAndPwd(String email,String pwd);

}
