package com.xunmeng.pinduoduo.personal_center.view;

import android.content.Context;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewStub;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.bumptech.glide.load.resource.bitmap.j;
import com.xunmeng.core.log.Logger;
import com.xunmeng.core.track.ITracker;
import com.xunmeng.core.track.api.IEventTrack;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.aop_defensor.p;
import com.xunmeng.pinduoduo.api_router.interfaces.RouterService;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.glide.GlideUtils;
import com.xunmeng.pinduoduo.personal_center.c.g;
import com.xunmeng.pinduoduo.personal_center.entity.IconConfig;
import com.xunmeng.pinduoduo.personal_center.entity.f;
import com.xunmeng.pinduoduo.personal_center.util.PersonalConstant;
import com.xunmeng.pinduoduo.personal_center.util.r;
import com.xunmeng.pinduoduo.timeline.entity.MomentsUserProfileInfo;
import com.xunmeng.pinduoduo.ui.widget.gnl.ViewPressedStateTintUtil;
import com.xunmeng.pinduoduo.util.ImString;
import com.xunmeng.pinduoduo.util.aa;
import com.xunmeng.pinduoduo.widget.IconSVGView;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class OrderItemView extends LinearLayout implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public static com.android.efix.a f19217a;
    private Context g;
    private List<IconConfig> h;
    private List<IconConfig> i;
    private List<g> j;
    private IconConfig k;
    private com.xunmeng.pinduoduo.personal_center.a l;
    private c m;

    public OrderItemView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        this.g = context;
    }

    private void n(int i) {
        String str;
        Map<String, String> map;
        Context context;
        Context context2;
        if (com.android.efix.d.c(new Object[]{new Integer(i)}, this, f19217a, false, 10565).f1422a) {
            return;
        }
        IconConfig iconConfig = null;
        if (i >= 0 && i <= 4) {
            IconConfig o = o(i);
            if (o != null) {
                String A = this.m.A(o.name);
                if (TextUtils.isEmpty(A)) {
                    A = o.url;
                }
                IEventTrack event = ITracker.event();
                if (p.g(com.xunmeng.pinduoduo.personal_center.util.a.m())) {
                    context2 = getContext();
                } else {
                    context2 = this.g;
                }
                map = event.with(context2).pageElSn(com.xunmeng.pinduoduo.basekit.commonutil.b.a(o.page_el_sn)).append("badge_num", o.number).click().track();
                String str2 = A;
                iconConfig = o;
                str = str2;
            } else {
                map = null;
                iconConfig = o;
                str = null;
            }
        } else {
            str = null;
            map = null;
        }
        if (iconConfig == null) {
            iconConfig = this.k;
            if (iconConfig != null && !TextUtils.isEmpty(iconConfig.url)) {
                str = this.k.url;
            } else {
                str = PersonalConstant.getUrlOrderByType(0);
            }
            IEventTrack event2 = ITracker.event();
            if (p.g(com.xunmeng.pinduoduo.personal_center.util.a.m())) {
                context = getContext();
            } else {
                context = this.g;
            }
            map = event2.with(context).pageElSn(99994).click().track();
        }
        Logger.logI(com.pushsdk.a.d, "\u0005\u00074np\u0005\u0007%s", "0", str);
        if (iconConfig != null && iconConfig.extra != null && !com.aimi.android.common.auth.b.K()) {
            this.l.w(iconConfig.url);
            RouterService.getInstance().builder(this.g, PersonalConstant.getUrlLoginWithScene(iconConfig.extra.f19173a)).t(map).x(1000, this.l.x()).r();
            return;
        }
        RouterService.getInstance().go(this.g, str, map);
    }

    private IconConfig o(int i) {
        IconConfig iconConfig;
        com.android.efix.e c = com.android.efix.d.c(new Object[]{new Integer(i)}, this, f19217a, false, 10567);
        if (c.f1422a) {
            return (IconConfig) c.b;
        }
        List<IconConfig> list = this.h;
        if (list != null && l.u(list) > i) {
            iconConfig = (IconConfig) l.y(this.h, i);
        } else {
            iconConfig = null;
        }
        if (iconConfig == null) {
            return (IconConfig) l.y(this.i, i);
        }
        return iconConfig;
    }

    public void c(f fVar, JSONObject jSONObject) {
        if (com.android.efix.d.c(new Object[]{fVar, jSONObject}, this, f19217a, false, 10566).f1422a) {
            return;
        }
        if (fVar != null) {
            e(fVar);
        }
        if (jSONObject == null) {
            Iterator V = l.V(this.j);
            while (V.hasNext()) {
                g gVar = (g) V.next();
                if (gVar != null) {
                    gVar.e.l();
                }
            }
            return;
        }
        for (int i = 0; i < l.u(this.i) && i < l.u(this.j); i++) {
            g gVar2 = (g) l.y(this.j, i);
            IconConfig o = o(i);
            if (gVar2 != null && o != null) {
                gVar2.e.f19192a = 1;
                gVar2.e.n(jSONObject.optJSONObject(o.name));
                r.b(gVar2.b, gVar2.d, gVar2.e);
            }
        }
    }

    public int d(int i) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{new Integer(i)}, this, f19217a, false, 10568);
        if (c.f1422a) {
            return ((Integer) c.b).intValue();
        }
        if (i < 0 || i > 4) {
            return 0;
        }
        int displayWidth = ScreenUtil.getDisplayWidth(this.g) / 5;
        return (i * displayWidth) + (displayWidth / 2);
    }

    public void e(f fVar) {
        if (com.android.efix.d.c(new Object[]{fVar}, this, f19217a, false, 10571).f1422a || fVar == null) {
            return;
        }
        this.h = fVar.j();
        if (fVar.f19181a != null) {
            this.k = fVar.f19181a.f19182a;
        }
        List<IconConfig> list = this.h;
        if (list != null) {
            Iterator V = l.V(list);
            while (V.hasNext()) {
                IconConfig iconConfig = (IconConfig) V.next();
                if (iconConfig != null) {
                    Iterator V2 = l.V(this.i);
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
        for (int i = 0; i < l.u(this.j); i++) {
            final g gVar = (g) l.y(this.j, i);
            IconConfig o = o(i);
            if (o != null && gVar != null) {
                if (!TextUtils.isEmpty(o.text)) {
                    l.O(gVar.d, o.text);
                }
                if (!o.isDefault() && o.imgUrl != null && l.m(o.imgUrl) != 0) {
                    GlideUtils.with(this.g).load(o.imgUrl).into(new com.xunmeng.pinduoduo.glide.target.b<View, Drawable>(gVar.c) { // from class: com.xunmeng.pinduoduo.personal_center.view.OrderItemView.1
                        public static com.android.efix.a b;

                        @Override // com.xunmeng.pinduoduo.glide.target.b
                        /* renamed from: e */
                        public void k(Drawable drawable) {
                            if (!com.android.efix.d.c(new Object[]{drawable}, this, b, false, 10558).f1422a && drawable != null && (drawable instanceof j)) {
                                gVar.c.setImageDrawable(ViewPressedStateTintUtil.getPressedStateTintDrawable(OrderItemView.this.g, new BitmapDrawable(OrderItemView.this.g.getResources(), ((j) drawable).c()), (int) R.color.pdd_res_0x7f060195, (int) R.color.pdd_res_0x7f060194));
                            }
                        }
                    });
                } else if (!TextUtils.equals(o.iconFontTxt, gVar.c.getSvgCodeStr())) {
                    gVar.c.edit().b(o.iconFontTxt).g();
                }
            }
        }
    }

    public int getCorrectPositionY() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, f19217a, false, 10570);
        if (c.f1422a) {
            return ((Integer) c.b).intValue();
        }
        g gVar = (g) l.y(this.j, 4);
        int[] iArr = new int[2];
        gVar.d.getLocationInWindow(iArr);
        if (l.b(iArr, 1) == 0) {
            return 0;
        }
        return l.b(iArr, 1) + gVar.d.getHeight();
    }

    public int getPositionY() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, f19217a, false, 10569);
        if (c.f1422a) {
            return ((Integer) c.b).intValue();
        }
        g gVar = (g) l.y(this.j, 4);
        int[] iArr = new int[2];
        gVar.d.getLocationInWindow(iArr);
        return l.b(iArr, 1) + gVar.d.getHeight();
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (com.android.efix.d.c(new Object[]{view}, this, f19217a, false, 10564).f1422a) {
            return;
        }
        Logger.logI(com.pushsdk.a.d, "\u0005\u00074mM", "0");
        if (aa.a()) {
            return;
        }
        if (view.getId() == R.id.pdd_res_0x7f0913fc) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00074mN", "0");
            n(5);
            return;
        }
        for (int i = 0; i < 5; i++) {
            if (l.y(this.j, i) != null && view.getId() == ((g) l.y(this.j, i)).b.getId()) {
                Logger.logI(com.pushsdk.a.d, "\u0005\u00074mP\u0005\u0007%s", "0", Integer.valueOf(i));
                n(i);
                return;
            }
        }
    }

    @Override // android.view.View
    public void onFinishInflate() {
        if (com.android.efix.d.c(new Object[0], this, f19217a, false, 10563).f1422a) {
            return;
        }
        super.onFinishInflate();
        ArrayList arrayList = new ArrayList(5);
        this.i = arrayList;
        arrayList.add(new IconConfig("order_un_pay", ImString.get(R.string.app_personal_order_no_pay), PersonalConstant.getUrlOrderByType(1), "99999", "e6e8"));
        this.i.add(new IconConfig("order_groupping", ImString.get(R.string.app_personal_order_order_grouping), PersonalConstant.getUrlOrderByType(5), "99998", "e6e5"));
        this.i.add(new IconConfig("order_un_delivery", ImString.get(R.string.app_personal_order_order_shipping), PersonalConstant.getUrlOrderByType(2), "99997", "e6e7"));
        this.i.add(new IconConfig("order_un_receive", ImString.get(R.string.app_personal_order_order_collecting), PersonalConstant.getUrlOrderByType(3), "99996", "e6ed"));
        this.i.add(new IconConfig("order_un_comment", ImString.get(R.string.app_personal_order_order_evaluating), PersonalConstant.getUrlOrderByType(4), "99995", "e6ee"));
        RelativeLayout relativeLayout = (RelativeLayout) com.xunmeng.pinduoduo.personal_center.util.e.d(this, R.id.pdd_res_0x7f0913fc);
        relativeLayout.setTag(R.id.pdd_res_0x7f091126, "99994");
        relativeLayout.setOnClickListener(this);
        TextView textView = (TextView) com.xunmeng.pinduoduo.personal_center.util.e.d(this, R.id.pdd_res_0x7f091a42);
        textView.setTag(R.id.pdd_res_0x7f091126, "99994");
        l.O(textView, ImString.get(R.string.app_personal_order_all));
        l.O((TextView) com.xunmeng.pinduoduo.personal_center.util.e.d(this, R.id.pdd_res_0x7f091a40), ImString.get(R.string.app_personal_my_order));
        ArrayList arrayList2 = new ArrayList(5);
        arrayList2.add((RelativeLayout) com.xunmeng.pinduoduo.personal_center.util.e.d(this, R.id.pdd_res_0x7f091113));
        arrayList2.add((RelativeLayout) com.xunmeng.pinduoduo.personal_center.util.e.d(this, R.id.pdd_res_0x7f091115));
        arrayList2.add((RelativeLayout) com.xunmeng.pinduoduo.personal_center.util.e.d(this, R.id.pdd_res_0x7f091114));
        arrayList2.add((RelativeLayout) com.xunmeng.pinduoduo.personal_center.util.e.d(this, R.id.pdd_res_0x7f091112));
        arrayList2.add((RelativeLayout) com.xunmeng.pinduoduo.personal_center.util.e.d(this, R.id.pdd_res_0x7f091111));
        this.j = new ArrayList(5);
        for (int i = 0; i < l.u(arrayList2); i++) {
            RelativeLayout relativeLayout2 = (RelativeLayout) l.y(arrayList2, i);
            this.j.add(new g(relativeLayout2, (IconSVGView) com.xunmeng.pinduoduo.personal_center.util.e.d(relativeLayout2, R.id.pdd_res_0x7f090b72), (TextView) com.xunmeng.pinduoduo.personal_center.util.e.d(relativeLayout2, R.id.pdd_res_0x7f091a0f), new com.xunmeng.pinduoduo.personal_center.entity.l(1)));
            g gVar = (g) l.y(this.j, i);
            gVar.b.setTag(R.id.pdd_res_0x7f091126, String.valueOf(MomentsUserProfileInfo.SMALL_MAX_FLOWER_COUNT - i));
            gVar.b.setOnClickListener(this);
            l.O(gVar.d, ((IconConfig) l.y(this.i, i)).text);
            gVar.c.edit().b(((IconConfig) l.y(this.i, i)).iconFontTxt).g();
            gVar.e.k((ViewStub) com.xunmeng.pinduoduo.personal_center.util.e.d(gVar.b, R.id.pdd_res_0x7f091eb2));
            gVar.e.g((ViewStub) com.xunmeng.pinduoduo.personal_center.util.e.d(gVar.b, R.id.pdd_res_0x7f091eaf));
            gVar.e.d((ViewStub) com.xunmeng.pinduoduo.personal_center.util.e.d(gVar.b, R.id.pdd_res_0x7f091eb0));
        }
    }

    public void b(com.xunmeng.pinduoduo.personal_center.a aVar, c cVar) {
        this.l = aVar;
        this.m = cVar;
    }
}
