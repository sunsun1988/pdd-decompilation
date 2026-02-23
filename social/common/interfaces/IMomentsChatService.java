package com.xunmeng.pinduoduo.social.common.interfaces;

import android.content.Context;
import com.google.gson.JsonObject;
import com.xunmeng.pinduoduo.social.common.entity.FriendInfo;
import com.xunmeng.pinduoduo.social.common.entity.GoodsEntity;
import com.xunmeng.router.ModuleService;
import java.util.List;
import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public interface IMomentsChatService extends ModuleService {
    void batchSendGoodsTextMessage(List<String> list, String str, String str2, c<Boolean> cVar);

    e getConversationModel(String str);

    String getIdentifier();

    void initChatSdk();

    void sendCommonLinkMessage(String str, JSONObject jSONObject, c<Boolean> cVar);

    boolean sendMallMessage(Context context, String str, GoodsEntity goodsEntity);

    boolean sendMessage(Context context, int i, String str, String str2, JsonObject jsonObject);

    boolean sendPersonCardMsg(Context context, FriendInfo friendInfo, String str);

    boolean sendPhotoMessage(Context context, String str, JSONObject jSONObject);

    boolean sendVideoMessage(Context context, String str, JSONObject jSONObject);

    void sync(String str);
}
