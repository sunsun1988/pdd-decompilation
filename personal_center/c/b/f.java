package com.xunmeng.pinduoduo.personal_center.c.b;

import android.content.Context;
import android.content.res.ColorStateList;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.google.gson.JsonObject;
import com.xunmeng.core.ab.AbTest;
import com.xunmeng.core.log.Logger;
import com.xunmeng.core.track.ITracker;
import com.xunmeng.core.track.api.IEventTrack;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.api_router.interfaces.RouterService;
import com.xunmeng.pinduoduo.glide.GlideUtils;
import com.xunmeng.pinduoduo.personal_center.entity.IconConfig;
import com.xunmeng.pinduoduo.util.r;
import com.xunmeng.pinduoduo.widget.IconSVGView;
import java.util.List;
import org.json.JSONObject;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class f implements View.OnClickListener {
    private View c;
    private View d;
    private TextView e;
    private ImageView f;
    private ImageView g;
    private View h;
    private TextView i;
    private View j;
    private IconConfig m;
    private IconConfig n;
    private final Context o;
    private String p;
    private String q;
    private IconSVGView r;
    private IconSVGView s;
    private int k = 0;
    private int l = 0;
    private boolean t = AbTest.isTrue("ab_personal_right_arrow_style_6600", false);

    private void B(int i) {
        if (i == 2) {
            if (l.R("fullback", this.q)) {
                ITracker.event().with(u()).pageElSn(98100).impr().track();
            }
            l.T(this.j, 0);
        } else {
            l.T(this.j, 8);
        }
        this.l = i;
    }

    private void C(int i) {
        if (i == 2) {
            l.T(this.h, 0);
        } else {
            l.T(this.h, 8);
        }
        this.k = i;
    }

    public void b(com.xunmeng.pinduoduo.personal_center.entity.f fVar, JSONObject jSONObject) {
        IconConfig iconConfig;
        this.n = null;
        this.m = null;
        if (fVar != null && fVar.n() != null) {
            List<IconConfig> n = fVar.n();
            if (n != null && l.u(n) > 0) {
                IconConfig iconConfig2 = (IconConfig) l.y(n, 0);
                if (iconConfig2 != null) {
                    this.p = iconConfig2.getName();
                    this.n = iconConfig2;
                }
                if (l.u(n) > 1 && (iconConfig = (IconConfig) l.y(n, 1)) != null) {
                    this.q = iconConfig.getName();
                    this.m = iconConfig;
                }
            }
            if (jSONObject == null) {
                Logger.logI(com.pushsdk.a.d, "\u0005\u00074lL", "0");
                B(0);
                C(0);
                return;
            }
            JSONObject optJSONObject = jSONObject.optJSONObject(this.q);
            if (optJSONObject != null) {
                B(optJSONObject.optInt("type"));
            }
            JSONObject optJSONObject2 = jSONObject.optJSONObject(this.p);
            if (optJSONObject2 != null) {
                C(optJSONObject2.optInt("type"));
            }
            z();
            w();
        }
    }

    private void A(JsonObject jsonObject, TextView textView, IconSVGView iconSVGView) {
        if (com.xunmeng.pinduoduo.basekit.util.l.m(jsonObject, "arrow_icon_style")) {
            iconSVGView.setVisibility(0);
            y(textView, r.b("#58595B", -16777216), r.b("#1E1E1E", -16777216));
            x(textView, true);
            return;
        }
        iconSVGView.setVisibility(8);
        y(textView, r.b("#151516", -16777216), r.b("#66151516", -16777216));
        x(textView, false);
    }

    private void w() {
        if (this.m == null) {
            l.T(this.c, 8);
            return;
        }
        l.T(this.c, 0);
        l.O(this.i, this.m.getText());
        if (this.t) {
            A(this.m.ext, this.i, this.s);
        }
        GlideUtils.with(u()).load(this.m.getImgUrl()).centerCrop().into(this.g);
        this.c.setTag(R.id.pdd_res_0x7f091126, Integer.valueOf(com.xunmeng.pinduoduo.basekit.commonutil.b.e(this.m.getPageElSn(), 98650)));
        E(this.m).impr().track();
    }

    private void x(TextView textView, boolean z) {
        if (textView == null) {
            return;
        }
        if (z) {
            textView.setTypeface(null, 1);
        } else {
            textView.setTypeface(null);
        }
    }

    private void y(TextView textView, int i, int i2) {
        if (textView == null) {
            return;
        }
        textView.setTextColor(new ColorStateList(new int[][]{new int[]{16842919}, new int[]{0}}, new int[]{i2, i}));
    }

    private void z() {
        if (this.n == null) {
            l.T(this.d, 8);
            return;
        }
        l.T(this.d, 0);
        l.O(this.e, this.n.getText());
        if (this.t) {
            A(this.n.ext, this.e, this.r);
        }
        GlideUtils.with(u()).load(this.n.getImgUrl()).centerCrop().into(this.f);
        this.d.setTag(R.id.pdd_res_0x7f091126, Integer.valueOf(com.xunmeng.basiccomponent.titan.util.a.a(this.n.getPageElSn(), 2273510)));
        E(this.n).impr().track();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public f(Context context) {
        this.o = context;
    }

    private void D(IconConfig iconConfig) {
        RouterService.getInstance().go(u(), iconConfig.getUrl(), E(iconConfig).click().track());
    }

    private IEventTrack.Builder E(IconConfig iconConfig) {
        IEventTrack.Builder with = ITracker.event().with(u());
        String name = iconConfig.getName();
        if (l.R("fit", name)) {
            with.append("badge_type", this.k);
        } else if (l.R("fullback", name)) {
            with.append("badge", this.l);
        }
        String pageElSn = iconConfig.getPageElSn();
        if (!TextUtils.isEmpty(pageElSn)) {
            with.append("page_el_sn", pageElSn);
        }
        return with;
    }

    private static <T extends View> T v(View view, int i) {
        T t = (T) view.findViewById(i);
        if (t != null) {
            return t;
        }
        throw new IllegalStateException("findViewById null");
    }

    public void a(View view) {
        View v = v(view, R.id.pdd_res_0x7f0906c4);
        this.c = v;
        v.setOnClickListener(this);
        this.i = (TextView) v(view, R.id.pdd_res_0x7f091a3f);
        this.j = v(view, R.id.pdd_res_0x7f0906a6);
        View v2 = v(view, R.id.pdd_res_0x7f090773);
        this.d = v2;
        v2.setOnClickListener(this);
        this.e = (TextView) v(view, R.id.pdd_res_0x7f091bb2);
        this.f = (ImageView) v(view, R.id.pdd_res_0x7f090c1f);
        this.g = (ImageView) v(view, R.id.pdd_res_0x7f090b84);
        this.h = v(view, R.id.pdd_res_0x7f090774);
        this.r = (IconSVGView) v(view, R.id.pdd_res_0x7f090963);
        this.s = (IconSVGView) v(view, R.id.pdd_res_0x7f090964);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        IconConfig iconConfig;
        int id = view.getId();
        if (id == R.id.pdd_res_0x7f0906c4) {
            IconConfig iconConfig2 = this.m;
            if (iconConfig2 != null) {
                D(iconConfig2);
            }
        } else if (id == R.id.pdd_res_0x7f090773 && (iconConfig = this.n) != null) {
            D(iconConfig);
        }
    }

    private Context u() {
        return this.o;
    }
}
