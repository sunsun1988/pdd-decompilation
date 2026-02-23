package com.xunmeng.pinduoduo.http.exception;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class UnexpectedCodeException extends Exception {
    private final String message;
    private final int responseCode;

    public UnexpectedCodeException(int i, String str) {
        super("Unexpected response code: " + i + ", message: " + str);
        this.responseCode = i;
        this.message = str;
    }

    @Override // java.lang.Throwable
    public String toString() {
        return "UnexpectedCodeException{responseCode=" + this.responseCode + ", message='" + this.message + "'}";
    }

    @Override // java.lang.Throwable
    public String getMessage() {
        return this.message;
    }

    public int getResponseCode() {
        return this.responseCode;
    }
}
