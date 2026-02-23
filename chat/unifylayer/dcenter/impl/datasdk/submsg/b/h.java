package com.xunmeng.pinduoduo.chat.unifylayer.dcenter.impl.datasdk.submsg.b;

import com.tencent.mars.xlog.PLog;
import com.xunmeng.pdd_av_foundation.av_converter.controller.VideoMakerBuilder;
import com.xunmeng.pinduoduo.dynamic_so.d;
import com.xunmeng.pinduoduo.dynamic_so.v;
import java.util.List;

/* loaded from: classes4.dex */
public final /* synthetic */ class h implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    static final Runnable f13061a = new h();

    private h() {
    }

    @Override // java.lang.Runnable
    public void run() {
        com.xunmeng.pinduoduo.dynamic_so.d.h(VideoMakerBuilder.getSoListNeeded(), new d.a() { // from class: com.xunmeng.pinduoduo.chat.unifylayer.dcenter.impl.datasdk.submsg.b.b.4
            @Override // com.xunmeng.pinduoduo.dynamic_so.d.a
            public void onFailed(String str, String str2) {
                PLog.logI(com.pushsdk.a.d, "\u0005\u0007341\u0005\u0007%s\u0005\u0007%s", "0", str, str2);
            }

            @Override // com.xunmeng.pinduoduo.dynamic_so.d.a
            public void onReady(String str) {
                PLog.logI(com.pushsdk.a.d, "\u0005\u0007340\u0005\u0007%s", "0", str);
            }

            @Override // com.xunmeng.pinduoduo.dynamic_so.d.a
            public void onLocalSoCheckEnd(boolean z, List list) {
                v.a(this, z, list);
            }
        });
    }
}
