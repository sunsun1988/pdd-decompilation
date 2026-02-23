package com.xunmeng.pinduoduo.comment.ui.a;

import com.xunmeng.pinduoduo.comment_base.WorksTrackData;
import com.xunmeng.pinduoduo.entity.BaseMedia;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class b extends BaseMedia<b> {

    /* renamed from: a  reason: collision with root package name */
    public WorksTrackData f13686a;
    private String g;
    private long h;

    public void b(WorksTrackData worksTrackData) {
        this.f13686a = worksTrackData;
    }

    public void d(String str) {
        this.g = str;
    }

    public void f(long j) {
        this.h = j;
    }

    public String c() {
        return this.g;
    }

    public long e() {
        return this.h;
    }
}
