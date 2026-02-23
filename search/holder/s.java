package com.xunmeng.pinduoduo.search.holder;

import android.arch.lifecycle.ViewModelProviders;
import android.content.Context;
import android.support.v4.app.FragmentActivity;
import android.support.v7.widget.AppCompatTextView;
import android.support.v7.widget.RecyclerView;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.aimi.android.common.stat.util.NewEventTrackerUtils;
import com.bumptech.glide.load.resource.bitmap.BitmapTransformation;
import com.google.gson.JsonElement;
import com.xunmeng.android_ui.InternalDoubleColumn9k9Group;
import com.xunmeng.android_ui.RecRatioImageView;
import com.xunmeng.android_ui.SimpleNearbyViewNew;
import com.xunmeng.android_ui.TagsViewHolder;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.amui.flexibleview.FlexibleTextView;
import com.xunmeng.pinduoduo.app_search_common.widgets.ADView;
import com.xunmeng.pinduoduo.app_search_common.widgets.NewSearchTagCouponView;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.common.track.EventTrackSafetyUtils;
import com.xunmeng.pinduoduo.entity.Goods;
import com.xunmeng.pinduoduo.entity.IconTag;
import com.xunmeng.pinduoduo.glide.GlideUtils;
import com.xunmeng.pinduoduo.putils.NewBaseApplication;
import com.xunmeng.pinduoduo.search.apm.SearchResultApmViewModel;
import com.xunmeng.pinduoduo.search.entity.SearchResultEntity;
import com.xunmeng.pinduoduo.search.entity.u;
import com.xunmeng.pinduoduo.search.widgets.SearchTagCoupon;
import com.xunmeng.pinduoduo.sku_service.helper.INewSkuHelper;
import com.xunmeng.pinduoduo.ui.widget.RatioImageView;
import com.xunmeng.pinduoduo.util.page_time.f;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class s extends RecyclerView.ViewHolder implements View.OnClickListener, View.OnLongClickListener, com.xunmeng.android_ui.b.e, c {
    private static Integer ac;
    private static Integer ad;
    private static Integer ae;
    private static Integer af;
    private static final boolean ak = com.xunmeng.pinduoduo.apollo.a.l().s("ab_search_fix_error_display_width_62300", false);
    public static com.android.efix.a k;
    public TextView A;
    public final View B;
    private SearchTagCoupon aA;
    private ADView aB;
    private f.a aC;
    private u.a aD;
    private SearchResultEntity aE;
    private final View.OnTouchListener aF;
    private final Context ag;
    private ViewStub ah;
    private InternalDoubleColumn9k9Group ai;
    private boolean aj;
    private TextView al;
    private r am;
    private View an;
    private View ao;
    private FrameLayout ap;
    private ViewStub aq;
    private SearchTagCoupon ar;
    private NewSearchTagCouponView as;
    private TextView at;
    private FlexibleTextView au;
    private View av;
    private ViewStub aw;
    private View ax;
    private TagsViewHolder ay;
    private ViewStub az;
    public RatioImageView l;
    public final View m;
    public RelativeLayout n;
    public LinearLayout o;
    public LinearLayout p;
    public TextView q;
    public SimpleNearbyViewNew r;
    public int s;
    public int t;
    public int u;
    public TextView v;
    public ImageView w;
    public TextView x;
    public TextView y;
    public final ViewGroup z;

    public static int C(Context context) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{context}, null, k, true, 11591);
        if (c.f1422a) {
            return ((Integer) c.b).intValue();
        }
        if (ak) {
            int dip2px = ScreenUtil.dip2px(context.getResources().getConfiguration().screenWidthDp);
            Logger.logI("SearchResultDoubleHolder", "enable fix, displayWidth: " + dip2px, "0");
            return dip2px;
        }
        int displayWidth = ScreenUtil.getDisplayWidth(NewBaseApplication.getContext());
        Logger.logI("SearchResultDoubleHolder", "displayWidth: " + displayWidth, "0");
        return displayWidth;
    }

    public static int D(Context context) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{context}, null, k, true, 11592);
        if (c.f1422a) {
            return ((Integer) c.b).intValue();
        }
        if (ad == null) {
            ad = Integer.valueOf(((C(context) - com.xunmeng.pinduoduo.app_search_common.b.a.e) - 1) / 2);
        }
        return com.xunmeng.pinduoduo.aop_defensor.p.b(ad);
    }

    public static int E(Context context) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{context}, null, k, true, 11594);
        if (c.f1422a) {
            return ((Integer) c.b).intValue();
        }
        if (ae == null) {
            ae = Integer.valueOf((((C(context) - com.xunmeng.pinduoduo.app_search_common.b.a.e) - 1) - com.xunmeng.pinduoduo.search.left_brand_bar.c.e()) / 2);
        }
        return com.xunmeng.pinduoduo.aop_defensor.p.b(ae);
    }

    public static int F(Context context) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{context}, null, k, true, 11598);
        if (c.f1422a) {
            return ((Integer) c.b).intValue();
        }
        if (af == null) {
            af = Integer.valueOf(aG() + E(context));
        }
        return com.xunmeng.pinduoduo.aop_defensor.p.b(af);
    }

    public static int G(Context context) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{context}, null, k, true, 11600);
        if (c.f1422a) {
            return ((Integer) c.b).intValue();
        }
        return F(context) - com.xunmeng.pinduoduo.app_search_common.b.a.q;
    }

    public static int H(Context context) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{context}, null, k, true, 11602);
        if (c.f1422a) {
            return ((Integer) c.b).intValue();
        }
        if (ac == null) {
            ac = Integer.valueOf(aG() + D(context));
        }
        return com.xunmeng.pinduoduo.aop_defensor.p.b(ac);
    }

    public static int I(Context context) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{context}, null, k, true, 11603);
        if (c.f1422a) {
            return ((Integer) c.b).intValue();
        }
        return H(context) - com.xunmeng.pinduoduo.app_search_common.b.a.q;
    }

    public static s K(LayoutInflater layoutInflater, ViewGroup viewGroup, int i) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{layoutInflater, viewGroup, new Integer(i)}, null, k, true, 11609);
        if (c.f1422a) {
            return (s) c.b;
        }
        return new s(layoutInflater.inflate(R.layout.pdd_res_0x7f0c048c, viewGroup, false), i);
    }

    private static int aG() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, k, true, 11596);
        if (c.f1422a) {
            return ((Integer) c.b).intValue();
        }
        if (com.xunmeng.pinduoduo.search.s.u.N()) {
            return com.xunmeng.pinduoduo.search.d.b.z + com.xunmeng.pinduoduo.search.d.b.c + com.xunmeng.pinduoduo.search.d.b.e + com.xunmeng.pinduoduo.search.d.b.al + com.xunmeng.pinduoduo.search.d.b.i;
        }
        return com.xunmeng.pinduoduo.search.d.b.z + com.xunmeng.pinduoduo.search.d.b.i + com.xunmeng.pinduoduo.search.d.b.s + com.xunmeng.pinduoduo.search.d.b.e + com.xunmeng.pinduoduo.search.d.b.al + com.xunmeng.pinduoduo.search.d.b.i;
    }

    private void aH() {
        if (com.android.efix.d.c(new Object[0], this, k, false, 11607).f1422a) {
            return;
        }
        View view = this.an;
        if (view != null) {
            view.setOnTouchListener(this.aF);
        }
        View view2 = this.ao;
        if (view2 != null) {
            view2.setOnTouchListener(this.aF);
        }
    }

    private void aI(SearchResultEntity searchResultEntity, boolean z, boolean z2, boolean z3) {
        int i;
        if (com.android.efix.d.c(new Object[]{searchResultEntity, new Byte(z ? (byte) 1 : (byte) 0), new Byte(z2 ? (byte) 1 : (byte) 0), new Byte(z3 ? (byte) 1 : (byte) 0)}, this, k, false, 11614).f1422a || !z) {
            return;
        }
        if (!z2 && z3) {
            if (this.aB == null && this.z != null) {
                this.aB = new ADView(this.ag);
                FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
                layoutParams.gravity = 85;
                this.aB.setLayoutParams(layoutParams);
                this.z.addView(this.aB);
            }
            ADView aDView = this.aB;
            if (aDView != null) {
                ViewGroup.LayoutParams layoutParams2 = aDView.getLayoutParams();
                if (layoutParams2 instanceof ViewGroup.MarginLayoutParams) {
                    ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams2;
                    if (com.xunmeng.pinduoduo.search.entity.i.h(searchResultEntity.getOnImageBottomViewType())) {
                        i = com.xunmeng.pinduoduo.app_search_common.g.g.q;
                    } else {
                        i = 0;
                    }
                    marginLayoutParams.bottomMargin = i;
                }
            }
            com.xunmeng.pinduoduo.app_search_common.g.t.a(this.aB, 0);
            return;
        }
        com.xunmeng.pinduoduo.app_search_common.g.t.a(this.aB, 8);
    }

    private void aJ() {
        if (com.android.efix.d.c(new Object[0], this, k, false, 11630).f1422a || this.at != null) {
            return;
        }
        TextView textView = new TextView(this.ag);
        this.at = textView;
        textView.setIncludeFontPadding(false);
        this.at.setGravity(16);
        this.at.setEllipsize(TextUtils.TruncateAt.END);
        this.at.setMaxLines(1);
        this.at.setTextSize(1, 12.0f);
        if (this.z != null) {
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, com.xunmeng.pinduoduo.search.d.b.x);
            layoutParams.gravity = 80;
            this.at.setLayoutParams(layoutParams);
            this.at.setPadding(com.xunmeng.pinduoduo.search.d.b.m, 0, com.xunmeng.pinduoduo.search.d.b.m, 0);
            this.at.setBackgroundColor(-218103809);
            this.z.addView(this.at);
        }
    }

    private void aK(View view, boolean z) {
        if (!com.android.efix.d.c(new Object[]{view, new Byte(z ? (byte) 1 : (byte) 0)}, this, k, false, 11631).f1422a && view != null) {
            view.setTag(R.id.pdd_res_0x7f090292, Boolean.valueOf(z));
        }
    }

    private void aL() {
        if (com.android.efix.d.c(new Object[0], this, k, false, 11633).f1422a) {
            return;
        }
        FlexibleTextView flexibleTextView = this.au;
        if (flexibleTextView != null) {
            flexibleTextView.setVisibility(8);
        }
        this.aD = null;
        aO(false);
    }

    private void aM() {
        if (com.android.efix.d.c(new Object[0], this, k, false, 11634).f1422a || this.A != null) {
            return;
        }
        this.A = new TextView(this.ag);
        this.A.setLayoutParams(new LinearLayout.LayoutParams(-2, com.xunmeng.pinduoduo.search.d.b.s));
        this.A.setIncludeFontPadding(false);
        this.A.setGravity(16);
        this.A.setEllipsize(TextUtils.TruncateAt.END);
        this.A.setMaxLines(1);
        this.A.setTextSize(1, 12.0f);
        this.p.addView(this.A);
    }

    private void aN() {
        if (com.android.efix.d.c(new Object[0], this, k, false, 11635).f1422a || this.au != null) {
            return;
        }
        this.au = new FlexibleTextView(this.ag);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(com.xunmeng.pinduoduo.search.d.b.ap, com.xunmeng.pinduoduo.search.d.b.am);
        layoutParams.topMargin = com.xunmeng.pinduoduo.search.d.b.d;
        layoutParams.addRule(11, -1);
        layoutParams.addRule(12, -1);
        layoutParams.addRule(3, R.id.pdd_res_0x7f09157d);
        this.au.setLayoutParams(layoutParams);
        this.au.setTextSize(1, 13.0f);
        this.au.setGravity(17);
        this.au.setIncludeFontPadding(false);
        this.au.setOnClickListener(this);
        com.xunmeng.pinduoduo.amui.flexibleview.a.b render = this.au.getRender();
        render.aI(-1);
        render.aJ(-1197128);
        render.T(-2088928);
        render.V(-3858924);
        render.ai(com.xunmeng.pinduoduo.app_search_common.g.g.h);
        RelativeLayout relativeLayout = this.n;
        if (relativeLayout != null) {
            relativeLayout.addView(this.au);
        }
    }

    private void aO(boolean z) {
        if (com.android.efix.d.c(new Object[]{new Byte(z ? (byte) 1 : (byte) 0)}, this, k, false, 11639).f1422a) {
            return;
        }
        aP(this.n, z);
        aP(this.m, z);
    }

    private void aP(View view, boolean z) {
        if (com.android.efix.d.c(new Object[]{view, new Byte(z ? (byte) 1 : (byte) 0)}, this, k, false, 11640).f1422a || view == null) {
            return;
        }
        if (z) {
            view.setOnClickListener(this);
            view.setOnLongClickListener(this);
            return;
        }
        view.setClickable(false);
    }

    private void aQ() {
        int D;
        if (!com.android.efix.d.c(new Object[0], this, k, false, 11643).f1422a && (this.l instanceof RecRatioImageView)) {
            if (this.aj) {
                D = E(this.ag);
            } else {
                D = D(this.ag);
            }
            ((RecRatioImageView) this.l).setImageViewWidth(D);
            Logger.logI("SearchResultDoubleHolder", "update riv w: " + D, "0");
        }
    }

    private void aR() {
        ac = null;
        ad = null;
        ae = null;
        af = null;
    }

    private boolean aS() {
        INewSkuHelper g;
        String str;
        String str2;
        int i;
        JsonElement jsonElement;
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, k, false, 11644);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        FlexibleTextView flexibleTextView = this.au;
        if (flexibleTextView == null || flexibleTextView.getVisibility() == 8 || (g = com.xunmeng.pinduoduo.search.g.e.g(this.ag, this.aD)) == null) {
            return false;
        }
        g.exec(true);
        SearchResultEntity searchResultEntity = this.aE;
        String str3 = com.pushsdk.a.d;
        JsonElement jsonElement2 = null;
        if (searchResultEntity != null) {
            str = searchResultEntity.getGoodsId();
            str2 = this.aE.getPriceInfo();
            i = this.aE.getPriceType();
            if (i != 2 || TextUtils.isEmpty(str2)) {
                if (i == 1 && !TextUtils.isEmpty(str2)) {
                    str2 = "coming_soon";
                } else {
                    str2 = this.aE.price + com.pushsdk.a.d;
                }
            }
        } else {
            str = null;
            str2 = null;
            i = 0;
        }
        EventTrackSafetyUtils.Builder appendSafely = NewEventTrackerUtils.with(this.ag).pageElSn(7898211).appendSafely("idx", (Object) Integer.valueOf(getAdapterPosition())).appendSafely("goods_id", str).appendSafely("btn_idx", (Object) Integer.valueOf(getAdapterPosition())).appendSafely("price_type", i + com.pushsdk.a.d).appendSafely("price", str2);
        if (this.aE != null) {
            str3 = this.aE.getPriceSrc() + com.pushsdk.a.d;
        }
        EventTrackSafetyUtils.Builder appendSafely2 = appendSafely.appendSafely("price_src", str3);
        SearchResultEntity searchResultEntity2 = this.aE;
        if (searchResultEntity2 != null) {
            jsonElement = searchResultEntity2.ad;
        } else {
            jsonElement = null;
        }
        EventTrackSafetyUtils.Builder appendSafely3 = appendSafely2.appendSafely("ad", (Object) jsonElement);
        SearchResultEntity searchResultEntity3 = this.aE;
        if (searchResultEntity3 != null) {
            jsonElement2 = searchResultEntity3.p_search;
        }
        appendSafely3.appendSafely("p_search", (Object) jsonElement2).click().track();
        return true;
    }

    private void aT(SearchResultEntity searchResultEntity, boolean z) {
        ViewStub viewStub;
        if (com.android.efix.d.c(new Object[]{searchResultEntity, new Byte(z ? (byte) 1 : (byte) 0)}, this, k, false, 11649).f1422a) {
            return;
        }
        if (this.ai == null && (viewStub = this.ah) != null) {
            View inflate = viewStub.inflate();
            if (inflate instanceof InternalDoubleColumn9k9Group) {
                this.ai = (InternalDoubleColumn9k9Group) inflate;
            }
        }
        InternalDoubleColumn9k9Group internalDoubleColumn9k9Group = this.ai;
        if (internalDoubleColumn9k9Group != null) {
            internalDoubleColumn9k9Group.b(searchResultEntity);
            this.ai.c(z);
            aK(this.ai, true);
        }
    }

    public void J() {
        if (com.android.efix.d.c(new Object[0], this, k, false, 11605).f1422a) {
            return;
        }
        Context context = this.ag;
        if (context instanceof FragmentActivity) {
            final SearchResultApmViewModel searchResultApmViewModel = (SearchResultApmViewModel) ViewModelProviders.of((FragmentActivity) context).get(SearchResultApmViewModel.class);
            if (searchResultApmViewModel.u()) {
                if (this.aC == null) {
                    this.aC = new f.a() { // from class: com.xunmeng.pinduoduo.search.holder.s.1

                        /* renamed from: a  reason: collision with root package name */
                        public static com.android.efix.a f20315a;

                        @Override // com.xunmeng.pinduoduo.util.page_time.f.a
                        public void b() {
                            if (com.android.efix.d.c(new Object[0], this, f20315a, false, 11539).f1422a) {
                                return;
                            }
                            searchResultApmViewModel.t();
                        }
                    };
                }
                com.xunmeng.pinduoduo.util.page_time.f.a(this.itemView, this.aC);
            }
        }
    }

    public String M(String str, String str2, GlideUtils.Listener listener, boolean z, BitmapTransformation... bitmapTransformationArr) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{str, str2, listener, new Byte(z ? (byte) 1 : (byte) 0), bitmapTransformationArr}, this, k, false, 11616);
        if (c.f1422a) {
            return (String) c.b;
        }
        return this.am.bindImageForSearch(str, str2, z, listener, bitmapTransformationArr);
    }

    public void N(List<IconTag> list, String str, int i) {
        if (com.android.efix.d.c(new Object[]{list, str, new Integer(i)}, this, k, false, 11618).f1422a) {
            return;
        }
        this.am.bindTitle(list, str, i);
    }

    public void O(IconTag iconTag, String str, int i) {
        if (com.android.efix.d.c(new Object[]{iconTag, str, new Integer(i)}, this, k, false, 11620).f1422a) {
            return;
        }
        this.am.bindTitle(iconTag, str, i);
    }

    public void P(boolean z) {
        if (com.android.efix.d.c(new Object[]{new Byte(z ? (byte) 1 : (byte) 0)}, this, k, false, 11622).f1422a) {
            return;
        }
        this.am.setTitleBrowsed(z);
    }

    public void Q(Goods goods, boolean z) {
        if (com.android.efix.d.c(new Object[]{goods, new Byte(z ? (byte) 1 : (byte) 0)}, this, k, false, 11623).f1422a) {
            return;
        }
        this.am.bindTagWithStyle(goods, z);
    }

    public void R(SearchResultEntity searchResultEntity) {
        ViewGroup viewGroup;
        if (com.android.efix.d.c(new Object[]{searchResultEntity}, this, k, false, 11628).f1422a) {
            return;
        }
        if ((!com.xunmeng.pinduoduo.search.s.u.N() || searchResultEntity.getOnImageBottomViewType() == com.xunmeng.pinduoduo.search.entity.i.g) && (viewGroup = this.z) != null) {
            this.al = com.xunmeng.pinduoduo.search.g.e.f(searchResultEntity, viewGroup.getContext(), this.z, this.al, this.t);
        }
    }

    public void S(SearchResultEntity searchResultEntity) {
        com.xunmeng.pinduoduo.search.entity.m skuProp;
        TextView textView;
        if (com.android.efix.d.c(new Object[]{searchResultEntity}, this, k, false, 11629).f1422a) {
            return;
        }
        boolean N = com.xunmeng.pinduoduo.search.s.u.N();
        if ((N && searchResultEntity.getOnImageBottomViewType() != com.xunmeng.pinduoduo.search.entity.i.c) || (skuProp = searchResultEntity.getSkuProp()) == null) {
            return;
        }
        String c = skuProp.c();
        if (TextUtils.isEmpty(c)) {
            return;
        }
        if (N) {
            aJ();
            textView = this.at;
            aK(textView, true);
        } else {
            aM();
            TextView textView2 = this.A;
            if (textView2 != null) {
                textView2.setPadding(com.xunmeng.pinduoduo.search.d.b.e, 0, com.xunmeng.pinduoduo.search.d.b.e, 0);
                if (this.A.getBackground() == null) {
                    this.A.setBackgroundResource(R.drawable.pdd_res_0x7f0703ae);
                }
                this.A.setTextColor(com.xunmeng.pinduoduo.util.r.b(skuProp.a(), -10987173));
            }
            textView = textView2;
        }
        if (textView != null) {
            textView.setVisibility(0);
            com.xunmeng.pinduoduo.aop_defensor.l.O(textView, c);
        }
    }

    public void T(SearchResultEntity searchResultEntity, boolean z) {
        String b;
        if (com.android.efix.d.c(new Object[]{searchResultEntity, new Byte(z ? (byte) 1 : (byte) 0)}, this, k, false, 11637).f1422a) {
            return;
        }
        this.aD = null;
        this.aE = searchResultEntity;
        com.xunmeng.pinduoduo.search.entity.u repurchaseInfo = searchResultEntity.getRepurchaseInfo();
        if (repurchaseInfo != null && z) {
            String c = repurchaseInfo.c();
            if (!com.xunmeng.pinduoduo.search.s.u.N() && !TextUtils.isEmpty(c)) {
                aM();
                TextView textView = this.A;
                if (textView != null) {
                    textView.setPadding(0, -com.xunmeng.pinduoduo.search.d.b.b, 0, 0);
                    if (this.A.getBackground() != null) {
                        this.A.setBackgroundDrawable(null);
                    }
                    this.A.setVisibility(0);
                    com.xunmeng.pinduoduo.aop_defensor.l.O(this.A, c);
                }
            }
            if (repurchaseInfo.a() && (b = repurchaseInfo.b()) != null && !b.isEmpty()) {
                aN();
                FlexibleTextView flexibleTextView = this.au;
                if (flexibleTextView != null) {
                    flexibleTextView.setVisibility(0);
                    this.au.setText(b);
                }
                u.a d = repurchaseInfo.d();
                this.aD = d;
                if (d != null && searchResultEntity.goods_id != null) {
                    this.aD.a(searchResultEntity.goods_id);
                    if (com.xunmeng.pinduoduo.search.g.e.h(this.aD)) {
                        aO(true);
                    }
                }
            }
        }
    }

    public void U(boolean z) {
        int i;
        int i2;
        if (com.android.efix.d.c(new Object[]{new Byte(z ? (byte) 1 : (byte) 0)}, this, k, false, 11642).f1422a) {
            return;
        }
        if (z) {
            i = E(this.ag);
        } else {
            i = com.xunmeng.pinduoduo.app_search_common.b.a.ad;
        }
        this.t = i;
        if (z) {
            i2 = E(this.ag) - com.xunmeng.pinduoduo.search.d.b.s;
        } else {
            i2 = com.xunmeng.pinduoduo.app_search_common.b.a.ac;
        }
        this.u = i2;
        this.am.a(i2);
    }

    public void V(SearchResultEntity searchResultEntity) {
        ViewStub viewStub;
        if (com.android.efix.d.c(new Object[]{searchResultEntity}, this, k, false, 11650).f1422a || searchResultEntity.getOnImageBottomViewType() != com.xunmeng.pinduoduo.search.entity.i.e || searchResultEntity.getTagList().isEmpty() || (viewStub = this.aw) == null) {
            return;
        }
        if (this.ax == null) {
            View inflate = viewStub.inflate();
            this.ax = inflate;
            if (inflate != null) {
                inflate.setPadding(com.xunmeng.pinduoduo.search.d.b.m, 0, com.xunmeng.pinduoduo.search.d.b.m, 0);
                this.ax.setBackgroundColor(-218103809);
            }
        }
        if (this.ay == null && (this.ax instanceof ViewGroup)) {
            this.ay = new TagsViewHolder((ViewGroup) this.ax, this.u);
        }
        if (this.ay != null) {
            aK(this.ax, true);
            this.ay.setTagWidth(this.u);
            this.ay.doBindLabelsWithoutBg(true, searchResultEntity.getTagList(), false);
        }
    }

    public void W() {
        if (com.android.efix.d.c(new Object[0], this, k, false, 11652).f1422a) {
            return;
        }
        SearchTagCoupon searchTagCoupon = this.aA;
        if (searchTagCoupon != null) {
            searchTagCoupon.e();
            aK(this.aA, false);
        }
        SearchTagCoupon searchTagCoupon2 = this.ar;
        if (searchTagCoupon2 != null) {
            searchTagCoupon2.e();
        }
        NewSearchTagCouponView newSearchTagCouponView = this.as;
        if (newSearchTagCouponView != null) {
            newSearchTagCouponView.d();
            aK(this.as, false);
        }
        Z(com.xunmeng.pinduoduo.search.d.b.i);
    }

    public SearchTagCoupon X(SearchResultEntity searchResultEntity) {
        ViewStub viewStub;
        ViewStub viewStub2;
        com.android.efix.e c = com.android.efix.d.c(new Object[]{searchResultEntity}, this, k, false, 11653);
        if (c.f1422a) {
            return (SearchTagCoupon) c.b;
        }
        if (com.xunmeng.pinduoduo.search.s.u.N()) {
            if (searchResultEntity.getOnImageBottomViewType() != com.xunmeng.pinduoduo.search.entity.i.d) {
                return null;
            }
            if (this.aA == null && (viewStub2 = this.az) != null) {
                View inflate = viewStub2.inflate();
                if (inflate instanceof SearchTagCoupon) {
                    SearchTagCoupon searchTagCoupon = (SearchTagCoupon) inflate;
                    this.aA = searchTagCoupon;
                    searchTagCoupon.setPadding(com.xunmeng.pinduoduo.search.d.b.m, 0, 0, 0);
                    this.aA.getLayoutParams().height = com.xunmeng.pinduoduo.search.d.b.x;
                    this.aA.setBackgroundColor(-218103809);
                }
            }
            aK(this.aA, true);
            return this.aA;
        }
        if (this.ar == null && (viewStub = this.aq) != null) {
            View inflate2 = viewStub.inflate();
            if (inflate2 instanceof SearchTagCoupon) {
                this.ar = (SearchTagCoupon) inflate2;
            }
        }
        return this.ar;
    }

    public NewSearchTagCouponView Y(SearchResultEntity searchResultEntity) {
        ViewGroup viewGroup;
        com.android.efix.e c = com.android.efix.d.c(new Object[]{searchResultEntity}, this, k, false, 11656);
        if (c.f1422a) {
            return (NewSearchTagCouponView) c.b;
        }
        if (com.xunmeng.pinduoduo.search.s.u.N() && searchResultEntity.getOnImageBottomViewType() != com.xunmeng.pinduoduo.search.entity.i.d) {
            return null;
        }
        if (this.as == null) {
            this.as = new NewSearchTagCouponView(this.itemView.getContext());
            this.as.setLayoutParams(new FrameLayout.LayoutParams(-1, -2));
            this.as.setUseMaxWidth(true);
        }
        if (com.xunmeng.pinduoduo.search.s.u.N()) {
            viewGroup = this.z;
        } else {
            viewGroup = this.ap;
        }
        ViewGroup viewGroup2 = (ViewGroup) this.as.getParent();
        if (viewGroup2 != viewGroup) {
            if (viewGroup2 != null) {
                viewGroup2.removeView(this.as);
            }
            if (viewGroup != null) {
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.as.getLayoutParams();
                if (viewGroup == this.z) {
                    layoutParams.gravity = 83;
                    this.as.setPadding(com.xunmeng.pinduoduo.search.d.b.m, 0, com.xunmeng.pinduoduo.search.d.b.m, 0);
                    this.as.setBackgroundColor(-218103809);
                    this.as.b(true);
                    aK(this.as, true);
                } else {
                    layoutParams.gravity = 51;
                    this.as.setPadding(0, 0, 0, 0);
                    this.as.setBackgroundColor(-1);
                    this.as.b(false);
                }
                viewGroup.addView(this.as);
            }
        }
        return this.as;
    }

    public void Z(int i) {
        RelativeLayout relativeLayout;
        if (!com.android.efix.d.c(new Object[]{new Integer(i)}, this, k, false, 11658).f1422a && (relativeLayout = this.n) != null) {
            relativeLayout.setPadding(com.xunmeng.pinduoduo.search.d.b.m, i, com.xunmeng.pinduoduo.search.d.b.m, com.xunmeng.pinduoduo.search.d.b.i);
        }
    }

    @Override // com.xunmeng.android_ui.b.e
    public String getDisplayTitle() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, k, false, 11626);
        if (c.f1422a) {
            return (String) c.b;
        }
        return this.am.getDisplayTitle();
    }

    @Override // com.xunmeng.android_ui.b.e
    public Map<String, String> getGoodsViewTrackInfo() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, k, false, 11627);
        if (c.f1422a) {
            return (Map) c.b;
        }
        HashMap hashMap = new HashMap();
        InternalDoubleColumn9k9Group internalDoubleColumn9k9Group = this.ai;
        if (internalDoubleColumn9k9Group != null) {
            internalDoubleColumn9k9Group.d(hashMap);
        }
        return hashMap;
    }

    @Override // com.xunmeng.android_ui.b.e
    public String getTagTrackInfo() {
        View view;
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, k, false, 11625);
        if (c.f1422a) {
            return (String) c.b;
        }
        boolean N = com.xunmeng.pinduoduo.search.s.u.N();
        if (N) {
            view = this.ax;
        } else {
            view = this.o;
        }
        if (view == null || view.getVisibility() != 0) {
            return null;
        }
        if (N) {
            TagsViewHolder tagsViewHolder = this.ay;
            if (tagsViewHolder == null) {
                return null;
            }
            return tagsViewHolder.getTagTrackInfo();
        }
        return this.am.getTagTrackInfo();
    }

    @Override // com.xunmeng.pinduoduo.search.holder.c
    public void h() {
        if (com.android.efix.d.c(new Object[0], this, k, false, 11632).f1422a) {
            return;
        }
        com.xunmeng.pinduoduo.search.s.ab.f(this.av, 8);
        com.xunmeng.pinduoduo.search.s.ab.f(this.A, 8);
        com.xunmeng.pinduoduo.search.s.ab.f(this.at, 8);
        aK(this.at, false);
        W();
        com.xunmeng.pinduoduo.search.s.ab.f(this.ax, 8);
        aK(this.ax, false);
        com.xunmeng.pinduoduo.search.s.ab.f(this.ai, 8);
        aK(this.ai, false);
        com.xunmeng.pinduoduo.search.s.ab.f(this.al, 8);
        aL();
        com.xunmeng.pinduoduo.app_search_common.g.t.a(this.aB, 8);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (com.android.efix.d.c(new Object[]{view}, this, k, false, 11646).f1422a) {
            return;
        }
        if ((view == this.au || view == this.n || view == this.m) && !com.xunmeng.pinduoduo.util.aa.b(1000L) && !aS()) {
            this.itemView.performClick();
        }
    }

    @Override // android.view.View.OnLongClickListener
    public boolean onLongClick(View view) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{view}, this, k, false, 11647);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        if (view != this.n && view != this.m) {
            return false;
        }
        this.itemView.performLongClick();
        return true;
    }

    public void L(SearchResultEntity searchResultEntity, GlideUtils.Listener listener, boolean z, Goods.HdUrlInfo hdUrlInfo, boolean z2, boolean z3) {
        RatioImageView ratioImageView;
        String str;
        boolean z4;
        String str2;
        String str3;
        boolean z5;
        boolean z6;
        if (com.android.efix.d.c(new Object[]{searchResultEntity, listener, new Byte(z ? (byte) 1 : (byte) 0), hdUrlInfo, new Byte(z2 ? (byte) 1 : (byte) 0), new Byte(z3 ? (byte) 1 : (byte) 0)}, this, k, false, 11610).f1422a || (ratioImageView = this.l) == null || !(ratioImageView instanceof RecRatioImageView)) {
            return;
        }
        RecRatioImageView recRatioImageView = (RecRatioImageView) ratioImageView;
        Goods.CreativeAdInfo creativeAdInfo = searchResultEntity.getCreativeAdInfo();
        String str4 = null;
        if (creativeAdInfo != null) {
            str4 = creativeAdInfo.getImageUrl();
            Logger.logI("SearchResultDoubleHolder", "ad info url: " + str4, "0");
            str = searchResultEntity.getHd_thumb_wm();
        } else {
            str = null;
        }
        if (z && TextUtils.isEmpty(str4)) {
            str4 = searchResultEntity.getLong_thumb_url();
            Logger.logI("SearchResultDoubleHolder", "long img url: " + str4, "0");
            str = searchResultEntity.getLong_thumb_wm();
        }
        if (TextUtils.isEmpty(str4)) {
            str4 = searchResultEntity.getHd_url();
            str = searchResultEntity.getHd_thumb_wm();
            z4 = !TextUtils.isEmpty(str4);
            Logger.logI("SearchResultDoubleHolder", "hd url: " + str4 + ", need crop: " + z4, "0");
        } else {
            z4 = false;
        }
        if (TextUtils.isEmpty(str4)) {
            str3 = searchResultEntity.getThumb_url();
            Logger.logI("SearchResultDoubleHolder", "thumb url: " + str3, "0");
            str2 = searchResultEntity.getThumb_wm();
        } else {
            str2 = str;
            str3 = str4;
        }
        float f = 1.0f;
        if (z4 && hdUrlInfo != null && hdUrlInfo.getHeight() != 0 && hdUrlInfo.getWidth() != 0) {
            Logger.logI("SearchResultDoubleHolder", "hd h: " + hdUrlInfo.getHeight() + ", w: " + hdUrlInfo.getWidth(), "0");
            double width = (double) hdUrlInfo.getWidth();
            Double.isNaN(width);
            double height = (double) hdUrlInfo.getHeight();
            Double.isNaN(height);
            recRatioImageView.setRecRatio((float) ((width * 1.0d) / height));
        } else {
            recRatioImageView.setRecRatio(1.0f);
        }
        if (z) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00074KM", "0");
            recRatioImageView.setRatio(1.5f);
        } else {
            recRatioImageView.setRatio(1.0f);
        }
        this.aj = z3;
        aQ();
        recRatioImageView.setScaleType(ImageView.ScaleType.FIT_XY);
        int bottom = recRatioImageView.getBottom();
        float width2 = recRatioImageView.getWidth();
        if (z) {
            f = 1.5f;
        }
        recRatioImageView.setBottom((int) (width2 * f));
        Logger.logI("SearchResultDoubleHolder", "lastBottom: " + bottom + ", curBottom: " + recRatioImageView.getBottom(), "0");
        searchResultEntity.setDisplayedImageUrl(str3);
        M(str3, str2, listener, false, new BitmapTransformation[0]);
        boolean N = com.xunmeng.pinduoduo.search.s.u.N();
        boolean i = com.xunmeng.pinduoduo.search.g.e.i(searchResultEntity.getGoodsSpecialText());
        if (!N ? !(!i && com.xunmeng.pinduoduo.search.g.a.i(searchResultEntity.getImageBanner()) && TextUtils.isEmpty(str2)) : searchResultEntity.getOnImageBottomViewType() != com.xunmeng.pinduoduo.search.entity.i.f) {
            z5 = z2 ? 1 : 0;
            aT(searchResultEntity, z5);
        } else {
            z5 = z2 ? 1 : 0;
            InternalDoubleColumn9k9Group internalDoubleColumn9k9Group = this.ai;
            if (internalDoubleColumn9k9Group != null) {
                internalDoubleColumn9k9Group.setVisibility(8);
            }
        }
        if (N) {
            z6 = searchResultEntity.getOnImageBottomViewType() == com.xunmeng.pinduoduo.search.entity.i.b;
            V(searchResultEntity);
        } else {
            z6 = i || z5;
        }
        this.am.bindImageBottomCover(z6, 0.0f, z2, -328966, searchResultEntity.mall_style, searchResultEntity.mall_name, true, this.am.b(), searchResultEntity.getGoodsSpecialText());
        aK(this.av, z6 && i);
        R(searchResultEntity);
        aI(searchResultEntity, N, z6, z5);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void ab() {
        Logger.logI(com.pushsdk.a.d, "\u0005\u00074Le", "0");
        aR();
        aQ();
    }

    public s(View view, int i) {
        super(view);
        this.aF = new View.OnTouchListener(this) { // from class: com.xunmeng.pinduoduo.search.holder.t

            /* renamed from: a  reason: collision with root package name */
            private final s f20316a;

            @Override // android.view.View.OnTouchListener
            public boolean onTouch(View view2, MotionEvent motionEvent) {
                return this.f20316a.aa(view2, motionEvent);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f20316a = this;
            }
        };
        this.ag = view.getContext();
        this.s = i;
        this.t = com.xunmeng.pinduoduo.app_search_common.b.a.ad;
        this.am = new r(view, i);
        this.B = view.findViewById(R.id.pdd_res_0x7f090813);
        this.l = (RatioImageView) view.findViewById(R.id.pdd_res_0x7f090034);
        this.m = view.findViewById(R.id.pdd_res_0x7f090780);
        this.an = view.findViewById(R.id.pdd_res_0x7f09268c);
        this.ao = view.findViewById(R.id.pdd_res_0x7f091464);
        this.n = (RelativeLayout) view.findViewById(R.id.pdd_res_0x7f0913ca);
        this.o = (LinearLayout) view.findViewById(R.id.pdd_res_0x7f090f7f);
        this.p = (LinearLayout) view.findViewById(R.id.pdd_res_0x7f09161f);
        this.aq = (ViewStub) view.findViewById(R.id.pdd_res_0x7f091ebf);
        this.q = (TextView) view.findViewById(R.id.pdd_res_0x7f091b0c);
        this.r = (SimpleNearbyViewNew) this.am.itemView.findViewById(R.id.pdd_res_0x7f091098);
        this.v = (TextView) view.findViewById(R.id.pdd_res_0x7f091a79);
        this.w = (ImageView) view.findViewById(R.id.pdd_res_0x7f090ba2);
        AppCompatTextView appCompatTextView = this.am.B;
        this.x = appCompatTextView;
        com.xunmeng.pinduoduo.search.s.z.d(appCompatTextView);
        TextView textView = (TextView) view.findViewById(R.id.pdd_res_0x7f091a6f);
        this.y = textView;
        com.xunmeng.pinduoduo.search.s.z.d(textView);
        ViewGroup viewGroup = (ViewGroup) view.findViewById(R.id.pdd_res_0x7f090720);
        this.z = viewGroup;
        this.ah = (ViewStub) view.findViewById(R.id.pdd_res_0x7f091e5f);
        if (viewGroup != null) {
            this.aw = (ViewStub) viewGroup.findViewById(R.id.pdd_res_0x7f091ea2);
            this.av = viewGroup.findViewById(R.id.pdd_res_0x7f090913);
            this.az = (ViewStub) viewGroup.findViewById(R.id.pdd_res_0x7f091ea3);
            viewGroup.setBackgroundColor(-197380);
        }
        RelativeLayout relativeLayout = this.n;
        if (relativeLayout != null) {
            this.ap = (FrameLayout) relativeLayout.findViewById(R.id.pdd_res_0x7f090778);
        }
        if (ak) {
            RatioImageView ratioImageView = this.l;
            if (ratioImageView instanceof RecRatioImageView) {
                ((RecRatioImageView) ratioImageView).setConfigChangedListener(new RecRatioImageView.a(this) { // from class: com.xunmeng.pinduoduo.search.holder.u
                    private final s b;

                    @Override // com.xunmeng.android_ui.RecRatioImageView.a
                    public void a() {
                        this.b.ab();
                    }

                    /* JADX INFO: Access modifiers changed from: package-private */
                    {
                        this.b = this;
                    }
                });
            }
        }
        aH();
        Z(com.xunmeng.pinduoduo.search.d.b.i);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ boolean aa(View view, MotionEvent motionEvent) {
        if (motionEvent.getActionMasked() == 1 && !com.xunmeng.pinduoduo.util.aa.b(1000L) && !aS()) {
            this.itemView.performClick();
            return false;
        }
        return false;
    }

    @Override // com.xunmeng.pinduoduo.search.holder.c
    public TextView a() {
        return this.A;
    }

    @Override // com.xunmeng.pinduoduo.search.holder.c
    public TextView b() {
        return this.v;
    }

    @Override // com.xunmeng.pinduoduo.search.holder.c
    public ImageView c() {
        return this.w;
    }

    @Override // com.xunmeng.pinduoduo.search.holder.c
    public TextView d() {
        return this.x;
    }

    @Override // com.xunmeng.pinduoduo.search.holder.c
    public TextView e() {
        return this.y;
    }

    @Override // com.xunmeng.pinduoduo.search.holder.c
    public TextView f() {
        return this.q;
    }

    @Override // com.xunmeng.pinduoduo.search.holder.c
    public SimpleNearbyViewNew g() {
        return this.r;
    }

    @Override // com.xunmeng.pinduoduo.search.holder.c
    public TextView i() {
        return null;
    }

    @Override // com.xunmeng.pinduoduo.search.holder.c
    public View j() {
        return null;
    }
}
