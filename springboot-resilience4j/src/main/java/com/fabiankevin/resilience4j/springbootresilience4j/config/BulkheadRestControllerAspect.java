package com.fabiankevin.resilience4j.springbootresilience4j.config;

//@Aspect
//@Component
//public record BulkheadRestControllerAspect(BulkheadRegistry bulkheadRegistry) {
//
//    @Around("within(com.fabiankevin.resilience4j.springbootresilience4j.contrllers.*)")
//    public Object proceedInternal(ProceedingJoinPoint proceedingJoinPoint) throws Throwable {
//        return process(proceedingJoinPoint, "V1");
//    }
//
//    private Object process(ProceedingJoinPoint proceedingJoinPoint, String bulkheadName) throws Throwable {
//        Bulkhead bulkhead = bulkheadRegistry.bulkhead(bulkheadName);
//        return bulkhead.executeCheckedSupplier(proceedingJoinPoint::proceed);
//    }
//}