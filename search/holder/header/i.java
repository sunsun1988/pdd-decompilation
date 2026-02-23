package com.xunmeng.pinduoduo.search.holder.header;

import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.common.track.EventTrackSafetyUtils;
import com.xunmeng.pinduoduo.search.entity.s;
import com.xunmeng.pinduoduo.ui.widget.SimpleHolder;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class i extends SimpleHolder<s> {
    private int d;
    private final ImageView e;
    private final TextView f;
    private final ImageView g;
    private final TextView h;
    private String i;

    public i(final View view) {
        super(view);
        this.e = (ImageView) findById(R.id.pdd_res_0x7f09268c);
        this.f = (TextView) findById(R.id.tv_title);
        this.g = (ImageView) findById(R.id.pdd_res_0x7f090c30);
        this.h = (TextView) findById(R.id.pdd_res_0x7f091bbe);
        findById(R.id.pdd_res_0x7f09053c).setOnClickListener(new View.OnClickListener(this, view) { // from class: com.xunmeng.pinduoduo.search.holder.header.j

            /* renamed from: a  reason: collision with root package name */
            private final i f20306a;
            private final View b;

            @Override // android.view.View.OnClickListener
            public void onClick(View view2) {
                this.f20306a.c(this.b, view2);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f20306a = this;
                this.b = view;
            }
        });
        this.d = ((ScreenUtil.getDisplayWidth(view.getContext()) - com.xunmeng.pinduoduo.search.d.b.m) - com.xunmeng.pinduoduo.search.d.b.p) - ScreenUtil.dip2px(9.33f);
    }

    public static i a(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        return new i(layoutInflater.inflate(R.layout.pdd_res_0x7f0c04af, viewGroup, false));
    }

    @Override // com.xunmeng.pinduoduo.ui.widget.SimpleHolder
    /* renamed from: b */
    public void bindData(s sVar) {
        int i;
        int i2;
        int i3;
        boolean z;
        super.bindData(sVar);
        ViewGroup.LayoutParams layoutParams = this.itemView.getLayoutParams();
        int i4 = 8;
        if (sVar == null) {
            com.xunmeng.pinduoduo.aop_defensor.l.T(this.itemView, 8);
            layoutParams.height = 0;
            return;
        }
        com.xunmeng.pinduoduo.aop_defensor.l.T(this.itemView, 0);
        this.itemView.getLayoutParams().height = -2;
        this.i = sVar.c();
        String a2 = sVar.a();
        if (a2 == null) {
            a2 = com.pushsdk.a.d;
        }
        TextView textView = this.f;
        if (textView != null) {
            com.xunmeng.pinduoduo.aop_defensor.l.O(textView, a2);
        }
        boolean h = sVar.h();
        int i5 = this.d;
        ImageView imageView = this.g;
        boolean z2 = true;
        if (imageView != null) {
            com.xunmeng.pinduoduo.aop_defensor.l.U(imageView, 8);
            if (h) {
                if (com.xunmeng.pinduoduo.search.s.i.a(sVar.f(), this.g, com.xunmeng.pinduoduo.search.d.b.s) > 0) {
                    z = true;
                } else {
                    z = false;
                }
                if (z) {
                    com.xunmeng.pinduoduo.aop_defensor.l.U(this.g, 0);
                    i5 -= this.g.getLayoutParams().width + com.xunmeng.pinduoduo.search.d.b.g;
                }
            }
        }
        TextView textView2 = this.h;
        if (textView2 != null) {
            textView2.setVisibility(8);
            if (h) {
                String g = sVar.g();
                if (g != null && com.xunmeng.pinduoduo.aop_defensor.l.m(g) > 4) {
                    g = com.xunmeng.pinduoduo.aop_defensor.i.b(g, 0, 4) + "...";
                }
                if (!TextUtils.isEmpty(g)) {
                    com.xunmeng.pinduoduo.aop_defensor.l.O(this.h, g);
                    this.h.setVisibility(0);
                    i5 = (int) (i5 - this.h.getPaint().measureText(g));
                }
            }
        }
        ImageView imageView2 = this.e;
        if (imageView2 != null) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) imageView2.getLayoutParams();
            if (h) {
                i = com.xunmeng.pinduoduo.search.d.b.x;
            } else {
                i = com.xunmeng.pinduoduo.search.d.b.q;
            }
            marginLayoutParams.height = i;
            if (h) {
                i2 = com.xunmeng.pinduoduo.search.d.b.x;
            } else {
                i2 = com.xunmeng.pinduoduo.search.d.b.s;
            }
            marginLayoutParams.width = i2;
            if (h) {
                i3 = com.xunmeng.pinduoduo.search.d.b.aj;
            } else {
                i3 = com.xunmeng.pinduoduo.search.d.b.p;
            }
            marginLayoutParams.leftMargin = i3;
            if (com.xunmeng.pinduoduo.search.s.i.a(sVar.e(), this.e, marginLayoutParams.height) <= 0) {
                z2 = false;
            }
            ImageView imageView3 = this.e;
            if (z2) {
                i4 = 0;
            }
            com.xunmeng.pinduoduo.aop_defensor.l.U(imageView3, i4);
            if (z2) {
                i5 -= marginLayoutParams.width + marginLayoutParams.leftMargin;
            }
        }
        TextView textView3 = this.f;
        if (textView3 != null) {
            this.f.setMaxWidth(Math.min((int) Math.ceil(this.f.getPaint().measureText(a2)), i5 - ((ViewGroup.MarginLayoutParams) textView3.getLayoutParams()).leftMargin));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void c(View view, View view2) {
        com.xunmeng.pinduoduo.search.s.j.g(view.getContext(), this.i, EventTrackSafetyUtils.with(view.getContext()).pageElSn(2660594).click().track());
    }
}
