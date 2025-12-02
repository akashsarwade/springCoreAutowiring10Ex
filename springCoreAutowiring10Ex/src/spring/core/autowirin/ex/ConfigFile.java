package spring.core.autowirin.ex;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration

public class ConfigFile {

	@Bean
	Address addrOjb() {
		Address address = new Address();
		address.setHouseNo(226);
		address.setCity("PUNE");
		address.setPincode(54849);
		return address;
	}

	@Bean
	Student stdObj() {
		Student std = new Student();
		std.setId(583);
		std.setName("Rohini Sarwade");
//		std.setAddress(addrOjb());
		return std;
	}
}
