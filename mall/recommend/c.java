package com.xunmeng.pinduoduo.mall.recommend;

import android.text.TextUtils;
import com.aimi.android.common.cmt.CMTCallback;
import com.aimi.android.common.http.HttpCall;
import com.aimi.android.common.mvp.MvpBasePresenter;
import com.google.devtools.build.android.desugar.runtime.ThrowableExtension;
import com.xunmeng.pinduoduo.aop_defensor.k;
import com.xunmeng.pinduoduo.basekit.http.entity.HttpError;
import com.xunmeng.pinduoduo.bolts.j;
import com.xunmeng.pinduoduo.common.c.a;
import com.xunmeng.pinduoduo.config.GoodsConfig;
import com.xunmeng.pinduoduo.mall.MallBaseFragment;
import com.xunmeng.pinduoduo.mall.c.ah;
import com.xunmeng.pinduoduo.mall.c.al;
import com.xunmeng.pinduoduo.mall.c.ao;
import com.xunmeng.pinduoduo.mall.combiner_order.CombinedOrderModel;
import com.xunmeng.pinduoduo.mall.entity.h;
import com.xunmeng.pinduoduo.mall.recommend.c;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class c implements MvpBasePresenter<f> {

    /* renamed from: a  reason: collision with root package name */
    public static com.android.efix.a f17828a;
    public f b;
    public String e;
    private a.InterfaceC0597a k;
    private int j = GoodsConfig.getPageSize();
    public al c = new al();
    public ao d = new ao();

    /* compiled from: Pdd */
    /* renamed from: com.xunmeng.pinduoduo.mall.recommend.c$1  reason: invalid class name */
    /* loaded from: classes5.dex */
    public class AnonymousClass1 extends CMTCallback<JSONObject> {

        /* renamed from: a  reason: collision with root package name */
        public static com.android.efix.a f17829a;
        final /* synthetic */ int b;
        final /* synthetic */ h c;
        final /* synthetic */ MallBaseFragment d;

        @Override // com.xunmeng.pinduoduo.basekit.http.callback.CommonCallback
        /* renamed from: f */
        public void onResponseSuccess(int i, final JSONObject jSONObject) {
            if (com.android.efix.d.c(new Object[]{new Integer(i), jSONObject}, this, f17829a, false, 9685).f1422a) {
                return;
            }
            com.xunmeng.pinduoduo.bolts.b<Void> e = com.xunmeng.pinduoduo.bolts.b.e(ThreadBiz.Mall);
            final int i2 = this.b;
            final h hVar = this.c;
            com.xunmeng.pinduoduo.bolts.b<TContinueResult> i3 = e.i("LoadCombinationData", new j(this, jSONObject, i2, hVar) { // from class: com.xunmeng.pinduoduo.mall.recommend.d
                private final c.AnonymousClass1 b;
                private final JSONObject c;
                private final int d;
                private final h e;

                @Override // com.xunmeng.pinduoduo.bolts.j
                public Object a(com.xunmeng.pinduoduo.bolts.b bVar) {
                    return this.b.h(this.c, this.d, this.e, bVar);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.b = this;
                    this.c = jSONObject;
                    this.d = i2;
                    this.e = hVar;
                }
            });
            final int i4 = this.b;
            final MallBaseFragment mallBaseFragment = this.d;
            final h hVar2 = this.c;
            i3.g("LoadCombinationData", new j(this, i4, mallBaseFragment, hVar2) { // from class: com.xunmeng.pinduoduo.mall.recommend.e
                private final c.AnonymousClass1 b;
                private final int c;
                private final MallBaseFragment d;
                private final h e;

                @Override // com.xunmeng.pinduoduo.bolts.j
                public Object a(com.xunmeng.pinduoduo.bolts.b bVar) {
                    return this.b.g(this.c, this.d, this.e, bVar);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.b = this;
                    this.c = i4;
                    this.d = mallBaseFragment;
                    this.e = hVar2;
                }
            });
        }

        @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
        public void onEndCall() {
            if (com.android.efix.d.c(new Object[0], this, f17829a, false, 9690).f1422a) {
                return;
            }
            super.onEndCall();
            c.this.b.cU();
        }

        @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
        public void onFailure(Exception exc) {
            if (com.android.efix.d.c(new Object[]{exc}, this, f17829a, false, 9687).f1422a) {
                return;
            }
            super.onFailure(exc);
            c.this.b.cS(this.b);
        }

        @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
        public void onResponseError(int i, HttpError httpError) {
            if (com.android.efix.d.c(new Object[]{new Integer(i), httpError}, this, f17829a, false, 9688).f1422a) {
                return;
            }
            super.onResponseError(i, httpError);
            c.this.b.cS(this.b);
        }

        AnonymousClass1(int i, h hVar, MallBaseFragment mallBaseFragment) {
            this.b = i;
            this.c = hVar;
            this.d = mallBaseFragment;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public final /* synthetic */ com.xunmeng.pinduoduo.mall.entity.j h(JSONObject jSONObject, int i, h hVar, com.xunmeng.pinduoduo.bolts.b bVar) throws Exception {
            return c.this.c.d(jSONObject, i, c.this.d, hVar.p());
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public final /* synthetic */ Object g(int i, MallBaseFragment mallBaseFragment, h hVar, com.xunmeng.pinduoduo.bolts.b bVar) throws Exception {
            CombinedOrderModel i2;
            com.xunmeng.pinduoduo.mall.entity.j jVar = (com.xunmeng.pinduoduo.mall.entity.j) bVar.l();
            if (jVar == null) {
                return null;
            }
            c.this.b.cT(i, jVar);
            List<MallRecommendGoods> d = jVar.d();
            if (!d.isEmpty()) {
                new ArrayList(d.size()).addAll(d);
                if (mallBaseFragment != null && hVar.o() != null && hVar.o().d() && (i2 = CombinedOrderModel.i(mallBaseFragment.getContext(), c.this.e)) != null) {
                    i2.e.a(d, hVar.o());
                }
            }
            return null;
        }
    }

    public void h(MallBaseFragment mallBaseFragment, h hVar, String str) {
        if (com.android.efix.d.c(new Object[]{mallBaseFragment, hVar, str}, this, f17828a, false, 9689).f1422a) {
            return;
        }
        int k = hVar.k();
        int i = this.j * (k - 1);
        if (k == 1) {
            this.d.a(0);
            this.d.d();
        }
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("mall_id", hVar.i());
            jSONObject.put("app_name", "mall_bottom");
            jSONObject.put("offset", String.valueOf(i));
            jSONObject.put("count", String.valueOf(this.j));
            jSONObject.put("list_id", hVar.n());
            jSONObject.put("goods_id", hVar.l());
            jSONObject.put("page_from", "39");
            jSONObject.put("exist_board_id_list", this.d.e());
            jSONObject.put("last_page_board_goods_index", this.d.b());
            jSONObject.put("page_sn", "10039");
            if (!TextUtils.isEmpty(hVar.m())) {
                jSONObject.put("refer_page_sn", hVar.m());
            }
            if (!TextUtils.isEmpty(str)) {
                jSONObject.put("x_query", str);
            }
            com.xunmeng.pinduoduo.app_dynamic_view.e.e.g(jSONObject, "mall_page.html");
            jSONObject.put("rec_item_type_list", k.c("[0,1,2,3,4]"));
        } catch (JSONException e) {
            ThrowableExtension.printStackTrace(e);
        }
        com.xunmeng.pinduoduo.mall.c.d.h(jSONObject, "msn", hVar.j());
        HttpCall.get().method("POST").url(ah.k()).params(jSONObject.toString()).tag(mallBaseFragment.requestTag()).header(com.xunmeng.pinduoduo.t.a.c()).callback(new AnonymousClass1(k, hVar, mallBaseFragment)).build().execute();
    }

    public c(String str) {
        this.e = str;
    }

    @Override // com.aimi.android.common.mvp.MvpBasePresenter
    public void detachView(boolean z) {
    }

    public void f(a.InterfaceC0597a interfaceC0597a) {
        this.k = interfaceC0597a;
    }

    @Override // com.aimi.android.common.mvp.MvpBasePresenter
    /* renamed from: g */
    public void attachView(f fVar) {
        this.b = fVar;
    }

    public void i(String str) {
        this.e = str;
    }
}
