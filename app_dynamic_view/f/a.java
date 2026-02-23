package com.xunmeng.pinduoduo.app_dynamic_view.f;

import android.content.Context;
import android.support.v7.widget.RecyclerView;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import com.aimi.android.common.g.c;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.api_router.interfaces.RouterService;
import com.xunmeng.pinduoduo.app_dynamic_view.b.e;
import com.xunmeng.pinduoduo.app_dynamic_view.e.d;
import com.xunmeng.pinduoduo.app_dynamic_view.e.h;
import com.xunmeng.pinduoduo.app_dynamic_view.e.k;
import com.xunmeng.pinduoduo.app_dynamic_view.entity.DynamicViewEntity;
import com.xunmeng.pinduoduo.app_dynamic_view.widgets.TemplateLoadingView;
import com.xunmeng.pinduoduo.base.fragment.PDDFragment;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.lego.service.ILegoModuleService;
import com.xunmeng.pinduoduo.ui.widget.SimpleHolder;
import com.xunmeng.pinduoduo.util.aa;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class a<T extends DynamicViewEntity> extends SimpleHolder<T> {

    /* renamed from: a  reason: collision with root package name */
    private int f7282a;
    private e b;
    private final boolean c;
    protected Context g;
    protected T h;
    protected int i;
    protected int j;
    protected int k;
    protected int l;
    protected int m;
    protected int n;
    protected int o;
    protected TemplateLoadingView p;
    protected Map<String, Object> q;
    protected RecyclerView.Adapter r;
    protected boolean s;
    protected PDDFragment t;

    /* JADX INFO: Access modifiers changed from: package-private */
    public Object A(List<Object> list) {
        JSONObject jSONObject;
        T t;
        if (list != null && !list.isEmpty() && this.h != null) {
            boolean z = false;
            if (!(l.y(list, 0) instanceof JSONObject) || (jSONObject = (JSONObject) l.y(list, 0)) == null) {
                return null;
            }
            boolean optBoolean = jSONObject.optBoolean("disable_refresh", false);
            if (this.c && jSONObject.optBoolean("invalidate_view_size", false)) {
                z = true;
            }
            h.a(this.h.getJSONObjectData(), jSONObject.optJSONObject("key_path_values"));
            if (z && (t = this.h) != null) {
                t.getClientExtraData().remove("dynamic_view_size_width");
                this.h.getClientExtraData().remove("dynamic_view_size_height");
                com.xunmeng.pinduoduo.app_dynamic_view.e.a h = d.h(this.h, new com.xunmeng.pinduoduo.app_dynamic_view.e.a(this.i, this.j), ILegoModuleService.Biz.UNKNOWN, "app_dynamic_update");
                v(h.a(), h.b(), this.o);
            }
            if (!optBoolean) {
                bindData(this.h);
            }
            e eVar = this.b;
            if (eVar != null) {
                eVar.a(this.h, jSONObject);
            }
        }
        return null;
    }

    public void u(int i, int i2) {
        w(i, i2, 0, false);
    }

    public void v(int i, int i2, int i3) {
        w(i, i2, i3, false);
    }

    public Map<String, String> C(JSONObject jSONObject) {
        try {
            JSONObject optJSONObject = jSONObject.optJSONObject("stat_track");
            k.g(optJSONObject, this.h);
            if (this.s) {
                return k.b(this.t, optJSONObject, F(), y(), true);
            }
            return k.a(this.g, optJSONObject, F(), y());
        } catch (Exception e) {
            Logger.logE("BaseDynamicViewHolder", e.toString(), "0");
            return null;
        }
    }

    public void D(JSONObject jSONObject, Map<String, String> map) {
        String optString = jSONObject.optString("link_url");
        if (!TextUtils.isEmpty(optString)) {
            RouterService.getInstance().go(this.itemView.getContext(), optString, map);
        }
    }

    public void E(View view) {
        if (view != null && (this.itemView instanceof ViewGroup)) {
            ViewGroup viewGroup = (ViewGroup) this.itemView;
            if (viewGroup.getChildCount() > 0) {
                viewGroup.removeAllViews();
            }
            viewGroup.addView(view, new ViewGroup.LayoutParams(-1, -1));
        }
    }

    public void H(String str, Object obj) {
        if (this.q == null) {
            this.q = new HashMap(1);
        }
        l.I(this.q, str, obj);
    }

    public void w(int i, int i2, int i3, boolean z) {
        if (z) {
            if (this.k != i) {
                this.k = i;
                this.i = ScreenUtil.dip2px(this.m);
            }
            if (this.l != i2) {
                this.l = i2;
                this.j = ScreenUtil.dip2px(this.n);
            }
            this.m = i;
            this.n = this.l - i3;
            this.o = ScreenUtil.dip2px(i3);
        } else {
            if (this.i != i) {
                this.i = i;
                this.k = ScreenUtil.px2dip(i);
            }
            if (this.j != i2) {
                this.j = i2;
                this.l = ScreenUtil.px2dip(i2);
            }
            this.m = this.k;
            this.n = this.l - ScreenUtil.px2dip(i3);
            this.o = i3;
        }
        ViewGroup.LayoutParams layoutParams = this.itemView.getLayoutParams();
        if (layoutParams != null) {
            if (this.j != layoutParams.height) {
                layoutParams.height = this.j;
                this.itemView.setLayoutParams(layoutParams);
            }
            if (this.j == 0) {
                l.T(this.itemView, 8);
            } else {
                l.T(this.itemView, 0);
            }
        }
    }

    public a(View view) {
        super(view);
        this.f7282a = -1;
        this.s = false;
        this.c = com.xunmeng.pinduoduo.e.e.c("ab_dynamic_view_enable_update_size_6800", true);
        this.g = view.getContext();
        TemplateLoadingView templateLoadingView = (TemplateLoadingView) findById(R.id.pdd_res_0x7f09163a);
        this.p = templateLoadingView;
        if (templateLoadingView != null) {
            templateLoadingView.setOnClickListener(new View.OnClickListener() { // from class: com.xunmeng.pinduoduo.app_dynamic_view.f.a.1
                @Override // android.view.View.OnClickListener
                public void onClick(View view2) {
                    String str;
                    StringBuilder sb = new StringBuilder();
                    sb.append("templateLoadingView click ");
                    if (a.this.h != null) {
                        str = a.this.h.toString();
                    } else {
                        str = com.pushsdk.a.d;
                    }
                    sb.append(str);
                    Logger.logE("BaseDynamicViewHolder", sb.toString(), "0");
                    a aVar = a.this;
                    aVar.bindData(aVar.h);
                }
            });
        }
    }

    public Object B(List<Object> list) {
        JSONObject jSONObject;
        if (aa.a()) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u0007243", "0");
            return null;
        } else if (list == null || list.isEmpty() || !(l.y(list, 0) instanceof JSONObject) || (jSONObject = (JSONObject) l.y(list, 0)) == null) {
            return null;
        } else {
            Map<String, String> C = C(jSONObject);
            k.f(C, this.h);
            D(jSONObject, C);
            return null;
        }
    }

    public boolean I() {
        return c.f().g();
    }

    public void G(Map<String, Object> map) {
        this.q = map;
    }

    public void x(int i) {
        this.f7282a = i;
    }

    public Map<String, Object> F() {
        return this.q;
    }

    public int y() {
        return this.f7282a;
    }

    public T z() {
        return this.h;
    }
}
