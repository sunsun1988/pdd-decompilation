package com.xunmeng.pinduoduo.chat.timeline.refactor;

import android.content.Context;
import android.util.Pair;
import com.aimi.android.common.cmt.CMTCallback;
import com.aimi.android.common.util.ToastUtil;
import com.xunmeng.pinduoduo.chat.foundation.baseComponent.Event;
import com.xunmeng.pinduoduo.chat.newChat.base.msglist.MsgPageProps;
import com.xunmeng.pinduoduo.chat.unifylayer.dcenter.impl.datasdk.liaoliao.MomentsChatUserInfo;
import com.xunmeng.pinduoduo.timeline.extension.interfaces.IMService;
import com.xunmeng.pinduoduo.timeline.extension.interfaces.ModuleServiceCallback;
import com.xunmeng.pinduoduo.util.ImString;
import com.xunmeng.router.Router;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class d {

    /* renamed from: a  reason: collision with root package name */
    public MomentsHeaderBannerComponent f12977a;
    public MsgPageProps b;
    private IMService i = (IMService) Router.build("route_app_im_service").getModuleService(IMService.class);
    private com.xunmeng.pinduoduo.chat.foundation.baseComponent.f j;

    public void c() {
        com.xunmeng.pinduoduo.chat.unifylayer.dcenter.impl.datasdk.liaoliao.e.a(this.b.uid, this.b.identifier, new CMTCallback<MomentsChatUserInfo>() { // from class: com.xunmeng.pinduoduo.chat.timeline.refactor.d.1
            @Override // com.xunmeng.pinduoduo.basekit.http.callback.CommonCallback
            /* renamed from: b */
            public void onResponseSuccess(int i, MomentsChatUserInfo momentsChatUserInfo) {
                String str;
                if (d.this.b.fragment != null && d.this.b.fragment.isAdded()) {
                    d dVar = d.this;
                    if (momentsChatUserInfo != null) {
                        str = momentsChatUserInfo.getDisplayName();
                    } else {
                        str = com.pushsdk.a.d;
                    }
                    dVar.d(str);
                    if (momentsChatUserInfo != null && momentsChatUserInfo.getSelf()) {
                        momentsChatUserInfo.setFriend(momentsChatUserInfo.getSelf());
                    }
                    if (d.this.f12977a != null) {
                        d.this.f12977a.updateBannerUi(momentsChatUserInfo);
                        d.this.f12977a.dispatchSingleEvent(Event.obtain("msg_header_update_moments_chat_user_info", momentsChatUserInfo));
                    }
                }
            }
        });
    }

    public void d(String str) {
        a.a(this.j, str);
    }

    public void e(final MomentsChatUserInfo momentsChatUserInfo) {
        String str;
        IMService iMService = this.i;
        if (iMService != null) {
            Context context = this.b.fragment.getContext();
            String str2 = this.b.uid;
            String str3 = com.pushsdk.a.d;
            if (momentsChatUserInfo != null) {
                str = momentsChatUserInfo.getAvatar();
            } else {
                str = com.pushsdk.a.d;
            }
            if (momentsChatUserInfo != null) {
                str3 = momentsChatUserInfo.getDisplayName();
            }
            iMService.acceptFriend(context, str2, str, com.pushsdk.a.d, str3, "TIMELINE_CHAT", new ModuleServiceCallback(this, momentsChatUserInfo) { // from class: com.xunmeng.pinduoduo.chat.timeline.refactor.e

                /* renamed from: a  reason: collision with root package name */
                private final d f12979a;
                private final MomentsChatUserInfo b;

                @Override // com.xunmeng.pinduoduo.timeline.extension.interfaces.ModuleServiceCallback
                public void onAction(Object obj) {
                    this.f12979a.h(this.b, (Pair) obj);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f12979a = this;
                    this.b = momentsChatUserInfo;
                }

                @Override // com.xunmeng.pinduoduo.timeline.extension.interfaces.ModuleServiceCallback
                public void onError(int i, String str4) {
                    com.xunmeng.pinduoduo.timeline.extension.interfaces.e.a(this, i, str4);
                }

                @Override // com.xunmeng.pinduoduo.timeline.extension.interfaces.ModuleServiceCallback
                public void onError(int i, String str4, String str5) {
                    com.xunmeng.pinduoduo.timeline.extension.interfaces.e.b(this, i, str4, str5);
                }
            });
        }
    }

    public void f() {
        IMService iMService = this.i;
        if (iMService != null) {
            iMService.showAddFriendDialog(this.b.fragment.getContext(), this.b.uid, com.pushsdk.a.d, "PDD_CHAT", com.pushsdk.a.d, new ModuleServiceCallback(this) { // from class: com.xunmeng.pinduoduo.chat.timeline.refactor.f

                /* renamed from: a  reason: collision with root package name */
                private final d f12980a;

                @Override // com.xunmeng.pinduoduo.timeline.extension.interfaces.ModuleServiceCallback
                public void onAction(Object obj) {
                    this.f12980a.g((Pair) obj);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f12980a = this;
                }

                @Override // com.xunmeng.pinduoduo.timeline.extension.interfaces.ModuleServiceCallback
                public void onError(int i, String str) {
                    com.xunmeng.pinduoduo.timeline.extension.interfaces.e.a(this, i, str);
                }

                @Override // com.xunmeng.pinduoduo.timeline.extension.interfaces.ModuleServiceCallback
                public void onError(int i, String str, String str2) {
                    com.xunmeng.pinduoduo.timeline.extension.interfaces.e.b(this, i, str, str2);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void g(Pair pair) {
        if (pair != null && this.b.fragment.isAdded()) {
            if (com.xunmeng.pinduoduo.aop_defensor.p.g((Boolean) pair.first)) {
                MomentsHeaderBannerComponent momentsHeaderBannerComponent = this.f12977a;
                if (momentsHeaderBannerComponent != null) {
                    momentsHeaderBannerComponent.disableButton();
                }
                ToastUtil.showCustomToast(ImString.get(R.string.app_timeline_chat_add_friend_text));
                return;
            }
            ToastUtil.showCustomToast((String) pair.second);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void h(MomentsChatUserInfo momentsChatUserInfo, Pair pair) {
        if (pair != null && this.b.fragment.isAdded()) {
            if (com.xunmeng.pinduoduo.aop_defensor.p.g((Boolean) pair.first)) {
                if (this.f12977a != null && momentsChatUserInfo != null) {
                    momentsChatUserInfo.setFriend(true);
                    this.f12977a.updateBannerUi(momentsChatUserInfo);
                }
                ToastUtil.showCustomToast(ImString.get(R.string.app_timeline_chat_agree_be_friend));
                return;
            }
            ToastUtil.showCustomToast((String) pair.second);
        }
    }

    public d(MomentsHeaderBannerComponent momentsHeaderBannerComponent, MsgPageProps msgPageProps, com.xunmeng.pinduoduo.chat.foundation.baseComponent.f fVar) {
        this.f12977a = momentsHeaderBannerComponent;
        this.b = msgPageProps;
        this.j = fVar;
    }
}
