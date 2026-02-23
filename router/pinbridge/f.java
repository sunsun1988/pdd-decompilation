package com.xunmeng.pinduoduo.router.pinbridge;

import com.xunmeng.pinduoduo.adapter_sdk.message.BotMessageConstants;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.aop_defensor.p;
import java.util.HashMap;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class f {
    /* JADX INFO: Access modifiers changed from: package-private */
    public static int a(String str) {
        HashMap hashMap = new HashMap(64);
        l.K(hashMap, "lego", 1082);
        l.K(hashMap, "pdd_recommend_tab_replace", 1075);
        l.K(hashMap, "pdd_mall_subject", 1074);
        l.K(hashMap, "pdd_mall_search", 1073);
        l.K(hashMap, "pdd_network_diagnose", 1068);
        l.K(hashMap, "pdd_comment_browse", 1067);
        l.K(hashMap, "pdd_comment_list", 1066);
        l.K(hashMap, "pdd_mall_groups", 1063);
        l.K(hashMap, "pdd_notification_box", 1057);
        l.K(hashMap, "pdd_self_service_order_selection", 1052);
        l.K(hashMap, "pdd_message_leaving", 1051);
        l.K(hashMap, "pdd_complaint_mall", 1053);
        l.K(hashMap, "pdd_subjects", 1034);
        l.K(hashMap, "pdd_moments_comments_goods_selected", 1083);
        l.K(hashMap, "pdd_moments_profile", 1071);
        l.K(hashMap, "pdd_moments_detail", 1071);
        l.K(hashMap, "pdd_moments_interaction", 1070);
        l.K(hashMap, "pdd_moments", 1065);
        l.K(hashMap, "chat_list", 1007);
        l.K(hashMap, "logistics_chat", 1006);
        l.K(hashMap, "chat", 1006);
        l.K(hashMap, "pdd_chat_list_v2", 1007);
        l.K(hashMap, "pdd_chat_list", 1007);
        l.K(hashMap, "pdd_requesting_friends", 1048);
        l.K(hashMap, "pdd_recommended_friends", 1048);
        l.K(hashMap, "pdd_friends_list", 1048);
        l.K(hashMap, "pdd_friend_home", 1047);
        l.K(hashMap, "pdd_comment_share", 1041);
        l.K(hashMap, "pdd_favorite", 1076);
        l.K(hashMap, "pdd_myfavorite", 1039);
        l.K(hashMap, "category", 1016);
        l.K(hashMap, "pdd_order_confirm", 1036);
        l.K(hashMap, "pdd_subject", Integer.valueOf((int) BotMessageConstants.LOGIN_CODE_FAVORITE));
        l.K(hashMap, "address", 1017);
        l.K(hashMap, "address_new", 1017);
        l.K(hashMap, "classification_brand", 2004);
        l.K(hashMap, "pdd_search", 1008);
        l.K(hashMap, "pdd_service_complaint", 1064);
        l.K(hashMap, "pdd_message_receiver_setting", 1077);
        l.K(hashMap, "pdd_feedback_category", 1033);
        l.K(hashMap, "pdd_feedback", 1031);
        l.K(hashMap, "pdd_audio_record", 1043);
        l.K(hashMap, "pdd_footprint", 1042);
        l.K(hashMap, "pdd_personal_profile", 1045);
        l.K(hashMap, "personal_setting", 1022);
        l.K(hashMap, "pdd_express", 1030);
        l.K(hashMap, "pdd_order_search", 1061);
        l.K(hashMap, "pdd_mall", 1014);
        l.K(hashMap, "pdd_goods_detail", 1038);
        l.K(hashMap, "web", 1002);
        l.K(hashMap, "pdd_category", 1016);
        l.K(hashMap, "search_catgoods", 1084);
        l.K(hashMap, "pdd_orders", 1024);
        l.K(hashMap, "phone_login", 1005);
        l.K(hashMap, "login", 1004);
        l.K(hashMap, "search_category", 1016);
        l.K(hashMap, "classification", 1008);
        l.K(hashMap, "search", 1009);
        l.K(hashMap, "personal", 1003);
        l.K(hashMap, "home", 1001);
        l.K(hashMap, "pdd_home", 1001);
        Integer num = (Integer) l.L(hashMap, str);
        if (num != null) {
            return p.b(num);
        }
        return 0;
    }
}
