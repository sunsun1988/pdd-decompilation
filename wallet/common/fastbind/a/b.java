package com.xunmeng.pinduoduo.wallet.common.fastbind.a;

import android.os.Build;
import android.support.v7.widget.RecyclerView;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.glide.GlideUtils;
import com.xunmeng.pinduoduo.util.aa;
import com.xunmeng.pinduoduo.wallet.common.accountbiz.j;
import com.xunmeng.pinduoduo.wallet.common.widget.FastBankItemConstraintLayout;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class b extends RecyclerView.ViewHolder implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    private int f25539a;
    protected final LayoutInflater g;
    protected final ViewGroup h;
    protected FastBankItemConstraintLayout i;
    protected ImageView j;
    protected TextView k;
    protected View l;
    protected final int m;
    protected com.xunmeng.pinduoduo.wallet.common.card.entity.a n;
    protected final d o;

    public void r(int i, int i2) {
        int i3;
        if (i == 0) {
            i3 = 1;
        } else {
            i3 = 0;
        }
        if (i == i2 - 1) {
            i3 |= 2;
        }
        if (i3 != this.f25539a) {
            f(i3);
            this.f25539a = i3;
        }
    }

    protected int d() {
        return ScreenUtil.getDisplayWidth(this.itemView.getContext()) - ScreenUtil.dip2px(175.0f);
    }

    public void e(com.xunmeng.pinduoduo.wallet.common.card.entity.a aVar) {
        this.n = aVar;
        GlideUtils.with(this.itemView.getContext()).load(aVar.f25485a).placeholder(R.drawable.pdd_res_0x7f070706).into(this.j);
        j.c(this.m, this.k, (ViewGroup) this.itemView, this.g, aVar);
    }

    protected void f(int i) {
        FastBankItemConstraintLayout fastBankItemConstraintLayout = this.i;
        if (fastBankItemConstraintLayout == null) {
            return;
        }
        fastBankItemConstraintLayout.setStyle(i);
        this.i.o(0.0f);
        if (i != 0) {
            int dip2px = ScreenUtil.dip2px(4.0f);
            if ((i & 2) != 0) {
                float f = dip2px;
                this.i.q(f).s(f);
            }
            if ((i & 1) != 0) {
                this.i.p(dip2px).r(dip2px);
            }
        }
    }

    protected void q() {
        if (this.itemView instanceof FastBankItemConstraintLayout) {
            this.i = (FastBankItemConstraintLayout) this.itemView;
            if (c() && Build.VERSION.SDK_INT < 21) {
                this.i.setLayerType(1, null);
            }
        }
    }

    public b(View view, LayoutInflater layoutInflater, ViewGroup viewGroup, d dVar) {
        super(view);
        this.f25539a = -1;
        this.g = layoutInflater;
        this.h = viewGroup;
        this.o = dVar;
        this.j = (ImageView) view.findViewById(R.id.pdd_res_0x7f0909e0);
        this.k = (TextView) view.findViewById(R.id.pdd_res_0x7f09173f);
        this.l = view.findViewById(R.id.pdd_res_0x7f091d3f);
        this.m = d();
        q();
        view.setOnClickListener(this);
    }

    public static b p(LayoutInflater layoutInflater, ViewGroup viewGroup, d dVar) {
        return new b(layoutInflater.inflate(R.layout.pdd_res_0x7f0c092c, viewGroup, false), layoutInflater, viewGroup, dVar);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        d dVar;
        com.xunmeng.pinduoduo.wallet.common.card.entity.a aVar;
        if (!aa.a() && (dVar = this.o) != null && (aVar = this.n) != null) {
            dVar.onSelectBank(aVar, this.h.indexOfChild(this.itemView));
        }
    }

    protected boolean c() {
        return true;
    }
}
