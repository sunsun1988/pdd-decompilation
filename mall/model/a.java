package com.xunmeng.pinduoduo.mall.model;

import android.text.TextUtils;
import com.aimi.android.common.cmt.CMTCallback;
import com.aimi.android.common.http.HttpCall;
import com.aimi.android.common.interfaces.TagFactory;
import com.android.efix.d;
import com.android.efix.e;
import com.google.devtools.build.android.desugar.runtime.ThrowableExtension;
import com.google.gson.Gson;
import com.google.gson.JsonElement;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.basekit.http.entity.HttpError;
import com.xunmeng.pinduoduo.basekit.util.JSONFormatUtils;
import com.xunmeng.pinduoduo.mall.c.ah;
import com.xunmeng.pinduoduo.mall.entity.PromotionDialogCouponInfo;
import com.xunmeng.pinduoduo.mall.entity.t;
import java.util.HashMap;
import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class a {

    /* renamed from: a  reason: collision with root package name */
    public static com.android.efix.a f17798a;
    public boolean b = false;
    public String c;
    public PromotionDialogCouponInfo d;
    public boolean e;
    public final CouponInfoViewModel f;
    private TagFactory i;

    public void g() {
        if (d.c(new Object[0], this, f17798a, false, 9678).f1422a) {
            return;
        }
        String h = ah.h();
        HashMap<String, String> hashMap = new HashMap<>();
        l.K(hashMap, "mall_id", this.c);
        StringBuilder sb = new StringBuilder();
        sb.append(this.b);
        Object obj = com.pushsdk.a.d;
        sb.append(com.pushsdk.a.d);
        l.K(hashMap, "has_fav", sb.toString());
        l.K(hashMap, "promotion_cell_opt_gray", String.valueOf(this.e));
        HttpCall.Builder method = HttpCall.get().method("POST");
        TagFactory tagFactory = this.i;
        if (tagFactory != null) {
            obj = tagFactory.requestTag();
        }
        method.tag(obj).url(h).header(com.xunmeng.pinduoduo.t.a.c()).params(hashMap).callback(new CMTCallback<t>() { // from class: com.xunmeng.pinduoduo.mall.model.a.1

            /* renamed from: a  reason: collision with root package name */
            public static com.android.efix.a f17799a;

            @Override // com.xunmeng.pinduoduo.basekit.http.callback.CommonCallback
            /* renamed from: c */
            public t parseResponseStringWrapper(String str) throws Throwable {
                e c = d.c(new Object[]{str}, this, f17799a, false, 9677);
                if (c.f1422a) {
                    return (t) c.b;
                }
                return (t) super.parseResponseStringWrapper(str);
            }

            @Override // com.xunmeng.pinduoduo.basekit.http.callback.CommonCallback
            /* renamed from: d */
            public void onResponseSuccess(int i, t tVar) {
                if (d.c(new Object[]{new Integer(i), tVar}, this, f17799a, false, 9679).f1422a || tVar == null) {
                    return;
                }
                a.this.d = tVar.b;
                a.this.f.f(tVar.f17615a);
            }

            @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
            public void onFailure(Exception exc) {
            }

            @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
            public void onResponseError(int i, HttpError httpError) {
            }
        }).build().execute();
    }

    public JsonElement h() {
        e c = d.c(new Object[0], this, f17798a, false, 9681);
        if (c.f1422a) {
            return (JsonElement) c.b;
        }
        Gson gson = JSONFormatUtils.getGson();
        try {
            JSONObject jSONObject = new JSONObject(gson.toJson(this.d));
            if (!TextUtils.isEmpty(this.c)) {
                jSONObject.put("mall_id", com.xunmeng.pinduoduo.basekit.commonutil.b.a(this.c.trim()));
            }
            return (JsonElement) gson.fromJson(jSONObject.toString(), (Class<Object>) JsonElement.class);
        } catch (Exception e) {
            ThrowableExtension.printStackTrace(e);
            return null;
        }
    }

    public a(TagFactory tagFactory, String str, CouponInfoViewModel couponInfoViewModel) {
        this.i = tagFactory;
        this.c = str;
        this.f = couponInfoViewModel;
    }
}
