package com.xunmeng.pinduoduo.friend.service;

import android.content.Context;
import android.text.TextUtils;
import android.util.Pair;
import com.aimi.android.common.cmt.CMTCallback;
import com.aimi.android.common.http.HttpCall;
import com.google.gson.JsonObject;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.pinduoduo.base.activity.BaseActivity;
import com.xunmeng.pinduoduo.basekit.http.entity.HttpError;
import com.xunmeng.pinduoduo.friend.constant.a;
import com.xunmeng.pinduoduo.friend.entity.OpenedFriendInfo;
import com.xunmeng.pinduoduo.social.common.entity.FriendInfo;
import com.xunmeng.pinduoduo.social.common.util.b;
import com.xunmeng.pinduoduo.timeline.extension.interfaces.IMService;
import com.xunmeng.pinduoduo.timeline.extension.interfaces.ModuleServiceCallback;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class FriendServiceImpl implements IFriendInternalService, IMService {
    @Override // com.xunmeng.pinduoduo.timeline.extension.interfaces.IMService
    public void showAddFriendDialog(Context context, String str, String str2, String str3, String str4, ModuleServiceCallback<Pair<Boolean, String>> moduleServiceCallback) {
        showAddFriendDialog(context, str, str2, str3, str4, null, moduleServiceCallback);
    }

    @Override // com.xunmeng.pinduoduo.friend.service.IFriendInternalService
    public void getOpenedFriends(Context context, final ModuleServiceCallback<OpenedFriendInfo> moduleServiceCallback) {
        Object obj;
        JsonObject jsonObject = new JsonObject();
        jsonObject.addProperty("contact_permission", Boolean.valueOf(b.c(context)));
        HttpCall.Builder params = HttpCall.get().method("post").url(a.k()).params(jsonObject.toString());
        if (context instanceof BaseActivity) {
            obj = ((BaseActivity) context).requestTag();
        } else {
            obj = null;
        }
        params.tag(obj).header(a.b()).callback(new CMTCallback<OpenedFriendInfo>() { // from class: com.xunmeng.pinduoduo.friend.service.FriendServiceImpl.1
            @Override // com.xunmeng.pinduoduo.basekit.http.callback.CommonCallback
            /* renamed from: c */
            public void onResponseSuccess(int i, OpenedFriendInfo openedFriendInfo) {
                ModuleServiceCallback moduleServiceCallback2 = moduleServiceCallback;
                if (moduleServiceCallback2 != null && openedFriendInfo != null) {
                    moduleServiceCallback2.onAction(openedFriendInfo);
                }
            }

            @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
            public void onFailure(Exception exc) {
                ModuleServiceCallback moduleServiceCallback2 = moduleServiceCallback;
                if (moduleServiceCallback2 != null) {
                    moduleServiceCallback2.onAction(null);
                }
            }

            @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
            public void onResponseError(int i, HttpError httpError) {
                ModuleServiceCallback moduleServiceCallback2 = moduleServiceCallback;
                if (moduleServiceCallback2 != null) {
                    moduleServiceCallback2.onAction(null);
                }
            }
        }).build().execute();
    }

    @Override // com.xunmeng.pinduoduo.timeline.extension.interfaces.IMService
    public void reqFriendOperation(Context context, List<String> list, int i, ModuleServiceCallback<Boolean> moduleServiceCallback) {
        if (moduleServiceCallback != null) {
            moduleServiceCallback.onAction(false);
        }
    }

    @Override // com.xunmeng.pinduoduo.timeline.extension.interfaces.IMService
    public void showAddFriendDialog(Context context, String str, String str2) {
        showAddFriendDialog(context, str, com.pushsdk.a.d, str2, null, null, null);
    }

    @Override // com.xunmeng.pinduoduo.timeline.extension.interfaces.IMService
    public void acceptFriend(Context context, String str, String str2, String str3, String str4, String str5, ModuleServiceCallback<Pair<Boolean, String>> moduleServiceCallback) {
        if (TextUtils.isEmpty(str)) {
            PLog.logI(com.pushsdk.a.d, "\u0005\u00073xF", "0");
            return;
        }
        FriendInfo friendInfo = new FriendInfo();
        friendInfo.setScid(str);
        friendInfo.setAvatar(str2);
        friendInfo.setNickname(str3);
        friendInfo.setDisplayName(str4);
        com.xunmeng.pinduoduo.friend.d.a.b().f(context, friendInfo, str5, moduleServiceCallback);
    }

    @Override // com.xunmeng.pinduoduo.timeline.extension.interfaces.IMService
    public void blockFriend(Context context, String str, String str2, IMService.a aVar) {
        if (TextUtils.isEmpty(str)) {
            PLog.logI(com.pushsdk.a.d, "\u0005\u00073xG", "0");
            return;
        }
        FriendInfo friendInfo = new FriendInfo();
        friendInfo.setScid(str);
        com.xunmeng.pinduoduo.friend.d.a.b().p(context, friendInfo, null, aVar, str2);
    }

    @Override // com.xunmeng.pinduoduo.timeline.extension.interfaces.IMService
    public void deleteFriend(Context context, String str, IMService.a aVar, String str2) {
        if (TextUtils.isEmpty(str)) {
            PLog.logI(com.pushsdk.a.d, "\u0005\u00073x4", "0");
            return;
        }
        FriendInfo friendInfo = new FriendInfo();
        friendInfo.setScid(str);
        com.xunmeng.pinduoduo.friend.d.a.b().n(context, friendInfo, aVar, str2);
    }

    @Override // com.xunmeng.pinduoduo.timeline.extension.interfaces.IMService
    public void ignoreRecFriend(Context context, String str, String str2) {
        if (TextUtils.isEmpty(str)) {
            PLog.logI(com.pushsdk.a.d, "\u0005\u00073x3", "0");
            return;
        }
        FriendInfo friendInfo = new FriendInfo();
        friendInfo.setScid(str);
        com.xunmeng.pinduoduo.friend.d.a.b().j(context, friendInfo, str2);
    }

    @Override // com.xunmeng.pinduoduo.timeline.extension.interfaces.IMService
    public void postDeleteFriendMsg(String str) {
        if (TextUtils.isEmpty(str)) {
            PLog.logI(com.pushsdk.a.d, "\u0005\u00073x4", "0");
            return;
        }
        FriendInfo friendInfo = new FriendInfo();
        friendInfo.setScid(str);
        com.xunmeng.pinduoduo.friend.d.a.b().l(friendInfo);
    }

    @Override // com.xunmeng.pinduoduo.timeline.extension.interfaces.IMService
    public void showAddFriendDialog(Context context, String str, String str2, String str3, String str4, String str5, ModuleServiceCallback<Pair<Boolean, String>> moduleServiceCallback) {
        if (!com.xunmeng.pinduoduo.util.a.c(context) && !TextUtils.isEmpty(str)) {
            FriendInfo friendInfo = new FriendInfo();
            friendInfo.setScid(str);
            friendInfo.setChatGroupName(str4);
            friendInfo.setChatGroupId(str5);
            friendInfo.setPersonalCardFromScid(str2);
            com.xunmeng.pinduoduo.friend.d.a.b().e(context, friendInfo, str3, moduleServiceCallback);
            return;
        }
        PLog.logI(com.pushsdk.a.d, "\u0005\u00073wF", "0");
    }

    @Override // com.xunmeng.pinduoduo.timeline.extension.interfaces.IMService
    public void unblockFriend(Context context, String str, String str2, IMService.a aVar) {
        if (TextUtils.isEmpty(str)) {
            PLog.logI(com.pushsdk.a.d, "\u0005\u00073xH", "0");
            return;
        }
        FriendInfo friendInfo = new FriendInfo();
        friendInfo.setScid(str);
        com.xunmeng.pinduoduo.friend.d.a.b().q(context, friendInfo, null, aVar, str2);
    }

    @Override // com.xunmeng.pinduoduo.timeline.extension.interfaces.IMService
    public void acceptFriendByOneKey(Context context, String str, String str2, String str3, String str4, String str5, String str6, ModuleServiceCallback<Pair<Boolean, String>> moduleServiceCallback) {
        if (TextUtils.isEmpty(str)) {
            PLog.logI(com.pushsdk.a.d, "\u0005\u00073xI", "0");
            return;
        }
        FriendInfo friendInfo = new FriendInfo();
        friendInfo.setScid(str2);
        friendInfo.setAvatar(str3);
        friendInfo.setNickname(str4);
        friendInfo.setDisplayName(str5);
        com.xunmeng.pinduoduo.friend.d.a.b().h(context, friendInfo, str, str6, moduleServiceCallback);
    }
}
