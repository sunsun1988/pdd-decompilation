package com.xunmeng.pinduoduo.timeline.view;

import android.content.Context;
import android.widget.TextView;
import com.xunmeng.pinduoduo.app_base_ui.widget.AbsErrorStateView;
import com.xunmeng.pinduoduo.app_base_ui.widget.IconView;
import com.xunmeng.pinduoduo.app_base_ui.widget.OnRetryListener;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class MomentsCommentGoodsEmptyDataStateView extends AbsErrorStateView {

    /* renamed from: a  reason: collision with root package name */
    private TextView f24963a;
    private IconView b;
    private TextView c;

    public void setEmptyImgIconView(String str) {
        this.b.setText(str);
    }

    @Override // com.xunmeng.pinduoduo.app_base_ui.widget.IErrorState
    public void setHint(String str) {
        com.xunmeng.pinduoduo.aop_defensor.l.O(this.f24963a, str);
    }

    @Override // com.xunmeng.pinduoduo.app_base_ui.widget.IErrorState
    public void setHintDrawableResource(int i) {
        this.b.setText(i);
    }

    public void setTipLite(CharSequence charSequence) {
        com.xunmeng.pinduoduo.aop_defensor.l.O(this.c, charSequence);
    }

    @Override // com.xunmeng.pinduoduo.app_base_ui.widget.IErrorState
    public void init(Context context) {
        inflate(context, R.layout.pdd_res_0x7f0c062d, this);
        this.b = (IconView) findViewById(R.id.pdd_res_0x7f0909a2);
        this.f24963a = (TextView) findViewById(R.id.pdd_res_0x7f0916e8);
        this.c = (TextView) findViewById(R.id.pdd_res_0x7f0917da);
    }

    public MomentsCommentGoodsEmptyDataStateView(Context context) {
        super(context);
    }

    @Override // com.xunmeng.pinduoduo.app_base_ui.widget.IErrorState
    public void setOnRetryListener(OnRetryListener onRetryListener) {
    }

    public IconView getEmptyImgIconView() {
        return this.b;
    }
}
