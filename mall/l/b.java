package com.xunmeng.pinduoduo.mall.l;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import com.aimi.android.common.callback.ICommonCallBack;
import com.aimi.android.common.cmt.CMTCallback;
import com.aimi.android.common.http.HttpCall;
import com.aimi.android.common.interfaces.TagFactory;
import com.aimi.android.common.util.ToastUtil;
import com.google.devtools.build.android.desugar.runtime.ThrowableExtension;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pdd_av_foundation.pdd_live_push.remoteVideoRecord.CommandConfig;
import com.xunmeng.pdd_av_foundation.pddvideocapturekitapi.base.monitor.Consts;
import com.xunmeng.pinduoduo.aop_defensor.k;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.api_router.interfaces.RouterService;
import com.xunmeng.pinduoduo.basekit.http.entity.HttpError;
import com.xunmeng.pinduoduo.basekit.log.LogUtils;
import com.xunmeng.pinduoduo.common.upload.task.GalerieService;
import com.xunmeng.pinduoduo.config.GoodsConfig;
import com.xunmeng.pinduoduo.fragment.GoodsListPresenterImpl;
import com.xunmeng.pinduoduo.interfaces.FavoriteService;
import com.xunmeng.pinduoduo.interfaces.GoodsListContract;
import com.xunmeng.pinduoduo.mall.MallFragment;
import com.xunmeng.pinduoduo.mall.b.be;
import com.xunmeng.pinduoduo.mall.c.ah;
import com.xunmeng.pinduoduo.mall.c.al;
import com.xunmeng.pinduoduo.mall.c.s;
import com.xunmeng.pinduoduo.mall.combiner_order.CombinedOrderModel;
import com.xunmeng.pinduoduo.mall.combiner_order.MallCombinedOrderView;
import com.xunmeng.pinduoduo.mall.combiner_order.p;
import com.xunmeng.pinduoduo.mall.entity.GoodsCategoryEntity;
import com.xunmeng.pinduoduo.mall.entity.MallCombinationInfo;
import com.xunmeng.pinduoduo.mall.entity.MallGoods;
import com.xunmeng.pinduoduo.mall.entity.MallPageGoods;
import com.xunmeng.pinduoduo.mall.entity.MallPosterInfo;
import com.xunmeng.pinduoduo.mall.entity.MallTabInfo;
import com.xunmeng.pinduoduo.mall.entity.PromotionDialogCouponInfo;
import com.xunmeng.pinduoduo.mall.entity.ag;
import com.xunmeng.pinduoduo.mall.entity.aj;
import com.xunmeng.pinduoduo.mall.entity.az;
import com.xunmeng.pinduoduo.mall.entity.combinedOrder.DiscountTabResponse;
import com.xunmeng.pinduoduo.mall.entity.r;
import com.xunmeng.pinduoduo.mall.entity.t;
import com.xunmeng.pinduoduo.mall.entity.x;
import com.xunmeng.pinduoduo.mall.entity.y;
import com.xunmeng.pinduoduo.mall.view.MallProductPageView;
import com.xunmeng.pinduoduo.mall.widget.f;
import com.xunmeng.pinduoduo.util.ImString;
import com.xunmeng.pinduoduo.util.aa;
import com.xunmeng.pinduoduo.util.page_time.g;
import java.io.UnsupportedEncodingException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class b extends GoodsListPresenterImpl {

    /* renamed from: a  reason: collision with root package name */
    public static com.android.efix.a f17764a;
    private TagFactory U;
    private String V;
    private String W;
    private Bundle X;
    private e Y;
    private int Z;
    public MallFragment b;
    public String c;
    public Context d;
    public String e;
    public final ag f;
    public int g;
    public String h;
    public String i;
    public al j;
    public String k;
    public String m;
    public boolean l = false;
    public boolean n = true;
    private boolean aa = false;
    public int o = 1;
    public String p = com.pushsdk.a.d;
    private boolean ab = s.l();
    public final boolean q = s.bG();

    public static void Q(String str, TagFactory tagFactory, CMTCallback cMTCallback) {
        if (com.android.efix.d.c(new Object[]{str, tagFactory, cMTCallback}, null, f17764a, true, 9711).f1422a) {
            return;
        }
        HashMap<String, String> hashMap = new HashMap<>();
        l.K(hashMap, "mall_id", str);
        HttpCall.get().method("POST").tag(tagFactory).url(ah.O()).params(hashMap).requestTimeout(500L).header(com.xunmeng.pinduoduo.aj.c.b()).callback(cMTCallback).build().execute();
    }

    public void A(List<String> list, final boolean z, final boolean z2, final boolean z3) {
        Object obj;
        if (com.android.efix.d.c(new Object[]{list, new Byte(z ? (byte) 1 : (byte) 0), new Byte(z2 ? (byte) 1 : (byte) 0), new Byte(z3 ? (byte) 1 : (byte) 0)}, this, f17764a, false, 9695).f1422a || list == null || list.isEmpty() || !this.n) {
            return;
        }
        this.n = false;
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("goods_id_list", new JSONArray((Collection) list));
            jSONObject.put("mall_id", this.e);
            jSONObject.put("msn", this.V);
        } catch (JSONException e) {
            ThrowableExtension.printStackTrace(e);
        }
        String f = ah.f();
        HttpCall.Builder method = HttpCall.get().method("POST");
        TagFactory tagFactory = this.U;
        if (tagFactory != null) {
            obj = tagFactory.requestTag();
        } else {
            obj = null;
        }
        method.tag(obj).url(f).header(com.xunmeng.pinduoduo.t.a.c()).params(jSONObject.toString()).callback(new CMTCallback<be>() { // from class: com.xunmeng.pinduoduo.mall.l.b.12

            /* renamed from: a  reason: collision with root package name */
            public static com.android.efix.a f17768a;

            @Override // com.xunmeng.pinduoduo.basekit.http.callback.CommonCallback
            /* renamed from: f */
            public void onResponseSuccess(int i, be beVar) {
                if (!com.android.efix.d.c(new Object[]{new Integer(i), beVar}, this, f17768a, false, 9644).f1422a && b.this.b != null) {
                    b.this.b.cE(beVar, z, z2, z3);
                }
            }

            @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
            public void onEndCall() {
                if (com.android.efix.d.c(new Object[0], this, f17768a, false, 9652).f1422a) {
                    return;
                }
                super.onEndCall();
                b.this.n = true;
            }

            @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
            public void onFailure(Exception exc) {
                if (com.android.efix.d.c(new Object[]{exc}, this, f17768a, false, 9648).f1422a) {
                    return;
                }
                super.onFailure(exc);
            }

            @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
            public void onResponseError(int i, HttpError httpError) {
                if (com.android.efix.d.c(new Object[]{new Integer(i), httpError}, this, f17768a, false, 9647).f1422a) {
                    return;
                }
                super.onResponseError(i, httpError);
            }
        }).build().execute();
    }

    public void B(String str) {
        Object obj;
        if (com.android.efix.d.c(new Object[]{str}, this, f17764a, false, 9696).f1422a) {
            return;
        }
        HashMap hashMap = new HashMap();
        l.I(hashMap, "mall_id", str);
        l.I(hashMap, "mall_sn", "axnkaj");
        l.I(hashMap, "list_id", "csdcnks");
        l.I(hashMap, "coupon_batch_version", "0");
        com.xunmeng.pinduoduo.mall.c.d.g(hashMap, "msn", this.V);
        String a2 = ah.a(hashMap);
        HttpCall.Builder method = HttpCall.get().method("GET");
        TagFactory tagFactory = this.U;
        if (tagFactory != null) {
            obj = tagFactory.requestTag();
        } else {
            obj = null;
        }
        method.tag(obj).url(a2).header(com.xunmeng.pinduoduo.t.a.c()).callback(new CMTCallback<MallPosterInfo>() { // from class: com.xunmeng.pinduoduo.mall.l.b.13

            /* renamed from: a  reason: collision with root package name */
            public static com.android.efix.a f17769a;

            @Override // com.xunmeng.pinduoduo.basekit.http.callback.CommonCallback
            /* renamed from: c */
            public void onResponseSuccess(int i, MallPosterInfo mallPosterInfo) {
                if (!com.android.efix.d.c(new Object[]{new Integer(i), mallPosterInfo}, this, f17769a, false, 9640).f1422a && b.this.b != null) {
                    b.this.b.df(mallPosterInfo);
                }
            }

            @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
            public void onResponseError(int i, HttpError httpError) {
                if (!com.android.efix.d.c(new Object[]{new Integer(i), httpError}, this, f17769a, false, 9665).f1422a && b.this.b != null) {
                    b.this.b.df(null);
                }
            }
        }).build().execute();
    }

    public void C(final PromotionDialogCouponInfo.RegionPromotion regionPromotion, final boolean z) {
        Object obj;
        if (com.android.efix.d.c(new Object[]{regionPromotion, new Byte(z ? (byte) 1 : (byte) 0)}, this, f17764a, false, 9697).f1422a || aa.a()) {
            return;
        }
        String g = ah.g();
        HashMap<String, String> hashMap = new HashMap<>();
        l.K(hashMap, "batch_sn", regionPromotion.batchSn);
        l.K(hashMap, "merchant_tag", GalerieService.APPID_C);
        l.K(hashMap, "msn", this.V);
        this.h = com.pushsdk.a.d;
        HttpCall.Builder method = HttpCall.get().method("post");
        TagFactory tagFactory = this.U;
        if (tagFactory != null) {
            obj = tagFactory.requestTag();
        } else {
            obj = null;
        }
        method.tag(obj).url(g).header(com.xunmeng.pinduoduo.t.a.c()).params(hashMap).callback(new CMTCallback<String>() { // from class: com.xunmeng.pinduoduo.mall.l.b.14

            /* renamed from: a  reason: collision with root package name */
            public static com.android.efix.a f17770a;

            @Override // com.xunmeng.pinduoduo.basekit.http.callback.CommonCallback
            /* renamed from: e */
            public void onResponseSuccess(int i, String str) {
                if (com.android.efix.d.c(new Object[]{new Integer(i), str}, this, f17770a, false, 9651).f1422a) {
                    return;
                }
                b bVar = b.this;
                bVar.h = bVar.j.b(str);
                regionPromotion.timeRuleDesc = b.this.j.c(str);
                if (b.this.b != null) {
                    b.this.b.cO(true, regionPromotion, str, null, z, b.this.h);
                }
            }

            @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
            public void onErrorWithOriginResponse(int i, HttpError httpError, String str) {
                if (com.android.efix.d.c(new Object[]{new Integer(i), httpError, str}, this, f17770a, false, 9673).f1422a) {
                    return;
                }
                b bVar = b.this;
                bVar.h = bVar.j.b(str);
                super.onErrorWithOriginResponse(i, httpError, str);
            }

            @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
            public void onFailure(Exception exc) {
                if (!com.android.efix.d.c(new Object[]{exc}, this, f17770a, false, 9656).f1422a && b.this.b != null) {
                    b.this.b.cO(false, null, null, null, z, b.this.h);
                }
            }

            @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
            public void onResponseError(int i, HttpError httpError) {
                if (!com.android.efix.d.c(new Object[]{new Integer(i), httpError}, this, f17770a, false, 9659).f1422a && b.this.b != null) {
                    b.this.b.cO(false, null, null, httpError, z, b.this.h);
                }
            }
        }).build().execute();
    }

    public void D(boolean z) {
        Object obj;
        if (com.android.efix.d.c(new Object[]{new Byte(z ? (byte) 1 : (byte) 0)}, this, f17764a, false, 9698).f1422a) {
            return;
        }
        String h = ah.h();
        HashMap<String, String> hashMap = new HashMap<>();
        l.K(hashMap, "mall_id", this.e);
        l.K(hashMap, "has_fav", z + com.pushsdk.a.d);
        HttpCall.Builder method = HttpCall.get().method("POST");
        TagFactory tagFactory = this.U;
        if (tagFactory != null) {
            obj = tagFactory.requestTag();
        } else {
            obj = null;
        }
        method.tag(obj).url(h).header(com.xunmeng.pinduoduo.t.a.c()).params(hashMap).callback(new CMTCallback<t>() { // from class: com.xunmeng.pinduoduo.mall.l.b.2

            /* renamed from: a  reason: collision with root package name */
            public static com.android.efix.a f17771a;

            @Override // com.xunmeng.pinduoduo.basekit.http.callback.CommonCallback
            /* renamed from: c */
            public t parseResponseStringWrapper(String str) throws Throwable {
                com.android.efix.e c = com.android.efix.d.c(new Object[]{str}, this, f17771a, false, 9620);
                if (c.f1422a) {
                    return (t) c.b;
                }
                return (t) super.parseResponseStringWrapper(str);
            }

            @Override // com.xunmeng.pinduoduo.basekit.http.callback.CommonCallback
            /* renamed from: d */
            public void onResponseSuccess(int i, t tVar) {
                if (!com.android.efix.d.c(new Object[]{new Integer(i), tVar}, this, f17771a, false, 9622).f1422a && b.this.b != null) {
                    b.this.b.cP(true, tVar);
                }
            }

            @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
            public void onErrorWithOriginResponse(int i, HttpError httpError, String str) {
                if (com.android.efix.d.c(new Object[]{new Integer(i), httpError, str}, this, f17771a, false, 9630).f1422a) {
                    return;
                }
                b bVar = b.this;
                bVar.h = bVar.j.b(str);
                super.onErrorWithOriginResponse(i, httpError, str);
            }

            @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
            public void onFailure(Exception exc) {
                if (!com.android.efix.d.c(new Object[]{exc}, this, f17771a, false, 9625).f1422a && b.this.b != null) {
                    b.this.b.cP(false, null);
                }
            }

            @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
            public void onResponseError(int i, HttpError httpError) {
                if (!com.android.efix.d.c(new Object[]{new Integer(i), httpError}, this, f17771a, false, 9628).f1422a && b.this.b != null) {
                    b.this.b.cP(false, null);
                }
            }
        }).build().execute();
    }

    public void E(final PromotionDialogCouponInfo.RegionPromotion regionPromotion, boolean z) {
        String str;
        Object obj;
        if (com.android.efix.d.c(new Object[]{regionPromotion, new Byte(z ? (byte) 1 : (byte) 0)}, this, f17764a, false, 9699).f1422a || aa.a()) {
            return;
        }
        this.h = com.pushsdk.a.d;
        HashMap hashMap = new HashMap();
        l.K(hashMap, "msn", this.V);
        String str2 = regionPromotion.batchSn;
        if (z) {
            str = "35";
        } else {
            str = GalerieService.APPID_C;
        }
        TagFactory tagFactory = this.U;
        if (tagFactory != null) {
            obj = tagFactory.requestTag();
        } else {
            obj = null;
        }
        com.xunmeng.pinduoduo.mall.model.b.a(hashMap, str2, str, obj, new CMTCallback<String>() { // from class: com.xunmeng.pinduoduo.mall.l.b.3

            /* renamed from: a  reason: collision with root package name */
            public static com.android.efix.a f17772a;

            @Override // com.xunmeng.pinduoduo.basekit.http.callback.CommonCallback
            /* renamed from: d */
            public void onResponseSuccess(int i, String str3) {
                if (com.android.efix.d.c(new Object[]{new Integer(i), str3}, this, f17772a, false, 9621).f1422a) {
                    return;
                }
                b bVar = b.this;
                bVar.h = bVar.j.b(str3);
                regionPromotion.timeRuleDesc = b.this.j.c(str3);
                if (b.this.b != null) {
                    b.this.b.cO(true, regionPromotion, str3, null, false, b.this.h);
                }
            }

            @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
            public void onErrorWithOriginResponse(int i, HttpError httpError, String str3) {
                if (com.android.efix.d.c(new Object[]{new Integer(i), httpError, str3}, this, f17772a, false, 9631).f1422a) {
                    return;
                }
                b bVar = b.this;
                bVar.h = bVar.j.b(str3);
                super.onErrorWithOriginResponse(i, httpError, str3);
            }

            @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
            public void onFailure(Exception exc) {
                if (!com.android.efix.d.c(new Object[]{exc}, this, f17772a, false, 9624).f1422a && b.this.b != null) {
                    b.this.b.cO(false, regionPromotion, null, null, false, b.this.h);
                }
            }

            @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
            public void onResponseError(int i, HttpError httpError) {
                if (!com.android.efix.d.c(new Object[]{new Integer(i), httpError}, this, f17772a, false, 9627).f1422a && b.this.b != null) {
                    b.this.b.cO(false, regionPromotion, null, httpError, false, b.this.h);
                }
            }
        });
    }

    public void F(PromotionDialogCouponInfo.RegionPromotion regionPromotion) {
        Object obj;
        if (com.android.efix.d.c(new Object[]{regionPromotion}, this, f17764a, false, 9700).f1422a || aa.a()) {
            return;
        }
        HashMap<String, String> hashMap = new HashMap<>();
        l.K(hashMap, "batch_sn", regionPromotion.batchSn);
        l.K(hashMap, "merchant_tag", GalerieService.APPID_C);
        String F = ah.F();
        HttpCall.Builder method = HttpCall.get().method("POST");
        TagFactory tagFactory = this.U;
        if (tagFactory != null) {
            obj = tagFactory.requestTag();
        } else {
            obj = null;
        }
        method.tag(obj).params(hashMap).url(F).header(com.xunmeng.pinduoduo.t.a.c()).callback(new CMTCallback<Object>() { // from class: com.xunmeng.pinduoduo.mall.l.b.4

            /* renamed from: a  reason: collision with root package name */
            public static com.android.efix.a f17773a;

            @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
            public void onFailure(Exception exc) {
                if (com.android.efix.d.c(new Object[]{exc}, this, f17773a, false, 9626).f1422a) {
                    return;
                }
                super.onFailure(exc);
                if (exc != null) {
                    Logger.logV("MallPresenter", "auto onFailure : " + l.s(exc), "0");
                }
            }

            @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
            public void onResponseError(int i, HttpError httpError) {
                if (com.android.efix.d.c(new Object[]{new Integer(i), httpError}, this, f17773a, false, 9629).f1422a) {
                    return;
                }
                super.onResponseError(i, httpError);
                if (httpError != null) {
                    Logger.logV("MallPresenter", "auto onResponseError: " + i + " " + httpError.getError_msg(), "0");
                }
            }

            @Override // com.xunmeng.pinduoduo.basekit.http.callback.CommonCallback
            public void onResponseSuccess(int i, Object obj2) {
                if (com.android.efix.d.c(new Object[]{new Integer(i), obj2}, this, f17773a, false, 9623).f1422a) {
                    return;
                }
                Logger.logV(com.pushsdk.a.d, "\u0005\u00073UV", "0");
            }
        }).build().execute();
    }

    public void G() {
        Object obj;
        if (com.android.efix.d.c(new Object[0], this, f17764a, false, 9701).f1422a) {
            return;
        }
        HashMap hashMap = new HashMap();
        l.K(hashMap, "mall_id", this.e);
        l.K(hashMap, "msn", this.V);
        l.K(hashMap, "contain_sold_goods", "true");
        if (s.ag()) {
            l.K(hashMap, Consts.PAGE_SOURCE, "1");
        }
        String l = ah.l(hashMap);
        HttpCall.Builder method = HttpCall.get().method("GET");
        TagFactory tagFactory = this.U;
        if (tagFactory != null) {
            obj = tagFactory.requestTag();
        } else {
            obj = null;
        }
        method.tag(obj).url(l).header(com.xunmeng.pinduoduo.t.a.c()).callback(new CMTCallback<String>() { // from class: com.xunmeng.pinduoduo.mall.l.b.5

            /* renamed from: a  reason: collision with root package name */
            public static com.android.efix.a f17774a;
            private String e = null;

            @Override // com.xunmeng.pinduoduo.basekit.http.callback.CommonCallback
            /* renamed from: c */
            public String parseResponseStringWrapper(String str) throws Throwable {
                com.android.efix.e c = com.android.efix.d.c(new Object[]{str}, this, f17774a, false, 9632);
                if (c.f1422a) {
                    return (String) c.b;
                }
                this.e = str;
                return (String) super.parseResponseStringWrapper(str);
            }

            @Override // com.xunmeng.pinduoduo.basekit.http.callback.CommonCallback
            /* renamed from: d */
            public void onResponseSuccess(int i, String str) {
                if (!com.android.efix.d.c(new Object[]{new Integer(i), str}, this, f17774a, false, 9633).f1422a && b.this.b != null) {
                    b.this.b.dh(this.e);
                }
            }

            @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
            public void onFailure(Exception exc) {
                if (com.android.efix.d.c(new Object[]{exc}, this, f17774a, false, 9635).f1422a) {
                    return;
                }
                super.onFailure(exc);
                if (b.this.b != null) {
                    b.this.b.dh(this.e);
                }
            }

            @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
            public void onResponseError(int i, HttpError httpError) {
                if (com.android.efix.d.c(new Object[]{new Integer(i), httpError}, this, f17774a, false, 9634).f1422a) {
                    return;
                }
                super.onResponseError(i, httpError);
                if (b.this.b != null) {
                    b.this.b.dh(this.e);
                }
            }
        }).build().execute();
    }

    public void J() {
        Object obj;
        if (com.android.efix.d.c(new Object[0], this, f17764a, false, 9703).f1422a) {
            return;
        }
        PLog.logD(com.pushsdk.a.d, "\u0005\u00073V2", "0");
        HashMap hashMap = new HashMap();
        l.I(hashMap, "mall_id", this.e);
        l.I(hashMap, "type", "1");
        com.xunmeng.pinduoduo.mall.c.d.g(hashMap, "msn", this.V);
        String d = ah.d(hashMap);
        HttpCall.Builder method = HttpCall.get().method("get");
        TagFactory tagFactory = this.U;
        if (tagFactory != null) {
            obj = tagFactory.requestTag();
        } else {
            obj = null;
        }
        HttpCall.Builder callback = method.tag(obj).url(d).header(com.xunmeng.pinduoduo.t.a.c()).callback(new com.xunmeng.pinduoduo.router.preload.c<aj>() { // from class: com.xunmeng.pinduoduo.mall.l.b.7

            /* renamed from: a  reason: collision with root package name */
            public static com.android.efix.a f17776a;

            @Override // com.xunmeng.pinduoduo.basekit.http.callback.CommonCallback
            /* renamed from: c */
            public void onResponseSuccess(int i, aj ajVar) {
                if (com.android.efix.d.c(new Object[]{new Integer(i), ajVar}, this, f17776a, false, 9637).f1422a) {
                    return;
                }
                b.this.f.g(true);
                PLog.logD(com.pushsdk.a.d, "\u0005\u00073US", "0");
                b.this.f.l(ajVar);
                com.xunmeng.pinduoduo.mall.c.b.c("loadMallMainApi", com.xunmeng.pinduoduo.mall.c.b.e());
                com.xunmeng.pinduoduo.mall.c.b.c("MallPresenter_loadMallCategoryList", com.xunmeng.pinduoduo.mall.c.b.e());
            }

            @Override // com.xunmeng.pinduoduo.basekit.http.callback.CommonCallback
            /* renamed from: d */
            public aj parseResponseStringWrapper(String str) throws Throwable {
                com.android.efix.e c = com.android.efix.d.c(new Object[]{str}, this, f17776a, false, 9675);
                if (c.f1422a) {
                    return (aj) c.b;
                }
                if (b.this.d instanceof Activity) {
                    g.d((Activity) b.this.d).y("category_request_end");
                }
                aj ajVar = (aj) super.parseResponseStringWrapper(str);
                if (b.this.d instanceof Activity) {
                    g.d((Activity) b.this.d).y("category_parse_json_end");
                }
                return ajVar;
            }

            @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
            public void onEndCall() {
                if (com.android.efix.d.c(new Object[0], this, f17776a, false, 9674).f1422a) {
                    return;
                }
                b.this.f.h(true);
                b.this.K();
                super.onEndCall();
            }

            @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
            public void onFailure(Exception exc) {
                if (com.android.efix.d.c(new Object[]{exc}, this, f17776a, false, 9672).f1422a) {
                    return;
                }
                super.onFailure(exc);
                b.this.f.g(false);
            }

            @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
            public void onResponseError(int i, HttpError httpError) {
                if (com.android.efix.d.c(new Object[]{new Integer(i), httpError}, this, f17776a, false, 9671).f1422a) {
                    return;
                }
                super.onResponseError(i, httpError);
                b.this.f.g(false);
            }
        });
        Bundle bundle = this.X;
        if (bundle != null) {
            bundle.putString("route_preload_id", "app_mall_loadMallCategoryList");
            com.xunmeng.pinduoduo.router.preload.d.b(this.X, callback);
        }
    }

    public void K() {
        MallFragment mallFragment;
        if (!com.android.efix.d.c(new Object[0], this, f17764a, false, 9704).f1422a && this.f.t() && (mallFragment = this.b) != null) {
            mallFragment.cF(this.f, this.i);
            if (this.f.r()) {
                this.b.cR();
            }
        }
    }

    public void M(final CMTCallback<x> cMTCallback, String str) {
        Object obj;
        if (com.android.efix.d.c(new Object[]{cMTCallback, str}, this, f17764a, false, 9706).f1422a) {
            return;
        }
        HashMap<String, String> hashMap = new HashMap<>();
        l.K(hashMap, "mall_id", this.e);
        l.K(hashMap, "activity_sn", str);
        l.K(hashMap, "lego_engine_version", "2.0");
        l.K(hashMap, "lego_module_sn", "pdd.mall.scan_red_package_receive");
        l.K(hashMap, "lego_page_id", "pdd_mall_popup");
        String G = ah.G();
        HttpCall.Builder method = HttpCall.get().method("POST");
        TagFactory tagFactory = this.U;
        if (tagFactory != null) {
            obj = tagFactory.requestTag();
        } else {
            obj = null;
        }
        method.tag(obj).url(G).params(hashMap).header(com.xunmeng.pinduoduo.t.a.c()).callback(new CMTCallback<x>() { // from class: com.xunmeng.pinduoduo.mall.l.b.9

            /* renamed from: a  reason: collision with root package name */
            public static com.android.efix.a f17778a;

            @Override // com.xunmeng.pinduoduo.basekit.http.callback.CommonCallback
            /* renamed from: d */
            public x parseResponseStringWrapper(String str2) throws Throwable {
                com.android.efix.e c = com.android.efix.d.c(new Object[]{str2}, this, f17778a, false, 9642);
                if (c.f1422a) {
                    return (x) c.b;
                }
                return (x) super.parseResponseStringWrapper(str2);
            }

            @Override // com.xunmeng.pinduoduo.basekit.http.callback.CommonCallback
            /* renamed from: e */
            public void onResponseSuccess(int i, x xVar) {
                if (com.android.efix.d.c(new Object[]{new Integer(i), xVar}, this, f17778a, false, 9660).f1422a) {
                    return;
                }
                cMTCallback.onResponseSuccess(i, xVar);
            }

            @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
            public void onFailure(Exception exc) {
                if (com.android.efix.d.c(new Object[]{exc}, this, f17778a, false, 9663).f1422a) {
                    return;
                }
                ToastUtil.showCustomToast(ImString.get(R.string.app_mall_browse_red_packet_net_error_toast));
            }

            @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
            public void onResponseError(int i, HttpError httpError) {
                if (com.android.efix.d.c(new Object[]{new Integer(i), httpError}, this, f17778a, false, 9662).f1422a) {
                    return;
                }
                ToastUtil.showCustomToast(ImString.get(R.string.app_mall_browse_red_packet_net_error_toast));
            }
        }).build().execute();
    }

    public void N(final CMTCallback<r> cMTCallback) {
        Object obj;
        if (com.android.efix.d.c(new Object[]{cMTCallback}, this, f17764a, false, 9707).f1422a) {
            return;
        }
        HashMap<String, String> hashMap = new HashMap<>();
        l.K(hashMap, "mall_id", this.e);
        String H = ah.H();
        HttpCall.Builder method = HttpCall.get().method("POST");
        TagFactory tagFactory = this.U;
        if (tagFactory != null) {
            obj = tagFactory.requestTag();
        } else {
            obj = null;
        }
        method.tag(obj).url(H).params(hashMap).header(com.xunmeng.pinduoduo.t.a.c()).callback(new CMTCallback<r>() { // from class: com.xunmeng.pinduoduo.mall.l.b.10

            /* renamed from: a  reason: collision with root package name */
            public static com.android.efix.a f17766a;

            @Override // com.xunmeng.pinduoduo.basekit.http.callback.CommonCallback
            /* renamed from: d */
            public r parseResponseStringWrapper(String str) throws Throwable {
                com.android.efix.e c = com.android.efix.d.c(new Object[]{str}, this, f17766a, false, 9641);
                if (c.f1422a) {
                    return (r) c.b;
                }
                return (r) super.parseResponseStringWrapper(str);
            }

            @Override // com.xunmeng.pinduoduo.basekit.http.callback.CommonCallback
            /* renamed from: e */
            public void onResponseSuccess(int i, r rVar) {
                if (com.android.efix.d.c(new Object[]{new Integer(i), rVar}, this, f17766a, false, 9645).f1422a) {
                    return;
                }
                cMTCallback.onResponseSuccess(i, rVar);
            }

            @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
            public void onResponseError(int i, HttpError httpError) {
                if (com.android.efix.d.c(new Object[]{new Integer(i), httpError}, this, f17766a, false, 9650).f1422a) {
                    return;
                }
                Logger.logE(com.pushsdk.a.d, "\u0005\u00073UR", "0");
            }

            @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
            public void onFailure(Exception exc) {
            }
        }).build().execute();
    }

    public void O(CMTCallback<com.xunmeng.pinduoduo.mall.entity.s> cMTCallback) {
        Object obj;
        if (com.android.efix.d.c(new Object[]{cMTCallback}, this, f17764a, false, 9708).f1422a) {
            return;
        }
        HashMap<String, String> hashMap = new HashMap<>();
        l.K(hashMap, "mall_id", this.e);
        String I = ah.I();
        HttpCall.Builder method = HttpCall.get().method("POST");
        TagFactory tagFactory = this.U;
        if (tagFactory != null) {
            obj = tagFactory.requestTag();
        } else {
            obj = null;
        }
        method.tag(obj).url(I).params(hashMap).header(com.xunmeng.pinduoduo.t.a.c()).callback(cMTCallback).build().execute();
    }

    public void P(final CMTCallback<y> cMTCallback) {
        Object obj;
        if (com.android.efix.d.c(new Object[]{cMTCallback}, this, f17764a, false, 9709).f1422a) {
            return;
        }
        HashMap<String, String> hashMap = new HashMap<>();
        l.K(hashMap, "mall_id", this.e);
        String K = ah.K();
        HttpCall.Builder method = HttpCall.get().method("POST");
        TagFactory tagFactory = this.U;
        if (tagFactory != null) {
            obj = tagFactory.requestTag();
        } else {
            obj = null;
        }
        method.tag(obj).url(K).params(hashMap).requestTimeout(200L).header(com.xunmeng.pinduoduo.t.a.c()).callback(new CMTCallback<y>() { // from class: com.xunmeng.pinduoduo.mall.l.b.11

            /* renamed from: a  reason: collision with root package name */
            public static com.android.efix.a f17767a;

            @Override // com.xunmeng.pinduoduo.basekit.http.callback.CommonCallback
            /* renamed from: d */
            public void onResponseSuccess(int i, y yVar) {
                CMTCallback cMTCallback2;
                if (!com.android.efix.d.c(new Object[]{new Integer(i), yVar}, this, f17767a, false, 9638).f1422a && (cMTCallback2 = cMTCallback) != null) {
                    cMTCallback2.onResponseSuccess(i, yVar);
                }
            }

            @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
            public void onFailure(Exception exc) {
                CMTCallback cMTCallback2;
                if (!com.android.efix.d.c(new Object[]{exc}, this, f17767a, false, 9668).f1422a && (cMTCallback2 = cMTCallback) != null) {
                    cMTCallback2.onFailure(exc);
                }
            }

            @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
            public void onResponseError(int i, HttpError httpError) {
                CMTCallback cMTCallback2;
                if (!com.android.efix.d.c(new Object[]{new Integer(i), httpError}, this, f17767a, false, 9666).f1422a && (cMTCallback2 = cMTCallback) != null) {
                    cMTCallback2.onResponseError(i, httpError);
                }
            }
        }).build().execute();
    }

    public void R(String str, MallTabInfo mallTabInfo, CMTCallback<MallTabInfo> cMTCallback) {
        if (com.android.efix.d.c(new Object[]{str, mallTabInfo, cMTCallback}, this, f17764a, false, 9712).f1422a) {
            return;
        }
        HashMap<String, String> hashMap = new HashMap<>();
        if (!TextUtils.isEmpty(str)) {
            l.K(hashMap, "mall_id", str);
        }
        if (mallTabInfo != null) {
            if (!TextUtils.isEmpty(mallTabInfo.getType())) {
                l.K(hashMap, "type", mallTabInfo.getType());
            }
            if (!TextUtils.isEmpty(mallTabInfo.getSubType())) {
                l.K(hashMap, "sub_type", mallTabInfo.getSubType());
            }
        }
        HttpCall.get().method("POST").url(ah.N()).params(hashMap).header(com.xunmeng.pinduoduo.aj.c.b()).callback(cMTCallback).build().execute();
    }

    @Override // com.xunmeng.pinduoduo.fragment.GoodsListPresenterImpl, com.aimi.android.common.mvp.MvpBasePresenter
    public void attachView(GoodsListContract.GoodsListView goodsListView) {
        if (com.android.efix.d.c(new Object[]{goodsListView}, this, f17764a, false, 9683).f1422a) {
            return;
        }
        super.attachView(goodsListView);
        if (goodsListView instanceof MallFragment) {
            this.b = (MallFragment) goodsListView;
        }
    }

    @Override // com.xunmeng.pinduoduo.fragment.GoodsListPresenterImpl, com.aimi.android.common.mvp.MvpBasePresenter
    public void detachView(boolean z) {
        if (com.android.efix.d.c(new Object[]{new Byte(z ? (byte) 1 : (byte) 0)}, this, f17764a, false, 9684).f1422a) {
            return;
        }
        super.detachView(z);
    }

    public void w(FavoriteService favoriteService, boolean z, ICommonCallBack iCommonCallBack, String str, String str2, String str3) {
        if (com.android.efix.d.c(new Object[]{favoriteService, new Byte(z ? (byte) 1 : (byte) 0), iCommonCallBack, str, str2, str3}, this, f17764a, false, 9686).f1422a) {
            return;
        }
        HashMap hashMap = new HashMap();
        if (z) {
            if (!TextUtils.isEmpty(str)) {
                l.I(hashMap, "activity_type", "1");
                l.I(hashMap, "extra_info", str);
            }
            l.I(hashMap, "like_from", str2);
        }
        com.xunmeng.pinduoduo.mall.c.d.b(hashMap, "mall_like_params", this.W, false);
        l.I(hashMap, "page_sn", "10039");
        l.I(hashMap, "page_el_sn", str3);
        if (z) {
            favoriteService.unifyPut(this.U.requestTag(), 2, this.e, iCommonCallBack, hashMap);
        } else {
            favoriteService.unifyCancel(this.U.requestTag(), 2, this.e, iCommonCallBack, hashMap);
        }
    }

    public void x(HashSet<String> hashSet, boolean z) {
        Object obj;
        if (com.android.efix.d.c(new Object[]{hashSet, new Byte(z ? (byte) 1 : (byte) 0)}, this, f17764a, false, 9691).f1422a) {
            return;
        }
        TagFactory tagFactory = this.U;
        if (tagFactory != null) {
            obj = tagFactory.requestTag();
        } else {
            obj = null;
        }
        a.a(obj, this.b, hashSet, z);
    }

    static /* synthetic */ int T(b bVar, int i) {
        int i2 = i | bVar.g;
        bVar.g = i2;
        return i2;
    }

    public void I(final boolean z, String str, String str2, int i, String str3, String str4, String str5, int i2, String str6) {
        Object obj;
        if (com.android.efix.d.c(new Object[]{new Byte(z ? (byte) 1 : (byte) 0), str, str2, new Integer(i), str3, str4, str5, new Integer(i2), str6}, this, f17764a, false, 9702).f1422a) {
            return;
        }
        Logger.logI(com.pushsdk.a.d, "\u0005\u00073UZ", "0");
        HashMap hashMap = new HashMap();
        l.K(hashMap, "mall_id", this.e);
        l.K(hashMap, "coupon_batch_version", "1");
        l.K(hashMap, "show_history_group", "1");
        l.K(hashMap, "query_mall_favorite_coupon", "true");
        l.K(hashMap, "page_from", "39");
        String g = com.aimi.android.common.auth.b.g();
        if (!TextUtils.isEmpty(g)) {
            l.K(hashMap, "pdduid", g);
        }
        if (!TextUtils.isEmpty(str)) {
            l.K(hashMap, "refer_page_sn", str);
        }
        l.K(hashMap, "future_hide", "true");
        l.K(hashMap, "show_history_self_group", "1");
        l.K(hashMap, "show_mall_video_info", "1");
        if (!TextUtils.isEmpty(str2)) {
            l.K(hashMap, "refer_page_sign", str2);
        }
        if (!TextUtils.isEmpty(str3)) {
            l.K(hashMap, "x_query", str3);
        }
        if (!TextUtils.isEmpty(str5)) {
            l.K(hashMap, "source_from", str5);
        }
        if (!this.aa) {
            l.K(hashMap, "refresh_flag", "0");
            this.aa = true;
        } else {
            l.K(hashMap, "refresh_flag", "1");
        }
        l.K(hashMap, "display_flag", "activity_region");
        l.K(hashMap, "show_priority_type", String.valueOf(i));
        if (this.l) {
            l.K(hashMap, "is_from_universal", "true");
            this.l = false;
        } else {
            l.K(hashMap, "is_from_universal", "false");
        }
        if (!TextUtils.isEmpty(str4)) {
            l.K(hashMap, "goods_id", str4);
        }
        com.xunmeng.pinduoduo.mall.c.d.g(hashMap, "msn", this.V);
        com.xunmeng.pinduoduo.mall.c.d.b(hashMap, "goods_detail_linkurl_params", this.W, true);
        com.xunmeng.pinduoduo.mall.c.d.b(hashMap, "mall_refer_page_params", this.W, true);
        com.xunmeng.pinduoduo.mall.c.d.b(hashMap, "mall_default_tab_params", this.W, true);
        if (i2 > 0) {
            l.K(hashMap, "focus_content", Integer.toString(i2));
        }
        if (s.aF() && !TextUtils.isEmpty(str6)) {
            l.K(hashMap, "has_decoration", str6);
        }
        this.f.s(z);
        String c = ah.c(hashMap);
        HttpCall.Builder method = HttpCall.get().method("get");
        TagFactory tagFactory = this.U;
        if (tagFactory != null) {
            obj = tagFactory.requestTag();
        } else {
            obj = null;
        }
        HttpCall.Builder callback = method.tag(obj).url(c).header(com.xunmeng.pinduoduo.t.a.c()).callback(new com.xunmeng.pinduoduo.router.preload.c<com.xunmeng.pinduoduo.mall.entity.ah>() { // from class: com.xunmeng.pinduoduo.mall.l.b.6

            /* renamed from: a  reason: collision with root package name */
            public static com.android.efix.a f17775a;

            @Override // com.xunmeng.pinduoduo.basekit.http.callback.CommonCallback
            /* renamed from: d */
            public void onResponseSuccess(int i3, com.xunmeng.pinduoduo.mall.entity.ah ahVar) {
                if (com.android.efix.d.c(new Object[]{new Integer(i3), ahVar}, this, f17775a, false, 9646).f1422a) {
                    return;
                }
                Logger.logI(com.pushsdk.a.d, "\u0005\u00073UU", "0");
                if (ahVar != null) {
                    if (Boolean.FALSE.equals(ahVar.f17562a) && !TextUtils.isEmpty(ahVar.c) && s.aJ()) {
                        RouterService.getInstance().go(b.this.d, ahVar.c, null);
                        if (b.this.b != null) {
                            b.this.b.dn();
                        }
                    } else {
                        b.this.f.d(CommandConfig.VIDEO_DUMP);
                        b.this.f.j(ahVar.d());
                        f.f(b.this.e).h(ahVar);
                    }
                }
                com.xunmeng.pinduoduo.mall.c.b.c("loadMallMainApi", com.xunmeng.pinduoduo.mall.c.b.e());
                com.xunmeng.pinduoduo.mall.c.b.c("MallPresenter_loadMallApiCombination", com.xunmeng.pinduoduo.mall.c.b.e());
            }

            @Override // com.xunmeng.pinduoduo.basekit.http.callback.CommonCallback
            /* renamed from: e */
            public com.xunmeng.pinduoduo.mall.entity.ah parseResponseStringWrapper(String str7) throws Throwable {
                com.android.efix.e c2 = com.android.efix.d.c(new Object[]{str7}, this, f17775a, false, 9658);
                if (c2.f1422a) {
                    return (com.xunmeng.pinduoduo.mall.entity.ah) c2.b;
                }
                if (b.this.d instanceof Activity) {
                    g.d((Activity) b.this.d).y("combination_request_end");
                }
                b.this.i = str7;
                b.this.j.a(str7, b.this.f);
                com.xunmeng.pinduoduo.mall.entity.ah ahVar = (com.xunmeng.pinduoduo.mall.entity.ah) super.parseResponseStringWrapper(str7);
                if (b.this.d instanceof Activity) {
                    g.d((Activity) b.this.d).y("combination_parse_json_end");
                }
                return ahVar;
            }

            @Override // com.xunmeng.pinduoduo.router.preload.c
            public void g(com.xunmeng.pinduoduo.basekit.http.c.a aVar) {
                if (com.android.efix.d.c(new Object[]{aVar}, this, f17775a, false, 9639).f1422a) {
                    return;
                }
                super.g(aVar);
                if (b.this.d instanceof Activity) {
                    g.d((Activity) b.this.d).r(aVar.d());
                    g.d((Activity) b.this.d).t(aVar.f());
                    g.d((Activity) b.this.d).u(aVar.e());
                    g.d((Activity) b.this.d).v(this.m);
                }
            }

            @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
            public void onEndCall() {
                if (com.android.efix.d.c(new Object[0], this, f17775a, false, 9655).f1422a) {
                    return;
                }
                b.this.f.e(true);
                b.this.K();
                super.onEndCall();
            }

            @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
            public void onFailure(Exception exc) {
                if (com.android.efix.d.c(new Object[]{exc}, this, f17775a, false, 9649).f1422a) {
                    return;
                }
                super.onFailure(exc);
                if (!z) {
                    b.this.f.d(-1);
                    if (b.this.b != null) {
                        b.this.b.cN(-1);
                    }
                }
            }

            @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
            public void onResponseError(int i3, HttpError httpError) {
                int i4;
                if (com.android.efix.d.c(new Object[]{new Integer(i3), httpError}, this, f17775a, false, 9654).f1422a) {
                    return;
                }
                super.onResponseError(i3, httpError);
                if (!z) {
                    ag agVar = b.this.f;
                    if (httpError != null) {
                        i4 = httpError.getError_code();
                    } else {
                        i4 = i3;
                    }
                    agVar.d(i4);
                    if (b.this.b != null) {
                        MallFragment mallFragment = b.this.b;
                        if (httpError != null) {
                            i3 = httpError.getError_code();
                        }
                        mallFragment.cN(i3);
                    }
                }
            }
        });
        if (s.Q()) {
            callback.priority(Integer.MAX_VALUE);
        }
        Bundle bundle = this.X;
        if (bundle != null) {
            bundle.putString("route_preload_id", "app_mall_loadMallApiCombination");
            com.xunmeng.pinduoduo.router.preload.d.b(this.X, callback);
        }
    }

    public void L(final az azVar, final com.xunmeng.pinduoduo.mall.a.s sVar) {
        Object obj;
        final boolean z = false;
        if (com.android.efix.d.c(new Object[]{azVar, sVar}, this, f17764a, false, 9705).f1422a) {
            return;
        }
        if (azVar.B() == 1) {
            z = true;
        }
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("mall_id", this.e);
            jSONObject.put("page_sn", "10039");
            jSONObject.put("page_size", "20");
            jSONObject.put("list_id", azVar.A());
            jSONObject.put("sort_type", azVar.D());
            if (!TextUtils.isEmpty(this.k)) {
                jSONObject.put("_oc_promotion_tag", this.k);
            }
            e eVar = this.Y;
            if (eVar != null) {
                eVar.c(jSONObject);
            }
            jSONObject.put("page_no", String.valueOf(azVar.B()));
            if (this.ab && !TextUtils.isEmpty(this.m)) {
                jSONObject.put("merge_pay_collect_order_amount", this.m);
            }
            jSONObject.put("refer_page_param", k.a(this.W).optString("refer_page_param"));
            MallTabInfo c = azVar.R().c();
            if (c != null) {
                if (!TextUtils.isEmpty(c.getPromotionSn())) {
                    jSONObject.put("promotion_sn", c.getPromotionSn());
                }
                if (!TextUtils.isEmpty(c.getPromotionType())) {
                    jSONObject.put("promotion_type", c.getPromotionType());
                }
                if (!TextUtils.isEmpty(c.getSceneBizId())) {
                    jSONObject.put("scene_biz_id", c.getSceneBizId());
                }
                if (!TextUtils.isEmpty(c.getPromotionDetailType())) {
                    jSONObject.put("promotion_detail_type", c.getPromotionDetailType());
                }
                if (c.getJiaGouReductionInfo() != null) {
                    MallCombinationInfo.b jiaGouReductionInfo = c.getJiaGouReductionInfo();
                    if (jiaGouReductionInfo.b != null) {
                        jSONObject.put("extend_map", new JSONObject(jiaGouReductionInfo.b));
                    }
                }
            }
        } catch (JSONException e) {
            ThrowableExtension.printStackTrace(e);
        }
        HashMap hashMap = new HashMap();
        if (!TextUtils.isEmpty(this.k)) {
            l.I(hashMap, "_oc_promotion_tag", this.k);
        }
        e eVar2 = this.Y;
        if (eVar2 != null) {
            eVar2.b(hashMap);
        }
        String E = ah.E(hashMap);
        HttpCall.Builder method = HttpCall.get().method("POST");
        TagFactory tagFactory = this.U;
        if (tagFactory != null) {
            obj = tagFactory.requestTag();
        } else {
            obj = null;
        }
        method.tag(obj).url(E).params(jSONObject.toString()).header(com.xunmeng.pinduoduo.t.a.c()).callback(new CMTCallback<DiscountTabResponse>() { // from class: com.xunmeng.pinduoduo.mall.l.b.8

            /* renamed from: a  reason: collision with root package name */
            public static com.android.efix.a f17777a;

            @Override // com.xunmeng.pinduoduo.basekit.http.callback.CommonCallback
            /* renamed from: f */
            public DiscountTabResponse parseResponseStringWrapper(String str) throws Throwable {
                com.android.efix.e c2 = com.android.efix.d.c(new Object[]{str}, this, f17777a, false, 9636);
                if (c2.f1422a) {
                    return (DiscountTabResponse) c2.b;
                }
                return (DiscountTabResponse) super.parseResponseStringWrapper(str);
            }

            @Override // com.xunmeng.pinduoduo.basekit.http.callback.CommonCallback
            /* renamed from: g */
            public void onResponseSuccess(int i, DiscountTabResponse discountTabResponse) {
                if (com.android.efix.d.c(new Object[]{new Integer(i), discountTabResponse}, this, f17777a, false, 9643).f1422a) {
                    return;
                }
                if (discountTabResponse != null) {
                    discountTabResponse.setSortType(azVar.D());
                    discountTabResponse.setPageNum(azVar.B());
                    if (b.this.b != null) {
                        b.this.b.di(z, azVar.z(), discountTabResponse);
                    }
                    p.k(discountTabResponse.goods_list);
                    if (discountTabResponse.goods_list != null && !discountTabResponse.goods_list.isEmpty()) {
                        CombinedOrderModel i2 = CombinedOrderModel.i(b.this.d, b.this.e);
                        if (i2 != null) {
                            i2.e.a(discountTabResponse.goods_list, azVar.R());
                        }
                    } else {
                        com.xunmeng.pinduoduo.mall.a.s sVar2 = sVar;
                        if (sVar2 != null) {
                            sVar2.d();
                        }
                    }
                }
                com.xunmeng.pinduoduo.mall.c.b.c("loadMainProducts", com.xunmeng.pinduoduo.mall.c.b.e());
            }

            @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
            public void onFailure(Exception exc) {
                if (!com.android.efix.d.c(new Object[]{exc}, this, f17777a, false, 9657).f1422a && b.this.b != null) {
                    b.this.b.dj(z, azVar.z());
                }
            }

            @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
            public void onResponseError(int i, HttpError httpError) {
                if (!com.android.efix.d.c(new Object[]{new Integer(i), httpError}, this, f17777a, false, 9653).f1422a && b.this.b != null) {
                    b.this.b.dj(z, azVar.z());
                }
            }
        }).build().execute();
    }

    public b(Context context, TagFactory tagFactory, String str, String str2, Bundle bundle) {
        this.mPageSize = GoodsConfig.getPageSize();
        this.d = context;
        this.U = tagFactory;
        this.e = str;
        this.V = str2;
        this.f = new ag();
        this.j = new al();
        this.X = bundle;
    }

    public void z(Bundle bundle, az azVar, String str, String str2, com.xunmeng.pinduoduo.mall.a.s sVar, String str3, String str4, String str5, String str6) {
        if (com.android.efix.d.c(new Object[]{bundle, azVar, str, str2, sVar, str3, str4, str5, str6}, this, f17764a, false, 9694).f1422a) {
            return;
        }
        JSONArray jSONArray = new JSONArray();
        this.c = com.pushsdk.a.d;
        this.o = 1;
        this.p = com.pushsdk.a.d;
        HttpCall.Builder ac = ac(azVar, true, str, str2, false, sVar, jSONArray, null, str3, str4, str5, str6);
        bundle.putString("route_preload_id", "app_mall_loadMallGoods");
        com.xunmeng.pinduoduo.router.preload.d.b(bundle, ac);
    }

    public void y(az azVar, boolean z, String str, String str2, boolean z2, com.xunmeng.pinduoduo.mall.a.s sVar, JSONArray jSONArray, String str3, String str4, String str5, String str6, String str7) {
        if (com.android.efix.d.c(new Object[]{azVar, new Byte(z ? (byte) 1 : (byte) 0), str, str2, new Byte(z2 ? (byte) 1 : (byte) 0), sVar, jSONArray, str3, str4, str5, str6, str7}, this, f17764a, false, 9693).f1422a) {
            return;
        }
        ac(azVar, z, str, str2, z2, sVar, jSONArray, str3, str4, str5, str6, str7).build().execute();
    }

    private HttpCall.Builder ac(final az azVar, final boolean z, String str, String str2, boolean z2, final com.xunmeng.pinduoduo.mall.a.s sVar, JSONArray jSONArray, String str3, String str4, String str5, String str6, String str7) {
        boolean z3;
        com.android.efix.e c = com.android.efix.d.c(new Object[]{azVar, new Byte(z ? (byte) 1 : (byte) 0), str, str2, new Byte(z2 ? (byte) 1 : (byte) 0), sVar, jSONArray, str3, str4, str5, str6, str7}, this, f17764a, false, 9692);
        if (c.f1422a) {
            return (HttpCall.Builder) c.b;
        }
        boolean z4 = azVar.B() == 1;
        if (z4) {
            this.c = com.pushsdk.a.d;
            this.o = 1;
            this.p = com.pushsdk.a.d;
        }
        HashMap hashMap = new HashMap();
        l.I(hashMap, "mall_id", this.e);
        if (z2) {
            StringBuilder sb = new StringBuilder();
            z3 = z4;
            sb.append(this.o);
            sb.append(com.pushsdk.a.d);
            l.I(hashMap, "page_no", sb.toString());
            this.o++;
            if (TextUtils.equals(com.pushsdk.a.d, this.p)) {
                this.p = MallProductPageView.T() + this.e;
            }
            l.I(hashMap, "list_id", this.p);
        } else {
            z3 = z4;
            l.I(hashMap, "page_no", String.valueOf(azVar.B()));
            l.I(hashMap, "list_id", azVar.A() + this.e);
        }
        l.I(hashMap, "page_size", String.valueOf(this.mPageSize));
        l.I(hashMap, "sort_type", azVar.D());
        if (!TextUtils.isEmpty(azVar.E())) {
            l.I(hashMap, "show_condition", azVar.E());
        }
        l.I(hashMap, "show_priority_type", String.valueOf(azVar.F()));
        GoodsCategoryEntity C = azVar.C();
        if (C != null) {
            l.I(hashMap, "category_id", C.getCategory_id());
            l.I(hashMap, "type", C.getType() + com.pushsdk.a.d);
        }
        l.I(hashMap, "goods_id", azVar.G());
        l.I(hashMap, "query", azVar.H());
        l.I(hashMap, "page_from", "39");
        l.I(hashMap, "refer_pdd_type", String.valueOf(this.Z));
        if (!TextUtils.isEmpty(this.c)) {
            l.I(hashMap, "flip", com.xunmeng.pinduoduo.aop_defensor.r.e(this.c));
        }
        if (!TextUtils.isEmpty(azVar.I())) {
            l.I(hashMap, "refer_page_sn", azVar.I());
        }
        if (!TextUtils.isEmpty(azVar.J())) {
            l.I(hashMap, "new_store_goods", com.xunmeng.pinduoduo.aop_defensor.r.e(azVar.J()));
        }
        if (!TextUtils.isEmpty(str)) {
            l.I(hashMap, "x_query", str);
        }
        if (!TextUtils.isEmpty(azVar.N())) {
            l.I(hashMap, "filter_condition", azVar.N());
        }
        if (!TextUtils.isEmpty(azVar.O())) {
            l.I(hashMap, "goods_list_show_type", azVar.O());
        }
        if (!TextUtils.isEmpty(str2)) {
            l.I(hashMap, "_oc_promotion_tag", str2);
        }
        if (z && s.ae()) {
            l.I(hashMap, "first_request", "1");
            if (!TextUtils.isEmpty(str4)) {
                l.I(hashMap, "has_played_video", str4);
            }
            if (!TextUtils.isEmpty(str5)) {
                l.I(hashMap, "has_played_cycle_photo", str5);
            }
            if (!TextUtils.isEmpty(str6)) {
                l.I(hashMap, "goods_id", str6);
            }
            if (!TextUtils.isEmpty(str7)) {
                l.I(hashMap, "refer_page_sn", str7);
            }
        }
        e eVar = this.Y;
        if (eVar != null) {
            eVar.b(hashMap);
        }
        if (z2 && azVar.B() > 1) {
            l.I(hashMap, "query_shipping_option", "2");
        } else {
            l.I(hashMap, "query_shipping_option", "1");
        }
        if (this.ab && !TextUtils.isEmpty(this.m)) {
            l.I(hashMap, "merge_pay_collect_order_amount", this.m);
        }
        try {
            if (jSONArray.length() > 0) {
                l.I(hashMap, "card_num_after_last_card", com.xunmeng.pinduoduo.aop_defensor.r.d(jSONArray.toString(), "UTF-8"));
            }
            if (str3 != null) {
                l.I(hashMap, "card_num_total", com.xunmeng.pinduoduo.aop_defensor.r.d(str3, "UTF-8"));
            }
        } catch (UnsupportedEncodingException e) {
            Logger.e("MallPresenter", e);
        }
        l.I(hashMap, "display_flag", "activity_region");
        List<Integer> K = azVar.K();
        if (K != null && !K.isEmpty()) {
            com.xunmeng.pinduoduo.mall.c.d.i(hashMap, "goods_show_types", K);
        }
        com.xunmeng.pinduoduo.app_dynamic_view.e.e.f(hashMap, "mall_page.html");
        com.xunmeng.pinduoduo.mall.c.d.g(hashMap, "msn", this.V);
        com.xunmeng.pinduoduo.mall.c.d.b(hashMap, "goods_detail_linkurl_params", this.W, false);
        com.xunmeng.pinduoduo.mall.c.d.b(hashMap, "mall_refer_page_params", this.W, true);
        String j = ah.j(hashMap);
        HttpCall.Builder method = HttpCall.get().method("get");
        TagFactory tagFactory = this.U;
        final boolean z5 = z3;
        return method.tag(tagFactory != null ? tagFactory.requestTag() : null).url(j).header(com.xunmeng.pinduoduo.t.a.c()).callback(new com.xunmeng.pinduoduo.router.preload.c<MallPageGoods>() { // from class: com.xunmeng.pinduoduo.mall.l.b.1

            /* renamed from: a  reason: collision with root package name */
            public static com.android.efix.a f17765a;

            @Override // com.xunmeng.pinduoduo.router.preload.c, com.xunmeng.pinduoduo.basekit.http.callback.CommonCallback
            /* renamed from: h */
            public MallPageGoods parseResponseString(String str8) throws Throwable {
                com.android.efix.e c2 = com.android.efix.d.c(new Object[]{str8}, this, f17765a, false, 9661);
                if (c2.f1422a) {
                    return (MallPageGoods) c2.b;
                }
                if (b.this.d instanceof Activity) {
                    g.d((Activity) b.this.d).y("mall_product_request_end");
                }
                return (MallPageGoods) super.parseResponseString(str8);
            }

            @Override // com.xunmeng.pinduoduo.basekit.http.callback.CommonCallback
            /* renamed from: i */
            public void onResponseSuccess(int i, MallPageGoods mallPageGoods, com.xunmeng.pinduoduo.basekit.http.c.a aVar) {
                if (com.android.efix.d.c(new Object[]{new Integer(i), mallPageGoods, aVar}, this, f17765a, false, 9664).f1422a) {
                    return;
                }
                super.onResponseSuccess(i, (int) mallPageGoods, aVar);
                if (b.this.q && (b.this.d instanceof Activity)) {
                    if (aVar != null) {
                        g.d((Activity) b.this.d).s("mall_product_server_time", aVar.d());
                    }
                    g.d((Activity) b.this.d).c();
                }
            }

            @Override // com.xunmeng.pinduoduo.basekit.http.callback.CommonCallback
            /* renamed from: j */
            public void onResponseSuccess(int i, MallPageGoods mallPageGoods) {
                Integer num = new Integer(i);
                boolean z6 = false;
                if (com.android.efix.d.c(new Object[]{num, mallPageGoods}, this, f17765a, false, 9670).f1422a) {
                    return;
                }
                if (mallPageGoods != null) {
                    boolean c2 = com.xunmeng.pinduoduo.ad.a.c(b.this.d, mallPageGoods.getErrorCode(), mallPageGoods.getSceneId());
                    if (c2) {
                        LogUtils.w("MallPresenter", "spider hit");
                        if (b.this.b != null) {
                            b.this.b.cQ(c2, z5);
                            return;
                        }
                        return;
                    }
                    if (b.this.d instanceof Activity) {
                        g.d((Activity) b.this.d).y("mall_product_request_success");
                    }
                    mallPageGoods.setSortType(azVar.D());
                    mallPageGoods.setCategoryEntity(azVar.C());
                    mallPageGoods.setInit(z);
                    b.this.c = mallPageGoods.flip;
                    b.this.mView.showLoadDataSuccess(z5, mallPageGoods);
                    p.k(mallPageGoods.goods_list);
                    if (mallPageGoods.goods_list != null) {
                        if (!TextUtils.isEmpty(b.this.c)) {
                            Iterator V = l.V(mallPageGoods.goods_list);
                            while (V.hasNext()) {
                                ((MallGoods) V.next()).flip = b.this.c;
                            }
                        }
                        if (!mallPageGoods.goods_list.isEmpty()) {
                            ArrayList arrayList = new ArrayList(l.u(mallPageGoods.goods_list));
                            arrayList.addAll(mallPageGoods.goods_list);
                            sVar.e((l.u(arrayList) > MallCombinedOrderView.j || !z5) ? true : true);
                        } else {
                            sVar.e(!z5);
                            if (z5) {
                                sVar.d();
                            }
                        }
                        CombinedOrderModel i2 = CombinedOrderModel.i(b.this.d, b.this.e);
                        if (i2 != null) {
                            i2.e.a(mallPageGoods.goods_list, azVar.R());
                        }
                    } else {
                        sVar.e(!z5);
                    }
                }
                com.xunmeng.pinduoduo.mall.c.b.c("loadMainProducts", com.xunmeng.pinduoduo.mall.c.b.e());
            }

            @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
            public void onEndCall() {
                if (com.android.efix.d.c(new Object[0], this, f17765a, false, 9676).f1422a) {
                    return;
                }
                super.onEndCall();
                b.T(b.this, 8);
                if (b.this.g == 15 && b.this.b != null) {
                    b.this.b.cR();
                }
            }

            @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
            public void onFailure(Exception exc) {
                if (!com.android.efix.d.c(new Object[]{exc}, this, f17765a, false, 9667).f1422a && b.this.b != null) {
                    b.this.b.cW(-1, z5);
                }
            }

            @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
            public void onResponseError(int i, HttpError httpError) {
                if (!com.android.efix.d.c(new Object[]{new Integer(i), httpError}, this, f17765a, false, 9669).f1422a && b.this.b != null) {
                    b.this.b.cW(i, z5);
                }
            }
        });
    }

    public void H(String str) {
        this.W = str;
    }

    public void r(String str) {
        this.c = str;
    }

    public void s(String str) {
        this.e = str;
    }

    public void t(String str) {
        this.V = str;
    }

    public void u(int i) {
        this.Z = i;
    }

    public void v(e eVar) {
        this.Y = eVar;
    }
}
