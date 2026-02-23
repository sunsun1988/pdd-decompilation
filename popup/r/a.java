package com.xunmeng.pinduoduo.popup.r;

import com.xunmeng.core.ab.AbTest;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.base.fragment.BaseFragment;
import com.xunmeng.pinduoduo.popup.j;
import java.util.HashMap;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class a {

    /* renamed from: a  reason: collision with root package name */
    public static com.android.efix.a f19462a;

    public static void b(String str) {
        if (com.android.efix.d.c(new Object[]{str}, null, f19462a, true, 10709).f1422a) {
            return;
        }
        HashMap hashMap = new HashMap();
        l.I(hashMap, "track_key", "mannual_hide_float");
        l.I(hashMap, "op", "hide_float");
        HashMap hashMap2 = new HashMap();
        l.I(hashMap2, "page_sn", str);
        Logger.logI(com.pushsdk.a.d, "\u0005\u00074uD\u0005\u0007%s\u0005\u0007%s", "0", hashMap, hashMap2);
        j.x().a(10260, hashMap, null, hashMap2, null);
    }

    public static void c(String str) {
        if (com.android.efix.d.c(new Object[]{str}, null, f19462a, true, 10710).f1422a) {
            return;
        }
        HashMap hashMap = new HashMap();
        l.I(hashMap, "track_key", "mannual_hide_float");
        l.I(hashMap, "op", "restore_float");
        HashMap hashMap2 = new HashMap();
        l.I(hashMap2, "page_sn", str);
        Logger.logI(com.pushsdk.a.d, "\u0005\u00074uD\u0005\u0007%s\u0005\u0007%s", "0", hashMap, hashMap2);
        j.x().a(10260, hashMap, null, hashMap2, null);
    }

    public static void d(final com.xunmeng.pinduoduo.popup.template.base.a aVar) {
        if (com.android.efix.d.c(new Object[]{aVar}, null, f19462a, true, 10711).f1422a || !AbTest.isTrue("ab_uni_popup_report_highlayer_with_ss_6840", true)) {
            return;
        }
        com.xunmeng.pinduoduo.operation.a.b.b().post("CommonPopupReporter#trackSS", new Runnable(aVar) { // from class: com.xunmeng.pinduoduo.popup.r.b

            /* renamed from: a  reason: collision with root package name */
            private final com.xunmeng.pinduoduo.popup.template.base.a f19463a;

            @Override // java.lang.Runnable
            public void run() {
                a.e(this.f19463a);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f19463a = aVar;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ void e(com.xunmeng.pinduoduo.popup.template.base.a aVar) {
        HashMap hashMap = new HashMap();
        l.I(hashMap, "track_key", "highlayer_with_ss");
        l.I(hashMap, "popup_name", aVar.getPopupEntity().getPopupName());
        l.I(hashMap, "render_type", aVar.getPopLayer().l().getName());
        l.I(hashMap, "page_sn", aVar.getPageSn());
        l.I(hashMap, "display_type", String.valueOf(aVar.getDisplayType()));
        HashMap hashMap2 = new HashMap();
        l.I(hashMap2, "page_sn", aVar.getPageSn());
        l.I(hashMap2, BaseFragment.EXTRA_KEY_PUSH_URL, aVar.getPopupEntity().getTemplateId());
        Logger.logI(com.pushsdk.a.d, "\u0005\u00074uD\u0005\u0007%s\u0005\u0007%s", "0", hashMap, hashMap2);
        j.x().a(10260, hashMap, null, hashMap2, null);
    }
}
