package com.xunmeng.pinduoduo.vita.patch.exception;

import java.io.IOException;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class VitaPatchIOException extends Exception {
    public String curFileName;
    public long curFileSize;
    public String securityKey;
    public int securityLevel;

    public VitaPatchIOException(IOException iOException, String str, long j, int i, String str2) {
        super(iOException);
        this.curFileName = str;
        this.curFileSize = j;
        this.securityLevel = i;
        this.securityKey = str2;
    }
}
