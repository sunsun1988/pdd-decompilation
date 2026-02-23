package com.xunmeng.pinduoduo.fix.app;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class ActivityThreadFixMessage {
    public int msg_id;
    private String msg_name;

    public ActivityThreadFixMessage(int i, String str) {
        this.msg_id = i;
        this.msg_name = str;
    }

    public String getMsgName() {
        return this.msg_name;
    }
}
