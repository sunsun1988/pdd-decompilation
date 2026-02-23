package com.xunmeng.pinduoduo.permission.b.a;

import android.content.Context;
import android.os.Build;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class b extends com.xunmeng.pinduoduo.permission.b.e {
    @Override // com.xunmeng.pinduoduo.permission.b.e
    public int b(Context context) {
        if (Build.VERSION.SDK_INT >= 29) {
            return super.b(context);
        }
        return 3;
    }
}
