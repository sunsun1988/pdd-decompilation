package com.xunmeng.pinduoduo.app_storage.monitor;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class FileCreateMsg {
    private final String caller;
    private final String filePath;
    private final String method;

    public FileCreateMsg(String str, String str2, String str3) {
        this.filePath = str2;
        this.method = str;
        this.caller = str3;
    }

    public String getCaller() {
        return this.caller;
    }

    public String getFilePath() {
        return this.filePath;
    }

    public String getMethod() {
        return this.method;
    }
}
