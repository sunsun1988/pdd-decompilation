package com.xunmeng.pinduoduo.personal_center.c;

import android.content.Context;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.support.v7.widget.RecyclerView;
import android.text.TextUtils;
import android.view.View;
import com.xunmeng.core.log.Logger;
import com.xunmeng.core.track.ITracker;
import com.xunmeng.core.track.api.IEventTrack;
import com.xunmeng.pinduoduo.api_router.PageUrlJoint;
import com.xunmeng.pinduoduo.api_router.interfaces.RouterService;
import com.xunmeng.pinduoduo.glide.GlideUtils;
import com.xunmeng.pinduoduo.personal_center.entity.IconConfig;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;
import com.xunmeng.pinduoduo.ui.widget.gnl.ViewPressedStateTintUtil;
import com.xunmeng.pinduoduo.util.aa;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class u extends RecyclerView.ViewHolder implements View.OnClickListener {
    private static final int[] j = {R.id.pdd_res_0x7f091c9a, R.id.pdd_res_0x7f091c9d, R.id.pdd_res_0x7f091c9c, R.id.pdd_res_0x7f091c99, R.id.pdd_res_0x7f091c98};

    /* renamed from: a  reason: collision with root package name */
    public Context f19160a;
    public com.xunmeng.pinduoduo.arch.foundation.a.a<String> b;
    private List<IconConfig> e;
    private Map<String, JSONObject> f;
    private List<IconConfig> g;
    private List<g> h;
    private com.xunmeng.pinduoduo.personal_center.a i;

    private void n() {
        for (int i = 0; i < com.xunmeng.pinduoduo.aop_defensor.l.u(this.h); i++) {
            IconConfig l = l(i);
            IEventTrack.Builder k = k((JSONObject) com.xunmeng.pinduoduo.aop_defensor.l.h(this.f, l.name));
            if (com.xunmeng.pinduoduo.aop_defensor.l.M(k.getEventMap()) == 0) {
                k = k.append("page_el_sn", l.page_el_sn);
            }
            k.impr().track();
        }
    }

    private void o(IconConfig iconConfig) {
        for (int i = 0; i < com.xunmeng.pinduoduo.aop_defensor.l.u(this.h); i++) {
            IconConfig l = l(i);
            if (l.name != null && com.xunmeng.pinduoduo.aop_defensor.l.R(l.name, iconConfig.name)) {
                ((g) com.xunmeng.pinduoduo.aop_defensor.l.y(this.h, i)).e.l();
            }
        }
    }

    private void p() {
        for (int i = 0; i < com.xunmeng.pinduoduo.aop_defensor.l.u(this.h); i++) {
            ((g) com.xunmeng.pinduoduo.aop_defensor.l.y(this.h, i)).e.l();
        }
    }

    private IconConfig l(int i) {
        IconConfig iconConfig;
        List<IconConfig> list = this.e;
        if (list != null && com.xunmeng.pinduoduo.aop_defensor.l.u(list) > i) {
            iconConfig = (IconConfig) com.xunmeng.pinduoduo.aop_defensor.l.y(this.e, i);
        } else {
            iconConfig = null;
        }
        if (iconConfig == null) {
            return (IconConfig) com.xunmeng.pinduoduo.aop_defensor.l.y(this.g, i);
        }
        return iconConfig;
    }

    private void m(IconConfig iconConfig) {
        String str;
        IEventTrack.Builder k = k((JSONObject) com.xunmeng.pinduoduo.aop_defensor.l.h(this.f, iconConfig.name));
        if (com.xunmeng.pinduoduo.aop_defensor.l.M(k.getEventMap()) == 0) {
            k = k.append("page_el_sn", iconConfig.page_el_sn);
        }
        Map<String, String> track = k.click().track();
        if (iconConfig.extra != null && !com.aimi.android.common.auth.b.K()) {
            this.i.w(iconConfig.url);
            RouterService.getInstance().builder(this.f19160a, "login.html?login_scene=" + iconConfig.extra.f19173a).t(track).x(1000, this.i.x()).r();
            return;
        }
        RouterService routerService = RouterService.getInstance();
        Context context = this.f19160a;
        if (!TextUtils.isEmpty(iconConfig.url)) {
            str = PageUrlJoint.pageUrlWithSuffix(iconConfig.url) + "needs_login=1";
        } else {
            str = iconConfig.url;
        }
        routerService.go(context, str, track);
    }

    public void c(com.xunmeng.pinduoduo.personal_center.entity.f fVar, JSONObject jSONObject) {
        JSONObject optJSONObject;
        if (fVar != null) {
            d(fVar);
        }
        if (jSONObject == null) {
            p();
            return;
        }
        List<IconConfig> list = this.e;
        if (list != null && com.xunmeng.pinduoduo.aop_defensor.l.u(list) > 0) {
            this.f.clear();
            for (int i = 0; i < com.xunmeng.pinduoduo.aop_defensor.l.u(this.e) && i < com.xunmeng.pinduoduo.aop_defensor.l.u(this.h); i++) {
                IconConfig l = l(i);
                g gVar = (g) com.xunmeng.pinduoduo.aop_defensor.l.y(this.h, i);
                String name = l.getName();
                JSONObject optJSONObject2 = jSONObject.optJSONObject(name);
                if (optJSONObject2 != null && (optJSONObject = optJSONObject2.optJSONObject("track_info")) != null) {
                    if (!optJSONObject.has("page_el_sn")) {
                        try {
                            optJSONObject.putOpt("page_el_sn", l.getPageElSn());
                        } catch (JSONException e) {
                            Logger.e("Personal.UserInfoItemViewHolderV2", e);
                        }
                    }
                    com.xunmeng.pinduoduo.aop_defensor.l.I(this.f, name, optJSONObject);
                }
                gVar.e.n(optJSONObject2);
                com.xunmeng.pinduoduo.personal_center.util.r.b(gVar.b, gVar.d, gVar.e);
            }
        }
        n();
    }

    private IEventTrack.Builder k(JSONObject jSONObject) {
        IEventTrack.Builder with = ITracker.event().with(this.f19160a);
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

    public void d(com.xunmeng.pinduoduo.personal_center.entity.f fVar) {
        IconConfig iconConfig;
        List<IconConfig> k = fVar.k();
        this.e = k;
        if (k != null) {
            Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(k);
            while (V.hasNext()) {
                IconConfig iconConfig2 = (IconConfig) V.next();
                if (iconConfig2 != null) {
                    String str = iconConfig2.name;
                    Iterator V2 = com.xunmeng.pinduoduo.aop_defensor.l.V(this.g);
                    while (true) {
                        iconConfig = null;
                        if (!V2.hasNext()) {
                            break;
                        }
                        IconConfig iconConfig3 = (IconConfig) V2.next();
                        if (TextUtils.equals(iconConfig3.name, str)) {
                            iconConfig2.imgUrl = null;
                            iconConfig = iconConfig3;
                            break;
                        }
                    }
                    iconConfig2.merge(iconConfig);
                }
            }
        }
        for (int i = 0; i < com.xunmeng.pinduoduo.aop_defensor.l.u(this.h); i++) {
            final g gVar = (g) com.xunmeng.pinduoduo.aop_defensor.l.y(this.h, i);
            IconConfig l = l(i);
            if (!TextUtils.isEmpty(l(i).text)) {
                com.xunmeng.pinduoduo.aop_defensor.l.O(gVar.d, l(i).text);
            }
            if (!l.isDefault() && !TextUtils.isEmpty(l.imgUrl)) {
                if (l.imgUrl != null) {
                    GlideUtils.with(this.f19160a).load(l.imgUrl).isWebp(true).build().into(new com.xunmeng.pinduoduo.glide.target.b<View, Drawable>(gVar.c) { // from class: com.xunmeng.pinduoduo.personal_center.c.u.2
                        @Override // com.xunmeng.pinduoduo.glide.target.b
                        /* renamed from: d */
                        public void k(Drawable drawable) {
                            if (drawable != null && (drawable instanceof com.bumptech.glide.load.resource.bitmap.j)) {
                                gVar.c.setImageDrawable(ViewPressedStateTintUtil.getPressedStateTintDrawable(u.this.f19160a, new BitmapDrawable(u.this.f19160a.getResources(), ((com.bumptech.glide.load.resource.bitmap.j) drawable).c()), (int) R.color.pdd_res_0x7f060197, (int) R.color.pdd_res_0x7f060196));
                            }
                        }
                    });
                }
            } else if (!TextUtils.equals(l.iconFontTxt, gVar.c.getSvgCodeStr())) {
                gVar.c.edit().b(l.iconFontTxt).g();
            }
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (aa.a()) {
            return;
        }
        for (int i = 0; i < 5; i++) {
            if (com.xunmeng.pinduoduo.aop_defensor.l.y(this.h, i) != null && view.getId() == ((g) com.xunmeng.pinduoduo.aop_defensor.l.y(this.h, i)).b.getId()) {
                final IconConfig l = l(i);
                m(l);
                if (com.xunmeng.pinduoduo.aop_defensor.l.R("coupon", l.name)) {
                    o(l);
                }
                if (this.b != null) {
                    ThreadPool.getInstance().uiTaskDelay(ThreadBiz.Personal, "UserInfoItemViewHolderV2#onClick", new Runnable() { // from class: com.xunmeng.pinduoduo.personal_center.c.u.1
                        @Override // java.lang.Runnable
                        public void run() {
                            if (u.this.b != null) {
                                u.this.b.a(l.name);
                            }
                        }
                    }, 1000L);
                    return;
                }
                return;
            }
        }
    }
}
