package com.xunmeng.pinduoduo.sku_checkout.j;

import android.support.v7.widget.RecyclerView;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.common.track.EventTrackSafetyUtils;
import com.xunmeng.pinduoduo.glide.GlideUtils;
import com.xunmeng.pinduoduo.sku_service.sku.SkuItem;
import java.util.List;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class e extends RecyclerView.ViewHolder {
    private int h;
    private View i;
    private TextView j;
    private TextView k;
    private ImageView l;
    private final h m;
    private final i n;
    private final com.xunmeng.pinduoduo.sku.l.a o;
    private final com.xunmeng.pinduoduo.sku.b.a p;
    private View q;
    private float r;

    public static boolean b(int i) {
        return i == 1 || i == 2;
    }

    public void a(List<SkuItem> list, boolean z) {
        c(list, z, false);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void f(List list, boolean z, boolean z2, View view) {
        u(false);
        x();
        c(list, z, z2);
        this.o.aG(this.h);
        this.l.setAlpha(this.r);
        this.k.setPressed(false);
    }

    private void s(List<SkuItem> list, boolean z, boolean z2) {
        int i = this.h;
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    if (i == 3) {
                        t(list, z, z2, true);
                        this.m.c(0);
                        this.m.a(list, z2);
                        this.n.b(8);
                        return;
                    }
                    return;
                }
                t(list, z, z2, true);
                this.n.b(0);
                this.n.a(list, z2);
                this.m.c(8);
                return;
            }
            t(list, z, z2, false);
            this.n.b(0);
            this.n.a(list, z2);
            this.m.c(8);
            return;
        }
        t(list, z, z2, false);
        this.m.c(0);
        this.m.a(list, z2);
        this.n.b(8);
    }

    private void t(final List<SkuItem> list, final boolean z, final boolean z2, boolean z3) {
        com.xunmeng.pinduoduo.aop_defensor.l.T(this.i, 0);
        com.xunmeng.pinduoduo.aop_defensor.l.O(this.j, ((SkuItem) com.xunmeng.pinduoduo.aop_defensor.l.y(list, 0)).key);
        if (z3) {
            v(0);
            u(true);
            View.OnClickListener onClickListener = new View.OnClickListener(this, list, z, z2) { // from class: com.xunmeng.pinduoduo.sku_checkout.j.g

                /* renamed from: a  reason: collision with root package name */
                private final e f21717a;
                private final List b;
                private final boolean c;
                private final boolean d;

                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    this.f21717a.f(this.b, this.c, this.d, view);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f21717a = this;
                    this.b = list;
                    this.c = z;
                    this.d = z2;
                }
            };
            this.k.setOnClickListener(onClickListener);
            this.l.setOnClickListener(onClickListener);
            w();
            return;
        }
        v(8);
    }

    private void u(boolean z) {
        int i;
        EventTrackSafetyUtils.Builder pageElSn = EventTrackSafetyUtils.with(this.itemView.getContext()).pageElSn(7870113);
        if (this.h == 3) {
            i = 1;
        } else {
            i = 2;
        }
        EventTrackSafetyUtils.Builder appendSafely = pageElSn.appendSafely("type", (Object) Integer.valueOf(i));
        if (z) {
            appendSafely.impr();
        } else {
            appendSafely.click();
        }
        appendSafely.track();
    }

    private void v(int i) {
        com.xunmeng.pinduoduo.aop_defensor.l.U(this.l, i);
        this.k.setVisibility(i);
    }

    private void w() {
        String str;
        int i = this.h;
        if (i != 2) {
            if (i != 3) {
                str = com.pushsdk.a.d;
            } else {
                this.k.setText(R.string.app_sku_checkout_lite_graph_title_text);
                str = "https://funimg.pddpic.com/checkout/location/a91d8943-6030-49d9-9a91-45bd894be333.png.slim.png";
            }
        } else {
            this.k.setText(R.string.app_sku_checkout_graph_title_text);
            str = "https://funimg.pddpic.com/lego/big_pic_icon.png";
        }
        GlideUtils.with(this.itemView.getContext()).load(str).error(R.drawable.pdd_res_0x7f0706b3).into(this.l);
    }

    private void x() {
        int i = this.h;
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    if (i == 3) {
                        this.h = 2;
                        return;
                    }
                    return;
                }
                this.h = 3;
                return;
            }
            this.h = 0;
            return;
        }
        this.h = 1;
    }

    public void e(SkuItem skuItem) {
        this.m.b(skuItem);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ boolean g(View view, MotionEvent motionEvent) {
        boolean z;
        float f;
        if (!this.k.isPressed() && !this.l.isPressed()) {
            z = false;
        } else {
            z = true;
        }
        ImageView imageView = this.l;
        if (z) {
            f = 1.0f;
        } else {
            f = this.r;
        }
        imageView.setAlpha(f);
        this.k.setPressed(z);
        return false;
    }

    public e(View view, com.xunmeng.pinduoduo.sku.l.a aVar, com.xunmeng.pinduoduo.sku.b.a aVar2, int i) {
        super(view);
        this.h = 0;
        this.r = 0.71f;
        this.o = aVar;
        this.i = view.findViewById(R.id.pdd_res_0x7f09155d);
        this.j = (TextView) view.findViewById(R.id.pdd_res_0x7f09155c);
        this.k = (TextView) view.findViewById(R.id.pdd_res_0x7f0915f2);
        ImageView imageView = (ImageView) view.findViewById(R.id.pdd_res_0x7f090c2d);
        this.l = imageView;
        imageView.setClickable(false);
        this.q = view.findViewById(R.id.pdd_res_0x7f0905da);
        this.p = aVar2;
        this.h = i;
        this.m = new h(view.findViewById(R.id.pdd_res_0x7f090543), aVar, aVar2);
        this.n = new i(view.findViewById(R.id.pdd_res_0x7f090544), aVar);
        View.OnTouchListener onTouchListener = new View.OnTouchListener(this) { // from class: com.xunmeng.pinduoduo.sku_checkout.j.f

            /* renamed from: a  reason: collision with root package name */
            private final e f21716a;

            @Override // android.view.View.OnTouchListener
            public boolean onTouch(View view2, MotionEvent motionEvent) {
                return this.f21716a.g(view2, motionEvent);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f21716a = this;
            }
        };
        this.k.setOnTouchListener(onTouchListener);
        this.l.setOnTouchListener(onTouchListener);
    }

    public static e d(ViewGroup viewGroup, LayoutInflater layoutInflater, com.xunmeng.pinduoduo.sku.l.a aVar, com.xunmeng.pinduoduo.sku.b.a aVar2, int i) {
        return new e(layoutInflater.inflate(R.layout.pdd_res_0x7f0c0518, viewGroup, false), aVar, aVar2, i);
    }

    public void c(List<SkuItem> list, boolean z, boolean z2) {
        if (com.xunmeng.pinduoduo.sku_checkout.i.a.ay()) {
            com.xunmeng.pinduoduo.aop_defensor.l.T(this.i, 0);
            s(list, z, z2);
        } else {
            com.xunmeng.pinduoduo.aop_defensor.l.T(this.i, 8);
            this.m.c(0);
            this.m.a(list, z2);
            this.n.b(8);
        }
        if (z) {
            com.xunmeng.pinduoduo.aop_defensor.l.T(this.q, 0);
            ((LinearLayout.LayoutParams) this.q.getLayoutParams()).topMargin = ScreenUtil.dip2px(10.0f);
            return;
        }
        com.xunmeng.pinduoduo.aop_defensor.l.T(this.q, 8);
    }
}
