package com.xunmeng.pinduoduo.chat.mall.setting;

import android.os.Bundle;
import android.support.v7.widget.LinearLayoutManager;
import android.support.v7.widget.RecyclerView;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.aimi.android.common.entity.ForwardProps;
import com.aimi.android.common.stat.EventTrackInfo;
import com.google.gson.JsonObject;
import com.xunmeng.pinduoduo.app_base_ui.widget.CommonTitleBar;
import com.xunmeng.pinduoduo.base.fragment.BaseFragment;
import com.xunmeng.pinduoduo.base.fragment.PDDFragment;
import com.xunmeng.pinduoduo.base.widget.loading.LoadingType;
import com.xunmeng.pinduoduo.chat.api.foundation.NetworkWrapV2;
import com.xunmeng.pinduoduo.chat.api.foundation.m;
import com.xunmeng.pinduoduo.chat.base.legoBuiltIn.LegoBuiltInM2TemplateEnum;
import com.xunmeng.pinduoduo.chat.foundation.widget.ChatPureLegoView;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class MallChatSettingFragment extends PDDFragment {
    private String g;
    private ChatPureLegoView h;
    private RecyclerView i;
    private h j;
    @EventTrackInfo(key = "page_name", value = "chat_set")
    private String pageName;
    @EventTrackInfo(key = "page_sn", value = "124426")
    private String pageSn;

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ JsonObject c(String str) {
        return (JsonObject) com.xunmeng.pinduoduo.chat.api.foundation.f.a(str, JsonObject.class);
    }

    private void l() {
        this.j = new h(this.g);
        RecyclerView recyclerView = this.i;
        if (recyclerView != null) {
            recyclerView.setLayoutManager(new LinearLayoutManager(getContext()));
            this.i.setAdapter(this.j);
        }
    }

    private void m() {
        showLoading(com.pushsdk.a.d, LoadingType.BLACK);
        JsonObject jsonObject = new JsonObject();
        jsonObject.addProperty("chat_type_id", (Number) 1);
        jsonObject.addProperty("target_uid", this.g);
        jsonObject.add("state_type_list", a.c());
        NetworkWrapV2.b("/api/zaire_biz/conv/get_conv_config", com.xunmeng.pinduoduo.chat.api.foundation.f.e(jsonObject), new NetworkWrapV2.a<MallSettingResponse>(MallSettingResponse.class) { // from class: com.xunmeng.pinduoduo.chat.mall.setting.MallChatSettingFragment.2
            @Override // com.xunmeng.pinduoduo.chat.api.foundation.NetworkWrapV2.a
            /* renamed from: f */
            public void a(NetworkWrapV2.b bVar, MallSettingResponse mallSettingResponse) {
                if (!MallChatSettingFragment.this.isAdded()) {
                    return;
                }
                MallChatSettingFragment.this.hideLoading();
                if (mallSettingResponse != null) {
                    MallChatSettingFragment.this.n(mallSettingResponse);
                }
                MallChatSettingFragment.this.j.c(mallSettingResponse);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void n(MallSettingResponse mallSettingResponse) {
        JsonObject jsonObject = new JsonObject();
        jsonObject.add("target_info", mallSettingResponse.getJsonObject());
        if (this.rootView != null) {
            FrameLayout frameLayout = (FrameLayout) this.rootView.findViewById(R.id.pdd_res_0x7f09126f);
            ChatPureLegoView a2 = ChatPureLegoView.a("mall_chat_setting_profile", getContext(), LegoBuiltInM2TemplateEnum.LegoBuiltInTemplate_pure_mall_chat_setting_profile);
            this.h = a2;
            a2.c(jsonObject);
            if (frameLayout != null) {
                frameLayout.addView(this.h, new FrameLayout.LayoutParams(-2, -2));
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void a(CommonTitleBar commonTitleBar) {
        commonTitleBar.setTitle("聊天设置");
        commonTitleBar.setOnTitleBarListener(new CommonTitleBar.OnTitleBarListener() { // from class: com.xunmeng.pinduoduo.chat.mall.setting.MallChatSettingFragment.1
            @Override // com.xunmeng.pinduoduo.app_base_ui.widget.CommonTitleBar.OnTitleBarListener
            public void onBack(View view) {
                MallChatSettingFragment.this.finish();
            }

            @Override // com.xunmeng.pinduoduo.app_base_ui.widget.CommonTitleBar.OnTitleBarListener
            public void onShare(View view) {
            }
        });
    }

    private void k(View view) {
        m.b.a((CommonTitleBar) view.findViewById(R.id.pdd_res_0x7f091656)).f(new com.xunmeng.pinduoduo.chat.api.foundation.c(this) { // from class: com.xunmeng.pinduoduo.chat.mall.setting.f

            /* renamed from: a  reason: collision with root package name */
            private final MallChatSettingFragment f11833a;

            @Override // com.xunmeng.pinduoduo.chat.api.foundation.c
            public void accept(Object obj) {
                this.f11833a.a((CommonTitleBar) obj);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f11833a = this;
            }
        });
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.PDDFragment
    protected View initView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View inflate = layoutInflater.inflate(R.layout.pdd_res_0x7f0c0136, viewGroup, false);
        k(inflate);
        this.i = (RecyclerView) inflate.findViewById(R.id.pdd_res_0x7f091482);
        return inflate;
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.BaseFragment, android.support.v4.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Bundle arguments = getArguments();
        if (arguments != null && arguments.containsKey(BaseFragment.EXTRA_KEY_PROPS)) {
            this.g = (String) m.b.a((ForwardProps) arguments.getSerializable(BaseFragment.EXTRA_KEY_PROPS)).g(b.f11829a).g(c.f11830a).g(d.f11831a).g(e.f11832a).b();
        }
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.BaseFragment, android.support.v4.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        com.xunmeng.pinduoduo.chat.api.foundation.m.a(this.h, g.f11834a);
        a.d();
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.BaseFragment, android.support.v4.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        l();
        m();
    }
}
