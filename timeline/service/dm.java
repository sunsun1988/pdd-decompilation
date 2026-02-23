package com.xunmeng.pinduoduo.timeline.service;

import android.view.Window;

/* loaded from: classes6.dex */
public final /* synthetic */ class dm implements com.xunmeng.pinduoduo.arch.foundation.a.c {

    /* renamed from: a  reason: collision with root package name */
    static final com.xunmeng.pinduoduo.arch.foundation.a.c f24834a = new dm();

    @Override // com.xunmeng.pinduoduo.arch.foundation.a.c, com.xunmeng.pinduoduo.arch.foundation.a.b
    public Object apply(Object obj) {
        return ((Window) obj).peekDecorView();
    }

    private dm() {
    }
}
