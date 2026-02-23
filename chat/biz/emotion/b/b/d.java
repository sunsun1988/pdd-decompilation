package com.xunmeng.pinduoduo.chat.biz.emotion.b.b;

import android.text.TextUtils;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.chat.api.foundation.m;
import com.xunmeng.pinduoduo.chat.unifylayer.dcenter.impl.mall.submsg.GifMessage;
import com.xunmeng.pinduoduo.deprecated.chat.entity.GifPack;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class d {
    private Map<String, GifPack> e;

    /* compiled from: Pdd */
    /* loaded from: classes3.dex */
    private static class a {

        /* renamed from: a  reason: collision with root package name */
        public static final d f9120a = new d();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ boolean d(GifMessage gifMessage) {
        if (gifMessage != null) {
            return true;
        }
        return false;
    }

    private d() {
        this.e = new ConcurrentHashMap();
    }

    private void f(GifPack gifPack) {
        m.a.a(gifPack).h(e.b).n(f.f9121a).m(g.f9122a);
    }

    public List<GifPack.GifGroup> b(String str) {
        if (!TextUtils.isEmpty(str)) {
            if (!this.e.containsKey(str)) {
                synchronized (this) {
                    if (!this.e.containsKey(str)) {
                        String y = com.xunmeng.pinduoduo.apollo.a.l().y(str, com.pushsdk.a.d);
                        if (!TextUtils.isEmpty(y)) {
                            PLog.logI(com.pushsdk.a.d, "\u0005\u00072R3\u0005\u0007%s\u0005\u0007%s", "0", str, y);
                            GifPack gifPack = (GifPack) com.xunmeng.pinduoduo.chat.api.foundation.f.a(y, GifPack.class);
                            if (gifPack != null) {
                                f(gifPack);
                                l.I(this.e, str, gifPack);
                                return gifPack.getGroup();
                            }
                        }
                    }
                }
            } else {
                GifPack gifPack2 = (GifPack) l.h(this.e, str);
                if (gifPack2 != null) {
                    return gifPack2.getGroup();
                }
            }
        }
        return com.xunmeng.pinduoduo.chat.biz.emotion.b.b.a.a().b();
    }

    public static d a() {
        return a.f9120a;
    }
}
