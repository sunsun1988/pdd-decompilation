package com.xunmeng.pinduoduo.friend;

import android.os.Bundle;
import android.view.View;
import com.aimi.android.common.stat.EventTrackInfo;
import com.aimi.android.common.util.ToastUtil;
import com.google.devtools.build.android.desugar.runtime.ThrowableExtension;
import com.xunmeng.pinduoduo.basekit.message.Message0;
import com.xunmeng.pinduoduo.friend.adapter.OnFriendsItemClickListener;
import com.xunmeng.pinduoduo.social.common.entity.FriendInfo;
import com.xunmeng.pinduoduo.social.common.event.SocialFriendOperatorRecord;
import com.xunmeng.pinduoduo.util.ImString;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class ContactFriendsSearchFragment extends BaseFriendsSearchFragment implements com.xunmeng.pinduoduo.social.common.view.z {
    @EventTrackInfo(key = "page_sn", value = "23139")
    private String pageSn;
    private final OnFriendsItemClickListener<FriendInfo> v = new OnFriendsItemClickListener(this) { // from class: com.xunmeng.pinduoduo.friend.aw
        private final ContactFriendsSearchFragment b;

        @Override // com.xunmeng.pinduoduo.friend.adapter.OnFriendsItemClickListener
        public void a(OnFriendsItemClickListener.CLICK_TYPE click_type, Object obj) {
            this.b.u(click_type, (FriendInfo) obj);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        {
            this.b = this;
        }
    };

    private boolean w(FriendInfo friendInfo) {
        return friendInfo != null && friendInfo.getFriendShipStatus() == 1;
    }

    /* compiled from: Pdd */
    /* renamed from: com.xunmeng.pinduoduo.friend.ContactFriendsSearchFragment$1  reason: invalid class name */
    /* loaded from: classes4.dex */
    static /* synthetic */ class AnonymousClass1 {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f15315a;

        static {
            int[] iArr = new int[OnFriendsItemClickListener.CLICK_TYPE.values().length];
            f15315a = iArr;
            try {
                iArr[OnFriendsItemClickListener.CLICK_TYPE.TYPE_REQUEST.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f15315a[OnFriendsItemClickListener.CLICK_TYPE.TYPE_ADD.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f15315a[OnFriendsItemClickListener.CLICK_TYPE.TYPE_GO_PROFILE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f15315a[OnFriendsItemClickListener.CLICK_TYPE.TYPE_AGREE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    private void x(FriendInfo friendInfo) {
        if (friendInfo != null) {
            com.xunmeng.pinduoduo.friend.i.j.a(getContext(), null, friendInfo.getContact_code(), 2);
            ToastUtil.showCustomToast(ImString.get(R.string.app_friend_invite_success_text_v2));
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.xunmeng.pinduoduo.friend.BaseFriendsSearchFragment
    public void m(View view) {
        com.xunmeng.pinduoduo.friend.adapter.q qVar = new com.xunmeng.pinduoduo.friend.adapter.q();
        qVar.h(this.v);
        this.g = qVar;
        super.m(view);
        this.f15306a.setHint(ImString.get(R.string.app_friend_search_hint_text_v2));
    }

    @Override // com.xunmeng.pinduoduo.friend.BaseFriendsSearchFragment, com.xunmeng.pinduoduo.base.fragment.BaseFragment, android.support.v4.app.Fragment
    public void onDestroy() {
        com.xunmeng.pinduoduo.social.common.m.a.d.c("contact_friend_list_cache_key");
        super.onDestroy();
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.PDDFragment, com.xunmeng.pinduoduo.base.fragment.BaseFragment
    public void onReceive(Message0 message0) {
        char c;
        String str = message0.name;
        if (com.xunmeng.pinduoduo.aop_defensor.l.i(str) == -1814463047 && com.xunmeng.pinduoduo.aop_defensor.l.R(str, "msg_sync_contact_friends_data")) {
            c = 0;
        } else {
            c = 65535;
        }
        if (c == 0) {
            try {
                this.d = com.xunmeng.pinduoduo.social.common.m.a.d.b("contact_friend_list_cache_key");
                n();
            } catch (Throwable th) {
                ThrowableExtension.printStackTrace(th);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void u(OnFriendsItemClickListener.CLICK_TYPE click_type, FriendInfo friendInfo) {
        int b = com.xunmeng.pinduoduo.aop_defensor.l.b(AnonymousClass1.f15315a, click_type.ordinal());
        if (b != 1) {
            if (b != 2) {
                if (b != 3) {
                    if (b == 4) {
                        SocialFriendOperatorRecord.a().b((String) com.xunmeng.pinduoduo.arch.foundation.b.f.c(friendInfo).h(ay.f15389a).j(com.pushsdk.a.d), "accept", "contact_search_list");
                        com.xunmeng.pinduoduo.friend.d.a.b().g(getContext(), friendInfo, "CONTACT_SEARCH_PAGE");
                        return;
                    }
                    return;
                }
                com.xunmeng.pinduoduo.social.common.b.f(getContext(), com.xunmeng.pinduoduo.friend.i.f.f(friendInfo, w(friendInfo)));
                return;
            }
            SocialFriendOperatorRecord.a().b((String) com.xunmeng.pinduoduo.arch.foundation.b.f.c(friendInfo).h(ax.f15388a).j(com.pushsdk.a.d), "add", "contact_search_list");
            com.xunmeng.pinduoduo.friend.d.a.b().d(getContext(), friendInfo, "CONTACT_SEARCH_PAGE");
            return;
        }
        x(friendInfo);
    }

    @Override // com.xunmeng.pinduoduo.friend.BaseFriendsSearchFragment, com.xunmeng.pinduoduo.base.fragment.BaseFragment, android.support.v4.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.d = com.xunmeng.pinduoduo.social.common.m.a.d.b("contact_friend_list_cache_key");
        registerEvent("msg_sync_contact_friends_data");
    }

    @Override // com.xunmeng.pinduoduo.friend.BaseFriendsSearchFragment
    protected int l() {
        return R.layout.pdd_res_0x7f0c0267;
    }
}
