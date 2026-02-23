package com.xunmeng.pinduoduo.arch.config.exception;

import com.pushsdk.a;
import java.io.IOException;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class FrozenUpgradeException extends IOException {
    public String errMsg;
    public ErrorCode errorCode;
    public RetryStrategy strategy;

    public static FrozenUpgradeException create(ErrorCode errorCode, RetryStrategy retryStrategy) {
        return create(errorCode, retryStrategy, null);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private FrozenUpgradeException(com.xunmeng.pinduoduo.arch.config.exception.ErrorCode r2, com.xunmeng.pinduoduo.arch.config.exception.RetryStrategy r3, java.lang.String r4) {
        /*
            r1 = this;
            if (r4 == 0) goto L4
            r0 = r4
            goto L6
        L4:
            java.lang.String r0 = ""
        L6:
            r1.<init>(r0)
            r1.errorCode = r2
            if (r3 != 0) goto L11
            com.xunmeng.pinduoduo.arch.config.exception.RetryStrategy r3 = com.xunmeng.pinduoduo.arch.config.exception.RetryStrategy.d()
        L11:
            r1.strategy = r3
            r1.errMsg = r4
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xunmeng.pinduoduo.arch.config.exception.FrozenUpgradeException.<init>(com.xunmeng.pinduoduo.arch.config.exception.ErrorCode, com.xunmeng.pinduoduo.arch.config.exception.RetryStrategy, java.lang.String):void");
    }

    public static FrozenUpgradeException create(ErrorCode errorCode, RetryStrategy retryStrategy, String str) {
        if (str == null) {
            str = a.d;
        }
        return new FrozenUpgradeException(errorCode, retryStrategy, str);
    }

    public static FrozenUpgradeException create(ErrorCode errorCode) {
        return create(errorCode, RetryStrategy.d(), null);
    }

    public static FrozenUpgradeException create(ErrorCode errorCode, String str) {
        return create(errorCode, RetryStrategy.d(), str);
    }
}
