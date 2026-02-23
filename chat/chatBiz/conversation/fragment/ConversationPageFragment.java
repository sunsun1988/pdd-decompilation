package com.xunmeng.pinduoduo.chat.chatBiz.conversation.fragment;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.aimi.android.common.stat.EventTrackInfo;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.base.fragment.PDDFragment;
import com.xunmeng.pinduoduo.basekit.message.Message0;
import com.xunmeng.pinduoduo.chat.api.foundation.m;
import com.xunmeng.pinduoduo.chat.chatBiz.conversation.bean.ConvPageProps;
import com.xunmeng.pinduoduo.chat.chatBiz.conversation.component.ConversationListComponent;
import com.xunmeng.pinduoduo.chat.chatBiz.conversation.component.ConversationPageComponent;
import com.xunmeng.pinduoduo.chat.chatBiz.conversation.component.HomeSkinComponent;
import com.xunmeng.pinduoduo.chat.chatBiz.conversation.e.ad;
import com.xunmeng.pinduoduo.chat.foundation.baseComponent.Event;
import com.xunmeng.pinduoduo.chat.foundation.baseComponent.uiComponent.AbsUIComponent;
import com.xunmeng.pinduoduo.chat.foundation.utils.s;
import com.xunmeng.pinduoduo.chat.foundation.utils.z;
import com.xunmeng.pinduoduo.widget.q;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class ConversationPageFragment extends PDDFragment implements com.xunmeng.pinduoduo.chat.chatBiz.conversation.a.c, s.a {

    /* renamed from: a  reason: collision with root package name */
    public static com.android.efix.a f10348a;
    private ConversationPageComponent i;
    private ConvPageProps j;
    private boolean k;
    @EventTrackInfo(key = "page_name", value = "new_chat_list")
    private String pageName;
    @EventTrackInfo(key = "page_sn", value = "10051")
    private String pageSn = "10051";

    private void l() {
        if (com.android.efix.d.c(new Object[0], this, f10348a, false, 21464).f1422a) {
            return;
        }
        registerEvent(Arrays.asList("delete_invalid_conversation"));
    }

    @Override // com.xunmeng.pinduoduo.widget.p
    public void T() {
        if (com.android.efix.d.c(new Object[0], this, f10348a, false, 21477).f1422a) {
            return;
        }
        q.b(this);
    }

    @Override // com.xunmeng.pinduoduo.widget.p
    public void U() {
        ConversationPageComponent conversationPageComponent;
        if (!com.android.efix.d.c(new Object[0], this, f10348a, false, 21425).f1422a && (conversationPageComponent = this.i) != null) {
            conversationPageComponent.dispatchSingleEvent(Event.obtain("fragment_bottom_double_tab", null));
        }
    }

    public com.xunmeng.pinduoduo.chat.chatBiz.conversation.bean.a b() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, f10348a, false, 21409);
        if (c.f1422a) {
            return (com.xunmeng.pinduoduo.chat.chatBiz.conversation.bean.a) c.b;
        }
        return (com.xunmeng.pinduoduo.chat.chatBiz.conversation.bean.a) m.b.a(this.i).g(e.f10353a).g(f.f10354a).b();
    }

    @Override // com.xunmeng.pinduoduo.widget.p
    public void cD() {
        if (com.android.efix.d.c(new Object[0], this, f10348a, false, 21466).f1422a) {
            return;
        }
        q.a(this);
    }

    @Override // com.xunmeng.pinduoduo.widget.p
    public void cE() {
        ConversationPageComponent conversationPageComponent;
        if (!com.android.efix.d.c(new Object[0], this, f10348a, false, 21439).f1422a && (conversationPageComponent = this.i) != null) {
            conversationPageComponent.dispatchSingleEvent(Event.obtain("fragment_bottom_tab_selected", null));
        }
    }

    public ConvPageProps d() {
        String str;
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, f10348a, false, 21444);
        if (c.f1422a) {
            return (ConvPageProps) c.b;
        }
        ConvPageProps convPageProps = new ConvPageProps();
        convPageProps.setFragment(this);
        convPageProps.setLogin(c());
        convPageProps.setElder(ad.a());
        if (c()) {
            str = com.aimi.android.common.auth.b.g();
        } else {
            str = null;
        }
        convPageProps.setUserId(str);
        List<Integer> arrayList = new ArrayList<>();
        if (c()) {
            if (ad.a()) {
                arrayList = Arrays.asList(2);
            } else if (z.B()) {
                arrayList = Arrays.asList(2, 8, 1, 0, 9, 6);
            } else {
                arrayList = Arrays.asList(0, 9, 2, 8, 1, 6);
            }
        }
        convPageProps.setSupportConvTypes(arrayList);
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(new HomeSkinComponent());
        convPageProps.setLogicComponents(arrayList2);
        com.xunmeng.pinduoduo.chat.chatBiz.conversation.e.a.a("ConversationPageFragment", "create props " + com.xunmeng.pinduoduo.chat.api.foundation.f.e(convPageProps));
        return convPageProps;
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.BaseFragment
    public Map<String, String> getEpvBackExtra() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, f10348a, false, 21406);
        if (c.f1422a) {
            return (Map) c.b;
        }
        final HashMap hashMap = new HashMap();
        m.b.a(this.i).g(c.f10351a).f(new com.xunmeng.pinduoduo.chat.api.foundation.c(hashMap) { // from class: com.xunmeng.pinduoduo.chat.chatBiz.conversation.fragment.d

            /* renamed from: a  reason: collision with root package name */
            private final Map f10352a;

            @Override // com.xunmeng.pinduoduo.chat.api.foundation.c
            public void accept(Object obj) {
                l.I(this.f10352a, "scroll_y", String.valueOf(((ConversationListComponent) ((AbsUIComponent) obj)).computeVerticalScrollOffset()));
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f10352a = hashMap;
            }
        });
        return hashMap;
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.PDDFragment
    public View initView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{layoutInflater, viewGroup, bundle}, this, f10348a, false, 21365);
        if (c.f1422a) {
            return (View) c.b;
        }
        this.i = new ConversationPageComponent();
        this.j = d();
        this.i.onComponentCreate((Context) getActivity(), (View) viewGroup, this.j);
        View view = this.i.mUIView;
        l();
        getLifecycle().a(this.i);
        return view;
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.PDDFragment
    public void onBecomeVisible(boolean z) {
        ConversationPageComponent conversationPageComponent;
        if (!com.android.efix.d.c(new Object[]{new Byte(z ? (byte) 1 : (byte) 0)}, this, f10348a, false, 21386).f1422a && (conversationPageComponent = this.i) != null) {
            conversationPageComponent.dispatchSingleEvent(Event.obtain("fragment_on_become_visible", Boolean.valueOf(z)));
        }
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.BaseFragment, android.support.v4.app.Fragment
    public void onCreate(Bundle bundle) {
        if (com.android.efix.d.c(new Object[]{bundle}, this, f10348a, false, 21343).f1422a) {
            return;
        }
        super.onCreate(bundle);
        Bundle arguments = getArguments();
        if (arguments != null) {
            this.k = arguments.getBoolean("page_login");
        } else if (bundle != null) {
            this.k = bundle.getBoolean("page_login");
        }
        com.xunmeng.pinduoduo.chat.chatBiz.conversation.e.a.a("ConversationPageFragment", "ConversationPageFragment onCreate, isLogin: " + this.k);
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.PDDFragment, com.xunmeng.pinduoduo.base.fragment.BaseFragment
    public void onReceive(Message0 message0) {
        ConversationPageComponent conversationPageComponent;
        if (!com.android.efix.d.c(new Object[]{message0}, this, f10348a, false, 21398).f1422a && (conversationPageComponent = this.i) != null) {
            conversationPageComponent.broadcastEvent(Event.obtain("conversation_on_receive_message", message0));
        }
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.PDDFragment, com.xunmeng.pinduoduo.base.fragment.BaseFragment, android.support.v4.app.Fragment
    public void onResume() {
        if (com.android.efix.d.c(new Object[0], this, f10348a, false, 21367).f1422a) {
            return;
        }
        super.onResume();
        if (!isHidden()) {
            hideSoftInputFromWindow(getContext(), this.rootView);
        }
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.BaseFragment, android.support.v4.app.Fragment
    public void onSaveInstanceState(Bundle bundle) {
        if (com.android.efix.d.c(new Object[]{bundle}, this, f10348a, false, 21361).f1422a) {
            return;
        }
        super.onSaveInstanceState(bundle);
        bundle.putBoolean("page_login", this.k);
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.BaseFragment
    public void statPV() {
        if (com.android.efix.d.c(new Object[0], this, f10348a, false, 21397).f1422a) {
            return;
        }
        ConversationPageComponent conversationPageComponent = this.i;
        if (conversationPageComponent != null) {
            conversationPageComponent.dispatchSingleEvent(Event.obtain("fragment_stat_pv", null));
        }
        super.statPV();
    }

    public boolean c() {
        return this.k;
    }
}
