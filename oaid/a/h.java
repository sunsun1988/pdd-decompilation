package com.xunmeng.pinduoduo.oaid.a;

import com.xunmeng.pinduoduo.oaid.interfaces.IMarketPresentUtils;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class h implements IMarketPresentUtils {

    /* renamed from: a  reason: collision with root package name */
    public static com.android.efix.a f18613a;

    @Override // com.xunmeng.pinduoduo.oaid.interfaces.IMarketPresentUtils
    public boolean isEnable() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, f18613a, false, 10127);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return com.xunmeng.pinduoduo.market_activity_service.a.a();
    }
}
