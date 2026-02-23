package com.xunmeng.pinduoduo.timeline.friends_loader.chain;

import android.text.TextUtils;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.pinduoduo.social.common.entity.FriendInfo;
import com.xunmeng.pinduoduo.social.common.p.v;
import com.xunmeng.pinduoduo.social.common.r.a;
import com.xunmeng.pinduoduo.social.common.search.SearchFriendsEntity;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class i implements com.xunmeng.pinduoduo.arch.foundation.a.c<SearchFriendsEntity, v> {

    /* renamed from: a  reason: collision with root package name */
    protected h f23132a;

    @Override // com.xunmeng.pinduoduo.arch.foundation.a.c, com.xunmeng.pinduoduo.arch.foundation.a.b
    /* renamed from: b */
    public v apply(final SearchFriendsEntity searchFriendsEntity) {
        List<FriendInfo> j;
        PLog.logI("Pxq.RemoteRespHandleFunc", "apply", "0");
        if (searchFriendsEntity == null) {
            this.f23132a.d.d(false);
            com.xunmeng.pinduoduo.arch.foundation.b.f.c(this.f23132a.b.callback).f(new com.xunmeng.pinduoduo.arch.foundation.a.a(this) { // from class: com.xunmeng.pinduoduo.timeline.friends_loader.chain.j
                private final i b;

                @Override // com.xunmeng.pinduoduo.arch.foundation.a.a
                public void a(Object obj) {
                    this.b.e((com.xunmeng.pinduoduo.timeline.friends_loader.b) obj);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.b = this;
                }
            });
            return v.i(null);
        } else if (TextUtils.equals(this.f23132a.e, searchFriendsEntity.getFullVersion())) {
            if (this.f23132a.i != null) {
                j = this.f23132a.i;
            } else if (this.f23132a.m != null) {
                j = this.f23132a.m;
            } else {
                j = a.b.h(this.f23132a.f23131a.getAllFriends()).m(k.f23133a).j();
            }
            PLog.logI(com.pushsdk.a.d, "\u0005\u00075bt\u0005\u0007%s", "0", Integer.valueOf(com.xunmeng.pinduoduo.aop_defensor.l.u(j)));
            searchFriendsEntity.setFriendInfoList(j);
            this.f23132a.d.d(true);
            com.xunmeng.pinduoduo.arch.foundation.b.f.c(this.f23132a.b.callback).f(new com.xunmeng.pinduoduo.arch.foundation.a.a(this, searchFriendsEntity) { // from class: com.xunmeng.pinduoduo.timeline.friends_loader.chain.l
                private final i b;
                private final SearchFriendsEntity c;

                @Override // com.xunmeng.pinduoduo.arch.foundation.a.a
                public void a(Object obj) {
                    this.b.d(this.c, (com.xunmeng.pinduoduo.timeline.friends_loader.b) obj);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.b = this;
                    this.c = searchFriendsEntity;
                }
            });
            return v.h(false);
        } else {
            this.f23132a.f23131a.syncFriends(searchFriendsEntity.getFullFriendsList(), searchFriendsEntity.getFullVersion());
            this.f23132a.d.d(true);
            com.xunmeng.pinduoduo.arch.foundation.b.f.c(this.f23132a.b.callback).f(new com.xunmeng.pinduoduo.arch.foundation.a.a(this, searchFriendsEntity) { // from class: com.xunmeng.pinduoduo.timeline.friends_loader.chain.m
                private final i b;
                private final SearchFriendsEntity c;

                @Override // com.xunmeng.pinduoduo.arch.foundation.a.a
                public void a(Object obj) {
                    this.b.c(this.c, (com.xunmeng.pinduoduo.timeline.friends_loader.b) obj);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.b = this;
                    this.c = searchFriendsEntity;
                }
            });
            return v.h(true);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void c(SearchFriendsEntity searchFriendsEntity, com.xunmeng.pinduoduo.timeline.friends_loader.b bVar) {
        bVar.b(searchFriendsEntity, this.f23132a.h);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void d(SearchFriendsEntity searchFriendsEntity, com.xunmeng.pinduoduo.timeline.friends_loader.b bVar) {
        bVar.b(searchFriendsEntity, this.f23132a.h);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void e(com.xunmeng.pinduoduo.timeline.friends_loader.b bVar) {
        bVar.b(null, this.f23132a.h);
    }

    public i(h hVar) {
        this.f23132a = hVar;
    }
}
