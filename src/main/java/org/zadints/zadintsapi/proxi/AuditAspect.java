package org.zadints.zadintsapi.proxi;

import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.*;
import org.springframework.stereotype.Component;
import org.zadints.zadintsapi.entity.audit.AuditEntity;
import org.zadints.zadintsapi.enums.AuditType;
import org.zadints.zadintsapi.repository.AuditRepository;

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
        sqlAuditRepository.save(AuditEntity.builder()
                .message("Agregó un nuevo proyecto de github a su repositorio")
                .type(AuditType.ADDED_PROJECT)
                .author(null)
                .build()
        );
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