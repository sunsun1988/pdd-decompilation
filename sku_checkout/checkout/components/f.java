package com.xunmeng.pinduoduo.sku_checkout.checkout.components;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import com.aimi.android.common.stat.EventStat;
import com.aimi.android.common.stat.EventWrapper;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pdd_av_foundation.pddvideocapturekitapi.base.service.EditAndPublishJsService;
import com.xunmeng.pinduoduo.aop_defensor.p;
import com.xunmeng.pinduoduo.basekit.util.JSONFormatUtils;
import com.xunmeng.pinduoduo.common.track.EventTrackSafetyUtils;
import com.xunmeng.pinduoduo.lego.service.ILegoModuleService;
import com.xunmeng.pinduoduo.lego.service.l;
import com.xunmeng.pinduoduo.lego.service.m;
import com.xunmeng.pinduoduo.lego.service.n;
import com.xunmeng.pinduoduo.sku.n.o;
import com.xunmeng.pinduoduo.sku.n.s;
import com.xunmeng.router.Router;
import java.util.List;
import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class f {

    /* renamed from: a  reason: collision with root package name */
    public static com.android.efix.a f21289a;
    protected m b;
    public ViewGroup c;
    public int d;
    public com.xunmeng.pinduoduo.sku_checkout.g.a f;
    private l m;
    private n n = new n();
    private boolean o = false;
    private boolean p = false;
    public boolean e = com.xunmeng.pinduoduo.sku_checkout.i.a.bK();

    private l q(Context context) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{context}, this, f21289a, false, 23125);
        if (c.f1422a) {
            return (l) c.b;
        }
        if (context == null) {
            return null;
        }
        return ((ILegoModuleService) Router.build("LegoSDKEngine").getModuleService(ILegoModuleService.class)).ofBusiness(context, ILegoModuleService.Biz.ORDER, "ProductTopLegoViewHolder");
    }

    public void g() {
        Context context;
        if (com.android.efix.d.c(new Object[0], this, f21289a, false, 23113).f1422a) {
            return;
        }
        if (o.b(this.c.getContext()) != null) {
            context = o.b(this.c.getContext());
        } else {
            context = this.c.getContext();
        }
        l q = q(context);
        this.m = q;
        if (q != null) {
            q.a(2054, new com.xunmeng.pinduoduo.lego.service.a() { // from class: com.xunmeng.pinduoduo.sku_checkout.checkout.components.f.1
                public static com.android.efix.a b;

                @Override // com.xunmeng.pinduoduo.lego.service.a
                public Object a(List<Object> list, Context context2) {
                    EventStat.Op op;
                    com.android.efix.e c = com.android.efix.d.c(new Object[]{list, context2}, this, b, false, 23111);
                    if (c.f1422a) {
                        return c.b;
                    }
                    if (list != null && com.xunmeng.pinduoduo.aop_defensor.l.u(list) >= 2) {
                        int c2 = (int) p.c((Long) com.xunmeng.pinduoduo.aop_defensor.l.y(list, 0));
                        if (c2 == 15) {
                            try {
                                int optInt = ((JSONObject) list.get(1)).optInt("sepHeight", 0);
                                if (f.this.d == 0 && f.this.f != null) {
                                    f.this.f.cs(optInt);
                                }
                            } catch (Exception e) {
                                Logger.e("ProductTopLegoViewHolder", e);
                            }
                        } else if (c2 == 7 && f.this.e) {
                            try {
                                Object obj = list.get(1);
                                if (obj instanceof JSONObject) {
                                    boolean optBoolean = ((JSONObject) obj).optBoolean("is_click", false);
                                    JSONObject optJSONObject = ((JSONObject) obj).optJSONObject(EditAndPublishJsService.LEGO_REQUEST_NAME_DATA);
                                    if (optBoolean) {
                                        op = EventStat.Op.CLICK;
                                    } else {
                                        op = EventStat.Op.IMPR;
                                    }
                                    EventTrackSafetyUtils.trackEvent(context2, EventWrapper.wrap(op), JSONFormatUtils.json2Map(optJSONObject));
                                }
                            } catch (Exception e2) {
                                Logger.e("ProductTopLegoViewHolder", e2);
                            }
                        }
                    }
                    return null;
                }
            });
            this.n.i(false);
            this.n.k(false);
            this.n.g("ProductTopLegoViewHolder");
            this.m.c(this.n);
            this.m.k(new com.xunmeng.pinduoduo.lego.service.o() { // from class: com.xunmeng.pinduoduo.sku_checkout.checkout.components.f.2

                /* renamed from: a  reason: collision with root package name */
                public static com.android.efix.a f21290a;

                @Override // com.xunmeng.pinduoduo.lego.service.o
                public void b(View view) {
                    if (com.android.efix.d.c(new Object[]{view}, this, f21290a, false, 23112).f1422a) {
                        return;
                    }
                    f.this.c.setVisibility(0);
                    if (view instanceof m) {
                        f.this.b = (m) view;
                    }
                    f.this.h(view);
                    if (f.this.f != null) {
                        f.this.f.ct();
                    }
                }

                @Override // com.xunmeng.pinduoduo.lego.service.o
                public void c(int i, String str, Exception exc) {
                    if (com.android.efix.d.c(new Object[]{new Integer(i), str, exc}, this, f21290a, false, 23121).f1422a) {
                        return;
                    }
                    Logger.logI("ProductTopLegoViewHolder", str, "0");
                }
            });
        }
    }

    public void h(View view) {
        if (com.android.efix.d.c(new Object[]{view}, this, f21289a, false, 23120).f1422a) {
            return;
        }
        this.c.removeAllViews();
        this.c.addView(view);
    }

    public void i(String str) {
        if (com.android.efix.d.c(new Object[]{str}, this, f21289a, false, 23139).f1422a) {
            return;
        }
        j(str, 0);
    }

    public void j(String str, int i) {
        com.xunmeng.pinduoduo.sku_checkout.g.a aVar;
        if (com.android.efix.d.c(new Object[]{str, new Integer(i)}, this, f21289a, false, 23140).f1422a) {
            return;
        }
        if (this.p) {
            g();
        }
        if (this.m != null && str != null) {
            try {
                com.xunmeng.pinduoduo.sku_checkout.g.a aVar2 = this.f;
                if (aVar2 != null) {
                    aVar2.cs(8);
                }
                JSONObject jSONObject = new JSONObject(str);
                int i2 = this.d;
                if (i2 == 0) {
                    jSONObject.put("comp_type", 2);
                } else if (i2 == 2) {
                    jSONObject.put("comp_type", 5);
                    jSONObject.put("fixed_height", 23);
                    jSONObject.put("fixed_width", i);
                }
                if (!this.p && this.o) {
                    if (this.d == 0 && (aVar = this.f) != null) {
                        aVar.ct();
                    }
                    this.m.i(jSONObject);
                    return;
                }
                String k = s.k("product_top_lego_bundle_template_entity", 2);
                if (TextUtils.isEmpty(k)) {
                    return;
                }
                this.o = true;
                this.p = false;
                this.m.e(k);
                this.m.g(jSONObject);
            } catch (Exception e) {
                Logger.logD("ProductTopLegoViewHolder", com.xunmeng.pinduoduo.aop_defensor.l.s(e), "0");
            }
        }
    }

    public void k() {
        if (com.android.efix.d.c(new Object[0], this, f21289a, false, 23145).f1422a) {
            return;
        }
        this.c.setVisibility(8);
    }

    public void l() {
        l lVar;
        if (!com.android.efix.d.c(new Object[0], this, f21289a, false, 23153).f1422a && (lVar = this.m) != null) {
            this.p = true;
            lVar.l();
        }
    }

    public f(ViewGroup viewGroup, int i) {
        this.d = 0;
        this.d = i;
        this.c = viewGroup;
        g();
    }
}
