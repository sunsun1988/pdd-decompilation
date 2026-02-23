package com.xunmeng.pinduoduo.album.video.api.exception;

import com.pushsdk.a;
import com.xunmeng.pinduoduo.aop_defensor.l;
import java.util.HashMap;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class AlbumEngineException extends Exception {
    private ErrorCode code;
    private String extraMsg;
    private HashMap<String, String> payload;
    private int subCode;
    private String subMessage;

    public AlbumEngineException(ErrorCode errorCode) {
        super(errorCode.getCode() + ":" + errorCode.getErrorMsg());
        this.payload = new HashMap<>();
        this.code = errorCode;
    }

    public AlbumEngineException(ErrorCode errorCode, String str) {
        super(errorCode.getCode() + ":" + errorCode.getErrorMsg());
        this.payload = new HashMap<>();
        this.code = errorCode;
        this.extraMsg = str;
    }

    @Override // java.lang.Throwable
    public String getMessage() {
        return super.getMessage() + "," + this.extraMsg + ",\n[" + this.subCode + ":" + this.subMessage + "]\n" + this.payload.toString();
    }

    public String getPayload(String str) {
        return (String) l.L(this.payload, str);
    }

    public void putPayload(String str, String str2) {
        l.K(this.payload, str, str2);
    }

    public AlbumEngineException setSubMessage(int i) {
        this.subCode = i;
        this.subMessage = a.d;
        return this;
    }

    public AlbumEngineException setSubMessage(int i, String str) {
        this.subCode = i;
        this.subMessage = str;
        return this;
    }

    @Override // java.lang.Throwable
    public String toString() {
        return "AlbumEngineException{code=" + this.code + ", subMessage='" + this.subMessage + "', subCode=" + this.subCode + ", extraMsg='" + this.extraMsg + "', payload=" + this.payload + '}';
    }

    public AlbumEngineException setErrorMsg(String str) {
        this.extraMsg = str;
        return this;
    }

    public ErrorCode getCode() {
        return this.code;
    }

    public int getSubCode() {
        return this.subCode;
    }

    public String getSubMessage() {
        return this.subMessage;
    }
}
