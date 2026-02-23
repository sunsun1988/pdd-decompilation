package com.xunmeng.pinduoduo.sku.view;

import android.content.Context;
import android.os.Handler;
import android.os.Message;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.amui.flexibleview.FlexibleFrameLayout;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.goods.widget.GoodsDetailAvatarsMarquee;
import com.xunmeng.pinduoduo.sku.n.v;
import com.xunmeng.pinduoduo.sku_service.entity.PayButtonContent;
import com.xunmeng.pinduoduo.threadpool.HandlerBuilder;
import com.xunmeng.pinduoduo.threadpool.PddHandler;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class RichCheckView extends FlexibleFrameLayout implements Handler.Callback {

    /* renamed from: a  reason: collision with root package name */
    public static com.android.efix.a f20994a;
    private Context d;
    private LinearLayout e;
    private TextView f;
    private GoodsDetailAvatarsMarquee g;
    private GoodsDetailAvatarsMarquee h;
    private final PddHandler i;
    private final boolean j;
    private final boolean k;
    private final boolean l;
    private boolean m;

    private void n(Context context) {
        if (com.android.efix.d.c(new Object[]{context}, this, f20994a, false, 22917).f1422a) {
            return;
        }
        this.d = context;
        p();
        o();
    }

    private void o() {
        if (com.android.efix.d.c(new Object[0], this, f20994a, false, 22918).f1422a) {
            return;
        }
        TextView q = q(true);
        this.f = q;
        this.e.addView(q, new FrameLayout.LayoutParams(-2, -2));
    }

    private void p() {
        if (com.android.efix.d.c(new Object[0], this, f20994a, false, 22919).f1422a) {
            return;
        }
        this.e = new LinearLayout(this.d);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, ScreenUtil.dip2px(49.0f));
        layoutParams.gravity = 17;
        this.e.setGravity(17);
        this.e.setOrientation(0);
        removeAllViews();
        addView(this.e, layoutParams);
    }

    private TextView q(boolean z) {
        int i;
        com.android.efix.e c = com.android.efix.d.c(new Object[]{new Byte(z ? (byte) 1 : (byte) 0)}, this, f20994a, false, 22922);
        if (c.f1422a) {
            return (TextView) c.b;
        }
        TextView textView = new TextView(this.d);
        textView.setGravity(17);
        textView.setTextColor(getResources().getColor(R.color.pdd_res_0x7f0601f2));
        if (z && this.k) {
            i = 2;
        } else {
            i = 1;
        }
        textView.setMaxLines(i);
        textView.setTextSize(1, 17.0f);
        return textView;
    }

    private int s(List<View> list, List<PayButtonContent> list2) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{list, list2}, this, f20994a, false, 22938);
        if (c.f1422a) {
            return ((Integer) c.b).intValue();
        }
        Iterator V = l.V(list2);
        while (V.hasNext()) {
            PayButtonContent payButtonContent = (PayButtonContent) V.next();
            if (payButtonContent.getDisplayType() == 1) {
                payButtonContent.setMargins(Arrays.asList(0, 0, 4, 3));
            }
        }
        TextView q = q(false);
        q.setLayoutParams(new LinearLayout.LayoutParams(-2, -2));
        SpannableStringBuilder d = v.d(list2, -1, q);
        int k = (int) com.xunmeng.pinduoduo.sku.n.c.k(d, q.getPaint());
        l.O(q, d);
        list.add(q);
        return k;
    }

    private int t(List<View> list, List<String> list2, boolean z) {
        GoodsDetailAvatarsMarquee goodsDetailAvatarsMarquee;
        com.android.efix.e c = com.android.efix.d.c(new Object[]{list, list2, new Byte(z ? (byte) 1 : (byte) 0)}, this, f20994a, false, 22941);
        if (c.f1422a) {
            return ((Integer) c.b).intValue();
        }
        if (l.u(list2) < 3) {
            return 0;
        }
        if (z) {
            if (this.h == null) {
                this.h = w();
            }
            goodsDetailAvatarsMarquee = this.h;
        } else {
            if (this.g == null) {
                this.g = w();
            }
            goodsDetailAvatarsMarquee = this.g;
        }
        boolean v = v(goodsDetailAvatarsMarquee.getAvatars(), list2);
        Logger.logD("RichCheckView", "is same data:" + v, "0");
        if (!v || !u(goodsDetailAvatarsMarquee)) {
            goodsDetailAvatarsMarquee.setData(list2);
            goodsDetailAvatarsMarquee.i();
            goodsDetailAvatarsMarquee.s();
            if (l.u(list2) == 3) {
                goodsDetailAvatarsMarquee.l();
            } else {
                goodsDetailAvatarsMarquee.n();
            }
        }
        int actualWidth = (int) goodsDetailAvatarsMarquee.getActualWidth();
        int dip2px = ScreenUtil.dip2px(0.0f);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(actualWidth, -2);
        layoutParams.leftMargin = dip2px;
        goodsDetailAvatarsMarquee.setLayoutParams(layoutParams);
        list.add(goodsDetailAvatarsMarquee);
        return actualWidth + dip2px;
    }

    private boolean u(GoodsDetailAvatarsMarquee goodsDetailAvatarsMarquee) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{goodsDetailAvatarsMarquee}, this, f20994a, false, 22944);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return (goodsDetailAvatarsMarquee == null || this.e.indexOfChild(goodsDetailAvatarsMarquee) == -1) ? false : true;
    }

    private boolean v(List<String> list, List<String> list2) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{list, list2}, this, f20994a, false, 22945);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        if (l.u(list) != l.u(list2)) {
            return false;
        }
        for (int i = 0; i < l.u(list); i++) {
            if (!TextUtils.isEmpty((CharSequence) l.y(list, i)) && TextUtils.isEmpty((CharSequence) l.y(list2, i)) && !TextUtils.equals((CharSequence) l.y(list, i), (CharSequence) l.y(list2, i))) {
                return false;
            }
        }
        return true;
    }

    private GoodsDetailAvatarsMarquee w() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, f20994a, false, 22946);
        if (c.f1422a) {
            return (GoodsDetailAvatarsMarquee) c.b;
        }
        GoodsDetailAvatarsMarquee goodsDetailAvatarsMarquee = new GoodsDetailAvatarsMarquee(this.d);
        goodsDetailAvatarsMarquee.c = getResources().getColor(R.color.pdd_res_0x7f060351);
        goodsDetailAvatarsMarquee.d = ScreenUtil.dip2px(1.0f);
        goodsDetailAvatarsMarquee.f16239a = ScreenUtil.dip2px(24.0f);
        goodsDetailAvatarsMarquee.f = this.l;
        goodsDetailAvatarsMarquee.h(this.d, null);
        goodsDetailAvatarsMarquee.setAnimationMoveTime(400L);
        return goodsDetailAvatarsMarquee;
    }

    public void b(final boolean z, final CharSequence charSequence, final List<PayButtonContent> list, final List<PayButtonContent> list2, final boolean z2) {
        if (com.android.efix.d.c(new Object[]{new Byte(z ? (byte) 1 : (byte) 0), charSequence, list, list2, new Byte(z2 ? (byte) 1 : (byte) 0)}, this, f20994a, false, 22925).f1422a) {
            return;
        }
        this.i.post("RichCheckView#updateData", new Runnable() { // from class: com.xunmeng.pinduoduo.sku.view.RichCheckView.1

            /* renamed from: a  reason: collision with root package name */
            public static com.android.efix.a f20995a;

            @Override // java.lang.Runnable
            public void run() {
                if (com.android.efix.d.c(new Object[0], this, f20995a, false, 22913).f1422a) {
                    return;
                }
                RichCheckView.this.r(z, charSequence, list, list2, z2);
            }
        });
    }

    public void setPause(boolean z) {
        if (com.android.efix.d.c(new Object[]{new Byte(z ? (byte) 1 : (byte) 0)}, this, f20994a, false, 22948).f1422a) {
            return;
        }
        Logger.logI("RichCheckView", "setPause:" + z, "0");
        if (z) {
            GoodsDetailAvatarsMarquee goodsDetailAvatarsMarquee = this.g;
            if (goodsDetailAvatarsMarquee != null && u(goodsDetailAvatarsMarquee) && this.g.e) {
                this.g.s();
            }
            GoodsDetailAvatarsMarquee goodsDetailAvatarsMarquee2 = this.h;
            if (goodsDetailAvatarsMarquee2 != null && u(goodsDetailAvatarsMarquee2) && this.h.e) {
                this.h.s();
                return;
            }
            return;
        }
        GoodsDetailAvatarsMarquee goodsDetailAvatarsMarquee3 = this.g;
        if (goodsDetailAvatarsMarquee3 != null && u(goodsDetailAvatarsMarquee3) && l.u(this.g.getAvatars()) > 3) {
            this.g.o();
        }
        GoodsDetailAvatarsMarquee goodsDetailAvatarsMarquee4 = this.h;
        if (goodsDetailAvatarsMarquee4 != null && u(goodsDetailAvatarsMarquee4) && l.u(this.h.getAvatars()) > 3) {
            this.h.o();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void r(boolean z, CharSequence charSequence, List<PayButtonContent> list, List<PayButtonContent> list2, boolean z2) {
        CharSequence charSequence2;
        int i;
        boolean z3;
        int i2;
        boolean z4;
        int i3;
        boolean z5;
        boolean z6;
        int i4;
        int i5;
        if (com.android.efix.d.c(new Object[]{new Byte(z ? (byte) 1 : (byte) 0), charSequence, list, list2, new Byte(z2 ? (byte) 1 : (byte) 0)}, this, f20994a, false, 22929).f1422a) {
            return;
        }
        if (charSequence == null) {
            charSequence2 = com.pushsdk.a.d;
        } else {
            charSequence2 = charSequence;
        }
        l.O(this.f, charSequence2);
        if (z && !z2) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        int displayWidth = ScreenUtil.getDisplayWidth();
        if (this.m) {
            i = ScreenUtil.dip2px(24.0f);
        } else {
            i = 0;
        }
        int dip2px = ((displayWidth - i) - ScreenUtil.dip2px(40.0f)) - ((int) com.xunmeng.pinduoduo.sku.n.c.k(charSequence2, this.f.getPaint()));
        ArrayList arrayList3 = new ArrayList();
        if (com.xunmeng.pinduoduo.sku.a.a.t()) {
            int i6 = 1005;
            if (list2 != null && l.u(list2) > 0) {
                Iterator V = l.V(list2);
                i3 = 0;
                z5 = true;
                boolean z7 = false;
                while (V.hasNext()) {
                    PayButtonContent payButtonContent = (PayButtonContent) V.next();
                    if (payButtonContent.getRichType() == i6) {
                        if (!this.j) {
                            z5 = false;
                        } else if (!z7) {
                            if (l.u(arrayList3) > 0) {
                                i3 += s(arrayList2, arrayList3);
                            }
                            List<String> carouselImages = payButtonContent.getCarouselImages();
                            StringBuilder sb = new StringBuilder();
                            sb.append("handleAvatars size ");
                            if (carouselImages != null) {
                                i5 = l.u(carouselImages);
                            } else {
                                i5 = 0;
                            }
                            sb.append(i5);
                            Logger.logI("RichCheckView", sb.toString(), "0");
                            if (carouselImages != null && l.u(carouselImages) >= 3) {
                                i3 += t(arrayList2, carouselImages, true);
                            } else {
                                z5 = false;
                            }
                            arrayList3.clear();
                            z7 = true;
                        }
                    } else {
                        arrayList3.add(payButtonContent);
                    }
                    i6 = 1005;
                }
            } else {
                i3 = 0;
                z5 = true;
            }
            if (l.u(arrayList3) > 0) {
                i3 += s(arrayList2, arrayList3);
                arrayList3.clear();
            }
            if (list != null && l.u(list) > 0) {
                Iterator V2 = l.V(list);
                boolean z8 = true;
                boolean z9 = false;
                while (V2.hasNext()) {
                    PayButtonContent payButtonContent2 = (PayButtonContent) V2.next();
                    Iterator it = V2;
                    if (payButtonContent2.getRichType() == 1005) {
                        if (!this.j) {
                            V2 = it;
                            z8 = false;
                        } else if (z9) {
                            V2 = it;
                        } else {
                            if (l.u(arrayList3) > 0) {
                                i3 += s(arrayList, arrayList3);
                            }
                            List<String> carouselImages2 = payButtonContent2.getCarouselImages();
                            StringBuilder sb2 = new StringBuilder();
                            sb2.append("handleAvatars size ");
                            if (carouselImages2 != null) {
                                i4 = l.u(carouselImages2);
                            } else {
                                i4 = 0;
                            }
                            sb2.append(i4);
                            Logger.logI("RichCheckView", sb2.toString(), "0");
                            if (carouselImages2 != null && l.u(carouselImages2) >= 3) {
                                i3 += t(arrayList, carouselImages2, false);
                                arrayList3.clear();
                                z9 = true;
                            }
                            z8 = false;
                            arrayList3.clear();
                            z9 = true;
                        }
                    } else {
                        arrayList3.add(payButtonContent2);
                    }
                    V2 = it;
                }
                z6 = z8;
                i2 = i3;
            } else {
                i2 = i3;
                z6 = true;
            }
            if (l.u(arrayList3) > 0) {
                i2 += s(arrayList, arrayList3);
                arrayList3.clear();
            }
            z4 = z6;
            z3 = z5;
        } else {
            z3 = true;
            i2 = 0;
            z4 = true;
        }
        this.e.removeAllViews();
        if (i2 < dip2px && l.u(arrayList2) > 0 && z3) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00074VS", "0");
            Iterator V3 = l.V(arrayList2);
            while (V3.hasNext()) {
                this.e.addView((View) V3.next());
            }
        }
        this.e.addView(this.f);
        if (i2 < dip2px && l.u(arrayList) > 0 && z4) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00074VT", "0");
            Iterator V4 = l.V(arrayList);
            while (V4.hasNext()) {
                this.e.addView((View) V4.next());
            }
        }
        GoodsDetailAvatarsMarquee goodsDetailAvatarsMarquee = this.g;
        if (goodsDetailAvatarsMarquee != null && !u(goodsDetailAvatarsMarquee)) {
            this.g.s();
        }
        GoodsDetailAvatarsMarquee goodsDetailAvatarsMarquee2 = this.h;
        if (goodsDetailAvatarsMarquee2 != null && !u(goodsDetailAvatarsMarquee2)) {
            this.h.s();
        }
    }

    public RichCheckView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.g = null;
        this.h = null;
        this.i = HandlerBuilder.generateMain(ThreadBiz.Checkout).noLog().callback(this).build();
        this.j = com.xunmeng.pinduoduo.sku.a.a.q();
        this.k = com.xunmeng.pinduoduo.sku.a.a.r();
        this.l = com.xunmeng.pinduoduo.sku.a.a.s();
        this.m = false;
        n(context);
    }

    public RichCheckView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.g = null;
        this.h = null;
        this.i = HandlerBuilder.generateMain(ThreadBiz.Checkout).noLog().callback(this).build();
        this.j = com.xunmeng.pinduoduo.sku.a.a.q();
        this.k = com.xunmeng.pinduoduo.sku.a.a.r();
        this.l = com.xunmeng.pinduoduo.sku.a.a.s();
        this.m = false;
        n(context);
    }

    @Override // android.os.Handler.Callback
    public boolean handleMessage(Message message) {
        return false;
    }

    public void setFromReplay(boolean z) {
        this.m = z;
    }

    public View getMainContainer() {
        return this.e;
    }

    public TextView getMainContentTv() {
        return this.f;
    }
}
