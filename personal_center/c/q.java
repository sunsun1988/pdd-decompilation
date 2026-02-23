package com.xunmeng.pinduoduo.personal_center.c;

import android.content.Context;
import android.support.v7.widget.RecyclerView;
import android.view.MotionEvent;
import android.view.View;
import com.xunmeng.core.ab.AbTest;
import com.xunmeng.pinduoduo.api_router.PageUrlJoint;
import com.xunmeng.pinduoduo.api_router.interfaces.RouterService;
import com.xunmeng.pinduoduo.common.track.EventTrackSafetyUtils;
import com.xunmeng.pinduoduo.glide.GlideUtils;
import com.xunmeng.pinduoduo.personal_center.entity.IconConfig;
import com.xunmeng.pinduoduo.util.aa;
import com.xunmeng.pinduoduo.widget.IconSVGView;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public abstract class q extends RecyclerView.ViewHolder implements View.OnClickListener, com.xunmeng.pinduoduo.personal_center.f.a {
    private static final boolean d = AbTest.isTrue("ab_personal_icon_click_hl_6960", false);

    /* renamed from: a  reason: collision with root package name */
    private com.xunmeng.pinduoduo.personal_center.a f19152a;
    protected Map<Integer, g> f;
    protected Map<String, JSONObject> g;

    protected abstract int b();

    protected abstract int c(int i);

    private EventTrackSafetyUtils.Builder e(JSONObject jSONObject) {
        EventTrackSafetyUtils.Builder with = EventTrackSafetyUtils.with(this.itemView.getContext());
        if (jSONObject == null) {
            return with;
        }
        JSONArray names = jSONObject.names();
        if (names != null && names.length() > 0) {
            for (int i = 0; i < names.length(); i++) {
                String optString = names.optString(i);
                with.append(optString, jSONObject.opt(optString));
            }
        }
        return with;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void k() {
        for (g gVar : this.f.values()) {
            gVar.e.l();
        }
    }

    public q(View view) {
        super(view);
        this.f = new HashMap(6);
        this.g = new HashMap();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void i(com.xunmeng.pinduoduo.personal_center.entity.g gVar, JSONObject jSONObject) {
        IconConfig iconConfig;
        JSONObject optJSONObject;
        List<IconConfig> m = gVar.m();
        for (int i = 0; i < b(); i++) {
            g gVar2 = (g) com.xunmeng.pinduoduo.aop_defensor.l.h(this.f, Integer.valueOf(c(i)));
            if (gVar2 != null) {
                if (i >= com.xunmeng.pinduoduo.aop_defensor.l.u(m) || (iconConfig = (IconConfig) com.xunmeng.pinduoduo.aop_defensor.l.y(m, i)) == null) {
                    return;
                }
                String name = iconConfig.getName();
                JSONObject optJSONObject2 = jSONObject.optJSONObject(name);
                if (optJSONObject2 != null && (optJSONObject = optJSONObject2.optJSONObject("track_info")) != null) {
                    if (!optJSONObject.has("page_el_sn")) {
                        try {
                            optJSONObject.putOpt("page_el_sn", iconConfig.getPageElSn());
                        } catch (JSONException unused) {
                        }
                    }
                    com.xunmeng.pinduoduo.aop_defensor.l.I(this.g, name, optJSONObject);
                }
                gVar2.e.n(optJSONObject2);
                gVar2.b.setTag(iconConfig);
                gVar2.b.setOnClickListener(this);
                com.xunmeng.pinduoduo.aop_defensor.l.O(gVar2.d, iconConfig.text);
                final IconSVGView iconSVGView = gVar2.c;
                if (d) {
                    gVar2.b.setOnTouchListener(new View.OnTouchListener() { // from class: com.xunmeng.pinduoduo.personal_center.c.q.1
                        @Override // android.view.View.OnTouchListener
                        public boolean onTouch(View view, MotionEvent motionEvent) {
                            if (motionEvent.getAction() == 0) {
                                iconSVGView.setColorFilter(view.getResources().getColor(R.color.pdd_res_0x7f060196));
                                return false;
                            } else if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
                                iconSVGView.setColorFilter(view.getResources().getColor(R.color.pdd_res_0x7f060197));
                                return false;
                            } else {
                                return false;
                            }
                        }
                    });
                }
                if (iconConfig.imgUrl != null) {
                    GlideUtils.with(this.itemView.getContext()).load(iconConfig.getImgUrl()).fitCenter().imageCDNParams(GlideUtils.ImageCDNParams.QUARTER_SCREEN).into(iconSVGView);
                }
            }
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        g gVar;
        if (!aa.a() && (gVar = (g) com.xunmeng.pinduoduo.aop_defensor.l.h(this.f, Integer.valueOf(view.getId()))) != null) {
            Object tag = gVar.b.getTag();
            if (tag instanceof IconConfig) {
                IconConfig iconConfig = (IconConfig) tag;
                EventTrackSafetyUtils.Builder e = e((JSONObject) com.xunmeng.pinduoduo.aop_defensor.l.h(this.g, iconConfig.name));
                if (com.xunmeng.pinduoduo.aop_defensor.l.M(e.getEventMap()) == 0) {
                    e = e.append("page_el_sn", iconConfig.page_el_sn);
                }
                Map<String, String> track = e.click().track();
                if (iconConfig.extra != null && !com.aimi.android.common.auth.b.K()) {
                    com.xunmeng.pinduoduo.personal_center.a aVar = this.f19152a;
                    if (aVar != null) {
                        aVar.w(iconConfig.url);
                    }
                    RouterService routerService = RouterService.getInstance();
                    Context context = this.itemView.getContext();
                    routerService.builder(context, "login.html?login_scene=" + iconConfig.extra.f19173a).t(track).x(1000, this.f19152a.x()).r();
                } else if (iconConfig.url != null) {
                    RouterService routerService2 = RouterService.getInstance();
                    Context context2 = this.itemView.getContext();
                    routerService2.go(context2, PageUrlJoint.pageUrlWithSuffix(iconConfig.url) + "needs_login=1", track);
                }
            }
        }
    }

    public void h(com.xunmeng.pinduoduo.personal_center.a aVar) {
        this.f19152a = aVar;
    }

    @Override // com.xunmeng.pinduoduo.personal_center.f.a
    public Map<String, JSONObject> j() {
        return this.g;
    }
}
