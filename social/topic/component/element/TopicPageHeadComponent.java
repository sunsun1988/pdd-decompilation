package com.xunmeng.pinduoduo.social.topic.component.element;

import android.content.Context;
import android.support.v4.app.FragmentActivity;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.aimi.android.common.util.BarUtils;
import com.xunmeng.pinduoduo.social.common.component.AbsUiComponent;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class TopicPageHeadComponent extends AbsTopicUiComponent implements com.xunmeng.pinduoduo.social.topic.component.a.a {
    private View parentView;
    private View rootView;

    private void initView() {
        if (this.rootView != null) {
            if (getProps().g) {
                com.xunmeng.pinduoduo.arch.foundation.b.f.c(getProps().b).h(bg.f22510a).f(new com.xunmeng.pinduoduo.arch.foundation.a.a(this) { // from class: com.xunmeng.pinduoduo.social.topic.component.element.ay
                    private final TopicPageHeadComponent b;

                    @Override // com.xunmeng.pinduoduo.arch.foundation.a.a
                    public void a(Object obj) {
                        this.b.lambda$initView$1$TopicPageHeadComponent((FragmentActivity) obj);
                    }

                    /* JADX INFO: Access modifiers changed from: package-private */
                    {
                        this.b = this;
                    }
                });
                return;
            }
            View view = this.parentView;
            if (view != null) {
                view.setPadding(0, 0, 0, 0);
            }
        }
    }

    @Override // com.xunmeng.pinduoduo.social.topic.component.a.a
    public void setAlpha(float f) {
        boolean z;
        View view = this.parentView;
        if (view == null) {
            return;
        }
        if (f >= 1.0d) {
            z = true;
        } else {
            z = false;
        }
        if (f == 1.0f && view.getAlpha() == f) {
            return;
        }
        View view2 = this.parentView;
        if (z) {
            f = 1.0f;
        }
        view2.setAlpha(f);
    }

    private void addBackComponent() {
        AbsUiComponent absUiComponent = (AbsUiComponent) com.xunmeng.pinduoduo.arch.foundation.b.f.c(getProps()).h(bd.f22507a).h(be.f22508a).h(bf.f22509a).j(null);
        if (this.rootView != null && absUiComponent != null) {
            addChildComponent(absUiComponent, this.mContext, this.parentView, getProps());
        }
    }

    private void addTitleComponent() {
        AbsUiComponent absUiComponent = (AbsUiComponent) com.xunmeng.pinduoduo.arch.foundation.b.f.c(getProps()).h(ba.f22504a).h(bb.f22505a).h(bc.f22506a).j(null);
        if (this.rootView != null && absUiComponent != null) {
            addChildComponent(absUiComponent, this.mContext, this.parentView, getProps());
        }
    }

    private void iniAlphaListener(com.xunmeng.pinduoduo.social.topic.component.c.b bVar) {
        com.xunmeng.pinduoduo.arch.foundation.b.f.c(bVar).h(aw.f22502a).h(ax.f22503a).f(new com.xunmeng.pinduoduo.arch.foundation.a.a(this) { // from class: com.xunmeng.pinduoduo.social.topic.component.element.az
            private final TopicPageHeadComponent b;

            @Override // com.xunmeng.pinduoduo.arch.foundation.a.a
            public void a(Object obj) {
                this.b.lambda$iniAlphaListener$0$TopicPageHeadComponent((com.xunmeng.pinduoduo.social.topic.component.d.a) obj);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.b = this;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void lambda$initView$1$TopicPageHeadComponent(FragmentActivity fragmentActivity) {
        int l;
        if (com.xunmeng.pinduoduo.basekit.c.e.c(fragmentActivity)) {
            l = 0;
        } else {
            l = BarUtils.l(fragmentActivity);
        }
        View view = this.parentView;
        if (view != null) {
            view.setPadding(0, l, 0, 0);
        }
    }

    @Override // com.xunmeng.pinduoduo.social.common.component.AbsUiComponent
    public void onComponentCreate(Context context, View view, com.xunmeng.pinduoduo.social.topic.component.c.b bVar) {
        super.onComponentCreate(context, view, (View) bVar);
        this.rootView = LayoutInflater.from(context).inflate(R.layout.pdd_res_0x7f0c05a7, (ViewGroup) view);
        this.parentView = view;
        initView();
        addBackComponent();
        addTitleComponent();
        iniAlphaListener(bVar);
        this.mUiView = this.rootView;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void lambda$iniAlphaListener$0$TopicPageHeadComponent(com.xunmeng.pinduoduo.social.topic.component.d.a aVar) {
        aVar.a(this);
    }

    @Override // com.xunmeng.pinduoduo.social.common.component.b
    public String getName() {
        return "component_moments_page_head";
    }
}
