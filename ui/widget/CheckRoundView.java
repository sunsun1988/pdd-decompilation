package com.xunmeng.pinduoduo.ui.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import com.xunmeng.pinduoduo.a;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.app_base_ui.widget.IconView;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class CheckRoundView extends FrameLayout {
    private CheckCallback mCallback;
    private IconView mChosenView;
    private boolean mIsChosen;
    private IconView mNotChosenView;

    /* compiled from: Pdd */
    /* loaded from: classes6.dex */
    public interface CheckCallback {
        void onCheckChange(boolean z);
    }

    public CheckRoundView(Context context) {
        this(context, null);
    }

    public CheckRoundView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    private void obtainAttributes(Context context, AttributeSet attributeSet) {
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, a.W);
        String string = obtainStyledAttributes.getString(0);
        String string2 = obtainStyledAttributes.getString(3);
        int color = obtainStyledAttributes.getColor(1, -1);
        int color2 = obtainStyledAttributes.getColor(4, -1);
        int dimensionPixelSize = obtainStyledAttributes.getDimensionPixelSize(2, -1);
        obtainStyledAttributes.recycle();
        if (!TextUtils.isEmpty(string)) {
            this.mChosenView.setText(string);
        }
        if (!TextUtils.isEmpty(string2)) {
            this.mNotChosenView.setText(string2);
        }
        if (color >= 0) {
            this.mChosenView.setTextColor(color);
        }
        if (color2 >= 0) {
            this.mNotChosenView.setTextColor(color2);
        }
        if (dimensionPixelSize >= 0) {
            float f = dimensionPixelSize;
            this.mChosenView.setTextSize(f);
            this.mNotChosenView.setTextSize(f);
        }
    }

    public void setChosen(boolean z) {
        this.mIsChosen = z;
        if (z) {
            this.mChosenView.setVisibility(0);
            this.mNotChosenView.setVisibility(8);
        } else {
            this.mChosenView.setVisibility(8);
            this.mNotChosenView.setVisibility(0);
        }
        CheckCallback checkCallback = this.mCallback;
        if (checkCallback != null) {
            checkCallback.onCheckChange(this.mIsChosen);
        }
    }

    public CheckRoundView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.mIsChosen = true;
        initView();
        obtainAttributes(context, attributeSet);
    }

    private void initView() {
        l.N(getContext(), R.layout.pdd_res_0x7f0c00b9, this);
        this.mChosenView = (IconView) findViewById(R.id.pdd_res_0x7f09043c);
        this.mNotChosenView = (IconView) findViewById(R.id.pdd_res_0x7f0910e2);
        setOnClickListener(new View.OnClickListener() { // from class: com.xunmeng.pinduoduo.ui.widget.CheckRoundView.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                CheckRoundView checkRoundView = CheckRoundView.this;
                checkRoundView.setChosen(!checkRoundView.mIsChosen);
            }
        });
    }

    public void setCallback(CheckCallback checkCallback) {
        this.mCallback = checkCallback;
    }

    public boolean isChosen() {
        return this.mIsChosen;
    }
}
