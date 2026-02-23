package com.xunmeng.pinduoduo.permission.b.a;

import android.content.Context;
import android.os.Build;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class c extends com.xunmeng.pinduoduo.permission.b.d {
    @Override // com.xunmeng.pinduoduo.permission.b.d
    public int o(Context context, String str) {
        if (Build.VERSION.SDK_INT >= 29) {
            return 3;
        }
        return 1;
    }

    @Override // com.xunmeng.pinduoduo.permission.b.a
    public int e(Context context) {
        return o(context, com.xunmeng.pinduoduo.aop_defensor.l.F(context));
    }

    @Override // com.xunmeng.pinduoduo.permission.b.a
    public int a(Context context) {
        return 3;
    }

    @Override // com.xunmeng.pinduoduo.permission.b.a
    public int b(Context context) {
        return 3;
    }

    @Override // com.xunmeng.pinduoduo.permission.b.a
    public int f(Context context) {
        return 3;
    }

    @Override // com.xunmeng.pinduoduo.permission.b.a
    public int j(Context context) {
        return 1;
    }
}
