package com.xunmeng.pinduoduo.social.topic.base;

import android.arch.lifecycle.ViewModelProvider;
import android.arch.lifecycle.ViewModelProviders;
import android.os.Bundle;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.pinduoduo.base.fragment.PDDFragment;
import com.xunmeng.pinduoduo.social.common.internal.RegisterEvent;
import com.xunmeng.pinduoduo.social.topic.base.j;
import com.xunmeng.pinduoduo.social.topic.viewmodel.BaseTopicViewModel;
import com.xunmeng.pinduoduo.timeline.guidance.PXQPageTipMediatorV2;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public abstract class BaseTopicFragment<DR extends j, VM extends BaseTopicViewModel<DR>> extends PDDFragment {
    private final PXQPageTipMediatorV2 c = new PXQPageTipMediatorV2();
    protected VM n;
    public boolean o;

    protected void b() {
        VM q = q();
        this.n = q;
        if (q == null) {
            try {
                if (getActivity() != null) {
                    ViewModelProvider of = ViewModelProviders.of(getActivity());
                    Type genericSuperclass = getClass().getGenericSuperclass();
                    genericSuperclass.getClass();
                    this.n = (VM) of.get((Class) ((ParameterizedType) genericSuperclass).getActualTypeArguments()[1]);
                    PLog.logD("BaseTopicFragment", "onCreate:viewModel is " + this.n, "0");
                }
            } catch (Exception unused) {
            }
        }
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.BaseFragment, android.support.v4.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        b();
        RegisterEvent registerEvent = (RegisterEvent) getClass().getAnnotation(RegisterEvent.class);
        if (registerEvent != null) {
            registerEvent(registerEvent.value());
        }
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.BaseFragment, android.support.v4.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        RegisterEvent registerEvent = (RegisterEvent) getClass().getAnnotation(RegisterEvent.class);
        if (registerEvent != null) {
            unRegisterEvent(registerEvent.value());
        }
        if (com.xunmeng.pinduoduo.social.topic.b.b.e()) {
            p().hideAllPopup();
        }
    }

    public boolean r() {
        if (isAdded() && !com.xunmeng.pinduoduo.util.a.c(getContext())) {
            return true;
        }
        return false;
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.BaseFragment
    public void showErrorStateView(int i) {
        super.showErrorStateView(i);
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.BaseFragment
    public void dismissErrorStateView() {
        super.dismissErrorStateView();
    }

    public PXQPageTipMediatorV2 p() {
        return this.c;
    }

    protected VM q() {
        return null;
    }
}
