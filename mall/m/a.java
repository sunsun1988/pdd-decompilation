package com.xunmeng.pinduoduo.mall.m;

import android.text.TextUtils;
import com.aimi.android.common.cmt.CMTCallback;
import com.aimi.android.common.http.HttpCall;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.adapter_sdk.message.BotMessageConstants;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.basekit.http.entity.HttpError;
import com.xunmeng.pinduoduo.basekit.message.Message0;
import com.xunmeng.pinduoduo.basekit.message.MessageCenter;
import com.xunmeng.pinduoduo.basekit.message.MessageReceiver;
import com.xunmeng.pinduoduo.mall.c.ah;
import com.xunmeng.pinduoduo.mall.entity.ab;
import com.xunmeng.pinduoduo.mall.entity.af;
import com.xunmeng.pinduoduo.mall.entity.u;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class a {

    /* renamed from: a  reason: collision with root package name */
    public static a f17787a;
    private static String i;
    public List<ab> b;
    private int j = 0;
    private String k = com.pushsdk.a.d;
    private final MessageReceiver l = new MessageReceiver(this) { // from class: com.xunmeng.pinduoduo.mall.m.b

        /* renamed from: a  reason: collision with root package name */
        private final a f17789a;

        @Override // com.xunmeng.pinduoduo.basekit.message.MessageReceiver
        public void onReceive(Message0 message0) {
            this.f17789a.h(message0);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        {
            this.f17789a = this;
        }
    };

    public static void c(String str) {
        i = str;
        if (f17787a == null) {
            f17787a = new a();
        }
    }

    public void d() {
        if (this.j == 0) {
            Logger.logE(com.pushsdk.a.d, "\u0005\u00073UQ", "0");
            m();
        }
        this.j++;
        Logger.logE("NewStarLotterySingle", "entryMall" + this.j, "0");
    }

    public void e() {
        this.j--;
        Logger.logE("NewStarLotterySingle", "exitMall" + this.j, "0");
        if (this.j <= 0) {
            f17787a = null;
            Logger.logE(com.pushsdk.a.d, "\u0005\u00073Vc", "0");
            n();
        }
    }

    public void f(String str) {
        HashMap<String, String> hashMap = new HashMap<>();
        l.K(hashMap, "parent_order_sn", str);
        HttpCall.get().method("GET").url(ah.J(hashMap)).params(hashMap).header(com.xunmeng.pinduoduo.t.a.c()).callback(new CMTCallback<u>() { // from class: com.xunmeng.pinduoduo.mall.m.a.1
            @Override // com.xunmeng.pinduoduo.basekit.http.callback.CommonCallback
            /* renamed from: b */
            public void onResponseSuccess(int i2, u uVar) {
                af afVar;
                if (uVar != null && uVar.f17616a && (afVar = uVar.d) != null) {
                    a.this.b = afVar.f17560a;
                }
            }

            @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
            public void onFailure(Exception exc) {
                a.this.b = null;
            }

            @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
            public void onResponseError(int i2, HttpError httpError) {
                a.this.b = null;
            }
        }).build().execute();
    }

    public String g(String str) {
        if (this.b != null && !TextUtils.isEmpty(str)) {
            Iterator V = l.V(this.b);
            while (V.hasNext()) {
                ab abVar = (ab) V.next();
                if (TextUtils.equals(str, String.valueOf(abVar.f17557a))) {
                    this.b = null;
                    return abVar.b;
                }
            }
            return com.pushsdk.a.d;
        }
        return com.pushsdk.a.d;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void h(Message0 message0) {
        if (l.R(BotMessageConstants.ORDER_STATUS_CHANGE_NOTIFICATION, message0.name) && message0.payload.optInt("pay_status") == 2) {
            f(message0.payload.optString("order_sn"));
        }
    }

    private void m() {
        MessageCenter.getInstance().register(this.l, BotMessageConstants.ORDER_STATUS_CHANGE_NOTIFICATION);
    }

    private void n() {
        MessageCenter.getInstance().unregister(this.l);
    }
}
