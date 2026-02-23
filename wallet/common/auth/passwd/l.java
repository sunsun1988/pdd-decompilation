package com.xunmeng.pinduoduo.wallet.common.auth.passwd;

import android.text.TextUtils;
import com.aimi.android.common.interfaces.TagFactory;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.basekit.http.entity.HttpError;
import com.xunmeng.pinduoduo.putils.NewBaseApplication;
import com.xunmeng.pinduoduo.util.ImString;
import com.xunmeng.pinduoduo.wallet.common.auth.passwd.j;
import com.xunmeng.pinduoduo.wallet.common.error.WalletMarmot;
import com.xunmeng.pinduoduo.wallet.common.network.Action;
import java.util.HashMap;
import org.json.JSONObject;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class l implements j.b {
    private TagFactory g;

    private com.xunmeng.pinduoduo.wallet.common.network.a<JSONObject> h(final com.xunmeng.pinduoduo.wallet.common.network.g gVar, final j.a aVar) {
        return new com.xunmeng.pinduoduo.wallet.common.network.a<JSONObject>() { // from class: com.xunmeng.pinduoduo.wallet.common.auth.passwd.l.1
            @Override // com.xunmeng.pinduoduo.wallet.common.network.i
            /* renamed from: d */
            public void onResponseErrorWithAction(int i, HttpError httpError, JSONObject jSONObject, Action action) {
                Logger.logI("DDPay.PasswdModel", "onResponseError " + i, "0");
                if (aVar != null) {
                    String stringForAop = ImString.getStringForAop(NewBaseApplication.getContext(), R.string.wallet_common_err_network);
                    if (httpError != null) {
                        stringForAop = httpError.getError_msg();
                    }
                    aVar.b(0, httpError, stringForAop);
                }
                l.this.f(10001, gVar, httpError);
            }

            @Override // com.xunmeng.pinduoduo.wallet.common.network.i
            /* renamed from: e */
            public void onResponseSuccess(int i, JSONObject jSONObject) {
                j.a aVar2 = aVar;
                if (aVar2 != null) {
                    aVar2.c(0, jSONObject);
                }
            }
        };
    }

    @Override // com.xunmeng.pinduoduo.wallet.common.auth.passwd.j.b
    public void a(String str, String str2, String str3, String str4, String str5, boolean z, j.a aVar) {
        String str6 = "0";
        Logger.logI(com.pushsdk.a.d, "\u0005\u00075CA", "0");
        com.xunmeng.pinduoduo.wallet.common.network.g e = new com.xunmeng.pinduoduo.wallet.common.network.g().c("service_code", 100005).e("pay_pass_word", str);
        if (str2 != null && !TextUtils.isEmpty(str2)) {
            e.c("prepay_id", str2);
        }
        if (!TextUtils.isEmpty(str3)) {
            e.c("pay_token", str3);
        }
        if (!TextUtils.isEmpty(str4)) {
            e.c("bind_id", str4);
        }
        if (!TextUtils.isEmpty(str5)) {
            e.c("wormhole_ext_map", str5);
        }
        if (z) {
            str6 = "1";
        }
        e.c("open_no_secret", str6);
        com.xunmeng.pinduoduo.wallet.common.util.n.h(this.g.requestTag(), e, h(e, aVar));
    }

    @Override // com.xunmeng.pinduoduo.wallet.common.auth.passwd.j.b
    public void b(String str, String str2, String str3, final j.a aVar) {
        Logger.logI(com.pushsdk.a.d, "\u0005\u00075D8", "0");
        com.xunmeng.pinduoduo.wallet.common.network.g e = new com.xunmeng.pinduoduo.wallet.common.network.g().c("service_code", 100008).c("pay_token", str2).e("new_pay_pass_word", str);
        if (str3 != null && !str3.isEmpty()) {
            e.c("trade_id", str3);
        }
        com.xunmeng.pinduoduo.wallet.common.util.n.h(this.g.requestTag(), e, new com.xunmeng.pinduoduo.wallet.common.network.a<JSONObject>() { // from class: com.xunmeng.pinduoduo.wallet.common.auth.passwd.l.2
            @Override // com.xunmeng.pinduoduo.wallet.common.network.i
            /* renamed from: c */
            public void onResponseErrorWithAction(int i, HttpError httpError, JSONObject jSONObject, Action action) {
                Logger.logI("DDPay.PasswdModel", "onResponseError " + i, "0");
                if (aVar != null) {
                    String stringForAop = ImString.getStringForAop(NewBaseApplication.getContext(), R.string.wallet_common_err_network);
                    if (httpError != null) {
                        stringForAop = httpError.getError_msg();
                    }
                    aVar.b(3, httpError, stringForAop);
                }
            }

            @Override // com.xunmeng.pinduoduo.wallet.common.network.i
            /* renamed from: d */
            public void onResponseSuccess(int i, JSONObject jSONObject) {
                j.a aVar2 = aVar;
                if (aVar2 != null) {
                    aVar2.c(3, jSONObject);
                }
            }
        });
    }

    @Override // com.xunmeng.pinduoduo.wallet.common.auth.passwd.j.b
    public void c(String str, String str2, String str3, String str4, final j.a aVar) {
        Logger.logI(com.pushsdk.a.d, "\u0005\u00075D9", "0");
        final com.xunmeng.pinduoduo.wallet.common.network.g e = new com.xunmeng.pinduoduo.wallet.common.network.g().c("service_code", 100006).e("new_pay_pass_word", str);
        if (str2 != null && !str2.isEmpty()) {
            e.c("trade_id", str2);
        }
        if (!TextUtils.isEmpty(str3)) {
            e.c("ticket_no", str3);
            e.c("ticket_type", 5);
        } else {
            Logger.logW(com.pushsdk.a.d, "\u0005\u00075Dp", "0");
        }
        if (!TextUtils.isEmpty(str4)) {
            e.c("verify_ticket", str4);
        }
        com.xunmeng.pinduoduo.wallet.common.util.n.h(this.g.requestTag(), e, new com.xunmeng.pinduoduo.wallet.common.network.a<JSONObject>() { // from class: com.xunmeng.pinduoduo.wallet.common.auth.passwd.l.3
            @Override // com.xunmeng.pinduoduo.wallet.common.network.i
            /* renamed from: d */
            public void onResponseErrorWithAction(int i, HttpError httpError, JSONObject jSONObject, Action action) {
                Logger.logI("DDPay.PasswdModel", "onResponseError " + i, "0");
                if (aVar != null) {
                    String stringForAop = ImString.getStringForAop(NewBaseApplication.getContext(), R.string.wallet_common_err_network);
                    if (httpError != null) {
                        stringForAop = httpError.getError_msg();
                    }
                    aVar.b(2, httpError, stringForAop);
                }
                l.this.f(10003, e, httpError);
            }

            @Override // com.xunmeng.pinduoduo.wallet.common.network.i
            /* renamed from: e */
            public void onResponseSuccess(int i, JSONObject jSONObject) {
                j.a aVar2 = aVar;
                if (aVar2 != null) {
                    aVar2.c(2, jSONObject);
                }
            }
        });
    }

    @Override // com.xunmeng.pinduoduo.wallet.common.auth.passwd.j.b
    public void d(String str, int i, int i2, String str2, String str3, final j.a aVar) {
        Logger.logI(com.pushsdk.a.d, "\u0005\u00075DV", "0");
        final com.xunmeng.pinduoduo.wallet.common.network.g f = new com.xunmeng.pinduoduo.wallet.common.network.g().c("service_code", 100007).f("pay_pass_word", str);
        if (str3 != null && !str3.isEmpty()) {
            f.c("trade_id", str3);
        }
        if (i == 3) {
            f.c("biz_type", "1004");
        } else if (i == 1) {
            if (!TextUtils.isEmpty(str2)) {
                f.c("biz_type", str2);
            } else if (i2 != 1) {
                if (i2 != 2) {
                    if (i2 != 3) {
                        if (i2 == 4) {
                            f.c("biz_type", "1013");
                        }
                    } else {
                        f.c("biz_type", "1009");
                    }
                } else {
                    f.c("biz_type", "1002");
                }
            } else {
                f.c("biz_type", "1001");
            }
        }
        com.xunmeng.pinduoduo.wallet.common.util.n.h(this.g.requestTag(), f, new com.xunmeng.pinduoduo.wallet.common.network.a<JSONObject>() { // from class: com.xunmeng.pinduoduo.wallet.common.auth.passwd.l.4
            @Override // com.xunmeng.pinduoduo.wallet.common.network.i
            /* renamed from: d */
            public void onResponseErrorWithAction(int i3, HttpError httpError, JSONObject jSONObject, Action action) {
                Logger.logI("DDPay.PasswdModel", "onResponseError " + i3, "0");
                if (aVar != null) {
                    String stringForAop = ImString.getStringForAop(NewBaseApplication.getContext(), R.string.wallet_common_err_network);
                    if (httpError != null) {
                        stringForAop = httpError.getError_msg();
                    }
                    aVar.b(1, httpError, stringForAop);
                }
                l.this.f(10004, f, httpError);
            }

            @Override // com.xunmeng.pinduoduo.wallet.common.network.i
            /* renamed from: e */
            public void onResponseSuccess(int i3, JSONObject jSONObject) {
                if (jSONObject == null) {
                    onResponseErrorWithAction(0, null, null, null);
                    return;
                }
                j.a aVar2 = aVar;
                if (aVar2 != null) {
                    aVar2.c(1, jSONObject);
                }
            }
        });
    }

    @Override // com.xunmeng.pinduoduo.wallet.common.auth.passwd.j.b
    public void e(String str, j.a aVar) {
        Logger.logI(com.pushsdk.a.d, "\u0005\u00075CO", "0");
        com.xunmeng.pinduoduo.wallet.common.network.g e = new com.xunmeng.pinduoduo.wallet.common.network.g().c("service_code", 100161).e("pay_pass_word", str);
        com.xunmeng.pinduoduo.wallet.common.util.n.h(this.g.requestTag(), e, h(e, aVar));
    }

    public void f(int i, com.xunmeng.pinduoduo.wallet.common.network.g gVar, HttpError httpError) {
        HashMap hashMap = new HashMap();
        if (httpError != null) {
            try {
                hashMap.put("httpErrCode", String.valueOf(httpError.getError_code()));
                hashMap.put("httpErrMsg", httpError.getError_msg());
            } catch (Throwable th) {
                Logger.w("DDPay.PasswdModel", th);
            }
        }
        if (gVar != null) {
            hashMap.put("requestParam", gVar.toString());
        }
        com.xunmeng.pinduoduo.common.track.a.a().e(30085).d(i).f(WalletMarmot.a(i)).g(hashMap).l();
    }

    public l(TagFactory tagFactory) {
        this.g = tagFactory;
    }
}
