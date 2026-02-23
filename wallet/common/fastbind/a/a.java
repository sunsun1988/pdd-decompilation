package com.xunmeng.pinduoduo.wallet.common.fastbind.a;

import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.basekit.util.CollectionUtils;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.glide.GlideUtils;
import com.xunmeng.pinduoduo.wallet.common.accountbiz.j;
import com.xunmeng.pinduoduo.wallet.common.card.entity.CardTypeStatus;
import java.util.ArrayList;
import java.util.List;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class a extends b {

    /* renamed from: a  reason: collision with root package name */
    protected boolean f25538a;
    private final TextView s;
    private final TextView t;

    private void u(boolean z) {
        if (z) {
            this.k.setTextColor(-15395562);
            this.j.setAlpha(1.0f);
        } else {
            this.k.setTextColor(-6513508);
            this.j.setAlpha(0.4f);
        }
        this.itemView.setClickable(z);
    }

    @Override // com.xunmeng.pinduoduo.wallet.common.fastbind.a.b
    protected int d() {
        return ((ScreenUtil.getDisplayWidth(this.itemView.getContext()) - ScreenUtil.dip2px(62.0f)) - ScreenUtil.dip2px(32.0f)) - (j.f25403a * 2);
    }

    @Override // com.xunmeng.pinduoduo.wallet.common.fastbind.a.b
    public void e(com.xunmeng.pinduoduo.wallet.common.card.entity.a aVar) {
        String str;
        float min;
        TextView textView;
        String str2;
        this.n = aVar;
        GlideUtils.with(this.itemView.getContext()).load(aVar.f25485a).placeholder(R.drawable.pdd_res_0x7f070706).build().into(this.j);
        this.f25538a = true;
        boolean i = aVar.i();
        String str3 = com.pushsdk.a.d;
        int i2 = 0;
        if (i) {
            List list = aVar.e;
            if (list == null) {
                list = new ArrayList();
            }
            CollectionUtils.removeNull(list);
            if (l.u(list) == 1) {
                CardTypeStatus cardTypeStatus = (CardTypeStatus) l.y(list, 0);
                if (cardTypeStatus.status != 0) {
                    str = cardTypeStatus.description;
                    this.f25538a = false;
                }
            }
            str = com.pushsdk.a.d;
        } else {
            str = aVar.d;
            this.f25538a = false;
        }
        l.O(this.t, str);
        if (this.s != null) {
            if (this.o != null) {
                str2 = this.o.getBtnContent();
            } else {
                str2 = com.pushsdk.a.d;
            }
            this.s.setVisibility((!this.f25538a || TextUtils.isEmpty(str2)) ? 8 : 8);
            l.O(this.s, str2);
        }
        u(this.f25538a);
        if (str != null) {
            str3 = str;
        }
        if (TextUtils.isEmpty(str3) && (textView = this.s) != null && textView.getVisibility() == 0) {
            min = ScreenUtil.dip2px(54.0f);
        } else {
            min = Math.min(this.t.getPaint().measureText(str3), this.t.getResources().getDimensionPixelOffset(R.dimen.pdd_res_0x7f0801bf));
        }
        j.c((int) (this.m - min), this.k, (ViewGroup) this.itemView, this.g, aVar);
    }

    @Override // com.xunmeng.pinduoduo.wallet.common.fastbind.a.b
    public void f(int i) {
        if (this.i != null) {
            this.i.setStyle(i);
        }
    }

    public a(View view, LayoutInflater layoutInflater, ViewGroup viewGroup, d dVar) {
        super(view, layoutInflater, viewGroup, dVar);
        this.f25538a = false;
        this.t = (TextView) view.findViewById(R.id.pdd_res_0x7f09173c);
        TextView textView = (TextView) view.findViewById(R.id.pdd_res_0x7f09037f);
        this.s = textView;
        if (textView != null) {
            textView.setOnClickListener(this);
        }
    }

    public static a b(LayoutInflater layoutInflater, ViewGroup viewGroup, d dVar) {
        return new a(layoutInflater.inflate(R.layout.pdd_res_0x7f0c092d, viewGroup, false), layoutInflater, viewGroup, dVar);
    }

    @Override // com.xunmeng.pinduoduo.wallet.common.fastbind.a.b
    protected boolean c() {
        return false;
    }
}
