package com.xunmeng.pinduoduo.shake.e;

import android.util.Pair;
import com.xunmeng.pinduoduo.shake.activity.ShakeActivity;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class a implements b {
    @Override // com.xunmeng.pinduoduo.shake.e.b
    public Pair<Boolean, String> a(ShakeActivity shakeActivity, c cVar) {
        if (shakeActivity.h() != null) {
            return new Pair<>(false, "already has a shake popup");
        }
        return cVar.b(shakeActivity);
    }
}
