package com.xunmeng.pinduoduo.goods.util;

import android.net.Uri;
import android.text.TextUtils;
import com.aimi.android.common.callback.ICommonCallBack;
import com.aimi.android.common.cmt.CMTCallback;
import com.aimi.android.common.http.HttpCall;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.basekit.http.entity.HttpError;
import com.xunmeng.pinduoduo.basekit.util.CollectionUtils;
import com.xunmeng.pinduoduo.goods.entity.RecommendGoodsListFinal;
import com.xunmeng.pinduoduo.putils.NewBaseApplication;
import com.xunmeng.pinduoduo.util.ImString;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class p {

    /* renamed from: a  reason: collision with root package name */
    public static com.android.efix.a f16209a;

    public static String b() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f16209a, true, 8052);
        if (c.f1422a) {
            return (String) c.b;
        }
        return com.xunmeng.pinduoduo.aj.b.a(NewBaseApplication.getContext()) + "/api/market/avengers/goods_view";
    }

    public static String c() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f16209a, true, 8060);
        if (c.f1422a) {
            return (String) c.b;
        }
        return com.xunmeng.pinduoduo.aj.b.a(NewBaseApplication.getContext()) + "/api/vancouver/parent_order_cancel";
    }

    public static void d(Object obj, String str, final ICommonCallBack<com.xunmeng.pinduoduo.goods.k.a.a> iCommonCallBack) {
        if (com.android.efix.d.c(new Object[]{obj, str, iCommonCallBack}, null, f16209a, true, 8062).f1422a) {
            return;
        }
        HttpCall.get().method("POST").tag(obj).url(com.xunmeng.pinduoduo.aj.b.a(NewBaseApplication.getContext()) + "/api/oak/integration/user_limit").header(com.xunmeng.pinduoduo.aj.c.b()).params(str).callback(new CMTCallback<com.xunmeng.pinduoduo.goods.k.a.a>() { // from class: com.xunmeng.pinduoduo.goods.util.p.1

            /* renamed from: a  reason: collision with root package name */
            public static com.android.efix.a f16210a;

            @Override // com.xunmeng.pinduoduo.basekit.http.callback.CommonCallback
            /* renamed from: c */
            public void onResponseSuccess(int i, com.xunmeng.pinduoduo.goods.k.a.a aVar) {
                if (com.android.efix.d.c(new Object[]{new Integer(i), aVar}, this, f16210a, false, 8044).f1422a) {
                    return;
                }
                ICommonCallBack.this.invoke(0, aVar);
            }

            @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
            public void onFailure(Exception exc) {
                if (com.android.efix.d.c(new Object[]{exc}, this, f16210a, false, 8057).f1422a) {
                    return;
                }
                super.onFailure(exc);
                Logger.logI("GoodsDetailHttpCall", "onFailure, e = " + exc, "0");
                ICommonCallBack.this.invoke(60000, null);
            }

            @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
            public void onResponseError(int i, HttpError httpError) {
                if (com.android.efix.d.c(new Object[]{new Integer(i), httpError}, this, f16210a, false, 8053).f1422a) {
                    return;
                }
                super.onResponseError(i, httpError);
                Logger.logI("GoodsDetailHttpCall", "onResponseError, code = " + i + ", httpError = " + httpError, "0");
                ICommonCallBack.this.invoke(60000, null);
            }
        }).build().execute();
    }

    public static void e(Object obj, String str, final ICommonCallBack<RecommendGoodsListFinal> iCommonCallBack) {
        if (com.android.efix.d.c(new Object[]{obj, str, iCommonCallBack}, null, f16209a, true, 8064).f1422a) {
            return;
        }
        HttpCall.get().method("GET").tag(obj).url(str).header(com.xunmeng.pinduoduo.goods.d.a.d()).callback(new CMTCallback<RecommendGoodsListFinal>() { // from class: com.xunmeng.pinduoduo.goods.util.p.2

            /* renamed from: a  reason: collision with root package name */
            public static com.android.efix.a f16211a;

            @Override // com.xunmeng.pinduoduo.basekit.http.callback.CommonCallback
            /* renamed from: c */
            public void onResponseSuccess(int i, RecommendGoodsListFinal recommendGoodsListFinal) {
                if (com.android.efix.d.c(new Object[]{new Integer(i), recommendGoodsListFinal}, this, f16211a, false, 8042).f1422a) {
                    return;
                }
                List<RecommendGoodsListFinal.GoodsData> c = aa.c(recommendGoodsListFinal);
                CollectionUtils.removeNull(c);
                CollectionUtils.removeDuplicate(c);
                ICommonCallBack.this.invoke(0, recommendGoodsListFinal);
            }

            @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
            public void onFailure(Exception exc) {
                if (com.android.efix.d.c(new Object[]{exc}, this, f16211a, false, 8049).f1422a) {
                    return;
                }
                super.onFailure(exc);
                Logger.logI("GoodsDetailHttpCall", "onFailure, e = " + exc, "0");
                ICommonCallBack.this.invoke(60000, null);
            }

            @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
            public void onResponseError(int i, HttpError httpError) {
                if (com.android.efix.d.c(new Object[]{new Integer(i), httpError}, this, f16211a, false, 8046).f1422a) {
                    return;
                }
                super.onResponseError(i, httpError);
                Logger.logI("GoodsDetailHttpCall", "onResponseError, code = " + i + ", httpError = " + httpError, "0");
                ICommonCallBack.this.invoke(60000, null);
            }
        }).build().execute();
    }

    public static void f(Object obj, String str, final ICommonCallBack<String> iCommonCallBack, String str2) {
        if (com.android.efix.d.c(new Object[]{obj, str, iCommonCallBack, str2}, null, f16209a, true, 8065).f1422a) {
            return;
        }
        CMTCallback<String> cMTCallback = new CMTCallback<String>() { // from class: com.xunmeng.pinduoduo.goods.util.p.3

            /* renamed from: a  reason: collision with root package name */
            public static com.android.efix.a f16212a;

            @Override // com.xunmeng.pinduoduo.basekit.http.callback.CommonCallback
            /* renamed from: c */
            public void onResponseSuccess(int i, String str3) {
                if (com.android.efix.d.c(new Object[]{new Integer(i), str3}, this, f16212a, false, 8043).f1422a) {
                    return;
                }
                Logger.logI("GoodsDetailHttpCall", "loadCancelOrder, response = " + str3, "0");
                ICommonCallBack.this.invoke(0, ImString.get(R.string.goods_detail_limit_order_cancel_success));
            }

            @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
            public void onFailure(Exception exc) {
                if (com.android.efix.d.c(new Object[]{exc}, this, f16212a, false, 8051).f1422a) {
                    return;
                }
                super.onFailure(exc);
                Logger.logI("GoodsDetailHttpCall", "onFailure, e = " + exc, "0");
                ICommonCallBack.this.invoke(60000, ImString.get(R.string.goods_detail_limit_order_net_has_problem));
            }

            @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
            public void onResponseError(int i, HttpError httpError) {
                int i2;
                if (com.android.efix.d.c(new Object[]{new Integer(i), httpError}, this, f16212a, false, 8047).f1422a) {
                    return;
                }
                super.onResponseError(i, httpError);
                Logger.logI("GoodsDetailHttpCall", "onResponseError, code = " + i + ", httpError = " + httpError, "0");
                if (httpError != null) {
                    i2 = httpError.getError_code();
                } else {
                    i2 = -1;
                }
                ICommonCallBack.this.invoke(60000, new com.xunmeng.pinduoduo.common.a.a(i2).c());
            }
        };
        if (!TextUtils.isEmpty(str2)) {
            HashMap<String, String> hashMap = new HashMap<>(2);
            com.xunmeng.pinduoduo.aop_defensor.l.K(hashMap, "parent_order_sn", str2);
            com.xunmeng.pinduoduo.aop_defensor.l.K(hashMap, "cancel_type", "15");
            HttpCall.get().method("POST").tag(obj).url(c()).params(hashMap).header(com.xunmeng.pinduoduo.aj.c.b()).callback(cMTCallback).build().execute();
            return;
        }
        HttpCall.get().method("POST").tag(obj).url(j(str)).header(com.xunmeng.pinduoduo.aj.c.b()).callback(cMTCallback).build().execute();
    }

    public static void g(Object obj, String str, final ICommonCallBack<JsonObject> iCommonCallBack) {
        if (com.android.efix.d.c(new Object[]{obj, str, iCommonCallBack}, null, f16209a, true, 8066).f1422a) {
            return;
        }
        HttpCall.get().url(com.xunmeng.pinduoduo.aj.b.a(NewBaseApplication.getContext()) + "/api/massage/subscribe/v2/add").method("POST").header(com.xunmeng.pinduoduo.aj.c.b()).params(str).tag(obj).callback(new CMTCallback<JsonElement>() { // from class: com.xunmeng.pinduoduo.goods.util.p.4

            /* renamed from: a  reason: collision with root package name */
            public static com.android.efix.a f16213a;

            @Override // com.xunmeng.pinduoduo.basekit.http.callback.CommonCallback
            /* renamed from: c */
            public void onResponseSuccess(int i, JsonElement jsonElement) {
                if (com.android.efix.d.c(new Object[]{new Integer(i), jsonElement}, this, f16213a, false, 8045).f1422a) {
                    return;
                }
                if (com.xunmeng.pinduoduo.basekit.util.l.n(jsonElement, "success")) {
                    ICommonCallBack.this.invoke(0, com.xunmeng.pinduoduo.basekit.util.l.h(jsonElement, "result"));
                    return;
                }
                Logger.logE("GoodsDetailHttpCall", "loadSubscribeAdd(), onResponseSuccess, response = " + jsonElement, "0");
                ICommonCallBack.this.invoke(60000, null);
            }

            @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
            public void onFailure(Exception exc) {
                if (com.android.efix.d.c(new Object[]{exc}, this, f16213a, false, 8050).f1422a) {
                    return;
                }
                super.onFailure(exc);
                Logger.logI("GoodsDetailHttpCall", "loadSubscribeAdd(), onFailure, e = " + exc, "0");
                ICommonCallBack.this.invoke(60000, null);
            }

            @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
            public void onResponseError(int i, HttpError httpError) {
                if (com.android.efix.d.c(new Object[]{new Integer(i), httpError}, this, f16213a, false, 8055).f1422a) {
                    return;
                }
                super.onResponseError(i, httpError);
                Logger.logI("GoodsDetailHttpCall", "loadSubscribeAdd(), onResponseError, code = " + i + ", httpError = " + httpError, "0");
                ICommonCallBack.this.invoke(60000, null);
            }
        }).build().execute();
    }

    public static void h(Object obj, String str, final ICommonCallBack<JsonObject> iCommonCallBack) {
        if (com.android.efix.d.c(new Object[]{obj, str, iCommonCallBack}, null, f16209a, true, 8067).f1422a) {
            return;
        }
        HttpCall.get().url(com.xunmeng.pinduoduo.aj.b.a(NewBaseApplication.getContext()) + "/api/massage/subscribe/remove").method("POST").header(com.xunmeng.pinduoduo.aj.c.b()).params(str).tag(obj).callback(new CMTCallback<JsonElement>() { // from class: com.xunmeng.pinduoduo.goods.util.p.5

            /* renamed from: a  reason: collision with root package name */
            public static com.android.efix.a f16214a;

            @Override // com.xunmeng.pinduoduo.basekit.http.callback.CommonCallback
            /* renamed from: c */
            public void onResponseSuccess(int i, JsonElement jsonElement) {
                if (com.android.efix.d.c(new Object[]{new Integer(i), jsonElement}, this, f16214a, false, 8048).f1422a) {
                    return;
                }
                if (com.xunmeng.pinduoduo.basekit.util.l.n(jsonElement, "success")) {
                    ICommonCallBack.this.invoke(0, com.xunmeng.pinduoduo.basekit.util.l.h(jsonElement, "result"));
                    return;
                }
                Logger.logE("GoodsDetailHttpCall", "loadSubscribeAdd(), onResponseSuccess, response = " + jsonElement, "0");
                ICommonCallBack.this.invoke(60000, null);
            }

            @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
            public void onFailure(Exception exc) {
                if (com.android.efix.d.c(new Object[]{exc}, this, f16214a, false, 8054).f1422a) {
                    return;
                }
                super.onFailure(exc);
                Logger.logI("GoodsDetailHttpCall", "loadSubscribeRemove(), onFailure, e = " + exc, "0");
                ICommonCallBack.this.invoke(60000, null);
            }

            @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
            public void onResponseError(int i, HttpError httpError) {
                if (com.android.efix.d.c(new Object[]{new Integer(i), httpError}, this, f16214a, false, 8056).f1422a) {
                    return;
                }
                super.onResponseError(i, httpError);
                Logger.logI("GoodsDetailHttpCall", "loadSubscribeRemove(), onResponseError, code = " + i + ", httpError = " + httpError, "0");
                ICommonCallBack.this.invoke(60000, null);
            }
        }).build().execute();
    }

    public static String i(String str, Map<String, String> map) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{str, map}, null, f16209a, true, 8069);
        if (c.f1422a) {
            return (String) c.b;
        }
        if (str != null && map != null) {
            Uri.Builder buildUpon = com.xunmeng.pinduoduo.aop_defensor.r.a(str).buildUpon();
            if (!map.isEmpty()) {
                for (Map.Entry<String, String> entry : map.entrySet()) {
                    if (entry != null) {
                        buildUpon.appendQueryParameter(entry.getKey(), entry.getValue());
                    }
                }
            }
            return buildUpon.build().toString();
        }
        return str;
    }

    private static String j(String str) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{str}, null, f16209a, true, 8059);
        if (c.f1422a) {
            return (String) c.b;
        }
        return com.xunmeng.pinduoduo.aj.b.a(NewBaseApplication.getContext()) + "/order/" + str + "/cancel?cancel_type=15";
    }
}
