package com.xunmeng.pinduoduo.chat.foundation.utils;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import com.xunmeng.pinduoduo.putils.NewBaseApplication;

/* loaded from: classes4.dex */
public final /* synthetic */ class ao implements com.xunmeng.pinduoduo.arch.foundation.a.c {

    /* renamed from: a  reason: collision with root package name */
    static final com.xunmeng.pinduoduo.arch.foundation.a.c f11362a = new ao();

    @Override // com.xunmeng.pinduoduo.arch.foundation.a.c, com.xunmeng.pinduoduo.arch.foundation.a.b
    public Object apply(Object obj) {
        Bitmap decodeResource;
        decodeResource = BitmapFactory.decodeResource(NewBaseApplication.getContext().getResources(), com.xunmeng.pinduoduo.aop_defensor.p.b((Integer) obj));
        return decodeResource;
    }

    private ao() {
    }
}
