package com.xunmeng.pinduoduo.order.c;

import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.content.res.ColorStateList;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.StateListDrawable;
import android.net.Uri;
import android.support.constraint.ConstraintLayout;
import android.support.v4.content.ContextCompat;
import android.support.v7.widget.RecyclerView;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.style.AbsoluteSizeSpan;
import android.text.style.ForegroundColorSpan;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.aimi.android.common.entity.ForwardProps;
import com.aimi.android.common.stat.EventStat;
import com.aimi.android.common.stat.EventWrapper;
import com.aimi.android.common.stat.util.NewEventTrackerUtils;
import com.bumptech.glide.load.engine.DiskCacheStrategy;
import com.bumptech.glide.request.target.Target;
import com.google.devtools.build.android.desugar.runtime.ThrowableExtension;
import com.xunmeng.android_ui.transforms.CircleAvatarTransform;
import com.xunmeng.core.log.Logger;
import com.xunmeng.core.track.ITracker;
import com.xunmeng.core.track.api.IEventTrack;
import com.xunmeng.pdd_av_foundation.pddvideocapturekitapi.base.monitor.Consts;
import com.xunmeng.pdd_av_foundation.pddvideocapturekitapi.base.service.EditAndPublishJsService;
import com.xunmeng.pinduoduo.amui.flexibleview.FlexibleImageView;
import com.xunmeng.pinduoduo.amui.flexibleview.FlexibleLinearLayout;
import com.xunmeng.pinduoduo.amui.flexibleview.FlexibleTextView;
import com.xunmeng.pinduoduo.aop_defensor.p;
import com.xunmeng.pinduoduo.api.order.a.a;
import com.xunmeng.pinduoduo.api_router.interfaces.RouterService;
import com.xunmeng.pinduoduo.app_base_ui.helper.AlertDialogHelper;
import com.xunmeng.pinduoduo.app_base_ui.widget.PDDRecyclerView;
import com.xunmeng.pinduoduo.base.fragment.BaseFragment;
import com.xunmeng.pinduoduo.basekit.util.JSONFormatUtils;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.basekit.util.SourceReFormat;
import com.xunmeng.pinduoduo.common.track.EventTrackSafetyUtils;
import com.xunmeng.pinduoduo.entity.ReasonEntity;
import com.xunmeng.pinduoduo.glide.GlideUtils;
import com.xunmeng.pinduoduo.glide.RoundedCornersTransformation;
import com.xunmeng.pinduoduo.glide.target.EmptyTarget;
import com.xunmeng.pinduoduo.lego.service.ILegoModuleService;
import com.xunmeng.pinduoduo.lego.service.n;
import com.xunmeng.pinduoduo.lego.v8.view.LegoView;
import com.xunmeng.pinduoduo.order.OrderCategoryFragment;
import com.xunmeng.pinduoduo.order.OrderFragment;
import com.xunmeng.pinduoduo.order.OrderSearchFragment;
import com.xunmeng.pinduoduo.order.a.d;
import com.xunmeng.pinduoduo.order.entity.OrderItem;
import com.xunmeng.pinduoduo.order.entity.j;
import com.xunmeng.pinduoduo.order.entity.m;
import com.xunmeng.pinduoduo.order.entity.s;
import com.xunmeng.pinduoduo.order.utils.ab;
import com.xunmeng.pinduoduo.order.utils.ac;
import com.xunmeng.pinduoduo.order.utils.ae;
import com.xunmeng.pinduoduo.order.utils.z;
import com.xunmeng.pinduoduo.order.view.OrderScoreSelectView;
import com.xunmeng.pinduoduo.order.view.SizeChangeLinearLayout;
import com.xunmeng.pinduoduo.order.view.c;
import com.xunmeng.pinduoduo.popup.local.HighLayerData;
import com.xunmeng.pinduoduo.ui.span.GlideCenterImageSpan;
import com.xunmeng.pinduoduo.ui.widget.AdjustBoundsImageView;
import com.xunmeng.pinduoduo.util.ImString;
import com.xunmeng.pinduoduo.util.aa;
import com.xunmeng.pinduoduo.util.ap;
import com.xunmeng.pinduoduo.util.r;
import com.xunmeng.pinduoduo.widget.CountDownListener;
import com.xunmeng.pinduoduo.widget.CountDownTextView;
import com.xunmeng.pinduoduo.widget.IconSVGView;
import com.xunmeng.pinduoduo.widget.MyLeadingMarginSpan2;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class g extends RecyclerView.ViewHolder implements View.OnClickListener, PDDRecyclerView.IRecycleHolder {

    /* renamed from: a  reason: collision with root package name */
    public static com.android.efix.a f18683a;
    private int K;
    private ImageView L;
    private ViewGroup M;
    private TextView N;
    private View O;
    private View P;
    private ViewGroup Q;
    private TextView R;
    private View S;
    private ImageView T;
    private TextView U;
    private FlexibleTextView V;
    private TextView W;
    private TextView X;
    private TextView Y;
    private LinearLayout Z;
    private ImageView aA;
    private View aB;
    private ViewGroup aC;
    private ViewGroup aD;
    private LinearLayout aE;
    private ViewGroup aF;
    private TextView aG;
    private a aH;
    private List<s> aI;
    private List<String> aJ;
    private List<View> aK;
    private LayoutInflater aL;
    private String aM;
    private float aN;
    private boolean aO;
    private boolean aP;
    private float aQ;
    private View aR;
    private LinearLayout aS;
    private final int aT;
    private final com.xunmeng.pinduoduo.order.entity.g aU;
    private com.xunmeng.pinduoduo.order.utils.d aV;
    private TextView aa;
    private LinearLayout ab;
    private LinearLayout ac;
    private IconSVGView ad;
    private TextView ae;
    private boolean af;
    private TextView ag;
    private TextView ah;
    private LinearLayout ai;
    private ConstraintLayout aj;
    private ImageView ak;
    private ImageView al;
    private TextView am;
    private IconSVGView an;
    private ImageView ao;
    private ImageView ap;
    private ImageView aq;
    private ImageView ar;
    private ImageView as;
    private View at;
    private com.xunmeng.pinduoduo.order.view.c au;
    private ViewStub av;
    private View aw;
    private View ax;
    private TextView ay;
    private ViewGroup az;
    public boolean b;
    public int c;
    public CountDownTextView d;
    public SizeChangeLinearLayout e;
    public View f;
    public View g;
    public View h;
    public View i;
    public int j;
    public OrderItem k;
    public com.xunmeng.pinduoduo.order.entity.l l;
    public com.xunmeng.pinduoduo.order.d.c m;
    public com.xunmeng.pinduoduo.order.a.b n;
    public OrderFragment o;
    public int p;
    int q;
    TextView r;
    com.xunmeng.pinduoduo.lego.v8.core.c s;
    n t;
    LegoView u;

    public static int D(OrderFragment orderFragment) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{orderFragment}, null, f18683a, true, 10429);
        if (c.f1422a) {
            return ((Integer) c.b).intValue();
        }
        if (orderFragment instanceof OrderSearchFragment) {
            return -1;
        }
        if (orderFragment instanceof OrderCategoryFragment) {
            return ((OrderCategoryFragment) orderFragment).K;
        }
        Logger.logE(com.pushsdk.a.d, "\u0005\u00074jA", "0");
        return 0;
    }

    public static boolean E(int i) {
        return i == 1 || i == 2 || i == 3 || i == 4;
    }

    private void aX(final OrderItem orderItem) {
        String str;
        String str2;
        if (!com.android.efix.d.c(new Object[]{orderItem}, this, f18683a, false, 10385).f1422a && this.aO && this.ai != null) {
            if (orderItem.O != null) {
                List<OrderItem.c> list = orderItem.O.b;
                if (list != null) {
                    this.aQ = 0.0f;
                    for (int i = 0; i < com.xunmeng.pinduoduo.aop_defensor.l.u(list); i++) {
                        OrderItem.c cVar = (OrderItem.c) com.xunmeng.pinduoduo.aop_defensor.l.y(list, i);
                        if (cVar.f18728a == 1 && !TextUtils.isEmpty(cVar.b)) {
                            TextView textView = new TextView(G());
                            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -1);
                            Logger.logI("OrderHolder", "text: " + cVar.b + "text size: " + cVar.c, "0");
                            textView.setLayoutParams(layoutParams);
                            textView.setTextSize(1, (float) cVar.c);
                            if (cVar.d == null) {
                                str = "#9C9C9C";
                            } else {
                                str = cVar.d;
                            }
                            textView.setTextColor(com.xunmeng.pinduoduo.aop_defensor.h.a(str));
                            textView.setGravity(17);
                            com.xunmeng.pinduoduo.aop_defensor.l.O(textView, cVar.b);
                            float f = this.aQ;
                            if (textView.getText() != null) {
                                str2 = textView.getText().toString();
                            } else {
                                str2 = com.pushsdk.a.d;
                            }
                            this.aQ = f + bp(textView, str2);
                            this.ai.addView(textView);
                        } else if (cVar.f18728a == 2 && cVar.e != null && cVar.h != null) {
                            try {
                                JSONObject jSONObject = new JSONObject(cVar.h.toString());
                                ImageView imageView = new ImageView(G());
                                float g = com.xunmeng.pinduoduo.basekit.commonutil.b.g(jSONObject.optString("left_margin"), 0.0f);
                                float g2 = com.xunmeng.pinduoduo.basekit.commonutil.b.g(jSONObject.optString("right_margin"), 0.0f);
                                LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(ScreenUtil.dip2px(cVar.f), ScreenUtil.dip2px(cVar.g));
                                layoutParams2.leftMargin = ScreenUtil.dip2px(g);
                                layoutParams2.rightMargin = ScreenUtil.dip2px(g2);
                                this.aQ += ScreenUtil.dip2px(g + g2 + cVar.f);
                                imageView.setLayoutParams(layoutParams2);
                                GlideUtils.with(imageView.getContext()).load(cVar.e).imageCDNParams(GlideUtils.ImageCDNParams.QUARTER_SCREEN).placeHolder(R.drawable.pdd_res_0x7f0700d2).error(R.drawable.pdd_res_0x7f0700d2).into(imageView);
                                this.ai.addView(imageView);
                            } catch (Exception e) {
                                Logger.logI("OrderHolder", "setLeftComponentsInfo Exception: " + e, "0");
                            }
                        }
                    }
                }
                Logger.logI("OrderHolder", "leftComponentsWidth: " + this.aQ, "0");
                if (orderItem.O.c != null) {
                    final String str3 = orderItem.O.c;
                    this.ai.setOnClickListener(new View.OnClickListener() { // from class: com.xunmeng.pinduoduo.order.c.g.24

                        /* renamed from: a  reason: collision with root package name */
                        public static com.android.efix.a f18704a;

                        @Override // android.view.View.OnClickListener
                        public void onClick(View view) {
                            if (com.android.efix.d.c(new Object[]{view}, this, f18704a, false, 10220).f1422a) {
                                return;
                            }
                            Logger.logI(com.pushsdk.a.d, "\u0005\u00074gg", "0");
                            g.this.w(orderItem.O.d);
                            RouterService.getInstance().builder(g.this.G(), str3).r();
                        }
                    });
                } else {
                    this.ai.setClickable(false);
                    this.ai.setFocusable(false);
                }
                this.ai.setVisibility(0);
                return;
            }
            this.ai.setVisibility(8);
        }
    }

    private void aY(List<OrderItem.k> list) {
        LinearLayout linearLayout;
        com.xunmeng.pinduoduo.order.entity.l lVar;
        ViewGroup viewGroup;
        if (com.android.efix.d.c(new Object[]{list}, this, f18683a, false, 10387).f1422a || (linearLayout = this.aE) == null) {
            return;
        }
        linearLayout.removeAllViews();
        ViewGroup viewGroup2 = this.aF;
        if (viewGroup2 != null) {
            viewGroup2.setVisibility(8);
        }
        if (list != null && this.k != null) {
            for (int i = 0; i < com.xunmeng.pinduoduo.aop_defensor.l.u(list); i++) {
                if (i >= 5 && !this.k.c && (viewGroup = this.aF) != null && viewGroup.getVisibility() != 0) {
                    this.aF.setVisibility(0);
                    com.xunmeng.pinduoduo.aop_defensor.l.O(this.aG, ImString.format(R.string.app_order_tv_goods_more, Integer.valueOf(com.xunmeng.pinduoduo.aop_defensor.l.u(list) - 5)));
                }
                if (this.k.c || i < 5) {
                    OrderItem.k kVar = (OrderItem.k) com.xunmeng.pinduoduo.aop_defensor.l.y(list, i);
                    if (kVar != null && kVar.b != null && com.xunmeng.pinduoduo.aop_defensor.l.u(kVar.b) > 0 && (lVar = (com.xunmeng.pinduoduo.order.entity.l) com.xunmeng.pinduoduo.aop_defensor.l.y(kVar.b, 0)) != null) {
                        View inflate = this.aL.inflate(R.layout.pdd_res_0x7f0c03a2, this.aD, false);
                        a aVar = new a(inflate);
                        if (this.b) {
                            ViewGroup.LayoutParams layoutParams = inflate.getLayoutParams();
                            layoutParams.height = ScreenUtil.dip2px(106.0f);
                            inflate.setLayoutParams(layoutParams);
                        }
                        aZ(aVar, lVar, kVar);
                        bx(kVar.d, aVar.g);
                        if (!TextUtils.isEmpty(kVar.f)) {
                            aVar.h.setVisibility(0);
                            com.xunmeng.pinduoduo.aop_defensor.l.O(aVar.h, kVar.f);
                            aVar.h.setTextColor(r.b(kVar.g, -6513508));
                        } else {
                            aVar.h.setVisibility(8);
                        }
                        this.aE.addView(inflate);
                    }
                } else {
                    return;
                }
            }
        }
    }

    private void aZ(final a aVar, com.xunmeng.pinduoduo.order.entity.l lVar, OrderItem.k kVar) {
        List<OrderItem.f> list;
        int i;
        long j;
        CharSequence charSequence;
        String str;
        int i2;
        int i3 = 2;
        if (com.android.efix.d.c(new Object[]{aVar, lVar, kVar}, this, f18683a, false, 10388).f1422a) {
            return;
        }
        OrderItem orderItem = this.k;
        SpannableStringBuilder spannableStringBuilder = null;
        if (orderItem != null && orderItem.Y()) {
            ba(aVar.f18717a, aVar.i, lVar.b, kVar.e);
        } else {
            TextView textView = aVar.f18717a;
            ViewGroup viewGroup = this.az;
            String str2 = lVar.b;
            OrderItem orderItem2 = this.k;
            if (orderItem2 != null) {
                list = orderItem2.F;
            } else {
                list = null;
            }
            ba(textView, viewGroup, str2, list);
        }
        String str3 = lVar.f;
        TextView textView2 = aVar.b;
        if (TextUtils.isEmpty(str3)) {
            i = 8;
        } else {
            i = 0;
        }
        textView2.setVisibility(i);
        com.xunmeng.pinduoduo.aop_defensor.l.O(aVar.b, str3);
        TextView textView3 = aVar.b;
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) textView3.getLayoutParams();
        if (lVar.p != 1) {
            if (lVar.p == 2) {
                i3 = Integer.MAX_VALUE;
            } else {
                i3 = 1;
            }
        }
        textView3.setMaxLines(i3);
        marginLayoutParams.topMargin = ScreenUtil.dip2px(5.0f);
        textView3.setLayoutParams(marginLayoutParams);
        long j2 = lVar.d;
        if (this.b) {
            j = 14;
        } else {
            j = 9;
        }
        CharSequence regularReFormatPrice = SourceReFormat.regularReFormatPrice(j2, j);
        if (!TextUtils.isEmpty(lVar.o)) {
            spannableStringBuilder = new SpannableStringBuilder(lVar.o);
            spannableStringBuilder.append((CharSequence) " ");
            spannableStringBuilder.append(regularReFormatPrice);
        }
        TextView textView4 = aVar.e;
        if (spannableStringBuilder == null) {
            charSequence = regularReFormatPrice;
        } else {
            charSequence = spannableStringBuilder;
        }
        com.xunmeng.pinduoduo.aop_defensor.l.O(textView4, charSequence);
        TextView textView5 = aVar.e;
        StringBuilder sb = new StringBuilder();
        sb.append(ImString.get(R.string.app_order_goods_price_prefix));
        if (spannableStringBuilder != null) {
            regularReFormatPrice = spannableStringBuilder;
        }
        sb.append((Object) regularReFormatPrice);
        textView5.setContentDescription(sb.toString());
        if (lVar.c > 0) {
            com.xunmeng.pinduoduo.aop_defensor.l.O(aVar.f, ImString.format(R.string.app_order_bug_count, Integer.valueOf(lVar.c)));
            if (this.b) {
                aVar.f.setTextSize(1, 16.0f);
            }
            aVar.f.setVisibility(0);
        } else {
            aVar.f.setVisibility(8);
        }
        boolean z = this.k.g;
        View view = this.P;
        if (view != null) {
            if (z) {
                i2 = 0;
            } else {
                i2 = 8;
            }
            com.xunmeng.pinduoduo.aop_defensor.l.T(view, i2);
            if (this.b) {
                aVar.b.setTextSize(1, 16.0f);
                aVar.e.setTextSize(1, 20.0f);
                ViewGroup.LayoutParams layoutParams = this.P.getLayoutParams();
                layoutParams.width = ScreenUtil.dip2px(21.0f);
                layoutParams.height = ScreenUtil.dip2px(16.0f);
                this.P.setLayoutParams(layoutParams);
            }
        }
        if (lVar.n != null) {
            str = lVar.n.f18766a;
        } else {
            str = com.pushsdk.a.d;
        }
        if (!TextUtils.isEmpty(str)) {
            aVar.d.setVisibility(0);
            com.xunmeng.pinduoduo.aop_defensor.l.O(aVar.d, str);
        } else {
            aVar.d.setVisibility(8);
        }
        String str4 = lVar.g;
        if (!TextUtils.isEmpty(str4)) {
            if (this.b) {
                ViewGroup.LayoutParams layoutParams2 = aVar.c.getLayoutParams();
                layoutParams2.width = ScreenUtil.dip2px(98.0f);
                layoutParams2.height = ScreenUtil.dip2px(98.0f);
                aVar.c.setLayoutParams(layoutParams2);
            }
            int[] widthAndQuality = GlideUtils.getWidthAndQuality(aVar.c.getWidth());
            GlideUtils.Builder listener = GlideUtils.with(aVar.c.getContext()).diskCacheStrategy(DiskCacheStrategy.ALL).load(str4).width(com.xunmeng.pinduoduo.aop_defensor.l.b(widthAndQuality, 0)).quality(com.xunmeng.pinduoduo.aop_defensor.l.b(widthAndQuality, 1)).placeHolder(R.drawable.pdd_res_0x7f0700d2).error(R.drawable.pdd_res_0x7f0700d2).listener(new GlideUtils.Listener() { // from class: com.xunmeng.pinduoduo.order.c.g.25

                /* renamed from: a  reason: collision with root package name */
                public static com.android.efix.a f18705a;

                @Override // com.xunmeng.pinduoduo.glide.GlideUtils.Listener
                public boolean onResourceReady(Object obj, Object obj2, Target target, boolean z2, boolean z3) {
                    com.android.efix.e c = com.android.efix.d.c(new Object[]{obj, obj2, target, new Byte(z2 ? (byte) 1 : (byte) 0), new Byte(z3 ? (byte) 1 : (byte) 0)}, this, f18705a, false, 10234);
                    if (c.f1422a) {
                        return ((Boolean) c.b).booleanValue();
                    }
                    if (g.this.n != null) {
                        g.this.n.c(aVar.c);
                    }
                    return false;
                }

                @Override // com.xunmeng.pinduoduo.glide.GlideUtils.Listener
                public boolean onException(Exception exc, Object obj, Target target, boolean z2) {
                    return false;
                }
            });
            if (lVar.h != null) {
                listener.imageCDNParams(GlideUtils.ImageCDNParams.THIRD_SCREEN).watermark(lVar.h.f18767a).wmSize(400).build().into(aVar.c);
                aVar.c.setColorFilter(new PorterDuffColorFilter(167772160, PorterDuff.Mode.SRC_OVER));
                return;
            }
            listener.isWebp(true).build().into(aVar.c);
            aVar.c.setColorFilter(new PorterDuffColorFilter(167772160, PorterDuff.Mode.SRC_OVER));
        }
    }

    private void bB(OrderItem.l lVar) {
        String str;
        if (!com.android.efix.d.c(new Object[]{lVar}, this, f18683a, false, 10417).f1422a && !TextUtils.isEmpty(lVar.g)) {
            EventTrackSafetyUtils.Builder pageSection = NewEventTrackerUtils.with(G()).pageSection("order_list");
            OrderItem orderItem = this.k;
            String str2 = com.pushsdk.a.d;
            if (orderItem != null) {
                str = orderItem.d;
            } else {
                str = com.pushsdk.a.d;
            }
            EventTrackSafetyUtils.Builder impr = pageSection.append("order_sn", str).impr();
            try {
                JSONObject jSONObject = new JSONObject(lVar.g);
                str2 = com.xunmeng.pinduoduo.order.utils.a.at(jSONObject, "page_el_sn");
                Iterator<String> keys = jSONObject.keys();
                while (keys.hasNext()) {
                    String next = keys.next();
                    impr.append(next, com.xunmeng.pinduoduo.order.utils.a.at(jSONObject, next));
                }
            } catch (Exception e) {
                Logger.logE("OrderHolder" + this.o, com.xunmeng.pinduoduo.aop_defensor.l.s(e), "0");
            }
            if (com.xunmeng.pinduoduo.order.utils.a.d() && TextUtils.equals(str2, "99385")) {
                String str3 = null;
                OrderItem orderItem2 = this.k;
                if (orderItem2 != null && orderItem2.x != null && !this.k.x.isEmpty()) {
                    str3 = ((com.xunmeng.pinduoduo.order.entity.l) com.xunmeng.pinduoduo.aop_defensor.l.y(this.k.x, 0)).f18765a;
                }
                impr.append("goods_id", str3).append("order_status", this.k.j);
            }
            impr.track();
        }
    }

    private void bC(final OrderItem.l lVar, final TextView textView) {
        if (com.android.efix.d.c(new Object[]{lVar, textView}, this, f18683a, false, 10418).f1422a) {
            return;
        }
        if (lVar != null && lVar.h != null) {
            GlideUtils.with(this.o).load(lVar.h).build().into(new EmptyTarget<Drawable>() { // from class: com.xunmeng.pinduoduo.order.c.g.5

                /* renamed from: a  reason: collision with root package name */
                public static com.android.efix.a f18712a;
                private final int f = ScreenUtil.dip2px(10.0f);
                private final int g = ScreenUtil.dip2px(12.0f);

                @Override // com.xunmeng.pinduoduo.glide.target.EmptyTarget
                /* renamed from: e */
                public void onResourceReady(Drawable drawable) {
                    int i;
                    int i2;
                    if (!com.android.efix.d.c(new Object[]{drawable}, this, f18712a, false, 10187).f1422a && drawable != null) {
                        if (lVar.i != null) {
                            i = ScreenUtil.dip2px(lVar.i.b);
                        } else {
                            i = this.f;
                        }
                        if (lVar.i != null) {
                            i2 = ScreenUtil.dip2px(lVar.i.f18735a);
                        } else {
                            i2 = this.g;
                        }
                        drawable.setBounds(0, 0, i, i2);
                        textView.setCompoundDrawablePadding(ScreenUtil.dip2px(4.0f));
                        textView.setCompoundDrawables(drawable, null, null, null);
                    }
                }
            });
        } else {
            textView.setCompoundDrawables(null, null, null, null);
        }
    }

    private void bE(final OrderItem orderItem) {
        int i;
        String str;
        boolean z;
        if (com.android.efix.d.c(new Object[]{orderItem}, this, f18683a, false, 10421).f1422a) {
            return;
        }
        com.xunmeng.pinduoduo.aop_defensor.l.T(this.f, 8);
        OrderItem.e eVar = orderItem.J;
        if (eVar != null && eVar.f18730a != null && ((com.xunmeng.pinduoduo.aop_defensor.l.R("express_info", eVar.f18730a.type) || com.xunmeng.pinduoduo.aop_defensor.l.R("exchange_resend_express_info", eVar.f18730a.type)) && !TextUtils.isEmpty(eVar.f18730a.message))) {
            if (orderItem.D != null) {
                i = 0;
                while (i < com.xunmeng.pinduoduo.aop_defensor.l.u(orderItem.D)) {
                    if (bD((OrderItem.l) com.xunmeng.pinduoduo.aop_defensor.l.y(orderItem.D, i)) || (eVar.f18730a.pointer != null && com.xunmeng.pinduoduo.aop_defensor.l.R(eVar.f18730a.pointer, ((OrderItem.l) com.xunmeng.pinduoduo.aop_defensor.l.y(orderItem.D, i)).e))) {
                        break;
                    }
                    i++;
                }
            }
            i = -1;
            if (i != -1) {
                SizeChangeLinearLayout sizeChangeLinearLayout = this.e;
                final View childAt = sizeChangeLinearLayout.getChildAt((sizeChangeLinearLayout.getChildCount() - i) - 1);
                if (!com.xunmeng.pinduoduo.order.utils.a.f() ? !(com.xunmeng.pinduoduo.aop_defensor.l.u(orderItem.D) < this.K || i < this.c) : i >= this.c) {
                    z = true;
                } else {
                    z = false;
                }
                if (z) {
                    com.xunmeng.pinduoduo.aop_defensor.l.T(this.f, 8);
                } else {
                    com.xunmeng.pinduoduo.aop_defensor.l.T(this.f, 0);
                    bJ(this.f);
                    this.e.a(new SizeChangeLinearLayout.a() { // from class: com.xunmeng.pinduoduo.order.c.g.6

                        /* renamed from: a  reason: collision with root package name */
                        public static com.android.efix.a f18713a;

                        @Override // com.xunmeng.pinduoduo.order.view.SizeChangeLinearLayout.a
                        public void d(int i2, int i3) {
                            if (com.android.efix.d.c(new Object[]{new Integer(i2), new Integer(i3)}, this, f18713a, false, 10181).f1422a) {
                                return;
                            }
                            int left = (childAt.getLeft() + (childAt.getWidth() / 2)) - ScreenUtil.dip2px(7.2f);
                            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) g.this.f.getLayoutParams();
                            layoutParams.leftMargin = left;
                            g.this.f.setLayoutParams(layoutParams);
                        }
                    });
                }
                this.ax.setOnClickListener(new View.OnClickListener() { // from class: com.xunmeng.pinduoduo.order.c.g.7

                    /* renamed from: a  reason: collision with root package name */
                    public static com.android.efix.a f18714a;

                    @Override // android.view.View.OnClickListener
                    public void onClick(View view) {
                        if (com.android.efix.d.c(new Object[]{view}, this, f18714a, false, 10180).f1422a) {
                            return;
                        }
                        Logger.logI(com.pushsdk.a.d, "\u0005\u00074g3", "0");
                        childAt.performClick();
                        EventTrackSafetyUtils.with(g.this.G()).pageElSn(337103).append("order_sn", orderItem.d).click().track();
                    }
                });
            } else {
                com.xunmeng.pinduoduo.aop_defensor.l.T(this.f, 8);
            }
            com.xunmeng.pinduoduo.aop_defensor.l.O(this.ay, eVar.f18730a.message);
            if (this.b) {
                this.ay.setTextSize(1, 16.0f);
            }
            Object[] objArr = new Object[5];
            objArr[0] = Boolean.valueOf(eVar.f18730a.hasRequest);
            objArr[1] = Boolean.valueOf(eVar.f18730a.endRequest);
            objArr[2] = Integer.valueOf(eVar.f18730a.action);
            objArr[3] = orderItem.d;
            com.xunmeng.pinduoduo.order.entity.l lVar = this.l;
            if (lVar != null) {
                str = lVar.b;
            } else {
                str = com.pushsdk.a.d;
            }
            objArr[4] = str;
            Logger.logI("OrderHolder", "orderHintLatest: hasRequest %s, endRequest %s, action %s, orderSn %s, goodsName %s", "0", objArr);
            if (!eVar.f18730a.hasRequest && eVar.f18730a.endRequest && eVar.f18730a.action == 1) {
                eVar.f18730a.hasRequest = true;
                this.m.j(orderItem);
                Logger.logI(com.pushsdk.a.d, "\u0005\u00074ir", "0");
            }
            com.xunmeng.pinduoduo.aop_defensor.l.T(this.ax, 0);
            com.xunmeng.pinduoduo.aop_defensor.l.T(this.aB, 0);
            com.xunmeng.pinduoduo.aop_defensor.l.U(this.aA, 8);
            return;
        }
        com.xunmeng.pinduoduo.aop_defensor.l.T(this.ax, 8);
        Logger.logI("OrderHolder", "tab name:" + com.xunmeng.pinduoduo.order.utils.a.ag(this.j) + ", orderSn:" + orderItem.d, "0");
    }

    private void bF(OrderItem orderItem) {
        int i;
        if (com.android.efix.d.c(new Object[]{orderItem}, this, f18683a, false, 10422).f1422a) {
            return;
        }
        if (!com.xunmeng.pinduoduo.order.utils.c.d()) {
            View view = this.ax;
            if (view != null) {
                com.xunmeng.pinduoduo.aop_defensor.l.T(view, 8);
                return;
            }
            return;
        }
        final OrderItem.d dVar = orderItem.L;
        int visibility = this.ax.getVisibility();
        String str = com.pushsdk.a.d;
        if (visibility != 0 && dVar != null && !TextUtils.isEmpty(dVar.b) && dVar.g != 1) {
            com.xunmeng.pinduoduo.aop_defensor.l.T(this.aB, 8);
            if (dVar.d != null) {
                com.xunmeng.pinduoduo.aop_defensor.l.U(this.aA, 0);
                GlideUtils.with(G()).load(dVar.d).into(this.aA);
            } else {
                com.xunmeng.pinduoduo.aop_defensor.l.U(this.aA, 8);
            }
            if (orderItem.D != null) {
                i = 0;
                while (i < com.xunmeng.pinduoduo.aop_defensor.l.u(orderItem.D) && i <= this.c) {
                    OrderItem.l lVar = (OrderItem.l) com.xunmeng.pinduoduo.aop_defensor.l.y(orderItem.D, i);
                    if (lVar != null && TextUtils.equals(lVar.e, dVar.e)) {
                        break;
                    }
                    i++;
                }
            }
            i = -1;
            if (i != -1) {
                SizeChangeLinearLayout sizeChangeLinearLayout = this.e;
                final View childAt = sizeChangeLinearLayout.getChildAt((sizeChangeLinearLayout.getChildCount() - i) - 1);
                this.e.a(new SizeChangeLinearLayout.a() { // from class: com.xunmeng.pinduoduo.order.c.g.8

                    /* renamed from: a  reason: collision with root package name */
                    public static com.android.efix.a f18715a;

                    @Override // com.xunmeng.pinduoduo.order.view.SizeChangeLinearLayout.a
                    public void d(int i2, int i3) {
                        if (com.android.efix.d.c(new Object[]{new Integer(i2), new Integer(i3)}, this, f18715a, false, 10183).f1422a) {
                            return;
                        }
                        int left = (childAt.getLeft() + (childAt.getWidth() / 2)) - ScreenUtil.dip2px(7.2f);
                        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) g.this.f.getLayoutParams();
                        layoutParams.leftMargin = left;
                        g.this.f.setLayoutParams(layoutParams);
                    }
                });
                com.xunmeng.pinduoduo.aop_defensor.l.T(this.f, 0);
                this.ax.setOnClickListener(new View.OnClickListener() { // from class: com.xunmeng.pinduoduo.order.c.g.9

                    /* renamed from: a  reason: collision with root package name */
                    public static com.android.efix.a f18716a;

                    @Override // android.view.View.OnClickListener
                    public void onClick(View view2) {
                        String str2;
                        if (com.android.efix.d.c(new Object[]{view2}, this, f18716a, false, 10190).f1422a) {
                            return;
                        }
                        Logger.logI(com.pushsdk.a.d, "\u0005\u00074fS", "0");
                        if (TextUtils.isEmpty(dVar.c)) {
                            return;
                        }
                        RouterService.getInstance().go(g.this.G(), dVar.c, null);
                        if (dVar.f != null) {
                            IEventTrack.Builder with = ITracker.event().with(g.this.o);
                            for (String str3 : dVar.f.keySet()) {
                                if (!TextUtils.isEmpty(str3)) {
                                    str2 = (String) com.xunmeng.pinduoduo.aop_defensor.l.h(dVar.f, str3);
                                    if (!TextUtils.isEmpty(str2)) {
                                        with.append(str3, str2);
                                    }
                                } else {
                                    str2 = null;
                                }
                                Logger.logE(com.pushsdk.a.d, "\u0005\u00074gi\u0005\u0007%s\u0005\u0007%s", "0", str3, str2);
                            }
                            if (com.xunmeng.pinduoduo.aop_defensor.l.M(with.getEventMap()) > 0) {
                                with.click().track();
                                return;
                            }
                            return;
                        }
                        ITracker.event().with(g.this.o).pageElSn(1966368).click().track();
                    }
                });
                bJ(this.f);
            } else {
                com.xunmeng.pinduoduo.aop_defensor.l.T(this.f, 8);
            }
            com.xunmeng.pinduoduo.aop_defensor.l.O(this.ay, bG(dVar.b, "#34B434"));
            if (this.b) {
                this.ay.setTextSize(1, 16.0f);
            }
            com.xunmeng.pinduoduo.aop_defensor.l.T(this.ax, 0);
            if (dVar.f != null) {
                IEventTrack.Builder with = ITracker.event().with(this.o);
                for (String str2 : dVar.f.keySet()) {
                    String str3 = null;
                    if (!TextUtils.isEmpty(str2)) {
                        str3 = (String) com.xunmeng.pinduoduo.aop_defensor.l.h(dVar.f, str2);
                        if (!TextUtils.isEmpty(str3)) {
                            with.append(str2, str3);
                        }
                    }
                    Logger.logE(com.pushsdk.a.d, "\u0005\u00074iY\u0005\u0007%s\u0005\u0007%s", "0", str2, str3);
                }
                if (com.xunmeng.pinduoduo.aop_defensor.l.M(with.getEventMap()) > 0) {
                    with.impr().track();
                    return;
                }
                return;
            }
            ITracker.event().with(this.o).pageElSn(1966368).impr().track();
            return;
        }
        if (dVar != null) {
            str = dVar.b;
        }
        Logger.logI("OrderHolder", "expressStripe visible:" + this.ax.getVisibility() + ", expressHint:" + dVar + ", message:" + str, "0");
    }

    private SpannableStringBuilder bG(String str, String str2) {
        int i = 0;
        com.android.efix.e c = com.android.efix.d.c(new Object[]{str, str2}, this, f18683a, false, 10423);
        if (c.f1422a) {
            return (SpannableStringBuilder) c.b;
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        if (str != null) {
            int m = com.xunmeng.pinduoduo.aop_defensor.l.m(str);
            while (true) {
                if (i >= m) {
                    break;
                }
                int indexOf = str.indexOf("#{", i);
                if (indexOf == -1) {
                    spannableStringBuilder.append((CharSequence) com.xunmeng.pinduoduo.aop_defensor.i.a(str, i));
                    break;
                }
                spannableStringBuilder.append((CharSequence) com.xunmeng.pinduoduo.aop_defensor.i.b(str, i, indexOf));
                int i2 = indexOf + 2;
                int indexOf2 = str.indexOf("}", i2);
                String b = com.xunmeng.pinduoduo.aop_defensor.i.b(str, i2, indexOf2);
                Logger.logI("OrderHolder", "color string: " + b, "0");
                i = indexOf2 + 1;
                int length = spannableStringBuilder.length();
                spannableStringBuilder.append((CharSequence) b);
                spannableStringBuilder.setSpan(new ForegroundColorSpan(com.xunmeng.pinduoduo.aop_defensor.h.a(str2)), length, com.xunmeng.pinduoduo.aop_defensor.l.m(b) + length, 33);
            }
        }
        return spannableStringBuilder;
    }

    private void bH(OrderItem orderItem) {
        int i;
        String str;
        OrderItem.o oVar;
        if (com.android.efix.d.c(new Object[]{orderItem}, this, f18683a, false, 10424).f1422a) {
            return;
        }
        View view = this.aw;
        if (view != null) {
            com.xunmeng.pinduoduo.aop_defensor.l.T(view, 8);
        }
        OrderItem.e eVar = orderItem.J;
        if (eVar != null && eVar.f18730a != null && com.xunmeng.pinduoduo.aop_defensor.l.R("exchange_resend_express_info", eVar.f18730a.type) && !TextUtils.isEmpty(eVar.f18730a.message)) {
            return;
        }
        if (orderItem.L != null) {
            i = orderItem.L.g;
        } else {
            i = 0;
        }
        if (orderItem.L != null) {
            str = orderItem.L.c;
        } else {
            str = com.pushsdk.a.d;
        }
        if (orderItem.L != null) {
            oVar = orderItem.L.h;
        } else {
            oVar = null;
        }
        StringBuilder sb = new StringBuilder();
        sb.append("setQuickComment expressHint:");
        sb.append(orderItem.L);
        sb.append(", styleType:");
        sb.append(i);
        sb.append(", url:");
        sb.append(str);
        sb.append(", richContext.content.Size:");
        Object obj = "null";
        if (oVar != null && oVar.b != null) {
            obj = Integer.valueOf(com.xunmeng.pinduoduo.aop_defensor.l.u(oVar.b));
        }
        sb.append(obj);
        Logger.logI("OrderHolder", sb.toString(), "0");
        if (orderItem.L != null && orderItem.L.g == 1 && !TextUtils.isEmpty(str) && oVar != null) {
            bI(orderItem);
            View view2 = this.aw;
            if (view2 != null) {
                com.xunmeng.pinduoduo.aop_defensor.l.T(view2, 0);
            }
        }
    }

    private void bJ(View view) {
        Context G;
        if (com.android.efix.d.c(new Object[]{view}, this, f18683a, false, 10427).f1422a || (G = G()) == null) {
            return;
        }
        Drawable drawable = ContextCompat.getDrawable(G, R.drawable.pdd_res_0x7f070352);
        int[][] iArr = {new int[]{16842919}, new int[0]};
        ColorStateList colorStateList = new ColorStateList(iArr, new int[]{-1315861, -723724});
        StateListDrawable stateListDrawable = new StateListDrawable();
        stateListDrawable.addState(iArr[0], drawable);
        stateListDrawable.addState(iArr[1], drawable);
        Drawable.ConstantState constantState = stateListDrawable.getConstantState();
        Drawable drawable2 = stateListDrawable;
        if (constantState != null) {
            drawable2 = constantState.newDrawable();
        }
        Drawable mutate = android.support.v4.graphics.drawable.a.o(drawable2).mutate();
        android.support.v4.graphics.drawable.a.g(mutate, colorStateList);
        ((ImageView) view).setImageDrawable(mutate);
    }

    private void bK() {
        String str;
        if (com.android.efix.d.c(new Object[0], this, f18683a, false, 10430).f1422a) {
            return;
        }
        if (this.au == null) {
            com.xunmeng.pinduoduo.order.view.c cVar = new com.xunmeng.pinduoduo.order.view.c(G());
            com.xunmeng.pinduoduo.router.h.a.c("com.xunmeng.pinduoduo.order.view.OrderCancelReasonWindow");
            this.au = cVar;
        }
        this.au.c(com.xunmeng.pinduoduo.order.utils.a.aj());
        this.au.b = new c.a() { // from class: com.xunmeng.pinduoduo.order.c.g.15

            /* renamed from: a  reason: collision with root package name */
            public static com.android.efix.a f18689a;

            @Override // com.xunmeng.pinduoduo.order.view.c.a
            public void c(com.xunmeng.pinduoduo.order.view.c cVar2, final ReasonEntity reasonEntity) {
                if (com.android.efix.d.c(new Object[]{cVar2, reasonEntity}, this, f18689a, false, 10212).f1422a || cVar2 == null) {
                    return;
                }
                if (reasonEntity != null && reasonEntity.isSelected()) {
                    Logger.logD("OrderHolder", "order list:: cancel order reason is " + reasonEntity.getReason(), "0");
                    if (g.this.k != null && g.this.m != null) {
                        String type = reasonEntity.getType();
                        if ((g.this.k.v == null || g.this.k.v.f18753a < 3) && g.this.l != null && g.this.l.i != 24 && g.this.l.i != 1 && g.this.l.i != 3 && g.this.l.i != 7 && g.this.k.i != 25 && (com.xunmeng.pinduoduo.aop_defensor.l.R("password_forgotten_or_insufficient_account_balance", type) || com.xunmeng.pinduoduo.aop_defensor.l.R("error_payment", type))) {
                            AlertDialogHelper.build(g.this.G()).title(ImString.get(R.string.app_order_dialog_title_reason_pay)).showCloseBtn(true).setOnCloseBtnClickListener(new View.OnClickListener() { // from class: com.xunmeng.pinduoduo.order.c.g.15.4
                                @Override // android.view.View.OnClickListener
                                public void onClick(View view) {
                                }
                            }).cancel(ImString.get(R.string.app_order_dialog_confirm_reason_pay)).onCancel(new View.OnClickListener() { // from class: com.xunmeng.pinduoduo.order.c.g.15.3

                                /* renamed from: a  reason: collision with root package name */
                                public static com.android.efix.a f18692a;

                                @Override // android.view.View.OnClickListener
                                public void onClick(View view) {
                                    if (com.android.efix.d.c(new Object[]{view}, this, f18692a, false, 10205).f1422a) {
                                        return;
                                    }
                                    g.this.F(reasonEntity);
                                    EventTrackSafetyUtils.with(g.this.o).pageElSn(55122).append("order_sn", g.this.k.d).click().track();
                                }
                            }).confirm(ImString.get(R.string.app_order_dialog_cancel_reason_pay)).onConfirm(new View.OnClickListener() { // from class: com.xunmeng.pinduoduo.order.c.g.15.2

                                /* renamed from: a  reason: collision with root package name */
                                public static com.android.efix.a f18691a;

                                @Override // android.view.View.OnClickListener
                                public void onClick(View view) {
                                    if (!com.android.efix.d.c(new Object[]{view}, this, f18691a, false, 10211).f1422a && g.this.k != null) {
                                        RouterService.getInstance().go(g.this.itemView.getContext(), com.xunmeng.pinduoduo.order.utils.a.P(g.this.k.d), null);
                                        EventTrackSafetyUtils.with(g.this.o).pageElSn(55123).append("order_sn", g.this.k.d).click().track();
                                    }
                                }
                            }).onShow(new DialogInterface.OnShowListener() { // from class: com.xunmeng.pinduoduo.order.c.g.15.1

                                /* renamed from: a  reason: collision with root package name */
                                public static com.android.efix.a f18690a;

                                @Override // android.content.DialogInterface.OnShowListener
                                public void onShow(DialogInterface dialogInterface) {
                                    if (!com.android.efix.d.c(new Object[]{dialogInterface}, this, f18690a, false, 10199).f1422a && g.this.k != null) {
                                        EventTrackSafetyUtils.with(g.this.o).pageElSn(55124).append("order_sn", g.this.k.d).impr().track();
                                    }
                                }
                            }).show();
                        } else if (com.xunmeng.pinduoduo.aop_defensor.l.R("error_address", type) && g.E(g.this.p)) {
                            AlertDialogHelper.build(g.this.itemView.getContext()).title(ImString.get(R.string.app_order_list_cancel_for_address)).showCloseBtn(true).setOnCloseBtnClickListener(new View.OnClickListener() { // from class: com.xunmeng.pinduoduo.order.c.g.15.8
                                @Override // android.view.View.OnClickListener
                                public void onClick(View view) {
                                }
                            }).confirm(ImString.get(R.string.app_order_list_cancel_for_address_confirm)).onConfirm(new View.OnClickListener() { // from class: com.xunmeng.pinduoduo.order.c.g.15.7

                                /* renamed from: a  reason: collision with root package name */
                                public static com.android.efix.a f18696a;

                                @Override // android.view.View.OnClickListener
                                public void onClick(View view) {
                                    if (!com.android.efix.d.c(new Object[]{view}, this, f18696a, false, 10214).f1422a && g.this.k != null && !TextUtils.isEmpty(g.this.k.d)) {
                                        Map<String, String> pageMap = NewEventTrackerUtils.getPageMap(99226);
                                        com.xunmeng.pinduoduo.aop_defensor.l.I(pageMap, "order_sn", g.this.k.d);
                                        EventTrackSafetyUtils.trackEvent(g.this.itemView.getContext(), EventWrapper.wrap(EventStat.Op.CLICK), pageMap);
                                        ae.a(view.getContext(), g.this.k.d, g.this.j, pageMap);
                                    }
                                }
                            }).cancel(ImString.get(R.string.app_order_list_cancel_for_address_cancel)).onCancel(new View.OnClickListener() { // from class: com.xunmeng.pinduoduo.order.c.g.15.6

                                /* renamed from: a  reason: collision with root package name */
                                public static com.android.efix.a f18695a;

                                @Override // android.view.View.OnClickListener
                                public void onClick(View view) {
                                    if (com.android.efix.d.c(new Object[]{view}, this, f18695a, false, 10206).f1422a) {
                                        return;
                                    }
                                    g.this.F(reasonEntity);
                                    Map<String, String> pageMap = NewEventTrackerUtils.getPageMap(99227);
                                    com.xunmeng.pinduoduo.aop_defensor.l.I(pageMap, "order_sn", g.this.k.d);
                                    EventTrackSafetyUtils.trackEvent(g.this.itemView.getContext(), EventWrapper.wrap(EventStat.Op.CLICK), pageMap);
                                }
                            }).onShow(new DialogInterface.OnShowListener() { // from class: com.xunmeng.pinduoduo.order.c.g.15.5

                                /* renamed from: a  reason: collision with root package name */
                                public static com.android.efix.a f18694a;

                                @Override // android.content.DialogInterface.OnShowListener
                                public void onShow(DialogInterface dialogInterface) {
                                    if (com.android.efix.d.c(new Object[]{dialogInterface}, this, f18694a, false, 10203).f1422a) {
                                        return;
                                    }
                                    Map<String, String> pageMap = NewEventTrackerUtils.getPageMap(99228);
                                    if (g.this.k != null) {
                                        com.xunmeng.pinduoduo.aop_defensor.l.I(pageMap, "order_sn", g.this.k.d);
                                    }
                                    EventTrackSafetyUtils.trackEvent(g.this.itemView.getContext(), EventWrapper.wrap(EventStat.Op.IMPR), pageMap);
                                }
                            }).show();
                        } else {
                            g.this.F(reasonEntity);
                        }
                        cVar2.dismiss();
                        return;
                    }
                    return;
                }
                ab.a(g.this.G(), ImString.get(R.string.app_order_list_reason_toast));
            }
        };
        this.au.show();
        EventTrackSafetyUtils.Builder pageElSn = NewEventTrackerUtils.with(this.itemView.getContext()).pageElSn(99672);
        OrderItem orderItem = this.k;
        String str2 = "0";
        String str3 = com.pushsdk.a.d;
        if (orderItem == null || orderItem.v == null) {
            str = "0";
        } else {
            str = this.k.v.f18753a + com.pushsdk.a.d;
        }
        EventTrackSafetyUtils.Builder append = pageElSn.append("group_count", str);
        OrderItem orderItem2 = this.k;
        if (orderItem2 != null && orderItem2.v != null) {
            str2 = this.k.v.b + com.pushsdk.a.d;
        }
        EventTrackSafetyUtils.Builder append2 = append.append("group_status", str2);
        OrderItem orderItem3 = this.k;
        if (orderItem3 != null) {
            str3 = orderItem3.d;
        }
        append2.append("order_sn", str3).click().track();
    }

    private TextView bL(int i) {
        LinearLayout.LayoutParams layoutParams;
        com.android.efix.e c = com.android.efix.d.c(new Object[]{new Integer(i)}, this, f18683a, false, 10433);
        if (c.f1422a) {
            return (TextView) c.b;
        }
        if (i + 1 >= this.e.getChildCount()) {
            FlexibleTextView flexibleTextView = (FlexibleTextView) this.aL.inflate(R.layout.pdd_res_0x7f0c03b2, (ViewGroup) this.e, false);
            this.e.addView(flexibleTextView, 1);
            if (this.b && (layoutParams = (LinearLayout.LayoutParams) flexibleTextView.getLayoutParams()) != null) {
                layoutParams.height = ScreenUtil.dip2px(34.0f);
                layoutParams.setMargins(0, 0, ScreenUtil.dip2px(8.0f), 0);
                flexibleTextView.setLayoutParams(layoutParams);
                flexibleTextView.setTextSize(1, 18.0f);
                flexibleTextView.setMinWidth(ScreenUtil.dip2px(80.0f));
                return flexibleTextView;
            }
            return flexibleTextView;
        }
        SizeChangeLinearLayout sizeChangeLinearLayout = this.e;
        return (FlexibleTextView) sizeChangeLinearLayout.getChildAt((sizeChangeLinearLayout.getChildCount() - i) - 1);
    }

    private void bM() {
        OrderItem orderItem;
        if (com.android.efix.d.c(new Object[0], this, f18683a, false, 10434).f1422a) {
            return;
        }
        this.aI.clear();
        this.aJ.clear();
        int childCount = this.e.getChildCount();
        if (childCount == 0) {
            return;
        }
        float f = 0.0f;
        int i = childCount - 1;
        int i2 = 0;
        boolean z = false;
        for (int i3 = i; i3 >= 0; i3--) {
            TextView textView = (TextView) this.e.getChildAt(i3);
            if (textView.getVisibility() == 0) {
                if (this.b && textView.getText() != null && com.xunmeng.pinduoduo.aop_defensor.l.t(textView.getText()) >= 4) {
                    textView.setPadding(4, 0, 4, 0);
                }
                i2++;
                if (this.b && !z) {
                    f += Math.max(textView.getPaint().measureText(textView.getText().toString()) + textView.getPaddingLeft() + textView.getPaddingRight() + ScreenUtil.dip2px(8.0f), ScreenUtil.dip2px(72.0f));
                    if (i2 == 3 && f >= ((ScreenUtil.getDisplayWidth(G()) - ScreenUtil.dip2px(52.0f)) - ScreenUtil.dip2px(10.0f)) + ScreenUtil.dip2px(16.0f)) {
                        this.c = 2;
                        this.K = 3;
                        z = true;
                    }
                }
            }
        }
        OrderItem.l lVar = null;
        if (i2 >= this.K) {
            int i4 = 0;
            while (i >= 1) {
                TextView textView2 = (TextView) this.e.getChildAt(i);
                if (textView2.getVisibility() == 0) {
                    i4++;
                }
                if (i4 > this.c && textView2.getVisibility() == 0) {
                    s sVar = new s();
                    sVar.f18783a = (childCount - i) - 1;
                    sVar.b = com.xunmeng.pinduoduo.aop_defensor.l.l(textView2.getText().toString());
                    sVar.c = textView2.isClickable();
                    if (sVar.f18783a > -1 && (orderItem = this.k) != null && orderItem.D != null && sVar.f18783a < com.xunmeng.pinduoduo.aop_defensor.l.u(this.k.D)) {
                        OrderItem.l lVar2 = (OrderItem.l) com.xunmeng.pinduoduo.aop_defensor.l.y(this.k.D, sVar.f18783a);
                        sVar.d = lVar2.h;
                        sVar.e = lVar2.i;
                    }
                    this.aI.add(sVar);
                    this.aJ.add(sVar.b);
                    textView2.setVisibility(8);
                }
                i--;
            }
            this.ah.setVisibility(0);
            if (this.b) {
                this.ah.setTextSize(1, 18.0f);
            }
            OrderItem orderItem2 = this.k;
            if (orderItem2 != null && orderItem2.D != null) {
                int i5 = this.c;
                while (true) {
                    if (i5 >= com.xunmeng.pinduoduo.aop_defensor.l.u(this.k.D)) {
                        break;
                    }
                    OrderItem.l lVar3 = (OrderItem.l) com.xunmeng.pinduoduo.aop_defensor.l.y(this.k.D, i5);
                    if (!TextUtils.isEmpty(lVar3.h)) {
                        lVar = lVar3;
                        break;
                    }
                    i5++;
                }
            }
            bC(lVar, this.ah);
            return;
        }
        bC(null, this.ah);
    }

    private void bN() {
        boolean z;
        int i;
        OrderItem orderItem;
        int i2 = 0;
        if (com.android.efix.d.c(new Object[0], this, f18683a, false, 10435).f1422a) {
            return;
        }
        this.aI.clear();
        this.aJ.clear();
        int childCount = this.e.getChildCount();
        if (childCount == 0) {
            return;
        }
        float displayWidth = ScreenUtil.getDisplayWidth(G()) - ScreenUtil.dip2px(10.0f);
        float dip2px = ScreenUtil.dip2px(16.0f);
        float dip2px2 = ScreenUtil.dip2px(59.0f);
        int i3 = childCount - 1;
        int i4 = i3;
        int i5 = 0;
        while (true) {
            if (i4 >= 0) {
                TextView textView = (TextView) this.e.getChildAt(i4);
                if (textView.getVisibility() == 0) {
                    i5++;
                    float measureText = textView.getPaint().measureText(textView.getText().toString()) + textView.getPaddingLeft() + textView.getPaddingRight() + ScreenUtil.dip2px(8.0f);
                    dip2px += Math.max(measureText, ScreenUtil.dip2px(72.0f));
                    if (dip2px > displayWidth) {
                        if (i4 < i3 && (dip2px - measureText) + dip2px2 > displayWidth) {
                            i5--;
                        }
                        i5--;
                        z = true;
                    }
                }
                i4--;
            } else {
                z = false;
                break;
            }
        }
        OrderItem orderItem2 = this.k;
        if (orderItem2 != null && orderItem2.D != null && com.xunmeng.pinduoduo.aop_defensor.l.u(this.k.D) >= 5) {
            z = true;
        }
        OrderItem.l lVar = null;
        if (z) {
            int min = Math.min(i5, 3);
            int i6 = 0;
            while (i3 >= 1) {
                TextView textView2 = (TextView) this.e.getChildAt(i3);
                if (textView2.getVisibility() == 0) {
                    i6++;
                }
                if (min < i6 && textView2.getVisibility() == 0) {
                    s sVar = new s();
                    sVar.f18783a = (childCount - i3) - 1;
                    sVar.b = com.xunmeng.pinduoduo.aop_defensor.l.l(textView2.getText().toString());
                    sVar.c = textView2.isClickable();
                    if (sVar.f18783a > -1 && (orderItem = this.k) != null && orderItem.D != null && sVar.f18783a < com.xunmeng.pinduoduo.aop_defensor.l.u(this.k.D)) {
                        OrderItem.l lVar2 = (OrderItem.l) com.xunmeng.pinduoduo.aop_defensor.l.y(this.k.D, sVar.f18783a);
                        sVar.d = lVar2.h;
                        sVar.e = lVar2.i;
                    }
                    this.aI.add(sVar);
                    this.aJ.add(sVar.b);
                    textView2.setVisibility(8);
                }
                i3--;
            }
            this.ah.setVisibility(0);
            this.c = min;
            if (this.b) {
                this.ah.setTextSize(1, 18.0f);
            }
            OrderItem orderItem3 = this.k;
            if (orderItem3 != null && orderItem3.D != null && (i = this.c) >= 0) {
                while (true) {
                    if (i >= com.xunmeng.pinduoduo.aop_defensor.l.u(this.k.D)) {
                        break;
                    }
                    OrderItem.l lVar3 = (OrderItem.l) com.xunmeng.pinduoduo.aop_defensor.l.y(this.k.D, i);
                    if (!TextUtils.isEmpty(lVar3.h)) {
                        lVar = lVar3;
                        break;
                    }
                    i++;
                }
            }
            bC(lVar, this.ah);
            return;
        }
        OrderItem orderItem4 = this.k;
        if (orderItem4 != null && orderItem4.D != null) {
            i2 = com.xunmeng.pinduoduo.aop_defensor.l.u(this.k.D);
        }
        this.c = i2;
        bC(null, this.ah);
    }

    private boolean bO() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, f18683a, false, 10436);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        for (int i = 0; i < this.e.getChildCount(); i++) {
            TextView textView = (TextView) this.e.getChildAt(i);
            if (textView != null && textView.getVisibility() == 0) {
                return true;
            }
        }
        return false;
    }

    private void bP() {
        if (com.android.efix.d.c(new Object[0], this, f18683a, false, 10437).f1422a) {
            return;
        }
        this.ah.setVisibility(8);
        this.e.setVisibility(8);
        com.xunmeng.pinduoduo.aop_defensor.l.T(this.at, 8);
    }

    private void bQ(JSONObject jSONObject) {
        String str;
        if (com.android.efix.d.c(new Object[]{jSONObject}, this, f18683a, false, 10438).f1422a) {
            return;
        }
        final JSONObject optJSONObject = jSONObject.optJSONObject("leftButton");
        final JSONObject optJSONObject2 = jSONObject.optJSONObject("rightButton");
        AlertDialogHelper.Builder cancelable = AlertDialogHelper.build(G()).title(com.xunmeng.pinduoduo.order.utils.a.at(jSONObject, "title")).showCloseBtn(true).setOnCloseBtnClickListener(new View.OnClickListener() { // from class: com.xunmeng.pinduoduo.order.c.g.18
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
            }
        }).content(com.xunmeng.pinduoduo.order.utils.a.at(jSONObject, "prompt")).cancelable(false);
        String str2 = com.pushsdk.a.d;
        if (optJSONObject != null) {
            str = com.xunmeng.pinduoduo.order.utils.a.at(optJSONObject, "buttonPrompt");
        } else {
            str = com.pushsdk.a.d;
        }
        AlertDialogHelper.Builder onCancel = cancelable.cancel(str).onCancel(new View.OnClickListener() { // from class: com.xunmeng.pinduoduo.order.c.g.17

            /* renamed from: a  reason: collision with root package name */
            public static com.android.efix.a f18699a;

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                String str3;
                ForwardProps url2ForwardProps;
                int i = 0;
                if (com.android.efix.d.c(new Object[]{view}, this, f18699a, false, 10216).f1422a) {
                    return;
                }
                JSONObject jSONObject2 = optJSONObject;
                if (jSONObject2 != null) {
                    str3 = com.xunmeng.pinduoduo.order.utils.a.at(jSONObject2, BaseFragment.EXTRA_KEY_PUSH_URL);
                } else {
                    str3 = com.pushsdk.a.d;
                }
                JSONObject jSONObject3 = null;
                if (!TextUtils.isEmpty(str3) && (url2ForwardProps = RouterService.getInstance().url2ForwardProps(str3)) != null) {
                    g.this.m.q(optJSONObject);
                    com.xunmeng.pinduoduo.router.e.a(g.this.G(), g.this.y(url2ForwardProps), null);
                }
                try {
                    JSONObject jSONObject4 = optJSONObject;
                    if (jSONObject4 != null) {
                        jSONObject3 = com.xunmeng.pinduoduo.aop_defensor.k.a(jSONObject4.optString("metricInfo"));
                    }
                    if (jSONObject3 != null) {
                        i = com.xunmeng.pinduoduo.aop_defensor.h.c(jSONObject3.optString("page_el_sn"));
                    }
                    EventTrackSafetyUtils.with(g.this.G()).pageElSn(i).click().track();
                } catch (JSONException e) {
                    ThrowableExtension.printStackTrace(e);
                }
            }
        });
        if (optJSONObject2 != null) {
            str2 = com.xunmeng.pinduoduo.order.utils.a.at(optJSONObject2, "buttonPrompt");
        }
        onCancel.confirm(str2).onConfirm(new View.OnClickListener() { // from class: com.xunmeng.pinduoduo.order.c.g.16

            /* renamed from: a  reason: collision with root package name */
            public static com.android.efix.a f18698a;

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                if (!com.android.efix.d.c(new Object[]{view}, this, f18698a, false, 10209).f1422a && g.this.k != null && optJSONObject2 != null) {
                    g.this.m.r(g.this.k, optJSONObject2);
                }
            }
        }).show();
    }

    private void bR(final OrderItem.l lVar) {
        String str;
        if (com.android.efix.d.c(new Object[]{lVar}, this, f18683a, false, 10440).f1422a) {
            return;
        }
        this.q = 0;
        ImageView imageView = (ImageView) this.g.findViewById(R.id.pdd_res_0x7f091cb5);
        TextView textView = (TextView) this.g.findViewById(R.id.pdd_res_0x7f091cb4);
        View findViewById = this.g.findViewById(R.id.pdd_res_0x7f091cb3);
        com.xunmeng.pinduoduo.aop_defensor.l.T(this.g, 0);
        com.xunmeng.pinduoduo.aop_defensor.l.T(this.h, 0);
        final HashMap hashMap = new HashMap();
        OrderItem.g gVar = lVar.j;
        if (gVar != null && gVar.d != null) {
            try {
                JSONObject jSONObject = new JSONObject(gVar.d);
                Iterator<String> keys = jSONObject.keys();
                while (keys.hasNext()) {
                    String next = keys.next();
                    hashMap.put(next, jSONObject.optString(next));
                }
            } catch (Exception e) {
                Logger.e("OrderHolder", e);
            }
        }
        if (gVar != null) {
            OrderItem.i iVar = gVar.c;
            H(false);
            if (!TextUtils.isEmpty(gVar.f18732a) && com.xunmeng.pinduoduo.aop_defensor.l.R(String.valueOf(13), gVar.f18732a)) {
                H(true);
            }
            if (iVar != null) {
                LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) imageView.getLayoutParams();
                layoutParams.height = ScreenUtil.dip2px(iVar.f18734a);
                layoutParams.width = ScreenUtil.dip2px(iVar.b);
                String str2 = iVar.c;
                if (!TextUtils.isEmpty(str2)) {
                    GlideUtils.with(G()).load(str2).into(imageView);
                }
                imageView.setLayoutParams(layoutParams);
                com.xunmeng.pinduoduo.aop_defensor.l.U(imageView, 0);
                findViewById.setOnClickListener(new View.OnClickListener() { // from class: com.xunmeng.pinduoduo.order.c.g.19

                    /* renamed from: a  reason: collision with root package name */
                    public static com.android.efix.a f18701a;

                    @Override // android.view.View.OnClickListener
                    public void onClick(View view) {
                        if (com.android.efix.d.c(new Object[]{view}, this, f18701a, false, 10219).f1422a) {
                            return;
                        }
                        String str3 = com.pushsdk.a.d;
                        Logger.logI(com.pushsdk.a.d, "\u0005\u00074gm", "0");
                        StringBuilder sb = new StringBuilder();
                        if (g.this.k != null) {
                            str3 = g.this.k.d;
                        }
                        sb.append(str3);
                        sb.append(lVar.b);
                        String sb2 = sb.toString();
                        Set<String> d = com.xunmeng.pinduoduo.order.utils.a.a.d();
                        d.add(sb2);
                        com.xunmeng.pinduoduo.order.utils.a.a.c(d);
                        EventTrackSafetyUtils.with(g.this.G()).append(hashMap).click().track();
                        com.xunmeng.pinduoduo.aop_defensor.l.T(g.this.g, 8);
                        com.xunmeng.pinduoduo.aop_defensor.l.T(g.this.h, 8);
                    }
                });
                this.q = this.q + ScreenUtil.dip2px(iVar.b) + ScreenUtil.dip2px(12.0f);
            } else {
                com.xunmeng.pinduoduo.aop_defensor.l.U(imageView, 8);
            }
            List<OrderItem.h> list = gVar.b;
            if (list != null && com.xunmeng.pinduoduo.aop_defensor.l.u(list) > 0) {
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                for (int i = 0; i < com.xunmeng.pinduoduo.aop_defensor.l.u(list); i++) {
                    int i2 = ((OrderItem.h) com.xunmeng.pinduoduo.aop_defensor.l.y(list, i)).c;
                    int length = spannableStringBuilder.length();
                    spannableStringBuilder.append((CharSequence) ((OrderItem.h) com.xunmeng.pinduoduo.aop_defensor.l.y(list, i)).b);
                    int length2 = spannableStringBuilder.length();
                    spannableStringBuilder.setSpan(new ForegroundColorSpan(r.b(((OrderItem.h) com.xunmeng.pinduoduo.aop_defensor.l.y(list, i)).f18733a, -1)), length, length2, 33);
                    spannableStringBuilder.setSpan(new AbsoluteSizeSpan(i2, true), length, length2, 33);
                    this.q = (int) (this.q + bS(i2, ((OrderItem.h) com.xunmeng.pinduoduo.aop_defensor.l.y(list, i)).b));
                }
                com.xunmeng.pinduoduo.aop_defensor.l.O(textView, spannableStringBuilder);
                this.q += ScreenUtil.dip2px(34.0f);
            }
            EventTrackSafetyUtils.Builder with = NewEventTrackerUtils.with(G());
            OrderItem orderItem = this.k;
            if (orderItem != null) {
                str = orderItem.d;
            } else {
                str = com.pushsdk.a.d;
            }
            with.append("order_sn", str).append(hashMap).impr().track();
        }
    }

    private float bS(int i, String str) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{new Integer(i), str}, this, f18683a, false, 10441);
        if (c.f1422a) {
            return ((Float) c.b).floatValue();
        }
        this.r.setTextSize(1, i);
        float measureText = this.r.getPaint().measureText(str);
        Logger.logI("OrderHolder", "getSpanTextViewWidth: " + measureText, "0");
        return measureText;
    }

    private ImageView bb() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, f18683a, false, 10390);
        if (c.f1422a) {
            return (ImageView) c.b;
        }
        return new AdjustBoundsImageView(G());
    }

    private void bc(OrderItem orderItem) {
        int childCount;
        ImageView imageView;
        if (com.android.efix.d.c(new Object[]{orderItem}, this, f18683a, false, 10391).f1422a) {
            return;
        }
        com.xunmeng.pinduoduo.order.entity.j jVar = orderItem.z;
        if (jVar != null) {
            com.xunmeng.pinduoduo.aop_defensor.l.T(this.S, 0);
            if (!TextUtils.isEmpty(jVar.b) && (imageView = this.L) != null) {
                GlideUtils.with(imageView.getContext()).load(jVar.b).transform(new RoundedCornersTransformation(G(), ScreenUtil.dip2px(2.0f), 0)).placeHolder(R.drawable.pdd_res_0x7f0700d2).error(R.drawable.pdd_res_0x7f0700d2).build().into(this.L);
                this.L.setColorFilter(new PorterDuffColorFilter(167772160, PorterDuff.Mode.SRC_OVER));
            }
            if (!this.b) {
                int childCount2 = this.M.getChildCount();
                for (int i = 0; i < childCount2; i++) {
                    com.xunmeng.pinduoduo.aop_defensor.l.T(this.M.getChildAt(i), 8);
                }
                if (jVar.e != null && com.xunmeng.pinduoduo.aop_defensor.l.u(jVar.e) > 0) {
                    int dip2px = ScreenUtil.dip2px(16.0f);
                    Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(jVar.e);
                    int i2 = 0;
                    while (V.hasNext()) {
                        j.a aVar = (j.a) V.next();
                        if (aVar != null && !TextUtils.isEmpty(aVar.f18762a)) {
                            int i3 = 0 + i2;
                            if (this.M.getChildCount() <= i3) {
                                this.M.addView(bd(), i3);
                            }
                            ImageView imageView2 = (ImageView) this.M.getChildAt(i3);
                            com.xunmeng.pinduoduo.aop_defensor.l.U(imageView2, 0);
                            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) imageView2.getLayoutParams();
                            marginLayoutParams.width = (int) (((dip2px * 1.0f) * aVar.c) / aVar.b);
                            marginLayoutParams.height = dip2px;
                            marginLayoutParams.leftMargin = ScreenUtil.dip2px(6.0f);
                            imageView2.setLayoutParams(marginLayoutParams);
                            GlideUtils.with(this.o).load(aVar.f18762a).build().into(imageView2);
                            i2++;
                        }
                    }
                }
            }
            com.xunmeng.pinduoduo.aop_defensor.l.O(this.N, jVar.c);
            if (this.b) {
                ViewGroup.LayoutParams layoutParams = this.S.getLayoutParams();
                layoutParams.height = ScreenUtil.dip2px(40.0f);
                this.S.setLayoutParams(layoutParams);
                this.N.setTextSize(1, 18.0f);
            }
            TextView textView = this.N;
            textView.setContentDescription(ImString.get(R.string.app_order_order_mall_name_prefix) + jVar.c);
            View view = this.O;
            view.setContentDescription(ImString.get(R.string.app_order_order_mall_name_prefix) + jVar.c);
            if (!TextUtils.isEmpty(jVar.c)) {
                View view2 = this.S;
                view2.measure(View.MeasureSpec.makeMeasureSpec(ScreenUtil.getDisplayWidth(view2.getContext()), 1073741824), View.MeasureSpec.makeMeasureSpec(ScreenUtil.dip2px(36.0f), Integer.MIN_VALUE));
                String str = (String) TextUtils.ellipsize(jVar.c, this.N.getPaint(), this.N.getMeasuredWidth(), TextUtils.TruncateAt.END);
                if (!this.b && !TextUtils.equals(str, jVar.c) && (childCount = this.M.getChildCount()) > 1) {
                    for (int i4 = 1; i4 < childCount; i4++) {
                        com.xunmeng.pinduoduo.aop_defensor.l.T(this.M.getChildAt(i4), 8);
                    }
                    str = jVar.c;
                }
                com.xunmeng.pinduoduo.aop_defensor.l.O(this.N, str);
                this.N.requestLayout();
                if (this.b) {
                    this.N.setTextSize(1, 18.0f);
                }
                TextView textView2 = this.N;
                textView2.setContentDescription(ImString.get(R.string.app_order_order_mall_name_prefix) + str);
                View view3 = this.O;
                view3.setContentDescription(ImString.get(R.string.app_order_order_mall_name_prefix) + str);
                return;
            }
            return;
        }
        com.xunmeng.pinduoduo.aop_defensor.l.T(this.S, 8);
        Logger.logE(com.pushsdk.a.d, "\u0005\u00074gA", "0");
    }

    private View bd() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, f18683a, false, 10392);
        if (c.f1422a) {
            return (View) c.b;
        }
        ImageView imageView = new ImageView(G());
        imageView.setScaleType(ImageView.ScaleType.FIT_XY);
        return imageView;
    }

    private void be() {
        if (com.android.efix.d.c(new Object[0], this, f18683a, false, 10393).f1422a) {
            return;
        }
        OrderItem orderItem = this.k;
        if (orderItem != null && !TextUtils.isEmpty(orderItem.s)) {
            this.d.setCountDownListener(new CountDownListener() { // from class: com.xunmeng.pinduoduo.order.c.g.26

                /* renamed from: a  reason: collision with root package name */
                public static com.android.efix.a f18706a;

                @Override // com.xunmeng.pinduoduo.widget.CountDownListener
                public void onFinish() {
                    if (com.android.efix.d.c(new Object[0], this, f18706a, false, 10240).f1422a) {
                        return;
                    }
                    g.this.x();
                }

                @Override // com.xunmeng.pinduoduo.widget.CountDownListener
                public void onTick(long j, long j2) {
                    if (com.android.efix.d.c(new Object[]{new Long(j), new Long(j2)}, this, f18706a, false, 10243).f1422a) {
                        return;
                    }
                    if (TextUtils.isEmpty(g.this.k.s)) {
                        g.this.d.stop();
                        return;
                    }
                    long j3 = j - j2;
                    g.this.d.setText(com.xunmeng.pinduoduo.order.utils.a.ar(j3, g.this.k.s));
                    CountDownTextView countDownTextView = g.this.d;
                    countDownTextView.setContentDescription(ImString.get(R.string.app_order_order_status_prefix) + com.xunmeng.pinduoduo.order.utils.a.ar(j3, g.this.k.s));
                    if (g.this.b) {
                        g.this.d.setTextSize(1, 18.0f);
                    }
                }
            });
            this.d.start(this.k.t, 1000L);
            return;
        }
        this.d.stop();
        x();
    }

    private void bh(int i, float f, JSONObject jSONObject, float f2, String str, OrderItem orderItem) {
        LinearLayout linearLayout;
        LinearLayout linearLayout2;
        if (com.android.efix.d.c(new Object[]{new Integer(i), new Float(f), jSONObject, new Float(f2), str, orderItem}, this, f18683a, false, 10396).f1422a) {
            return;
        }
        bl(jSONObject);
        if (bo(str, f2, f, i)) {
            if (com.xunmeng.pinduoduo.order.utils.c.I() && i == 3 && (linearLayout2 = this.Z) != null) {
                bi(jSONObject, str, linearLayout2);
                this.Y.setVisibility(8);
            } else {
                com.xunmeng.pinduoduo.aop_defensor.l.O(this.Y, str);
                this.Y.setVisibility(0);
                LinearLayout linearLayout3 = this.Z;
                if (linearLayout3 != null) {
                    linearLayout3.setVisibility(8);
                }
            }
            this.aa.setVisibility(8);
            LinearLayout linearLayout4 = this.ab;
            if (linearLayout4 != null) {
                linearLayout4.setVisibility(8);
                return;
            }
            return;
        }
        com.xunmeng.pinduoduo.aop_defensor.l.O(this.Y, com.pushsdk.a.d);
        this.Y.setVisibility(8);
        LinearLayout linearLayout5 = this.Z;
        if (linearLayout5 != null) {
            linearLayout5.setVisibility(8);
        }
        com.xunmeng.pinduoduo.aop_defensor.l.O(this.aa, str);
        int dip2px = ScreenUtil.dip2px((orderItem.aa() * 22) + 12 + 28);
        if (com.xunmeng.pinduoduo.order.utils.c.I() && i == 3 && (linearLayout = this.ab) != null) {
            bi(jSONObject, str, linearLayout);
            LinearLayout linearLayout6 = this.ab;
            linearLayout6.setPadding(dip2px, linearLayout6.getPaddingTop(), this.ab.getPaddingRight(), this.ab.getPaddingBottom());
            this.aa.setVisibility(8);
            return;
        }
        TextView textView = this.aa;
        textView.setPadding(dip2px, textView.getPaddingTop(), this.aa.getPaddingRight(), this.aa.getPaddingBottom());
        this.aa.setVisibility(0);
        LinearLayout linearLayout7 = this.ab;
        if (linearLayout7 != null) {
            linearLayout7.setVisibility(8);
        }
    }

    private void bi(final JSONObject jSONObject, String str, LinearLayout linearLayout) {
        if (com.android.efix.d.c(new Object[]{jSONObject, str, linearLayout}, this, f18683a, false, 10397).f1422a) {
            return;
        }
        linearLayout.setVisibility(0);
        linearLayout.removeAllViews();
        int m = com.xunmeng.pinduoduo.aop_defensor.l.m(str);
        if (m > 1) {
            bj(com.xunmeng.pinduoduo.aop_defensor.i.b(str, 0, m - 1), linearLayout);
            if (jSONObject != null) {
                String optString = jSONObject.optString("price_picture_url");
                ImageView imageView = new ImageView(G());
                LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(ScreenUtil.dip2px(13.0f), ScreenUtil.dip2px(13.0f));
                layoutParams.leftMargin = ScreenUtil.dip2px(2.0f);
                layoutParams.rightMargin = ScreenUtil.dip2px(2.0f);
                imageView.setLayoutParams(layoutParams);
                GlideUtils.with(this.itemView.getContext()).load(optString).into(imageView);
                imageView.setOnClickListener(new View.OnClickListener() { // from class: com.xunmeng.pinduoduo.order.c.g.27

                    /* renamed from: a  reason: collision with root package name */
                    public static com.android.efix.a f18707a;

                    @Override // android.view.View.OnClickListener
                    public void onClick(View view) {
                        if (com.android.efix.d.c(new Object[]{view}, this, f18707a, false, 10231).f1422a) {
                            return;
                        }
                        ac.b(g.this.itemView.getContext(), ac.f(), String.valueOf(jSONObject), "order_list_price_suffix", "OrderHighLayerUtils.ORDER_LIST_PRICE_SUFFIX");
                    }
                });
                linearLayout.addView(imageView);
            }
            bj(")", linearLayout);
        }
    }

    private void bj(String str, LinearLayout linearLayout) {
        if (com.android.efix.d.c(new Object[]{str, linearLayout}, this, f18683a, false, 10398).f1422a) {
            return;
        }
        TextView textView = new TextView(G());
        textView.setTextColor(-15395562);
        com.xunmeng.pinduoduo.aop_defensor.l.O(textView, str);
        textView.setTextSize(1, 13.0f);
        linearLayout.addView(textView);
    }

    private float bk(JSONObject jSONObject) {
        float f;
        View view;
        com.android.efix.e c = com.android.efix.d.c(new Object[]{jSONObject}, this, f18683a, false, 10399);
        if (c.f1422a) {
            return ((Float) c.b).floatValue();
        }
        if (this.T == null || this.U == null) {
            return 0.0f;
        }
        if (!this.b && com.xunmeng.pinduoduo.order.utils.c.k() && jSONObject != null) {
            String optString = jSONObject.optString("unpaid_benefit_icon");
            String optString2 = jSONObject.optString("unpaid_benefit_text");
            if (!TextUtils.isEmpty(optString)) {
                GlideUtils.with(this.itemView.getContext()).load(optString).diskCacheStrategy(DiskCacheStrategy.RESULT).into(this.T);
                f = ScreenUtil.dip2px(18.0f) + 0.0f;
                com.xunmeng.pinduoduo.aop_defensor.l.U(this.T, 0);
            } else {
                com.xunmeng.pinduoduo.aop_defensor.l.U(this.T, 8);
                f = 0.0f;
            }
            if (!TextUtils.isEmpty(optString2)) {
                SpannableStringBuilder bG = bG(optString2, "#E02E24");
                com.xunmeng.pinduoduo.aop_defensor.l.O(this.U, bG);
                this.U.setVisibility(0);
                f += bp(this.U, String.valueOf(bG));
            } else {
                this.U.setVisibility(8);
            }
            if (f > 0.0f && (view = this.P) != null) {
                com.xunmeng.pinduoduo.aop_defensor.l.T(view, 8);
            }
            return f;
        }
        com.xunmeng.pinduoduo.aop_defensor.l.U(this.T, 8);
        this.U.setVisibility(8);
        return 0.0f;
    }

    private void bl(JSONObject jSONObject) {
        if (!com.android.efix.d.c(new Object[]{jSONObject}, this, f18683a, false, 22576).f1422a && !this.af && jSONObject != null) {
            String optString = jSONObject.optString("unpaid_benefit_suffix_text");
            if (!TextUtils.isEmpty(optString)) {
                IconSVGView iconSVGView = this.ad;
                if (iconSVGView != null) {
                    iconSVGView.setVisibility(8);
                }
                TextView textView = this.ae;
                if (textView != null && this.ac != null) {
                    com.xunmeng.pinduoduo.aop_defensor.l.O(textView, bG(optString, "#E02E24"));
                    this.ac.setVisibility(0);
                }
            }
        }
    }

    private void bm(String str) {
        if (!com.android.efix.d.c(new Object[]{str}, this, f18683a, false, 10400).f1422a && this.ac != null && this.ad != null && this.ae != null) {
            if (this.af && !TextUtils.isEmpty(str) && str != null && com.xunmeng.pinduoduo.order.utils.c.c()) {
                com.xunmeng.pinduoduo.aop_defensor.l.O(this.ae, str);
                this.ac.setVisibility(0);
                View view = this.P;
                if (view != null) {
                    com.xunmeng.pinduoduo.aop_defensor.l.T(view, 8);
                    return;
                }
                return;
            }
            this.ac.setVisibility(8);
        }
    }

    private float bn(JSONObject jSONObject) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{jSONObject}, this, f18683a, false, 10401);
        if (c.f1422a) {
            return ((Float) c.b).floatValue();
        }
        FlexibleTextView flexibleTextView = this.V;
        if (flexibleTextView == null) {
            return 0.0f;
        }
        if (jSONObject == null) {
            flexibleTextView.setVisibility(8);
            return 0.0f;
        }
        String optString = jSONObject.optString("briefPrompt");
        if (!com.xunmeng.pinduoduo.aop_defensor.l.R(com.pushsdk.a.d, optString)) {
            Logger.logI("OrderHolder", "briefPrompt: " + optString, "0");
            this.V.setText(optString);
            this.V.setVisibility(0);
            return bp(this.V, optString);
        }
        Logger.logI(com.pushsdk.a.d, "\u0005\u00074gC", "0");
        this.V.setVisibility(8);
        return 0.0f;
    }

    private float bp(TextView textView, String str) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{textView, str}, this, f18683a, false, 10403);
        if (c.f1422a) {
            return ((Float) c.b).floatValue();
        }
        float f = 0.0f;
        if (textView.getVisibility() == 8) {
            return 0.0f;
        }
        ViewGroup.LayoutParams layoutParams = textView.getLayoutParams();
        if (layoutParams instanceof LinearLayout.LayoutParams) {
            LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) layoutParams;
            f = layoutParams2.leftMargin + layoutParams2.rightMargin;
        }
        return f + textView.getPaint().measureText(str);
    }

    private float bq(String str) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{str}, this, f18683a, false, 10404);
        if (c.f1422a) {
            return ((Float) c.b).floatValue();
        }
        float dip2px = ScreenUtil.dip2px(34.0f) + bp(this.W, str);
        if (dip2px >= ScreenUtil.dip2px(134.0f)) {
            return ScreenUtil.dip2px(134.0f);
        }
        return dip2px;
    }

    private void bs() {
        if (com.android.efix.d.c(new Object[0], this, f18683a, false, 10406).f1422a) {
            return;
        }
        com.xunmeng.pinduoduo.aop_defensor.l.U(this.ao, 8);
        com.xunmeng.pinduoduo.aop_defensor.l.U(this.ap, 8);
        com.xunmeng.pinduoduo.aop_defensor.l.U(this.aq, 8);
        com.xunmeng.pinduoduo.aop_defensor.l.U(this.ar, 8);
        com.xunmeng.pinduoduo.aop_defensor.l.U(this.as, 8);
        this.aK.clear();
        this.aK.add(this.as);
        this.aK.add(this.ar);
        this.aK.add(this.aq);
        this.aK.add(this.ap);
        this.aK.add(this.ao);
        this.aj.setVisibility(8);
    }

    private void bt(View view, int i) {
        String str;
        String str2;
        String str3;
        OrderItem orderItem;
        String str4;
        String str5;
        String str6;
        String str7;
        if (com.android.efix.d.c(new Object[]{view, new Integer(i)}, this, f18683a, false, 10408).f1422a) {
            return;
        }
        Logger.logI("OrderHolder", "order click, 订单点击， id: " + i, "0");
        String str8 = com.pushsdk.a.d;
        if (i != R.id.pdd_res_0x7f090efa && i != R.id.pdd_res_0x7f091a12 && i != R.id.pdd_res_0x7f091d20 && i != R.id.pdd_res_0x7f0913e9 && i != R.id.pdd_res_0x7f091d8c) {
            if (i == R.id.pdd_res_0x7f09101c) {
                Logger.logI(com.pushsdk.a.d, "\u0005\u00074hP", "0");
                EventTrackSafetyUtils.Builder pageElSn = NewEventTrackerUtils.with(view.getContext()).pageElSn(98220);
                OrderItem orderItem2 = this.k;
                if (orderItem2 != null) {
                    str4 = orderItem2.d;
                } else {
                    str4 = com.pushsdk.a.d;
                }
                Map<String, String> track = pageElSn.append("order_sn", str4).click().track();
                OrderItem orderItem3 = this.k;
                if (orderItem3 != null && orderItem3.z != null && !TextUtils.isEmpty(this.k.z.d)) {
                    ForwardProps url2ForwardProps = RouterService.getInstance().url2ForwardProps(this.k.z.d);
                    if (url2ForwardProps != null) {
                        com.xunmeng.pinduoduo.router.e.a(G(), y(url2ForwardProps), track);
                        return;
                    }
                    return;
                }
                HashMap hashMap = new HashMap(2);
                OrderItem orderItem4 = this.k;
                if (orderItem4 != null && orderItem4.X != null) {
                    str5 = this.k.X.toString();
                } else {
                    str5 = com.pushsdk.a.d;
                }
                com.xunmeng.pinduoduo.aop_defensor.l.K(hashMap, "orderItem", str5);
                com.xunmeng.core.track.api.b d = ITracker.error().e(com.xunmeng.pinduoduo.basekit.commonutil.b.a("30024")).d(4);
                StringBuilder sb = new StringBuilder();
                sb.append("mallUrl null: ");
                OrderItem orderItem5 = this.k;
                if (orderItem5 != null) {
                    str6 = orderItem5.d;
                } else {
                    str6 = com.pushsdk.a.d;
                }
                sb.append(str6);
                d.f(sb.toString()).g(hashMap).l();
                OrderItem orderItem6 = this.k;
                if (orderItem6 != null && orderItem6.C == 3) {
                    RouterService.getInstance().go(view.getContext(), com.xunmeng.pinduoduo.order.utils.a.K(), track);
                    return;
                }
                Context context = this.itemView.getContext();
                OrderItem orderItem7 = this.k;
                if (orderItem7 != null) {
                    str7 = orderItem7.Z();
                } else {
                    str7 = com.pushsdk.a.d;
                }
                com.xunmeng.pinduoduo.order.entity.l lVar = this.l;
                if (lVar != null) {
                    str8 = lVar.f18765a;
                }
                ae.d(context, str7, str8, 0, track);
                return;
            } else if (i == R.id.pdd_res_0x7f091a0d) {
                Logger.logI(com.pushsdk.a.d, "\u0005\u00074hR", "0");
                I(view);
                return;
            } else if (i == R.id.pdd_res_0x7f091d7c) {
                Logger.logI(com.pushsdk.a.d, "\u0005\u00074io", "0");
                OrderItem orderItem8 = this.k;
                if (orderItem8 != null) {
                    orderItem8.c = true;
                }
                A();
                return;
            } else if ((i == R.id.pdd_res_0x7f090b04 || i == R.id.pdd_res_0x7f090b05 || i == R.id.pdd_res_0x7f091958 || i == R.id.pdd_res_0x7f090b0a) && (orderItem = this.k) != null && orderItem.w != null && this.k.w.g != null) {
                Logger.logI(com.pushsdk.a.d, "\u0005\u00074ip", "0");
                String str9 = this.k.w.g;
                int i2 = this.k.w.f;
                ForwardProps url2ForwardProps2 = RouterService.getInstance().url2ForwardProps(str9);
                if (url2ForwardProps2 != null) {
                    com.xunmeng.pinduoduo.router.e.a(G(), y(url2ForwardProps2), null);
                    NewEventTrackerUtils.with(this.o).pageElSn(5890788).append("live_status", i2).click().track();
                    return;
                }
                return;
            } else {
                return;
            }
        }
        OrderItem orderItem9 = this.k;
        if (orderItem9 != null && !TextUtils.isEmpty(orderItem9.I)) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00074hb", "0");
            String str10 = this.k.I;
            try {
                str10 = Uri.parse(this.k.I).buildUpon().appendQueryParameter("resource_version", com.xunmeng.pinduoduo.arch.vita.k.a().C("com.xunmeng.pinduoduo.remote.transactionNew")).toString();
            } catch (Exception e) {
                Logger.e("OrderHolder", e);
            }
            ForwardProps url2ForwardProps3 = RouterService.getInstance().url2ForwardProps(str10);
            if (url2ForwardProps3 != null) {
                com.xunmeng.pinduoduo.router.e.a(G(), y(url2ForwardProps3), null);
            }
            NewEventTrackerUtils.with(this.o).pageElSn(2187369).append("order_sn", this.k.d).append("pay_status", this.k.h).click().track();
            return;
        }
        OrderItem orderItem10 = this.k;
        if (orderItem10 != null && !TextUtils.isEmpty(orderItem10.d)) {
            ae.a(view.getContext(), this.k.d, this.j, null);
            HashMap hashMap2 = new HashMap(2);
            if (this.k.X == null) {
                str3 = com.pushsdk.a.d;
            } else {
                str3 = this.k.X.toString();
            }
            com.xunmeng.pinduoduo.aop_defensor.l.K(hashMap2, "orderItem", str3);
            com.xunmeng.core.track.api.b d2 = ITracker.error().e(com.xunmeng.pinduoduo.basekit.commonutil.b.a("30024")).d(5);
            StringBuilder sb2 = new StringBuilder();
            sb2.append("orderLinkUrl null: ");
            OrderItem orderItem11 = this.k;
            if (orderItem11 != null) {
                str8 = orderItem11.d;
            }
            sb2.append(str8);
            d2.f(sb2.toString()).g(hashMap2).l();
            return;
        }
        HashMap hashMap3 = new HashMap(2);
        OrderItem orderItem12 = this.k;
        if (orderItem12 == null || orderItem12.X == null) {
            str = com.pushsdk.a.d;
        } else {
            str = this.k.X.toString();
        }
        com.xunmeng.pinduoduo.aop_defensor.l.K(hashMap3, "orderItem", str);
        com.xunmeng.core.track.api.b d3 = ITracker.error().e(com.xunmeng.pinduoduo.basekit.commonutil.b.a("30024")).d(3);
        StringBuilder sb3 = new StringBuilder();
        sb3.append("orderSn null: ");
        com.xunmeng.pinduoduo.order.entity.l lVar2 = this.l;
        sb3.append(lVar2 != null ? lVar2.f18765a : com.pushsdk.a.d);
        d3.f(sb3.toString()).g(hashMap3).l();
        Object[] objArr = new Object[1];
        if (this.k == null) {
            str2 = "orderItem=null";
        } else {
            str2 = this.k.I + this.k.d;
        }
        objArr[0] = str2;
        Logger.logE(com.pushsdk.a.d, "\u0005\u00074hd", "0", objArr);
        ab.a(G(), ImString.get(R.string.app_order_card_dialog_failed));
    }

    private String bu(String str) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{str}, this, f18683a, false, 10410);
        if (c.f1422a) {
            return (String) c.b;
        }
        JSONObject jSONObject = null;
        try {
            OrderItem orderItem = this.k;
            if (orderItem != null) {
                if (orderItem.X == null) {
                    jSONObject = com.xunmeng.pinduoduo.aop_defensor.k.a(JSONFormatUtils.toJson(this.k));
                } else {
                    jSONObject = this.k.X;
                    jSONObject.put("avatars", true);
                }
            }
            if (TextUtils.isEmpty(str)) {
                str = com.pushsdk.a.d;
            }
            JSONObject a2 = com.xunmeng.pinduoduo.aop_defensor.k.a(str);
            Iterator<String> keys = a2.keys();
            while (keys.hasNext()) {
                String next = keys.next();
                if (jSONObject != null) {
                    jSONObject.put(next, a2.opt(next));
                }
            }
        } catch (JSONException e) {
            Logger.e("OrderHolder", e);
        }
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        return jSONObject.toString();
    }

    private void bv() {
        if (com.android.efix.d.c(new Object[0], this, f18683a, false, 10411).f1422a) {
            return;
        }
        AlertDialogHelper.build(this.itemView.getContext()).title(ImString.get(R.string.app_order_unconfirmed_title)).showCloseBtn(true).setOnCloseBtnClickListener(new View.OnClickListener() { // from class: com.xunmeng.pinduoduo.order.c.g.28
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
            }
        }).content(ImString.get(R.string.app_order_unconfirmed_content)).cancelable(false).confirm(ImString.get(R.string.app_order_unconfirmed_cancel_text)).show();
    }

    private void bw() {
        int i;
        if (com.android.efix.d.c(new Object[0], this, f18683a, false, 10412).f1422a || G() == null) {
            return;
        }
        bP();
        if (com.xunmeng.pinduoduo.order.utils.a.e()) {
            bN();
        } else {
            bM();
        }
        boolean bO = bO();
        SizeChangeLinearLayout sizeChangeLinearLayout = this.e;
        if (bO) {
            i = 0;
        } else {
            i = 8;
        }
        sizeChangeLinearLayout.setVisibility(i);
        com.xunmeng.pinduoduo.aop_defensor.l.T(this.at, bO ? 0 : 8);
    }

    private void bx(List<m> list, ViewGroup viewGroup) {
        int u;
        if (com.android.efix.d.c(new Object[]{list, viewGroup}, this, f18683a, false, 10413).f1422a) {
            return;
        }
        if (list == null) {
            u = 0;
        } else {
            u = com.xunmeng.pinduoduo.aop_defensor.l.u(list);
        }
        viewGroup.removeAllViews();
        com.xunmeng.pinduoduo.aop_defensor.l.T(this.i, 8);
        for (int i = 0; i < u; i++) {
            final m mVar = (m) com.xunmeng.pinduoduo.aop_defensor.l.y(list, i);
            if (mVar != null) {
                if (com.xunmeng.pinduoduo.order.utils.c.D() && mVar.f != null && mVar.c != null) {
                    int i2 = mVar.c.c;
                    int i3 = mVar.c.d;
                    if (i2 != 0 && i3 != 0) {
                        if (this.b) {
                            i2 *= 20 / i3;
                            i3 = 20;
                        }
                        FlexibleImageView flexibleImageView = new FlexibleImageView(this.itemView.getContext());
                        GlideUtils.with(this.itemView.getContext()).load(mVar.f).into(flexibleImageView);
                        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(ScreenUtil.dip2px(i2), ScreenUtil.dip2px(i3));
                        flexibleImageView.c(ScreenUtil.dip2px(2.0f));
                        layoutParams.rightMargin = ScreenUtil.dip2px(4.0f);
                        flexibleImageView.setLayoutParams(layoutParams);
                        if (!TextUtils.isEmpty(mVar.e)) {
                            flexibleImageView.setOnClickListener(new View.OnClickListener() { // from class: com.xunmeng.pinduoduo.order.c.g.29

                                /* renamed from: a  reason: collision with root package name */
                                public static com.android.efix.a f18709a;

                                @Override // android.view.View.OnClickListener
                                public void onClick(View view) {
                                    if (com.android.efix.d.c(new Object[]{view}, this, f18709a, false, 10236).f1422a) {
                                        return;
                                    }
                                    Logger.logI(com.pushsdk.a.d, "\u0005\u00074gd", "0");
                                    RouterService.getInstance().go(g.this.G(), mVar.e, null);
                                    com.xunmeng.pinduoduo.aop_defensor.l.T(g.this.i, 8);
                                }
                            });
                        }
                        viewGroup.addView(flexibleImageView);
                    }
                }
                ViewGroup bz = bz();
                viewGroup.addView(bz);
                if (this.b) {
                    ViewGroup.LayoutParams layoutParams2 = viewGroup.getLayoutParams();
                    layoutParams2.width = ScreenUtil.dip2px(190.0f);
                    layoutParams2.height = ScreenUtil.dip2px(20.0f);
                    viewGroup.setLayoutParams(layoutParams2);
                    ViewGroup.LayoutParams layoutParams3 = bz.getLayoutParams();
                    layoutParams3.height = ScreenUtil.dip2px(20.0f);
                    bz.setLayoutParams(layoutParams3);
                }
                TextView textView = (TextView) viewGroup.getChildAt(i).findViewById(R.id.tv_tag);
                if (mVar.f18768a == 2 && !TextUtils.isEmpty(mVar.b)) {
                    bz.setVisibility(0);
                    com.xunmeng.pinduoduo.aop_defensor.l.O(textView, mVar.b);
                    if (this.b) {
                        textView.setTextSize(1, 16.0f);
                    }
                    ITracker.event().with(this.o).pageElSn(2987850).append("tag_type", mVar.b).impr().track();
                    by(bz, textView, mVar);
                    View findViewById = viewGroup.getChildAt(i).findViewById(R.id.pdd_res_0x7f090c31);
                    if (!TextUtils.isEmpty(mVar.e)) {
                        bz.setOnClickListener(new View.OnClickListener() { // from class: com.xunmeng.pinduoduo.order.c.g.2

                            /* renamed from: a  reason: collision with root package name */
                            public static com.android.efix.a f18702a;

                            @Override // android.view.View.OnClickListener
                            public void onClick(View view) {
                                if (com.android.efix.d.c(new Object[]{view}, this, f18702a, false, 10178).f1422a) {
                                    return;
                                }
                                Logger.logI(com.pushsdk.a.d, "\u0005\u00074g5", "0");
                                ITracker.event().with(g.this.o).pageElSn(2987850).append("tag_type", mVar.b).click().track();
                                RouterService.getInstance().go(g.this.G(), mVar.e, null);
                                com.xunmeng.pinduoduo.aop_defensor.l.T(g.this.i, 8);
                            }
                        });
                        com.xunmeng.pinduoduo.aop_defensor.l.T(findViewById, 0);
                        textView.setPadding(textView.getPaddingLeft(), textView.getPaddingTop(), 0, textView.getPaddingBottom());
                    } else {
                        com.xunmeng.pinduoduo.aop_defensor.l.T(findViewById, 8);
                    }
                    if (!TextUtils.isEmpty(mVar.d)) {
                        com.xunmeng.pinduoduo.aop_defensor.l.T(this.i, 0);
                    }
                } else {
                    bz.setVisibility(8);
                }
            }
        }
    }

    private void by(ViewGroup viewGroup, TextView textView, m mVar) {
        if (com.android.efix.d.c(new Object[]{viewGroup, textView, mVar}, this, f18683a, false, 10414).f1422a) {
            return;
        }
        if (mVar.c != null && mVar.c.f18741a != 3) {
            if (mVar.c.f18741a == 1) {
                textView.setTextColor(this.itemView.getResources().getColor(R.color.pdd_res_0x7f060190));
                viewGroup.setBackgroundResource(0);
                textView.setTextSize(1, 13.0f);
                textView.setPadding(ScreenUtil.dip2px(0.0f), ScreenUtil.dip2px(0.5f), ScreenUtil.dip2px(2.0f), 0);
                return;
            } else if (mVar.c.f18741a == 0) {
                textView.setTextColor(this.itemView.getResources().getColor(R.color.pdd_res_0x7f060086));
                if (viewGroup instanceof FlexibleLinearLayout) {
                    com.xunmeng.pinduoduo.amui.flexibleview.a.a render = ((FlexibleLinearLayout) viewGroup).getRender();
                    render.ai(ScreenUtil.dip2px(2.0f));
                    render.T(-13323212);
                    render.V(-1289776313);
                }
                textView.setTextSize(1, 13.0f);
                textView.setPadding(ScreenUtil.dip2px(2.0f), ScreenUtil.dip2px(0.5f), ScreenUtil.dip2px(2.0f), 0);
                return;
            } else if (mVar.c.f18741a == 2) {
                textView.setTextColor(this.itemView.getResources().getColor(R.color.pdd_res_0x7f060086));
                if (viewGroup instanceof FlexibleLinearLayout) {
                    com.xunmeng.pinduoduo.amui.flexibleview.a.a render2 = ((FlexibleLinearLayout) viewGroup).getRender();
                    render2.ai(ScreenUtil.dip2px(2.0f));
                    render2.T(-16744193);
                }
                textView.setTextSize(1, 13.0f);
                textView.setPadding(ScreenUtil.dip2px(2.0f), ScreenUtil.dip2px(0.5f), ScreenUtil.dip2px(2.0f), 0);
                return;
            } else {
                viewGroup.setVisibility(8);
                return;
            }
        }
        textView.setTextColor(-6513508);
        viewGroup.setBackgroundResource(0);
        textView.setTextSize(1, 13.0f);
        textView.setPadding(ScreenUtil.dip2px(0.0f), ScreenUtil.dip2px(0.5f), ScreenUtil.dip2px(2.0f), 0);
    }

    private ViewGroup bz() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, f18683a, false, 10415);
        if (c.f1422a) {
            return (ViewGroup) c.b;
        }
        return (ViewGroup) this.aL.inflate(R.layout.pdd_res_0x7f0c03ad, this.Q, false);
    }

    public void A() {
        List<OrderItem.k> list;
        if (com.android.efix.d.c(new Object[0], this, f18683a, false, 10420).f1422a) {
            return;
        }
        OrderItem orderItem = this.k;
        if (orderItem != null) {
            list = orderItem.b;
        } else {
            list = null;
        }
        aY(list);
    }

    public void F(ReasonEntity reasonEntity) {
        String str;
        if (com.android.efix.d.c(new Object[]{reasonEntity}, this, f18683a, false, 10431).f1422a) {
            return;
        }
        HashMap hashMap = new HashMap();
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "page_section", "cancel_order_reasons");
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "page_element", "reason");
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "page_el_sn", "99866");
        OrderItem orderItem = this.k;
        if (orderItem != null) {
            str = orderItem.d;
        } else {
            str = com.pushsdk.a.d;
        }
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "order_sn", str);
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "reason", reasonEntity.getReason());
        this.m.b(this.k, com.pushsdk.a.d);
        EventTrackSafetyUtils.trackEvent(this.itemView.getContext(), EventStat.Event.ORDER_LIST_CANCEL_REASON, hashMap);
    }

    public Context G() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, f18683a, false, 10432);
        if (c.f1422a) {
            return (Context) c.b;
        }
        OrderFragment orderFragment = this.o;
        if (orderFragment != null) {
            return orderFragment.getContext();
        }
        return this.itemView.getContext();
    }

    public void H(boolean z) {
        int i;
        int i2;
        if (com.android.efix.d.c(new Object[]{new Byte(z ? (byte) 1 : (byte) 0)}, this, f18683a, false, 10442).f1422a) {
            return;
        }
        View view = this.g;
        if (view instanceof FlexibleLinearLayout) {
            com.xunmeng.pinduoduo.amui.flexibleview.a.a render = ((FlexibleLinearLayout) view).getRender();
            if (z) {
                i2 = -223232;
            } else {
                i2 = -872415232;
            }
            render.T(i2);
        }
        View view2 = this.h;
        if (view2 instanceof ImageView) {
            ImageView imageView = (ImageView) view2;
            if (z) {
                i = R.drawable.pdd_res_0x7f070350;
            } else {
                i = R.drawable.pdd_res_0x7f07034f;
            }
            imageView.setImageResource(i);
        }
    }

    public void I(View view) {
        boolean z;
        int b;
        int dip2px;
        if (!com.android.efix.d.c(new Object[]{view}, this, f18683a, false, 10443).f1422a && com.xunmeng.pinduoduo.aop_defensor.l.u(this.aI) > 0) {
            if (com.xunmeng.pinduoduo.order.utils.a.b()) {
                JSONObject jSONObject = new JSONObject();
                try {
                    int[] iArr = new int[2];
                    view.getLocationOnScreen(iArr);
                    int height = view.getHeight();
                    int width = view.getWidth();
                    if ((ScreenUtil.getDisplayHeight() - com.xunmeng.pinduoduo.aop_defensor.l.b(iArr, 1)) - height < (com.xunmeng.pinduoduo.aop_defensor.l.u(this.aI) * ScreenUtil.dip2px(48.0f)) + ScreenUtil.dip2px(16.0f)) {
                        z = true;
                    } else {
                        z = false;
                    }
                    int b2 = com.xunmeng.pinduoduo.aop_defensor.l.b(iArr, 0) + (width / 2);
                    if (com.xunmeng.pinduoduo.order.utils.a.o()) {
                        b2 = view.getLeft() + (width / 2);
                    }
                    if (z) {
                        b = com.xunmeng.pinduoduo.aop_defensor.l.b(iArr, 1);
                        dip2px = ScreenUtil.dip2px(2.0f);
                    } else {
                        b = com.xunmeng.pinduoduo.aop_defensor.l.b(iArr, 1) + height;
                        dip2px = ScreenUtil.dip2px(3.0f);
                    }
                    int i = b - dip2px;
                    jSONObject.put("arrowX", ScreenUtil.px2dip(b2));
                    jSONObject.put("arrowY", ScreenUtil.px2dip(i));
                    jSONObject.put("titles", new JSONArray((Collection) this.aJ));
                    jSONObject.put("arrowDown", z);
                } catch (JSONException e) {
                    Logger.e("OrderHolder", e);
                }
                if (G() != null && (G() instanceof Activity)) {
                    com.xunmeng.pinduoduo.popup.j.w().b(com.xunmeng.pinduoduo.order.utils.a.aC()).c("popover_view").d(jSONObject.toString()).j().s(new com.xunmeng.pinduoduo.popup.highlayer.e() { // from class: com.xunmeng.pinduoduo.order.c.g.21

                        /* renamed from: a  reason: collision with root package name */
                        public static com.android.efix.a f18703a;

                        @Override // com.xunmeng.pinduoduo.popup.highlayer.e
                        public void b(com.xunmeng.pinduoduo.popup.highlayer.a aVar, int i2, String str) {
                            String str2;
                            if (com.android.efix.d.c(new Object[]{aVar, new Integer(i2), str}, this, f18703a, false, 10227).f1422a) {
                                return;
                            }
                            super.b(aVar, i2, str);
                            HashMap hashMap = new HashMap();
                            com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "errorCode", String.valueOf(i2));
                            com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "errorMsg", str);
                            if (g.this.k != null) {
                                str2 = g.this.k.d;
                            } else {
                                str2 = com.pushsdk.a.d;
                            }
                            com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "orderSn", str2);
                            ITracker.error().e(com.xunmeng.pinduoduo.basekit.commonutil.b.a("30024")).d(40001).f("OrderHolder#showMoreWindow_legoViewName:popover_view").g(hashMap).l();
                        }
                    }).r(new com.xunmeng.pinduoduo.popup.highlayer.a.a() { // from class: com.xunmeng.pinduoduo.order.c.g.20
                        public static com.android.efix.a b;

                        @Override // com.xunmeng.pinduoduo.popup.highlayer.a.a
                        public void a(JSONObject jSONObject2) {
                            String str;
                            if (!com.android.efix.d.c(new Object[]{jSONObject2}, this, b, false, 10223).f1422a && jSONObject2.has("clickIndex")) {
                                int optInt = jSONObject2.optInt("clickIndex", 0) + g.this.c;
                                if (g.this.k != null && g.this.k.D != null && com.xunmeng.pinduoduo.aop_defensor.l.u(g.this.k.D) > optInt && optInt >= 0 && !aa.a()) {
                                    g gVar = g.this;
                                    gVar.J((OrderItem.l) com.xunmeng.pinduoduo.aop_defensor.l.y(gVar.k.D, optInt));
                                    return;
                                }
                                String str2 = " index= " + optInt;
                                if (g.this.k != null && g.this.k.D != null) {
                                    str2 = str2 + " button.size= " + com.xunmeng.pinduoduo.aop_defensor.l.u(g.this.k.D);
                                }
                                com.xunmeng.core.track.api.b d = ITracker.error().e(com.xunmeng.pinduoduo.basekit.commonutil.b.a("30024")).d(1);
                                StringBuilder sb = new StringBuilder();
                                if (g.this.k != null) {
                                    str = g.this.k.d;
                                } else {
                                    str = com.pushsdk.a.d;
                                }
                                sb.append(str);
                                sb.append(str2);
                                d.f(sb.toString()).l();
                            }
                        }
                    }).A((Activity) G());
                    return;
                }
                return;
            }
            final com.xunmeng.pinduoduo.order.view.b bVar = new com.xunmeng.pinduoduo.order.view.b(G());
            com.xunmeng.pinduoduo.router.h.a.d("com.xunmeng.pinduoduo.order.view.MoreWindow");
            bVar.a(view, this.aI, new d.a() { // from class: com.xunmeng.pinduoduo.order.c.g.22
                public static com.android.efix.a b;

                @Override // com.xunmeng.pinduoduo.order.a.d.a
                public void a(View view2, int i2) {
                    String str;
                    if (com.android.efix.d.c(new Object[]{view2, new Integer(i2)}, this, b, false, 10224).f1422a) {
                        return;
                    }
                    if (g.this.k != null && g.this.k.D != null && com.xunmeng.pinduoduo.aop_defensor.l.u(g.this.k.D) > i2 && i2 >= 0 && !aa.a()) {
                        g gVar = g.this;
                        gVar.J((OrderItem.l) com.xunmeng.pinduoduo.aop_defensor.l.y(gVar.k.D, i2));
                    } else {
                        String str2 = " index= " + i2;
                        if (g.this.k != null && g.this.k.D != null) {
                            str2 = str2 + " button.size= " + com.xunmeng.pinduoduo.aop_defensor.l.u(g.this.k.D);
                        }
                        com.xunmeng.core.track.api.b d = ITracker.error().e(com.xunmeng.pinduoduo.basekit.commonutil.b.a("30024")).d(1);
                        StringBuilder sb = new StringBuilder();
                        if (g.this.k != null) {
                            str = g.this.k.d;
                        } else {
                            str = com.pushsdk.a.d;
                        }
                        sb.append(str);
                        sb.append(str2);
                        d.f(sb.toString()).l();
                    }
                    bVar.dismiss();
                }
            });
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (com.android.efix.d.c(new Object[]{view}, this, f18683a, false, 10407).f1422a) {
            return;
        }
        bt(view, view.getId());
    }

    @Override // com.xunmeng.pinduoduo.app_base_ui.widget.PDDRecyclerView.IRecycleHolder
    public void onRecycle() {
        ImageView imageView;
        if (!com.android.efix.d.c(new Object[0], this, f18683a, false, 10439).f1422a && (imageView = this.L) != null) {
            GlideUtils.clear(imageView);
            this.L.setImageDrawable(null);
        }
    }

    public void v(OrderFragment orderFragment, List<OrderItem> list, int i, int i2, com.xunmeng.pinduoduo.order.a.b bVar) {
        OrderItem orderItem;
        boolean z;
        boolean z2 = true;
        if (com.android.efix.d.c(new Object[]{orderFragment, list, new Integer(i), new Integer(i2), bVar}, this, f18683a, false, 10383).f1422a || list == null || orderFragment == null || !orderFragment.isAdded() || (orderItem = (OrderItem) com.xunmeng.pinduoduo.aop_defensor.l.y(list, i)) == null) {
            return;
        }
        Logger.logI("OrderHolder", "OrderHolder bindData orderSn: " + orderItem.d + " position: " + i + " orderType: " + i2, "0");
        this.k = orderItem;
        if (orderItem.O != null) {
            if (orderItem.O.f18726a == 3 && com.xunmeng.pinduoduo.order.utils.c.a() && !this.b) {
                z = true;
            } else {
                z = false;
            }
            this.aO = z;
            if (orderItem.O.f18726a != 1) {
                z2 = false;
            }
            this.aP = z2;
        }
        this.j = i2;
        this.m = orderFragment.x();
        this.o = orderFragment;
        this.n = bVar;
        this.e.b();
        bf(orderItem);
        this.l = null;
        this.p = -1;
        if (orderItem.Y()) {
            ViewGroup viewGroup = this.aD;
            if (viewGroup != null) {
                viewGroup.setVisibility(0);
            }
            this.aC.setVisibility(8);
            com.xunmeng.pinduoduo.aop_defensor.l.T(this.i, 8);
            aY(orderItem.b);
        } else {
            List<com.xunmeng.pinduoduo.order.entity.l> list2 = orderItem.x;
            if (list2 != null && com.xunmeng.pinduoduo.aop_defensor.l.u(list2) > 0) {
                this.l = (com.xunmeng.pinduoduo.order.entity.l) com.xunmeng.pinduoduo.aop_defensor.l.y(orderItem.x, 0);
            }
            com.xunmeng.pinduoduo.order.entity.l lVar = this.l;
            if (lVar != null) {
                this.p = lVar.m;
                ViewGroup viewGroup2 = this.aD;
                if (viewGroup2 != null) {
                    viewGroup2.setVisibility(8);
                }
                this.aC.setVisibility(0);
                if (this.b) {
                    ViewGroup.LayoutParams layoutParams = this.aC.getLayoutParams();
                    layoutParams.height = ScreenUtil.dip2px(106.0f);
                    this.aC.setLayoutParams(layoutParams);
                }
                aZ(this.aH, this.l, null);
                bx(orderItem.E, this.Q);
            }
        }
        be();
        bc(orderItem);
        bg();
        bs();
        br(orderItem);
        bA(orderItem);
        bw();
        bE(orderItem);
        bF(orderItem);
        bH(orderItem);
        aW(orderItem);
    }

    public void w(String str) {
        JSONObject jSONObject;
        if (!com.android.efix.d.c(new Object[]{str}, this, f18683a, false, 10386).f1422a && !TextUtils.isEmpty(str)) {
            EventTrackSafetyUtils.Builder with = EventTrackSafetyUtils.with(this.itemView.getContext());
            try {
                jSONObject = com.xunmeng.pinduoduo.aop_defensor.k.a(str);
            } catch (JSONException e) {
                JSONObject jSONObject2 = new JSONObject();
                Logger.e("OrderHolder", e);
                jSONObject = jSONObject2;
            }
            Iterator<String> keys = jSONObject.keys();
            while (keys.hasNext()) {
                String next = keys.next();
                with.append(next, com.xunmeng.pinduoduo.order.utils.a.at(jSONObject, next));
            }
            with.click().track();
        }
    }

    public void x() {
        String str;
        String string;
        String string2;
        if (com.android.efix.d.c(new Object[0], this, f18683a, false, 10394).f1422a) {
            return;
        }
        OrderItem orderItem = this.k;
        String str2 = com.pushsdk.a.d;
        if (orderItem != null) {
            str = orderItem.u;
        } else {
            str = com.pushsdk.a.d;
        }
        if (!TextUtils.isEmpty(str)) {
            string = this.k.u;
        } else {
            string = ImString.getString((int) R.string.app_order_empty_string);
        }
        this.d.setText(string);
        CountDownTextView countDownTextView = this.d;
        StringBuilder sb = new StringBuilder();
        sb.append(ImString.get(R.string.app_order_order_status_prefix));
        OrderItem orderItem2 = this.k;
        if (orderItem2 != null) {
            str2 = orderItem2.u;
        }
        if (!TextUtils.isEmpty(str2)) {
            string2 = this.k.u;
        } else {
            string2 = ImString.getString((int) R.string.app_order_empty_string);
        }
        sb.append(string2);
        countDownTextView.setContentDescription(sb.toString());
        if (this.b) {
            this.d.setTextSize(1, 18.0f);
        }
    }

    public ForwardProps y(ForwardProps forwardProps) {
        int i = 1;
        com.android.efix.e c = com.android.efix.d.c(new Object[]{forwardProps}, this, f18683a, false, 10409);
        if (c.f1422a) {
            return (ForwardProps) c.b;
        }
        String url = forwardProps.getUrl();
        if (com.xunmeng.pinduoduo.aop_defensor.l.R("web", forwardProps.getType()) && !TextUtils.isEmpty(url) && !url.contains("://")) {
            int indexOf = url.indexOf("?");
            i = (!url.startsWith("/") || com.xunmeng.pinduoduo.aop_defensor.l.m(url) <= 1) ? 0 : 0;
            if (indexOf == -1) {
                indexOf = com.xunmeng.pinduoduo.aop_defensor.l.m(url);
            }
            if (this.aM.contains(com.xunmeng.pinduoduo.aop_defensor.i.b(url, i, indexOf))) {
                forwardProps.setProps(bu(forwardProps.getProps()));
            }
        }
        return forwardProps;
    }

    public void z() {
        if (com.android.efix.d.c(new Object[0], this, f18683a, false, 10419).f1422a) {
            return;
        }
        bE(this.k);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: Pdd */
    /* loaded from: classes5.dex */
    public static class a {

        /* renamed from: a  reason: collision with root package name */
        public TextView f18717a;
        public TextView b;
        public ImageView c;
        public TextView d;
        public TextView e;
        public TextView f;
        public ViewGroup g;
        public TextView h;
        public ViewGroup i;

        public a(View view) {
            this.f18717a = (TextView) view.findViewById(R.id.pdd_res_0x7f0918c2);
            this.b = (TextView) view.findViewById(R.id.pdd_res_0x7f0918b7);
            this.c = (ImageView) view.findViewById(R.id.iv_goods_img);
            this.d = (TextView) view.findViewById(R.id.pdd_res_0x7f0918b6);
            this.e = (TextView) view.findViewById(R.id.pdd_res_0x7f0918c5);
            this.f = (TextView) view.findViewById(R.id.pdd_res_0x7f09177f);
            this.g = (ViewGroup) view.findViewById(R.id.pdd_res_0x7f091d8e);
            this.h = (TextView) view.findViewById(R.id.pdd_res_0x7f0918d0);
            this.i = (ViewGroup) view.findViewById(R.id.pdd_res_0x7f091d7d);
        }
    }

    private void aW(OrderItem orderItem) {
        LinearLayout linearLayout;
        if (!com.android.efix.d.c(new Object[]{orderItem}, this, f18683a, false, 10384).f1422a && (linearLayout = this.aS) != null && this.aR != null) {
            linearLayout.removeAllViews();
            String n = com.xunmeng.pinduoduo.order.utils.a.a.n("ORDER_HOLDER_BOTTOM");
            if (com.xunmeng.pinduoduo.order.utils.c.i() && !com.xunmeng.pinduoduo.aop_defensor.l.R(com.pushsdk.a.d, n) && !this.b) {
                try {
                    new JSONObject();
                    if (orderItem.W != null) {
                        String jsonElement = orderItem.W.toString();
                        Logger.logI("OrderHolder", "bottomContent: " + jsonElement, "0");
                        JSONObject jSONObject = new JSONObject(jsonElement);
                        if (!com.xunmeng.pinduoduo.order.utils.c.J()) {
                            this.s.cd();
                            this.t.i(true);
                            this.s.bt(this.t);
                            this.u.setLegoContext(this.s);
                        }
                        Logger.logI("OrderHolder", "template: " + n, "0");
                        if (ac.e(com.xunmeng.pinduoduo.order.utils.a.a.k("ORDER_HOLDER_BOTTOM"), this.aU)) {
                            if (com.xunmeng.pinduoduo.order.utils.c.J() && this.aU.f18758a) {
                                this.u = ac.d(this.itemView.getContext(), "OrderHolder.order_bottom_lego_view");
                            }
                            this.u.j(n);
                            this.aU.f18758a = true;
                        }
                        this.u.m(jSONObject);
                        this.aS.addView(this.u, new LinearLayout.LayoutParams(-1, -2));
                        this.aS.setVisibility(0);
                        this.aR.setVisibility(4);
                        this.u.k(2062, new com.xunmeng.pinduoduo.lego.service.a() { // from class: com.xunmeng.pinduoduo.order.c.g.23
                            public static com.android.efix.a b;

                            @Override // com.xunmeng.pinduoduo.lego.service.a
                            public Object a(List<Object> list, Context context) throws Exception {
                                com.android.efix.e c = com.android.efix.d.c(new Object[]{list, context}, this, b, false, 10225);
                                if (c.f1422a) {
                                    return c.b;
                                }
                                Logger.logI(com.pushsdk.a.d, "\u0005\u00074gh", "0");
                                Object obj = list.get(0);
                                if (obj instanceof JSONObject) {
                                    JSONObject jSONObject2 = (JSONObject) obj;
                                    Logger.logI("OrderHolder", "dataDic: " + jSONObject2, "0");
                                    ac.b(g.this.itemView.getContext(), jSONObject2.optString(BaseFragment.EXTRA_KEY_PUSH_URL), jSONObject2.optString(EditAndPublishJsService.LEGO_REQUEST_NAME_DATA), jSONObject2.optString("name"), "OrderHolder#setBottomLegoView:show high layer error");
                                    return null;
                                }
                                return null;
                            }
                        });
                        Logger.logI(com.pushsdk.a.d, "\u0005\u00074g4", "0");
                        return;
                    }
                    Logger.logI(com.pushsdk.a.d, "\u0005\u00074ft", "0");
                    this.aS.setVisibility(8);
                    return;
                } catch (Exception e) {
                    com.xunmeng.pinduoduo.order.utils.a.a.m("ORDER_HOLDER_BOTTOM");
                    HashMap hashMap = new HashMap();
                    com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "exception", e.toString());
                    z.m(40001, "OrderHolder#setBottomLegoView:Exception", hashMap);
                    Logger.logE("OrderHolder", "setBottomLegoView Exception: " + e, "0");
                    return;
                }
            }
            com.xunmeng.pinduoduo.order.utils.a.a.m("ORDER_HOLDER_BOTTOM");
            this.aS.setVisibility(8);
        }
    }

    private void bA(OrderItem orderItem) {
        int i;
        List<OrderItem.l> list;
        if (com.android.efix.d.c(new Object[]{orderItem}, this, f18683a, false, 10416).f1422a || G() == null) {
            return;
        }
        int i2 = 1;
        while (true) {
            i = 8;
            if (i2 >= this.e.getChildCount()) {
                break;
            }
            com.xunmeng.pinduoduo.aop_defensor.l.T(this.e.getChildAt(i2), 8);
            i2++;
        }
        com.xunmeng.pinduoduo.aop_defensor.l.T(this.g, 8);
        com.xunmeng.pinduoduo.aop_defensor.l.T(this.h, 8);
        if (orderItem != null) {
            list = orderItem.D;
        } else {
            list = null;
        }
        if (list != null) {
            int u = com.xunmeng.pinduoduo.aop_defensor.l.u(list);
            for (int i3 = 0; i3 < u; i3++) {
                final OrderItem.l lVar = (OrderItem.l) com.xunmeng.pinduoduo.aop_defensor.l.y(list, i3);
                if (lVar != null) {
                    final TextView bL = bL(i3);
                    if (lVar.d != null && com.xunmeng.pinduoduo.order.utils.a.av(lVar.f, G()) && !TextUtils.isEmpty(lVar.e)) {
                        if (!this.aO && lVar.j != null) {
                            if (!com.xunmeng.pinduoduo.order.utils.a.a.d().contains(orderItem.d + lVar.b) && i3 < 2 && !this.b) {
                                bR(lVar);
                                this.e.a(new SizeChangeLinearLayout.a() { // from class: com.xunmeng.pinduoduo.order.c.g.3

                                    /* renamed from: a  reason: collision with root package name */
                                    public static com.android.efix.a f18710a;

                                    @Override // com.xunmeng.pinduoduo.order.view.SizeChangeLinearLayout.a
                                    public void d(int i4, int i5) {
                                        if (com.android.efix.d.c(new Object[]{new Integer(i4), new Integer(i5)}, this, f18710a, false, 10188).f1422a) {
                                            return;
                                        }
                                        int width = g.this.e.getWidth() - bL.getRight();
                                        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) g.this.g.getLayoutParams();
                                        int displayWidth = ScreenUtil.getDisplayWidth(g.this.itemView.getContext());
                                        if (com.xunmeng.pinduoduo.order.utils.c.h() && g.this.q + width + ScreenUtil.dip2px(12.0f) > displayWidth) {
                                            int max = Math.max((displayWidth - ScreenUtil.dip2px(12.0f)) - g.this.q, 0);
                                            Logger.logI("OrderHolder", "newRightMargin: " + max, "0");
                                            layoutParams.rightMargin = max;
                                        } else {
                                            layoutParams.rightMargin = width;
                                        }
                                        Logger.logI("OrderHolder", "marginRight: " + width + ", bubbleWidth: " + g.this.q + ", 12dp: " + ScreenUtil.dip2px(12.0f) + ", screenWidth: " + displayWidth, "0");
                                        g.this.g.setLayoutParams(layoutParams);
                                        int width2 = (width + (bL.getWidth() / 2)) - (ScreenUtil.dip2px(12.0f) / 2);
                                        FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) g.this.h.getLayoutParams();
                                        layoutParams2.rightMargin = width2;
                                        g.this.h.setLayoutParams(layoutParams2);
                                    }
                                });
                            }
                        }
                        bB(lVar);
                        bL.setVisibility(0);
                        com.xunmeng.pinduoduo.aop_defensor.l.O(bL, lVar.e);
                        bC(lVar, bL);
                        if (lVar.d.f18741a == 0) {
                            bL.setTextColor(ap.a(G(), R.color.pdd_res_0x7f06018f, R.color.pdd_res_0x7f06018d, R.color.pdd_res_0x7f060086, R.color.pdd_res_0x7f06018c));
                            if (bL instanceof FlexibleTextView) {
                                com.xunmeng.pinduoduo.amui.flexibleview.a.b render = ((FlexibleTextView) bL).getRender();
                                render.T(-1);
                                render.V(-1315861);
                                render.W(-1);
                                render.ab(-6513508);
                                render.ad(-6513508);
                                render.af(-1315861);
                                render.ag(ScreenUtil.dip2px(0.5f), ScreenUtil.dip2px(0.5f), ScreenUtil.dip2px(0.5f), ScreenUtil.dip2px(0.5f), ScreenUtil.dip2px(0.5f));
                                render.ai(ScreenUtil.dip2px(4.0f));
                            }
                            bL.setEnabled(true);
                        } else if (lVar.d.f18741a == 1) {
                            bL.setTextColor(ap.a(G(), R.color.pdd_res_0x7f060086, R.color.pdd_res_0x7f06018e, R.color.pdd_res_0x7f060086, R.color.pdd_res_0x7f060086));
                            if (bL instanceof FlexibleTextView) {
                                com.xunmeng.pinduoduo.amui.flexibleview.a.b render2 = ((FlexibleTextView) bL).getRender();
                                render2.T(-2085340);
                                render2.V(-3858924);
                                render2.W(-270114);
                                render2.ab(-1);
                                render2.ad(-1);
                                render2.af(-1);
                                render2.ai(ScreenUtil.dip2px(4.0f));
                            }
                            bL.setEnabled(true);
                        }
                        if (lVar.d.b == 0) {
                            bL.setOnClickListener(new View.OnClickListener() { // from class: com.xunmeng.pinduoduo.order.c.g.4

                                /* renamed from: a  reason: collision with root package name */
                                public static com.android.efix.a f18711a;

                                @Override // android.view.View.OnClickListener
                                public void onClick(View view) {
                                    if (!com.android.efix.d.c(new Object[]{view}, this, f18711a, false, 10184).f1422a && !aa.a()) {
                                        g.this.J(lVar);
                                    }
                                }
                            });
                        } else {
                            bL.setClickable(false);
                        }
                        i = 8;
                    } else {
                        bL.setVisibility(i);
                    }
                }
            }
        }
    }

    private boolean bD(OrderItem.l lVar) {
        if (lVar != null && lVar.f18737a == 10) {
            return true;
        }
        return false;
    }

    private void bI(OrderItem orderItem) {
        String str;
        String str2;
        String str3;
        String str4;
        View view;
        TextView textView;
        String str5;
        int i;
        int dip2px;
        int dip2px2;
        if (com.android.efix.d.c(new Object[]{orderItem}, this, f18683a, false, 10425).f1422a) {
            return;
        }
        if (this.aw == null) {
            this.aw = this.av.inflate().findViewById(R.id.pdd_res_0x7f090753);
        }
        if (orderItem.L != null && orderItem.L.h != null && orderItem.L.h.b != null && !orderItem.L.h.b.isEmpty()) {
            View view2 = this.aw;
            if (view2 != null) {
                textView = (TextView) view2.findViewById(R.id.pdd_res_0x7f091aa5);
            } else {
                textView = null;
            }
            List<com.xunmeng.pinduoduo.api.order.a.a> list = orderItem.L.h.b;
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(list);
            while (V.hasNext()) {
                com.xunmeng.pinduoduo.api.order.a.a aVar = (com.xunmeng.pinduoduo.api.order.a.a) V.next();
                if (aVar.f6438a == 0) {
                    if (aVar.c != null) {
                        a.b bVar = aVar.c;
                        int length = spannableStringBuilder.length();
                        if (aVar.c.f6440a == null) {
                            str5 = ImString.getString((int) R.string.app_order_empty_string);
                        } else {
                            str5 = aVar.c.f6440a;
                        }
                        spannableStringBuilder.append((CharSequence) str5);
                        int length2 = spannableStringBuilder.length();
                        spannableStringBuilder.setSpan(new ForegroundColorSpan(r.b(bVar.b, -15395305)), length, length2, 33);
                        if (bVar.c == 0) {
                            if (this.b) {
                                i = 18;
                            } else {
                                i = 15;
                            }
                        } else {
                            i = bVar.c;
                        }
                        spannableStringBuilder.setSpan(new AbsoluteSizeSpan(i, true), length, length2, 33);
                    }
                } else if (aVar.f6438a != 1) {
                    continue;
                } else if (aVar.b == null) {
                    return;
                } else {
                    int dip2px3 = ScreenUtil.dip2px(aVar.b.b);
                    int dip2px4 = ScreenUtil.dip2px(aVar.b.c);
                    if (((com.xunmeng.pinduoduo.api.order.a.a) com.xunmeng.pinduoduo.aop_defensor.l.y(list, 0)).f6438a == 1) {
                        dip2px = 0;
                    } else {
                        dip2px = ScreenUtil.dip2px(4.0f);
                    }
                    if (((com.xunmeng.pinduoduo.api.order.a.a) com.xunmeng.pinduoduo.aop_defensor.l.y(list, com.xunmeng.pinduoduo.aop_defensor.l.u(list) - 1)).f6438a == 1) {
                        dip2px2 = 0;
                    } else {
                        dip2px2 = ScreenUtil.dip2px(4.0f);
                    }
                    GlideCenterImageSpan glideCenterImageSpan = new GlideCenterImageSpan(textView, new GlideCenterImageSpan.a().m(false).n(aVar.b.f6439a).k(dip2px3).l(dip2px4).q(dip2px).r(dip2px2), null);
                    spannableStringBuilder.append((CharSequence) " ");
                    spannableStringBuilder.setSpan(glideCenterImageSpan, spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
                    if (textView != null) {
                        textView.setPadding(0, 0, 0, ScreenUtil.dip2px(4.0f));
                    }
                }
            }
            if (textView != null) {
                com.xunmeng.pinduoduo.aop_defensor.l.O(textView, spannableStringBuilder);
            }
        }
        com.xunmeng.pinduoduo.order.entity.l lVar = this.l;
        if (lVar != null && lVar.f18765a != null) {
            str = this.l.f18765a;
        } else {
            str = com.pushsdk.a.d;
        }
        if (orderItem.d == null) {
            str2 = com.pushsdk.a.d;
        } else {
            str2 = orderItem.d;
        }
        String str6 = (String) com.xunmeng.pinduoduo.aop_defensor.l.h(this.o.getPageContext(), "page_sn");
        if (str6 == null) {
            str3 = com.pushsdk.a.d;
        } else {
            str3 = str6;
        }
        if (orderItem.L != null && orderItem.L.c != null) {
            str4 = orderItem.L.c;
        } else {
            str4 = com.pushsdk.a.d;
        }
        EventTrackSafetyUtils.with(G()).pageElSn(4543116).append("goods_id", str).impr().track();
        if (orderItem.L != null && com.xunmeng.pinduoduo.aop_defensor.l.R("2", orderItem.L.f18729a) && (view = this.aw) != null) {
            final String str7 = str;
            final String str8 = str2;
            final String str9 = str3;
            final String str10 = str4;
            ((OrderScoreSelectView) view.findViewById(R.id.pdd_res_0x7f0912d4)).setScoreSelectedListener(new com.xunmeng.pinduoduo.arch.foundation.a.a<Integer>() { // from class: com.xunmeng.pinduoduo.order.c.g.10
                public static com.android.efix.a b;

                @Override // com.xunmeng.pinduoduo.arch.foundation.a.a
                /* renamed from: i */
                public void a(Integer num) {
                    if (com.android.efix.d.c(new Object[]{num}, this, b, false, 10193).f1422a) {
                        return;
                    }
                    Logger.logI("OrderHolder", "onStarSelected, position:" + num + ", goodsId:" + str7 + ", orderSn:" + str8 + ", pageSn:" + str9 + ", source:" + r5 + ", url:" + str10, "0");
                    g.this.B(str7, str8, str9, r5, p.b(num), str10);
                }
            });
            this.aw.setOnClickListener(new View.OnClickListener() { // from class: com.xunmeng.pinduoduo.order.c.g.11

                /* renamed from: a  reason: collision with root package name */
                public static com.android.efix.a f18685a;

                @Override // android.view.View.OnClickListener
                public void onClick(View view3) {
                    if (com.android.efix.d.c(new Object[]{view3}, this, f18685a, false, 10194).f1422a) {
                        return;
                    }
                    Logger.logI("OrderHolder", "QuickComment click, goodsId:" + str7 + ", orderSn:" + str8 + ", pageSn:" + str9 + ", source:" + r5 + ", url:" + str10, "0");
                    g.this.B(str7, str8, str9, r5, -1, str10);
                }
            });
        }
    }

    private void ba(TextView textView, ViewGroup viewGroup, String str, List<OrderItem.f> list) {
        int i = 0;
        if (com.android.efix.d.c(new Object[]{textView, viewGroup, str, list}, this, f18683a, false, 10389).f1422a) {
            return;
        }
        if (list != null && com.xunmeng.pinduoduo.aop_defensor.l.u(list) != 0 && !this.b) {
            int u = com.xunmeng.pinduoduo.aop_defensor.l.u(list);
            ViewGroup.MarginLayoutParams marginLayoutParams = new ViewGroup.MarginLayoutParams(-2, -1);
            marginLayoutParams.rightMargin = ScreenUtil.dip2px(4.0f);
            int i2 = 0;
            int i3 = 0;
            while (i2 < u) {
                OrderItem.f fVar = (OrderItem.f) com.xunmeng.pinduoduo.aop_defensor.l.y(list, i2);
                if (fVar != null) {
                    if (viewGroup.getChildCount() <= i2) {
                        viewGroup.addView(bb(), marginLayoutParams);
                    }
                    ImageView imageView = (ImageView) viewGroup.getChildAt(i2);
                    if (!TextUtils.isEmpty(fVar.c)) {
                        imageView.setPadding(i, 2, i, 2);
                        com.xunmeng.pinduoduo.aop_defensor.l.U(imageView, i);
                        GlideUtils.with(this.itemView.getContext()).load(fVar.c).diskCacheStrategy(DiskCacheStrategy.RESULT).build().into(imageView);
                    } else {
                        com.xunmeng.pinduoduo.aop_defensor.l.U(imageView, 8);
                        Logger.logE(com.pushsdk.a.d, "\u0005\u00074g6", "0");
                    }
                    i3 += fVar.b + 2;
                }
                i2++;
                i = 0;
            }
            int childCount = viewGroup.getChildCount();
            while (u < childCount) {
                com.xunmeng.pinduoduo.aop_defensor.l.T(viewGroup.getChildAt(u), 8);
                u++;
            }
            if (str.startsWith("【")) {
                i3 -= 2;
            }
            SpannableString spannableString = new SpannableString(str);
            spannableString.setSpan(new MyLeadingMarginSpan2(1, ScreenUtil.dip2px(i3)), 0, spannableString.length(), 0);
            com.xunmeng.pinduoduo.aop_defensor.l.O(textView, spannableString);
            textView.setContentDescription(ImString.get(R.string.app_order_goods_name_prefix) + ((Object) spannableString));
            viewGroup.setVisibility(0);
        } else {
            com.xunmeng.pinduoduo.aop_defensor.l.O(textView, str);
            textView.setContentDescription(ImString.get(R.string.app_order_goods_name_prefix) + str);
            viewGroup.setVisibility(8);
        }
        if (this.b) {
            textView.setTextSize(1, 18.0f);
        }
    }

    private void bf(OrderItem orderItem) {
        com.xunmeng.pinduoduo.order.entity.l lVar = this.l;
        if (lVar != null) {
            orderItem.P = lVar.i;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:142:0x028b  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x0297  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x02a0  */
    /* JADX WARN: Removed duplicated region for block: B:149:0x02a4  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void bg() {
        /*
            Method dump skipped, instructions count: 766
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xunmeng.pinduoduo.order.c.g.bg():void");
    }

    private boolean bo(String str, float f, float f2, int i) {
        OrderItem orderItem;
        float f3;
        float f4;
        int i2;
        String str2;
        String str3;
        String str4;
        int i3;
        boolean z;
        float f5;
        com.android.efix.e c = com.android.efix.d.c(new Object[]{str, new Float(f), new Float(f2), new Integer(i)}, this, f18683a, false, 10402);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        int dip2px = ScreenUtil.dip2px(24.0f);
        OrderItem orderItem2 = this.k;
        if (orderItem2 != null && this.aO) {
            f3 = this.aQ;
        } else if (orderItem2 != null && orderItem2.ab()) {
            f3 = bq(this.k.ac());
        } else {
            if (this.k != null) {
                f3 = ScreenUtil.dip2px((orderItem.aa() * 17) + 3);
            } else {
                f3 = 0.0f;
            }
        }
        if (this.aO) {
            f4 = 20.0f;
        } else {
            f4 = 28.0f;
        }
        int dip2px2 = ScreenUtil.dip2px(f4);
        if (f != 0.0f) {
            dip2px2 = 0;
        }
        View view = this.P;
        if (view != null && view.getVisibility() == 0 && !this.af && f2 == 0.0f) {
            i2 = ScreenUtil.dip2px(15.0f);
        } else {
            i2 = 0;
        }
        TextView textView = this.ag;
        CharSequence text = textView.getText();
        String str5 = com.pushsdk.a.d;
        if (text != null) {
            str2 = this.ag.getText().toString();
        } else {
            str2 = com.pushsdk.a.d;
        }
        float bp = bp(textView, str2);
        TextView textView2 = this.W;
        if (textView2.getText() != null) {
            str3 = this.W.getText().toString();
        } else {
            str3 = com.pushsdk.a.d;
        }
        float bp2 = bp(textView2, str3);
        TextView textView3 = this.X;
        if (textView3.getText() != null) {
            str4 = this.X.getText().toString();
        } else {
            str4 = com.pushsdk.a.d;
        }
        float bp3 = bp(textView3, str4);
        TextView textView4 = this.R;
        if (textView4.getText() != null) {
            str5 = this.R.getText().toString();
        }
        float bp4 = bp(textView4, str5);
        float dip2px3 = ScreenUtil.dip2px(2.0f) + this.Y.getPaint().measureText(str);
        if (i == 3) {
            i3 = 17;
        } else {
            i3 = 0;
        }
        float f6 = dip2px3 + i3;
        if (f6 <= ScreenUtil.getDisplayWidth(G()) - (((((((((dip2px + f3) + dip2px2) + i2) + bp) + bp2) + bp3) + bp4) + f) + f2)) {
            z = true;
        } else {
            z = false;
        }
        float displayWidth = ScreenUtil.getDisplayWidth(G());
        float dip2px4 = dip2px + ScreenUtil.dip2px(38.0f) + dip2px2 + i2 + bp + bp2 + bp3 + bp4 + f2;
        if (z) {
            f5 = f6;
        } else {
            f5 = 0.0f;
        }
        this.aN = displayWidth - (dip2px4 + f5);
        return z;
    }

    private void br(OrderItem orderItem) {
        boolean z;
        String str;
        if (!com.android.efix.d.c(new Object[]{orderItem}, this, f18683a, false, 10405).f1422a && orderItem != null && orderItem.v != null && !this.aO) {
            com.xunmeng.pinduoduo.order.entity.i iVar = orderItem.w;
            int i = 8;
            if (!com.xunmeng.pinduoduo.order.utils.a.a() && iVar != null && this.aP) {
                if (iVar.f18760a != null && iVar.b != null) {
                    this.aj.setVisibility(0);
                    this.aj.setEnabled(true);
                    if (iVar.h == null) {
                        str = ImString.getString((int) R.string.app_order_empty_string);
                    } else {
                        str = iVar.h;
                    }
                    StringBuilder sb = new StringBuilder();
                    if (this.aN > ScreenUtil.dip2px(148.0f)) {
                        this.aN = ScreenUtil.dip2px(148.0f);
                    } else if (this.aN < ScreenUtil.dip2px(96.0f)) {
                        this.aN = ScreenUtil.dip2px(96.0f);
                    }
                    sb.append((String) TextUtils.ellipsize(iVar.b, this.am.getPaint(), this.aN - bp(this.W, str), TextUtils.TruncateAt.END));
                    sb.append(str);
                    com.xunmeng.pinduoduo.aop_defensor.l.O(this.am, sb);
                    GlideUtils.with(this.ak.getContext()).load(iVar.f18760a).transform(new CircleAvatarTransform(this.itemView.getContext(), ScreenUtil.dip2px(1.0f) / 2.0f, 184549376, ScreenUtil.dip2px(1.0f), -1)).placeHolder(R.drawable.pdd_res_0x7f0700d2).error(R.drawable.pdd_res_0x7f0700d2).build().into(this.ak);
                    if (iVar.f == 1) {
                        GlideUtils.with(this.al.getContext()).load(iVar.c).placeHolder(R.drawable.pdd_res_0x7f0700d2).error(R.drawable.pdd_res_0x7f0700d2).build().into(this.al);
                    } else {
                        com.xunmeng.pinduoduo.aop_defensor.l.U(this.al, 8);
                    }
                    NewEventTrackerUtils.with(this.o).pageElSn(5890788).append("live_status", iVar.f).impr().track();
                    return;
                }
                return;
            }
            List<String> list = orderItem.v.c;
            if (list != null && com.xunmeng.pinduoduo.aop_defensor.l.u(list) != 0) {
                int i2 = 4;
                if (this.ao != null) {
                    int i3 = orderItem.v.f18753a;
                    if (com.xunmeng.pinduoduo.aop_defensor.l.u(list) >= 4 && i3 > 4) {
                        z = true;
                    } else {
                        z = false;
                    }
                    ImageView imageView = this.ao;
                    if (z) {
                        i = 0;
                    }
                    com.xunmeng.pinduoduo.aop_defensor.l.U(imageView, i);
                    if (z) {
                        if (this.b) {
                            ViewGroup.LayoutParams layoutParams = this.ao.getLayoutParams();
                            layoutParams.width = ScreenUtil.dip2px(28.0f);
                            layoutParams.height = ScreenUtil.dip2px(28.0f);
                            this.ao.setLayoutParams(layoutParams);
                        }
                        GlideUtils.with(this.ao.getContext()).load(com.xunmeng.pinduoduo.order.utils.a.ax()).transform(new CircleAvatarTransform(this.itemView.getContext(), ScreenUtil.dip2px(1.0f) / 2.0f, 184549376, ScreenUtil.dip2px(1.0f), -1)).placeHolder(R.drawable.pdd_res_0x7f0700d2).error(R.drawable.pdd_res_0x7f0700d2).into(this.ao);
                    }
                }
                int u = com.xunmeng.pinduoduo.aop_defensor.l.u(list);
                if (com.xunmeng.pinduoduo.aop_defensor.l.u(list) < 4) {
                    i2 = u;
                }
                for (int i4 = 0; i4 < i2; i4++) {
                    String str2 = (String) com.xunmeng.pinduoduo.aop_defensor.l.y(list, i4);
                    ImageView imageView2 = (ImageView) com.xunmeng.pinduoduo.aop_defensor.l.y(this.aK, i4);
                    if (imageView2 != null) {
                        if (this.b) {
                            ViewGroup.LayoutParams layoutParams2 = imageView2.getLayoutParams();
                            layoutParams2.width = ScreenUtil.dip2px(28.0f);
                            layoutParams2.height = ScreenUtil.dip2px(28.0f);
                            imageView2.setLayoutParams(layoutParams2);
                        }
                        com.xunmeng.pinduoduo.aop_defensor.l.U(imageView2, 0);
                        GlideUtils.with(imageView2.getContext()).load(str2).transform(new CircleAvatarTransform(this.itemView.getContext(), ScreenUtil.dip2px(1.0f) / 2.0f, 184549376, ScreenUtil.dip2px(1.0f), -1)).placeHolder(R.drawable.pdd_res_0x7f0700d2).error(R.drawable.pdd_res_0x7f0700d2).build().into(imageView2);
                    }
                }
            }
        }
    }

    public void B(String str, String str2, String str3, int i, int i2, String str4) {
        if (com.android.efix.d.c(new Object[]{str, str2, str3, new Integer(i), new Integer(i2), str4}, this, f18683a, false, 10426).f1422a || aa.a()) {
            return;
        }
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("goods_id", str);
            jSONObject.put("order_sn", str2);
            jSONObject.put("page_sn", str3);
            jSONObject.put(Consts.PAGE_SOURCE, i);
            jSONObject.put("star", i2);
        } catch (JSONException e) {
            Logger.e("OrderHolder", e);
        }
        HighLayerData highLayerData = new HighLayerData();
        highLayerData.setUrl(str4);
        highLayerData.setRenderId(8);
        highLayerData.setBlockLoading(1);
        highLayerData.setDisplayType(0);
        highLayerData.setName("pdd_quick_comment");
        highLayerData.setData(jSONObject.toString());
        highLayerData.setDelayLoadingUiTime(300);
        Context G = G();
        if (G instanceof Activity) {
            com.xunmeng.pinduoduo.popup.j.C((Activity) G, highLayerData);
            EventTrackSafetyUtils.with(G).pageElSn(4543116).append("goods_id", str).click().track();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:118:0x0253  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x02a4  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00b6  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x013c  */
    /* renamed from: C */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void J(final com.xunmeng.pinduoduo.order.entity.OrderItem.l r17) {
        /*
            Method dump skipped, instructions count: 732
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xunmeng.pinduoduo.order.c.g.J(com.xunmeng.pinduoduo.order.entity.OrderItem$l):void");
    }

    public g(View view) {
        super(view);
        int i;
        Resources resources;
        Configuration configuration;
        boolean a2 = com.xunmeng.pinduoduo.order.utils.a.a();
        this.b = a2;
        if (a2) {
            i = 4;
        } else {
            i = 5;
        }
        this.K = i;
        this.c = 3;
        this.af = false;
        this.aI = new ArrayList();
        this.aJ = new ArrayList();
        this.p = 0;
        this.aK = new ArrayList();
        this.aM = com.xunmeng.pinduoduo.order.utils.a.x();
        this.aO = false;
        this.aP = false;
        this.aQ = 0.0f;
        this.r = new TextView(this.itemView.getContext());
        this.aT = 20;
        this.aU = new com.xunmeng.pinduoduo.order.entity.g();
        this.aV = new com.xunmeng.pinduoduo.order.utils.d();
        this.aL = LayoutInflater.from(view.getContext());
        this.s = new com.xunmeng.pinduoduo.lego.v8.core.c(view.getContext());
        this.t = new n();
        if (com.xunmeng.pinduoduo.order.utils.c.J()) {
            this.u = ac.d(view.getContext(), "OrderHolder.order_bottom_lego_view");
        } else {
            this.u = com.xunmeng.pinduoduo.lego.v8.view.c.b().c(view.getContext(), ILegoModuleService.Biz.ORDER, "OrderHolder.order_bottom_lego_view");
        }
        this.L = (ImageView) view.findViewById(R.id.pdd_res_0x7f090b31);
        this.N = (TextView) view.findViewById(R.id.pdd_res_0x7f09197f);
        this.O = view.findViewById(R.id.pdd_res_0x7f09101c);
        this.M = (ViewGroup) view.findViewById(R.id.pdd_res_0x7f091d86);
        this.d = (CountDownTextView) view.findViewById(R.id.pdd_res_0x7f091a12);
        this.P = view.findViewById(R.id.pdd_res_0x7f090c63);
        this.Q = (ViewGroup) view.findViewById(R.id.pdd_res_0x7f091d8e);
        this.R = (TextView) view.findViewById(R.id.pdd_res_0x7f0916b3);
        this.S = view.findViewById(R.id.pdd_res_0x7f0913e9);
        this.e = (SizeChangeLinearLayout) view.findViewById(R.id.pdd_res_0x7f090eff);
        this.at = view.findViewById(R.id.pdd_res_0x7f091dff);
        this.aC = (ViewGroup) view.findViewById(R.id.pdd_res_0x7f090efa);
        this.W = (TextView) view.findViewById(R.id.pdd_res_0x7f091a7c);
        this.X = (TextView) view.findViewById(R.id.pdd_res_0x7f091a7e);
        this.Y = (TextView) view.findViewById(R.id.pdd_res_0x7f09189e);
        this.Z = (LinearLayout) view.findViewById(R.id.pdd_res_0x7f090efd);
        this.ab = (LinearLayout) view.findViewById(R.id.pdd_res_0x7f090efe);
        this.aa = (TextView) view.findViewById(R.id.pdd_res_0x7f091b28);
        this.ae = (TextView) view.findViewById(R.id.pdd_res_0x7f091110);
        this.ac = (LinearLayout) view.findViewById(R.id.pdd_res_0x7f09110f);
        this.ad = (IconSVGView) view.findViewById(R.id.pdd_res_0x7f09110e);
        this.ag = (TextView) view.findViewById(R.id.pdd_res_0x7f091a78);
        this.V = (FlexibleTextView) view.findViewById(R.id.pdd_res_0x7f091a7d);
        this.ah = (TextView) view.findViewById(R.id.pdd_res_0x7f091a0d);
        this.ai = (LinearLayout) view.findViewById(R.id.pdd_res_0x7f090efc);
        this.aj = (ConstraintLayout) view.findViewById(R.id.pdd_res_0x7f09049b);
        this.ak = (ImageView) view.findViewById(R.id.pdd_res_0x7f090b04);
        this.al = (ImageView) view.findViewById(R.id.pdd_res_0x7f090b05);
        this.am = (TextView) view.findViewById(R.id.pdd_res_0x7f091958);
        this.an = (IconSVGView) view.findViewById(R.id.pdd_res_0x7f090b0a);
        this.ao = (ImageView) view.findViewById(R.id.pdd_res_0x7f0909ce);
        this.ap = (ImageView) view.findViewById(R.id.pdd_res_0x7f0909cf);
        this.aq = (ImageView) view.findViewById(R.id.pdd_res_0x7f0909d0);
        this.ar = (ImageView) view.findViewById(R.id.pdd_res_0x7f0909d1);
        this.as = (ImageView) view.findViewById(R.id.pdd_res_0x7f0909d2);
        this.av = (ViewStub) view.findViewById(R.id.pdd_res_0x7f090753);
        this.ax = view.findViewById(R.id.pdd_res_0x7f091d78);
        this.f = view.findViewById(R.id.pdd_res_0x7f091ce0);
        this.aA = (ImageView) view.findViewById(R.id.pdd_res_0x7f090a75);
        this.aB = view.findViewById(R.id.pdd_res_0x7f090a77);
        this.ay = (TextView) view.findViewById(R.id.pdd_res_0x7f091699);
        this.az = (ViewGroup) view.findViewById(R.id.pdd_res_0x7f091d7d);
        this.g = view.findViewById(R.id.pdd_res_0x7f091cb2);
        this.h = view.findViewById(R.id.pdd_res_0x7f091d18);
        this.aD = (ViewGroup) view.findViewById(R.id.pdd_res_0x7f091d8c);
        this.aE = (LinearLayout) view.findViewById(R.id.pdd_res_0x7f090fc5);
        this.aF = (ViewGroup) view.findViewById(R.id.pdd_res_0x7f091d7c);
        this.aG = (TextView) view.findViewById(R.id.pdd_res_0x7f0918c1);
        this.i = view.findViewById(R.id.pdd_res_0x7f090274);
        this.T = (ImageView) view.findViewById(R.id.pdd_res_0x7f090ba3);
        this.U = (TextView) view.findViewById(R.id.pdd_res_0x7f091a84);
        this.aR = view.findViewById(R.id.pdd_res_0x7f091e00);
        this.aS = (LinearLayout) view.findViewById(R.id.pdd_res_0x7f09110d);
        view.findViewById(R.id.pdd_res_0x7f09084f).setOnClickListener(new View.OnClickListener() { // from class: com.xunmeng.pinduoduo.order.c.g.1

            /* renamed from: a  reason: collision with root package name */
            public static com.android.efix.a f18684a;

            @Override // android.view.View.OnClickListener
            public void onClick(View view2) {
                if (com.android.efix.d.c(new Object[]{view2}, this, f18684a, false, 10179).f1422a) {
                    return;
                }
                Logger.logI(com.pushsdk.a.d, "\u0005\u00074fu", "0");
                com.xunmeng.pinduoduo.aop_defensor.l.T(g.this.i, 8);
            }
        });
        view.findViewById(R.id.pdd_res_0x7f091d20).setOnClickListener(this);
        this.aH = new a(view);
        this.ah.setOnClickListener(this);
        this.O.setOnClickListener(this);
        this.ak.setOnClickListener(this);
        this.al.setOnClickListener(this);
        this.an.setOnClickListener(this);
        this.am.setOnClickListener(this);
        this.aC.setOnClickListener(this);
        this.d.setOnClickListener(this);
        this.S.setOnClickListener(this);
        ViewGroup viewGroup = this.aF;
        if (viewGroup != null) {
            viewGroup.setOnClickListener(this);
        }
        ViewGroup viewGroup2 = this.aD;
        if (viewGroup2 != null) {
            viewGroup2.setOnClickListener(this);
        }
        this.e.setClickable(true);
        this.e.setOnTouchListener(new View.OnTouchListener() { // from class: com.xunmeng.pinduoduo.order.c.g.12

            /* renamed from: a  reason: collision with root package name */
            public static com.android.efix.a f18686a;

            @Override // android.view.View.OnTouchListener
            public boolean onTouch(View view2, MotionEvent motionEvent) {
                com.android.efix.e c = com.android.efix.d.c(new Object[]{view2, motionEvent}, this, f18686a, false, 10196);
                if (c.f1422a) {
                    return ((Boolean) c.b).booleanValue();
                }
                int x = (int) motionEvent.getX();
                for (int i2 = 0; i2 < g.this.e.getChildCount(); i2++) {
                    View childAt = g.this.e.getChildAt(i2);
                    if (childAt.getVisibility() == 0 && x >= childAt.getLeft() && x <= childAt.getRight()) {
                        motionEvent.setLocation(childAt.getWidth() >> 1, childAt.getHeight() >> 1);
                        childAt.dispatchTouchEvent(motionEvent);
                        return false;
                    }
                }
                return false;
            }
        });
        Context G = G();
        if (G != null && (resources = G.getResources()) != null && (configuration = resources.getConfiguration()) != null && configuration.smallestScreenWidthDp != 0 && configuration.smallestScreenWidthDp <= 330) {
            this.K = 4;
        }
        if (G != null) {
            this.d.setTextColor(ap.b(G, R.color.pdd_res_0x7f060381, R.color.pdd_res_0x7f060380));
        }
        if (this.b) {
            ViewGroup.LayoutParams layoutParams = this.e.getLayoutParams();
            layoutParams.height = ScreenUtil.dip2px(50.0f);
            this.e.setLayoutParams(layoutParams);
        }
    }
}
