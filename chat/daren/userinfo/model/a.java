package com.xunmeng.pinduoduo.chat.daren.userinfo.model;

import android.text.TextUtils;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.chat.api.foundation.m;
import com.xunmeng.pinduoduo.chat.daren.setting.model.bean.DarenProfileResponse;
import com.xunmeng.pinduoduo.chat.datasdk.sdk.model.Conversation;
import com.xunmeng.pinduoduo.chat.unifylayer.dcenter.impl.datasdk.daren.UserInfo;
import java.util.List;
import java.util.Map;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class a {
    public static UserInfo a(Conversation conversation) {
        if (conversation == null) {
            return null;
        }
        UserInfo userInfo = new UserInfo();
        userInfo.setUid(conversation.getUid());
        userInfo.setAvatar(conversation.getLogo());
        userInfo.setNickname(conversation.getNickName());
        boolean z = true;
        if (conversation.getRemindType() != 1) {
            z = false;
        }
        userInfo.setSilenceState(z);
        return userInfo;
    }

    public static void c(Conversation conversation, UserInfo userInfo) {
        if (conversation != null && userInfo != null) {
            if (!TextUtils.isEmpty(userInfo.getAvatar())) {
                conversation.setLogo(userInfo.getAvatar());
            }
            if (!TextUtils.isEmpty(userInfo.getNickname())) {
                conversation.setNickName(userInfo.getNickname());
            }
            Map<String, Object> ext = conversation.getExt();
            l.I(ext, "conversation_tag", com.pushsdk.a.d + userInfo.getTagType());
            conversation.setRemindType(userInfo.isSilenceState() ? 1 : 0);
        }
    }

    public static void d(Conversation conversation, DarenProfileResponse.Result result) {
        if (conversation != null && result != null) {
            if (!TextUtils.isEmpty(result.avatar)) {
                conversation.setLogo(result.avatar);
            }
            if (!TextUtils.isEmpty(result.nickname)) {
                conversation.setNickName(result.nickname);
            }
        }
    }

    public static void e(List<Conversation> list, final List<UserInfo> list2) {
        if (list != null && l.u(list) != 0 && list2 != null && l.u(list2) != 0) {
            m.b.i(list).m(new com.xunmeng.pinduoduo.chat.api.foundation.c(list2) { // from class: com.xunmeng.pinduoduo.chat.daren.userinfo.model.c

                /* renamed from: a  reason: collision with root package name */
                private final List f10803a;

                @Override // com.xunmeng.pinduoduo.chat.api.foundation.c
                public void accept(Object obj) {
                    m.b.i(this.f10803a).m(new com.xunmeng.pinduoduo.chat.api.foundation.c((Conversation) obj) { // from class: com.xunmeng.pinduoduo.chat.daren.userinfo.model.d

                        /* renamed from: a  reason: collision with root package name */
                        private final Conversation f10804a;

                        @Override // com.xunmeng.pinduoduo.chat.api.foundation.c
                        public void accept(Object obj2) {
                            a.g(this.f10804a, (UserInfo) obj2);
                        }

                        /* JADX INFO: Access modifiers changed from: package-private */
                        {
                            this.f10804a = r1;
                        }
                    });
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f10803a = list2;
                }
            });
        }
    }

    public static List<UserInfo> b(List<Conversation> list) {
        return m.b.i(list).n(b.f10802a).k();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ void g(Conversation conversation, UserInfo userInfo) {
        if (userInfo.getUid() != null && l.R(userInfo.getUid(), conversation.getUid())) {
            c(conversation, userInfo);
        }
    }
}
