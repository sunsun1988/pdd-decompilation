package com.xunmeng.pinduoduo.push_plugin_init.interfaces.service;

import com.xunmeng.pinduoduo.push_plugin_init.interfaces.adpter.c_push.IPluginPushNotificationCallback;
import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public interface INotificationImprService {

    /* compiled from: Pdd */
    /* loaded from: classes5.dex */
    public enum ACTIONS {
        ACTION_CANCEL_NOTIFICATION,
        ACTION_SHOW_NOTIFICATION
    }

    void dealNotification(String str, JSONObject jSONObject, IPluginPushNotificationCallback iPluginPushNotificationCallback, ACTIONS actions, String str2);

    void imprNotification(String str, IPluginPushNotificationCallback iPluginPushNotificationCallback, String str2);
}
