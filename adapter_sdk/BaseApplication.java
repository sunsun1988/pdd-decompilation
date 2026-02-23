package com.xunmeng.pinduoduo.adapter_sdk;

import android.app.Application;
import android.content.Context;
import com.xunmeng.pinduoduo.putils.NewBaseApplication;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class BaseApplication {
    public static Application getApplication() {
        return NewBaseApplication.c();
    }

    public static Context getContext() {
        return NewBaseApplication.getContext();
    }
}
