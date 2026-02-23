package com.xunmeng.pinduoduo.order.c;

import android.content.Context;
import android.support.v7.widget.RecyclerView;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import com.xunmeng.core.log.Logger;
import com.xunmeng.el.v8.core.Parser;
import com.xunmeng.pinduoduo.base.fragment.BaseFragment;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.lego.service.ILegoModuleService;
import com.xunmeng.pinduoduo.lego.service.n;
import com.xunmeng.pinduoduo.lego.v8.view.LegoView;
import com.xunmeng.pinduoduo.order.OrderFragment;
import com.xunmeng.pinduoduo.order.utils.ac;
import com.xunmeng.pinduoduo.order.utils.w;
import com.xunmeng.pinduoduo.order.utils.z;
import java.util.HashMap;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class k extends RecyclerView.ViewHolder {

    /* renamed from: a  reason: collision with root package name */
    public static com.android.efix.a f18719a;
    LegoView b;
    private BaseFragment f;
    private LinearLayout g;
    private final int h;
    private final com.xunmeng.pinduoduo.order.entity.g i;

    private void k(JSONObject jSONObject) {
        if (com.android.efix.d.c(new Object[]{jSONObject}, this, f18719a, false, 10299).f1422a) {
            return;
        }
        BaseFragment baseFragment = this.f;
        if (baseFragment instanceof OrderFragment) {
            ((OrderFragment) baseFragment).O(jSONObject);
        }
    }

    public void c(int i) {
        BaseFragment baseFragment;
        if (!com.android.efix.d.c(new Object[]{new Integer(i)}, this, f18719a, false, 10276).f1422a && (baseFragment = this.f) != null && baseFragment.getActivity() != null && this.g != null) {
            j(i);
        }
    }

    public void d(View view) {
        if (com.android.efix.d.c(new Object[]{view}, this, f18719a, false, 10281).f1422a) {
            return;
        }
        com.xunmeng.pinduoduo.order.utils.a.a.m("ORDER_OFTEN_BUY_TWO");
        com.xunmeng.pinduoduo.order.utils.a.a.m("ORDER_OFTEN_BUY");
        com.xunmeng.pinduoduo.aop_defensor.l.T(view, 8);
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        layoutParams.height = 0;
        layoutParams.width = 0;
        view.setLayoutParams(layoutParams);
    }

    public Object e(List list) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{list}, this, f18719a, false, 10296);
        if (c.f1422a) {
            return c.b;
        }
        Logger.logI("TopComponentLegoHolder", "arguments: " + list, "0");
        if (list.isEmpty()) {
            return null;
        }
        Object y = com.xunmeng.pinduoduo.aop_defensor.l.y(list, 0);
        if (y instanceof Parser.Node) {
            Object a2 = com.xunmeng.el.v8.c.a.a((Parser.Node) y);
            if (a2 instanceof JSONObject) {
                JSONObject jSONObject = (JSONObject) a2;
                Logger.logI("TopComponentLegoHolder", "data: " + a2, "0");
                int optInt = jSONObject.optInt("type");
                JSONObject optJSONObject = jSONObject.optJSONObject("data_dic");
                if (optInt == 1 && optJSONObject != null) {
                    k(optJSONObject);
                }
            }
        }
        return null;
    }

    private void j(int i) {
        String str = "ORDER_OFTEN_BUY_TWO";
        if (com.android.efix.d.c(new Object[]{new Integer(i)}, this, f18719a, false, 10283).f1422a) {
            return;
        }
        try {
            JSONArray optJSONArray = new JSONObject(com.xunmeng.pinduoduo.order.utils.a.a.i(com.xunmeng.pinduoduo.order.utils.a.ag(i))).optJSONArray("components");
            String n = com.xunmeng.pinduoduo.order.utils.a.a.n("ORDER_OFTEN_BUY");
            String n2 = com.xunmeng.pinduoduo.order.utils.a.a.n("ORDER_OFTEN_BUY_TWO");
            if (optJSONArray != null && optJSONArray.length() > 0) {
                JSONObject jSONObject = optJSONArray.getJSONObject(0);
                int optInt = jSONObject.optInt("template_id");
                if (optInt >= this.h) {
                    n = n2;
                }
                if (TextUtils.isEmpty(n)) {
                    z.m(z.c, "TopComponentLegoHolder#bindData() no lego template", new HashMap());
                    d(this.itemView);
                    return;
                }
                int dip2px = ScreenUtil.dip2px(jSONObject.optInt("height"));
                BaseFragment baseFragment = this.f;
                if (baseFragment != null) {
                    jSONObject.put("page_context", baseFragment.getPageContext());
                    jSONObject.put("tab", i);
                }
                this.b.z(2063, new com.xunmeng.pinduoduo.lego.v8.g.b() { // from class: com.xunmeng.pinduoduo.order.c.k.1
                    public static com.android.efix.a b;

                    @Override // com.xunmeng.pinduoduo.lego.v8.g.b
                    public Object a(List list, Context context) throws Exception {
                        com.android.efix.e c = com.android.efix.d.c(new Object[]{list, context}, this, b, false, 10253);
                        if (c.f1422a) {
                            return c.b;
                        }
                        return k.this.e(list);
                    }
                });
                if (optInt < this.h) {
                    str = "ORDER_OFTEN_BUY";
                }
                if (ac.e(com.xunmeng.pinduoduo.order.utils.a.a.k(str), this.i)) {
                    if (com.xunmeng.pinduoduo.order.utils.c.J() && this.i.f18758a) {
                        this.b = ac.d(this.itemView.getContext(), "TopComponentLegoHolder.order_often_buy_lego_view");
                    }
                    this.b.j(n);
                    this.i.f18758a = true;
                }
                ViewGroup.LayoutParams layoutParams = new ViewGroup.LayoutParams(-1, dip2px);
                LinearLayout linearLayout = this.g;
                if (linearLayout != null) {
                    linearLayout.removeAllViews();
                    this.g.addView(this.b, layoutParams);
                }
                this.b.m(jSONObject);
                Logger.logI(com.pushsdk.a.d, "\u0005\u00074gb", "0");
                return;
            }
            Logger.logE(com.pushsdk.a.d, "\u0005\u00074gc", "0");
            z.m(z.d, "TopComponentLegoHolder#bindData() no lego elements", new HashMap());
            d(this.itemView);
        } catch (Exception e) {
            d(this.itemView);
            HashMap hashMap = new HashMap();
            com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "Exception", String.valueOf(e));
            z.m(z.b, "TopComponentLegoHolder#bindData() Exception: legoView failed", hashMap);
            Logger.e("TopComponentLegoHolder", e);
        }
    }

    public k(View view, BaseFragment baseFragment) {
        super(view);
        this.h = w.d();
        this.i = new com.xunmeng.pinduoduo.order.entity.g();
        this.g = (LinearLayout) view.findViewById(R.id.pdd_res_0x7f09051d);
        this.f = baseFragment;
        if (com.xunmeng.pinduoduo.order.utils.c.J()) {
            this.b = ac.d(view.getContext(), "TopComponentLegoHolder.order_often_buy_lego_view");
            return;
        }
        com.xunmeng.pinduoduo.lego.v8.core.c cVar = new com.xunmeng.pinduoduo.lego.v8.core.c(view.getContext());
        n nVar = new n();
        this.b = com.xunmeng.pinduoduo.lego.v8.view.c.b().c(view.getContext(), ILegoModuleService.Biz.ORDER, "TopComponentLegoHolder.order_often_buy_lego_view");
        cVar.cd();
        nVar.i(false);
        cVar.bt(nVar);
        this.b.setLegoContext(cVar);
    }
}
