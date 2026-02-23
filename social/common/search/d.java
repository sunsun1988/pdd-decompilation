package com.xunmeng.pinduoduo.social.common.search;

import android.os.SystemClock;
import android.text.TextUtils;
import android.util.SparseArray;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.pinduoduo.aop_defensor.p;
import com.xunmeng.pinduoduo.basekit.util.CollectionUtils;
import com.xunmeng.pinduoduo.social.common.entity.FriendInfo;
import com.xunmeng.pinduoduo.social.common.search.o;
import com.xunmeng.pinduoduo.social.common.util.bv;
import com.xunmeng.pinduoduo.timeline.extension.friends.TimelineFriend;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.TreeSet;
import java.util.concurrent.ConcurrentHashMap;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class d {
    private static final ConcurrentHashMap<String, d> D = new ConcurrentHashMap<>();
    private boolean A;
    private int B;
    private final SparseArray<HashSet<Integer>> C;
    private o p;
    private o q;
    private com.xunmeng.pinduoduo.social.common.search.a r;
    private HashMap<String, List<Long>> s;
    private HashMap<String, List<Long>> t;
    private HashMap<Character, List<Long>> u;
    private HashMap<String, List<Long>> v;
    private HashSet<Integer> w;
    private List<FriendInfo> x;
    private final HashSet<String> y;
    private List<FriendInfo> z;

    /* compiled from: Pdd */
    /* loaded from: classes5.dex */
    private static class a {

        /* renamed from: a  reason: collision with root package name */
        public static final d f22103a = new d();
    }

    private void J(List<List<Long>> list, String str) {
        boolean z;
        List list2 = (List) com.xunmeng.pinduoduo.aop_defensor.l.y(list, 0);
        if (Y(list2)) {
            return;
        }
        ArrayList arrayList = new ArrayList(list2);
        for (int i = 1; i < com.xunmeng.pinduoduo.aop_defensor.l.u(list); i++) {
            List list3 = (List) com.xunmeng.pinduoduo.aop_defensor.l.y(list, i);
            if (Y(list3)) {
                return;
            }
            Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(arrayList);
            while (V.hasNext()) {
                int[] W = W(p.c((Long) V.next()));
                int[] iArr = new int[3];
                Iterator V2 = com.xunmeng.pinduoduo.aop_defensor.l.V(list3);
                while (true) {
                    if (V2.hasNext()) {
                        X(p.c((Long) V2.next()), iArr);
                        if (com.xunmeng.pinduoduo.aop_defensor.l.b(iArr, 2) == com.xunmeng.pinduoduo.aop_defensor.l.b(W, 2) && com.xunmeng.pinduoduo.aop_defensor.l.b(iArr, 1) == com.xunmeng.pinduoduo.aop_defensor.l.b(W, 1) && com.xunmeng.pinduoduo.aop_defensor.l.b(iArr, 0) == com.xunmeng.pinduoduo.aop_defensor.l.b(W, 0) + i) {
                            z = true;
                            break;
                        }
                    } else {
                        z = false;
                        break;
                    }
                }
                if (!z) {
                    V.remove();
                }
            }
        }
        S(arrayList, str, true);
    }

    public synchronized void c() {
        this.z.clear();
        this.x.clear();
        com.xunmeng.pinduoduo.social.common.search.a.a(new com.xunmeng.pinduoduo.arch.foundation.a.a(this) { // from class: com.xunmeng.pinduoduo.social.common.search.f
            private final d b;

            @Override // com.xunmeng.pinduoduo.arch.foundation.a.a
            public void a(Object obj) {
                this.b.n((Integer) obj);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.b = this;
            }
        });
        this.A = false;
        D.values().remove(this);
    }

    public synchronized int d() {
        return com.xunmeng.pinduoduo.aop_defensor.l.u(this.z);
    }

    public final synchronized void e(int i, List<FriendInfo> list, List<FriendInfo> list2, List<FriendInfo> list3) {
        ArrayList arrayList = new ArrayList();
        if (list3 != null) {
            arrayList.addAll(list3);
        }
        if (list != null) {
            arrayList.addAll(list);
        }
        CollectionUtils.removeDuplicate(arrayList);
        if (list2 != null) {
            Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(list2);
            while (V.hasNext()) {
                FriendInfo friendInfo = (FriendInfo) V.next();
                if (arrayList.contains(friendInfo)) {
                    int indexOf = arrayList.indexOf(friendInfo);
                    if (indexOf >= 0 && indexOf < com.xunmeng.pinduoduo.aop_defensor.l.v(arrayList)) {
                        ((FriendInfo) com.xunmeng.pinduoduo.aop_defensor.l.z(arrayList, indexOf)).setStickTop(friendInfo.isStickTop());
                    }
                } else {
                    arrayList.add(friendInfo);
                }
            }
        }
        f(arrayList, i);
    }

    public synchronized void f(List<FriendInfo> list, final int i) {
        this.z.clear();
        this.z.addAll(list);
        E();
        final int i2 = 0;
        Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(this.z);
        while (V.hasNext()) {
            final FriendInfo friendInfo = (FriendInfo) V.next();
            com.xunmeng.pinduoduo.social.common.search.a.a(new com.xunmeng.pinduoduo.arch.foundation.a.a(this, friendInfo, i, i2) { // from class: com.xunmeng.pinduoduo.social.common.search.g
                private final d b;
                private final FriendInfo c;
                private final int d;
                private final int e;

                @Override // com.xunmeng.pinduoduo.arch.foundation.a.a
                public void a(Object obj) {
                    this.b.m(this.c, this.d, this.e, (Integer) obj);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.b = this;
                    this.c = friendInfo;
                    this.d = i;
                    this.e = i2;
                }
            });
            i2 += 4;
        }
        this.A = true;
    }

    private void E() {
        this.p = new o();
        this.q = new o();
        if (this.r == null) {
            this.r = new com.xunmeng.pinduoduo.social.common.search.a();
        }
        this.y.clear();
        this.s.clear();
        this.t.clear();
        this.u.clear();
        this.v.clear();
    }

    private void F(List<TimelineFriend.PinyinEntity> list, int i, int i2) {
        if (list != null && !list.isEmpty()) {
            Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(list);
            int i3 = 0;
            while (V.hasNext()) {
                TimelineFriend.PinyinEntity pinyinEntity = (TimelineFriend.PinyinEntity) V.next();
                List<String> pinyin = pinyinEntity.getPinyin();
                if (pinyinEntity.isChinese()) {
                    for (int i4 = 0; i4 < com.xunmeng.pinduoduo.aop_defensor.l.u(pinyin); i4++) {
                        String str = (String) com.xunmeng.pinduoduo.aop_defensor.l.y(pinyin, i4);
                        if (!TextUtils.isEmpty(str)) {
                            List list2 = (List) com.xunmeng.pinduoduo.aop_defensor.l.L(this.s, str);
                            if (!this.y.contains(str)) {
                                this.y.add(str);
                                this.p.a(str);
                            }
                            if (list2 == null) {
                                list2 = new ArrayList();
                            }
                            list2.add(Long.valueOf(V(i, i2, i3)));
                            List list3 = (List) com.xunmeng.pinduoduo.aop_defensor.l.L(this.u, Character.valueOf(str.charAt(0)));
                            if (list3 == null) {
                                list3 = new ArrayList();
                            }
                            list3.add(Long.valueOf(V(i, i2 + 1, i3)));
                            com.xunmeng.pinduoduo.aop_defensor.l.K(this.s, str, list2);
                            com.xunmeng.pinduoduo.aop_defensor.l.K(this.u, Character.valueOf(str.charAt(0)), list3);
                        }
                    }
                } else {
                    String str2 = (String) com.xunmeng.pinduoduo.aop_defensor.l.y(pinyin, 0);
                    if (TextUtils.isEmpty(str2)) {
                        PLog.logW(com.pushsdk.a.d, "\u0005\u00074ZY", "0");
                        return;
                    }
                    String lowerCase = str2.toLowerCase();
                    this.q.a(lowerCase);
                    List list4 = (List) com.xunmeng.pinduoduo.aop_defensor.l.L(this.v, lowerCase);
                    if (list4 == null) {
                        list4 = new ArrayList();
                    }
                    list4.add(Long.valueOf(V(i, i2 + 2, i3)));
                    com.xunmeng.pinduoduo.aop_defensor.l.K(this.v, lowerCase, list4);
                    Iterator<String> it = U(lowerCase).iterator();
                    while (it.hasNext()) {
                        String next = it.next();
                        List list5 = (List) com.xunmeng.pinduoduo.aop_defensor.l.L(this.t, next);
                        if (list5 == null) {
                            list5 = new ArrayList();
                        }
                        list5.add(Long.valueOf(V(i, i2 + 3, i3)));
                        com.xunmeng.pinduoduo.aop_defensor.l.K(this.t, next, list5);
                    }
                }
                i3++;
            }
        }
    }

    private void G(String str) {
        ArrayList arrayList = new ArrayList();
        String str2 = com.pushsdk.a.d;
        for (int i = 0; i < com.xunmeng.pinduoduo.aop_defensor.l.m(str); i++) {
            char charAt = str.charAt(i);
            if (bv.g(charAt)) {
                if (!TextUtils.isEmpty(str2)) {
                    List<Long> list = (List) com.xunmeng.pinduoduo.aop_defensor.l.L(this.v, str2);
                    if (Y(list)) {
                        return;
                    }
                    arrayList.add(list);
                    str2 = com.pushsdk.a.d;
                }
                String a2 = bv.a(String.valueOf(charAt));
                if (!TextUtils.equals(a2, "#") && !TextUtils.isEmpty(a2)) {
                    List list2 = (List) com.xunmeng.pinduoduo.aop_defensor.l.L(this.u, Character.valueOf(a2.toLowerCase().charAt(0)));
                    if (Y(list2)) {
                        return;
                    }
                    ArrayList arrayList2 = new ArrayList(list2);
                    H(String.valueOf(charAt), arrayList2);
                    if (Y(arrayList2)) {
                        return;
                    }
                    arrayList.add(arrayList2);
                } else {
                    return;
                }
            } else {
                str2 = str2 + charAt;
            }
        }
        if (!TextUtils.isEmpty(str2)) {
            List<Long> I = I(str2);
            if (Y(I)) {
                return;
            }
            arrayList.add(I);
        }
        J(arrayList, str);
    }

    private List<Long> I(String str) {
        List<String> d = this.q.d(str);
        ArrayList arrayList = new ArrayList();
        Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(d);
        while (V.hasNext()) {
            List list = (List) com.xunmeng.pinduoduo.aop_defensor.l.L(this.v, (String) V.next());
            if (!Y(list)) {
                arrayList.addAll(list);
            }
        }
        return arrayList;
    }

    private void K(String str) {
        S((List) com.xunmeng.pinduoduo.aop_defensor.l.L(this.v, str), str, false);
    }

    private void L(String str) {
        List<String> d = this.q.d(str);
        List<Long> arrayList = new ArrayList<>();
        Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(d);
        while (V.hasNext()) {
            List list = (List) com.xunmeng.pinduoduo.aop_defensor.l.L(this.v, (String) V.next());
            if (!Y(list)) {
                arrayList.addAll(list);
            }
        }
        S(arrayList, str, false);
    }

    private void M(String str) {
        if (this.p.b(str)) {
            Q(null, str);
        }
    }

    private void N(String str) {
        ArrayList arrayList = new ArrayList();
        this.p.e(str, arrayList, null, true);
        Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(arrayList);
        while (V.hasNext()) {
            PLog.logI("SearchMatchUtils2", "pinyin split list:" + ((o.a) V.next()).toString(), "0");
        }
        Iterator V2 = com.xunmeng.pinduoduo.aop_defensor.l.V(arrayList);
        while (V2.hasNext()) {
            o.a aVar = (o.a) V2.next();
            for (int i = 0; i < com.xunmeng.pinduoduo.aop_defensor.l.u(aVar.b); i++) {
                Q(aVar.f22104a, (String) com.xunmeng.pinduoduo.aop_defensor.l.y(aVar.b, i));
            }
        }
    }

    private void O(String str) {
        List list = (List) com.xunmeng.pinduoduo.aop_defensor.l.L(this.u, Character.valueOf(str.charAt(0)));
        if (Y(list)) {
            return;
        }
        PLog.logI("SearchMatchUtils2", "firstLetterMap index 0, size:" + com.xunmeng.pinduoduo.aop_defensor.l.u(list), "0");
        ArrayList arrayList = new ArrayList(list);
        for (int i = 1; i < com.xunmeng.pinduoduo.aop_defensor.l.m(str); i++) {
            List list2 = (List) com.xunmeng.pinduoduo.aop_defensor.l.L(this.u, Character.valueOf(str.charAt(i)));
            if (Y(list2)) {
                return;
            }
            HashSet hashSet = new HashSet(list2);
            Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(arrayList);
            while (V.hasNext()) {
                if (!hashSet.contains(Long.valueOf(p.c((Long) V.next()) + i))) {
                    V.remove();
                }
            }
        }
        R(arrayList, com.xunmeng.pinduoduo.aop_defensor.l.m(str));
    }

    private void P(String str) {
        S((List) com.xunmeng.pinduoduo.aop_defensor.l.L(this.t, str), str, false);
    }

    private void Q(List<String> list, String str) {
        ArrayList arrayList = new ArrayList();
        if (!Y(list)) {
            arrayList.addAll(list);
        }
        if (!TextUtils.isEmpty(str)) {
            arrayList.add(str);
        }
        if (arrayList.isEmpty()) {
            return;
        }
        List list2 = (List) com.xunmeng.pinduoduo.aop_defensor.l.L(this.s, (String) com.xunmeng.pinduoduo.aop_defensor.l.y(arrayList, 0));
        if (Y(list2)) {
            return;
        }
        ArrayList arrayList2 = new ArrayList(list2);
        for (int i = 1; i < com.xunmeng.pinduoduo.aop_defensor.l.u(arrayList); i++) {
            List list3 = (List) com.xunmeng.pinduoduo.aop_defensor.l.L(this.s, com.xunmeng.pinduoduo.aop_defensor.l.y(arrayList, i));
            if (Y(list3)) {
                return;
            }
            HashSet hashSet = new HashSet(list3);
            Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(arrayList2);
            while (V.hasNext()) {
                if (!hashSet.contains(Long.valueOf(p.c((Long) V.next()) + i))) {
                    V.remove();
                }
            }
        }
        R(arrayList2, com.xunmeng.pinduoduo.aop_defensor.l.u(arrayList));
    }

    private TreeSet<String> U(String str) {
        TreeSet<String> treeSet = new TreeSet<>();
        int i = 0;
        while (i < com.xunmeng.pinduoduo.aop_defensor.l.m(str)) {
            int i2 = i + 1;
            for (int i3 = i2; i3 <= com.xunmeng.pinduoduo.aop_defensor.l.m(str); i3++) {
                treeSet.add(com.xunmeng.pinduoduo.aop_defensor.i.b(str, i, i3));
            }
            i = i2;
        }
        return treeSet;
    }

    private static long V(int i, int i2, int i3) {
        return ((i & 255) << 24) | ((i2 & 65535) << 8) | (i3 & 255);
    }

    private static int[] W(long j) {
        return new int[]{(int) (255 & j), (((int) (j >> 8)) & 65535) / 4, ((int) (j >> 24)) & 255};
    }

    private static void X(long j, int[] iArr) {
        int i = (int) (255 & j);
        int i2 = ((int) (j >> 8)) & 65535;
        int i3 = ((int) (j >> 24)) & 255;
        if (iArr != null && iArr.length >= 3) {
            iArr[0] = i;
            iArr[1] = i2 / 4;
            iArr[2] = i3;
        }
    }

    private static <E> boolean Y(List<E> list) {
        if (list != null && !list.isEmpty()) {
            return false;
        }
        return true;
    }

    public static d b(String str) {
        if (str == null) {
            str = com.pushsdk.a.d;
        }
        ConcurrentHashMap<String, d> concurrentHashMap = D;
        d dVar = (d) com.xunmeng.pinduoduo.aop_defensor.l.g(concurrentHashMap, str);
        if (dVar == null) {
            synchronized (d.class) {
                dVar = (d) com.xunmeng.pinduoduo.aop_defensor.l.g(concurrentHashMap, str);
                if (dVar == null) {
                    dVar = new d();
                    com.xunmeng.pinduoduo.aop_defensor.l.J(concurrentHashMap, str, dVar);
                }
            }
        }
        return dVar;
    }

    public synchronized List<FriendInfo> g(String str) {
        String lowerCase = str.toLowerCase();
        this.w.clear();
        this.x.clear();
        if (!this.A) {
            return this.x;
        }
        com.xunmeng.pinduoduo.social.common.search.a.a(new com.xunmeng.pinduoduo.arch.foundation.a.a(this) { // from class: com.xunmeng.pinduoduo.social.common.search.h
            private final d b;

            @Override // com.xunmeng.pinduoduo.arch.foundation.a.a
            public void a(Object obj) {
                this.b.l((Integer) obj);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.b = this;
            }
        });
        if (bv.f(lowerCase)) {
            G(lowerCase);
        } else {
            long elapsedRealtime = SystemClock.elapsedRealtime();
            K(lowerCase);
            long elapsedRealtime2 = SystemClock.elapsedRealtime();
            L(lowerCase);
            long elapsedRealtime3 = SystemClock.elapsedRealtime();
            M(lowerCase);
            long elapsedRealtime4 = SystemClock.elapsedRealtime();
            N(lowerCase);
            long elapsedRealtime5 = SystemClock.elapsedRealtime();
            O(lowerCase);
            long elapsedRealtime6 = SystemClock.elapsedRealtime();
            P(lowerCase);
            long elapsedRealtime7 = SystemClock.elapsedRealtime();
            PLog.logI("SearchMatchUtils2", "keyword: " + lowerCase + ";handlePriority1: " + (elapsedRealtime2 - elapsedRealtime) + ";handlePriority2: " + (elapsedRealtime3 - elapsedRealtime2) + ";handlePriority3: " + (elapsedRealtime4 - elapsedRealtime3) + ";handlePriority4: " + (elapsedRealtime5 - elapsedRealtime4) + ";handlePriority5: " + (elapsedRealtime6 - elapsedRealtime5) + ";handlePriority6: " + (elapsedRealtime7 - elapsedRealtime6), "0");
        }
        com.xunmeng.pinduoduo.social.common.search.a.a(new com.xunmeng.pinduoduo.arch.foundation.a.a(this) { // from class: com.xunmeng.pinduoduo.social.common.search.i
            private final d b;

            @Override // com.xunmeng.pinduoduo.arch.foundation.a.a
            public void a(Object obj) {
                this.b.j((Integer) obj);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.b = this;
            }
        });
        Iterator<Integer> it = this.w.iterator();
        while (it.hasNext()) {
            final Integer next = it.next();
            this.B = 0;
            com.xunmeng.pinduoduo.social.common.search.a.a(new com.xunmeng.pinduoduo.arch.foundation.a.a(this, next) { // from class: com.xunmeng.pinduoduo.social.common.search.j
                private final d b;
                private final Integer c;

                @Override // com.xunmeng.pinduoduo.arch.foundation.a.a
                public void a(Object obj) {
                    this.b.h(this.c, (Integer) obj);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.b = this;
                    this.c = next;
                }
            });
            FriendInfo friendInfo = (FriendInfo) com.xunmeng.pinduoduo.aop_defensor.l.y(this.z, p.b(next));
            friendInfo.getMatchedWord().setMatchedFlag(this.B);
            this.x.add(friendInfo);
        }
        return this.x;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void h(final Integer num, final Integer num2) {
        com.xunmeng.pinduoduo.arch.foundation.b.f.c(this.C.get(p.b(num2))).f(new com.xunmeng.pinduoduo.arch.foundation.a.a(this, num, num2) { // from class: com.xunmeng.pinduoduo.social.common.search.k
            private final d b;
            private final Integer c;
            private final Integer d;

            @Override // com.xunmeng.pinduoduo.arch.foundation.a.a
            public void a(Object obj) {
                this.b.i(this.c, this.d, (HashSet) obj);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.b = this;
                this.c = num;
                this.d = num2;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void j(Integer num) {
        com.xunmeng.pinduoduo.arch.foundation.b.f.c(this.C.get(p.b(num))).f(new com.xunmeng.pinduoduo.arch.foundation.a.a(this) { // from class: com.xunmeng.pinduoduo.social.common.search.l
            private final d b;

            @Override // com.xunmeng.pinduoduo.arch.foundation.a.a
            public void a(Object obj) {
                this.b.k((HashSet) obj);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.b = this;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void k(HashSet hashSet) {
        this.w.addAll(hashSet);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void l(Integer num) {
        com.xunmeng.pinduoduo.arch.foundation.b.f.c(this.C.get(p.b(num))).f(m.b);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void m(FriendInfo friendInfo, int i, int i2, Integer num) {
        F(this.r.b(p.b(num), friendInfo).e(i), p.b(num), i2);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void n(Integer num) {
        com.xunmeng.pinduoduo.arch.foundation.b.f.c(this.C.get(p.b(num))).f(n.b);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void o(Integer num) {
        this.C.put(p.b(num), new HashSet<>());
    }

    private d() {
        this.s = new HashMap<>();
        this.t = new HashMap<>();
        this.u = new HashMap<>();
        this.v = new HashMap<>();
        this.w = new HashSet<>();
        this.x = new ArrayList();
        this.y = new HashSet<>();
        this.z = new ArrayList();
        this.C = new SparseArray<>();
        com.xunmeng.pinduoduo.social.common.search.a.a(new com.xunmeng.pinduoduo.arch.foundation.a.a(this) { // from class: com.xunmeng.pinduoduo.social.common.search.e
            private final d b;

            @Override // com.xunmeng.pinduoduo.arch.foundation.a.a
            public void a(Object obj) {
                this.b.o((Integer) obj);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.b = this;
            }
        });
    }

    private void H(String str, List<Long> list) {
        Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(list);
        while (V.hasNext()) {
            int[] W = W(p.c((Long) V.next()));
            com.xunmeng.pinduoduo.social.common.search.a.a b = this.r.b(com.xunmeng.pinduoduo.aop_defensor.l.b(W, 2), (FriendInfo) com.xunmeng.pinduoduo.aop_defensor.l.y(this.z, com.xunmeng.pinduoduo.aop_defensor.l.b(W, 1)));
            if (!TextUtils.equals(T(b.c(), b.d(), 1, com.xunmeng.pinduoduo.aop_defensor.l.b(W, 0)), str)) {
                V.remove();
            }
        }
    }

    private void R(List<Long> list, int i) {
        if (Y(list)) {
            return;
        }
        PLog.logI("SearchMatchUtils2", "save2SetLen:" + com.xunmeng.pinduoduo.aop_defensor.l.u(list), "0");
        int[] iArr = new int[3];
        Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(list);
        while (V.hasNext()) {
            X(p.c((Long) V.next()), iArr);
            FriendInfo friendInfo = (FriendInfo) com.xunmeng.pinduoduo.aop_defensor.l.y(this.z, com.xunmeng.pinduoduo.aop_defensor.l.b(iArr, 1));
            HashSet<Integer> hashSet = this.C.get(com.xunmeng.pinduoduo.aop_defensor.l.b(iArr, 2));
            if (hashSet != null && !hashSet.contains(Integer.valueOf(com.xunmeng.pinduoduo.aop_defensor.l.b(iArr, 1)))) {
                hashSet.add(Integer.valueOf(com.xunmeng.pinduoduo.aop_defensor.l.b(iArr, 1)));
                com.xunmeng.pinduoduo.social.common.search.a.a b = this.r.b(com.xunmeng.pinduoduo.aop_defensor.l.b(iArr, 2), friendInfo);
                b.f(T(b.c(), b.d(), i, com.xunmeng.pinduoduo.aop_defensor.l.b(iArr, 0)));
            }
        }
    }

    private void S(List<Long> list, String str, boolean z) {
        if (Y(list)) {
            return;
        }
        PLog.logI("SearchMatchUtils2", "save2SetKeyword:" + com.xunmeng.pinduoduo.aop_defensor.l.u(list), "0");
        int[] iArr = new int[3];
        Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(list);
        while (V.hasNext()) {
            X(p.c((Long) V.next()), iArr);
            FriendInfo friendInfo = (FriendInfo) com.xunmeng.pinduoduo.aop_defensor.l.y(this.z, com.xunmeng.pinduoduo.aop_defensor.l.b(iArr, 1));
            HashSet<Integer> hashSet = this.C.get(com.xunmeng.pinduoduo.aop_defensor.l.b(iArr, 2));
            if (hashSet != null && !hashSet.contains(Integer.valueOf(com.xunmeng.pinduoduo.aop_defensor.l.b(iArr, 1)))) {
                com.xunmeng.pinduoduo.social.common.search.a.a b = this.r.b(com.xunmeng.pinduoduo.aop_defensor.l.b(iArr, 2), friendInfo);
                if (b.c() != null && (!z || b.c().toLowerCase().contains(str))) {
                    b.f(str);
                    hashSet.add(Integer.valueOf(com.xunmeng.pinduoduo.aop_defensor.l.b(iArr, 1)));
                }
            }
        }
    }

    private String T(String str, List<TimelineFriend.PinyinEntity> list, int i, int i2) {
        if (TextUtils.isEmpty(str) || Y(list)) {
            return null;
        }
        Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(list);
        int i3 = 0;
        while (V.hasNext()) {
            TimelineFriend.PinyinEntity pinyinEntity = (TimelineFriend.PinyinEntity) V.next();
            i2--;
            if (i2 < 0) {
                break;
            } else if (pinyinEntity.isChinese()) {
                i3++;
            } else {
                i3 += com.xunmeng.pinduoduo.aop_defensor.l.m((String) com.xunmeng.pinduoduo.aop_defensor.l.y(pinyinEntity.getPinyin(), 0));
            }
        }
        int i4 = i + i3;
        if (i4 > com.xunmeng.pinduoduo.aop_defensor.l.m(str)) {
            return null;
        }
        return com.xunmeng.pinduoduo.aop_defensor.i.b(str, i3, i4);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void i(Integer num, Integer num2, HashSet hashSet) {
        if (hashSet.contains(num)) {
            this.B |= 1 << p.b(num2);
        }
    }

    public static d a() {
        return a.f22103a;
    }
}
