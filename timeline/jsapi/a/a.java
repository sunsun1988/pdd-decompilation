package com.xunmeng.pinduoduo.timeline.jsapi.a;

import com.google.devtools.build.android.desugar.runtime.ThrowableExtension;
import com.xunmeng.pdd_av_foundation.pddlive.common.messagelist.rich.LiveChatRichSpan;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.basekit.util.JSONFormatUtils;
import com.xunmeng.pinduoduo.chat.api.service.message.ConversationEntity;
import com.xunmeng.pinduoduo.social.common.entity.FriendInfo;
import com.xunmeng.pinduoduo.social.common.search.SearchFriendsEntity;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;
import com.xunmeng.pinduoduo.timeline.friends_loader.PxqFriendsLoaderV2;
import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class a {

    /* compiled from: Pdd */
    /* renamed from: com.xunmeng.pinduoduo.timeline.jsapi.a.a$1  reason: invalid class name */
    /* loaded from: classes6.dex */
    public class AnonymousClass1 implements com.xunmeng.pinduoduo.timeline.friends_loader.b {
        final /* synthetic */ com.xunmeng.pinduoduo.social.common.interfaces.c c;

        AnonymousClass1(com.xunmeng.pinduoduo.social.common.interfaces.c cVar) {
            this.c = cVar;
        }

        @Override // com.xunmeng.pinduoduo.timeline.friends_loader.b
        public void a(final SearchFriendsEntity searchFriendsEntity) {
            ThreadPool threadPool = ThreadPool.getInstance();
            ThreadBiz threadBiz = ThreadBiz.PXQ;
            final com.xunmeng.pinduoduo.social.common.interfaces.c cVar = this.c;
            threadPool.computeTask(threadBiz, "SelectFriendListDataManager#onCacheAcquired", new Runnable(cVar, searchFriendsEntity) { // from class: com.xunmeng.pinduoduo.timeline.jsapi.a.d

                /* renamed from: a  reason: collision with root package name */
                private final com.xunmeng.pinduoduo.social.common.interfaces.c f23427a;
                private final SearchFriendsEntity b;

                @Override // java.lang.Runnable
                public void run() {
                    a.d(this.f23427a, a.c(this.b));
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f23427a = cVar;
                    this.b = searchFriendsEntity;
                }
            });
        }

        @Override // com.xunmeng.pinduoduo.timeline.friends_loader.b
        public void b(final SearchFriendsEntity searchFriendsEntity, int i) {
            ThreadPool threadPool = ThreadPool.getInstance();
            ThreadBiz threadBiz = ThreadBiz.PXQ;
            final com.xunmeng.pinduoduo.social.common.interfaces.c cVar = this.c;
            threadPool.computeTask(threadBiz, "SelectFriendListDataManager#onFriendsAcquired", new Runnable(cVar, searchFriendsEntity) { // from class: com.xunmeng.pinduoduo.timeline.jsapi.a.e

                /* renamed from: a  reason: collision with root package name */
                private final com.xunmeng.pinduoduo.social.common.interfaces.c f23428a;
                private final SearchFriendsEntity b;

                @Override // java.lang.Runnable
                public void run() {
                    a.d(this.f23428a, a.c(this.b));
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f23428a = cVar;
                    this.b = searchFriendsEntity;
                }
            });
        }
    }

    public static void a(final com.xunmeng.pinduoduo.social.common.interfaces.c<JSONArray> cVar) {
        com.xunmeng.pinduoduo.timeline.momentchat.c.c.c(0, false, new com.xunmeng.pinduoduo.social.common.interfaces.c(cVar) { // from class: com.xunmeng.pinduoduo.timeline.jsapi.a.b
            private final com.xunmeng.pinduoduo.social.common.interfaces.c c;

            @Override // com.xunmeng.pinduoduo.social.common.interfaces.c
            public void a(Object obj) {
                a.f(this.c, (List) obj);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.c = cVar;
            }

            @Override // com.xunmeng.pinduoduo.social.common.interfaces.c
            public void b() {
                com.xunmeng.pinduoduo.social.common.interfaces.d.a(this);
            }
        });
    }

    public static void b(int i, com.xunmeng.pinduoduo.social.common.interfaces.c<JSONArray> cVar) {
        PxqFriendsLoaderV2.LoadType loadType = PxqFriendsLoaderV2.LoadType.NETWORK_ONLY;
        if (i == 1) {
            loadType = PxqFriendsLoaderV2.LoadType.CACHE_ONLY;
        } else if (i == 2) {
            loadType = PxqFriendsLoaderV2.LoadType.ALL;
        }
        PxqFriendsLoaderV2.Builder.get().scene("H5_REDPACKET_INVITE").setLoadType(loadType).setFriendsLoadedCallback(new AnonymousClass1(cVar)).build().a();
    }

    public static JSONArray c(SearchFriendsEntity searchFriendsEntity) {
        JSONArray jSONArray = new JSONArray();
        if (searchFriendsEntity != null) {
            Iterator V = l.V(searchFriendsEntity.getFriendInfoList());
            while (V.hasNext()) {
                FriendInfo friendInfo = (FriendInfo) V.next();
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put("scid", friendInfo.getScid());
                    jSONObject.put(LiveChatRichSpan.CONTENT_TYPE_NICKNAME, friendInfo.getNickname());
                    jSONObject.put("avatar", friendInfo.getAvatar());
                    jSONObject.put("display_name", friendInfo.getDisplayName());
                    jSONObject.put("gender", friendInfo.getGender());
                    jSONObject.put("display_name_pinyin", new JSONArray(JSONFormatUtils.toJson(friendInfo.getDisplayNamePinyin())));
                } catch (Exception e) {
                    ThrowableExtension.printStackTrace(e);
                }
                jSONArray.put(jSONObject);
            }
        }
        return jSONArray;
    }

    public static <T> void d(final com.xunmeng.pinduoduo.social.common.interfaces.c<T> cVar, final T t) {
        if (cVar != null) {
            ThreadPool.getInstance().uiTask(ThreadBiz.PXQ, "SelectFriendListDataManager#postToMainThread", new Runnable(cVar, t) { // from class: com.xunmeng.pinduoduo.timeline.jsapi.a.c

                /* renamed from: a  reason: collision with root package name */
                private final com.xunmeng.pinduoduo.social.common.interfaces.c f23426a;
                private final Object b;

                @Override // java.lang.Runnable
                public void run() {
                    this.f23426a.a(this.b);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f23426a = cVar;
                    this.b = t;
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ void f(com.xunmeng.pinduoduo.social.common.interfaces.c cVar, List list) {
        com.xunmeng.pinduoduo.timeline.momentchat.c.c.d(list);
        com.xunmeng.pinduoduo.timeline.momentchat.c.c.e(list);
        JSONArray jSONArray = new JSONArray();
        Iterator V = l.V(list);
        while (V.hasNext()) {
            ConversationEntity conversationEntity = (ConversationEntity) V.next();
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("scid", conversationEntity.getUid());
                jSONObject.put("avatar", conversationEntity.getLogo());
                jSONObject.put("display_name", conversationEntity.getNickName());
                jSONObject.put("chat_type", conversationEntity.getType());
                jSONObject.put("update_time", conversationEntity.getUpdateTime());
                jSONObject.put("display_name_pinyin", new JSONArray(conversationEntity.getPinyin()));
            } catch (Exception e) {
                ThrowableExtension.printStackTrace(e);
            }
            jSONArray.put(jSONObject);
        }
        d(cVar, jSONArray);
    }
}
