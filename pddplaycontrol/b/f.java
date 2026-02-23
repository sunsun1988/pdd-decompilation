package com.xunmeng.pinduoduo.pddplaycontrol.b;

import android.graphics.Bitmap;
import com.xunmeng.pinduoduo.pddplaycontrol.b.a;

/* loaded from: classes5.dex */
final /* synthetic */ class f implements com.xunmeng.pdd_av_foundation.playcontrol.listener.c {
    private final a.InterfaceC0776a c;

    /* JADX INFO: Access modifiers changed from: package-private */
    public static com.xunmeng.pdd_av_foundation.playcontrol.listener.c b(a.InterfaceC0776a interfaceC0776a) {
        return new f(interfaceC0776a);
    }

    @Override // com.xunmeng.pdd_av_foundation.playcontrol.listener.c
    public void a(Bitmap bitmap) {
        this.c.a(bitmap);
    }

    private f(a.InterfaceC0776a interfaceC0776a) {
        this.c = interfaceC0776a;
    }
}
