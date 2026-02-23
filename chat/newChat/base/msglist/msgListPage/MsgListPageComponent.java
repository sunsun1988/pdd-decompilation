package com.xunmeng.pinduoduo.chat.newChat.base.msglist.msgListPage;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import com.xunmeng.pinduoduo.chat.api.foundation.m;
import com.xunmeng.pinduoduo.chat.foundation.baseComponent.Event;
import com.xunmeng.pinduoduo.chat.foundation.baseComponent.uiComponent.AbsUIComponent;
import com.xunmeng.pinduoduo.chat.newChat.base.msglist.MsgPageProps;
import com.xunmeng.pinduoduo.chat.newChat.base.msglist.bubble.BubblePanelComponent;
import com.xunmeng.pinduoduo.chat.newChat.base.msglist.header.HeaderComponent;
import com.xunmeng.pinduoduo.chat.newChat.base.msglist.header.noticebar.MomentsHeaderNoticeBarComponent;
import com.xunmeng.pinduoduo.chat.newChat.base.msglist.inputPanel.InputPanelComponent;
import com.xunmeng.pinduoduo.chat.newChat.base.msglist.inputPanel.VoiceMsgInputComponent;
import com.xunmeng.pinduoduo.chat.newChat.base.msglist.msgFlow.MsgFlowComponent;
import com.xunmeng.pinduoduo.chat.newChat.base.msglist.multiSelectPanel.MultiSelectComponent;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class MsgListPageComponent extends AbsUIComponent<MsgPageProps> {
    private BubblePanelComponent bubblePanelComponent;
    private HeaderComponent headerComponent;
    private InputPanelComponent inputPanelComponent;
    private com.xunmeng.pinduoduo.chat.foundation.baseComponent.e mOutEventHandler;
    private com.xunmeng.pinduoduo.chat.newChat.base.msglist.msgListPage.a.a mPresenter;
    private MsgFlowComponent msgFlowComponent;
    private MultiSelectComponent multiSelectComponent;
    private MomentsHeaderNoticeBarComponent noticeBarComponent;
    private View rootView;
    private VoiceMsgInputComponent voiceMsgInputComponent;

    private void addBubblePanel(MsgPageProps msgPageProps) {
        BubblePanelComponent bubblePanelComponent = new BubblePanelComponent();
        this.bubblePanelComponent = bubblePanelComponent;
        addChildComponent(bubblePanelComponent, getContext(), this.rootView, msgPageProps);
    }

    private void addHeader(MsgPageProps msgPageProps) {
        this.headerComponent = new HeaderComponent();
        addChildComponent(this.headerComponent, getContext(), (LinearLayout) this.rootView.findViewById(R.id.pdd_res_0x7f090589), msgPageProps);
    }

    private void addMsgFlow(MsgPageProps msgPageProps) {
        this.msgFlowComponent = new MsgFlowComponent();
        addChildComponent(this.msgFlowComponent, getContext(), (LinearLayout) this.rootView.findViewById(R.id.pdd_res_0x7f09058b), msgPageProps);
    }

    private void addMultiBottomPanel(MsgPageProps msgPageProps) {
        this.multiSelectComponent = new MultiSelectComponent();
        addChildComponent(this.multiSelectComponent, getContext(), (LinearLayout) this.rootView.findViewById(R.id.pdd_res_0x7f09058d), msgPageProps);
    }

    private void addNoticeBarComponent(MsgPageProps msgPageProps) {
        this.noticeBarComponent = new MomentsHeaderNoticeBarComponent();
        addChildComponent(this.noticeBarComponent, getContext(), (LinearLayout) this.rootView.findViewById(R.id.pdd_res_0x7f0901c4), msgPageProps);
    }

    private void addVoiceMsgInputComponent(MsgPageProps msgPageProps) {
        this.voiceMsgInputComponent = new VoiceMsgInputComponent();
        addChildComponent(this.voiceMsgInputComponent, getContext(), (LinearLayout) this.rootView.findViewById(R.id.pdd_res_0x7f090203), msgPageProps);
    }

    private void start() {
        com.xunmeng.pinduoduo.chat.newChat.base.msglist.msgListPage.a.a aVar = new com.xunmeng.pinduoduo.chat.newChat.base.msglist.msgListPage.a.a(this, getProps());
        this.mPresenter = aVar;
        aVar.b();
        com.xunmeng.pinduoduo.chat.newChat.base.msglist.b.a.a().b(this);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.xunmeng.pinduoduo.chat.foundation.baseComponent.uiComponent.AbsUIComponent
    public boolean handleSingleEvent(Event event) {
        com.xunmeng.pinduoduo.chat.foundation.baseComponent.e eVar = this.mOutEventHandler;
        if (eVar != null && eVar.handleEvent(event)) {
            return true;
        }
        return false;
    }

    private void addBackgroundLayoutPlugin(MsgPageProps msgPageProps) {
        AbsUIComponent absUIComponent = (AbsUIComponent) m.b.a(msgPageProps).g(h.f12645a).g(i.f12646a).g(j.f12647a).b();
        if (absUIComponent != null) {
            addChildComponent(absUIComponent, getContext(), (LinearLayout) this.rootView.findViewById(R.id.pdd_res_0x7f090588), msgPageProps);
        }
    }

    private void addHeaderBelowLayoutPlugin(MsgPageProps msgPageProps) {
        AbsUIComponent absUIComponent = (AbsUIComponent) m.b.a(msgPageProps).g(x.f12663a).g(y.f12664a).g(z.f12665a).b();
        if (absUIComponent != null) {
            addChildComponent(absUIComponent, getContext(), (LinearLayout) this.rootView.findViewById(R.id.pdd_res_0x7f09018e), msgPageProps);
        }
    }

    private void addInputPanel(MsgPageProps msgPageProps) {
        if (!com.xunmeng.pinduoduo.aop_defensor.p.g((Boolean) m.b.a(msgPageProps).g(u.f12660a).g(v.f12661a).g(w.f12662a).c(true))) {
            return;
        }
        this.inputPanelComponent = new InputPanelComponent();
        addChildComponent(this.inputPanelComponent, getContext(), (LinearLayout) this.rootView.findViewById(R.id.pdd_res_0x7f09058a), msgPageProps);
    }

    private void addLegoFloatWindowLayout(MsgPageProps msgPageProps) {
        AbsUIComponent absUIComponent = (AbsUIComponent) m.b.a(msgPageProps).g(n.f12653a).g(o.f12654a).g(q.f12656a).b();
        if (com.xunmeng.pinduoduo.chat.foundation.utils.ab.f() && absUIComponent != null) {
            addChildComponent(absUIComponent, getContext(), (LinearLayout) this.rootView.findViewById(R.id.pdd_res_0x7f0901d7), msgPageProps);
        }
    }

    private void addLogicComponent(MsgPageProps msgPageProps) {
        List list = (List) m.b.a(msgPageProps).g(r.f12657a).g(s.f12658a).g(t.f12659a).c(new ArrayList());
        if (list != null && com.xunmeng.pinduoduo.aop_defensor.l.u(list) > 0) {
            Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(list);
            while (V.hasNext()) {
                addChildComponent((AbsUIComponent) V.next(), getContext(), (LinearLayout) this.rootView.findViewById(R.id.pdd_res_0x7f0901d8), msgPageProps);
            }
        }
    }

    private void addMsgFlowBelowLayoutPlugin(MsgPageProps msgPageProps) {
        AbsUIComponent absUIComponent = (AbsUIComponent) m.b.a(msgPageProps).g(k.f12648a).g(l.f12649a).g(m.f12650a).b();
        if (absUIComponent != null) {
            addChildComponent(absUIComponent, getContext(), (LinearLayout) this.rootView.findViewById(R.id.pdd_res_0x7f09058c), msgPageProps);
        }
    }

    private void addPageBannerComponent(MsgPageProps msgPageProps) {
        AbsUIComponent absUIComponent = (AbsUIComponent) m.b.a(msgPageProps).g(d.f12641a).g(e.f12642a).g(p.f12655a).b();
        if (absUIComponent != null) {
            addChildComponent(absUIComponent, getContext(), (LinearLayout) this.rootView.findViewById(R.id.pdd_res_0x7f090df9), msgPageProps);
        }
    }

    private void addPageHeaderComponent(MsgPageProps msgPageProps) {
        AbsUIComponent absUIComponent = (AbsUIComponent) m.b.a(msgPageProps).g(aa.f12638a).g(f.f12643a).g(g.f12644a).b();
        if (absUIComponent != null) {
            addChildComponent(absUIComponent, getContext(), (LinearLayout) this.rootView.findViewById(R.id.pdd_res_0x7f0901da), msgPageProps);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.xunmeng.pinduoduo.chat.foundation.baseComponent.uiComponent.AbsUIComponent
    public void handleBroadcastEvent(Event event) {
        super.handleBroadcastEvent(event);
        com.xunmeng.pinduoduo.chat.foundation.baseComponent.e eVar = this.mOutEventHandler;
        if (eVar != null) {
            eVar.handleEvent(event);
        }
        com.xunmeng.pinduoduo.chat.newChat.base.msglist.msgListPage.a.a aVar = this.mPresenter;
        if (aVar != null) {
            aVar.e(event);
        }
    }

    @Override // com.xunmeng.pinduoduo.chat.foundation.baseComponent.uiComponent.AbsUIComponent
    public void onComponentCreate(Context context, View view, MsgPageProps msgPageProps) {
        super.onComponentCreate(context, view, (View) msgPageProps);
        this.rootView = LayoutInflater.from(context).inflate(R.layout.pdd_res_0x7f0c00e7, (ViewGroup) view, false);
        addMsgFlow(msgPageProps);
        addHeader(msgPageProps);
        addInputPanel(msgPageProps);
        addBubblePanel(msgPageProps);
        addMultiBottomPanel(msgPageProps);
        addVoiceMsgInputComponent(msgPageProps);
        addNoticeBarComponent(msgPageProps);
        addPageHeaderComponent(msgPageProps);
        addHeaderBelowLayoutPlugin(msgPageProps);
        addBackgroundLayoutPlugin(msgPageProps);
        addMsgFlowBelowLayoutPlugin(msgPageProps);
        addPageBannerComponent(msgPageProps);
        addLegoFloatWindowLayout(msgPageProps);
        addLogicComponent(msgPageProps);
        this.mUIView = this.rootView;
        start();
    }

    @Override // com.xunmeng.pinduoduo.chat.foundation.baseComponent.uiComponent.AbsLifecycleUIComponent
    public void onComponentDestroy() {
        super.onComponentDestroy();
        this.mPresenter.d();
        com.xunmeng.pinduoduo.chat.newChat.base.msglist.b.a.a().c(this);
    }

    @Override // com.xunmeng.pinduoduo.chat.foundation.baseComponent.uiComponent.AbsLifecycleUIComponent
    public void onComponentResume() {
        super.onComponentResume();
        this.mPresenter.c();
    }

    public final void addComponentEventHandler(com.xunmeng.pinduoduo.chat.foundation.baseComponent.e eVar) {
        this.mOutEventHandler = eVar;
    }

    @Override // com.xunmeng.pinduoduo.chat.foundation.baseComponent.uiComponent.a
    public String getName() {
        return "MsgListPageComponent";
    }

    @Override // com.xunmeng.pinduoduo.chat.foundation.baseComponent.uiComponent.AbsLifecycleUIComponent
    public void onComponentPause() {
        super.onComponentPause();
    }
}
