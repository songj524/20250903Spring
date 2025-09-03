package spring2;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class Main {

	public static void main(String[] args) {
		AnnotationConfigApplicationContext ctx
			= new AnnotationConfigApplicationContext(AppCtx.class);
		
		MemberRegisterService memService 
			= ctx.getBean("memberRegisterService", MemberRegisterService.class);
		memService.memberRegister();
	}
}