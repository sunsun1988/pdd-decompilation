package com.xunmeng.pinduoduo.comment.model;

import com.xunmeng.pinduoduo.comment_base.WorksTrackData;
import com.xunmeng.pinduoduo.entity.BaseMedia;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class f extends BaseMedia<f> {
    private boolean e;
    private String f;
    private WorksTrackData g;

    public void a(boolean z) {
        this.e = z;
    }

    public void c(String str) {
        this.f = str;
    }

    public void d(WorksTrackData worksTrackData) {
        this.g = worksTrackData;
    }

    public String b() {
        return this.f;
    }
}
