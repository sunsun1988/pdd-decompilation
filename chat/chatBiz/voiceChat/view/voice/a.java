package com.xunmeng.pinduoduo.chat.chatBiz.voiceChat.view.voice;

import com.google.android.flexbox.FlexboxLayout;
import com.xunmeng.pinduoduo.chat.chatBiz.voiceChat.p;
import com.xunmeng.pinduoduo.chat.chatBiz.voiceChat.view.OperatorItemView;
import com.xunmeng.pinduoduo.chat.chatBiz.voiceChat.view.j;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class a extends com.xunmeng.pinduoduo.chat.chatBiz.voiceChat.view.a {
    private OperatorItemView l;
    private OperatorItemView m;
    private OperatorItemView n;
    private OperatorItemView o;

    @Override // com.xunmeng.pinduoduo.chat.chatBiz.voiceChat.view.a
    protected void e() {
        boolean z;
        this.f10675a.removeAllViews();
        OperatorItemView operatorItemView = new OperatorItemView(this.f10675a.getContext());
        this.m = operatorItemView;
        operatorItemView.a(new j("静音", 1, R.drawable.pdd_res_0x7f070130, R.drawable.pdd_res_0x7f07012f, R.drawable.pdd_res_0x7f07012e, true, p.b().c().m), this.b);
        this.f10675a.addView(this.m);
        OperatorItemView operatorItemView2 = new OperatorItemView(this.f10675a.getContext());
        this.n = operatorItemView2;
        operatorItemView2.a(new j("取消", 2, R.drawable.pdd_res_0x7f07012b), this.b);
        this.f10675a.addView(this.n);
        boolean z2 = true;
        if (p.b().c().l != 1 && p.b().c().l != 2) {
            z2 = false;
        }
        if (p.b().i()) {
            z = false;
        } else {
            z = z2;
        }
        OperatorItemView operatorItemView3 = new OperatorItemView(this.f10675a.getContext());
        this.l = operatorItemView3;
        operatorItemView3.a(new j("免提", 3, R.drawable.pdd_res_0x7f070134, R.drawable.pdd_res_0x7f070133, R.drawable.pdd_res_0x7f070132, z, p.b().c().k), this.b);
        this.f10675a.addView(this.l);
        g(this.f10675a.getChildCount());
    }

    @Override // com.xunmeng.pinduoduo.chat.chatBiz.voiceChat.view.a
    protected void f() {
        boolean z;
        this.f10675a.removeAllViews();
        if (this.c) {
            OperatorItemView operatorItemView = new OperatorItemView(this.f10675a.getContext());
            this.n = operatorItemView;
            operatorItemView.a(new j("拒绝", 5, R.drawable.pdd_res_0x7f07012b), this.b);
            this.f10675a.addView(this.n);
            OperatorItemView operatorItemView2 = new OperatorItemView(this.f10675a.getContext());
            this.o = operatorItemView2;
            operatorItemView2.a(new j("接听", 4, R.drawable.pdd_res_0x7f070129), this.b);
            this.f10675a.addView(this.o);
        } else {
            OperatorItemView operatorItemView3 = new OperatorItemView(this.f10675a.getContext());
            this.m = operatorItemView3;
            operatorItemView3.a(new j("静音", 1, R.drawable.pdd_res_0x7f070130, R.drawable.pdd_res_0x7f07012f, R.drawable.pdd_res_0x7f07012e, true, p.b().c().m), this.b);
            this.f10675a.addView(this.m);
            OperatorItemView operatorItemView4 = new OperatorItemView(this.f10675a.getContext());
            this.n = operatorItemView4;
            operatorItemView4.a(new j("取消", 2, R.drawable.pdd_res_0x7f07012b), this.b);
            this.f10675a.addView(this.n);
            boolean z2 = true;
            if (p.b().c().l != 1 && p.b().c().l != 2) {
                z2 = false;
            }
            if (p.b().i()) {
                z = false;
            } else {
                z = z2;
            }
            OperatorItemView operatorItemView5 = new OperatorItemView(this.f10675a.getContext());
            this.l = operatorItemView5;
            operatorItemView5.a(new j("免提", 3, R.drawable.pdd_res_0x7f070134, R.drawable.pdd_res_0x7f070133, R.drawable.pdd_res_0x7f070132, z, p.b().c().k), this.b);
            this.f10675a.addView(this.l);
        }
        g(this.f10675a.getChildCount());
    }

    public void h(boolean z) {
        OperatorItemView operatorItemView = this.l;
        if (operatorItemView != null) {
            operatorItemView.setSelect(z);
        }
    }

    public void i(boolean z) {
        OperatorItemView operatorItemView = this.l;
        if (operatorItemView != null) {
            operatorItemView.setEnabled(z);
        }
    }

    public void j(boolean z) {
        OperatorItemView operatorItemView = this.m;
        if (operatorItemView != null) {
            operatorItemView.setSelect(z);
        }
    }

    public void k(boolean z) {
        OperatorItemView operatorItemView = this.m;
        if (operatorItemView != null) {
            operatorItemView.setEnabled(z);
        }
    }

    public a(FlexboxLayout flexboxLayout, com.xunmeng.pinduoduo.chat.api.foundation.c<j> cVar, boolean z) {
        super(flexboxLayout, cVar, z);
    }
}
