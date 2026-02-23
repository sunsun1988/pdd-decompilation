package com.xunmeng.pinduoduo.sku_checkout.a;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.TextPaint;
import android.text.TextUtils;
import android.text.style.ForegroundColorSpan;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.TextView;
import com.xunmeng.pinduoduo.amui.flexibleview.FlexibleTextView;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.basekit.util.SourceReFormat;
import com.xunmeng.pinduoduo.common.track.EventTrackSafetyUtils;
import com.xunmeng.pinduoduo.glide.GlideUtils;
import com.xunmeng.pinduoduo.sku_service.sku.SkuItem;
import java.util.List;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class c extends BaseAdapter {

    /* renamed from: a  reason: collision with root package name */
    public static com.android.efix.a f21043a;
    public boolean b;
    private final Context f;
    private List<SkuItem> g;
    private final com.xunmeng.pinduoduo.sku.l.a h;
    private SpannableString i;
    private boolean j;
    private final boolean k;
    private final boolean l;
    private int m;
    private int n;

    public c(Context context, com.xunmeng.pinduoduo.sku.l.a aVar) {
        this(context, aVar, false);
    }

    private void o() {
        if (com.android.efix.d.c(new Object[0], this, f21043a, false, 12271).f1422a) {
            return;
        }
        int i = this.m;
        if (i != -1 && i != 1 && i != 2) {
            this.n = 14;
            return;
        }
        List<SkuItem> list = this.g;
        if (list != null && com.xunmeng.pinduoduo.aop_defensor.l.u(list) > 0) {
            this.n = ((SkuItem) com.xunmeng.pinduoduo.aop_defensor.l.y(this.g, 0)).fontSize;
        }
    }

    private void p(View view, a aVar, SkuItem skuItem) {
        int i;
        if (com.android.efix.d.c(new Object[]{view, aVar, skuItem}, this, f21043a, false, 12279).f1422a) {
            return;
        }
        if (this.j && aVar.b != null) {
            GlideUtils.with(view.getContext()).imageCDNParams(GlideUtils.ImageCDNParams.HALF_SCREEN).transform(new com.xunmeng.android_ui.transforms.c(view.getContext(), 83886080)).load(this.h.af(skuItem)).into(aVar.b);
            i = 30;
        } else {
            i = 0;
        }
        aVar.c.setTextSize(1, this.n);
        int i2 = skuItem.status;
        SpannableStringBuilder v = v(view, aVar, skuItem, i2);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        CharSequence u = u(aVar, skuItem, i2);
        CharSequence j = com.xunmeng.pinduoduo.sku_checkout.i.e.j(false, aVar.c, skuItem, this.n);
        spannableStringBuilder.append(u);
        int displayWidthV2 = ((ScreenUtil.getDisplayWidthV2(this.f) - (ScreenUtil.dip2px(12.0f) * 2)) - (ScreenUtil.dip2px(12.0f) * 2)) - ScreenUtil.dip2px(i);
        q(displayWidthV2, aVar, v, spannableStringBuilder, j, skuItem);
        com.xunmeng.pinduoduo.aop_defensor.l.O(aVar.c, new SpannableStringBuilder().append((CharSequence) v).append((CharSequence) spannableStringBuilder));
        r(displayWidthV2, aVar, v, spannableStringBuilder);
        t(aVar, skuItem, i2);
        s(aVar, skuItem);
    }

    private void q(int i, a aVar, SpannableStringBuilder spannableStringBuilder, SpannableStringBuilder spannableStringBuilder2, CharSequence charSequence, SkuItem skuItem) {
        if (com.android.efix.d.c(new Object[]{new Integer(i), aVar, spannableStringBuilder, spannableStringBuilder2, charSequence, skuItem}, this, f21043a, false, 12282).f1422a) {
            return;
        }
        if (!com.xunmeng.pinduoduo.aop_defensor.l.R("hot_sku_sold_quantity", skuItem.suffixType) && !com.xunmeng.pinduoduo.aop_defensor.l.R("global_min_price", skuItem.suffixType) && !com.xunmeng.pinduoduo.aop_defensor.l.R("hot_sale_sku_max_user_choose", skuItem.suffixType)) {
            spannableStringBuilder2.append(charSequence);
        } else if (this.k) {
            float lineWidth = com.xunmeng.pinduoduo.sku_checkout.i.e.h(aVar.c.getPaint(), spannableStringBuilder2, Integer.MAX_VALUE).getLineWidth(0);
            TextPaint paint = aVar.c.getPaint();
            if (lineWidth + com.xunmeng.pinduoduo.sku_checkout.i.e.h(paint, "  " + ((Object) charSequence), Integer.MAX_VALUE).getLineWidth(0) + com.xunmeng.pinduoduo.sku_checkout.i.e.h(aVar.c.getPaint(), spannableStringBuilder, Integer.MAX_VALUE).getLineWidth(0) < i) {
                spannableStringBuilder2.append("  ");
                spannableStringBuilder2.append(charSequence);
            }
        }
    }

    private void r(int i, a aVar, SpannableStringBuilder spannableStringBuilder, SpannableStringBuilder spannableStringBuilder2) {
        if (!com.android.efix.d.c(new Object[]{new Integer(i), aVar, spannableStringBuilder, spannableStringBuilder2}, this, f21043a, false, 12286).f1422a && com.xunmeng.pinduoduo.sku_checkout.i.a.az() && !TextUtils.isEmpty(spannableStringBuilder2)) {
            int lineEnd = com.xunmeng.pinduoduo.sku_checkout.i.e.h(aVar.c.getPaint(), spannableStringBuilder, (int) ((i - com.xunmeng.pinduoduo.sku_checkout.i.e.h(aVar.c.getPaint(), spannableStringBuilder2, Integer.MAX_VALUE).getLineWidth(0)) - com.xunmeng.pinduoduo.sku_checkout.i.e.h(aVar.c.getPaint(), "...", Integer.MAX_VALUE).getLineWidth(0))).getLineEnd(0);
            if (lineEnd < spannableStringBuilder.length()) {
                com.xunmeng.pinduoduo.aop_defensor.l.O(aVar.c, spannableStringBuilder.delete(lineEnd, spannableStringBuilder.length()).append("...").append((CharSequence) spannableStringBuilder2));
            }
        }
    }

    private void s(a aVar, SkuItem skuItem) {
        if (!com.android.efix.d.c(new Object[]{aVar, skuItem}, this, f21043a, false, 12288).f1422a && this.l && com.xunmeng.pinduoduo.util.x.a(aVar.c.getContext()) && !TextUtils.isEmpty(skuItem.pageElSn) && skuItem.trackExtraInfo != null) {
            EventTrackSafetyUtils.with(aVar.c.getContext()).pageElSn(com.xunmeng.pinduoduo.basekit.commonutil.b.a(skuItem.pageElSn)).append(com.xunmeng.pinduoduo.sku_checkout.i.e.k(skuItem.trackExtraInfo)).impr().track();
        }
    }

    private void t(a aVar, final SkuItem skuItem, final int i) {
        if (com.android.efix.d.c(new Object[]{aVar, skuItem, new Integer(i)}, this, f21043a, false, 12290).f1422a) {
            return;
        }
        aVar.c.setOnClickListener(new View.OnClickListener(this, skuItem, i) { // from class: com.xunmeng.pinduoduo.sku_checkout.a.d

            /* renamed from: a  reason: collision with root package name */
            private final c f21045a;
            private final SkuItem b;
            private final int c;

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                this.f21045a.e(this.b, this.c, view);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f21045a = this;
                this.b = skuItem;
                this.c = i;
            }
        });
    }

    private CharSequence u(a aVar, SkuItem skuItem, int i) {
        String str;
        long j;
        com.android.efix.e c = com.android.efix.d.c(new Object[]{aVar, skuItem, new Integer(i)}, this, f21043a, false, 12314);
        if (c.f1422a) {
            return (CharSequence) c.b;
        }
        if (com.xunmeng.pinduoduo.sku_checkout.i.a.ae() && this.b && skuItem.skuPrice > 0) {
            if (skuItem.status == 1 && skuItem.afterDiscountPrice > 0) {
                j = skuItem.afterDiscountPrice;
            } else {
                j = skuItem.skuPrice;
            }
            str = com.pushsdk.a.d + "¥" + SourceReFormat.regularFormatPrice(j);
        } else {
            str = com.pushsdk.a.d;
        }
        if (TextUtils.isEmpty(str)) {
            return com.pushsdk.a.d;
        }
        SpannableString spannableString = new SpannableString(" " + str);
        spannableString.setSpan(new com.xunmeng.pinduoduo.widget.o(ScreenUtil.dip2px(3.0f)), 0, 1, 33);
        if (i == 0) {
            spannableString.setSpan(new ForegroundColorSpan(-6513508), 0, spannableString.length(), 33);
        }
        aVar.c.setMovementMethod(com.xunmeng.pinduoduo.goods.v.e.a());
        return spannableString;
    }

    public void c(List<SkuItem> list, int i) {
        if (com.android.efix.d.c(new Object[]{list, new Integer(i)}, this, f21043a, false, 12269).f1422a) {
            return;
        }
        this.g = list;
        this.m = i;
        o();
        notifyDataSetChanged();
    }

    @Override // android.widget.Adapter
    /* renamed from: d */
    public SkuItem getItem(int i) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{new Integer(i)}, this, f21043a, false, 12274);
        if (c.f1422a) {
            return (SkuItem) c.b;
        }
        List<SkuItem> list = this.g;
        if (list != null) {
            return (SkuItem) com.xunmeng.pinduoduo.aop_defensor.l.y(list, i);
        }
        return null;
    }

    @Override // android.widget.Adapter
    public int getCount() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, f21043a, false, 12272);
        if (c.f1422a) {
            return ((Integer) c.b).intValue();
        }
        List<SkuItem> list = this.g;
        if (list == null) {
            return 0;
        }
        return com.xunmeng.pinduoduo.aop_defensor.l.u(list);
    }

    @Override // android.widget.Adapter
    public View getView(int i, View view, ViewGroup viewGroup) {
        a aVar;
        int i2;
        com.android.efix.e c = com.android.efix.d.c(new Object[]{new Integer(i), view, viewGroup}, this, f21043a, false, 12276);
        if (c.f1422a) {
            return (View) c.b;
        }
        if (view == null) {
            LayoutInflater from = LayoutInflater.from(this.f);
            if (this.j) {
                i2 = R.layout.pdd_res_0x7f0c0515;
            } else {
                i2 = R.layout.pdd_res_0x7f0c0516;
            }
            view = from.inflate(i2, (ViewGroup) null);
            aVar = new a();
            aVar.c = (TextView) view.findViewById(R.id.pdd_res_0x7f0918f7);
            aVar.d = aVar.c.getBackground();
            aVar.e = aVar.c.getTextColors();
            aVar.b = (ImageView) view.findViewById(R.id.pdd_res_0x7f090afd);
            view.setTag(aVar);
        } else {
            aVar = (a) view.getTag();
            aVar.f(this.j);
        }
        SkuItem item = getItem(i);
        if (item == null) {
            return view;
        }
        p(view, aVar, item);
        return view;
    }

    private SpannableStringBuilder v(View view, a aVar, SkuItem skuItem, int i) {
        String str;
        int i2;
        int i3;
        com.android.efix.e c = com.android.efix.d.c(new Object[]{view, aVar, skuItem, new Integer(i)}, this, f21043a, false, 12318);
        if (c.f1422a) {
            return (SpannableStringBuilder) c.b;
        }
        if (skuItem.isHotItem) {
            str = "  " + skuItem.displayDesc;
        } else {
            str = skuItem.displayDesc;
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str);
        if (i != 0) {
            if (i != 1) {
                if (i == 2 || i == 3) {
                    aVar.c.setSelected(false);
                    if (!this.j) {
                        if (Build.VERSION.SDK_INT >= 16) {
                            aVar.c.setBackground(android.support.v7.a.a.a.b(this.f, R.drawable.pdd_res_0x7f0703f8));
                        } else {
                            aVar.c.setBackgroundDrawable(android.support.v7.a.a.a.b(this.f, R.drawable.pdd_res_0x7f0703f8));
                        }
                        aVar.c.setTextColor(android.support.v7.a.a.a.a(this.f, R.color.pdd_res_0x7f0601f6));
                    } else {
                        aVar.c.setEnabled(false);
                    }
                }
                i2 = R.drawable.pdd_res_0x7f0703ff;
                i3 = R.drawable.pdd_res_0x7f0703ff;
            } else {
                aVar.c.setSelected(true);
                if (this.j && (aVar.c instanceof FlexibleTextView)) {
                    ((FlexibleTextView) aVar.c).getRender().aJ(-1);
                    ((FlexibleTextView) aVar.c).getRender().V(-3858924);
                }
                i2 = R.drawable.pdd_res_0x7f070405;
                i3 = R.drawable.pdd_res_0x7f070406;
            }
        } else {
            aVar.c.setSelected(false);
            i2 = R.drawable.pdd_res_0x7f070401;
            i3 = R.drawable.pdd_res_0x7f070402;
        }
        if (skuItem.isHotItem) {
            spannableStringBuilder.setSpan(new com.xunmeng.pinduoduo.sku.view.f(view.getContext(), i2, i3, ScreenUtil.dip2px(9.0f), ScreenUtil.dip2px(11.0f), null), 0, 1, 33);
            spannableStringBuilder.setSpan(new com.xunmeng.pinduoduo.widget.o(ScreenUtil.dip2px(4.0f)), 1, 2, 33);
            aVar.c.setMovementMethod(com.xunmeng.pinduoduo.goods.v.e.a());
        } else {
            aVar.c.setMovementMethod(null);
        }
        return spannableStringBuilder;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void e(SkuItem skuItem, int i, View view) {
        if (this.h != null) {
            if (skuItem.isHotItem) {
                EventTrackSafetyUtils.with(view.getContext()).pageElSn(4699537).append("spec_text", skuItem.desc).click().track();
            }
            if (this.l && com.xunmeng.pinduoduo.util.x.a(view.getContext()) && !TextUtils.isEmpty(skuItem.pageElSn) && skuItem.trackExtraInfo != null) {
                EventTrackSafetyUtils.with(view.getContext()).pageElSn(com.xunmeng.pinduoduo.basekit.commonutil.b.a(skuItem.pageElSn)).append(com.xunmeng.pinduoduo.sku_checkout.i.e.k(skuItem.trackExtraInfo)).click().track();
            }
            com.xunmeng.pinduoduo.sku.n.k.x(this.f, this.h, skuItem, this.i, i);
        }
    }

    public c(Context context, com.xunmeng.pinduoduo.sku.l.a aVar, boolean z) {
        this.k = com.xunmeng.pinduoduo.sku_checkout.i.a.be();
        this.l = com.xunmeng.pinduoduo.sku_checkout.i.a.bf();
        this.m = 0;
        this.n = 14;
        this.f = context;
        this.h = aVar;
        this.i = com.xunmeng.pinduoduo.sku.n.k.z(context);
        this.j = z;
    }

    @Override // android.widget.Adapter
    public long getItemId(int i) {
        return i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: Pdd */
    /* loaded from: classes5.dex */
    public static class a {

        /* renamed from: a  reason: collision with root package name */
        public static com.android.efix.a f21044a;
        public ImageView b;
        public TextView c;
        public Drawable d;
        public ColorStateList e;

        public void f(boolean z) {
            if (com.android.efix.d.c(new Object[]{new Byte(z ? (byte) 1 : (byte) 0)}, this, f21044a, false, 12253).f1422a) {
                return;
            }
            if (!z) {
                if (Build.VERSION.SDK_INT >= 16) {
                    this.c.setBackground(this.d);
                } else {
                    this.c.setBackgroundDrawable(this.d);
                }
                this.c.setTextColor(this.e);
                return;
            }
            this.c.setEnabled(true);
            TextView textView = this.c;
            if (textView instanceof FlexibleTextView) {
                ((FlexibleTextView) textView).getRender().aJ(-15395562);
                ((FlexibleTextView) this.c).getRender().V(-69650);
            }
        }

        private a() {
        }
    }
}
