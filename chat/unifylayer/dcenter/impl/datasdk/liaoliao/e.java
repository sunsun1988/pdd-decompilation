package com.xunmeng.pinduoduo.chat.unifylayer.dcenter.impl.datasdk.liaoliao;

import android.text.TextUtils;
import com.aimi.android.common.cmt.CMTCallback;
import com.aimi.android.common.http.HttpCall;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.basekit.http.entity.HttpError;
import com.xunmeng.pinduoduo.chat.datasdk.sdk.model.Conversation;
import com.xunmeng.pinduoduo.putils.NewBaseApplication;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;
import java.util.HashMap;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class e {
    private static boolean d(Conversation conversation, MomentsChatUserInfo momentsChatUserInfo) {
        boolean z = false;
        if (conversation == null || momentsChatUserInfo == null) {
            return false;
        }
        if (!TextUtils.isEmpty(momentsChatUserInfo.getAvatar())) {
            conversation.setLogo(momentsChatUserInfo.getAvatar());
            z = true;
        }
        if (!TextUtils.isEmpty(momentsChatUserInfo.getDisplayName())) {
            conversation.setNickName(momentsChatUserInfo.getDisplayName());
            z = true;
        }
        if (!TextUtils.isEmpty(momentsChatUserInfo.getNickName())) {
            l.I(conversation.getExt(), "timeline_nickName", momentsChatUserInfo.getNickName());
            return true;
        }
        return z;
    }

    public static void a(final String str, final String str2, final CMTCallback<MomentsChatUserInfo> cMTCallback) {
        HashMap<String, String> hashMap = new HashMap<>();
        l.K(hashMap, "other_scid", str);
        l.K(hashMap, "contact_permission", String.valueOf(com.xunmeng.pinduoduo.social.common.util.b.c(com.xunmeng.pinduoduo.util.a.f().g())));
        HttpCall.Builder builder = HttpCall.get();
        builder.url(com.xunmeng.pinduoduo.aj.b.a(NewBaseApplication.getContext()) + "/api/social/ask/page_info").method("post").params(hashMap).header(com.xunmeng.pinduoduo.aj.c.b()).callback(new CMTCallback<MomentsChatUserInfo>() { // from class: com.xunmeng.pinduoduo.chat.unifylayer.dcenter.impl.datasdk.liaoliao.e.1
            @Override // com.xunmeng.pinduoduo.basekit.http.callback.CommonCallback
            /* renamed from: d */
            public void onResponseSuccess(int i, MomentsChatUserInfo momentsChatUserInfo) {
                if (momentsChatUserInfo != null) {
                    e.b(momentsChatUserInfo, str, str2);
                }
                CMTCallback cMTCallback2 = cMTCallback;
                if (cMTCallback2 != null) {
                    cMTCallback2.onResponseSuccess(i, momentsChatUserInfo);
                }
            }

            @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
            public void onFailure(Exception exc) {
                super.onFailure(exc);
                CMTCallback cMTCallback2 = cMTCallback;
                if (cMTCallback2 != null) {
                    cMTCallback2.onFailure(exc);
                }
            }

            @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
            public void onResponseError(int i, HttpError httpError) {
                super.onResponseError(i, httpError);
                CMTCallback cMTCallback2 = cMTCallback;
                if (cMTCallback2 != null) {
                    cMTCallback2.onResponseError(i, httpError);
                }
            }
        }).build().execute();
    }

    public static void b(final MomentsChatUserInfo momentsChatUserInfo, final String str, final String str2) {
        ThreadPool.getInstance().ioTask(ThreadBiz.Chat, "MomentsService#syncUserInfo", new Runnable(str2, str, momentsChatUserInfo) { // from class: com.xunmeng.pinduoduo.chat.unifylayer.dcenter.impl.datasdk.liaoliao.f

            /* renamed from: a  reason: collision with root package name */
            private final String f13036a;
            private final String b;
            private final MomentsChatUserInfo c;

            @Override // java.lang.Runnable
            public void run() {
                e.c(this.f13036a, this.b, this.c);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f13036a = str2;
                this.b = str;
                this.c = momentsChatUserInfo;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ void c(String str, String str2, MomentsChatUserInfo momentsChatUserInfo) {
        Conversation l = com.xunmeng.pinduoduo.chat.unifylayer.dcenter.impl.datasdk.c.a(str).l(str2);
        if (d(l, momentsChatUserInfo)) {
            com.xunmeng.pinduoduo.chat.unifylayer.dcenter.impl.datasdk.c.a(str).s(l);
        }
    }
}
