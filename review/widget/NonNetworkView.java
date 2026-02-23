package com.xunmeng.pinduoduo.review.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class NonNetworkView extends FrameLayout implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    private TextView f19909a;
    private TextView b;
    private TextView c;
    private a d;

    /* compiled from: Pdd */
    /* loaded from: classes5.dex */
    public interface a {
        void H();
    }

    public NonNetworkView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        setVisibility(8);
        a aVar = this.d;
        if (aVar != null) {
            aVar.H();
        }
    }

    public NonNetworkView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        e(context, attributeSet);
    }

    private void e(Context context, AttributeSet attributeSet) {
        View inflate = LayoutInflater.from(context).inflate(R.layout.pdd_res_0x7f0c044e, this);
        this.f19909a = (TextView) inflate.findViewById(R.id.pdd_res_0x7f0919e1);
        this.b = (TextView) inflate.findViewById(R.id.pdd_res_0x7f091a57);
        TextView textView = (TextView) inflate.findViewById(R.id.pdd_res_0x7f0903b1);
        this.c = textView;
        com.xunmeng.pinduoduo.goods.utils.b.h(textView, this);
    }

    public void setOnRefreshListener(a aVar) {
        this.d = aVar;
    }
}
