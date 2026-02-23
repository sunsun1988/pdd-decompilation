package com.xunmeng.pinduoduo.msg_floating.ui.view;

import android.os.Build;
import android.text.TextUtils;
import android.view.View;
import android.view.WindowManager;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.msg_base_resource.util.e;
import com.xunmeng.pinduoduo.msg_base_resource.util.f;
import com.xunmeng.pinduoduo.msg_base_resource.util.g;
import com.xunmeng.pinduoduo.msg_base_resource.util.h;
import com.xunmeng.pinduoduo.msg_floating.data.DisplayControlData;
import com.xunmeng.pinduoduo.msg_floating.data.FloatingData;
import com.xunmeng.pinduoduo.msg_floating.data.TemplateData;
import com.xunmeng.pinduoduo.msg_floating.ui.e;
import com.xunmeng.pinduoduo.putils.NewBaseApplication;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class b {

    /* renamed from: a  reason: collision with root package name */
    public e f18217a;
    public View b;
    WindowManager.LayoutParams c;
    private c h;
    private com.xunmeng.pinduoduo.msg_floating.ui.e i;

    public void d(final c cVar, DisplayControlData displayControlData, final FloatingData floatingData) {
        Logger.logI(com.pushsdk.a.d, "\u0005\u000746b\u0005\u0007%s", "0", displayControlData);
        e eVar = this.f18217a;
        if (eVar == null) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u000746c", "0");
            return;
        }
        this.h = cVar;
        boolean a2 = eVar.a();
        Logger.logI("LFS.FloatingOverlayView", "fw: %s", "0", this.f18217a);
        Logger.logI(com.pushsdk.a.d, "\u0005\u000746e\u0005\u0007%s", "0", Boolean.valueOf(a2));
        if (!a2) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u000746f", "0");
            return;
        }
        final TemplateData templateData = floatingData.getTemplateData();
        if (templateData == null) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u000746l", "0");
            return;
        }
        com.xunmeng.pinduoduo.msg_floating.ui.e eVar2 = new com.xunmeng.pinduoduo.msg_floating.ui.e(NewBaseApplication.getContext(), floatingData, this.f18217a, new e.d() { // from class: com.xunmeng.pinduoduo.msg_floating.ui.view.b.1
            @Override // com.xunmeng.pinduoduo.msg_floating.ui.e.d
            public boolean a(View view) {
                c cVar2;
                try {
                    b.this.b = view;
                    b bVar = b.this;
                    bVar.c = bVar.f(floatingData, templateData);
                    TemplateData.o(b.this.c, templateData.b());
                    boolean b = b.this.f18217a.b(view, b.this.c);
                    if (!b) {
                        com.xunmeng.pinduoduo.msg_floating.data.a.f();
                        com.xunmeng.pinduoduo.msg_floating.data.a.g();
                    }
                    if (b && (cVar2 = cVar) != null && TextUtils.equals(cVar2.c(), "ACTIVITY_TYPE")) {
                        Logger.logI(com.pushsdk.a.d, "\u0005\u0007463\u0005\u0007%s", "0", cVar);
                        cVar.d();
                    }
                    Logger.logI(com.pushsdk.a.d, "\u0005\u0007464\u0005\u0007%s\u0005\u0007%s", "0", view, Boolean.valueOf(b));
                    return b;
                } catch (Throwable th) {
                    Logger.e("LFS.FloatingOverlayView", "onCreateView exception: ", th);
                    com.xunmeng.pinduoduo.msg_floating.data.a.f();
                    return false;
                }
            }

            @Override // com.xunmeng.pinduoduo.msg_floating.ui.e.d
            public void b() {
                b.this.e();
            }

            @Override // com.xunmeng.pinduoduo.msg_floating.ui.e.d
            public void c() {
                Logger.logI(com.pushsdk.a.d, "\u0005\u000746r", "0");
            }

            @Override // com.xunmeng.pinduoduo.msg_floating.ui.e.d
            public void d(float f, float f2) {
                Logger.logI(com.pushsdk.a.d, "\u0005\u000746I", "0");
                if (com.xunmeng.pinduoduo.msg_floating.a.e.b(f, f2, floatingData) && com.xunmeng.pinduoduo.msg_floating.biz.c.t()) {
                    b.this.e();
                }
            }
        });
        this.i = eVar2;
        eVar2.o(templateData.c());
        this.i.n();
    }

    public synchronized void g() {
        Logger.logI("LFS.FloatingOverlayView", "invoke removeView: " + this.b, "0");
        View view = this.b;
        if (view != null) {
            boolean c = this.f18217a.c(view);
            this.b = null;
            if (!c) {
                h.k();
            }
        }
    }

    public void e() {
        Logger.logI(com.pushsdk.a.d, "\u0005\u000746O", "0");
        com.xunmeng.pinduoduo.msg_floating.a.e.c();
        try {
            j();
        } catch (Throwable th) {
            Logger.i("LFS.FloatingOverlayView", "performDestroy removeView exception: ", th);
        }
        try {
            if (this.h != null) {
                Logger.logI(com.pushsdk.a.d, "\u0005\u000746P", "0");
                this.h.d();
            }
        } catch (Throwable th2) {
            Logger.i("LFS.FloatingOverlayView", "performDestroy stopService exception: ", th2);
        }
    }

    public WindowManager.LayoutParams f(FloatingData floatingData, TemplateData templateData) {
        WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams();
        if (Build.VERSION.SDK_INT >= 26) {
            layoutParams.type = 2038;
        } else {
            layoutParams.type = 2002;
        }
        layoutParams.flags = 40;
        if (com.xunmeng.pinduoduo.msg_floating.biz.c.g()) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u000746Q", "0");
            layoutParams.flags |= 8192;
        }
        if (templateData.c()) {
            layoutParams.flags |= 1024;
            layoutParams.flags |= 134217728;
            layoutParams.flags |= 67108864;
        }
        layoutParams.format = 1;
        layoutParams.gravity = 51;
        if (templateData.j() > 0) {
            layoutParams.width = com.xunmeng.pinduoduo.msg_floating.a.a.a(templateData.j());
        } else {
            layoutParams.width = -1;
        }
        if (templateData.k() > 0) {
            layoutParams.height = com.xunmeng.pinduoduo.msg_floating.a.a.a(templateData.k());
        } else if (templateData.c()) {
            layoutParams.height = -1;
        } else {
            layoutParams.height = -2;
        }
        TemplateData.Margin g = templateData.g();
        if (g != null) {
            layoutParams.x = com.xunmeng.pinduoduo.msg_floating.a.a.a(g.a());
            layoutParams.y = com.xunmeng.pinduoduo.msg_floating.a.a.a(g.b());
        } else {
            layoutParams.x = 0;
            layoutParams.y = 0;
        }
        Logger.logI(com.pushsdk.a.d, "\u0005\u000746S\u0005\u0007%s", "0", layoutParams);
        return layoutParams;
    }

    public b(com.xunmeng.pinduoduo.msg_base_resource.util.e eVar) {
        this.f18217a = eVar;
    }

    private void j() {
        int F = com.xunmeng.pinduoduo.msg_floating.biz.c.F();
        Logger.logI("LFS.FloatingOverlayView", "performDestroy removeView, delay time: " + F, "0");
        if (F > 0) {
            f.a(this.c);
            this.c.dimAmount = 0.0f;
            this.f18217a.d(this.b, this.c);
            Logger.logI("LFS.FloatingOverlayView", "update layout params: " + this.c, "0");
            g.c("LFS#removeView", new Runnable() { // from class: com.xunmeng.pinduoduo.msg_floating.ui.view.b.2
                @Override // java.lang.Runnable
                public void run() {
                    Logger.logI(com.pushsdk.a.d, "\u0005\u0007460", "0");
                    b.this.g();
                }
            }, (long) F);
            return;
        }
        g();
    }
}
