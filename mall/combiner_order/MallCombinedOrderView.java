package com.xunmeng.pinduoduo.mall.combiner_order;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.app.Activity;
import android.content.Context;
import android.graphics.Path;
import android.graphics.PathMeasure;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import com.aimi.android.common.cmt.CMTCallback;
import com.aimi.android.common.http.HttpCall;
import com.aimi.android.common.stat.util.NewEventTrackerUtils;
import com.aimi.android.common.util.ToastUtil;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.adapter_sdk.message.BotMessageConstants;
import com.xunmeng.pinduoduo.app_base_ui.adapter.BaseLoadingListAdapter;
import com.xunmeng.pinduoduo.app_base_ui.widget.OnRetryListener;
import com.xunmeng.pinduoduo.base.fragment.PDDFragment;
import com.xunmeng.pinduoduo.basekit.http.entity.HttpError;
import com.xunmeng.pinduoduo.basekit.message.Message0;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.mall.MallFragment;
import com.xunmeng.pinduoduo.mall.c.ag;
import com.xunmeng.pinduoduo.mall.c.ah;
import com.xunmeng.pinduoduo.mall.entity.MallCombinationInfo;
import com.xunmeng.pinduoduo.mall.entity.MallTabInfo;
import com.xunmeng.pinduoduo.mall.entity.YellowPromoTip;
import com.xunmeng.pinduoduo.mall.entity.ai;
import com.xunmeng.pinduoduo.mall.entity.aq;
import com.xunmeng.pinduoduo.mall.entity.combinedOrder.b;
import com.xunmeng.pinduoduo.mall.entity.combinedOrder.e;
import com.xunmeng.pinduoduo.mall.red_envelop.BrowseRedPacketView;
import com.xunmeng.pinduoduo.mall.view.MallProductPageView;
import com.xunmeng.pinduoduo.mall.view.NewCouponTagView;
import com.xunmeng.pinduoduo.util.ImString;
import com.xunmeng.pinduoduo.util.impr.ImpressionTracker;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class MallCombinedOrderView extends FrameLayout implements BaseLoadingListAdapter.OnLoadMoreListener, OnRetryListener {

    /* renamed from: a  reason: collision with root package name */
    public static com.android.efix.a f17458a;
    private View aA;
    private final v aB;
    private String aC;
    private JSONArray aD;
    private int aE;
    private String aF;
    private List<String> aG;
    private List<YellowPromoTip> aH;
    private boolean aI;
    private boolean aJ;
    private long aK;
    private HashSet<com.xunmeng.pinduoduo.mall.entity.p> aL;
    private boolean aM;
    private boolean aN;
    private String aO;
    private String aP;
    private PDDFragment aQ;
    private boolean aR;
    private MallProductPageView aS;
    private com.xunmeng.pinduoduo.mall.combiner_order.c.e aT;
    private boolean aU;
    private final String ai;
    private View au;
    private com.xunmeng.pinduoduo.mall.combiner_order.c.a av;
    private LinearLayout aw;
    private ViewGroup ax;
    private com.xunmeng.pinduoduo.mall.combiner_order.b.a ay;
    private ImpressionTracker az;
    public final Context k;
    public com.xunmeng.pinduoduo.mall.combiner_order.a.a l;
    public String m;
    public String n;
    public boolean o;
    public final List<z> p;
    public int q;
    public CombinedOrderModel r;
    public com.xunmeng.pinduoduo.mall.entity.p s;
    public boolean t;
    public String v;
    public String w;
    public String x;
    public com.xunmeng.pinduoduo.mall.combiner_order.c.c y;
    private static final int aj = ScreenUtil.dip2px(4.0f);
    private static final int ak = ScreenUtil.dip2px(5.0f);
    private static final int al = ScreenUtil.dip2px(7.0f);
    private static final int am = ScreenUtil.dip2px(12.0f);
    private static final int an = ScreenUtil.dip2px(14.0f);
    private static final int ao = ScreenUtil.dip2px(18.0f);
    private static final int ap = ScreenUtil.dip2px(28.0f);
    public static final int b = ScreenUtil.dip2px(32.0f);
    public static final int c = ScreenUtil.dip2px(44.0f);
    public static final int d = ScreenUtil.dip2px(46.0f);
    private static final int aq = ScreenUtil.dip2px(100.0f);
    private static final int ar = ScreenUtil.dip2px(131.0f);
    public static final int e = ScreenUtil.dip2px(40.0f);
    public static final int f = ScreenUtil.dip2px(44.0f);
    public static final int g = ScreenUtil.dip2px(76.0f);
    private static final float as = ScreenUtil.getDisplayWidth() - ScreenUtil.dip2px(147.0f);
    public static final float h = ScreenUtil.getDisplayHeight() * 0.75f;
    private static final int at = ScreenUtil.getDisplayWidth();
    public static boolean i = false;
    public static int j = 6;
    public static boolean u = false;

    public MallCombinedOrderView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    private void aV(View view) {
        if (com.android.efix.d.c(new Object[]{view}, this, f17458a, false, 22281).f1422a) {
            return;
        }
        this.l = new com.xunmeng.pinduoduo.mall.combiner_order.a.c(view, this);
        this.aw = (LinearLayout) view.findViewById(R.id.pdd_res_0x7f091d75);
        this.ax = (ViewGroup) view.findViewById(R.id.pdd_res_0x7f091d76);
        this.av = new com.xunmeng.pinduoduo.mall.combiner_order.c.a(view, this);
        this.aT = new com.xunmeng.pinduoduo.mall.combiner_order.c.e(this, view);
        this.y = new com.xunmeng.pinduoduo.mall.combiner_order.c.c(this, view);
        if (com.xunmeng.pinduoduo.mall.c.s.bl()) {
            this.ay = new com.xunmeng.pinduoduo.mall.combiner_order.b.b(this, this.au, this.k, this.s);
        } else {
            com.xunmeng.pinduoduo.mall.combiner_order.b.g gVar = new com.xunmeng.pinduoduo.mall.combiner_order.b.g(this, view, this.s);
            this.ay = gVar;
            gVar.g(this.aN, this.k, this.aQ);
        }
        this.az = this.ay.n();
    }

    private void aW() {
        MallTabInfo c2;
        if (com.android.efix.d.c(new Object[0], this, f17458a, false, 22300).f1422a) {
            return;
        }
        this.ay.k(this.o, this.ax.getVisibility() == 0 ? b : 0);
        com.xunmeng.pinduoduo.mall.entity.p pVar = this.s;
        if (pVar != null && pVar.c() != null && (c2 = this.s.c()) != null) {
            setCouponTvData(c2);
        }
        setCouponTvData(this.aF);
    }

    private boolean aX() {
        MallTabInfo c2;
        com.android.efix.e c3 = com.android.efix.d.c(new Object[0], this, f17458a, false, 22303);
        if (c3.f1422a) {
            return ((Boolean) c3.b).booleanValue();
        }
        List<YellowPromoTip> list = this.aH;
        if (list == null) {
            String str = this.aF;
            if (str == null || com.xunmeng.pinduoduo.aop_defensor.l.R(com.pushsdk.a.d, str) || com.xunmeng.pinduoduo.aop_defensor.l.u(this.aG) < 2) {
                return false;
            }
            setCouponTvData(this.aF);
            return true;
        } else if (com.xunmeng.pinduoduo.aop_defensor.l.u(list) < 2) {
            return false;
        } else {
            com.xunmeng.pinduoduo.mall.entity.p pVar = this.s;
            if (pVar != null && pVar.c() != null && (c2 = this.s.c()) != null) {
                setCouponTvData(c2);
                return true;
            }
            return true;
        }
    }

    private List<String> aY(String str) {
        int i2 = 0;
        com.android.efix.e c2 = com.android.efix.d.c(new Object[]{str}, this, f17458a, false, 22315);
        if (c2.f1422a) {
            return (List) c2.b;
        }
        ArrayList arrayList = new ArrayList();
        if (str == null) {
            return arrayList;
        }
        while (i2 < com.xunmeng.pinduoduo.aop_defensor.l.m(str)) {
            int indexOf = str.indexOf(";", i2);
            arrayList.add(com.xunmeng.pinduoduo.aop_defensor.i.b(str, i2, indexOf));
            i2 = indexOf + 1;
        }
        return arrayList;
    }

    private void aZ(com.xunmeng.pinduoduo.mall.entity.combinedOrder.b bVar, List<z> list) {
        ViewGroup viewGroup;
        if (com.android.efix.d.c(new Object[]{bVar, list}, this, f17458a, false, 22329).f1422a) {
            return;
        }
        if (bVar != null && bVar.h()) {
            this.l.f(bVar);
            if (!bVar.i().b().b().isEmpty()) {
                this.aC = bVar.d();
                this.aD = bVar.e();
                return;
            }
            return;
        }
        if (this.aE == 8 && (viewGroup = this.ax) != null) {
            viewGroup.setVisibility(8);
        }
        if (!this.s.k()) {
            this.l.e();
        } else if (list != null) {
            long j2 = 0;
            Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(list);
            while (V.hasNext()) {
                z zVar = (z) V.next();
                j2 += zVar.b().getGroup_price() * zVar.c();
            }
            this.l.d(String.valueOf(j2));
        } else {
            this.l.d("000");
        }
    }

    private void ba() throws JSONException {
        JSONArray jSONArray;
        if (com.android.efix.d.c(new Object[0], this, f17458a, false, 22330).f1422a || (jSONArray = this.aD) == null) {
            return;
        }
        int length = jSONArray.length();
        for (int i2 = 0; i2 < length; i2++) {
            JSONObject jSONObject = this.aD.getJSONObject(i2);
            if (jSONObject != null) {
                jSONObject.put("mall_id", this.m);
            }
        }
    }

    private void bb(int i2) {
        if (com.android.efix.d.c(new Object[]{new Integer(i2)}, this, f17458a, false, 22341).f1422a) {
            return;
        }
        this.ay.m(i2);
    }

    public void A(com.xunmeng.pinduoduo.mall.entity.p pVar) {
        if (!com.android.efix.d.c(new Object[]{pVar}, this, f17458a, false, 22286).f1422a && pVar != null && (this.ay instanceof com.xunmeng.pinduoduo.mall.combiner_order.b.g) && pVar.d()) {
            com.xunmeng.pinduoduo.mall.combiner_order.b.b bVar = new com.xunmeng.pinduoduo.mall.combiner_order.b.b(this, this.au, this.k, this.s);
            this.ay = bVar;
            bVar.h(this.m, this.aP, this.aO, this.aQ, this.r, this.k);
            this.az = this.ay.n();
        }
    }

    public void B(com.xunmeng.pinduoduo.mall.entity.p pVar) {
        if (com.android.efix.d.c(new Object[]{pVar}, this, f17458a, false, 22293).f1422a) {
            return;
        }
        if (pVar != null) {
            if (pVar.d() && (this.ay instanceof com.xunmeng.pinduoduo.mall.combiner_order.b.g)) {
                com.xunmeng.pinduoduo.mall.combiner_order.b.b bVar = new com.xunmeng.pinduoduo.mall.combiner_order.b.b(this, this.au, this.k, this.s);
                this.ay = bVar;
                bVar.h(this.m, this.aP, this.aO, this.aQ, this.r, this.k);
                this.az = this.ay.n();
            }
            this.s = pVar;
            if (TextUtils.equals(pVar.a(), "mall_goods") && this.r != null && this.s.c() != null) {
                this.r.d = this.s.c();
            }
            this.ay.r(this.s);
        }
        this.aT.b.e();
        this.av.f(this.s);
    }

    public void C(com.xunmeng.pinduoduo.mall.entity.p pVar) {
        if (com.android.efix.d.c(new Object[]{pVar}, this, f17458a, false, 22294).f1422a) {
            return;
        }
        B(pVar);
        this.av.f(this.s);
        ViewGroup viewGroup = this.ax;
        if (viewGroup != null && viewGroup.isShown() && this.s.c() != null) {
            if (this.s.c().getYellowPromoTips() != null) {
                aW();
                setCouponTvVisibility(0);
                return;
            }
            setCouponTvVisibility(8);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x003a  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0044  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void D(java.util.List<com.xunmeng.pinduoduo.mall.combiner_order.z> r5, java.lang.String r6, java.lang.String r7) {
        /*
            Method dump skipped, instructions count: 250
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xunmeng.pinduoduo.mall.combiner_order.MallCombinedOrderView.D(java.util.List, java.lang.String, java.lang.String):void");
    }

    public boolean E() {
        com.android.efix.e c2 = com.android.efix.d.c(new Object[0], this, f17458a, false, 22302);
        if (c2.f1422a) {
            return ((Boolean) c2.b).booleanValue();
        }
        ViewGroup viewGroup = this.ax;
        if (viewGroup != null) {
            return viewGroup.getVisibility() == 0 || this.aT.c.getVisibility() == 0;
        }
        return false;
    }

    public void F(List<String> list) {
        if (com.android.efix.d.c(new Object[]{list}, this, f17458a, false, 22309).f1422a) {
            return;
        }
        this.y.e(list);
    }

    public void G(MallTabInfo mallTabInfo, String str) {
        if (com.android.efix.d.c(new Object[]{mallTabInfo, str}, this, f17458a, false, 22313).f1422a) {
            return;
        }
        List<String> list = null;
        if (mallTabInfo != null) {
            List<YellowPromoTip> yellowPromoTips = mallTabInfo.getYellowPromoTips();
            this.aH = yellowPromoTips;
            list = com.xunmeng.pinduoduo.mall.p.a.a(yellowPromoTips).b(a.f17463a).f();
        } else if (str != null) {
            this.aF = str;
            list = aY(str);
            this.aG = list;
        }
        if (list != null && com.xunmeng.pinduoduo.aop_defensor.l.u(list) != 0) {
            this.aw.removeAllViews();
            Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(list);
            int i2 = 0;
            boolean z = false;
            int i3 = 0;
            while (V.hasNext()) {
                aq.a aVar = new aq.a(5, (String) V.next(), null, "#FFE02E24", "0.08");
                NewCouponTagView newCouponTagView = new NewCouponTagView(getContext(), false);
                LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
                int i4 = aj;
                layoutParams.leftMargin = i4;
                i2 = ((int) (i2 + newCouponTagView.b(aVar))) + i4;
                newCouponTagView.setLayoutParams(layoutParams);
                int i5 = am;
                int i6 = i2 + i5;
                int i7 = at;
                if (i6 < i7) {
                    this.aw.addView(newCouponTagView);
                } else if (!z && this.aM) {
                    NewCouponTagView newCouponTagView2 = new NewCouponTagView(getContext(), false);
                    if (newCouponTagView2.c(aVar, (i7 - i3) - i5)) {
                        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-2, -2);
                        layoutParams2.leftMargin = i4;
                        newCouponTagView2.setLayoutParams(layoutParams2);
                        this.aw.addView(newCouponTagView2);
                    }
                    z = true;
                }
                i3 = i2;
            }
        }
    }

    public void H() {
        if (com.android.efix.d.c(new Object[0], this, f17458a, false, 22317).f1422a) {
            return;
        }
        this.q = 0;
        this.l.g();
        this.ay.l();
        this.o = true;
        bb(this.q + 1);
        NewEventTrackerUtils.with(this.k).pageElSn(5587412).impr().track();
        ImpressionTracker impressionTracker = this.az;
        if (impressionTracker != null) {
            impressionTracker.startTracking();
        }
    }

    public void I() {
        if (com.android.efix.d.c(new Object[0], this, f17458a, false, 22319).f1422a) {
            return;
        }
        this.l.h();
        this.o = false;
        this.ay.i();
        ImpressionTracker impressionTracker = this.az;
        if (impressionTracker != null) {
            impressionTracker.stopTracking();
        }
    }

    public void J(int i2, boolean z) {
        if (com.android.efix.d.c(new Object[]{new Integer(i2), new Byte(z ? (byte) 1 : (byte) 0)}, this, f17458a, false, 22323).f1422a) {
            return;
        }
        setVisibility(i2);
        this.l.j(i2, z);
        if (i2 == 0 && z) {
            NewEventTrackerUtils.with(getContext()).pageElSn(4781976).impr().track();
        }
    }

    public void K(View view, boolean z, boolean z2) {
        if (com.android.efix.d.c(new Object[]{view, new Byte(z ? (byte) 1 : (byte) 0), new Byte(z2 ? (byte) 1 : (byte) 0)}, this, f17458a, false, 22324).f1422a || view == null) {
            return;
        }
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams instanceof FrameLayout.LayoutParams) {
            FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) layoutParams;
            if (!z && !z2) {
                layoutParams2.bottomMargin = getResources().getDimensionPixelSize(R.dimen.pdd_res_0x7f08010a);
            } else {
                layoutParams2.bottomMargin = getResources().getDimensionPixelSize(R.dimen.pdd_res_0x7f08010b);
            }
            view.setLayoutParams(layoutParams2);
        }
    }

    public void L(BrowseRedPacketView browseRedPacketView, boolean z, boolean z2) {
        if (com.android.efix.d.c(new Object[]{browseRedPacketView, new Byte(z ? (byte) 1 : (byte) 0), new Byte(z2 ? (byte) 1 : (byte) 0)}, this, f17458a, false, 22325).f1422a || browseRedPacketView == null) {
            return;
        }
        ViewGroup.LayoutParams layoutParams = browseRedPacketView.getLayoutParams();
        if (layoutParams instanceof FrameLayout.LayoutParams) {
            FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) layoutParams;
            if (!z && !z2) {
                layoutParams2.bottomMargin = getResources().getDimensionPixelSize(R.dimen.pdd_res_0x7f080105);
            } else {
                layoutParams2.bottomMargin = getResources().getDimensionPixelSize(R.dimen.pdd_res_0x7f080104);
            }
        }
    }

    public void M() {
        if (com.android.efix.d.c(new Object[0], this, f17458a, false, 22332).f1422a) {
            return;
        }
        this.s.j(true);
        PDDFragment pDDFragment = this.aQ;
        if (pDDFragment instanceof y) {
            ((y) pDDFragment).de(null, false);
        }
        MallProductPageView mallProductPageView = this.aS;
        if (mallProductPageView != null) {
            com.xunmeng.pinduoduo.mall.c.c.a(mallProductPageView.i);
        }
    }

    public void N(final com.xunmeng.pinduoduo.mall.entity.p pVar, boolean z) {
        String str;
        String str2;
        if (com.android.efix.d.c(new Object[]{pVar, new Byte(z ? (byte) 1 : (byte) 0)}, this, f17458a, false, 22337).f1422a || !com.aimi.android.common.auth.b.K()) {
            return;
        }
        final MallTabInfo c2 = pVar.c();
        if (c2 != null) {
            str = c2.getPromotionSn();
            str2 = c2.getPromotionType();
        } else {
            str = null;
            str2 = null;
        }
        if (!ag.c()) {
            HttpCall.cancel(this);
        }
        v.p(pVar, this.m, this.aO, str, str2, z, new d() { // from class: com.xunmeng.pinduoduo.mall.combiner_order.MallCombinedOrderView.1

            /* renamed from: a  reason: collision with root package name */
            public static com.android.efix.a f17459a;

            @Override // com.xunmeng.pinduoduo.mall.combiner_order.d
            public void e(com.xunmeng.pinduoduo.mall.entity.combinedOrder.e eVar) {
                e.a e2;
                boolean z2;
                if (com.android.efix.d.c(new Object[]{eVar}, this, f17459a, false, 22267).f1422a) {
                    return;
                }
                MallCombinedOrderView.this.aJ = true;
                ArrayList arrayList = new ArrayList();
                List<e.b> b2 = eVar.b();
                if (pVar.p()) {
                    com.xunmeng.pinduoduo.mall.combiner_order.c.c cVar = MallCombinedOrderView.this.y;
                    if (com.xunmeng.pinduoduo.aop_defensor.l.u(b2) > 0) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    cVar.f(z2);
                }
                Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(b2);
                int i2 = -1;
                while (V.hasNext()) {
                    e.b bVar = (e.b) V.next();
                    if (i2 == -1) {
                        i2 = bVar.c();
                    }
                    if (bVar.c() == i2) {
                        MallTabInfo mallTabInfo = c2;
                        if (mallTabInfo != null && mallTabInfo.isHitMergePayExtendGray() && (e2 = bVar.e()) != null) {
                            bVar.f(e2.f17595a);
                            bVar.g(e2.b);
                            bVar.h(e2.c);
                        }
                        arrayList.addAll(e.b(bVar.d(), bVar.a(), bVar.b(), true, bVar.c()));
                    }
                }
                pVar.j(true);
                pVar.h(eVar.c());
                if (MallCombinedOrderView.this.r != null) {
                    MallTabInfo mallTabInfo2 = c2;
                    if (mallTabInfo2 != null && mallTabInfo2.isHitMergePayExtendGray()) {
                        if (MallCombinedOrderView.this.aU) {
                            MallCombinedOrderView.this.aU = false;
                            MallCombinedOrderView.this.r.p(pVar, arrayList, null);
                        } else {
                            MallCombinedOrderView.this.r.p(pVar, arrayList, 1L);
                        }
                    } else {
                        MallCombinedOrderView.this.r.p(pVar, arrayList, Long.valueOf(eVar.a()));
                    }
                    if (MallCombinedOrderView.this.aQ instanceof MallFragment) {
                        ((MallFragment) MallCombinedOrderView.this.aQ).cs();
                    }
                    if (MallCombinedOrderView.this.aQ instanceof o) {
                        ((o) MallCombinedOrderView.this.aQ).dp(pVar, arrayList);
                    }
                }
            }

            @Override // com.xunmeng.pinduoduo.mall.combiner_order.d
            public void f(String str3) {
                if (com.android.efix.d.c(new Object[]{str3}, this, f17459a, false, 22270).f1422a) {
                    return;
                }
                Logger.logE("MallCombinedOrderView", "loadSelectedNum failed: " + str3, "0");
            }
        }, this);
    }

    public void O(com.xunmeng.pinduoduo.mall.entity.p pVar, f fVar) {
        if (com.android.efix.d.c(new Object[]{pVar, fVar}, this, f17458a, false, 22339).f1422a) {
            return;
        }
        this.ay.o(pVar, fVar);
    }

    public void Q() {
        if (com.android.efix.d.c(new Object[0], this, f17458a, false, 22346).f1422a) {
            return;
        }
        this.aT.b.c();
    }

    public void R() throws JSONException {
        int i2;
        if (com.android.efix.d.c(new Object[0], this, f17458a, false, 22348).f1422a) {
            return;
        }
        List<z> arrayList = new ArrayList<>();
        long j2 = -1;
        CombinedOrderModel combinedOrderModel = this.r;
        if (combinedOrderModel != null) {
            arrayList = combinedOrderModel.n(this.s);
            j2 = this.r.t(this.s);
        }
        u g2 = this.s.g();
        if (g2 != null) {
            i2 = g2.a();
        } else {
            i2 = CombinedOrderModel.c;
        }
        if (j2 == 0) {
            ToastUtil.showCustomToast(ImString.getString((int) R.string.app_mall_combine_mode_please_fav_goods));
        } else if (com.xunmeng.pinduoduo.aop_defensor.l.u(arrayList) == 0) {
            ToastUtil.showCustomToast(ImString.getString((int) R.string.app_mall_combine_mode_please_choose_goods));
            if (!this.o) {
                H();
            }
        } else if (com.xunmeng.pinduoduo.aop_defensor.l.u(arrayList) > i2) {
            ToastUtil.showCustomToast(ImString.format(R.string.app_mall_combine_mode_max_select_num_v2, Integer.valueOf(CombinedOrderModel.c)));
        } else {
            ba();
            new p(arrayList, this.m).l(getContext(), this.aC, this.aD, this.n, this.x);
            StringBuilder sb = new StringBuilder();
            for (int i3 = 0; i3 < com.xunmeng.pinduoduo.aop_defensor.l.u(this.p); i3++) {
                sb.append(((z) com.xunmeng.pinduoduo.aop_defensor.l.y(this.p, i3)).b().getGoods_id());
                if (i3 != com.xunmeng.pinduoduo.aop_defensor.l.u(this.p) - 1) {
                    sb.append(",");
                }
            }
            NewEventTrackerUtils.with(this.k).pageElSn(4781976).click().append("goods_list", sb.toString()).track();
        }
    }

    public void S(final View view) {
        if (com.android.efix.d.c(new Object[]{view}, this, f17458a, false, 22351).f1422a || view == null) {
            return;
        }
        int[] iArr = new int[2];
        final float[] fArr = new float[2];
        view.getLocationOnScreen(iArr);
        this.l.i(r4);
        int[] iArr2 = {ap};
        int b2 = com.xunmeng.pinduoduo.aop_defensor.l.b(iArr2, 0);
        int i2 = aq;
        int[] iArr3 = {b2 + i2, com.xunmeng.pinduoduo.aop_defensor.l.b(iArr, 1) - i2};
        if (this.aA == null) {
            this.aA = new View(this.k);
        }
        Window window = ((Activity) this.k).getWindow();
        if (window == null) {
            return;
        }
        ViewGroup viewGroup = (ViewGroup) window.getDecorView();
        if (this.aA.getParent() == null) {
            viewGroup.addView(this.aA);
        } else {
            ((ViewGroup) this.aA.getParent()).removeView(this.aA);
            viewGroup.addView(this.aA);
        }
        this.aA.setBackgroundDrawable(getResources().getDrawable(R.drawable.pdd_res_0x7f0702c3));
        ViewGroup.LayoutParams layoutParams = this.aA.getLayoutParams();
        int i3 = ao;
        layoutParams.width = i3;
        this.aA.getLayoutParams().height = i3;
        com.xunmeng.pinduoduo.aop_defensor.l.T(this.aA, 0);
        this.aA.setX(com.xunmeng.pinduoduo.aop_defensor.l.b(iArr, 0));
        this.aA.setY(com.xunmeng.pinduoduo.aop_defensor.l.b(iArr, 1));
        this.aA.setAlpha(1.0f);
        Path path = new Path();
        path.moveTo(com.xunmeng.pinduoduo.aop_defensor.l.b(iArr, 0), com.xunmeng.pinduoduo.aop_defensor.l.b(iArr, 1));
        path.quadTo(com.xunmeng.pinduoduo.aop_defensor.l.b(iArr3, 0), com.xunmeng.pinduoduo.aop_defensor.l.b(iArr3, 1), com.xunmeng.pinduoduo.aop_defensor.l.b(iArr2, 0), com.xunmeng.pinduoduo.aop_defensor.l.b(iArr2, 1));
        final PathMeasure pathMeasure = new PathMeasure();
        pathMeasure.setPath(path, false);
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, pathMeasure.getLength());
        ofFloat.setInterpolator(new AccelerateDecelerateInterpolator());
        ofFloat.setDuration(640L);
        ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this, pathMeasure, fArr) { // from class: com.xunmeng.pinduoduo.mall.combiner_order.b

            /* renamed from: a  reason: collision with root package name */
            private final MallCombinedOrderView f17469a;
            private final PathMeasure b;
            private final float[] c;

            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator) {
                this.f17469a.ab(this.b, this.c, valueAnimator);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f17469a = this;
                this.b = pathMeasure;
                this.c = fArr;
            }
        });
        ofFloat.start();
        ofFloat.addListener(new AnimatorListenerAdapter() { // from class: com.xunmeng.pinduoduo.mall.combiner_order.MallCombinedOrderView.2
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationCancel(Animator animator) {
                super.onAnimationCancel(animator);
                if (MallCombinedOrderView.this.aA.getParent() != null) {
                    ((ViewGroup) MallCombinedOrderView.this.aA.getParent()).removeView(view);
                }
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                super.onAnimationEnd(animator);
                if (MallCombinedOrderView.this.aA.getParent() != null) {
                    ((ViewGroup) MallCombinedOrderView.this.aA.getParent()).removeView(view);
                }
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animator) {
                super.onAnimationStart(animator);
            }
        });
    }

    public void T(MallCombinationInfo.e eVar) {
        if (com.android.efix.d.c(new Object[]{eVar}, this, f17458a, false, 22357).f1422a) {
            return;
        }
        this.l = new com.xunmeng.pinduoduo.mall.combiner_order.a.f(this.au, this);
        new com.xunmeng.pinduoduo.mall.combiner_order.a.c(this.au, this).k(false);
        this.l.k(true);
        if (eVar != null) {
            this.y.d(eVar);
        }
    }

    public void U(b.a aVar, List<b.j> list) {
        if (com.android.efix.d.c(new Object[]{aVar, list}, this, f17458a, false, 22361).f1422a) {
            return;
        }
        this.ay.p(aVar, list);
    }

    public boolean V() {
        boolean z;
        boolean z2 = false;
        com.android.efix.e c2 = com.android.efix.d.c(new Object[0], this, f17458a, false, 22362);
        if (c2.f1422a) {
            return ((Boolean) c2.b).booleanValue();
        }
        MallTabInfo c3 = this.s.c();
        if (c3 != null && (u || c3.isHitMergePayExtendGray())) {
            z = true;
        } else {
            z = false;
        }
        if (!this.y.b) {
            if (z && this.s.c().getYellowDialogInfo() != null && this.s.c().getYellowDialogInfo().regionList != null) {
                z2 = true;
            }
            return z2;
        }
        return z;
    }

    public void W(com.xunmeng.pinduoduo.mall.entity.p pVar) {
        if (!com.android.efix.d.c(new Object[]{pVar}, this, f17458a, false, 22367).f1422a && this.r != null && pVar != null) {
            ArrayList arrayList = new ArrayList(this.r.m(pVar));
            Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(arrayList);
            while (V.hasNext()) {
                com.xunmeng.pinduoduo.mall.c.k.a("mall_sku_changed", (String) V.next(), false);
            }
            q.g(this.s, false, arrayList, this.r.n(pVar), new n() { // from class: com.xunmeng.pinduoduo.mall.combiner_order.MallCombinedOrderView.3
                @Override // com.xunmeng.pinduoduo.mall.combiner_order.n
                public void d(com.xunmeng.pinduoduo.mall.entity.p pVar2, List<String> list, boolean z, List<z> list2) {
                    if (MallCombinedOrderView.this.r != null) {
                        Map<com.xunmeng.pinduoduo.mall.entity.p, List<z>> q = MallCombinedOrderView.this.r.q();
                        if (!z) {
                            for (Map.Entry<com.xunmeng.pinduoduo.mall.entity.p, List<z>> entry : q.entrySet()) {
                                com.xunmeng.pinduoduo.mall.entity.p key = entry.getKey();
                                Iterator V2 = com.xunmeng.pinduoduo.aop_defensor.l.V(entry.getValue());
                                while (V2.hasNext()) {
                                    z zVar = (z) V2.next();
                                    if (list.contains(zVar.h())) {
                                        V2.remove();
                                        key.j(true);
                                        Message0 message0 = new Message0(BotMessageConstants.FAVORITE_CHANED);
                                        message0.put("type", 1);
                                        message0.put("goods_id", zVar.h());
                                        if (MallCombinedOrderView.this.aQ != null) {
                                            MallCombinedOrderView.this.aQ.onReceive(message0);
                                        }
                                    }
                                }
                            }
                            MallCombinedOrderView.this.r.r(q);
                        }
                    }
                }

                @Override // com.xunmeng.pinduoduo.mall.combiner_order.n
                public void e(com.xunmeng.pinduoduo.mall.entity.combinedOrder.d dVar, int i2, boolean z, JsonElement jsonElement) {
                }

                @Override // com.xunmeng.pinduoduo.mall.combiner_order.n
                public void b(String str) {
                }

                @Override // com.xunmeng.pinduoduo.mall.combiner_order.n
                public void c(com.xunmeng.pinduoduo.mall.entity.combinedOrder.c cVar, boolean z) {
                }

                @Override // com.xunmeng.pinduoduo.mall.combiner_order.n
                public void f(int i2, int i3) {
                }
            });
        }
    }

    public void aa(JsonObject jsonObject, final com.xunmeng.pinduoduo.mall.entity.p pVar) {
        if (!com.android.efix.d.c(new Object[]{jsonObject, pVar}, this, f17458a, false, 22368).f1422a && jsonObject != null && pVar != null) {
            PDDFragment pDDFragment = this.aQ;
            if (!(pDDFragment instanceof o) || !((o) pDDFragment).da()) {
                return;
            }
            List<z> n = this.r.n(pVar);
            if (com.xunmeng.pinduoduo.aop_defensor.l.u(n) == 0) {
                return;
            }
            JsonObject jsonObject2 = new JsonObject();
            jsonObject2.addProperty("mall_id", this.m);
            jsonObject2.add("mall_cart_consult_infos", jsonObject);
            MallCombinationInfo.e eVar = this.r.f;
            if (eVar != null) {
                jsonObject2.add("extension", eVar.f17545a);
            }
            com.google.gson.g gVar = new com.google.gson.g();
            Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(n);
            while (V.hasNext()) {
                z zVar = (z) V.next();
                String goods_id = zVar.b().getGoods_id();
                String a2 = zVar.a();
                String sku_id = zVar.b().getSku_id();
                if (!TextUtils.isEmpty(goods_id) && !TextUtils.isEmpty(a2) && !TextUtils.isEmpty(sku_id)) {
                    JsonObject jsonObject3 = new JsonObject();
                    jsonObject3.addProperty("goods_id", goods_id);
                    jsonObject3.addProperty("sku_id", sku_id);
                    jsonObject3.addProperty("goods_number", Long.valueOf(zVar.c()));
                    gVar.d(jsonObject3);
                }
            }
            jsonObject2.add("mall_cart_shopping_goods_infos", gVar);
            HttpCall.get().url(ah.P()).params(jsonObject2.toString()).method("POST").header(com.xunmeng.pinduoduo.t.a.c()).callback(new CMTCallback<JSONObject>() { // from class: com.xunmeng.pinduoduo.mall.combiner_order.MallCombinedOrderView.4
                @Override // com.xunmeng.pinduoduo.basekit.http.callback.CommonCallback
                /* renamed from: c */
                public void onResponseSuccess(int i2, JSONObject jSONObject) {
                    com.xunmeng.pinduoduo.aop_defensor.l.I(MallCombinedOrderView.this.r.b, pVar, jSONObject);
                }

                @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
                public void onFailure(Exception exc) {
                    super.onFailure(exc);
                    com.xunmeng.pinduoduo.aop_defensor.l.I(MallCombinedOrderView.this.r.b, pVar, null);
                }

                @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
                public void onResponseError(int i2, HttpError httpError) {
                    super.onResponseError(i2, httpError);
                    com.xunmeng.pinduoduo.aop_defensor.l.I(MallCombinedOrderView.this.r.b, pVar, null);
                }
            }).build().execute();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        if (com.android.efix.d.c(new Object[0], this, f17458a, false, 22366).f1422a) {
            return;
        }
        this.ay.s();
        super.onDetachedFromWindow();
    }

    @Override // com.xunmeng.pinduoduo.app_base_ui.adapter.BaseLoadingListAdapter.OnLoadMoreListener
    public void onLoadMore() {
        if (com.android.efix.d.c(new Object[0], this, f17458a, false, 22353).f1422a) {
            return;
        }
        bb(this.q + 1);
    }

    @Override // com.xunmeng.pinduoduo.app_base_ui.widget.OnRetryListener
    public void onRetry() {
        if (com.android.efix.d.c(new Object[0], this, f17458a, false, 22355).f1422a) {
            return;
        }
        bb(this.q + 1);
    }

    public void setCollectOrderCouponVisible(boolean z) {
        if (com.android.efix.d.c(new Object[]{new Byte(z ? (byte) 1 : (byte) 0)}, this, f17458a, false, 22358).f1422a) {
            return;
        }
        if (z) {
            NewEventTrackerUtils.with(getContext()).pageElSn(4781977).impr().track();
        }
        if (V()) {
            if (z) {
                NewEventTrackerUtils.with(getContext()).pageElSn(6858025).impr().track();
            }
            this.aT.e(true, z);
            return;
        }
        this.aT.e(false, z);
    }

    public void setCouponPromptVo(b.C0724b c0724b) {
        if (com.android.efix.d.c(new Object[]{c0724b}, this, f17458a, false, 22360).f1422a) {
            return;
        }
        b.f b2 = c0724b.b();
        if (b2 == null) {
            setCollectOrderCouponVisible(false);
            return;
        }
        List<ai.a> b3 = b2.b();
        if (V()) {
            this.aK = c0724b.f17587a;
            this.aT.f(b3, true);
        } else {
            this.aT.f(b3, false);
        }
        NewEventTrackerUtils.with(getContext()).pageElSn(6547069).append("mall_id", this.m).impr().track();
    }

    public void setCouponTvData(MallTabInfo mallTabInfo) {
        if (com.android.efix.d.c(new Object[]{mallTabInfo}, this, f17458a, false, 22310).f1422a) {
            return;
        }
        G(mallTabInfo, null);
    }

    public void setCouponTvData(String str) {
        if (com.android.efix.d.c(new Object[]{str}, this, f17458a, false, 22312).f1422a) {
            return;
        }
        G(null, str);
    }

    public void setCouponTvVisibility(int i2) {
        boolean z;
        if (com.android.efix.d.c(new Object[]{new Integer(i2)}, this, f17458a, false, 22301).f1422a) {
            return;
        }
        if (this.t) {
            com.xunmeng.pinduoduo.mall.c.o.a(this.ax, 8);
            this.av.b(false);
            this.aR = true;
        } else if (aX()) {
            ViewGroup viewGroup = this.ax;
            if (viewGroup != null) {
                viewGroup.getVisibility();
            }
            com.xunmeng.pinduoduo.mall.c.o.a(this.ax, i2);
            com.xunmeng.pinduoduo.mall.combiner_order.c.a aVar = this.av;
            if (i2 == 0) {
                z = true;
            } else {
                z = false;
            }
            aVar.b(z);
            if (this.aR && i2 == 0) {
                NewEventTrackerUtils.with(this.k).pageElSn(4781977).impr().track();
            }
            this.aR = i2 == 8;
            this.aE = i2;
        } else {
            com.xunmeng.pinduoduo.mall.c.o.a(this.ax, 8);
            this.av.b(false);
            this.aR = true;
        }
    }

    public void setVisible(int i2) {
        if (com.android.efix.d.c(new Object[]{new Integer(i2)}, this, f17458a, false, 22321).f1422a) {
            return;
        }
        setVisibility(i2);
    }

    public void z(String str, String str2, String str3, PDDFragment pDDFragment) {
        if (com.android.efix.d.c(new Object[]{str, str2, str3, pDDFragment}, this, f17458a, false, 22285).f1422a) {
            return;
        }
        this.m = str;
        this.aO = str3;
        this.aP = str2;
        this.aQ = pDDFragment;
        this.r = CombinedOrderModel.i(this.k, str);
        this.aB.h(pDDFragment);
        this.ay.h(str, str2, str3, pDDFragment, this.r, this.k);
        this.aT.b.f(pDDFragment);
        this.av.g(pDDFragment);
        this.y.i(pDDFragment);
    }

    public MallCombinedOrderView(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        this.ai = "MallCombinedOrderView";
        this.az = null;
        this.aB = new v();
        this.p = new ArrayList();
        this.q = 0;
        this.s = new com.xunmeng.pinduoduo.mall.entity.p();
        this.aE = 8;
        this.aI = false;
        this.aJ = false;
        this.t = false;
        this.v = com.pushsdk.a.d;
        this.w = com.pushsdk.a.d;
        this.aL = new HashSet<>();
        this.aM = com.xunmeng.pinduoduo.mall.c.s.r();
        this.aN = true;
        this.aR = true;
        this.aU = true;
        this.k = context;
        View inflate = LayoutInflater.from(context).inflate(R.layout.pdd_res_0x7f0c032e, (ViewGroup) this, true);
        this.au = inflate;
        aV(inflate);
        this.aL.add(this.s);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void ab(PathMeasure pathMeasure, float[] fArr, ValueAnimator valueAnimator) {
        float d2 = com.xunmeng.pinduoduo.aop_defensor.p.d((Float) valueAnimator.getAnimatedValue());
        pathMeasure.getPosTan(d2, fArr, null);
        this.aA.setX(com.xunmeng.pinduoduo.aop_defensor.l.d(fArr, 0));
        this.aA.setY(com.xunmeng.pinduoduo.aop_defensor.l.d(fArr, 1));
        if (pathMeasure.getLength() != 0.0f) {
            this.aA.setAlpha(1.0f - (d2 / pathMeasure.getLength()));
        }
    }

    public void setMallProductPageView(MallProductPageView mallProductPageView) {
        this.aS = mallProductPageView;
    }

    @Override // com.xunmeng.pinduoduo.app_base_ui.adapter.BaseLoadingListAdapter.OnLoadMoreListener
    public void tellLoadMoreScene(int i2) {
    }

    public boolean P() {
        return this.o;
    }

    public com.xunmeng.pinduoduo.mall.entity.p getCurrentPageTabInfo() {
        return this.s;
    }

    public String getMallId() {
        return this.m;
    }
}
