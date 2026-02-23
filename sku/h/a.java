package com.xunmeng.pinduoduo.sku.h;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.support.v7.widget.GridLayoutManager;
import android.support.v7.widget.LinearLayoutManager;
import android.support.v7.widget.RecyclerView;
import android.text.SpannableString;
import android.text.TextUtils;
import android.text.style.ForegroundColorSpan;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.bumptech.glide.load.engine.DiskCacheStrategy;
import com.makeramen.roundedimageview.RoundedImageView;
import com.xunmeng.pinduoduo.aop_defensor.i;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.aop_defensor.p;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.basekit.util.SourceReFormat;
import com.xunmeng.pinduoduo.common.track.EventTrackSafetyUtils;
import com.xunmeng.pinduoduo.drag.EasyTransitionOptions;
import com.xunmeng.pinduoduo.glide.GlideUtils;
import com.xunmeng.pinduoduo.goods.v.e;
import com.xunmeng.pinduoduo.goods.widget.AutoScaleTextViewV2;
import com.xunmeng.pinduoduo.sku.h.a;
import com.xunmeng.pinduoduo.sku.n.k;
import com.xunmeng.pinduoduo.sku.n.w;
import com.xunmeng.pinduoduo.sku.view.f;
import com.xunmeng.pinduoduo.sku_service.sku.SkuItem;
import com.xunmeng.pinduoduo.util.ImString;
import com.xunmeng.pinduoduo.util.aa;
import com.xunmeng.pinduoduo.util.impr.ITrack;
import com.xunmeng.pinduoduo.util.impr.Trackable;
import com.xunmeng.pinduoduo.widget.o;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class a extends RecyclerView.Adapter<C0856a> implements ITrack {
    public static boolean c;

    /* renamed from: a  reason: collision with root package name */
    public Context f20922a;
    public boolean b;
    public SpannableString g;
    private LayoutInflater n;
    private SkuItem q;
    private com.xunmeng.pinduoduo.sku.l.a r;
    private RecyclerView.LayoutManager s;
    private List<SkuItem> o = new ArrayList();
    private int p = -1;
    public boolean f = com.xunmeng.pinduoduo.sku.a.a.b();
    public int d = ScreenUtil.dip2px(com.xunmeng.pinduoduo.sku.a.c.a());
    public int e = ScreenUtil.dip2px(com.xunmeng.pinduoduo.sku.a.c.d());

    /* compiled from: Pdd */
    /* renamed from: com.xunmeng.pinduoduo.sku.h.a$a  reason: collision with other inner class name */
    /* loaded from: classes5.dex */
    public class C0856a extends RecyclerView.ViewHolder {
        private com.xunmeng.pinduoduo.sku.l.a e;
        private AutoScaleTextViewV2 f;
        private RoundedImageView g;
        private RoundedImageView h;
        private FrameLayout i;
        private ColorStateList j;
        private Drawable k;
        private int l;

        C0856a(View view, com.xunmeng.pinduoduo.sku.l.a aVar, int i) {
            super(view);
            float f;
            int dip2px;
            float f2;
            int dip2px2;
            int i2;
            if (com.xunmeng.pinduoduo.sku.n.c.m()) {
                f = 1.221f;
            } else {
                f = 1.173f;
            }
            if (i == 1) {
                dip2px = (ScreenUtil.getDisplayWidth() - ScreenUtil.dip2px(45.0f)) / 3;
                dip2px2 = (int) (dip2px * f);
            } else {
                dip2px = ScreenUtil.dip2px(104.0f);
                if (com.xunmeng.pinduoduo.sku.n.c.m()) {
                    f2 = 127.0f;
                } else {
                    f2 = 122.0f;
                }
                dip2px2 = ScreenUtil.dip2px(f2);
            }
            this.l = dip2px;
            view.getLayoutParams().width = dip2px;
            view.getLayoutParams().height = dip2px2;
            AutoScaleTextViewV2 autoScaleTextViewV2 = (AutoScaleTextViewV2) view.findViewById(R.id.tv_content);
            this.f = autoScaleTextViewV2;
            this.j = autoScaleTextViewV2.getTextColors();
            this.k = this.f.getBackground();
            RoundedImageView roundedImageView = (RoundedImageView) view.findViewById(R.id.pdd_res_0x7f090034);
            this.g = roundedImageView;
            roundedImageView.getLayoutParams().width = dip2px;
            this.g.getLayoutParams().height = dip2px;
            this.h = (RoundedImageView) view.findViewById(R.id.pdd_res_0x7f090c11);
            this.i = (FrameLayout) view.findViewById(R.id.pdd_res_0x7f091556);
            this.e = aVar;
            if (com.xunmeng.pinduoduo.sku.n.c.m()) {
                this.f.getLayoutParams().height = ScreenUtil.dip2px(34.0f);
            }
            if (a.this.f) {
                ViewGroup.LayoutParams layoutParams = this.f.getLayoutParams();
                if (com.xunmeng.pinduoduo.sku.n.c.m()) {
                    i2 = a.this.e;
                } else {
                    i2 = a.this.d;
                }
                layoutParams.height = i2;
            }
            if (com.xunmeng.pinduoduo.sku.n.c.m()) {
                com.xunmeng.pinduoduo.sku.n.c.l(this.f, 16.0f);
                this.f.setMinTextSize(ScreenUtil.dip2px(13.0f));
            }
        }

        private void m() {
            l.T(this.itemView, 0);
            this.f.setVisibility(0);
            this.g.setVisibility(0);
            this.h.setVisibility(0);
            this.i.setVisibility(8);
            if (Build.VERSION.SDK_INT >= 16) {
                this.f.setBackground(this.k);
            } else {
                this.f.setBackgroundDrawable(this.k);
            }
            this.f.setTextColor(this.j);
        }

        public void b(final SkuItem skuItem) {
            com.xunmeng.pinduoduo.sku.l.a aVar;
            SpannableString spannableString;
            String str;
            int i;
            int i2;
            int i3;
            int i4;
            if (skuItem == null || (aVar = this.e) == null || !aVar.ai()) {
                return;
            }
            if (l.R("sku_item_place_holder_invisible", skuItem.desc)) {
                l.T(this.itemView, 4);
                return;
            }
            m();
            String af = this.e.af(skuItem);
            if (af != null) {
                GlideUtils.with(this.itemView.getContext()).isWebp(true).placeholder(this.g.getDrawable()).hd(true).width(ScreenUtil.getDisplayWidth(this.itemView.getContext()) / 3).quality(GlideUtils.ImageQuality.HALF).diskCache(DiskCacheStrategy.ALL).transform(new com.xunmeng.android_ui.transforms.c(this.itemView.getContext(), 83886080)).load(af).into(this.g);
            }
            String str2 = "  ";
            if (com.xunmeng.pinduoduo.sku.a.a.k()) {
                if (!skuItem.isHotItem) {
                    str2 = com.pushsdk.a.d;
                }
                spannableString = new SpannableString(str2);
            } else {
                if (skuItem.isHotItem) {
                    str = "  " + skuItem.desc;
                } else {
                    str = skuItem.desc;
                }
                spannableString = new SpannableString(str);
            }
            final int i5 = skuItem.status;
            if (i5 != 0) {
                if (i5 != 1) {
                    if (i5 == 2) {
                        this.i.setVisibility(0);
                        this.h.setVisibility(8);
                        if (Build.VERSION.SDK_INT >= 16) {
                            this.f.setBackground(android.support.v7.a.a.a.b(a.this.f20922a, R.drawable.pdd_res_0x7f0703f9));
                        } else {
                            this.f.setBackgroundDrawable(android.support.v7.a.a.a.b(a.this.f20922a, R.drawable.pdd_res_0x7f0703f9));
                        }
                        this.f.setTextColor(android.support.v7.a.a.a.a(a.this.f20922a, R.color.pdd_res_0x7f0601f6));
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
            View.OnClickListener onClickListener = new View.OnClickListener(this, skuItem, i5) { // from class: com.xunmeng.pinduoduo.sku.h.b

                /* renamed from: a  reason: collision with root package name */
                private final a.C0856a f20924a;
                private final SkuItem b;
                private final int c;

                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    this.f20924a.d(this.b, this.c, view);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f20924a = this;
                    this.b = skuItem;
                    this.c = i5;
                }
            };
            if (skuItem.isHotItem) {
                i3 = 33;
                spannableString.setSpan(new f(this.itemView.getContext(), i, i2, ScreenUtil.dip2px(9.0f), ScreenUtil.dip2px(11.0f), null), 0, 1, 33);
                spannableString.setSpan(new o(ScreenUtil.dip2px(3.0f)), 1, 2, 33);
            } else {
                i3 = 33;
            }
            this.f.setText(spannableString);
            if (com.xunmeng.pinduoduo.sku.a.a.k()) {
                if (!a.this.b || skuItem.skuPrice <= 0) {
                    this.f.setTextSize(1, 13.0f);
                    this.f.append(skuItem.desc);
                } else {
                    SpannableString spannableString2 = new SpannableString(" ¥" + SourceReFormat.regularFormatPrice(skuItem.skuPrice));
                    spannableString2.setSpan(new o(ScreenUtil.dip2px(8.0f)), 0, 1, i3);
                    if (i5 == 0) {
                        spannableString2.setSpan(new ForegroundColorSpan(-6513508), 0, spannableString2.length(), i3);
                    }
                    this.f.setMovementMethod(e.a());
                    String str3 = skuItem.desc + ((Object) spannableString2);
                    if (skuItem.isHotItem) {
                        i4 = ScreenUtil.dip2px(2.0f) + 27 + ScreenUtil.dip2px(8.0f);
                    } else {
                        i4 = 0;
                    }
                    int dip2px = (this.l - ScreenUtil.dip2px(8.0f)) - i4;
                    if (w.b(str3, this.f, dip2px) == l.m(str3)) {
                        this.f.setTextSize(1, 13.0f);
                        this.f.append(str3);
                    } else {
                        this.f.setTextSize(1, 11.0f);
                        int b = w.b(str3, this.f, dip2px);
                        this.f.append(i.b(str3, 0, b) + "\n");
                        this.f.append(w.a(i.a(str3, b), this.f, this.l - ScreenUtil.dip2px(8.0f), spannableString2.length()));
                    }
                }
            }
            this.g.setClickable(false);
            this.g.setFocusable(false);
            this.f.setFocusable(false);
            this.f.setClickable(false);
            this.itemView.setOnClickListener(onClickListener);
            this.itemView.setContentDescription(spannableString);
            if (com.xunmeng.pinduoduo.sku.a.b.j()) {
                this.f.setOnClickListener(onClickListener);
            }
            this.h.setContentDescription(ImString.getString((int) R.string.app_sku_browse_large_image));
            if (Build.VERSION.SDK_INT >= 16) {
                this.h.setImportantForAccessibility(2);
            }
            this.h.setOnClickListener(new View.OnClickListener(this, skuItem) { // from class: com.xunmeng.pinduoduo.sku.h.c

                /* renamed from: a  reason: collision with root package name */
                private final a.C0856a f20925a;
                private final SkuItem b;

                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    this.f20925a.c(this.b, view);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f20925a = this;
                    this.b = skuItem;
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public final /* synthetic */ void c(SkuItem skuItem, View view) {
            EventTrackSafetyUtils.with(this.itemView.getContext()).pageElSn(432196).pageSection("sku_selector").pageElement("show_mode_btn").appendSafely("idx", (Object) Integer.valueOf(skuItem.realPos)).click().track();
            this.e.ah(a.this.l(), skuItem);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public final /* synthetic */ void d(SkuItem skuItem, int i, View view) {
            if (aa.a()) {
                return;
            }
            if (skuItem.isHotItem) {
                EventTrackSafetyUtils.with(view.getContext()).pageElSn(4699537).append("spec_text", skuItem.desc).click().track();
            }
            k.x(a.this.f20922a, this.e, skuItem, a.this.g, i);
        }
    }

    private SkuItem u(List<SkuItem> list, int i) {
        SkuItem skuItem;
        if (list == null || list.isEmpty() || i < 0 || i > l.u(list) || (skuItem = (SkuItem) l.y(list, i)) == null) {
            return null;
        }
        skuItem.realPos = i;
        return skuItem;
    }

    private void t(int i, SkuItem skuItem) {
        if (skuItem.status == 1) {
            this.p = i;
        }
        l.C(this.o, i, skuItem);
    }

    @Override // com.xunmeng.pinduoduo.util.impr.ITrack
    public List<Trackable> findTrackables(List<Integer> list) {
        if (list != null && l.u(list) != 0) {
            ArrayList arrayList = new ArrayList();
            Iterator V = l.V(list);
            while (V.hasNext()) {
                arrayList.add(new com.xunmeng.pinduoduo.sku.g.b((SkuItem) l.y(this.o, p.b((Integer) V.next()))));
            }
            return arrayList;
        }
        return null;
    }

    @Override // android.support.v7.widget.RecyclerView.Adapter
    public int getItemCount() {
        return l.u(this.o);
    }

    @Override // android.support.v7.widget.RecyclerView.Adapter
    public int getItemViewType(int i) {
        if (l.u(this.o) > 6) {
            return 2;
        }
        return 1;
    }

    @Override // android.support.v7.widget.RecyclerView.Adapter
    /* renamed from: h */
    public C0856a onCreateViewHolder(ViewGroup viewGroup, int i) {
        if (viewGroup == null) {
            return null;
        }
        if (this.n == null) {
            this.n = LayoutInflater.from(viewGroup.getContext());
        }
        return new C0856a(this.n.inflate(R.layout.pdd_res_0x7f0c0545, viewGroup, false), this.r, i);
    }

    @Override // android.support.v7.widget.RecyclerView.Adapter
    /* renamed from: i */
    public void onBindViewHolder(C0856a c0856a, int i) {
        if (i >= 0 && i < l.u(this.o)) {
            this.q = (SkuItem) l.y(this.o, i);
        }
        c0856a.b(this.q);
    }

    public void j(List<SkuItem> list) {
        SkuItem skuItem;
        if (list == null || list.isEmpty() || !this.r.ai()) {
            return;
        }
        this.o.clear();
        this.p = -1;
        int i = 0;
        if (l.u(list) <= 3) {
            this.o.addAll(list);
            while (i < l.u(this.o)) {
                ((SkuItem) l.y(this.o, i)).realPos = i;
                i++;
            }
        } else if (l.u(list) == 4) {
            t(0, u(list, 0));
            t(1, u(list, 3));
            t(2, u(list, 1));
            t(3, new SkuItem("sku_item_place_holder_invisible"));
            t(4, u(list, 2));
        } else {
            int u = l.u(list);
            int i2 = (u + 1) / 2;
            while (i < i2) {
                int i3 = i * 2;
                t(i3, u(list, i));
                int i4 = i3 + 1;
                int i5 = i2 + i;
                if (i5 < u) {
                    skuItem = u(list, i5);
                } else {
                    skuItem = new SkuItem("sku_item_place_holder_invisible");
                }
                t(i4, skuItem);
                i++;
            }
        }
        notifyDataSetChanged();
    }

    public int k(SkuItem skuItem) {
        if (skuItem == null) {
            return -1;
        }
        return this.o.indexOf(skuItem);
    }

    public Map<String, EasyTransitionOptions.ViewAttrs> l() {
        HashMap hashMap = new HashMap(12);
        RecyclerView.LayoutManager layoutManager = this.s;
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
                            l.I(hashMap, charSequence, (EasyTransitionOptions.ViewAttrs) l.z(EasyTransitionOptions.a(findViewById), 0));
                        }
                    }
                }
            }
        }
        return hashMap;
    }

    public void m(RecyclerView recyclerView) {
        int left;
        if (this.p >= 0 && c) {
            RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
            if (layoutManager instanceof LinearLayoutManager) {
                LinearLayoutManager linearLayoutManager = (LinearLayoutManager) layoutManager;
                if (this.p >= linearLayoutManager.findFirstVisibleItemPosition() && this.p <= linearLayoutManager.findLastVisibleItemPosition()) {
                    int findFirstVisibleItemPosition = this.p - linearLayoutManager.findFirstVisibleItemPosition();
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
                    linearLayoutManager.scrollToPositionWithOffset(this.p, ScreenUtil.dip2px(30.0f));
                }
            }
        }
        c = false;
        this.p = -1;
    }

    @Override // com.xunmeng.pinduoduo.util.impr.ITrack
    public void track(List<Trackable> list) {
        if (list != null && l.u(list) != 0) {
            Iterator V = l.V(list);
            while (V.hasNext()) {
                Trackable trackable = (Trackable) V.next();
                if (trackable instanceof com.xunmeng.pinduoduo.sku.g.a) {
                    ((com.xunmeng.pinduoduo.sku.g.a) trackable).a(this.f20922a);
                }
            }
        }
    }

    public a(Context context, com.xunmeng.pinduoduo.sku.l.a aVar, RecyclerView.LayoutManager layoutManager) {
        this.f20922a = context;
        this.r = aVar;
        this.s = layoutManager;
        this.g = k.z(this.f20922a);
    }

    @Override // com.xunmeng.pinduoduo.util.impr.ITrack
    public void trackEnd(List list) {
        com.xunmeng.pinduoduo.util.impr.b.a(this, list);
    }
}
