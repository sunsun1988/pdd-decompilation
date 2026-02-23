package com.xunmeng.pinduoduo.timeline.manager;

import com.xunmeng.pinduoduo.timeline.photo_service.room.database.TimelinePhotoDatabase;

/* loaded from: classes6.dex */
public final /* synthetic */ class z implements com.xunmeng.pinduoduo.arch.foundation.a.c {

    /* renamed from: a  reason: collision with root package name */
    static final com.xunmeng.pinduoduo.arch.foundation.a.c f23500a = new z();

    @Override // com.xunmeng.pinduoduo.arch.foundation.a.c, com.xunmeng.pinduoduo.arch.foundation.a.b
    public Object apply(Object obj) {
        android.arch.persistence.a.b c;
        c = ((TimelinePhotoDatabase) obj).getOpenHelper().c();
        return c;
    }

    private z() {
    }
}
