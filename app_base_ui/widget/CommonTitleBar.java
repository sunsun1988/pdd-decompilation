package com.xunmeng.pinduoduo.app_base_ui.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.xunmeng.pinduoduo.aop_defensor.l;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
@Deprecated
/* loaded from: classes3.dex */
public class CommonTitleBar extends RelativeLayout implements View.OnClickListener {
    private OnTitleBarListener listener;
    private LinearLayout mBackLL;
    private IconView mLeftImg;
    private IconView mRightIcon;
    private IconView mRightImg;
    private LinearLayout mShareLL;
    private TextView mTitle;
    private boolean showBack;
    private boolean showShare;
    private boolean showTitle;
    private String title;

    /* compiled from: Pdd */
    /* loaded from: classes3.dex */
    public interface OnTitleBarListener {
        void onBack(View view);

        void onShare(View view);
    }

    public void setLeftArrowVisibility(boolean z) {
        int i;
        IconView iconView = this.mLeftImg;
        if (z) {
            i = 0;
        } else {
            i = 8;
        }
        iconView.setVisibility(i);
    }

    public void setRightBackgroundResource(String str) {
        this.mRightImg.setText(str);
    }

    public void setRightIconText(String str) {
        this.mRightImg.setVisibility(8);
        this.mRightIcon.setVisibility(0);
        this.mRightIcon.setText(str);
    }

    public void setShareVisibility(boolean z) {
        int i;
        LinearLayout linearLayout = this.mShareLL;
        if (z) {
            i = 0;
        } else {
            i = 8;
        }
        linearLayout.setVisibility(i);
    }

    public void setTitle(String str) {
        l.O(this.mTitle, str);
    }

    public CommonTitleBar(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        TypedArray obtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet, com.xunmeng.pinduoduo.a.ak, 0, 0);
        this.showBack = obtainStyledAttributes.getBoolean(0, false);
        this.showShare = obtainStyledAttributes.getBoolean(1, false);
        this.showTitle = obtainStyledAttributes.getBoolean(2, false);
        this.title = obtainStyledAttributes.getString(3);
        obtainStyledAttributes.recycle();
        initViews(context);
    }

    private void initViews(Context context) {
        int i;
        int i2;
        View inflate = LayoutInflater.from(context).inflate(R.layout.pdd_res_0x7f0c00a4, this);
        this.mBackLL = (LinearLayout) inflate.findViewById(R.id.pdd_res_0x7f090dd7);
        this.mLeftImg = (IconView) inflate.findViewById(R.id.pdd_res_0x7f090afc);
        this.mShareLL = (LinearLayout) inflate.findViewById(R.id.pdd_res_0x7f090f41);
        this.mRightImg = (IconView) inflate.findViewById(R.id.pdd_res_0x7f090c02);
        this.mTitle = (TextView) inflate.findViewById(R.id.tv_title);
        this.mRightIcon = (IconView) inflate.findViewById(R.id.pdd_res_0x7f090bd6);
        this.mBackLL.setOnClickListener(this);
        this.mShareLL.setOnClickListener(this);
        l.O(this.mTitle, this.title);
        TextView textView = this.mTitle;
        int i3 = 0;
        if (this.showTitle) {
            i = 0;
        } else {
            i = 8;
        }
        textView.setVisibility(i);
        IconView iconView = this.mLeftImg;
        if (this.showBack) {
            i2 = 0;
        } else {
            i2 = 8;
        }
        iconView.setVisibility(i2);
        IconView iconView2 = this.mRightImg;
        if (!this.showShare) {
            i3 = 8;
        }
        iconView2.setVisibility(i3);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        OnTitleBarListener onTitleBarListener;
        if (view.getId() == R.id.pdd_res_0x7f090dd7) {
            OnTitleBarListener onTitleBarListener2 = this.listener;
            if (onTitleBarListener2 != null) {
                onTitleBarListener2.onBack(view);
            }
        } else if (view.getId() == R.id.pdd_res_0x7f090f41 && (onTitleBarListener = this.listener) != null) {
            onTitleBarListener.onShare(view);
        }
    }

    public void setLeftIconText(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        this.mLeftImg.setVisibility(0);
        this.mLeftImg.setText(str);
    }

    public void setOnTitleBarListener(OnTitleBarListener onTitleBarListener) {
        this.listener = onTitleBarListener;
    }

    public TextView getTitleView() {
        return this.mTitle;
    }
}
