package com.xunmeng.pinduoduo.sku_checkout.a;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.support.v7.widget.GridLayoutManager;
import android.support.v7.widget.LinearLayoutManager;
import android.support.v7.widget.RecyclerView;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.style.ForegroundColorSpan;
import android.view.GestureDetector;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.bumptech.glide.load.engine.DiskCacheStrategy;
import com.bumptech.glide.request.target.Target;
import com.makeramen.roundedimageview.RoundedImageView;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.basekit.util.SourceReFormat;
import com.xunmeng.pinduoduo.common.track.EventTrackSafetyUtils;
import com.xunmeng.pinduoduo.drag.EasyTransitionOptions;
import com.xunmeng.pinduoduo.glide.GlideUtils;
import com.xunmeng.pinduoduo.sku_checkout.a.e;
import com.xunmeng.pinduoduo.sku_service.sku.SkuItem;
import com.xunmeng.pinduoduo.util.ImString;
import com.xunmeng.pinduoduo.util.aa;
import com.xunmeng.pinduoduo.util.impr.ITrack;
import com.xunmeng.pinduoduo.util.impr.Trackable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class e extends RecyclerView.Adapter<a> implements ITrack {

    /* renamed from: a  reason: collision with root package name */
    public static String f21046a = "SkuCheckoutGraphItemAdapter";
    public static boolean e = false;
    private static String r = "..";
    public final com.xunmeng.pinduoduo.sku.b.a b;
    public Context c;
    public boolean d;
    public final RecyclerView.LayoutManager f;
    public SpannableString j;
    private LayoutInflater s;
    private SkuItem v;
    private final com.xunmeng.pinduoduo.sku.l.a w;
    private List<SkuItem> t = new ArrayList();
    private int u = -1;
    public final int g = ScreenUtil.dip2px(12.0f);
    private final boolean x = com.xunmeng.pinduoduo.sku_checkout.i.a.be();
    public final boolean k = com.xunmeng.pinduoduo.sku_checkout.i.a.bf();
    public boolean i = com.xunmeng.pinduoduo.sku.a.a.b();
    public int h = ScreenUtil.dip2px(com.xunmeng.pinduoduo.sku.a.c.a());

    /* compiled from: Pdd */
    /* loaded from: classes5.dex */
    public class a extends RecyclerView.ViewHolder {

        /* renamed from: a  reason: collision with root package name */
        public com.xunmeng.pinduoduo.sku.l.a f21047a;
        private TextView g;
        private TextView h;
        private RoundedImageView i;
        private TextView j;
        private RoundedImageView k;
        private FrameLayout l;
        private ColorStateList m;
        private Drawable n;
        private int o;

        a(View view, com.xunmeng.pinduoduo.sku.l.a aVar, int i) {
            super(view);
            this.g = (TextView) view.findViewById(R.id.tv_content);
            this.j = (TextView) view.findViewById(R.id.pdd_res_0x7f0919e4);
            if (Build.VERSION.SDK_INT >= 17) {
                this.j.setTextAlignment(4);
            }
            this.h = (TextView) view.findViewById(R.id.pdd_res_0x7f0917ec);
            this.m = this.g.getTextColors();
            this.n = this.g.getBackground();
            this.i = (RoundedImageView) view.findViewById(R.id.pdd_res_0x7f090034);
            this.k = (RoundedImageView) view.findViewById(R.id.pdd_res_0x7f090c11);
            this.l = (FrameLayout) view.findViewById(R.id.pdd_res_0x7f091556);
            this.f21047a = aVar;
            if (e.this.i) {
                this.g.getLayoutParams().height = e.this.h;
            }
            q(i);
            p();
        }

        private void p() {
            if (e.this.i) {
                this.g.getLayoutParams().height = e.this.h;
            }
        }

        private void r() {
            com.xunmeng.pinduoduo.aop_defensor.l.T(this.itemView, 0);
            this.g.setVisibility(0);
            this.i.setVisibility(0);
            this.k.setVisibility(0);
            this.l.setVisibility(8);
            if (Build.VERSION.SDK_INT >= 16) {
                this.g.setBackground(this.n);
            } else {
                this.g.setBackgroundDrawable(this.n);
            }
            this.g.setTextColor(this.m);
        }

        private void s(SkuItem skuItem) {
            this.g.setTextSize(1, 13);
            SpannableStringBuilder v = v(skuItem);
            com.xunmeng.pinduoduo.aop_defensor.l.O(this.g, v);
            CharSequence u = u(skuItem);
            this.g.append(u);
            CharSequence text = this.g.getText();
            this.itemView.setContentDescription(text);
            this.i.setContentDescription(text);
            int dip2px = this.o - ScreenUtil.dip2px(8.0f);
            CharSequence j = com.xunmeng.pinduoduo.sku_checkout.i.e.j(true, this.j, skuItem, 12);
            if (!TextUtils.isEmpty(j) && !TextUtils.equals("hot_sku_sold_quantity", skuItem.suffixType) && !TextUtils.equals("hot_sale_sku_max_user_choose", skuItem.suffixType)) {
                t(j);
                if (e.this.k && com.xunmeng.pinduoduo.util.x.a(this.j.getContext()) && !TextUtils.isEmpty(skuItem.pageElSn) && skuItem.trackExtraInfo != null) {
                    EventTrackSafetyUtils.with(this.j.getContext()).pageElSn(com.xunmeng.pinduoduo.basekit.commonutil.b.a(skuItem.pageElSn)).append(com.xunmeng.pinduoduo.sku_checkout.i.e.k(skuItem.trackExtraInfo)).impr().track();
                    return;
                }
                return;
            }
            if (com.xunmeng.pinduoduo.sku_checkout.i.e.h(this.g.getPaint(), text, dip2px).getLineCount() > 1) {
                this.g.setTextSize(1, 11.0f);
            }
            this.g.setLines(2);
            this.j.setVisibility(8);
            this.h.setVisibility(8);
            if (com.xunmeng.pinduoduo.sku_checkout.i.a.az() && !TextUtils.isEmpty(u) && com.xunmeng.pinduoduo.sku_checkout.i.e.h(this.g.getPaint(), text, dip2px).getLineCount() > 2) {
                float lineWidth = com.xunmeng.pinduoduo.sku_checkout.i.e.h(this.g.getPaint(), u, Integer.MAX_VALUE).getLineWidth(0);
                int lineEnd = com.xunmeng.pinduoduo.sku_checkout.i.e.h(this.g.getPaint(), v, dip2px).getLineEnd(0);
                float f = dip2px;
                if (lineWidth < f) {
                    int lineEnd2 = com.xunmeng.pinduoduo.sku_checkout.i.e.h(this.g.getPaint(), v.delete(0, lineEnd), (int) (f - lineWidth)).getLineEnd(0);
                    SpannableStringBuilder v2 = v(skuItem);
                    com.xunmeng.pinduoduo.aop_defensor.l.O(this.g, v2.delete(lineEnd + lineEnd2, v2.length()).append(u));
                    return;
                }
                com.xunmeng.pinduoduo.aop_defensor.l.O(this.g, v.delete(lineEnd, v.length()).append(u));
            }
        }

        private void t(CharSequence charSequence) {
            this.h.setVisibility(8);
            if (TextUtils.isEmpty(charSequence)) {
                this.j.setVisibility(8);
                return;
            }
            this.j.setVisibility(0);
            com.xunmeng.pinduoduo.aop_defensor.l.O(this.j, charSequence);
        }

        private SpannableStringBuilder v(SkuItem skuItem) {
            String str;
            int i;
            int i2;
            if (skuItem.isHotItem) {
                str = "  " + skuItem.desc;
            } else {
                str = skuItem.desc;
            }
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str);
            int i3 = skuItem.status;
            if (i3 != 0) {
                if (i3 != 1) {
                    if (i3 == 2 || i3 == 3) {
                        this.l.setVisibility(0);
                        this.k.setVisibility(8);
                        if (Build.VERSION.SDK_INT >= 16) {
                            this.g.setBackground(android.support.v7.a.a.a.b(e.this.c, R.drawable.pdd_res_0x7f0703f9));
                        } else {
                            this.g.setBackgroundDrawable(android.support.v7.a.a.a.b(e.this.c, R.drawable.pdd_res_0x7f0703f9));
                        }
                        this.g.setTextColor(android.support.v7.a.a.a.a(e.this.c, R.color.pdd_res_0x7f0601f6));
                        this.itemView.setSelected(false);
                    }
                    i = R.drawable.pdd_res_0x7f0703ff;
                    i2 = R.drawable.pdd_res_0x7f0703ff;
                } else {
                    this.itemView.setSelected(true);
                    i = R.drawable.pdd_res_0x7f070405;
                    i2 = R.drawable.pdd_res_0x7f070405;
                }
            } else {
                this.itemView.setSelected(false);
                i = R.drawable.pdd_res_0x7f070401;
                i2 = R.drawable.pdd_res_0x7f070401;
            }
            if (skuItem.isHotItem) {
                spannableStringBuilder.setSpan(new com.xunmeng.pinduoduo.sku.view.f(this.itemView.getContext(), i, i2, ScreenUtil.dip2px(9.0f), ScreenUtil.dip2px(11.0f), null), 0, 1, 33);
                spannableStringBuilder.setSpan(new com.xunmeng.pinduoduo.widget.o(ScreenUtil.dip2px(2.0f)), 1, 2, 33);
            }
            return spannableStringBuilder;
        }

        public void c(final SkuItem skuItem, com.xunmeng.pinduoduo.sku.b.a aVar) {
            com.xunmeng.pinduoduo.sku.l.a aVar2;
            if (skuItem == null || (aVar2 = this.f21047a) == null || !aVar2.ai()) {
                return;
            }
            if (com.xunmeng.pinduoduo.aop_defensor.l.R("sku_item_place_holder_invisible", skuItem.desc)) {
                com.xunmeng.pinduoduo.aop_defensor.l.T(this.itemView, 4);
                return;
            }
            r();
            w(skuItem, this.f21047a);
            s(skuItem);
            View.OnClickListener onClickListener = new View.OnClickListener(this, skuItem) { // from class: com.xunmeng.pinduoduo.sku_checkout.a.f

                /* renamed from: a  reason: collision with root package name */
                private final e.a f21050a;
                private final SkuItem b;

                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    this.f21050a.f(this.b, view);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f21050a = this;
                    this.b = skuItem;
                }
            };
            this.g.setOnClickListener(onClickListener);
            this.itemView.setOnClickListener(onClickListener);
            this.k.setOnClickListener(new View.OnClickListener(this, skuItem) { // from class: com.xunmeng.pinduoduo.sku_checkout.a.g

                /* renamed from: a  reason: collision with root package name */
                private final e.a f21051a;
                private final SkuItem b;

                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    this.f21051a.e(this.b, view);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f21051a = this;
                    this.b = skuItem;
                }
            });
            final GestureDetector gestureDetector = new GestureDetector(this.itemView.getContext(), new GestureDetector.SimpleOnGestureListener() { // from class: com.xunmeng.pinduoduo.sku_checkout.a.e.a.1
                @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
                public boolean onSingleTapConfirmed(MotionEvent motionEvent) {
                    com.xunmeng.pinduoduo.sku.n.k.x(e.this.c, a.this.f21047a, skuItem, e.this.j, skuItem.status);
                    return super.onSingleTapConfirmed(motionEvent);
                }

                @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
                public boolean onDoubleTap(MotionEvent motionEvent) {
                    return super.onDoubleTap(motionEvent);
                }
            });
            if (com.xunmeng.pinduoduo.sku_checkout.i.a.bd()) {
                this.i.setOnClickListener(onClickListener);
            } else {
                this.i.setOnTouchListener(new View.OnTouchListener(gestureDetector) { // from class: com.xunmeng.pinduoduo.sku_checkout.a.h

                    /* renamed from: a  reason: collision with root package name */
                    private final GestureDetector f21052a;

                    @Override // android.view.View.OnTouchListener
                    public boolean onTouch(View view, MotionEvent motionEvent) {
                        boolean onTouchEvent;
                        onTouchEvent = this.f21052a.onTouchEvent(motionEvent);
                        return onTouchEvent;
                    }

                    /* JADX INFO: Access modifiers changed from: package-private */
                    {
                        this.f21052a = gestureDetector;
                    }
                });
            }
            this.k.setContentDescription(ImString.get(R.string.app_sku_checkout_talk_back_go_to_graph_browser));
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public final /* synthetic */ void e(SkuItem skuItem, View view) {
            EventTrackSafetyUtils.with(this.itemView.getContext()).pageElSn(432196).pageSection("sku_selector").pageElement("show_mode_btn").appendSafely("idx", (Object) Integer.valueOf(skuItem.realPos)).click().track();
            this.f21047a.ah(e.this.p(), skuItem);
        }

        private void q(int i) {
            int displayWidth;
            int dip2px;
            int dip2px2;
            if (com.xunmeng.pinduoduo.sku_checkout.i.a.ah()) {
                displayWidth = ScreenUtil.getDisplayWidth(this.itemView.getContext());
            } else {
                displayWidth = ScreenUtil.getDisplayWidth();
            }
            String str = e.f21046a;
            Logger.logI(str, "[updateWH] displayWidth:" + displayWidth, "0");
            if (i == 1) {
                Logger.logI(e.f21046a, "\u0005\u00074Wj", "0");
                dip2px = (displayWidth - ScreenUtil.dip2px(44)) / 3;
                dip2px2 = (int) (dip2px * 1.173f);
                String str2 = e.f21046a;
                Logger.logI(str2, "[updateWH] horizontalPadding:10 displayWidth:" + displayWidth, "0");
            } else {
                Logger.logI(e.f21046a, "\u0005\u00074Wk", "0");
                dip2px = ScreenUtil.dip2px(104.0f);
                dip2px2 = ScreenUtil.dip2px(122.0f);
            }
            String str3 = e.f21046a;
            Logger.logI(str3, "[updateWH] itemWidth:" + dip2px, "0");
            this.o = dip2px;
            this.itemView.getLayoutParams().width = dip2px;
            this.itemView.getLayoutParams().height = dip2px2;
            this.i.getLayoutParams().width = dip2px;
            this.i.getLayoutParams().height = dip2px;
            int width = e.this.f.getWidth();
            if (com.xunmeng.pinduoduo.sku_checkout.i.a.ag() && width > 0 && Math.abs((e.this.g + width) - displayWidth) > 10) {
                HashMap hashMap = new HashMap();
                com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "type", String.valueOf(i));
                com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "displayWidth", String.valueOf(displayWidth));
                com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "layoutWidth", String.valueOf(width));
                com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "MARGIN_LEFT", String.valueOf(e.this.g));
                com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "diff", String.valueOf((width + e.this.g) - displayWidth));
                com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "itemWidth", String.valueOf(dip2px));
                com.xunmeng.pinduoduo.sku.n.u.D(hashMap);
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        private CharSequence u(SkuItem skuItem) {
            String str;
            long j;
            boolean ae = com.xunmeng.pinduoduo.sku_checkout.i.a.ae();
            String str2 = com.pushsdk.a.d;
            if (ae && e.this.d && skuItem.skuPrice > 0) {
                if (skuItem.status == 1 && skuItem.afterDiscountPrice > 0) {
                    j = skuItem.afterDiscountPrice;
                } else {
                    j = skuItem.skuPrice;
                }
                str = com.pushsdk.a.d + "¥" + SourceReFormat.regularFormatPrice(j);
            } else {
                str = com.pushsdk.a.d;
            }
            String str3 = str2;
            if (!TextUtils.isEmpty(str)) {
                SpannableString spannableString = new SpannableString(" " + str);
                spannableString.setSpan(new com.xunmeng.pinduoduo.widget.o(ScreenUtil.dip2px(3.0f)), 0, 1, 33);
                str3 = spannableString;
                if (skuItem.status == 0) {
                    spannableString.setSpan(new ForegroundColorSpan(-6513508), 0, spannableString.length(), 33);
                    str3 = spannableString;
                }
            }
            return str3;
        }

        private void w(SkuItem skuItem, com.xunmeng.pinduoduo.sku.l.a aVar) {
            String af = aVar.af(skuItem);
            if (af != null) {
                GlideUtils.with(this.itemView.getContext()).isWebp(true).placeholder(this.i.getDrawable()).hd(true).width(ScreenUtil.getDisplayWidth(this.itemView.getContext()) / 3).quality(GlideUtils.ImageQuality.HALF).diskCache(DiskCacheStrategy.ALL).transform(new com.xunmeng.android_ui.transforms.c(this.itemView.getContext(), 83886080)).listener(new GlideUtils.Listener() { // from class: com.xunmeng.pinduoduo.sku_checkout.a.e.a.2
                    @Override // com.xunmeng.pinduoduo.glide.GlideUtils.Listener
                    public boolean onResourceReady(Object obj, Object obj2, Target target, boolean z, boolean z2) {
                        if (e.this.b != null) {
                            e.this.b.l().n();
                            return false;
                        }
                        return false;
                    }

                    @Override // com.xunmeng.pinduoduo.glide.GlideUtils.Listener
                    public boolean onException(Exception exc, Object obj, Target target, boolean z) {
                        return false;
                    }
                }).load(af).into(this.i);
            }
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public final /* synthetic */ void f(SkuItem skuItem, View view) {
            if (aa.a()) {
                return;
            }
            if (skuItem.isHotItem) {
                EventTrackSafetyUtils.with(view.getContext()).pageElSn(4699537).append("spec_text", skuItem.desc).click().track();
            }
            if (e.this.k && ((this.j.getVisibility() == 0 || this.h.getVisibility() == 0) && com.xunmeng.pinduoduo.util.x.a(this.j.getContext()) && !TextUtils.isEmpty(skuItem.pageElSn) && skuItem.trackExtraInfo != null)) {
                EventTrackSafetyUtils.with(this.j.getContext()).pageElSn(com.xunmeng.pinduoduo.basekit.commonutil.b.a(skuItem.pageElSn)).append(com.xunmeng.pinduoduo.sku_checkout.i.e.k(skuItem.trackExtraInfo)).click().track();
            }
            com.xunmeng.pinduoduo.sku.n.k.x(e.this.c, this.f21047a, skuItem, e.this.j, skuItem.status);
        }
    }

    private SkuItem z(List<SkuItem> list, int i) {
        SkuItem skuItem;
        if (list == null || list.isEmpty() || i < 0 || i > com.xunmeng.pinduoduo.aop_defensor.l.u(list) || (skuItem = (SkuItem) com.xunmeng.pinduoduo.aop_defensor.l.y(list, i)) == null) {
            return null;
        }
        skuItem.realPos = i;
        return skuItem;
    }

    private void y(int i, SkuItem skuItem) {
        if (skuItem.status == 1) {
            this.u = i;
        }
        com.xunmeng.pinduoduo.aop_defensor.l.C(this.t, i, skuItem);
    }

    @Override // com.xunmeng.pinduoduo.util.impr.ITrack
    public List<Trackable> findTrackables(List<Integer> list) {
        if (list != null && com.xunmeng.pinduoduo.aop_defensor.l.u(list) != 0) {
            ArrayList arrayList = new ArrayList();
            Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(list);
            while (V.hasNext()) {
                arrayList.add(new com.xunmeng.pinduoduo.sku_checkout.h.a((SkuItem) com.xunmeng.pinduoduo.aop_defensor.l.y(this.t, com.xunmeng.pinduoduo.aop_defensor.p.b((Integer) V.next()))));
            }
            return arrayList;
        }
        return null;
    }

    @Override // android.support.v7.widget.RecyclerView.Adapter
    public int getItemCount() {
        return com.xunmeng.pinduoduo.aop_defensor.l.u(this.t);
    }

    @Override // android.support.v7.widget.RecyclerView.Adapter
    public int getItemViewType(int i) {
        if (com.xunmeng.pinduoduo.aop_defensor.l.u(this.t) > 6) {
            return 2;
        }
        return 1;
    }

    @Override // android.support.v7.widget.RecyclerView.Adapter
    /* renamed from: l */
    public a onCreateViewHolder(ViewGroup viewGroup, int i) {
        if (viewGroup == null) {
            return null;
        }
        if (this.s == null) {
            this.s = LayoutInflater.from(viewGroup.getContext());
        }
        return new a(this.s.inflate(R.layout.pdd_res_0x7f0c0514, viewGroup, false), this.w, i);
    }

    @Override // android.support.v7.widget.RecyclerView.Adapter
    /* renamed from: m */
    public void onBindViewHolder(a aVar, int i) {
        if (i >= 0 && i < com.xunmeng.pinduoduo.aop_defensor.l.u(this.t)) {
            this.v = (SkuItem) com.xunmeng.pinduoduo.aop_defensor.l.y(this.t, i);
        }
        aVar.c(this.v, this.b);
    }

    public void n(List<SkuItem> list) {
        SkuItem skuItem;
        if (list == null || list.isEmpty() || !this.w.ai()) {
            return;
        }
        this.t.clear();
        this.u = -1;
        int i = 0;
        if (com.xunmeng.pinduoduo.aop_defensor.l.u(list) <= 3) {
            this.t.addAll(list);
            while (i < com.xunmeng.pinduoduo.aop_defensor.l.u(this.t)) {
                ((SkuItem) com.xunmeng.pinduoduo.aop_defensor.l.y(this.t, i)).realPos = i;
                i++;
            }
        } else {
            int u = com.xunmeng.pinduoduo.aop_defensor.l.u(list);
            int max = Math.max(3, (u + 1) / 2);
            while (i < max) {
                int i2 = i * 2;
                y(i2, z(list, i));
                int i3 = i2 + 1;
                int i4 = max + i;
                if (i4 < u) {
                    skuItem = z(list, i4);
                } else {
                    skuItem = new SkuItem("sku_item_place_holder_invisible");
                }
                y(i3, skuItem);
                i++;
            }
        }
        notifyDataSetChanged();
    }

    public int o(SkuItem skuItem) {
        if (skuItem == null) {
            return -1;
        }
        return this.t.indexOf(skuItem);
    }

    public Map<String, EasyTransitionOptions.ViewAttrs> p() {
        HashMap hashMap = new HashMap(12);
        RecyclerView.LayoutManager layoutManager = this.f;
        if (layoutManager instanceof GridLayoutManager) {
            GridLayoutManager gridLayoutManager = (GridLayoutManager) layoutManager;
            int findLastVisibleItemPosition = gridLayoutManager.findLastVisibleItemPosition();
            for (int findFirstVisibleItemPosition = gridLayoutManager.findFirstVisibleItemPosition(); findFirstVisibleItemPosition <= findLastVisibleItemPosition; findFirstVisibleItemPosition++) {
                View findViewByPosition = gridLayoutManager.findViewByPosition(findFirstVisibleItemPosition);
                if (findViewByPosition != null) {
                    View findViewById = findViewByPosition.findViewById(R.id.pdd_res_0x7f090034);
                    TextView textView = (TextView) findViewByPosition.findViewById(R.id.tv_content);
                    if (findViewById != null && textView != null) {
                        String charSequence = textView.getText().toString();
                        if (!TextUtils.isEmpty(charSequence)) {
                            com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, charSequence, (EasyTransitionOptions.ViewAttrs) com.xunmeng.pinduoduo.aop_defensor.l.z(EasyTransitionOptions.a(findViewById), 0));
                        }
                    }
                }
            }
        }
        return hashMap;
    }

    public void q(RecyclerView recyclerView) {
        int left;
        if (this.u >= 0 && e) {
            RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
            if (layoutManager instanceof LinearLayoutManager) {
                LinearLayoutManager linearLayoutManager = (LinearLayoutManager) layoutManager;
                if (this.u >= linearLayoutManager.findFirstVisibleItemPosition() && this.u <= linearLayoutManager.findLastVisibleItemPosition()) {
                    int findFirstVisibleItemPosition = this.u - linearLayoutManager.findFirstVisibleItemPosition();
                    if (findFirstVisibleItemPosition < linearLayoutManager.getChildCount()) {
                        View childAt = linearLayoutManager.getChildAt(findFirstVisibleItemPosition);
                        if (childAt == null) {
                            left = 0;
                        } else {
                            left = childAt.getLeft() - linearLayoutManager.getPaddingLeft();
                        }
                        recyclerView.scrollBy(left - ScreenUtil.dip2px(30.0f), 0);
                    }
                } else {
                    linearLayoutManager.scrollToPositionWithOffset(this.u, ScreenUtil.dip2px(30.0f));
                }
            }
        }
        e = false;
        this.u = -1;
    }

    @Override // com.xunmeng.pinduoduo.util.impr.ITrack
    public void track(List<Trackable> list) {
        if (list != null && com.xunmeng.pinduoduo.aop_defensor.l.u(list) != 0) {
            Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(list);
            while (V.hasNext()) {
                Trackable trackable = (Trackable) V.next();
                if (trackable instanceof com.xunmeng.pinduoduo.sku.g.a) {
                    ((com.xunmeng.pinduoduo.sku.g.a) trackable).a(this.c);
                }
            }
        }
    }

    public e(Context context, com.xunmeng.pinduoduo.sku.l.a aVar, RecyclerView.LayoutManager layoutManager, com.xunmeng.pinduoduo.sku.b.a aVar2) {
        this.c = context;
        this.w = aVar;
        this.f = layoutManager;
        this.b = aVar2;
        this.j = com.xunmeng.pinduoduo.sku.n.k.z(this.c);
    }

    @Override // com.xunmeng.pinduoduo.util.impr.ITrack
    public void trackEnd(List list) {
        com.xunmeng.pinduoduo.util.impr.b.a(this, list);
    }
}
