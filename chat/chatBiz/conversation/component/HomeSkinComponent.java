package com.xunmeng.pinduoduo.chat.chatBiz.conversation.component;

import android.app.Activity;
import android.content.Context;
import android.view.View;
import com.xunmeng.pinduoduo.chat.api.foundation.m;
import com.xunmeng.pinduoduo.chat.chatBiz.conversation.bean.ConvPageProps;
import com.xunmeng.pinduoduo.chat.chatBiz.conversation.e.ae;
import com.xunmeng.pinduoduo.chat.foundation.baseComponent.Event;
import com.xunmeng.pinduoduo.chat.foundation.baseComponent.uiComponent.AbsUIComponent;
import com.xunmeng.pinduoduo.home.base.entity.HomeTabList;
import com.xunmeng.pinduoduo.home.base.skin.SkinConfig;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class HomeSkinComponent extends AbsUIComponent<ConvPageProps> implements com.xunmeng.pinduoduo.home.base.skin.c {
    private HomeTabList mHomeTabList;

    private void dispatchHomeSkinChangedEvent(com.xunmeng.pinduoduo.chat.chatBiz.conversation.bean.b bVar) {
        dispatchSingleEvent(Event.obtain("home_skin_changed", bVar));
    }

    private boolean isSkinConfigValid() {
        HomeTabList homeTabList = this.mHomeTabList;
        if (homeTabList != null && homeTabList.top_skin != null && this.mHomeTabList.top_skin.other_page != null) {
            return true;
        }
        return false;
    }

    private void resetColorToDefault() {
        com.xunmeng.pinduoduo.chat.chatBiz.conversation.bean.b bVar = new com.xunmeng.pinduoduo.chat.chatBiz.conversation.bean.b();
        Context context = getContext();
        if (context != null) {
            bVar.b = context.getResources().getColor(R.color.pdd_res_0x7f060321);
        }
        dispatchHomeSkinChangedEvent(bVar);
    }

    private void setThemeColor() {
        com.xunmeng.pinduoduo.chat.chatBiz.conversation.bean.b bVar = new com.xunmeng.pinduoduo.chat.chatBiz.conversation.bean.b();
        SkinConfig skinConfig = (SkinConfig) m.b.a(this.mHomeTabList).g(w.f10295a).b();
        String str = (String) m.b.a(skinConfig).g(x.f10296a).g(y.f10297a).c("#333333");
        com.xunmeng.pinduoduo.chat.chatBiz.conversation.e.a.b("HomeSkinComponent", "setThemeColor titleColorStr: %s", str);
        if (ae.b()) {
            String str2 = (String) m.b.a(skinConfig).g(z.f10298a).g(aa.f10274a).g(ab.f10275a).g(ac.f10276a).g(t.f10292a).g(u.f10293a).c("#58595b");
            com.xunmeng.pinduoduo.chat.chatBiz.conversation.e.a.b("HomeSkinComponent", "setThemeColor right: %s", str2);
            bVar.c = com.xunmeng.pinduoduo.chat.foundation.utils.j.a(str2);
        }
        bVar.f10142a = com.xunmeng.pinduoduo.chat.foundation.utils.j.a(str);
        bVar.b = 0;
        dispatchHomeSkinChangedEvent(bVar);
    }

    @Override // com.xunmeng.pinduoduo.home.base.skin.c
    public void onSkinChanged(String str, HomeTabList homeTabList) {
        this.mHomeTabList = homeTabList;
        com.xunmeng.pinduoduo.home.base.skin.d skinProvider = getSkinProvider();
        if (isSkinConfigValid() && skinProvider != null && skinProvider.d(getSceneName())) {
            setThemeColor();
        } else {
            resetColorToDefault();
        }
    }

    private com.xunmeng.pinduoduo.home.base.skin.d getSkinProvider() {
        Activity activity = (Activity) m.b.a(getProps()).g(s.f10291a).g(v.f10294a).b();
        if (activity instanceof com.xunmeng.pinduoduo.home.base.skin.d) {
            return (com.xunmeng.pinduoduo.home.base.skin.d) activity;
        }
        return null;
    }

    private void trySetThemeColor() {
        com.xunmeng.pinduoduo.home.base.skin.d skinProvider;
        if (com.xunmeng.pinduoduo.home.base.skin.a.a() && (skinProvider = getSkinProvider()) != null) {
            this.mHomeTabList = skinProvider.c(getSceneName());
            skinProvider.e(getSceneName(), this);
            if (isSkinConfigValid() && skinProvider.d(getSceneName())) {
                setThemeColor();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void lambda$onComponentDestroy$0$HomeSkinComponent(com.xunmeng.pinduoduo.home.base.skin.d dVar) {
        dVar.f(getSceneName());
    }

    @Override // com.xunmeng.pinduoduo.chat.foundation.baseComponent.uiComponent.AbsUIComponent
    public void onComponentCreate(Context context, View view, ConvPageProps convPageProps) {
        super.onComponentCreate(context, view, (View) convPageProps);
        trySetThemeColor();
    }

    @Override // com.xunmeng.pinduoduo.chat.foundation.baseComponent.uiComponent.AbsLifecycleUIComponent
    public void onComponentDestroy() {
        super.onComponentDestroy();
        com.xunmeng.pinduoduo.chat.api.foundation.m.a(getSkinProvider(), new com.xunmeng.pinduoduo.chat.api.foundation.c(this) { // from class: com.xunmeng.pinduoduo.chat.chatBiz.conversation.component.r

            /* renamed from: a  reason: collision with root package name */
            private final HomeSkinComponent f10290a;

            @Override // com.xunmeng.pinduoduo.chat.api.foundation.c
            public void accept(Object obj) {
                this.f10290a.lambda$onComponentDestroy$0$HomeSkinComponent((com.xunmeng.pinduoduo.home.base.skin.d) obj);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f10290a = this;
            }
        });
    }

    @Override // com.xunmeng.pinduoduo.chat.foundation.baseComponent.uiComponent.a
    public String getName() {
        return "HomeSkinComponent";
    }

    @Override // com.xunmeng.pinduoduo.home.base.skin.c
    public String getSceneName() {
        return "scene_chat_list";
    }
}
