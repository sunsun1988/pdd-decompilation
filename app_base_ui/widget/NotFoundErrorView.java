package com.xunmeng.pinduoduo.app_base_ui.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.ImageView;
import android.widget.TextView;
import com.xunmeng.pinduoduo.aop_defensor.l;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class NotFoundErrorView extends AbsErrorStateView {

    /* renamed from: a  reason: collision with root package name */
    private ImageView f7005a;
    private TextView b;
    private IconView c;

    @Override // com.xunmeng.pinduoduo.app_base_ui.widget.IErrorState
    public void setHint(String str) {
        l.O(this.b, str);
    }

    @Override // com.xunmeng.pinduoduo.app_base_ui.widget.IErrorState
    public void setHintDrawableResource(int i) {
        if (i != 0) {
            this.f7005a.setImageResource(i);
            l.U(this.f7005a, 0);
            this.c.setVisibility(8);
        }
    }

    @Override // com.xunmeng.pinduoduo.app_base_ui.widget.IErrorState
    public void init(Context context) {
        inflate(context, R.layout.pdd_res_0x7f0c073c, this);
        this.f7005a = (ImageView) findViewById(R.id.pdd_res_0x7f090a6d);
        this.b = (TextView) findViewById(R.id.pdd_res_0x7f091854);
        this.c = (IconView) findViewById(R.id.pdd_res_0x7f090901);
    }

    public NotFoundErrorView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    @Override // com.xunmeng.pinduoduo.app_base_ui.widget.IErrorState
    public void setOnRetryListener(OnRetryListener onRetryListener) {
    }
}
