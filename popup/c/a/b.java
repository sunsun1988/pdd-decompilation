package com.xunmeng.pinduoduo.popup.c.a;

import android.net.Uri;
import android.os.Build;
import android.text.TextUtils;
import com.aimi.android.common.callback.ICommonCallBack;
import com.google.devtools.build.android.desugar.runtime.ThrowableExtension;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.aop_defensor.k;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.api_router.interfaces.RouterService;
import com.xunmeng.pinduoduo.clipboard.f;
import com.xunmeng.pinduoduo.clipboard.manager.i;
import com.xunmeng.pinduoduo.helper.NotificationHelper;
import com.xunmeng.pinduoduo.popup.entity.PopupEntity;
import com.xunmeng.pinduoduo.popup.u.g;
import com.xunmeng.pinduoduo.util.ac;
import org.json.JSONException;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class b implements a {
    public volatile com.xunmeng.pinduoduo.popup.c.c.b g;
    private final i k = new i() { // from class: com.xunmeng.pinduoduo.popup.c.a.b.3
        @Override // com.xunmeng.pinduoduo.clipboard.manager.i
        public void b(com.xunmeng.pinduoduo.clipboard.a aVar) {
            if (com.xunmeng.pinduoduo.aa.a.a().d()) {
                com.xunmeng.pinduoduo.popup.c.c.b bVar = b.this.g;
                if (bVar != null && !bVar.c()) {
                    bVar.a();
                }
                Logger.logI(com.pushsdk.a.d, "\u0005\u00074r1", "0");
            }
        }
    };

    private e m() {
        String str;
        String lastDeeplink = RouterService.getInstance().getLastDeeplink(1);
        if (TextUtils.isEmpty(lastDeeplink)) {
            return null;
        }
        try {
            str = Uri.parse(lastDeeplink).getQueryParameter("_p_mcode");
        } catch (Throwable th) {
            Logger.e("UniPopup.ClipboardCipherBiz", "error when parse deeplink", th);
            str = null;
        }
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        Logger.logI("UniPopup.ClipboardCipherBiz", "get valid cipher from deeplink : " + lastDeeplink, "0");
        return com.xunmeng.pinduoduo.popup.u.d.k(new com.xunmeng.pinduoduo.popup.d.b.a(str));
    }

    @Override // com.xunmeng.pinduoduo.popup.c.a.a
    public void b(final ICommonCallBack<e> iCommonCallBack) {
        Logger.logI(com.pushsdk.a.d, "\u0005\u00074r4", "0");
        e m = m();
        if (m != null) {
            iCommonCallBack.invoke(0, m);
            return;
        }
        final com.xunmeng.pinduoduo.clipboard.manager.d dVar = new com.xunmeng.pinduoduo.clipboard.manager.d(this, iCommonCallBack) { // from class: com.xunmeng.pinduoduo.popup.c.a.c

            /* renamed from: a  reason: collision with root package name */
            private final b f19387a;
            private final ICommonCallBack b;

            @Override // com.xunmeng.pinduoduo.clipboard.manager.d
            public void c(com.xunmeng.pinduoduo.clipboard.a aVar) {
                this.f19387a.j(this.b, aVar);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f19387a = this;
                this.b = iCommonCallBack;
            }
        };
        final Runnable runnable = new Runnable(dVar) { // from class: com.xunmeng.pinduoduo.popup.c.a.d

            /* renamed from: a  reason: collision with root package name */
            private final com.xunmeng.pinduoduo.clipboard.manager.d f19388a;

            @Override // java.lang.Runnable
            public void run() {
                g.b(com.xunmeng.pinduoduo.popup.d.a.b.a().b(), this.f19388a);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f19388a = dVar;
            }
        };
        if (f.l()) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00074r5", "0");
            runnable.run();
            return;
        }
        Logger.logI(com.pushsdk.a.d, "\u0005\u00074r6", "0");
        f.m(new com.xunmeng.pinduoduo.clipboard.c.a() { // from class: com.xunmeng.pinduoduo.popup.c.a.b.2
            @Override // com.xunmeng.pinduoduo.clipboard.c.a
            public void a(boolean z) {
                if (z) {
                    Logger.logI(com.pushsdk.a.d, "\u0005\u00074r7", "0");
                    runnable.run();
                } else {
                    Logger.logI(com.pushsdk.a.d, "\u0005\u00074rL", "0");
                    iCommonCallBack.invoke(0, new e());
                }
                f.n(this);
            }
        });
    }

    @Override // com.xunmeng.pinduoduo.popup.c.a.a
    public boolean c() {
        if (Build.VERSION.SDK_INT < 29 && f.l()) {
            return true;
        }
        return false;
    }

    public void h() {
        com.xunmeng.pinduoduo.popup.c.c.b bVar = this.g;
        this.g = null;
        if (bVar != null) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00074rK", "0");
            bVar.b();
        }
    }

    public b() {
        com.xunmeng.pinduoduo.aa.a.a().f(new com.xunmeng.pinduoduo.aa.b() { // from class: com.xunmeng.pinduoduo.popup.c.a.b.1
            @Override // com.xunmeng.pinduoduo.aa.b
            public void m_() {
                super.m_();
                b.this.h();
                b.this.g = new com.xunmeng.pinduoduo.popup.c.c.b();
            }

            @Override // com.xunmeng.pinduoduo.aa.b
            public void n_() {
                super.n_();
                b.this.h();
            }
        });
    }

    private String l(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            return k.a(str).optString("business_id", null);
        } catch (JSONException e) {
            ThrowableExtension.printStackTrace(e);
            return null;
        }
    }

    @Override // com.xunmeng.pinduoduo.popup.c.a.a
    public e a() {
        e m = m();
        if (m != null) {
            return m;
        }
        com.xunmeng.pinduoduo.popup.d.b.a d = g.d(g.a(com.xunmeng.pinduoduo.popup.d.a.b.a().b()));
        Logger.logI(com.pushsdk.a.d, "\u0005\u00074qp\u0005\u0007%s", "0", d);
        if (!ac.d(d.g())) {
            h();
        } else {
            f.j(this.k, new com.xunmeng.pinduoduo.clipboard.d(), "uni_popup_caller");
        }
        if (com.xunmeng.pinduoduo.popup.u.d.f(d.i())) {
            com.xunmeng.pinduoduo.popup.u.d.a();
            return new e();
        }
        return com.xunmeng.pinduoduo.popup.u.d.m(d, true);
    }

    @Override // com.xunmeng.pinduoduo.popup.c.a.a
    public void f(e eVar, PopupEntity popupEntity) {
        if (!com.xunmeng.pinduoduo.popup.u.d.j(popupEntity)) {
            Logger.logV(com.pushsdk.a.d, "\u0005\u00074r8", "0");
            return;
        }
        if (!TextUtils.isEmpty(popupEntity.getData())) {
            NotificationHelper.f(l(popupEntity.getData()));
        }
        String str = (String) l.h(popupEntity.getPopupRequest().z(), "clipboard_raw_text_md5");
        Logger.logI(com.pushsdk.a.d, "\u0005\u00074r9\u0005\u0007%s\u0005\u0007%s", "0", (String) l.h(popupEntity.getPopupRequest().z(), "clipboard_raw_text"), str);
        com.xunmeng.pinduoduo.popup.network.b popupRequest = popupEntity.getPopupRequest();
        if (!TextUtils.isEmpty(str)) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00074rJ", "0");
            com.xunmeng.pinduoduo.popup.u.d.b(str, popupRequest.m());
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void j(ICommonCallBack iCommonCallBack, com.xunmeng.pinduoduo.clipboard.a aVar) {
        com.xunmeng.pinduoduo.popup.d.b.a d = g.d(aVar);
        Logger.logI(com.pushsdk.a.d, "\u0005\u00074rM\u0005\u0007%s", "0", d);
        if (!ac.d(d.g())) {
            h();
        } else {
            f.j(this.k, new com.xunmeng.pinduoduo.clipboard.d(), "uni_popup_caller");
        }
        if (com.xunmeng.pinduoduo.popup.u.d.f(d.i())) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00074rN", "0");
            com.xunmeng.pinduoduo.popup.u.d.a();
            iCommonCallBack.invoke(0, new e());
            return;
        }
        Logger.logI(com.pushsdk.a.d, "\u0005\u00074sp", "0");
        iCommonCallBack.invoke(0, com.xunmeng.pinduoduo.popup.u.d.m(d, true));
    }

    @Override // com.xunmeng.pinduoduo.popup.c.a.a
    public int d() {
        return 0;
    }

    @Override // com.xunmeng.pinduoduo.popup.c.a.a
    public String e() {
        return "pdd_clipboard_cipher";
    }
}
