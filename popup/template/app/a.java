package com.xunmeng.pinduoduo.popup.template.app;

import android.support.v4.app.Fragment;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.base.widget.loading.LoadingType;
import com.xunmeng.pinduoduo.base.widget.loading.LoadingViewHolder;
import com.xunmeng.pinduoduo.popup.base.PopupState;
import com.xunmeng.pinduoduo.popup.entity.PopupEntity;
import com.xunmeng.pinduoduo.popup.i.c;
import com.xunmeng.pinduoduo.popup.template.base.n;
import com.xunmeng.pinduoduo.popup.v.b;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public abstract class a extends com.xunmeng.pinduoduo.popup.template.base.a implements n, com.xunmeng.pinduoduo.popup.v.a {
    public Fragment fragment;
    protected LoadingViewHolder loadingViewHolder;
    protected View view;

    protected abstract View onCreateView(ViewGroup viewGroup);

    /* JADX INFO: Access modifiers changed from: protected */
    public void onViewCreated(View view) {
        if (view == null) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00074wU", "0");
            dismiss();
        } else if (view.getParent() != this.popupRoot) {
            this.popupRoot.addView(view, new FrameLayout.LayoutParams(-1, -1));
        }
    }

    public a(PopupEntity popupEntity) {
        super(popupEntity);
        this.loadingViewHolder = new LoadingViewHolder();
    }

    @Override // com.xunmeng.pinduoduo.popup.template.base.a
    public void hideLoading() {
        super.hideLoading();
        this.loadingViewHolder.hideLoading();
    }

    @Override // com.xunmeng.pinduoduo.popup.template.base.a, com.xunmeng.pinduoduo.popup.base.c
    public void load() {
        super.load();
        lambda$moveToState$2$AbstractPopupTemplate(PopupState.LOADING);
        View onCreateView = onCreateView(this.popupRoot);
        this.view = onCreateView;
        onViewCreated(onCreateView);
        if (!delayShow()) {
            show();
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.xunmeng.pinduoduo.popup.template.base.a
    public void onCreate() {
        super.onCreate();
        if (this.popupTemplateHost instanceof c) {
            this.fragment = ((c) this.popupTemplateHost).getFragment();
        }
    }

    @Override // com.xunmeng.pinduoduo.popup.template.base.a, com.xunmeng.pinduoduo.popup.base.c
    public void setCoordinatorVisibility(boolean z) {
        super.setCoordinatorVisibility(z);
        setTemplateVisible(z);
    }

    @Override // com.xunmeng.pinduoduo.popup.template.base.a
    public void showLoading() {
        super.showLoading();
        this.loadingViewHolder.showLoading((View) this.uniPopupHostContainer, com.pushsdk.a.d, LoadingType.BLACK, true);
    }

    @Override // com.xunmeng.pinduoduo.popup.v.a
    public void addNativePopupListener(b bVar) {
        addTemplateListener(bVar);
    }

    @Override // com.xunmeng.pinduoduo.popup.v.a
    public void removeNativePopupListener(b bVar) {
        removeTemplateListener(bVar);
    }

    @Deprecated
    protected void setTemplateVisible(boolean z) {
    }

    public Fragment getFragment() {
        return this.fragment;
    }

    public View getView() {
        return this.view;
    }
}
