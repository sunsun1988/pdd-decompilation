package com.xunmeng.pinduoduo.timeline.b;

import android.text.TextUtils;
import com.xunmeng.pinduoduo.chat.api.service.message.IMsgExternalService;
import com.xunmeng.pinduoduo.timeline.entity.MomentsUserProfileInfo;
import com.xunmeng.router.Router;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class bc {
    public static boolean a(String str, MomentsUserProfileInfo momentsUserProfileInfo) {
        boolean a2 = com.xunmeng.pinduoduo.timeline.extension.b.b.a(str);
        if (momentsUserProfileInfo == null) {
            return a2;
        }
        if (!TextUtils.equals(str, momentsUserProfileInfo.getSelfScid()) && !a2) {
            return false;
        }
        return true;
    }

    public static String b(String str) {
        String encryptGroupId;
        if (TextUtils.isEmpty(str) || (encryptGroupId = ((IMsgExternalService) Router.build("route_app_chat_message_service").getModuleService(IMsgExternalService.class)).encryptGroupId(str)) == null) {
            return com.pushsdk.a.d;
        }
        return encryptGroupId;
    }
}
