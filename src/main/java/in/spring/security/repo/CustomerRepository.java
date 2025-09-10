package in.spring.security.repo;

import org.springframework.data.jpa.repository.JpaRepository;

import in.spring.security.entity.Customer;

public interface CustomerRepository extends JpaRepository<Customer, Integer>{
		
		public Customer findByUname(String cuname);
}
