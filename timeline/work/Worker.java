package com.xunmeng.pinduoduo.timeline.work;

import android.arch.lifecycle.LiveData;
import com.xunmeng.pinduoduo.timeline.work.room.WorkSpec;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public abstract class Worker {
    protected WorkSpec mWorkSpec;

    public abstract LiveData<WorkSpec> startWork();

    public Worker(WorkSpec workSpec) {
        this.mWorkSpec = workSpec;
    }
}
