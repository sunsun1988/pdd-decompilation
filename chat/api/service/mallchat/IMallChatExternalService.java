package com.xunmeng.pinduoduo.chat.api.service.mallchat;

import android.content.Context;
import com.aimi.android.common.cmt.CMTCallback;
import com.google.gson.JsonObject;
import com.xunmeng.pinduoduo.chat.api.foundation.c;
import com.xunmeng.pinduoduo.chat.api.foundation.g;
import com.xunmeng.pinduoduo.chat.api.foundation.h;
import com.xunmeng.pinduoduo.chat.api.service.mallchat.MallSendMessageBean;
import com.xunmeng.router.ModuleService;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public interface IMallChatExternalService extends ModuleService {
    void getGoodsServices(Object obj, String str, CMTCallback cMTCallback);

    void requestCoupon(String str, Context context, h<Boolean> hVar);

    void sendMergePayCard(String str, JsonObject jsonObject, g<Boolean> gVar);

    void sendMessage(MallSendMessageBean.CombinePayGoodsCardBean combinePayGoodsCardBean);

    void sendMessage(MallSendMessageBean.CombinePayTextBean combinePayTextBean);

    <T> void sendMessage(MallSendMessageBean.ExternalSendMessageModel<T> externalSendMessageModel);

    void sendSkuCard(String str, String str2, String str3, String str4, c<Boolean> cVar);

    void sendTemplateMessage(String str, String str2, JsonObject jsonObject, g<Boolean> gVar);
}
