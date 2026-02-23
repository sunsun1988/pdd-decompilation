package com.xunmeng.pinduoduo.personal_center.c;

import android.content.Context;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.support.v7.widget.RecyclerView;
import android.text.TextUtils;
import android.view.View;
import com.xunmeng.core.track.ITracker;
import com.xunmeng.pinduoduo.api_router.interfaces.RouterService;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.glide.GlideUtils;
import com.xunmeng.pinduoduo.personal_center.entity.IconConfig;
import com.xunmeng.pinduoduo.personal_center.util.PersonalConstant;
import com.xunmeng.pinduoduo.ui.widget.gnl.ViewPressedStateTintUtil;
import com.xunmeng.pinduoduo.util.aa;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class l extends RecyclerView.ViewHolder implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public Context f19150a;
    private List<IconConfig> f;
    private List<IconConfig> g;
    private List<g> h;
    private IconConfig i;
    private com.xunmeng.pinduoduo.personal_center.a j;
    private com.xunmeng.pinduoduo.personal_center.view.c k;

    private void l(int i) {
        String str;
        Map<String, String> map;
        IconConfig iconConfig = null;
        if (i >= 0 && i <= 4) {
            IconConfig m = m(i);
            if (m != null) {
                String A = this.k.A(m.name);
                if (TextUtils.isEmpty(A)) {
                    A = m.url;
                }
                map = ITracker.event().with(this.f19150a).pageElSn(com.xunmeng.pinduoduo.basekit.commonutil.b.a(m.page_el_sn)).append("badge_num", m.number).click().track();
                String str2 = A;
                iconConfig = m;
                str = str2;
            } else {
                map = null;
                iconConfig = m;
                str = null;
            }
        } else {
            str = null;
            map = null;
        }
        if (iconConfig == null) {
            iconConfig = this.i;
            if (iconConfig != null && !TextUtils.isEmpty(iconConfig.url)) {
                str = this.i.url;
            } else {
                str = PersonalConstant.getUrlOrderByType(0);
            }
            map = ITracker.event().with(this.f19150a).pageElSn(99994).click().track();
        }
        if (iconConfig != null && iconConfig.extra != null && !com.aimi.android.common.auth.b.K()) {
            this.j.w(iconConfig.url);
            RouterService.getInstance().builder(this.f19150a, PersonalConstant.getUrlLoginWithScene(iconConfig.extra.f19173a)).t(map).x(1000, this.j.x()).r();
            return;
        }
        RouterService.getInstance().go(this.f19150a, str, map);
    }

    private IconConfig m(int i) {
        IconConfig iconConfig;
        List<IconConfig> list = this.f;
        if (list != null && com.xunmeng.pinduoduo.aop_defensor.l.u(list) > i) {
            iconConfig = (IconConfig) com.xunmeng.pinduoduo.aop_defensor.l.y(this.f, i);
        } else {
            iconConfig = null;
        }
        if (iconConfig == null) {
            return (IconConfig) com.xunmeng.pinduoduo.aop_defensor.l.y(this.g, i);
        }
        return iconConfig;
    }

    public void b(com.xunmeng.pinduoduo.personal_center.entity.f fVar, JSONObject jSONObject) {
        if (fVar != null) {
            e(fVar);
        }
        if (jSONObject == null) {
            Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(this.h);
            while (V.hasNext()) {
                g gVar = (g) V.next();
                if (gVar != null) {
                    gVar.e.l();
                }
            }
            return;
        }
        for (int i = 0; i < com.xunmeng.pinduoduo.aop_defensor.l.u(this.g) && i < com.xunmeng.pinduoduo.aop_defensor.l.u(this.h); i++) {
            g gVar2 = (g) com.xunmeng.pinduoduo.aop_defensor.l.y(this.h, i);
            IconConfig m = m(i);
            if (gVar2 != null && m != null) {
                gVar2.e.f19192a = 1;
                gVar2.e.n(jSONObject.optJSONObject(m.name));
                com.xunmeng.pinduoduo.personal_center.util.r.b(gVar2.b, gVar2.d, gVar2.e);
            }
        }
    }

    public int c(int i) {
        if (i >= 0 && i <= 4) {
            int displayWidth = ScreenUtil.getDisplayWidth(this.f19150a) / 5;
            return (i * displayWidth) + (displayWidth / 2);
        }
        return 0;
    }

    public int d() {
        g gVar = (g) com.xunmeng.pinduoduo.aop_defensor.l.y(this.h, 4);
        int[] iArr = new int[2];
        gVar.d.getLocationInWindow(iArr);
        return com.xunmeng.pinduoduo.aop_defensor.l.b(iArr, 1) + gVar.d.getHeight();
    }

    public void e(com.xunmeng.pinduoduo.personal_center.entity.f fVar) {
        if (fVar == null) {
            return;
        }
        this.f = fVar.j();
        if (fVar.f19181a != null) {
            this.i = fVar.f19181a.f19182a;
        }
        List<IconConfig> list = this.f;
        if (list != null) {
            Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(list);
            while (V.hasNext()) {
                IconConfig iconConfig = (IconConfig) V.next();
                if (iconConfig != null) {
                    Iterator V2 = com.xunmeng.pinduoduo.aop_defensor.l.V(this.g);
                    while (true) {
                        if (V2.hasNext()) {
                            IconConfig iconConfig2 = (IconConfig) V2.next();
                            if (TextUtils.equals(iconConfig2.name, iconConfig.name)) {
                                iconConfig.merge(iconConfig2);
                                break;
                            }
                        }
                    }
                }
            }
        }
        for (int i = 0; i < com.xunmeng.pinduoduo.aop_defensor.l.u(this.h); i++) {
            final g gVar = (g) com.xunmeng.pinduoduo.aop_defensor.l.y(this.h, i);
            IconConfig m = m(i);
            if (m != null && gVar != null && this.f19150a != null) {
                if (!TextUtils.isEmpty(m.text)) {
                    com.xunmeng.pinduoduo.aop_defensor.l.O(gVar.d, m.text);
                }
                if (!m.isDefault() && m.imgUrl != null && com.xunmeng.pinduoduo.aop_defensor.l.m(m.imgUrl) != 0) {
                    GlideUtils.with(this.f19150a).load(m.imgUrl).isWebp(true).build().into(new com.xunmeng.pinduoduo.glide.target.b<View, Drawable>(gVar.c) { // from class: com.xunmeng.pinduoduo.personal_center.c.l.1
                        @Override // com.xunmeng.pinduoduo.glide.target.b
                        /* renamed from: d */
                        public void k(Drawable drawable) {
                            if (drawable != null && (drawable instanceof com.bumptech.glide.load.resource.bitmap.j)) {
                                gVar.c.setImageDrawable(ViewPressedStateTintUtil.getPressedStateTintDrawable(l.this.f19150a, new BitmapDrawable(l.this.f19150a.getResources(), ((com.bumptech.glide.load.resource.bitmap.j) drawable).c()), (int) R.color.pdd_res_0x7f060195, (int) R.color.pdd_res_0x7f060194));
                            }
                        }
                    });
                } else if (!TextUtils.equals(m.iconFontTxt, gVar.c.getSvgCodeStr())) {
                    gVar.c.edit().b(m.iconFontTxt).g();
                }
            }
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (aa.a()) {
            return;
        }
        if (view.getId() == R.id.pdd_res_0x7f0913fc) {
            l(5);
            return;
        }
        for (int i = 0; i < 5; i++) {
            if (com.xunmeng.pinduoduo.aop_defensor.l.y(this.h, i) != null && view.getId() == ((g) com.xunmeng.pinduoduo.aop_defensor.l.y(this.h, i)).b.getId()) {
                l(i);
                return;
            }
        }
    }
}
