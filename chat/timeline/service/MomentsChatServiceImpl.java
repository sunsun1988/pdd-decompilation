package com.xunmeng.pinduoduo.chat.timeline.service;

import android.content.Context;
import com.google.gson.JsonObject;
import com.xunmeng.pinduoduo.chat.api.service.IMomentsChatExternalService;
import com.xunmeng.pinduoduo.chat.api.service.c;
import com.xunmeng.pinduoduo.chat.timeline.b.b;
import com.xunmeng.pinduoduo.chat.timeline.config.MomentsChatConfig;
import com.xunmeng.pinduoduo.social.common.entity.FriendInfo;
import com.xunmeng.pinduoduo.social.common.entity.GoodsEntity;
import com.xunmeng.pinduoduo.social.common.interfaces.IMomentsChatService;
import com.xunmeng.pinduoduo.social.common.interfaces.a;
import com.xunmeng.pinduoduo.social.common.interfaces.e;
import java.util.List;
import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class MomentsChatServiceImpl implements IMomentsChatExternalService, IMomentsChatService {
    @Override // com.xunmeng.pinduoduo.social.common.interfaces.IMomentsChatService
    public e getConversationModel(String str) {
        return a.d(this, str);
    }

    @Override // com.xunmeng.pinduoduo.social.common.interfaces.IMomentsChatService
    public String getIdentifier() {
        return MomentsChatConfig.a();
    }

    @Override // com.xunmeng.pinduoduo.chat.api.service.IMomentsChatExternalService
    public void sendLandLordMessage(String str, c<Boolean> cVar) {
        com.xunmeng.pinduoduo.chat.timeline.a.a.a().e(str, cVar);
    }

    @Override // com.xunmeng.pinduoduo.social.common.interfaces.IMomentsChatService
    public boolean sendMallMessage(Context context, String str, GoodsEntity goodsEntity) {
        return a.a(this, context, str, goodsEntity);
    }

    @Override // com.xunmeng.pinduoduo.social.common.interfaces.IMomentsChatService
    public boolean sendMessage(Context context, int i, String str, String str2, JsonObject jsonObject) {
        return b.c(context, i, str, str2, jsonObject);
    }

    @Override // com.xunmeng.pinduoduo.social.common.interfaces.IMomentsChatService
    public boolean sendPersonCardMsg(Context context, FriendInfo friendInfo, String str) {
        return b.e(context, friendInfo, str);
    }

    @Override // com.xunmeng.pinduoduo.social.common.interfaces.IMomentsChatService
    public boolean sendPhotoMessage(Context context, String str, JSONObject jSONObject) {
        return com.xunmeng.pinduoduo.chat.timeline.a.a.a().c(context, str, jSONObject);
    }

    @Override // com.xunmeng.pinduoduo.social.common.interfaces.IMomentsChatService
    public boolean sendVideoMessage(Context context, String str, JSONObject jSONObject) {
        return com.xunmeng.pinduoduo.chat.timeline.a.a.a().d(context, str, jSONObject);
    }

    @Override // com.xunmeng.pinduoduo.social.common.interfaces.IMomentsChatService
    public void sync(String str) {
        b.a();
    }

    @Override // com.xunmeng.pinduoduo.social.common.interfaces.IMomentsChatService
    public void initChatSdk() {
        b.b();
    }

    @Override // com.xunmeng.pinduoduo.social.common.interfaces.IMomentsChatService
    public void batchSendGoodsTextMessage(List list, String str, String str2, com.xunmeng.pinduoduo.social.common.interfaces.c cVar) {
        a.c(this, list, str, str2, cVar);
    }

    @Override // com.xunmeng.pinduoduo.social.common.interfaces.IMomentsChatService
    public void sendCommonLinkMessage(String str, JSONObject jSONObject, com.xunmeng.pinduoduo.social.common.interfaces.c cVar) {
        a.b(this, str, jSONObject, cVar);
    }
}
