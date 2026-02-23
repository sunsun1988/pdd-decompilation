package com.xunmeng.pinduoduo.chat.mall.base;

import com.xunmeng.pinduoduo.helper.NotificationHelper;
import java.util.concurrent.Callable;

/* loaded from: classes4.dex */
public final /* synthetic */ class m implements Callable {

    /* renamed from: a  reason: collision with root package name */
    static final Callable f11671a = new m();

    @Override // java.util.concurrent.Callable
    public Object call() {
        return Boolean.valueOf(NotificationHelper.a());
    }

    private m() {
    }
}
