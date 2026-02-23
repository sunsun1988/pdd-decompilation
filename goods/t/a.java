package com.xunmeng.pinduoduo.goods.t;

import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import com.aimi.android.common.callback.ICommonCallBack;
import com.aimi.android.common.util.ActivityToastUtil;
import com.google.gson.JsonObject;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.goods.ProductDetailFragment;
import com.xunmeng.pinduoduo.goods.entity.GoodsDynamicSection;
import com.xunmeng.pinduoduo.goods.util.ae;
import com.xunmeng.pinduoduo.goods.util.j;
import com.xunmeng.pinduoduo.goods.util.m;
import com.xunmeng.pinduoduo.goods.util.n;
import com.xunmeng.pinduoduo.goods.util.p;
import com.xunmeng.pinduoduo.util.ImString;
import org.json.JSONObject;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class a {
    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ void d(Context context, JSONObject jSONObject) {
        ProductDetailFragment d;
        if (jSONObject != null && jSONObject.optInt("code", 0) == 1 && n.a(context) && (d = n.d(context)) != null) {
            d.x();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ void e(Context context, JSONObject jSONObject) {
        ProductDetailFragment d;
        if (jSONObject != null && jSONObject.optInt("code", 0) == 1 && n.a(context) && (d = n.d(context)) != null) {
            d.x();
        }
    }

    public void a(final Context context, String str, String str2) {
        if (l.R("add", str)) {
            p.g(null, str2, new ICommonCallBack(this, context) { // from class: com.xunmeng.pinduoduo.goods.t.b

                /* renamed from: a  reason: collision with root package name */
                private final a f16189a;
                private final Context b;

                @Override // com.aimi.android.common.callback.ICommonCallBack
                public void invoke(int i, Object obj) {
                    this.f16189a.i(this.b, i, (JsonObject) obj);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f16189a = this;
                    this.b = context;
                }
            });
        } else if (l.R("remove", str)) {
            p.h(null, str2, new ICommonCallBack(this, context) { // from class: com.xunmeng.pinduoduo.goods.t.c

                /* renamed from: a  reason: collision with root package name */
                private final a f16190a;
                private final Context b;

                @Override // com.aimi.android.common.callback.ICommonCallBack
                public void invoke(int i, Object obj) {
                    this.f16190a.h(this.b, i, (JsonObject) obj);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f16190a = this;
                    this.b = context;
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ void f(Context context, ICommonCallBack iCommonCallBack, int i, JsonObject jsonObject) {
        if (!n.a(context)) {
            return;
        }
        if (i == 0) {
            ActivityToastUtil.showActivityToast(n.c(context), ImString.getString((int) R.string.goods_detail_navigation_notice_not_get));
            if (iCommonCallBack != null) {
                iCommonCallBack.invoke(0, null);
                return;
            }
            return;
        }
        ActivityToastUtil.showActivityToast(n.c(context), ImString.getString((int) R.string.goods_detail_local_push_request_failure));
    }

    private String j(Context context, int i) {
        JsonObject data;
        ProductDetailFragment d = n.d(context);
        String str = null;
        if (d != null) {
            GoodsDynamicSection g = com.xunmeng.pinduoduo.goods.model.n.g(d.z());
            if (g != null && (data = g.getData()) != null) {
                data.addProperty("has_notify", Integer.valueOf(i));
                str = com.xunmeng.pinduoduo.basekit.util.l.j(data, "want_buy_tip");
            }
            com.xunmeng.pinduoduo.goods.navigation.b W = d.W();
            if (W != null) {
                W.b(d.z(), d.X());
            }
        }
        return str;
    }

    public void b(final Context context, String str, String str2, final String str3, final ICommonCallBack<Object> iCommonCallBack) {
        ProductDetailFragment d;
        if (!n.a(context) || (d = n.d(context)) == null) {
            return;
        }
        if (l.R("add", str)) {
            p.g(d.requestTag(), str2, new ICommonCallBack(this, context, str3, iCommonCallBack) { // from class: com.xunmeng.pinduoduo.goods.t.d

                /* renamed from: a  reason: collision with root package name */
                private final a f16191a;
                private final Context b;
                private final String c;
                private final ICommonCallBack d;

                @Override // com.aimi.android.common.callback.ICommonCallBack
                public void invoke(int i, Object obj) {
                    this.f16191a.g(this.b, this.c, this.d, i, (JsonObject) obj);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f16191a = this;
                    this.b = context;
                    this.c = str3;
                    this.d = iCommonCallBack;
                }
            });
        } else if (l.R("remove", str)) {
            p.h(d.requestTag(), str2, new ICommonCallBack(context, iCommonCallBack) { // from class: com.xunmeng.pinduoduo.goods.t.e

                /* renamed from: a  reason: collision with root package name */
                private final Context f16192a;
                private final ICommonCallBack b;

                @Override // com.aimi.android.common.callback.ICommonCallBack
                public void invoke(int i, Object obj) {
                    a.f(this.f16192a, this.b, i, (JsonObject) obj);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f16192a = context;
                    this.b = iCommonCallBack;
                }
            });
        }
    }

    public void c(final Context context, JsonObject jsonObject, String str) {
        if (!TextUtils.isEmpty(str)) {
            jsonObject.addProperty("wantBuyTip", ae.k(str));
        }
        Activity c = n.c(context);
        if (c == null) {
            return;
        }
        String p = m.p();
        if (j.l()) {
            com.xunmeng.pinduoduo.goods.j.b.b().b(p).d(jsonObject.toString()).l(new com.xunmeng.pinduoduo.popup.highlayer.a.a(context) { // from class: com.xunmeng.pinduoduo.goods.t.f
                private final Context b;

                @Override // com.xunmeng.pinduoduo.popup.highlayer.a.a
                public void a(JSONObject jSONObject) {
                    a.e(this.b, jSONObject);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.b = context;
                }
            }).n(c);
        } else {
            com.xunmeng.pinduoduo.popup.j.w().b(p).d(jsonObject.toString()).i().r(new com.xunmeng.pinduoduo.popup.highlayer.a.a(context) { // from class: com.xunmeng.pinduoduo.goods.t.g
                private final Context b;

                @Override // com.xunmeng.pinduoduo.popup.highlayer.a.a
                public void a(JSONObject jSONObject) {
                    a.d(this.b, jSONObject);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.b = context;
                }
            }).A(c);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void g(Context context, String str, ICommonCallBack iCommonCallBack, int i, JsonObject jsonObject) {
        if (!n.a(context)) {
            return;
        }
        if (i == 0 && jsonObject != null) {
            jsonObject.addProperty("success", Integer.valueOf(com.xunmeng.pinduoduo.basekit.util.l.m(jsonObject, "success") ? 1 : 0));
            c(context, jsonObject, str);
            if (iCommonCallBack != null) {
                iCommonCallBack.invoke(0, null);
                return;
            }
            return;
        }
        ActivityToastUtil.showActivityToast(n.c(context), ImString.getString((int) R.string.goods_detail_local_push_request_failure));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void h(Context context, int i, JsonObject jsonObject) {
        if (!n.a(context)) {
            return;
        }
        if (i == 0) {
            j(context, 0);
            ActivityToastUtil.showActivityToast(n.c(context), ImString.getString((int) R.string.goods_detail_navigation_notice_not_get));
            return;
        }
        ActivityToastUtil.showActivityToast(n.c(context), ImString.getString((int) R.string.goods_detail_local_push_request_failure));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void i(Context context, int i, JsonObject jsonObject) {
        if (!n.a(context)) {
            return;
        }
        if (i == 0 && jsonObject != null) {
            String j = j(context, 1);
            jsonObject.addProperty("success", Integer.valueOf(com.xunmeng.pinduoduo.basekit.util.l.m(jsonObject, "success") ? 1 : 0));
            c(context, jsonObject, j);
            return;
        }
        ActivityToastUtil.showActivityToast(n.c(context), ImString.getString((int) R.string.goods_detail_local_push_request_failure));
    }
}
