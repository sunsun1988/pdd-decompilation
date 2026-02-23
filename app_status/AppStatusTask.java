package com.xunmeng.pinduoduo.app_status;

import android.content.Context;
import com.xunmeng.pinduoduo.util.g;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class AppStatusTask implements com.xunmeng.pinduoduo.appinit.annotations.a {
    @Override // com.xunmeng.pinduoduo.appinit.annotations.a
    public void run(Context context) {
        if (!com.aimi.android.common.build.b.i()) {
            g.f();
        }
    }
}
