package com.xunmeng.pinduoduo.timeline.work.room;

import android.arch.lifecycle.LiveData;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public interface a {
    long a(WorkSpec workSpec);

    int b(String str);

    LiveData<WorkSpec> c(String str);

    WorkSpec d(String str);

    WorkSpec[] e(int i);

    WorkSpec[] f();

    void g(int i, String str);

    void h(int i, String str, String str2);

    void i(String str, String str2);
}
