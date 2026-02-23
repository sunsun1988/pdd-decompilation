package com.xunmeng.pinduoduo.net_base.hera.exception;

import java.io.IOException;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class ErrorCodeIOException extends IOException {
    int code;

    public ErrorCodeIOException(String str, int i) {
        super(str);
        this.code = 0;
        this.code = i;
    }

    public int getCode() {
        return this.code;
    }
}
