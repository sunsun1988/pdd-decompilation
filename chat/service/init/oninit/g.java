package com.xunmeng.pinduoduo.chat.service.init.oninit;

import android.text.TextUtils;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.pinduoduo.basekit.util.TimeStamp;
import com.xunmeng.pinduoduo.chat.api.foundation.m;
import com.xunmeng.pinduoduo.chat.api.service.message.ConversationEntity;
import com.xunmeng.pinduoduo.chat.newChat.liaoliao.MessageExternalServiceImpl;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class g {
    public static void a() {
        if (com.aimi.android.common.auth.b.K() && com.xunmeng.pinduoduo.chat.datasdk.sync.b.b(com.xunmeng.pinduoduo.chat.unifylayer.config.b.a().h(1))) {
            com.xunmeng.pinduoduo.chat.newChat.init.g.a();
            String b = com.xunmeng.pinduoduo.chat.sync.b.b.y().b("moments_chat_tip_avatar_scids");
            if (!TextUtils.equals(com.xunmeng.pinduoduo.chat.sync.b.b.y().b("moments_migrate_uid_key"), com.aimi.android.common.auth.b.g())) {
                b = com.pushsdk.a.d;
            }
            PLog.logI("MomentsMigrate", "scidListStr: " + b, "0");
            if (TextUtils.isEmpty(b)) {
                List<ConversationEntity> conversationList = new MessageExternalServiceImpl().getConversationList(0);
                if (conversationList == null) {
                    conversationList = new ArrayList<>();
                }
                Collections.sort(conversationList, h.f12843a);
                List k = m.b.i(m.b.i(conversationList).o(i.f12844a).k()).n(j.f12845a).k();
                if (com.xunmeng.pinduoduo.aop_defensor.l.u(k) > 2) {
                    k = k.subList(0, 2);
                }
                com.xunmeng.pinduoduo.chat.sync.b.b.y().putString("moments_chat_tip_avatar_scids", com.xunmeng.pinduoduo.chat.api.foundation.f.e(k));
                com.xunmeng.pinduoduo.chat.sync.b.b.y().putString("moments_migrate_uid_key", com.aimi.android.common.auth.b.g());
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ boolean b(ConversationEntity conversationEntity) {
        if (conversationEntity.getUpdateTime() > (TimeStamp.getRealLocalTimeV2() / 1000) - 1209600) {
            return true;
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ int c(ConversationEntity conversationEntity, ConversationEntity conversationEntity2) {
        long updateTime = conversationEntity2.getUpdateTime() - conversationEntity.getUpdateTime();
        if (updateTime == 0) {
            return 0;
        }
        if (updateTime > 0) {
            return 1;
        }
        return -1;
    }
}
