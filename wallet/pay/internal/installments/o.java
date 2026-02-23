package com.xunmeng.pinduoduo.wallet.pay.internal.installments;

import android.content.res.Resources;
import android.support.v7.widget.RecyclerView;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.xunmeng.pinduoduo.glide.GlideUtils;
import com.xunmeng.pinduoduo.wallet.pay.internal.data.InstallmentBank;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class o extends RecyclerView.ViewHolder {

    /* renamed from: a  reason: collision with root package name */
    public com.xunmeng.pinduoduo.wallet.common.paytypelist.e f25855a;
    private final View f;
    private final ImageView g;
    private final TextView h;
    private final TextView i;
    private final View j;
    private final View k;
    private com.xunmeng.pinduoduo.wallet.common.accountbiz.b.c<InstallmentBank> l;

    public void c() {
        com.xunmeng.pinduoduo.aop_defensor.l.T(this.itemView, 8);
        this.itemView.setClickable(true);
        this.itemView.setOnClickListener(null);
        ImageView imageView = this.g;
        if (imageView != null) {
            com.xunmeng.pinduoduo.aop_defensor.l.U(imageView, 8);
            this.g.setAlpha(1.0f);
        }
        TextView textView = this.i;
        if (textView != null) {
            textView.setVisibility(8);
        }
        View view = this.j;
        if (view != null) {
            com.xunmeng.pinduoduo.aop_defensor.l.T(view, 0);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void e(boolean z, InstallmentBank installmentBank, View view) {
        com.xunmeng.pinduoduo.wallet.common.accountbiz.b.c<InstallmentBank> cVar;
        if (z && (cVar = this.l) != null) {
            cVar.a(installmentBank);
        }
    }

    public o(View view) {
        super(view);
        this.f = view.findViewById(R.id.pdd_res_0x7f090cbd);
        this.g = (ImageView) view.findViewById(R.id.pdd_res_0x7f090b7d);
        this.h = (TextView) view.findViewById(R.id.pdd_res_0x7f091a34);
        this.i = (TextView) view.findViewById(R.id.pdd_res_0x7f091a33);
        this.j = view.findViewById(R.id.pdd_res_0x7f091d3f);
        this.k = view.findViewById(R.id.pdd_res_0x7f0908d0);
        this.f25855a = new com.xunmeng.pinduoduo.wallet.common.paytypelist.e(view.findViewById(R.id.pdd_res_0x7f090f07));
    }

    public void b(final InstallmentBank installmentBank, boolean z) {
        int i;
        String str;
        int i2;
        float f;
        c();
        int i3 = 0;
        com.xunmeng.pinduoduo.aop_defensor.l.T(this.itemView, 0);
        final boolean isSupported = installmentBank.isSupported();
        if (this.g != null && !TextUtils.isEmpty(installmentBank.icon)) {
            com.xunmeng.pinduoduo.aop_defensor.l.U(this.g, 0);
            ImageView imageView = this.g;
            if (isSupported) {
                f = 1.0f;
            } else {
                f = 0.3f;
            }
            imageView.setAlpha(f);
            String str2 = installmentBank.icon;
            if (str2 != null) {
                GlideUtils.with(this.itemView.getContext()).load(str2).placeholder(R.drawable.pdd_res_0x7f070706).fitCenter().into(this.g);
            }
        }
        if (this.h != null) {
            if (installmentBank.bankShort != null) {
                str = installmentBank.bankShort;
            } else {
                str = com.pushsdk.a.d;
            }
            com.xunmeng.pinduoduo.wallet.common.util.l.b(this.h, str, com.xunmeng.pinduoduo.wallet.common.a.a.b(1, 0), com.pushsdk.a.d);
            TextView textView = this.h;
            Resources resources = this.itemView.getContext().getResources();
            if (isSupported) {
                i2 = R.color.pdd_res_0x7f060361;
            } else {
                i2 = R.color.pdd_res_0x7f060363;
            }
            textView.setTextColor(resources.getColor(i2));
        }
        if (this.i != null) {
            String str3 = installmentBank.displayMsg;
            if (!TextUtils.isEmpty(str3)) {
                this.i.setVisibility(0);
                com.xunmeng.pinduoduo.aop_defensor.l.O(this.i, str3);
            } else {
                this.i.setVisibility(8);
            }
        }
        this.f25855a.b();
        this.f25855a.a(installmentBank.promotionMsgList);
        View view = this.j;
        if (view != null) {
            if (!z) {
                i = 0;
            } else {
                i = 8;
            }
            com.xunmeng.pinduoduo.aop_defensor.l.T(view, i);
        }
        View view2 = this.k;
        if (view2 != null) {
            if (!isSupported) {
                i3 = 8;
            }
            com.xunmeng.pinduoduo.aop_defensor.l.T(view2, i3);
        }
        this.itemView.setClickable(isSupported);
        View view3 = this.f;
        if (view3 != null) {
            view3.setEnabled(isSupported);
            this.f.setOnClickListener(new View.OnClickListener(this, isSupported, installmentBank) { // from class: com.xunmeng.pinduoduo.wallet.pay.internal.installments.p

                /* renamed from: a  reason: collision with root package name */
                private final o f25856a;
                private final boolean b;
                private final InstallmentBank c;

                @Override // android.view.View.OnClickListener
                public void onClick(View view4) {
                    this.f25856a.e(this.b, this.c, view4);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f25856a = this;
                    this.b = isSupported;
                    this.c = installmentBank;
                }
            });
        }
    }

    public void d(com.xunmeng.pinduoduo.wallet.common.accountbiz.b.c<InstallmentBank> cVar) {
        this.l = cVar;
    }
}
