package com.xunmeng.pinduoduo.lego.v8.core;

import android.text.TextUtils;
import com.aimi.android.hybrid.module.AMNotification;
import com.google.devtools.build.android.desugar.runtime.ThrowableExtension;
import com.xunmeng.el.v8.core.Parser;
import java.lang.ref.SoftReference;
import java.util.ArrayList;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class t implements AMNotification.OnNotifyEventListener {

    /* renamed from: a  reason: collision with root package name */
    private final SoftReference<c> f16857a;
    private final SoftReference<g> b;
    private String c;
    private Object d;

    @Override // com.aimi.android.hybrid.module.AMNotification.OnNotifyEventListener
    public void onNotify(com.aimi.android.hybrid.b.i iVar, String str, Object obj) {
        com.xunmeng.el.v8.core.a aVar;
        try {
            c cVar = this.f16857a.get();
            g gVar = this.b.get();
            com.aimi.android.hybrid.b.i iVar2 = null;
            if (cVar != null) {
                aVar = cVar.cf();
            } else {
                aVar = null;
            }
            if (gVar != null) {
                iVar2 = gVar.u();
            }
            if (aVar != null && this.d != null && TextUtils.equals(this.c, str) && iVar2 == iVar) {
                if (cVar != null) {
                    cVar.bw().c("LegoV8.notif", 190004, "send to NotificationCenter: " + this.c);
                }
                Object obj2 = this.d;
                if (obj2 instanceof Parser.Node) {
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(com.xunmeng.el.v8.c.a.d(obj));
                    aVar.s((Parser.Node) this.d, arrayList);
                } else if (obj2 instanceof com.xunmeng.pinduoduo.m2.core.ah) {
                    aVar.x((com.xunmeng.pinduoduo.m2.core.ah) this.d, new com.xunmeng.pinduoduo.m2.core.ah[]{com.xunmeng.el.v8.c.a.e(obj)});
                }
            }
        } catch (Exception e) {
            ThrowableExtension.printStackTrace(e);
        }
    }

    public t(g gVar, c cVar, Object obj, String str) {
        this.f16857a = new SoftReference<>(cVar);
        this.b = new SoftReference<>(gVar);
        this.d = obj;
        this.c = str;
    }

    @Override // com.aimi.android.hybrid.module.AMNotification.OnNotifyEventListener
    public void onRegister(com.aimi.android.hybrid.b.i iVar, String str) {
    }

    @Override // com.aimi.android.hybrid.module.AMNotification.OnNotifyEventListener
    public void onUnregister(com.aimi.android.hybrid.b.i iVar, String str) {
    }

    @Override // com.aimi.android.hybrid.module.AMNotification.OnNotifyEventListener
    public void onSend(com.aimi.android.hybrid.b.i iVar, String str, Object obj) {
    }
}
