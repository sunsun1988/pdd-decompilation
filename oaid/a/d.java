package com.xunmeng.pinduoduo.oaid.a;

import com.xunmeng.core.ab.AbTest;
import com.xunmeng.pinduoduo.oaid.interfaces.IDeprecatedAb;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class d implements IDeprecatedAb {

    /* renamed from: a  reason: collision with root package name */
    public static com.android.efix.a f18611a;

    @Override // com.xunmeng.pinduoduo.oaid.interfaces.IDeprecatedAb
    public boolean isFlowControl(String str, boolean z) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{str, new Byte(z ? (byte) 1 : (byte) 0)}, this, f18611a, false, 22528);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return AbTest.isTrue(str, AbTest.instance().isFlowControl(str, z));
    }
}
