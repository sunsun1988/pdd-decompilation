package com.xunmeng.pinduoduo.timeline.b;

import android.content.Context;
import android.os.SystemClock;
import android.support.v4.app.Fragment;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.pinduoduo.app_dynamic_view.entity.DynamicViewEntity;
import com.xunmeng.pinduoduo.base.activity.BaseActivity;
import com.xunmeng.pinduoduo.social.common.entity.Moment;
import com.xunmeng.pinduoduo.timeline.entity.LegoTemplateData;
import com.xunmeng.pinduoduo.timeline.entity.MomentModuleData;
import com.xunmeng.pinduoduo.timeline.helper.mi.MIModule;
import com.xunmeng.pinduoduo.timeline.internal.BaseSocialFragment;
import com.xunmeng.pinduoduo.timeline.new_moments.d.ci;
import com.xunmeng.pinduoduo.timeline.new_moments.d.cj;
import com.xunmeng.pinduoduo.timeline.new_moments.d.ck;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class be {

    /* renamed from: a  reason: collision with root package name */
    public static com.android.efix.a f22967a;
    private static final boolean h = ap.P();

    public static List<com.xunmeng.pinduoduo.timeline.new_moments.d.ag> b(Context context, List<MomentModuleData> list) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{context, list}, null, f22967a, true, 23423);
        if (c.f1422a) {
            return (List) c.b;
        }
        return c(context, list, false);
    }

    public static List<com.xunmeng.pinduoduo.timeline.new_moments.d.ag> c(Context context, List<MomentModuleData> list, boolean z) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{context, list, new Byte(z ? (byte) 1 : (byte) 0)}, null, f22967a, true, 23428);
        if (c.f1422a) {
            return (List) c.b;
        }
        if (list != null && !list.isEmpty()) {
            if (!h) {
                if (!(context instanceof BaseActivity)) {
                    return null;
                }
                Fragment currentFragment = ((BaseActivity) context).currentFragment();
                if ((currentFragment instanceof BaseSocialFragment) && !((BaseSocialFragment) currentFragment).i()) {
                    return null;
                }
            }
            long elapsedRealtime = SystemClock.elapsedRealtime();
            ArrayList arrayList = new ArrayList(0);
            Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(list);
            while (V.hasNext()) {
                MomentModuleData momentModuleData = (MomentModuleData) V.next();
                if (momentModuleData != null) {
                    long elapsedRealtime2 = SystemClock.elapsedRealtime();
                    com.xunmeng.pinduoduo.timeline.new_moments.d.ag d = d(momentModuleData, arrayList);
                    d.L(momentModuleData);
                    d.b();
                    arrayList.add(d);
                    PLog.logI(com.pushsdk.a.d, "\u0005\u000759R\u0005\u0007%s\u0005\u0007%s", "0", Integer.valueOf(momentModuleData.getType()), Long.valueOf(SystemClock.elapsedRealtime() - elapsedRealtime2));
                }
            }
            if (z) {
                com.xunmeng.pinduoduo.timeline.helper.mi.a.a(arrayList);
            }
            if (z && ap.Q()) {
                e(arrayList);
            }
            PLog.logI(com.pushsdk.a.d, "\u0005\u00075as\u0005\u0007%s", "0", Long.valueOf(SystemClock.elapsedRealtime() - elapsedRealtime));
            return arrayList;
        }
        PLog.logI(com.pushsdk.a.d, "\u0005\u000759I", "0");
        return null;
    }

    public static com.xunmeng.pinduoduo.timeline.new_moments.d.ag d(MomentModuleData momentModuleData, List<com.xunmeng.pinduoduo.timeline.new_moments.d.ag> list) {
        com.xunmeng.pinduoduo.timeline.new_moments.d.v<?> mIBaseSectionModel;
        boolean z = false;
        boolean z2 = true;
        com.android.efix.e c = com.android.efix.d.c(new Object[]{momentModuleData, list}, null, f22967a, true, 23432);
        if (c.f1422a) {
            return (com.xunmeng.pinduoduo.timeline.new_moments.d.ag) c.b;
        }
        int type = momentModuleData.getType();
        if (MIModule.isMIModule(type) && (mIBaseSectionModel = MIModule.getMIBaseSectionModel(type)) != null) {
            return mIBaseSectionModel;
        }
        switch (type) {
            case 14:
                if (ap.z()) {
                    Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(list);
                    while (V.hasNext()) {
                        if (!(((com.xunmeng.pinduoduo.timeline.new_moments.d.ag) V.next()) instanceof com.xunmeng.pinduoduo.timeline.new_moments.d.ac)) {
                            z2 = false;
                        }
                    }
                    z = z2;
                }
                return new com.xunmeng.pinduoduo.timeline.new_moments.d.r(z);
            case 25:
                return new com.xunmeng.pinduoduo.timeline.new_moments.d.n();
            case 28:
                return new com.xunmeng.pinduoduo.timeline.new_moments.d.l();
            case 34:
                return new ci();
            case 44:
                return new com.xunmeng.pinduoduo.timeline.new_moments.d.k();
            case 49:
                return new com.xunmeng.pinduoduo.timeline.new_moments.d.p();
            case 51:
            case 70:
                return new com.xunmeng.pinduoduo.timeline.new_moments.d.o();
            case 65:
                return new com.xunmeng.pinduoduo.timeline.new_moments.d.q();
            case 69:
                return new cj();
            case 73:
                return new ck();
            case 79:
                return new com.xunmeng.pinduoduo.timeline.new_moments.d.m();
            case 100:
                return new com.xunmeng.pinduoduo.timeline.new_moments.d.aa();
            case 670:
                return new com.xunmeng.pinduoduo.timeline.new_moments.d.af();
            case 100001:
                return new com.xunmeng.pinduoduo.timeline.new_moments.d.ad();
            case 100005:
                return new com.xunmeng.pinduoduo.timeline.new_moments.d.ae();
            default:
                if (!(momentModuleData.getObject() instanceof LegoTemplateData) && !(momentModuleData.getObject() instanceof DynamicViewEntity)) {
                    return new com.xunmeng.pinduoduo.timeline.new_moments.d.ac();
                }
                return new com.xunmeng.pinduoduo.timeline.new_moments.d.a(type);
        }
    }

    public static com.xunmeng.pinduoduo.timeline.new_moments.d.ai f(Context context, Moment moment) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{context, moment}, null, f22967a, true, 23435);
        if (c.f1422a) {
            return (com.xunmeng.pinduoduo.timeline.new_moments.d.ai) c.b;
        }
        if (moment == null) {
            return null;
        }
        if (!h) {
            if (!(context instanceof BaseActivity)) {
                return null;
            }
            if (com.xunmeng.pinduoduo.social.common.util.ci.T()) {
                if (!com.xunmeng.pinduoduo.util.x.a(context)) {
                    return null;
                }
            } else {
                Fragment currentFragment = ((BaseActivity) context).currentFragment();
                if (!(currentFragment instanceof BaseSocialFragment) || !((BaseSocialFragment) currentFragment).i()) {
                    return null;
                }
            }
        }
        long elapsedRealtime = SystemClock.elapsedRealtime();
        com.xunmeng.pinduoduo.timeline.new_moments.d.ai aiVar = new com.xunmeng.pinduoduo.timeline.new_moments.d.ai();
        aiVar.r(moment);
        aiVar.b();
        PLog.logI(com.pushsdk.a.d, "\u0005\u00075bv\u0005\u0007%s\u0005\u0007%s\u0005\u0007%s", "0", Integer.valueOf(moment.getType()), Integer.valueOf(moment.getStorageType()), Long.valueOf(SystemClock.elapsedRealtime() - elapsedRealtime));
        return aiVar;
    }

    public static List<com.xunmeng.pinduoduo.timeline.new_moments.d.ai> g(Context context, List<Moment> list) {
        com.xunmeng.pinduoduo.timeline.new_moments.d.ai f;
        com.android.efix.e c = com.android.efix.d.c(new Object[]{context, list}, null, f22967a, true, 23436);
        if (c.f1422a) {
            return (List) c.b;
        }
        if (list != null && !list.isEmpty()) {
            if (!h) {
                if (!(context instanceof BaseActivity)) {
                    return null;
                }
                if (com.xunmeng.pinduoduo.social.common.util.ci.T()) {
                    if (!com.xunmeng.pinduoduo.util.x.a(context)) {
                        return null;
                    }
                } else {
                    Fragment currentFragment = ((BaseActivity) context).currentFragment();
                    if (!(currentFragment instanceof BaseSocialFragment) || !((BaseSocialFragment) currentFragment).i()) {
                        return null;
                    }
                }
            }
            long elapsedRealtime = SystemClock.elapsedRealtime();
            ArrayList arrayList = new ArrayList(0);
            Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(list);
            while (V.hasNext()) {
                Moment moment = (Moment) V.next();
                if (moment != null && (f = f(context, moment)) != null) {
                    arrayList.add(f);
                }
            }
            PLog.logI(com.pushsdk.a.d, "\u0005\u00075bT\u0005\u0007%s", "0", Long.valueOf(SystemClock.elapsedRealtime() - elapsedRealtime));
            return arrayList;
        }
        PLog.logI(com.pushsdk.a.d, "\u0005\u00075bw", "0");
        return null;
    }

    public static void e(List<com.xunmeng.pinduoduo.timeline.new_moments.d.ag> list) {
        MomentModuleData momentModuleData;
        MomentModuleData momentModuleData2;
        int position;
        if (com.android.efix.d.c(new Object[]{list}, null, f22967a, true, 23433).f1422a) {
            return;
        }
        if (!ap.D()) {
            PLog.logI(com.pushsdk.a.d, "\u0005\u00075ay", "0");
            return;
        }
        ArrayList arrayList = new ArrayList(0);
        ArrayList arrayList2 = new ArrayList(0);
        ArrayList arrayList3 = new ArrayList(0);
        for (int i = 0; i < com.xunmeng.pinduoduo.aop_defensor.l.u(list); i++) {
            com.xunmeng.pinduoduo.timeline.new_moments.d.ag agVar = (com.xunmeng.pinduoduo.timeline.new_moments.d.ag) com.xunmeng.pinduoduo.aop_defensor.l.y(list, i);
            if (!(agVar instanceof com.xunmeng.pinduoduo.timeline.new_moments.d.ab)) {
                MomentModuleData momentModuleData3 = agVar.K;
                int b = com.xunmeng.pinduoduo.aop_defensor.p.b((Integer) com.xunmeng.pinduoduo.arch.foundation.b.f.c(momentModuleData3).h(bf.f22968a).j(-1));
                int b2 = com.xunmeng.pinduoduo.aop_defensor.p.b((Integer) com.xunmeng.pinduoduo.arch.foundation.b.f.c(momentModuleData3).h(bg.f22969a).j(0));
                int b3 = com.xunmeng.pinduoduo.aop_defensor.p.b((Integer) com.xunmeng.pinduoduo.arch.foundation.b.f.c(momentModuleData3).h(bh.f22970a).j(-1));
                boolean g = com.xunmeng.pinduoduo.aop_defensor.p.g((Boolean) com.xunmeng.pinduoduo.arch.foundation.b.f.c(momentModuleData3).h(bi.f22971a).j(false));
                PLog.logI(com.pushsdk.a.d, "\u0005\u00075aV\u0005\u0007%s\u0005\u0007%s\u0005\u0007%s", "0", Integer.valueOf(b), Integer.valueOf(b3), Boolean.valueOf(g));
                if (-1 != b3 && !g) {
                    arrayList.add(agVar);
                    arrayList2.add(Integer.valueOf(b3));
                    arrayList3.add(Integer.valueOf(b2));
                }
            }
        }
        for (int i2 = 0; i2 < com.xunmeng.pinduoduo.aop_defensor.l.u(arrayList); i2++) {
            com.xunmeng.pinduoduo.timeline.new_moments.d.ag agVar2 = (com.xunmeng.pinduoduo.timeline.new_moments.d.ag) com.xunmeng.pinduoduo.aop_defensor.l.y(arrayList, i2);
            if (agVar2 != null && (momentModuleData = agVar2.K) != null) {
                int b4 = com.xunmeng.pinduoduo.aop_defensor.p.b((Integer) com.xunmeng.pinduoduo.aop_defensor.l.y(arrayList2, i2));
                int b5 = com.xunmeng.pinduoduo.aop_defensor.p.b((Integer) com.xunmeng.pinduoduo.aop_defensor.l.y(arrayList3, i2));
                PLog.logI(com.pushsdk.a.d, "\u0005\u00075b1\u0005\u0007%s\u0005\u0007%s", "0", Integer.valueOf(b4), Integer.valueOf(b5));
                if (b4 >= 0 && b5 >= 0) {
                    int max = Math.max(0, (b5 - b4) - 1);
                    int i3 = -1;
                    for (int i4 = 0; i4 < com.xunmeng.pinduoduo.aop_defensor.l.u(list); i4++) {
                        com.xunmeng.pinduoduo.timeline.new_moments.d.ag agVar3 = (com.xunmeng.pinduoduo.timeline.new_moments.d.ag) com.xunmeng.pinduoduo.aop_defensor.l.y(list, i4);
                        if (agVar3 != null && (momentModuleData2 = agVar3.K) != null && (position = momentModuleData2.getPosition()) >= max) {
                            if (-1 == i3) {
                                i3 = i4;
                            }
                            momentModuleData2.setPosition(position + 1);
                        }
                    }
                    PLog.logI(com.pushsdk.a.d, "\u0005\u00075bp\u0005\u0007%s\u0005\u0007%s", "0", Integer.valueOf(max), Integer.valueOf(i3));
                    if (-1 != i3) {
                        momentModuleData.setPreLoadCellInserted(true);
                        com.xunmeng.pinduoduo.timeline.new_moments.d.ab abVar = new com.xunmeng.pinduoduo.timeline.new_moments.d.ab();
                        MomentModuleData momentModuleData4 = new MomentModuleData();
                        momentModuleData4.setPosition(max);
                        momentModuleData4.setParasiticPos(max);
                        momentModuleData4.setType(100003);
                        momentModuleData4.setParasiticType(momentModuleData.getType());
                        momentModuleData4.setData(momentModuleData.getData());
                        momentModuleData4.setObject(momentModuleData.getObject());
                        momentModuleData4.setPreLoadPos(momentModuleData.getPreLoadPos());
                        momentModuleData4.setInvalid(momentModuleData.isInvalid());
                        momentModuleData4.setPreLoadCellInserted(momentModuleData.isPreLoadCellInserted());
                        momentModuleData4.setPreLoadRequested(momentModuleData.isPreLoadRequested());
                        abVar.L(momentModuleData4);
                        abVar.b();
                        com.xunmeng.pinduoduo.aop_defensor.l.C(list, i3, abVar);
                    }
                }
            }
        }
    }
}
