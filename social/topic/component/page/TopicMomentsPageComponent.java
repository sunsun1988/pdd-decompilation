package com.xunmeng.pinduoduo.social.topic.component.page;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.xunmeng.pinduoduo.social.common.component.AbsUiComponent;
import com.xunmeng.pinduoduo.social.common.component.Event;
import com.xunmeng.pinduoduo.social.topic.component.element.AbsTopicUiComponent;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class TopicMomentsPageComponent extends AbsTopicUiComponent {
    public com.xunmeng.pinduoduo.social.common.component.a iEventHandler;
    protected View rootView;

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.xunmeng.pinduoduo.social.common.component.AbsUiComponent
    public boolean handleSingleEvent(Event event) {
        com.xunmeng.pinduoduo.social.common.component.a aVar = this.iEventHandler;
        if (aVar != null && aVar.a(event)) {
            return true;
        }
        return false;
    }

    private void addAdditionComponent(View view) {
        AbsUiComponent absUiComponent = (AbsUiComponent) com.xunmeng.pinduoduo.arch.foundation.b.f.c(getProps()).h(i.f22553a).h(j.f22554a).h(k.f22555a).j(null);
        FrameLayout frameLayout = (FrameLayout) view.findViewById(R.id.pdd_res_0x7f091215);
        if (absUiComponent != null && frameLayout != null) {
            addChildComponent(absUiComponent, this.mContext, frameLayout, getProps());
        }
    }

    private void addBottomBelowListComponent(View view) {
        AbsUiComponent absUiComponent = (AbsUiComponent) com.xunmeng.pinduoduo.arch.foundation.b.f.c((com.xunmeng.pinduoduo.social.topic.component.c.b) getProps()).h(l.f22556a).h(c.f22547a).h(d.f22548a).j(null);
        FrameLayout frameLayout = (FrameLayout) view.findViewById(R.id.pdd_res_0x7f091217);
        if (absUiComponent != null && frameLayout != null) {
            frameLayout.setVisibility(0);
            addChildComponent(absUiComponent, this.mContext, frameLayout, (com.xunmeng.pinduoduo.social.topic.component.c.b) getProps());
        }
    }

    protected void addHeadComponent(View view) {
        AbsUiComponent absUiComponent = (AbsUiComponent) com.xunmeng.pinduoduo.arch.foundation.b.f.c(getProps()).h(f.f22550a).h(g.f22551a).h(h.f22552a).j(null);
        FrameLayout frameLayout = (FrameLayout) view.findViewById(R.id.pdd_res_0x7f09121c);
        if (absUiComponent != null && frameLayout != null) {
            addChildComponent(absUiComponent, this.mContext, frameLayout, getProps());
        }
    }

    protected void addMomentListComponent(View view) {
        AbsUiComponent absUiComponent = (AbsUiComponent) com.xunmeng.pinduoduo.arch.foundation.b.f.c(getProps()).h(a.f22545a).h(b.f22546a).h(e.f22549a).j(null);
        FrameLayout frameLayout = (FrameLayout) view.findViewById(R.id.pdd_res_0x7f09121f);
        if (absUiComponent != null && frameLayout != null) {
            addChildComponent(absUiComponent, this.mContext, frameLayout, getProps());
        }
    }

    protected void componentCreateView(Context context, ViewGroup viewGroup) {
        View inflate = LayoutInflater.from(context).inflate(getLayoutId(), viewGroup, false);
        this.rootView = inflate;
        if (inflate != null) {
            addHeadComponent(inflate);
            addMomentListComponent(this.rootView);
            addAdditionComponent(this.rootView);
            addBottomBelowListComponent(this.rootView);
        }
        this.mUiView = this.rootView;
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.xunmeng.pinduoduo.social.common.component.AbsUiComponent
    public void onComponentCreate(Context context, View view, com.xunmeng.pinduoduo.social.topic.component.c.b bVar) {
        super.onComponentCreate(context, view, (View) bVar);
        componentCreateView(context, (ViewGroup) view);
    }

    protected int getLayoutId() {
        return R.layout.pdd_res_0x7f0c05bd;
    }

    public String getName() {
        return "component_moments_page";
    }
}
