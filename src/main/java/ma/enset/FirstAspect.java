
package ma.enset;

import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Pointcut;

@Aspect
public class FirstAspect {

    @Pointcut("execution(* ma.enset.test.Application.main(..))")
    public void pc1() {}

    @Around("pc1()")
    public void aroundMain(ProceedingJoinPoint pjp) throws Throwable {

        System.out.println("Before main");

        pjp.proceed();

        System.out.println("After main");

        }
}
