package com.digitalasset.aspect;

import com.digitalasset.exception.HighRiskException;
import com.digitalasset.exception.InvalidAddressException;
import com.digitalasset.exception.InvalidAmountException;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

@Aspect
@Component
public class TransactionGuardAspect {

    private static final Logger log = LoggerFactory.getLogger(TransactionGuardAspect.class);
    private static final double HIGH_RISK_LIMIT = 10_000;

    @Around("execution(* com.digitalasset.service.TransactionService.performTransaction(..))")
    public Object guardAndLog(ProceedingJoinPoint joinPoint) throws Throwable {
        Object[] args = joinPoint.getArgs();
        String fromWallet = (String) args[0];
        String toWallet = (String) args[1];
        double amount = (double) args[2];

        log.info("AUDIT: Yeu cau giao dich tu {} den {} voi so tien {}", fromWallet, toWallet, amount);
        validate(toWallet, amount);

        Object result = joinPoint.proceed();
        log.info("AUDIT: Giao dich thanh cong tu {} den {} voi so tien {}", fromWallet, toWallet, amount);
        return result;
    }

    private void validate(String toWallet, double amount) {
        if (amount < 0) {
            throw new InvalidAmountException("So tien gui khong duoc la so am");
        }
        if (toWallet == null || toWallet.length() < 5) {
            throw new InvalidAddressException("Dia chi vi nhan phai co do dai toi thieu 5 ky tu");
        }
        if (amount > HIGH_RISK_LIMIT) {
            throw new HighRiskException("Giao dich tren 10,000 USD can duyet thu cong");
        }
    }
}
