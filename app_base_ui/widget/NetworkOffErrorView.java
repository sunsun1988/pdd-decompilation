package com.xunmeng.pinduoduo.app_base_ui.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class NetworkOffErrorView extends AbsErrorStateView {

    /* renamed from: a  reason: collision with root package name */
    private IconView f7000a;
    private ImageView b;
    private TextView c;
    private TextView d;
    private TextView e;
    private TextView f;
    private LinearLayout g;

    @Override // com.xunmeng.pinduoduo.app_base_ui.widget.IErrorState
    public void setHint(String str) {
        TextView textView = this.c;
        if (textView != null) {
            l.O(textView, str);
        }
    }

    @Override // com.xunmeng.pinduoduo.app_base_ui.widget.IErrorState
    public void setHintDrawableResource(int i) {
        if (i != 0) {
            ImageView imageView = this.b;
            if (imageView != null) {
                imageView.setImageResource(i);
                l.U(this.b, 0);
            }
            IconView iconView = this.f7000a;
            if (iconView != null) {
                iconView.setVisibility(8);
            }
        }
    }

    public void init(Context context) {
        IconView iconView;
        inflate(context, R.layout.pdd_res_0x7f0c073a, this);
        this.f7000a = (IconView) findViewById(R.id.pdd_res_0x7f090901);
        this.b = (ImageView) findViewById(R.id.pdd_res_0x7f090a6d);
        this.c = (TextView) findViewById(R.id.pdd_res_0x7f091854);
        this.d = (TextView) findViewById(R.id.pdd_res_0x7f091bb6);
        this.f = (TextView) findViewById(R.id.pdd_res_0x7f0903a9);
        this.g = (LinearLayout) findViewById(R.id.pdd_res_0x7f090e27);
        TextView textView = (TextView) findViewById(R.id.pdd_res_0x7f091b97);
        if (textView != null && (iconView = this.f7000a) != null) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) iconView.getLayoutParams();
            marginLayoutParams.topMargin = (int) (ScreenUtil.getDisplayHeightV2(context) * 0.21f);
            this.f7000a.setLayoutParams(marginLayoutParams);
            this.e = textView;
            return;
        }
        this.e = (TextView) findViewById(R.id.pdd_res_0x7f0908dd);
    }

    @Override // com.xunmeng.pinduoduo.app_base_ui.widget.IErrorState
    public void setOnRetryListener(final OnRetryListener onRetryListener) {
        findViewById(R.id.pdd_res_0x7f0903a9).setOnClickListener(new View.OnClickListener() { // from class: com.xunmeng.pinduoduo.app_base_ui.widget.NetworkOffErrorView.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                OnRetryListener onRetryListener2 = onRetryListener;
                if (onRetryListener2 != null) {
                    onRetryListener2.onRetry();
                }
            }
        });
    }

    public NetworkOffErrorView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public NetworkOffErrorView(Context context) {
        super(context);
    }

    public ViewGroup getContainer() {
        return this.g;
    }

    public IconView getHintIconView() {
        return this.f7000a;
    }

    public ImageView getHintImageView() {
        return this.b;
    }

    public TextView getHintTextView() {
        return this.c;
    }

    public TextView getInfoIconView() {
        return this.e;
    }

    public TextView getRetryButton() {
        return this.f;
    }

    public TextView getSubHintTextView() {
        return this.d;
    }
}
