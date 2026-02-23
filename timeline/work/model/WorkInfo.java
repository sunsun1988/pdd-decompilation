package com.xunmeng.pinduoduo.timeline.work.model;

import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.arch.foundation.b.e;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class WorkInfo {
    private String id;
    private String input;
    private String output;
    private int state;

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        WorkInfo workInfo = (WorkInfo) obj;
        if (this.state != workInfo.state) {
            return false;
        }
        return e.c(this.id, workInfo.id);
    }

    public int hashCode() {
        int i;
        String str = this.id;
        if (str != null) {
            i = l.i(str);
        } else {
            i = 0;
        }
        return (i * 31) + this.state;
    }

    public WorkInfo(String str) {
        this.id = str;
    }

    public WorkInfo(String str, int i, String str2, String str3) {
        this.id = str;
        this.state = i;
        this.input = str2;
        this.output = str3;
    }

    public void setId(String str) {
        this.id = str;
    }

    public void setInput(String str) {
        this.input = str;
    }

    public void setOutput(String str) {
        this.output = str;
    }

    public void setState(int i) {
        this.state = i;
    }

    public WorkInfo() {
    }

    public String getId() {
        return this.id;
    }

    public String getInput() {
        return this.input;
    }

    public String getOutput() {
        return this.output;
    }

    public int getState() {
        return this.state;
    }
}
