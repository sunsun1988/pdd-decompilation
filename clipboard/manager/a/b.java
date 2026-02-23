package com.xunmeng.pinduoduo.clipboard.manager.a;

import android.text.TextUtils;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.basekit.commonutil.MD5Utils;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class b extends a {
    public static final b d = new b();

    @Override // com.xunmeng.pinduoduo.clipboard.manager.a.a
    protected boolean a(com.xunmeng.pinduoduo.clipboard.a aVar) {
        return (aVar == null || aVar.i() == null) ? false : true;
    }

    @Override // com.xunmeng.pinduoduo.clipboard.manager.a.a
    protected com.xunmeng.pinduoduo.clipboard.a b(com.xunmeng.pinduoduo.clipboard.a aVar) {
        if (aVar == null) {
            return null;
        }
        if (!e(aVar)) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u000735u", "0");
            aVar.j(null);
        }
        return aVar;
    }

    private boolean e(com.xunmeng.pinduoduo.clipboard.a aVar) {
        String i = aVar.i();
        if (TextUtils.isEmpty(i)) {
            return false;
        }
        String d2 = c.d(i);
        String digest = MD5Utils.digest(i);
        if (TextUtils.isEmpty(d2)) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u000735N", "0");
            return false;
        } else if (TextUtils.isEmpty(digest)) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u000735O", "0");
            return false;
        } else {
            aVar.j(d2);
            aVar.f13330a = digest;
            aVar.b = l.m(i);
            return true;
        }
    }

    private b() {
    }
}
