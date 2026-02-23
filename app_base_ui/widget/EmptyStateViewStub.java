package com.xunmeng.pinduoduo.app_base_ui.widget;

import android.content.Context;
import android.text.TextUtils;
import android.view.ViewStub;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class EmptyStateViewStub implements IErrorState {
    private Context mContext;
    private int mDrawableResId;
    private String mHint;
    private OnRetryListener mOnRetryListener;
    private ViewStub mViewStub;

    public AbsErrorStateView inflate() {
        AbsErrorStateView absErrorStateView = (AbsErrorStateView) this.mViewStub.inflate();
        if (!TextUtils.isEmpty(this.mHint)) {
            absErrorStateView.setHint(this.mHint);
        }
        OnRetryListener onRetryListener = this.mOnRetryListener;
        if (onRetryListener != null) {
            absErrorStateView.setOnRetryListener(onRetryListener);
        }
        int i = this.mDrawableResId;
        if (i > 0) {
            absErrorStateView.setHintDrawableResource(i);
        }
        return absErrorStateView;
    }

    public EmptyStateViewStub(Context context, ViewStub viewStub) {
        this.mContext = context;
        this.mViewStub = viewStub;
    }

    @Override // com.xunmeng.pinduoduo.app_base_ui.widget.IErrorState
    public void init(Context context) {
    }

    @Override // com.xunmeng.pinduoduo.app_base_ui.widget.IErrorState
    public void setHint(String str) {
        this.mHint = str;
    }

    @Override // com.xunmeng.pinduoduo.app_base_ui.widget.IErrorState
    public void setHintDrawableResource(int i) {
        this.mDrawableResId = i;
    }

    @Override // com.xunmeng.pinduoduo.app_base_ui.widget.IErrorState
    public void setOnRetryListener(OnRetryListener onRetryListener) {
        this.mOnRetryListener = onRetryListener;
    }
}
