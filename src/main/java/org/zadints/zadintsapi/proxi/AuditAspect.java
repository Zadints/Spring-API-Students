package org.zadints.zadintsapi.proxi;

import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.*;
import org.springframework.stereotype.Component;
import org.zadints.zadintsapi.model.entitie.Audit;
import org.zadints.zadintsapi.model.repository.AuditRepository;

@Aspect
@Component
public class AuditAspect {

    private final AuditRepository sqlAuditRepository;

    public AuditAspect(AuditRepository sqlAuditRepository) {
        this.sqlAuditRepository = sqlAuditRepository;
    }

    @Pointcut("execution(* org.zadints.zadintsapi.service..*(..))")
    public void serviceMethods() {}

    @Before("serviceMethods()")
    public void auditBefore(JoinPoint jp) {

        System.out.println(
                "Iniciando: " + jp.getSignature().getName()
        );
    }

    @AfterReturning("serviceMethods()")
    public void auditSuccess(JoinPoint jp) {
        sqlAuditRepository.addLogs(new Audit("Agregó un nuevo proyecto de github a su repositorio"));
    }
    //Ojito papus puedo obtener usuario desde Spring Security

    @AfterThrowing(
            pointcut = "serviceMethods()",
            throwing = "exception"
    )
    public void auditError(JoinPoint jp, Throwable exception) {

        System.out.println(
                "Operación fallida: " + jp.getSignature().getName()
        );

        System.out.println(
                "Error: " + exception.getClass().getSimpleName()
        );
    }

}