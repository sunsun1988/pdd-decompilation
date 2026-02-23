package com.xunmeng.pinduoduo.social.topic.component;

import android.arch.lifecycle.MutableLiveData;
import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.aimi.android.common.util.BarUtils;
import com.xunmeng.pinduoduo.app_base_ui.widget.ErrorStateView;
import com.xunmeng.pinduoduo.popup.entity.PopupInfoModel;
import com.xunmeng.pinduoduo.popup.page.PopupLoadResult;
import com.xunmeng.pinduoduo.social.common.component.Event;
import com.xunmeng.pinduoduo.social.topic.base.BaseTopicFragment;
import com.xunmeng.pinduoduo.social.topic.base.j;
import com.xunmeng.pinduoduo.social.topic.component.page.TopicMomentsPageComponent;
import com.xunmeng.pinduoduo.social.topic.viewmodel.BaseTopicViewModel;
import com.xunmeng.pinduoduo.timeline.extension.interfaces.ISocialKeyboardWindowService;
import com.xunmeng.router.Router;
import java.util.Map;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public abstract class AbsTopicMomentComponentFragment<DR extends com.xunmeng.pinduoduo.social.topic.base.j, VM extends BaseTopicViewModel<DR>> extends BaseTopicFragment<DR, VM> implements com.xunmeng.pinduoduo.popup.page.a {
    private final TopicMomentsPageComponent g = new TopicMomentsPageComponent();
    private final ISocialKeyboardWindowService h = (ISocialKeyboardWindowService) Router.build("app_route_social_keyboard_service").getGlobalService(ISocialKeyboardWindowService.class);

    protected abstract com.xunmeng.pinduoduo.social.topic.component.c.b c(boolean z);

    /* JADX INFO: Access modifiers changed from: protected */
    public boolean a(Event<?> event) {
        if (TextUtils.equals(event.name, "event_back_click")) {
            if (r()) {
                i();
                com.xunmeng.pinduoduo.arch.foundation.b.f.c(getActivity()).f(d.b);
                return true;
            }
            return true;
        }
        return false;
    }

    private void i() {
        if (!com.xunmeng.pinduoduo.util.a.d(getActivity())) {
            this.h.hide();
        }
    }

    private void j(View view) {
        ErrorStateView errorStateView = (ErrorStateView) view.findViewById(R.id.pdd_res_0x7f09011d);
        if (errorStateView != null) {
            errorStateView.setOnRetryListener(this);
        }
    }

    @Override // com.xunmeng.pinduoduo.popup.page.a
    public boolean cA() {
        return com.xunmeng.pinduoduo.popup.page.b.c(this);
    }

    @Override // com.xunmeng.pinduoduo.popup.page.a
    public PopupLoadResult cC(PopupInfoModel popupInfoModel) {
        return com.xunmeng.pinduoduo.popup.page.b.e(this, popupInfoModel);
    }

    @Override // com.xunmeng.pinduoduo.popup.page.a
    public boolean cz() {
        return com.xunmeng.pinduoduo.popup.page.b.a(this);
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.PDDFragment
    protected View initView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        boolean g = com.xunmeng.pinduoduo.aop_defensor.p.g((Boolean) com.xunmeng.pinduoduo.arch.foundation.b.f.c(getActivity()).h(a.f22471a).h(b.f22476a).j(false));
        if (getActivity() != null) {
            if (g) {
                if (com.xunmeng.pinduoduo.social.common.util.f.b(getActivity())) {
                    com.xunmeng.pinduoduo.social.common.util.f.a(getActivity(), true);
                } else {
                    BarUtils.n(getActivity().getWindow(), Integer.MIN_VALUE);
                }
            }
            this.g.onComponentCreate((Context) getActivity(), (View) viewGroup, c(g));
            this.g.iEventHandler = new com.xunmeng.pinduoduo.social.common.component.a(this) { // from class: com.xunmeng.pinduoduo.social.topic.component.c
                private final AbsTopicMomentComponentFragment b;

                @Override // com.xunmeng.pinduoduo.social.common.component.a
                public boolean a(Event event) {
                    return this.b.a(event);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.b = this;
                }
            };
            getLifecycle().a(this.g);
        }
        return this.g.mUiView;
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.PDDFragment
    public void onBecomeVisible(final boolean z) {
        super.onBecomeVisible(z);
        com.xunmeng.pinduoduo.arch.foundation.b.f.c(this.g.getProps()).h(e.f22479a).h(f.f22538a).f(new com.xunmeng.pinduoduo.arch.foundation.a.a(z) { // from class: com.xunmeng.pinduoduo.social.topic.component.g
            private final boolean b;

            @Override // com.xunmeng.pinduoduo.arch.foundation.a.a
            public void a(Object obj) {
                ((MutableLiveData) obj).setValue(Boolean.valueOf(this.b));
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.b = z;
            }
        });
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.BaseFragment, com.xunmeng.pinduoduo.app_base_ui.widget.OnRetryListener
    public void onRetry() {
        super.onRetry();
        if (this.n != null) {
            this.n.c();
        }
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.BaseFragment, android.support.v4.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        j(view);
    }

    @Override // com.xunmeng.pinduoduo.popup.page.a
    public void Q(Map map) {
        com.xunmeng.pinduoduo.popup.page.b.b(this, map);
    }

    @Override // com.xunmeng.pinduoduo.popup.page.a
    public void cB(Map map) {
        com.xunmeng.pinduoduo.popup.page.b.d(this, map);
    }

    public TopicMomentsPageComponent d() {
        return this.g;
    }
}
