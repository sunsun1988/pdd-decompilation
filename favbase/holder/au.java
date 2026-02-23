package com.xunmeng.pinduoduo.favbase.holder;

import android.support.v7.widget.RecyclerView;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.xunmeng.pinduoduo.basekit.util.SourceReFormat;
import com.xunmeng.pinduoduo.favbase.entity.SkuInfo;
import com.xunmeng.pinduoduo.favbase.h.a;
import com.xunmeng.pinduoduo.ui.widget.SimpleHolder;
import com.xunmeng.pinduoduo.util.ImString;
import com.xunmeng.pinduoduo.widget.IconSVGView;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class au extends SimpleHolder<SkuInfo> {
    private ViewGroup g;
    private TextView h;
    private TextView i;
    private TextView j;
    private View k;
    private IconSVGView l;
    private View m;
    private TextView n;

    private void o(int i) {
        ViewGroup.LayoutParams layoutParams = this.h.getLayoutParams();
        layoutParams.width = i;
        this.h.setLayoutParams(layoutParams);
    }

    public void b(final SkuInfo skuInfo, final int i, int i2, final a.InterfaceC0643a interfaceC0643a) {
        int i3;
        int i4;
        int i5;
        if (interfaceC0643a == null) {
            return;
        }
        IconSVGView iconSVGView = this.l;
        if (skuInfo.showDelete) {
            i3 = 0;
        } else {
            i3 = 8;
        }
        iconSVGView.setVisibility(i3);
        this.l.setClickable(true);
        View view = this.m;
        if (skuInfo.showDelete) {
            i4 = 0;
        } else {
            i4 = 8;
        }
        com.xunmeng.pinduoduo.aop_defensor.l.T(view, i4);
        TextView textView = this.n;
        if (skuInfo.showSkuPrice) {
            i5 = 0;
        } else {
            i5 = 8;
        }
        textView.setVisibility(i5);
        TextView textView2 = this.n;
        com.xunmeng.pinduoduo.aop_defensor.l.O(textView2, ImString.getStringForAop(this.itemView.getResources(), R.string.app_base_rmb) + SourceReFormat.regularReFormatPrice(skuInfo.skuPrice));
        this.g.setVisibility(0);
        this.h.setPadding(com.xunmeng.pinduoduo.favbase.f.a.h, com.xunmeng.pinduoduo.favbase.f.a.h, com.xunmeng.pinduoduo.favbase.f.a.h, com.xunmeng.pinduoduo.favbase.f.a.h);
        o(com.xunmeng.pinduoduo.favbase.f.a.B);
        int i6 = skuInfo.showType;
        if (i6 != 1) {
            if (i6 != 2) {
                if (i6 == 3) {
                    this.g.setVisibility(8);
                    this.h.setVisibility(0);
                    com.xunmeng.pinduoduo.aop_defensor.l.O(this.h, skuInfo.skuOrNumText);
                    if (skuInfo.amount < 1000) {
                        this.h.setGravity(8388613);
                        o(com.xunmeng.pinduoduo.favbase.f.a.B);
                    } else {
                        this.h.setGravity(16);
                        o(-2);
                    }
                }
            } else {
                this.g.setVisibility(0);
                this.h.setVisibility(8);
                com.xunmeng.pinduoduo.aop_defensor.l.O(this.i, skuInfo.getSkuText());
                TextView textView3 = this.j;
                com.xunmeng.pinduoduo.aop_defensor.l.O(textView3, ImString.getString((int) R.string.app_favorite_amount) + skuInfo.amount);
            }
        } else {
            this.g.setVisibility(8);
            this.h.setVisibility(0);
            com.xunmeng.pinduoduo.aop_defensor.l.O(this.h, skuInfo.skuOrNumText);
            o(-2);
        }
        RecyclerView.LayoutParams layoutParams = (RecyclerView.LayoutParams) this.itemView.getLayoutParams();
        if (i == i2 - 1) {
            layoutParams.setMargins(0, 0, 0, 0);
        } else {
            layoutParams.setMargins(0, 0, 0, com.xunmeng.pinduoduo.favbase.f.a.l);
        }
        this.itemView.setLayoutParams(layoutParams);
        this.m.setOnClickListener(new View.OnClickListener(interfaceC0643a, skuInfo) { // from class: com.xunmeng.pinduoduo.favbase.holder.av

            /* renamed from: a  reason: collision with root package name */
            private final a.InterfaceC0643a f15102a;
            private final SkuInfo b;

            @Override // android.view.View.OnClickListener
            public void onClick(View view2) {
                au.f(this.f15102a, this.b, view2);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f15102a = interfaceC0643a;
                this.b = skuInfo;
            }
        });
        this.m.setOnTouchListener(new View.OnTouchListener(this) { // from class: com.xunmeng.pinduoduo.favbase.holder.aw

            /* renamed from: a  reason: collision with root package name */
            private final au f15103a;

            @Override // android.view.View.OnTouchListener
            public boolean onTouch(View view2, MotionEvent motionEvent) {
                return this.f15103a.e(view2, motionEvent);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f15103a = this;
            }
        });
        com.xunmeng.pinduoduo.aop_defensor.l.T(this.k, 0);
        this.k.setOnClickListener(new View.OnClickListener(interfaceC0643a, i, skuInfo) { // from class: com.xunmeng.pinduoduo.favbase.holder.ax

            /* renamed from: a  reason: collision with root package name */
            private final a.InterfaceC0643a f15104a;
            private final int b;
            private final SkuInfo c;

            @Override // android.view.View.OnClickListener
            public void onClick(View view2) {
                au.d(this.f15104a, this.b, this.c, view2);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f15104a = interfaceC0643a;
                this.b = i;
                this.c = skuInfo;
            }
        });
        this.k.setOnTouchListener(new View.OnTouchListener(this) { // from class: com.xunmeng.pinduoduo.favbase.holder.ay

            /* renamed from: a  reason: collision with root package name */
            private final au f15105a;

            @Override // android.view.View.OnTouchListener
            public boolean onTouch(View view2, MotionEvent motionEvent) {
                return this.f15105a.c(view2, motionEvent);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f15105a = this;
            }
        });
    }

    public au(View view) {
        super(view);
        this.g = (ViewGroup) findById(R.id.pdd_res_0x7f090cd8);
        this.i = (TextView) findById(R.id.pdd_res_0x7f091b79);
        this.h = (TextView) findById(R.id.pdd_res_0x7f091b88);
        this.j = (TextView) findById(R.id.pdd_res_0x7f0919ea);
        this.k = findById(R.id.pdd_res_0x7f091b7b);
        this.l = (IconSVGView) findById(R.id.pdd_res_0x7f09180d);
        this.m = findById(R.id.pdd_res_0x7f09180c);
        this.n = (TextView) findById(R.id.pdd_res_0x7f091b89);
    }

    public static au a(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        return new au(layoutInflater.inflate(R.layout.pdd_res_0x7f0c01ff, viewGroup, false));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ void d(a.InterfaceC0643a interfaceC0643a, int i, SkuInfo skuInfo, View view) {
        if (com.xunmeng.pinduoduo.util.aa.a()) {
            return;
        }
        interfaceC0643a.d(i, skuInfo);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ void f(a.InterfaceC0643a interfaceC0643a, SkuInfo skuInfo, View view) {
        if (com.xunmeng.pinduoduo.util.aa.a()) {
            return;
        }
        interfaceC0643a.e(skuInfo);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ boolean c(View view, MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0) {
            this.i.setSelected(true);
            this.g.setSelected(true);
            this.h.setSelected(true);
            this.j.setSelected(true);
        } else if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
            if (motionEvent.getAction() == 1) {
                view.performClick();
            }
            this.i.setSelected(false);
            this.g.setSelected(false);
            this.h.setSelected(false);
            this.j.setSelected(false);
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ boolean e(View view, MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0) {
            this.l.setSelected(true);
            this.l.setPressed(true);
        } else if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
            if (motionEvent.getAction() == 1) {
                view.performClick();
            }
            this.l.setSelected(false);
            this.l.setPressed(false);
        }
        return false;
    }
}
