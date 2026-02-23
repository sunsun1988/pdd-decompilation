package com.xunmeng.pinduoduo.popup.cipher;

import android.app.Activity;
import android.os.SystemClock;
import android.text.TextUtils;
import com.aimi.android.common.util.p;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.aa.b;
import com.xunmeng.pinduoduo.base.activity.BaseActivity;
import com.xunmeng.pinduoduo.interfaces.n;
import com.xunmeng.pinduoduo.popup.base.PopupState;
import com.xunmeng.pinduoduo.popup.base.c;
import com.xunmeng.pinduoduo.popup.base.f;
import com.xunmeng.pinduoduo.popup.entity.PopupEntity;
import com.xunmeng.pinduoduo.popup.highlayer.model.ForwardModel;
import com.xunmeng.pinduoduo.popup.i.e;
import com.xunmeng.pinduoduo.popup.j;
import com.xunmeng.pinduoduo.popup.template.base.k;
import com.xunmeng.pinduoduo.popup.template.base.l;
import com.xunmeng.pinduoduo.popup.template.base.m;
import com.xunmeng.pinduoduo.popup.template.cipher.CipherJumpDirectTemplate;
import com.xunmeng.pinduoduo.popup.template.cipher.CipherPopupDataEntity;
import com.xunmeng.pinduoduo.popup.u.d;
import java.util.HashMap;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class a extends k {
    private String e;
    private CipherPopupDataEntity f;
    private volatile boolean g;
    private volatile boolean h;
    private volatile boolean i;
    private int j;
    private b k;
    private final l l;

    private com.xunmeng.pinduoduo.popup.template.base.a m(Activity activity) {
        com.xunmeng.pinduoduo.popup.template.base.a aVar = null;
        if (activity == null) {
            return null;
        }
        PLog.logI(com.pushsdk.a.d, "\u0005\u00074sk", "0");
        String styleId = this.f.getStyleId();
        if (this.f.getJumpDirect() == 1) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00074sl", "0");
            aVar = new CipherJumpDirectTemplate(this.popupEntity);
        } else if (d.d(styleId)) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00074sm", "0");
            this.popupEntity.setRenderId(4);
            this.popupEntity.setTemplateId("app_cipher_popup.html");
            aVar = new com.xunmeng.pinduoduo.popup.template.highlayer.a(this.popupEntity);
        } else {
            Class cls = (Class) com.xunmeng.pinduoduo.aop_defensor.l.h(com.xunmeng.pinduoduo.popup.b.a.f19379a, styleId);
            if (cls != null) {
                try {
                    aVar = (com.xunmeng.pinduoduo.popup.template.base.a) cls.getConstructor(PopupEntity.class).newInstance(this.popupEntity);
                } catch (Exception e) {
                    f.b("CipherTemplate", e, this.popupEntity);
                    Logger.logE(com.pushsdk.a.d, "\u0005\u00074su", "0");
                }
            }
        }
        if (aVar == null) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00074sv", "0");
            this.popupEntity.setRenderId(4);
            this.popupEntity.setTemplateId("app_cipher_popup.html");
            aVar = new com.xunmeng.pinduoduo.popup.template.highlayer.a(this.popupEntity);
        } else {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00074t3", "0");
        }
        if (aVar instanceof com.xunmeng.pinduoduo.popup.template.cipher.a) {
            com.xunmeng.pinduoduo.popup.template.cipher.a aVar2 = (com.xunmeng.pinduoduo.popup.template.cipher.a) aVar;
            aVar2.setParentTemplate(this);
            aVar2.setCipherRawText(this.e);
        } else {
            ((com.xunmeng.pinduoduo.popup.template.highlayer.a) aVar).setParentTemplate(this);
        }
        aVar.build(new com.xunmeng.pinduoduo.popup.i.b(activity), this.popupEntity, this.dataEntity);
        aVar.addTemplateListener(this.l);
        return aVar;
    }

    @Override // com.xunmeng.pinduoduo.popup.template.base.a
    public void dismiss(boolean z) {
        Logger.logV(com.pushsdk.a.d, "\u0005\u00074t4\u0005\u0007%s", "0", Boolean.valueOf(z));
        realDismiss();
    }

    /* compiled from: Pdd */
    /* renamed from: com.xunmeng.pinduoduo.popup.cipher.a$3  reason: invalid class name */
    /* loaded from: classes5.dex */
    static /* synthetic */ class AnonymousClass3 {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f19398a;

        static {
            int[] iArr = new int[PopupState.values().length];
            f19398a = iArr;
            try {
                iArr[PopupState.LOADING.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f19398a[PopupState.IMPRN.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f19398a[PopupState.DISMISSED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    private boolean n(Activity activity) {
        if (activity != null && !activity.isFinishing()) {
            return true;
        }
        return false;
    }

    private void o() {
        for (com.xunmeng.pinduoduo.popup.template.base.a aVar : this.v.values()) {
            if (aVar != null) {
                PLog.logI(com.pushsdk.a.d, "\u0005\u00074tL", "0");
                if (aVar.getPopupState() != PopupState.DISMISSED) {
                    aVar.dismiss();
                }
            }
        }
    }

    @Override // com.xunmeng.pinduoduo.popup.template.base.a, com.xunmeng.pinduoduo.popup.base.c
    public void build(e eVar, PopupEntity popupEntity, n nVar) {
        this.popupTemplateHost = eVar;
        this.dataEntity = nVar;
        this.statJson = new JSONObject();
        if (!TextUtils.isEmpty(popupEntity.getStatData())) {
            try {
                this.statJson = com.xunmeng.pinduoduo.aop_defensor.k.a(popupEntity.getStatData());
            } catch (JSONException unused) {
            }
        }
        this.f = (CipherPopupDataEntity) nVar;
        j.c().h(this);
    }

    @Override // com.xunmeng.pinduoduo.popup.template.base.a, com.xunmeng.pinduoduo.popup.base.c
    public void load() {
        if (this.g) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00074rf", "0");
            return;
        }
        Logger.logI("CipherTemplate", "load", "0");
        this.g = true;
        lambda$moveToState$2$AbstractPopupTemplate(PopupState.LOADING);
        com.xunmeng.pinduoduo.aa.a.a().f(this.k);
        a(com.xunmeng.pinduoduo.aa.a.a().b());
    }

    @Override // com.xunmeng.pinduoduo.popup.template.base.a
    public boolean onTemplateBackPressed() {
        com.xunmeng.pinduoduo.popup.template.base.a aVar = (com.xunmeng.pinduoduo.popup.template.base.a) com.xunmeng.pinduoduo.aop_defensor.l.h(this.v, com.xunmeng.pinduoduo.aa.a.a().b());
        if (aVar != null) {
            return aVar.onBackPressed();
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.xunmeng.pinduoduo.popup.template.base.a
    public void realDismiss() {
        if (this.h) {
            PLog.logI(com.pushsdk.a.d, "\u0005\u00074tj", "0");
            return;
        }
        Logger.logI(com.pushsdk.a.d, "\u0005\u00074tk", "0");
        this.h = true;
        com.xunmeng.pinduoduo.aa.a.a().g(this.k);
        o();
        lambda$moveToState$2$AbstractPopupTemplate(PopupState.DISMISSED);
    }

    @Override // com.xunmeng.pinduoduo.popup.template.base.a, com.xunmeng.pinduoduo.popup.base.c
    public void setCoordinatorVisibility(boolean z) {
        this.i = z;
        com.xunmeng.pinduoduo.popup.template.base.a aVar = (com.xunmeng.pinduoduo.popup.template.base.a) com.xunmeng.pinduoduo.aop_defensor.l.h(this.v, com.xunmeng.pinduoduo.aa.a.a().b());
        if (aVar != null) {
            aVar.setCoordinatorVisibility(z);
        }
    }

    public a(PopupEntity popupEntity) {
        super(popupEntity);
        this.e = com.pushsdk.a.d;
        this.g = false;
        this.h = false;
        this.i = true;
        this.j = 0;
        this.k = new b() { // from class: com.xunmeng.pinduoduo.popup.cipher.a.1
            @Override // com.xunmeng.pinduoduo.aa.b, com.xunmeng.pinduoduo.a.b, android.app.Application.ActivityLifecycleCallbacks
            public void onActivityStarted(Activity activity) {
                long elapsedRealtime = SystemClock.elapsedRealtime();
                PLog.logI(com.pushsdk.a.d, "\u0005\u00074rC", "0");
                a.this.a(activity);
                long elapsedRealtime2 = SystemClock.elapsedRealtime();
                HashMap hashMap = new HashMap();
                com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "cipher_template_activity_start", Long.valueOf(elapsedRealtime2 - elapsedRealtime));
                p.e("cipher_template_time_cost", null, hashMap);
            }
        };
        this.l = new l() { // from class: com.xunmeng.pinduoduo.popup.cipher.a.2
            private boolean j = false;

            @Override // com.xunmeng.pinduoduo.popup.template.base.l
            public void g(c cVar, PopupState popupState, PopupState popupState2) {
                Logger.logI(com.pushsdk.a.d, "\u0005\u00074rw\u0005\u0007%s\u0005\u0007%s", "0", popupState, popupState2);
                int i = AnonymousClass3.f19398a[popupState2.ordinal()];
                if (i != 2) {
                    if (i == 3) {
                        a.this.dismiss(true);
                    }
                } else if (!this.j) {
                    a.this.lambda$moveToState$2$AbstractPopupTemplate(PopupState.IMPRN);
                    this.j = true;
                }
            }

            @Override // com.xunmeng.pinduoduo.popup.template.base.l
            public void b(c cVar, ForwardModel forwardModel) {
                a.this.onClickConfirm(forwardModel);
            }

            @Override // com.xunmeng.pinduoduo.popup.template.base.l
            public void c(c cVar, int i) {
                a.this.onClickDismiss(i);
            }

            @Override // com.xunmeng.pinduoduo.popup.template.base.l
            public void d(c cVar, boolean z, int i) {
                m.g(this, cVar, z, i);
            }

            @Override // com.xunmeng.pinduoduo.popup.template.base.l
            public void f(c cVar, int i, String str) {
                m.d(this, cVar, i, str);
            }

            @Override // com.xunmeng.pinduoduo.popup.template.base.l
            public void i(c cVar, String str, String str2) {
                m.h(this, cVar, str, str2);
            }

            @Override // com.xunmeng.pinduoduo.popup.template.base.l
            public void h(c cVar) {
                m.f(this, cVar);
            }

            @Override // com.xunmeng.pinduoduo.popup.template.base.l
            public void e(c cVar, boolean z) {
                m.c(this, cVar, z);
            }
        };
    }

    public void a(Activity activity) {
        if (!n(activity)) {
            PLog.logI(com.pushsdk.a.d, "\u0005\u00074rE", "0");
        } else if (activity instanceof com.xunmeng.pinduoduo.base.activity.a) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00074rF", "0");
        } else if (activity instanceof com.aimi.android.common.interfaces.a) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00074rG\u0005\u0007%s", "0", activity.getClass().getName());
        } else if (getPopupState() == PopupState.DISMISSED) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00074rS", "0");
        } else if (!(activity instanceof BaseActivity)) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00074sh\u0005\u0007%s", "0", activity.getClass().getName());
        } else if (com.xunmeng.pinduoduo.aop_defensor.l.h(this.v, activity) != null) {
            PLog.logI(com.pushsdk.a.d, "\u0005\u00074si", "0");
        } else {
            com.xunmeng.pinduoduo.popup.template.base.a m = m(activity);
            if (m == null) {
                return;
            }
            m.setCoordinatorVisibility(this.i);
            PLog.logI(com.pushsdk.a.d, "\u0005\u00074sj", "0");
            com.xunmeng.pinduoduo.aop_defensor.l.I(this.v, activity, m);
            m.load();
        }
    }

    public void b(String str) {
        this.e = str;
    }

    @Override // com.xunmeng.pinduoduo.popup.template.base.a
    public Class<? extends n> getSupportDataEntityClazz() {
        return CipherPopupDataEntity.class;
    }
}
