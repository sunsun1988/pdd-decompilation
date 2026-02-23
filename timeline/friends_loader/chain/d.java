package com.xunmeng.pinduoduo.timeline.friends_loader.chain;

import android.text.TextUtils;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.pinduoduo.social.common.r.a;
import com.xunmeng.pinduoduo.social.common.search.SearchFriendsEntity;
import com.xunmeng.pinduoduo.timeline.friends_loader.PxqFriendsLoaderV2;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class d implements com.xunmeng.pinduoduo.arch.foundation.a.c<SearchFriendsEntity, Object> {

    /* renamed from: a  reason: collision with root package name */
    protected h f23128a;

    @Override // com.xunmeng.pinduoduo.arch.foundation.a.c, com.xunmeng.pinduoduo.arch.foundation.a.b
    /* renamed from: b */
    public Object apply(final SearchFriendsEntity searchFriendsEntity) {
        PLog.logI("Pxq.CacheEntityHandleFunc", "apply", "0");
        if (this.f23128a.h != 0) {
            this.f23128a.d.b("abandon");
            return null;
        }
        if (searchFriendsEntity != null) {
            PLog.logI(com.pushsdk.a.d, "\u0005\u00075bq\u0005\u0007%s", "0", Integer.valueOf(com.xunmeng.pinduoduo.aop_defensor.l.u(searchFriendsEntity.getFullFriendsList())));
            if (this.f23128a.b.loadType == PxqFriendsLoaderV2.LoadType.CACHE_PREFER) {
                if (!TextUtils.isEmpty(searchFriendsEntity.getFullVersion())) {
                    this.f23128a.j = searchFriendsEntity.getFullVersion();
                    this.f23128a.i = searchFriendsEntity.getFullFriendsList();
                    this.f23128a.f23131a.syncFriends(this.f23128a.i, this.f23128a.j);
                }
            } else if (searchFriendsEntity.getFullFriendsList().isEmpty()) {
                h hVar = this.f23128a;
                hVar.m = a.b.h(hVar.f23131a.getAllFriends()).m(e.f23129a).j();
                searchFriendsEntity.setFriendInfoList(this.f23128a.m);
            }
            this.f23128a.d.b("success");
        } else {
            this.f23128a.d.b("failure");
        }
        com.xunmeng.pinduoduo.arch.foundation.b.f.c(this.f23128a.b.callback).f(new com.xunmeng.pinduoduo.arch.foundation.a.a(searchFriendsEntity) { // from class: com.xunmeng.pinduoduo.timeline.friends_loader.chain.f
            private final SearchFriendsEntity b;

            @Override // com.xunmeng.pinduoduo.arch.foundation.a.a
            public void a(Object obj) {
                ((com.xunmeng.pinduoduo.timeline.friends_loader.b) obj).a(this.b);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.b = searchFriendsEntity;
            }
        });
        return null;
    }

    public d(h hVar) {
        this.f23128a = hVar;
    }
}
