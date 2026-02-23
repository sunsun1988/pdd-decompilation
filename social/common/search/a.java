package com.xunmeng.pinduoduo.social.common.search;

import android.util.SparseArray;
import com.xunmeng.pinduoduo.aop_defensor.p;
import com.xunmeng.pinduoduo.social.common.entity.FriendInfo;
import com.xunmeng.pinduoduo.timeline.extension.friends.TimelineFriend;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class a {
    private final SparseArray<com.xunmeng.pinduoduo.social.common.search.a.a> e = new SparseArray<>();

    public static void a(com.xunmeng.pinduoduo.arch.foundation.a.a<Integer> aVar) {
        for (int i = 0; i <= 7; i++) {
            aVar.a(Integer.valueOf(i));
        }
    }

    public com.xunmeng.pinduoduo.social.common.search.a.a b(final int i, FriendInfo friendInfo) {
        return ((com.xunmeng.pinduoduo.social.common.search.a.a) com.xunmeng.pinduoduo.arch.foundation.b.f.c(this.e.get(i)).k(new com.xunmeng.pinduoduo.arch.foundation.a.e(this, i) { // from class: com.xunmeng.pinduoduo.social.common.search.c

            /* renamed from: a  reason: collision with root package name */
            private final a f22102a;
            private final int b;

            @Override // com.xunmeng.pinduoduo.arch.foundation.a.e
            public Object get() {
                return this.f22102a.c(this.b);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f22102a = this;
                this.b = i;
            }
        })).b(friendInfo);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ com.xunmeng.pinduoduo.social.common.search.a.a c(int i) {
        com.xunmeng.pinduoduo.social.common.search.a.a aVar = new com.xunmeng.pinduoduo.social.common.search.a.a() { // from class: com.xunmeng.pinduoduo.social.common.search.a.1
            @Override // com.xunmeng.pinduoduo.social.common.search.a.a
            public List<TimelineFriend.PinyinEntity> e(int i2) {
                return null;
            }

            @Override // com.xunmeng.pinduoduo.social.common.search.a.a
            public void f(String str) {
            }

            @Override // com.xunmeng.pinduoduo.social.common.search.a.a
            public String c() {
                return null;
            }

            @Override // com.xunmeng.pinduoduo.social.common.search.a.a
            public List<TimelineFriend.PinyinEntity> d() {
                return null;
            }
        };
        this.e.put(i, aVar);
        return aVar;
    }

    public a() {
        a(new com.xunmeng.pinduoduo.arch.foundation.a.a(this) { // from class: com.xunmeng.pinduoduo.social.common.search.b
            private final a b;

            @Override // com.xunmeng.pinduoduo.arch.foundation.a.a
            public void a(Object obj) {
                this.b.d((Integer) obj);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.b = this;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void d(Integer num) {
        switch (p.b(num)) {
            case 0:
                this.e.put(p.b(num), new com.xunmeng.pinduoduo.social.common.search.a.e());
                return;
            case 1:
                this.e.put(p.b(num), new com.xunmeng.pinduoduo.social.common.search.a.g());
                return;
            case 2:
                this.e.put(p.b(num), new com.xunmeng.pinduoduo.social.common.search.a.h());
                return;
            case 3:
                this.e.put(p.b(num), new com.xunmeng.pinduoduo.social.common.search.a.f());
                return;
            case 4:
                this.e.put(p.b(num), new com.xunmeng.pinduoduo.social.common.search.a.i());
                return;
            case 5:
                this.e.put(p.b(num), new com.xunmeng.pinduoduo.social.common.search.a.c());
                return;
            case 6:
                this.e.put(p.b(num), new com.xunmeng.pinduoduo.social.common.search.a.d());
                return;
            case 7:
                this.e.put(p.b(num), new com.xunmeng.pinduoduo.social.common.search.a.b());
                return;
            default:
                return;
        }
    }
}
