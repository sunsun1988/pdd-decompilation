package com.xunmeng.pinduoduo.titan_annotations;

import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.aop_defensor.p;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class TitanPushHandlerCollection {
    public static final int UNKNOW = -1;
    static final List<String> titanHandlerClassNameLists = new ArrayList();
    static final Map<String, Boolean> pushProcBackUpMap = new HashMap();
    static final Map<String, Set<Integer>> biztypeMap = new HashMap();
    static final Map<String, Set<String>> pushMsgReceiveProc = new HashMap();

    static {
        initTitan();
    }

    public static final Set<Integer> getBiztype(String str) {
        if (str != null) {
            Map<String, Set<Integer>> map = biztypeMap;
            if (map.containsKey(str)) {
                return (Set) l.h(map, str);
            }
            return null;
        }
        return null;
    }

    private static void initTitan() {
        List<String> list = titanHandlerClassNameLists;
        list.add("com.aimi.android.common.http.IPV6PushHandler");
        Map<String, Set<Integer>> map = biztypeMap;
        l.I(map, "com.aimi.android.common.http.IPV6PushHandler", new HashSet());
        ((Set) l.h(map, "com.aimi.android.common.http.IPV6PushHandler")).add(10051);
        Map<String, Boolean> map2 = pushProcBackUpMap;
        l.I(map2, "com.aimi.android.common.http.IPV6PushHandler", true);
        Map<String, Set<String>> map3 = pushMsgReceiveProc;
        l.I(map3, "com.aimi.android.common.http.IPV6PushHandler", new HashSet());
        ((Set) l.h(map3, "com.aimi.android.common.http.IPV6PushHandler")).add("MAIN");
        list.add("com.aimi.android.common.push.PddIdMessageHandler");
        l.I(map, "com.aimi.android.common.push.PddIdMessageHandler", new HashSet());
        ((Set) l.h(map, "com.aimi.android.common.push.PddIdMessageHandler")).add(42);
        l.I(map2, "com.aimi.android.common.push.PddIdMessageHandler", true);
        l.I(map3, "com.aimi.android.common.push.PddIdMessageHandler", new HashSet());
        ((Set) l.h(map3, "com.aimi.android.common.push.PddIdMessageHandler")).add("MAIN");
        list.add("com.aimi.android.common.push.init.LiteLongLinkMsgBoxHandler");
        l.I(map, "com.aimi.android.common.push.init.LiteLongLinkMsgBoxHandler", new HashSet());
        ((Set) l.h(map, "com.aimi.android.common.push.init.LiteLongLinkMsgBoxHandler")).add(10028);
        l.I(map2, "com.aimi.android.common.push.init.LiteLongLinkMsgBoxHandler", true);
        l.I(map3, "com.aimi.android.common.push.init.LiteLongLinkMsgBoxHandler", new HashSet());
        ((Set) l.h(map3, "com.aimi.android.common.push.init.LiteLongLinkMsgBoxHandler")).add("MAIN");
        list.add("com.xunmeng.pinduoduo.arch.vita.client.pushpull.MetaInfoDataCenter$VitaPullPushTitanPushHandler");
        l.I(map, "com.xunmeng.pinduoduo.arch.vita.client.pushpull.MetaInfoDataCenter$VitaPullPushTitanPushHandler", new HashSet());
        ((Set) l.h(map, "com.xunmeng.pinduoduo.arch.vita.client.pushpull.MetaInfoDataCenter$VitaPullPushTitanPushHandler")).add(10125);
        l.I(map2, "com.xunmeng.pinduoduo.arch.vita.client.pushpull.MetaInfoDataCenter$VitaPullPushTitanPushHandler", true);
        l.I(map3, "com.xunmeng.pinduoduo.arch.vita.client.pushpull.MetaInfoDataCenter$VitaPullPushTitanPushHandler", new HashSet());
        list.add("com.xunmeng.pinduoduo.chat.messagebox.sync.PddIdLongLinkMsgBoxHander");
        l.I(map, "com.xunmeng.pinduoduo.chat.messagebox.sync.PddIdLongLinkMsgBoxHander", new HashSet());
        ((Set) l.h(map, "com.xunmeng.pinduoduo.chat.messagebox.sync.PddIdLongLinkMsgBoxHander")).add(42);
        l.I(map2, "com.xunmeng.pinduoduo.chat.messagebox.sync.PddIdLongLinkMsgBoxHander", true);
        l.I(map3, "com.xunmeng.pinduoduo.chat.messagebox.sync.PddIdLongLinkMsgBoxHander", new HashSet());
        ((Set) l.h(map3, "com.xunmeng.pinduoduo.chat.messagebox.sync.PddIdLongLinkMsgBoxHander")).add("MAIN");
        list.add("com.xunmeng.pinduoduo.chat.titan.ChatPushSyncHandler");
        l.I(map, "com.xunmeng.pinduoduo.chat.titan.ChatPushSyncHandler", new HashSet());
        ((Set) l.h(map, "com.xunmeng.pinduoduo.chat.titan.ChatPushSyncHandler")).add(10039);
        l.I(map2, "com.xunmeng.pinduoduo.chat.titan.ChatPushSyncHandler", true);
        l.I(map3, "com.xunmeng.pinduoduo.chat.titan.ChatPushSyncHandler", new HashSet());
        ((Set) l.h(map3, "com.xunmeng.pinduoduo.chat.titan.ChatPushSyncHandler")).add("MAIN");
        list.add("com.xunmeng.pinduoduo.chat.titan.MsgBoxTitanPushHandler");
        l.I(map, "com.xunmeng.pinduoduo.chat.titan.MsgBoxTitanPushHandler", new HashSet());
        ((Set) l.h(map, "com.xunmeng.pinduoduo.chat.titan.MsgBoxTitanPushHandler")).add(10028);
        l.I(map2, "com.xunmeng.pinduoduo.chat.titan.MsgBoxTitanPushHandler", true);
        l.I(map3, "com.xunmeng.pinduoduo.chat.titan.MsgBoxTitanPushHandler", new HashSet());
        ((Set) l.h(map3, "com.xunmeng.pinduoduo.chat.titan.MsgBoxTitanPushHandler")).add("MAIN");
        list.add("com.xunmeng.pinduoduo.chat.titan.TitanChatMsgDispatchHandler");
        l.I(map, "com.xunmeng.pinduoduo.chat.titan.TitanChatMsgDispatchHandler", new HashSet());
        ((Set) l.h(map, "com.xunmeng.pinduoduo.chat.titan.TitanChatMsgDispatchHandler")).add(21);
        l.I(map2, "com.xunmeng.pinduoduo.chat.titan.TitanChatMsgDispatchHandler", false);
        l.I(map3, "com.xunmeng.pinduoduo.chat.titan.TitanChatMsgDispatchHandler", new HashSet());
        ((Set) l.h(map3, "com.xunmeng.pinduoduo.chat.titan.TitanChatMsgDispatchHandler")).add("MAIN");
        list.add("com.xunmeng.pinduoduo.chat.titan.TitanChatMsgSyncHandler");
        l.I(map, "com.xunmeng.pinduoduo.chat.titan.TitanChatMsgSyncHandler", new HashSet());
        ((Set) l.h(map, "com.xunmeng.pinduoduo.chat.titan.TitanChatMsgSyncHandler")).add(49);
        l.I(map2, "com.xunmeng.pinduoduo.chat.titan.TitanChatMsgSyncHandler", false);
        l.I(map3, "com.xunmeng.pinduoduo.chat.titan.TitanChatMsgSyncHandler", new HashSet());
        ((Set) l.h(map3, "com.xunmeng.pinduoduo.chat.titan.TitanChatMsgSyncHandler")).add("MAIN");
        list.add("com.xunmeng.pinduoduo.chat.titan.TitanPushMsgControlHandler");
        l.I(map, "com.xunmeng.pinduoduo.chat.titan.TitanPushMsgControlHandler", new HashSet());
        ((Set) l.h(map, "com.xunmeng.pinduoduo.chat.titan.TitanPushMsgControlHandler")).add(43);
        l.I(map2, "com.xunmeng.pinduoduo.chat.titan.TitanPushMsgControlHandler", false);
        l.I(map3, "com.xunmeng.pinduoduo.chat.titan.TitanPushMsgControlHandler", new HashSet());
        ((Set) l.h(map3, "com.xunmeng.pinduoduo.chat.titan.TitanPushMsgControlHandler")).add("MAIN");
        list.add("com.xunmeng.pinduoduo.command_center_stub.CommandCenterHandler");
        l.I(map, "com.xunmeng.pinduoduo.command_center_stub.CommandCenterHandler", new HashSet());
        ((Set) l.h(map, "com.xunmeng.pinduoduo.command_center_stub.CommandCenterHandler")).add(10032);
        l.I(map2, "com.xunmeng.pinduoduo.command_center_stub.CommandCenterHandler", true);
        l.I(map3, "com.xunmeng.pinduoduo.command_center_stub.CommandCenterHandler", new HashSet());
        ((Set) l.h(map3, "com.xunmeng.pinduoduo.command_center_stub.CommandCenterHandler")).add("MAIN");
        list.add("com.xunmeng.pinduoduo.login.other_login.OtherLoginNotify");
        l.I(map, "com.xunmeng.pinduoduo.login.other_login.OtherLoginNotify", new HashSet());
        ((Set) l.h(map, "com.xunmeng.pinduoduo.login.other_login.OtherLoginNotify")).add(10048);
        l.I(map2, "com.xunmeng.pinduoduo.login.other_login.OtherLoginNotify", true);
        l.I(map3, "com.xunmeng.pinduoduo.login.other_login.OtherLoginNotify", new HashSet());
        ((Set) l.h(map3, "com.xunmeng.pinduoduo.login.other_login.OtherLoginNotify")).add("MAIN");
        list.add("com.xunmeng.pinduoduo.login.other_login.RefreshTokenNotify");
        l.I(map, "com.xunmeng.pinduoduo.login.other_login.RefreshTokenNotify", new HashSet());
        ((Set) l.h(map, "com.xunmeng.pinduoduo.login.other_login.RefreshTokenNotify")).add(10142);
        l.I(map2, "com.xunmeng.pinduoduo.login.other_login.RefreshTokenNotify", true);
        l.I(map3, "com.xunmeng.pinduoduo.login.other_login.RefreshTokenNotify", new HashSet());
        ((Set) l.h(map3, "com.xunmeng.pinduoduo.login.other_login.RefreshTokenNotify")).add("MAIN");
        list.add("com.xunmeng.pinduoduo.market_ad_common.init.AdOccasionTitanPushHandler");
        l.I(map, "com.xunmeng.pinduoduo.market_ad_common.init.AdOccasionTitanPushHandler", new HashSet());
        ((Set) l.h(map, "com.xunmeng.pinduoduo.market_ad_common.init.AdOccasionTitanPushHandler")).add(10150);
        l.I(map2, "com.xunmeng.pinduoduo.market_ad_common.init.AdOccasionTitanPushHandler", true);
        l.I(map3, "com.xunmeng.pinduoduo.market_ad_common.init.AdOccasionTitanPushHandler", new HashSet());
        list.add("com.xunmeng.pinduoduo.market_push.TitanPushMsgHandler");
        l.I(map, "com.xunmeng.pinduoduo.market_push.TitanPushMsgHandler", new HashSet());
        ((Set) l.h(map, "com.xunmeng.pinduoduo.market_push.TitanPushMsgHandler")).add(10086);
        l.I(map2, "com.xunmeng.pinduoduo.market_push.TitanPushMsgHandler", true);
        l.I(map3, "com.xunmeng.pinduoduo.market_push.TitanPushMsgHandler", new HashSet());
        list.add("com.xunmeng.pinduoduo.secure.SecureNotify");
        l.I(map, "com.xunmeng.pinduoduo.secure.SecureNotify", new HashSet());
        ((Set) l.h(map, "com.xunmeng.pinduoduo.secure.SecureNotify")).add(10061);
        ((Set) l.h(map, "com.xunmeng.pinduoduo.secure.SecureNotify")).add(10098);
        ((Set) l.h(map, "com.xunmeng.pinduoduo.secure.SecureNotify")).add(40);
        l.I(map2, "com.xunmeng.pinduoduo.secure.SecureNotify", false);
        l.I(map3, "com.xunmeng.pinduoduo.secure.SecureNotify", new HashSet());
        ((Set) l.h(map3, "com.xunmeng.pinduoduo.secure.SecureNotify")).add("MAIN");
        list.add("com.xunmeng.pinduoduo.timeline.service.TimelineTitanPushHandler");
        l.I(map, "com.xunmeng.pinduoduo.timeline.service.TimelineTitanPushHandler", new HashSet());
        ((Set) l.h(map, "com.xunmeng.pinduoduo.timeline.service.TimelineTitanPushHandler")).add(1);
        l.I(map2, "com.xunmeng.pinduoduo.timeline.service.TimelineTitanPushHandler", false);
        l.I(map3, "com.xunmeng.pinduoduo.timeline.service.TimelineTitanPushHandler", new HashSet());
        ((Set) l.h(map3, "com.xunmeng.pinduoduo.timeline.service.TimelineTitanPushHandler")).add("MAIN");
        list.add("com.xunmeng.pinduoduo.xlog_wrapper.XlogPushHandler");
        l.I(map, "com.xunmeng.pinduoduo.xlog_wrapper.XlogPushHandler", new HashSet());
        ((Set) l.h(map, "com.xunmeng.pinduoduo.xlog_wrapper.XlogPushHandler")).add(6);
        ((Set) l.h(map, "com.xunmeng.pinduoduo.xlog_wrapper.XlogPushHandler")).add(25);
        l.I(map2, "com.xunmeng.pinduoduo.xlog_wrapper.XlogPushHandler", true);
        l.I(map3, "com.xunmeng.pinduoduo.xlog_wrapper.XlogPushHandler", new HashSet());
        ((Set) l.h(map3, "com.xunmeng.pinduoduo.xlog_wrapper.XlogPushHandler")).add("MAIN");
    }

    public static String printDetail() {
        return "titanHandlerClassNameLists:" + titanHandlerClassNameLists.toString() + "pushProcBackUpMap:" + pushProcBackUpMap.toString() + "biztypeMap:" + biztypeMap.toString() + "pushMsgReceiveProc:" + pushMsgReceiveProc.toString();
    }

    public static boolean registerInMainProc(String str) {
        Set set;
        if (str != null) {
            Map<String, Set<String>> map = pushMsgReceiveProc;
            if (map.containsKey(str) && (set = (Set) l.h(map, str)) != null) {
                return set.contains(TitanPushProcess.MAIN.getName());
            }
            return true;
        }
        return true;
    }

    public static boolean registerInTitanProc(String str) {
        if (str != null) {
            Map<String, Boolean> map = pushProcBackUpMap;
            if (map.containsKey(str)) {
                return p.g((Boolean) l.h(map, str));
            }
            return false;
        }
        return false;
    }

    public static final List<String> getTitanPushHandlerLists() {
        return titanHandlerClassNameLists;
    }
}
