package com.xunmeng.pinduoduo.timeline.helper.mi;

import android.text.TextUtils;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.pinduoduo.amui.a.b;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.social.common.entity.User;
import com.xunmeng.pinduoduo.timeline.entity.MIBaseData;
import com.xunmeng.pinduoduo.timeline.entity.MomentModuleData;
import com.xunmeng.pinduoduo.timeline.new_moments.d.ag;
import com.xunmeng.pinduoduo.timeline.new_moments.d.ai;
import com.xunmeng.pinduoduo.timeline.new_moments.d.v;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class a {
    public static void a(final List<ag> list) {
        b.C0342b.a(new com.xunmeng.pinduoduo.amui.a.c(list) { // from class: com.xunmeng.pinduoduo.timeline.helper.mi.b
            private final List b;

            @Override // com.xunmeng.pinduoduo.amui.a.c
            public void a() {
                a.m(this.b);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.b = list;
            }
        }).c("MICommonHelpermodifyModulesPosition");
    }

    public static void d(final int i, final MomentModuleData momentModuleData, final List<ai> list, final List<com.xunmeng.pinduoduo.social.new_moments.b.a> list2) {
        b.C0342b.a(new com.xunmeng.pinduoduo.amui.a.c(momentModuleData, i, list, list2) { // from class: com.xunmeng.pinduoduo.timeline.helper.mi.d
            private final MomentModuleData b;
            private final int c;
            private final List d;
            private final List e;

            @Override // com.xunmeng.pinduoduo.amui.a.c
            public void a() {
                a.k(this.b, this.c, this.d, this.e);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.b = momentModuleData;
                this.c = i;
                this.d = list;
                this.e = list2;
            }
        }).c("MICommonHelperinsertMIMoments");
    }

    public static void e(final List<ai> list, final List<ai> list2, final List<ag> list3) {
        b.C0342b.a(new com.xunmeng.pinduoduo.amui.a.c(list, list3, list2) { // from class: com.xunmeng.pinduoduo.timeline.helper.mi.e
            private final List b;
            private final List c;
            private final List d;

            @Override // com.xunmeng.pinduoduo.amui.a.c
            public void a() {
                a.j(this.b, this.c, this.d);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.b = list;
                this.c = list3;
                this.d = list2;
            }
        }).c("MICommonHelperpatchReversedMoments");
    }

    public static void f(final String str, final List<ai> list, final List<ag> list2) {
        b.C0342b.a(new com.xunmeng.pinduoduo.amui.a.c(str, list2, list) { // from class: com.xunmeng.pinduoduo.timeline.helper.mi.f
            private final String b;
            private final List c;
            private final List d;

            @Override // com.xunmeng.pinduoduo.amui.a.c
            public void a() {
                a.i(this.b, this.c, this.d);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.b = str;
                this.c = list2;
                this.d = list;
            }
        }).c("MICommonHelperdeleteMIMoment");
    }

    public static void g(final String str, final List<ai> list, final List<ag> list2) {
        b.C0342b.a(new com.xunmeng.pinduoduo.amui.a.c(str, list2, list) { // from class: com.xunmeng.pinduoduo.timeline.helper.mi.g
            private final String b;
            private final List c;
            private final List d;

            @Override // com.xunmeng.pinduoduo.amui.a.c
            public void a() {
                a.h(this.b, this.c, this.d);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.b = str;
                this.c = list2;
                this.d = list;
            }
        }).c("MICommonHelperdeleteMIMoments");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: Type inference failed for: r3v0, types: [com.xunmeng.pinduoduo.timeline.entity.MIBaseData] */
    public static final /* synthetic */ void h(String str, List list, List list2) {
        ?? C;
        PLog.logI("MICommonHelper", "deleteMIMoments scid = " + str, "0");
        Iterator V = l.V(n(list));
        while (V.hasNext()) {
            v<?> vVar = (v) V.next();
            com.xunmeng.pinduoduo.timeline.helper.mi.a.b bVar = vVar.q;
            if (bVar != null && (C = vVar.C()) != 0) {
                bVar.d(q(str, C.getMomentSectionModels()) * (-1), vVar, list2, list);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: Type inference failed for: r3v0, types: [com.xunmeng.pinduoduo.timeline.entity.MIBaseData] */
    public static final /* synthetic */ void i(String str, List list, List list2) {
        ?? C;
        PLog.logI("MICommonHelper", "deleteMIMoment broadcastSn = " + str, "0");
        Iterator V = l.V(n(list));
        while (V.hasNext()) {
            v<?> vVar = (v) V.next();
            com.xunmeng.pinduoduo.timeline.helper.mi.a.b bVar = vVar.q;
            if (bVar != null && (C = vVar.C()) != 0) {
                bVar.d(p(str, C.getMomentSectionModels()) * (-1), vVar, list2, list);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ void j(List list, List list2, List list3) {
        PLog.logI("MICommonHelper", "patchReversedMoments patchMomentSectionModels = " + l.u(list), "0");
        Iterator V = l.V(n(list2));
        while (V.hasNext()) {
            v<?> vVar = (v) V.next();
            com.xunmeng.pinduoduo.timeline.helper.mi.a.b bVar = vVar.q;
            if (bVar != null && vVar.C() != null) {
                bVar.c(list, vVar, list3, list2);
            }
        }
    }

    private static List<v<?>> n(List<ag> list) {
        ArrayList arrayList = new ArrayList(0);
        Iterator V = l.V(list);
        while (V.hasNext()) {
            ag agVar = (ag) V.next();
            if (agVar instanceof v) {
                arrayList.add((v) agVar);
            }
        }
        return arrayList;
    }

    public static boolean b(int i, final MIBaseData mIBaseData, final List<ai> list, final List<ag> list2) {
        final v<?> o = o(i, list2);
        if (o != null && o.q != null) {
            final com.xunmeng.pinduoduo.timeline.helper.mi.a.b bVar = o.q;
            b.C0342b.a(new com.xunmeng.pinduoduo.amui.a.c(bVar, mIBaseData, o, list, list2) { // from class: com.xunmeng.pinduoduo.timeline.helper.mi.c
                private final com.xunmeng.pinduoduo.timeline.helper.mi.a.a b;
                private final MIBaseData c;
                private final v d;
                private final List e;
                private final List f;

                @Override // com.xunmeng.pinduoduo.amui.a.c
                public void a() {
                    this.b.b(this.c, this.d, this.e, this.f);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.b = bVar;
                    this.c = mIBaseData;
                    this.d = o;
                    this.e = list;
                    this.f = list2;
                }
            }).c("MICommonHelpermodifyModulesPosition");
            return true;
        }
        return false;
    }

    public static void c(List<ai> list, List<ag> list2) {
        if (com.xunmeng.pinduoduo.social.common.util.a.c(list)) {
            return;
        }
        Iterator V = l.V(n(list2));
        while (V.hasNext()) {
            MIBaseData C = ((v) V.next()).C();
            if (C != null && !com.xunmeng.pinduoduo.social.common.util.a.c(C.getMomentSectionModels())) {
                com.xunmeng.pinduoduo.social.common.util.a.d(C.getMomentSectionModels(), list);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ void k(MomentModuleData momentModuleData, int i, List list, List list2) {
        if (MIModule.isMIModule(momentModuleData.getType()) && (momentModuleData.getObject() instanceof MIBaseData)) {
            int position = momentModuleData.getPosition();
            List<ai> momentSectionModels = ((MIBaseData) momentModuleData.getObject()).getMomentSectionModels();
            int sourceType = MIModule.getSourceType(momentModuleData.getType());
            com.xunmeng.pinduoduo.timeline.b.e.e(momentSectionModels, sourceType, true);
            PLog.logD("MICommonHelper", "insertMIMoments index = " + i + ", modulePosition = " + position + ", sourceType = " + sourceType, "0");
            if (!list.containsAll(momentSectionModels)) {
                int i2 = position - i;
                PLog.logD("MICommonHelper", "insertMIMoments position = " + i2 + ", insertMomentSectionModels = " + l.u(momentSectionModels) + ", momentSectionModels = " + l.u(list), "0");
                if (i2 >= 0 && i2 <= l.u(list)) {
                    list.addAll(i2, momentSectionModels);
                    list2.addAll(position + 1, momentSectionModels);
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ void m(List list) {
        Iterator V = l.V(n(list));
        while (V.hasNext()) {
            v<?> vVar = (v) V.next();
            com.xunmeng.pinduoduo.timeline.helper.mi.a.b bVar = vVar.q;
            if (bVar != null) {
                bVar.a(vVar, list);
            }
        }
    }

    private static v<?> o(int i, List<ag> list) {
        Iterator V = l.V(list);
        while (V.hasNext()) {
            ag agVar = (ag) V.next();
            if (agVar.i() == i && (agVar instanceof v)) {
                return (v) agVar;
            }
        }
        return null;
    }

    private static int p(String str, List<ai> list) {
        boolean z;
        if (TextUtils.isEmpty(str)) {
            return 0;
        }
        Iterator V = l.V(list);
        while (V.hasNext()) {
            ai aiVar = (ai) V.next();
            if (aiVar != null && aiVar.u != null) {
                if (!TextUtils.isEmpty(str) && TextUtils.equals(str, aiVar.u.getBroadcastSn())) {
                    z = true;
                } else {
                    z = false;
                }
                if (z) {
                    V.remove();
                    return 1;
                }
            }
        }
        return 0;
    }

    private static int q(String str, List<ai> list) {
        User user;
        Iterator V = l.V(list);
        int i = 0;
        while (V.hasNext()) {
            ai aiVar = (ai) V.next();
            if (aiVar != null && (user = (User) com.xunmeng.pinduoduo.arch.foundation.b.f.c(aiVar.u).h(h.f23399a).j(null)) != null && TextUtils.equals(str, user.getScid())) {
                V.remove();
                i++;
            }
        }
        return i;
    }
}
