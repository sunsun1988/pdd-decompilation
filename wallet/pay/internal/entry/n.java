package com.xunmeng.pinduoduo.wallet.pay.internal.entry;

import android.app.Activity;
import com.google.gson.JsonElement;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.basekit.util.JSONFormatUtils;
import com.xunmeng.pinduoduo.popup.base.PopupState;
import com.xunmeng.pinduoduo.wallet.common.util.p;
import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class n extends com.xunmeng.pinduoduo.popup.highlayer.e implements com.xunmeng.pinduoduo.popup.highlayer.a.a {
    private final a l;
    private com.xunmeng.pinduoduo.wallet.pay.internal.data.c m;
    private boolean n = false;

    /* compiled from: Pdd */
    /* loaded from: classes6.dex */
    public interface a {
        void b();

        void c();

        void d(int i, String str);
    }

    @Override // com.xunmeng.pinduoduo.popup.highlayer.e
    public void b(com.xunmeng.pinduoduo.popup.highlayer.a aVar, int i, String str) {
        Logger.logE(com.pushsdk.a.d, "\u0005\u00075M1\u0005\u0007%s\u0005\u0007%s", "0", Integer.valueOf(i), str);
        this.l.c();
    }

    @Override // com.xunmeng.pinduoduo.popup.highlayer.e
    public void e(com.xunmeng.pinduoduo.popup.highlayer.a aVar, PopupState popupState, PopupState popupState2) {
        Logger.logI(com.pushsdk.a.d, "\u0005\u00075M2\u0005\u0007%s\u0005\u0007%s", "0", popupState, popupState2);
        int b = com.xunmeng.pinduoduo.aop_defensor.l.b(AnonymousClass1.f25838a, popupState2.ordinal());
        if (b != 1) {
            if (b == 2) {
                o(aVar);
                return;
            }
            return;
        }
        this.l.b();
    }

    /* compiled from: Pdd */
    /* renamed from: com.xunmeng.pinduoduo.wallet.pay.internal.entry.n$1  reason: invalid class name */
    /* loaded from: classes6.dex */
    static /* synthetic */ class AnonymousClass1 {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f25838a;

        static {
            int[] iArr = new int[PopupState.values().length];
            f25838a = iArr;
            try {
                iArr[PopupState.IMPRN.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f25838a[PopupState.DISMISSED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    private void o(com.xunmeng.pinduoduo.popup.highlayer.a aVar) {
        Integer num;
        JsonElement jsonElement;
        JsonElement jsonElement2;
        Object obj;
        int i = 0;
        String str = null;
        if (this.m == null) {
            if (aVar != null) {
                obj = aVar.getCompleteResult();
            } else {
                obj = null;
            }
            Logger.logI(com.pushsdk.a.d, "\u0005\u00075Mj\u0005\u0007%s", "0", obj);
            if (obj instanceof JSONObject) {
                this.m = (com.xunmeng.pinduoduo.wallet.pay.internal.data.c) JSONFormatUtils.fromJson((JSONObject) obj, com.xunmeng.pinduoduo.wallet.pay.internal.data.c.class);
            }
        }
        Object[] objArr = new Object[2];
        com.xunmeng.pinduoduo.wallet.pay.internal.data.c cVar = this.m;
        if (cVar != null) {
            num = Integer.valueOf(cVar.f25824a);
        } else {
            num = null;
        }
        objArr[0] = num;
        com.xunmeng.pinduoduo.wallet.pay.internal.data.c cVar2 = this.m;
        if (cVar2 != null) {
            jsonElement = cVar2.b;
        } else {
            jsonElement = null;
        }
        objArr[1] = jsonElement;
        Logger.logI("DDPay.PayHighLayerHelperV2", "[onDismiss] type: %s, param: %s", "0", objArr);
        if (this.n) {
            Logger.logW(com.pushsdk.a.d, "\u0005\u00075MF", "0");
            return;
        }
        this.n = true;
        com.xunmeng.pinduoduo.wallet.pay.internal.data.c cVar3 = this.m;
        if (cVar3 != null) {
            i = cVar3.f25824a;
        }
        com.xunmeng.pinduoduo.wallet.pay.internal.data.c cVar4 = this.m;
        if (cVar4 != null) {
            jsonElement2 = cVar4.b;
        } else {
            jsonElement2 = null;
        }
        if (jsonElement2 != null) {
            str = jsonElement2.toString();
        }
        this.l.d(i, str);
    }

    @Override // com.xunmeng.pinduoduo.popup.highlayer.a.a
    public void a(JSONObject jSONObject) {
        this.m = (com.xunmeng.pinduoduo.wallet.pay.internal.data.c) JSONFormatUtils.fromJson(jSONObject, com.xunmeng.pinduoduo.wallet.pay.internal.data.c.class);
    }

    public n(a aVar) {
        this.l = aVar;
    }

    public void j(Activity activity, String str, JSONObject jSONObject) {
        String a2 = com.xunmeng.pinduoduo.wallet.common.util.m.a(str, jSONObject);
        if (a2 != null && com.xunmeng.pinduoduo.aop_defensor.l.m(a2) != 0) {
            if (com.xunmeng.pinduoduo.popup.j.w().c("pay_bind_card_new").b(a2).e(jSONObject).o(p.i()).l().r(this).s(this).A(activity) == null) {
                Logger.logE(com.pushsdk.a.d, "\u0005\u00075LB", "0");
                this.l.c();
                return;
            }
            return;
        }
        Logger.logI(com.pushsdk.a.d, "\u0005\u00075LA", "0");
    }

    public void k(Activity activity, String str, JSONObject jSONObject) {
        if (com.xunmeng.pinduoduo.popup.j.w().c("cash_retain").b(str).e(jSONObject).l().r(this).s(this).A(activity) == null) {
            Logger.logE(com.pushsdk.a.d, "\u0005\u00075M0", "0");
            this.l.c();
        }
    }
}
