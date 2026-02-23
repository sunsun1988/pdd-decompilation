package com.xunmeng.pinduoduo.chat.unifylayer.dcenter.impl.datasdk.liaoliao;

import android.text.TextUtils;
import com.aimi.android.common.cmt.CMTCallback;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.basekit.http.entity.HttpError;
import com.xunmeng.pinduoduo.chat.api.foundation.g;
import com.xunmeng.pinduoduo.chat.api.foundation.m;
import com.xunmeng.pinduoduo.chat.datasdk.sdk.model.UserInfo;
import com.xunmeng.pinduoduo.chat.datasdk.sdk.service.aa;
import com.xunmeng.pinduoduo.timeline.extension.friends.ITimelineFriendOperate;
import com.xunmeng.pinduoduo.timeline.extension.friends.TimelineFriend;
import com.xunmeng.router.Router;
import java.util.ArrayList;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class a implements aa {
    private String i;
    private ITimelineFriendOperate j = (ITimelineFriendOperate) Router.build("app_timeline_ITimelineFriendOperate").getModuleService(ITimelineFriendOperate.class);

    public boolean e(String str) {
        if (str == null) {
            return false;
        }
        for (int i = 0; i < l.m(str); i++) {
            if (!Character.isDigit(str.charAt(i))) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ void g(g gVar, List list) {
        if (gVar != null) {
            gVar.a(m(list));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static UserInfo l(TimelineFriend timelineFriend) {
        if (timelineFriend == null) {
            return null;
        }
        UserInfo userInfo = new UserInfo();
        userInfo.setUid(timelineFriend.getScid());
        userInfo.setRemarkName(timelineFriend.getDisplayName());
        userInfo.setNickname(timelineFriend.getNickname());
        userInfo.setAvatar(timelineFriend.getAvatar());
        userInfo.setFriend(timelineFriend.isFriend());
        userInfo.setPinyin(com.xunmeng.pinduoduo.chat.api.foundation.f.e(timelineFriend.getDisplayNamePinyin()));
        return userInfo;
    }

    @Override // com.xunmeng.pinduoduo.chat.datasdk.sdk.service.aa
    public List<UserInfo> a(List<String> list) {
        if (!TextUtils.isEmpty(this.i) && !this.i.contains(com.aimi.android.common.auth.b.N())) {
            return new ArrayList();
        }
        return m(this.j.getCacheUsers(k(list)));
    }

    @Override // com.xunmeng.pinduoduo.chat.datasdk.sdk.service.aa
    public List<UserInfo> b(List<String> list) {
        if (!TextUtils.isEmpty(this.i) && !this.i.contains(com.aimi.android.common.auth.b.N())) {
            return new ArrayList();
        }
        return m(this.j.blockGetCacheUsers(k(list)));
    }

    @Override // com.xunmeng.pinduoduo.chat.datasdk.sdk.service.aa
    public void c(List<String> list, final g<List<UserInfo>> gVar) {
        if (!TextUtils.isEmpty(this.i) && !this.i.contains(com.aimi.android.common.auth.b.N())) {
            if (gVar != null) {
                gVar.a(new ArrayList());
                return;
            }
            return;
        }
        this.j.loadUsers(k(list), new ITimelineFriendOperate.a(gVar) { // from class: com.xunmeng.pinduoduo.chat.unifylayer.dcenter.impl.datasdk.liaoliao.b
            private final g b;

            @Override // com.xunmeng.pinduoduo.timeline.extension.friends.ITimelineFriendOperate.a
            public void a(List list2) {
                a.g(this.b, list2);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.b = gVar;
            }
        });
    }

    @Override // com.xunmeng.pinduoduo.chat.datasdk.sdk.service.aa
    public void d(String str, final g<Boolean> gVar) {
        e.a(str, this.i, new CMTCallback<MomentsChatUserInfo>() { // from class: com.xunmeng.pinduoduo.chat.unifylayer.dcenter.impl.datasdk.liaoliao.a.1
            @Override // com.xunmeng.pinduoduo.basekit.http.callback.CommonCallback
            /* renamed from: c */
            public void onResponseSuccess(int i, MomentsChatUserInfo momentsChatUserInfo) {
                if (momentsChatUserInfo != null && momentsChatUserInfo.isFriend()) {
                    gVar.a(true);
                } else {
                    gVar.a(false);
                }
            }

            @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
            public void onFailure(Exception exc) {
                super.onFailure(exc);
                gVar.b(com.pushsdk.a.d, l.s(exc));
            }

            @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
            public void onResponseError(int i, HttpError httpError) {
                super.onResponseError(i, httpError);
                g gVar2 = gVar;
                gVar2.b(com.pushsdk.a.d + i, httpError);
            }
        });
    }

    public a(String str) {
        this.i = str;
    }

    private List<String> k(List<String> list) {
        return m.b.i(list).o(new com.xunmeng.pinduoduo.arch.foundation.a.d(this) { // from class: com.xunmeng.pinduoduo.chat.unifylayer.dcenter.impl.datasdk.liaoliao.c

            /* renamed from: a  reason: collision with root package name */
            private final a f13033a;

            @Override // com.xunmeng.pinduoduo.arch.foundation.a.d
            public boolean test(Object obj) {
                return this.f13033a.f((String) obj);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f13033a = this;
            }
        }).k();
    }

    private static List<UserInfo> m(List<TimelineFriend> list) {
        return m.b.i(list).n(d.f13034a).k();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ boolean f(String str) {
        return !e(str);
    }
}
