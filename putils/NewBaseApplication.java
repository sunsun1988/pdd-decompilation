package com.xunmeng.pinduoduo.putils;

import android.app.Application;
import android.app.PddActivityThread;
import android.content.Context;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class NewBaseApplication {

    /* renamed from: a  reason: collision with root package name */
    public static Application f19664a;
    public static Context b;

    public static Application c() {
        Application application = f19664a;
        if (application == null) {
            return PddActivityThread.getApplication();
        }
        return application;
    }

    public static Context getContext() {
        Context context = b;
        if (context == null) {
            return PddActivityThread.getApplication();
        }
        return context;
    }
}
