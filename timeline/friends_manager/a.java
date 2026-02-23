package com.xunmeng.pinduoduo.timeline.friends_manager;

import android.text.TextUtils;
import com.aimi.android.common.cmt.CMTCallback;
import com.google.devtools.build.android.desugar.runtime.ThrowableExtension;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.core.config.Configuration;
import com.xunmeng.pinduoduo.aop_defensor.p;
import com.xunmeng.pinduoduo.arch.vita.database.VitaDatabase;
import com.xunmeng.pinduoduo.basekit.util.TimeStamp;
import com.xunmeng.pinduoduo.social.common.entity.FriendInfo;
import com.xunmeng.pinduoduo.social.common.r.a;
import com.xunmeng.pinduoduo.social.common.search.SearchFriendsEntity;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;
import com.xunmeng.pinduoduo.timeline.extension.customize.ConcurrentHashMapImpl;
import com.xunmeng.pinduoduo.timeline.extension.friends.ITimelineFriendOperate;
import com.xunmeng.pinduoduo.timeline.extension.friends.TimelineFriend;
import com.xunmeng.pinduoduo.timeline.friends_loader.PxqFriendsLoaderV2;
import com.xunmeng.pinduoduo.timeline.friends_manager.a;
import com.xunmeng.pinduoduo.timeline.momentchat.entity.MomentsChatUserInfo;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class a {
    private static volatile a y;
    private volatile boolean D;
    private volatile String G;
    private volatile boolean I;
    private volatile boolean J;
    private volatile String K;
    private long N;
    private final long z = com.xunmeng.pinduoduo.basekit.commonutil.b.f(Configuration.getInstance().getConfiguration("timeline.sync_friends_interval_timestamp", "18000000"), 18000000);
    private final long A = com.xunmeng.pinduoduo.basekit.commonutil.b.f(Configuration.getInstance().getConfiguration("timeline.friends_disk_cache_valid_time", "86400000"), 86400000);
    private final long B = com.xunmeng.pinduoduo.basekit.commonutil.b.f(Configuration.getInstance().getConfiguration("timeline.get_userinfo_pending_time", "10000"), VitaDatabase.VITA_DATA_BASE_LOCK_TIMEOUT);
    private final HashSet<String> C = new HashSet<>();
    private Map<String, TimelineFriend> E = new ConcurrentHashMapImpl();
    private final List<com.xunmeng.pinduoduo.arch.foundation.a.a<Object>> F = new ArrayList();

    /* renamed from: a  reason: collision with root package name */
    public final Set<TimelineFriend> f23139a = Collections.synchronizedSet(new HashSet());
    private volatile long H = -1;
    private final Object L = new Object();
    private final List<CountDownLatch> M = new ArrayList();

    /* compiled from: Pdd */
    /* renamed from: com.xunmeng.pinduoduo.timeline.friends_manager.a$2  reason: invalid class name */
    /* loaded from: classes6.dex */
    public class AnonymousClass2 extends CMTCallback<List<MomentsChatUserInfo>> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ WeakReference f23140a;

        AnonymousClass2(WeakReference weakReference) {
            this.f23140a = weakReference;
        }

        @Override // com.xunmeng.pinduoduo.basekit.http.callback.CommonCallback
        /* renamed from: c */
        public void onResponseSuccess(int i, final List<MomentsChatUserInfo> list) {
            com.xunmeng.pinduoduo.arch.foundation.b.f.c((ITimelineFriendOperate.a) this.f23140a.get()).f(new com.xunmeng.pinduoduo.arch.foundation.a.a(this, list) { // from class: com.xunmeng.pinduoduo.timeline.friends_manager.l
                private final a.AnonymousClass2 b;
                private final List c;

                @Override // com.xunmeng.pinduoduo.arch.foundation.a.a
                public void a(Object obj) {
                    this.b.d(this.c, (ITimelineFriendOperate.a) obj);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.b = this;
                    this.c = list;
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public final /* synthetic */ void d(List list, ITimelineFriendOperate.a aVar) {
            aVar.a(a.b.h(list).m(new com.xunmeng.pinduoduo.arch.foundation.a.c(this) { // from class: com.xunmeng.pinduoduo.timeline.friends_manager.m

                /* renamed from: a  reason: collision with root package name */
                private final a.AnonymousClass2 f23143a;

                @Override // com.xunmeng.pinduoduo.arch.foundation.a.c, com.xunmeng.pinduoduo.arch.foundation.a.b
                public Object apply(Object obj) {
                    return this.f23143a.e((MomentsChatUserInfo) obj);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f23143a = this;
                }
            }).j());
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public final /* synthetic */ TimelineFriend e(MomentsChatUserInfo momentsChatUserInfo) {
            FriendInfo convertToFriendInfo = momentsChatUserInfo.convertToFriendInfo();
            convertToFriendInfo.setFriend(a.this.f23139a.contains(convertToFriendInfo));
            return convertToFriendInfo;
        }
    }

    private void P(List<? extends TimelineFriend> list) {
        this.I = true;
        if (list == null) {
            list = new ArrayList<>(0);
        }
        if (this.f23139a.size() != com.xunmeng.pinduoduo.aop_defensor.l.u(list) || !this.f23139a.containsAll(list)) {
            this.f23139a.clear();
            this.f23139a.addAll(list);
        }
        a.b.h(list).l(new com.xunmeng.pinduoduo.arch.foundation.a.a(this) { // from class: com.xunmeng.pinduoduo.timeline.friends_manager.e
            private final a b;

            @Override // com.xunmeng.pinduoduo.arch.foundation.a.a
            public void a(Object obj) {
                this.b.u((TimelineFriend) obj);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.b = this;
            }
        });
    }

    private static boolean V(TimelineFriend timelineFriend) {
        return (timelineFriend == null || TextUtils.isEmpty(timelineFriend.getAvatar()) || TextUtils.isEmpty(timelineFriend.getDisplayName())) ? false : true;
    }

    public void c(Object obj) {
        this.J = false;
        this.H = p.c(TimeStamp.getRealLocalTime());
        synchronized (this.F) {
            a.b.h(this.F).l(b.b);
            this.F.clear();
        }
        synchronized (this.M) {
            a.b.h(this.M).l(c.b);
        }
        PLog.logI(com.pushsdk.a.d, "\u0005\u00075bF\u0005\u0007%s\u0005\u0007%s", "0", obj, Long.valueOf(TimeStamp.getRealLocalTimeV2() - this.N));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void u(TimelineFriend timelineFriend) {
        j(timelineFriend, true);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void v(TimelineFriend timelineFriend) {
        j(timelineFriend, true);
    }

    private void O() {
        final PxqFriendsLoaderV2.LoadType loadType;
        if (this.J) {
            PLog.logI(com.pushsdk.a.d, "\u0005\u00075bh", "0");
            return;
        }
        this.J = true;
        this.N = TimeStamp.getRealLocalTimeV2();
        if (this.I) {
            loadType = PxqFriendsLoaderV2.LoadType.NETWORK_ONLY;
        } else {
            loadType = PxqFriendsLoaderV2.LoadType.CACHE_PREFER;
        }
        PxqFriendsLoaderV2.Builder.get().setLoadType(loadType).setCacheTimeout(this.A).scene("COLD_STARTUP").setFriendsLoadedCallback(new com.xunmeng.pinduoduo.timeline.friends_loader.b() { // from class: com.xunmeng.pinduoduo.timeline.friends_manager.a.1
            @Override // com.xunmeng.pinduoduo.timeline.friends_loader.b
            public void a(SearchFriendsEntity searchFriendsEntity) {
                if (searchFriendsEntity != null) {
                    a.this.c(loadType);
                }
            }

            @Override // com.xunmeng.pinduoduo.timeline.friends_loader.b
            public void b(SearchFriendsEntity searchFriendsEntity, int i) {
                a.this.c(loadType);
            }
        }).build().a();
    }

    private void Q(TimelineFriend timelineFriend) {
        com.xunmeng.pinduoduo.aop_defensor.l.I(this.E, timelineFriend.getScid(), timelineFriend);
    }

    private void S(String str) {
        this.f23139a.clear();
        this.E.clear();
        this.H = -1L;
        this.G = str;
        this.I = false;
        this.J = false;
        this.K = null;
    }

    private void T(List<String> list) {
        synchronized (this.L) {
            this.C.addAll(list);
            if (!this.D) {
                this.D = true;
                ThreadPool.getInstance().delayTask(ThreadBiz.PXQ, "FriendsRepository#getUserInfoList", new Runnable(this) { // from class: com.xunmeng.pinduoduo.timeline.friends_manager.g

                    /* renamed from: a  reason: collision with root package name */
                    private final a f23141a;

                    @Override // java.lang.Runnable
                    public void run() {
                        this.f23141a.s();
                    }

                    /* JADX INFO: Access modifiers changed from: package-private */
                    {
                        this.f23141a = this;
                    }
                }, this.B);
            }
        }
    }

    private void U(List<String> list, WeakReference<ITimelineFriendOperate.a> weakReference) {
        int i;
        final ArrayList arrayList = new ArrayList();
        final ArrayList arrayList2 = new ArrayList();
        a.b.h(list).l(new com.xunmeng.pinduoduo.arch.foundation.a.a(this, arrayList, arrayList2) { // from class: com.xunmeng.pinduoduo.timeline.friends_manager.i
            private final a b;
            private final List c;
            private final List d;

            @Override // com.xunmeng.pinduoduo.arch.foundation.a.a
            public void a(Object obj) {
                this.b.q(this.c, this.d, (String) obj);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.b = this;
                this.c = arrayList;
                this.d = arrayList2;
            }
        });
        com.xunmeng.pinduoduo.arch.foundation.b.f.c(weakReference.get()).f(new com.xunmeng.pinduoduo.arch.foundation.a.a(arrayList) { // from class: com.xunmeng.pinduoduo.timeline.friends_manager.j
            private final List b;

            @Override // com.xunmeng.pinduoduo.arch.foundation.a.a
            public void a(Object obj) {
                ((ITimelineFriendOperate.a) obj).a(this.b);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.b = arrayList;
            }
        });
        Object[] objArr = new Object[1];
        if (list != null) {
            i = com.xunmeng.pinduoduo.aop_defensor.l.u(list);
        } else {
            i = 0;
        }
        objArr[0] = Integer.valueOf(i);
        PLog.logI(com.pushsdk.a.d, "\u0005\u00075cI\u0005\u0007%s", "0", objArr);
        if (!arrayList2.isEmpty()) {
            PLog.logI(com.pushsdk.a.d, "\u0005\u00075cN\u0005\u0007%s", "0", Integer.valueOf(com.xunmeng.pinduoduo.aop_defensor.l.u(arrayList2)));
            com.xunmeng.pinduoduo.timeline.momentchat.d.a.a().b(arrayList2, new AnonymousClass2(weakReference));
        }
    }

    private void W() {
        if (!this.I) {
            O();
        }
    }

    public static a b() {
        if (y == null) {
            synchronized (a.class) {
                if (y == null) {
                    y = new a(com.xunmeng.pinduoduo.timeline.extension.b.b.b());
                }
            }
        } else {
            String str = y.G;
            String b = com.xunmeng.pinduoduo.timeline.extension.b.b.b();
            if (!TextUtils.equals(str, b)) {
                PLog.logI(com.pushsdk.a.d, "\u0005\u00075bg\u0005\u0007%s\u0005\u0007%s", "0", y.G, b);
                y.S(b);
            }
        }
        return y;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ void w(CountDownLatch countDownLatch) {
        if (countDownLatch != null) {
            countDownLatch.countDown();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ void x(com.xunmeng.pinduoduo.arch.foundation.a.a aVar) {
        if (aVar != null) {
            aVar.a(null);
        }
    }

    public void d(List<? extends TimelineFriend> list, String str) {
        this.K = str;
        P(list);
    }

    public void g() {
        if (this.H == -1 || p.c(TimeStamp.getRealLocalTime()) - this.H > this.z) {
            O();
        }
    }

    public void h(TimelineFriend timelineFriend) {
        if (timelineFriend != null) {
            j(timelineFriend, false);
            this.f23139a.add(timelineFriend);
        }
    }

    public void i(TimelineFriend timelineFriend) {
        if (timelineFriend != null) {
            this.f23139a.remove(timelineFriend);
        }
    }

    public void j(TimelineFriend timelineFriend, boolean z) {
        if (timelineFriend != null && !TextUtils.isEmpty(timelineFriend.getScid())) {
            TimelineFriend timelineFriend2 = (TimelineFriend) com.xunmeng.pinduoduo.aop_defensor.l.h(this.E, timelineFriend.getScid());
            if (timelineFriend2 != null) {
                R(timelineFriend2, timelineFriend, z);
            } else {
                Q(timelineFriend);
            }
        }
    }

    public List<TimelineFriend> l(List<String> list) {
        if (this.I) {
            return k(list, true);
        }
        CountDownLatch countDownLatch = new CountDownLatch(1);
        synchronized (this.M) {
            this.M.add(countDownLatch);
        }
        O();
        try {
            try {
                PLog.logI(com.pushsdk.a.d, "\u0005\u00075ch", "0");
                countDownLatch.await(2000L, TimeUnit.MILLISECONDS);
                List<TimelineFriend> k = k(list, true);
                synchronized (this.M) {
                    this.M.remove(countDownLatch);
                }
                return k;
            } catch (InterruptedException e) {
                ThrowableExtension.printStackTrace(e);
                synchronized (this.M) {
                    this.M.remove(countDownLatch);
                    return k(list, true);
                }
            }
        } catch (Throwable th) {
            synchronized (this.M) {
                this.M.remove(countDownLatch);
                throw th;
            }
        }
    }

    public void m(final List<String> list, ITimelineFriendOperate.a aVar, boolean z) {
        final WeakReference<ITimelineFriendOperate.a> weakReference = new WeakReference<>(aVar);
        if (!this.I && z) {
            synchronized (this.F) {
                this.F.add(new com.xunmeng.pinduoduo.arch.foundation.a.a(this, list, weakReference) { // from class: com.xunmeng.pinduoduo.timeline.friends_manager.h
                    private final a b;
                    private final List c;
                    private final WeakReference d;

                    @Override // com.xunmeng.pinduoduo.arch.foundation.a.a
                    public void a(Object obj) {
                        this.b.r(this.c, this.d, obj);
                    }

                    /* JADX INFO: Access modifiers changed from: package-private */
                    {
                        this.b = this;
                        this.c = list;
                        this.d = weakReference;
                    }
                });
            }
            O();
            return;
        }
        U(list, weakReference);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public Set<TimelineFriend> n() {
        Set<TimelineFriend> k;
        synchronized (this.f23139a) {
            try {
                try {
                    k = a.b.h(this.f23139a).m(new com.xunmeng.pinduoduo.arch.foundation.a.c(this) { // from class: com.xunmeng.pinduoduo.timeline.friends_manager.k

                        /* renamed from: a  reason: collision with root package name */
                        private final a f23142a;

                        @Override // com.xunmeng.pinduoduo.arch.foundation.a.c, com.xunmeng.pinduoduo.arch.foundation.a.b
                        public Object apply(Object obj) {
                            return this.f23142a.o((TimelineFriend) obj);
                        }

                        /* JADX INFO: Access modifiers changed from: package-private */
                        {
                            this.f23142a = this;
                        }
                    }).k();
                } catch (Exception unused) {
                    return new HashSet();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return k;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ TimelineFriend o(TimelineFriend timelineFriend) {
        return (TimelineFriend) com.xunmeng.pinduoduo.aop_defensor.l.h(this.E, timelineFriend.getScid());
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void q(List list, List list2, String str) {
        TimelineFriend timelineFriend = (TimelineFriend) com.xunmeng.pinduoduo.aop_defensor.l.h(this.E, str);
        if (V(timelineFriend)) {
            if (!this.f23139a.isEmpty() && !this.f23139a.contains(timelineFriend) && !TextUtils.isEmpty(timelineFriend.getNickname())) {
                PLog.logI(com.pushsdk.a.d, "\u0005\u00075cO\u0005\u0007%s", "0", timelineFriend);
                timelineFriend.setDisplayName(timelineFriend.getNickname());
                timelineFriend.setDisplayNamePinyin(timelineFriend.getNicknamePinyin());
            }
            timelineFriend.setFriend(this.f23139a.contains(timelineFriend));
            list.add(timelineFriend);
            return;
        }
        list2.add(str);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void s() {
        synchronized (this.L) {
            ArrayList arrayList = new ArrayList(this.C);
            com.xunmeng.pinduoduo.timeline.momentchat.d.a.a().b(arrayList, null);
            PLog.logI(com.pushsdk.a.d, "\u0005\u00075cP\u0005\u0007%s", "0", Integer.valueOf(com.xunmeng.pinduoduo.aop_defensor.l.u(arrayList)));
            this.C.clear();
            this.D = false;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void t(List list, List list2, String str) {
        TimelineFriend timelineFriend = (TimelineFriend) com.xunmeng.pinduoduo.aop_defensor.l.h(this.E, str);
        if (V(timelineFriend)) {
            if (!this.f23139a.isEmpty() && !this.f23139a.contains(timelineFriend) && !TextUtils.isEmpty(timelineFriend.getNickname())) {
                PLog.logI(com.pushsdk.a.d, "\u0005\u00075cQ\u0005\u0007%s", "0", timelineFriend);
                timelineFriend.setDisplayName(timelineFriend.getNickname());
                timelineFriend.setDisplayNamePinyin(timelineFriend.getNicknamePinyin());
            }
            timelineFriend.setFriend(this.f23139a.contains(timelineFriend));
            list.add(timelineFriend);
            return;
        }
        list2.add(str);
    }

    private a(String str) {
        this.G = str;
    }

    private void R(TimelineFriend timelineFriend, TimelineFriend timelineFriend2, boolean z) {
        if (!TextUtils.isEmpty(timelineFriend2.getAvatar())) {
            timelineFriend.setAvatar(timelineFriend2.getAvatar());
        }
        if (!TextUtils.isEmpty(timelineFriend2.getDisplayName())) {
            timelineFriend.setDisplayName(timelineFriend2.getDisplayName());
        }
        if (!TextUtils.isEmpty(timelineFriend2.getNickname())) {
            timelineFriend.setNickname(timelineFriend2.getNickname());
        }
        if (z) {
            timelineFriend.setNicknamePinyin(timelineFriend2.getNicknamePinyin());
            timelineFriend.setDisplayNamePinyin(timelineFriend2.getDisplayNamePinyin());
        }
    }

    public void f(List<? extends TimelineFriend> list) {
        a.b.h(list).l(new com.xunmeng.pinduoduo.arch.foundation.a.a(this) { // from class: com.xunmeng.pinduoduo.timeline.friends_manager.d
            private final a b;

            @Override // com.xunmeng.pinduoduo.arch.foundation.a.a
            public void a(Object obj) {
                this.b.v((TimelineFriend) obj);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.b = this;
            }
        });
    }

    public List<TimelineFriend> k(List<String> list, boolean z) {
        int i;
        W();
        final ArrayList arrayList = new ArrayList();
        final ArrayList arrayList2 = new ArrayList();
        a.b.h(list).l(new com.xunmeng.pinduoduo.arch.foundation.a.a(this, arrayList, arrayList2) { // from class: com.xunmeng.pinduoduo.timeline.friends_manager.f
            private final a b;
            private final List c;
            private final List d;

            @Override // com.xunmeng.pinduoduo.arch.foundation.a.a
            public void a(Object obj) {
                this.b.t(this.c, this.d, (String) obj);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.b = this;
                this.c = arrayList;
                this.d = arrayList2;
            }
        });
        Object[] objArr = new Object[1];
        if (list != null) {
            i = com.xunmeng.pinduoduo.aop_defensor.l.u(list);
        } else {
            i = 0;
        }
        objArr[0] = Integer.valueOf(i);
        PLog.logI(com.pushsdk.a.d, "\u0005\u00075bL\u0005\u0007%s", "0", objArr);
        if (z && !arrayList2.isEmpty()) {
            PLog.logI(com.pushsdk.a.d, "\u0005\u00075cb\u0005\u0007%s", "0", Integer.valueOf(com.xunmeng.pinduoduo.aop_defensor.l.u(arrayList2)));
            T(arrayList2);
        }
        return arrayList;
    }

    public String e() {
        return this.K;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void r(List list, WeakReference weakReference, Object obj) {
        U(list, weakReference);
    }
}
