package in.spring.security.service;

import java.util.Collections;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import in.spring.security.entity.Customer;
import in.spring.security.repo.CustomerRepository;

//@Service
//public class CustomerService implements UserDetailsService{
public class CustomerService{
//	@Override
//	public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
//		// TODO Auto-generated method stub
//		return null;
//	}
	
//	@Autowired
//	private BCryptPasswordEncoder pwdEncoder;
//	
//	@Autowired
//	private CustomerRepository customerRepo;
//	
//	public boolean saveCustomer(Customer c) {
//		
//		String encodedPwd = pwdEncoder.encode(c.getPwd());
//		c.setPwd(encodedPwd);
//		
//		Customer savedCustomer = customerRepo.save(c);
//		
//		return savedCustomer.getCid() != null;
//	}
//
//	@Override
//	public UserDetails loadUserByUsername(String email) throws UsernameNotFoundException {
//		Customer customer = customerRepo.findByEmail(email);
//		return new User(customer.getEmail(),customer.getPwd(),Collections.emptyList()) ;
//	}
	
}
