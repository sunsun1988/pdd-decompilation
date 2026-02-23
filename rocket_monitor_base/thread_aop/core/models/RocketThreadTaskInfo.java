package com.xunmeng.pinduoduo.rocket_monitor_base.thread_aop.core.models;

import java.io.Serializable;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class RocketThreadTaskInfo implements Serializable {
    private Object taskObj;

    public RocketThreadTaskInfo(Object obj) {
        this.taskObj = obj;
    }

    public void setTaskObj(Object obj) {
        this.taskObj = obj;
    }

    public Object getTaskObj() {
        return this.taskObj;
    }
}
