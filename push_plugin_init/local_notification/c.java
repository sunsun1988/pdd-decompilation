package com.xunmeng.pinduoduo.push_plugin_init.local_notification;

import com.xunmeng.pinduoduo.market_ad_common.scheduler.g;
import com.xunmeng.pinduoduo.push_plugin_init.interfaces.adpter.scheduler.PluginReadyImprResult;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
class c {
    public static PluginReadyImprResult.ImprParam a(g.b bVar) {
        if (bVar == null) {
            return null;
        }
        PluginReadyImprResult.ImprParam imprParam = new PluginReadyImprResult.ImprParam();
        imprParam.msgState = b(bVar.b());
        imprParam.trackJson = bVar.a();
        imprParam.trackParam = bVar.e();
        return imprParam;
    }

    public static PluginReadyImprResult.MsgState b(g.d dVar) {
        if (dVar == null) {
            return null;
        }
        PluginReadyImprResult.MsgState msgState = new PluginReadyImprResult.MsgState();
        msgState.msgId = dVar.e();
        msgState.extra = dVar.c();
        msgState.quotaCount = dVar.g();
        return msgState;
    }
}
