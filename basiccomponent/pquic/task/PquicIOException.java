package com.xunmeng.pinduoduo.basiccomponent.pquic.task;

import java.io.IOException;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class PquicIOException extends IOException {
    private final long code;
    private final String errorMsg;

    @Override // java.lang.Throwable
    public String toString() {
        StringBuffer stringBuffer = new StringBuffer("PquicIOException{");
        stringBuffer.append("code=");
        stringBuffer.append(this.code);
        stringBuffer.append(", errorMsg='");
        stringBuffer.append(this.errorMsg);
        stringBuffer.append('\'');
        stringBuffer.append('}');
        return stringBuffer.toString();
    }

    public PquicIOException(long j, String str) {
        super(str);
        this.code = j;
        this.errorMsg = str;
    }

    public long getCode() {
        return this.code;
    }

    public String getErrorMsg() {
        return this.errorMsg;
    }
}
