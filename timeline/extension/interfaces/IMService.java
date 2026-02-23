package com.xunmeng.pinduoduo.timeline.extension.interfaces;

import android.content.Context;
import android.util.Pair;
import com.xunmeng.router.ModuleService;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public interface IMService extends ModuleService {

    /* compiled from: Pdd */
    /* loaded from: classes6.dex */
    public interface a {
        void a();

        void b(String str);

        void c();
    }

    void acceptFriend(Context context, String str, String str2, String str3, String str4, String str5, ModuleServiceCallback<Pair<Boolean, String>> moduleServiceCallback);

    void acceptFriendByOneKey(Context context, String str, String str2, String str3, String str4, String str5, String str6, ModuleServiceCallback<Pair<Boolean, String>> moduleServiceCallback);

    void blockFriend(Context context, String str, String str2, a aVar);

    void deleteFriend(Context context, String str, a aVar, String str2);

    void ignoreRecFriend(Context context, String str, String str2);

    void postDeleteFriendMsg(String str);

    void reqFriendOperation(Context context, List<String> list, int i, ModuleServiceCallback<Boolean> moduleServiceCallback);

    void showAddFriendDialog(Context context, String str, String str2);

    void showAddFriendDialog(Context context, String str, String str2, String str3, String str4, ModuleServiceCallback<Pair<Boolean, String>> moduleServiceCallback);

    void showAddFriendDialog(Context context, String str, String str2, String str3, String str4, String str5, ModuleServiceCallback<Pair<Boolean, String>> moduleServiceCallback);

    void unblockFriend(Context context, String str, String str2, a aVar);
}
