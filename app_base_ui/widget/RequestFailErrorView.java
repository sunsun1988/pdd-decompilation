package com.xunmeng.pinduoduo.app_base_ui.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.xunmeng.pinduoduo.aop_defensor.l;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class RequestFailErrorView extends AbsErrorStateView {

    /* renamed from: a  reason: collision with root package name */
    private IconView f7013a;
    private ImageView b;
    private TextView c;

    @Override // com.xunmeng.pinduoduo.app_base_ui.widget.IErrorState
    public void setHint(String str) {
        l.O(this.c, str);
    }

    @Override // com.xunmeng.pinduoduo.app_base_ui.widget.IErrorState
    public void setHintDrawableResource(int i) {
        if (i != 0) {
            this.b.setImageResource(i);
            l.U(this.b, 0);
            this.f7013a.setVisibility(8);
        }
    }

    @Override // com.xunmeng.pinduoduo.app_base_ui.widget.IErrorState
    public void init(Context context) {
        inflate(context, R.layout.pdd_res_0x7f0c073d, this);
        this.f7013a = (IconView) findViewById(R.id.pdd_res_0x7f090901);
        this.b = (ImageView) findViewById(R.id.pdd_res_0x7f090a6d);
        this.c = (TextView) findViewById(R.id.pdd_res_0x7f091854);
    }

    @Override // com.xunmeng.pinduoduo.app_base_ui.widget.IErrorState
    public void setOnRetryListener(final OnRetryListener onRetryListener) {
        findViewById(R.id.pdd_res_0x7f0903a9).setOnClickListener(new View.OnClickListener() { // from class: com.xunmeng.pinduoduo.app_base_ui.widget.RequestFailErrorView.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                OnRetryListener onRetryListener2 = onRetryListener;
                if (onRetryListener2 != null) {
                    onRetryListener2.onRetry();
                }
            }
        });
    }

    public RequestFailErrorView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }
}
