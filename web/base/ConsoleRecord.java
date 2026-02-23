package com.xunmeng.pinduoduo.web.base;

import java.io.Serializable;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class ConsoleRecord implements Serializable {
    private String level;
    private int line;
    private String message;
    private long time = System.currentTimeMillis();

    public ConsoleRecord(String str, String str2, int i) {
        this.message = str;
        this.level = str2;
        this.line = i;
    }

    public void setLevel(String str) {
        this.level = str;
    }

    public void setLine(int i) {
        this.line = i;
    }

    public void setMessage(String str) {
        this.message = str;
    }

    public void setTime(long j) {
        this.time = j;
    }

    public String getLevel() {
        return this.level;
    }

    public int getLine() {
        return this.line;
    }

    public String getMessage() {
        return this.message;
    }

    public long getTime() {
        return this.time;
    }
}
