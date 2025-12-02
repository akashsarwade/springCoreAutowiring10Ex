package spring.core.autowirin.ex;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

 public class MainClass {

	 public static void main(String[] args) {
		
		ApplicationContext context = new AnnotationConfigApplicationContext(ConfigFile.class);

		Student s = context.getBean(Student.class);
		s.display();
	}
}

