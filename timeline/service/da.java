package com.xunmeng.pinduoduo.timeline.service;

import android.content.Context;
import com.google.gson.JsonObject;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.core.config.Configuration;
import com.xunmeng.pinduoduo.basekit.message.Message0;
import com.xunmeng.pinduoduo.basekit.message.MessageReceiver;
import com.xunmeng.pinduoduo.basekit.util.TimeStamp;
import com.xunmeng.pinduoduo.putils.NewBaseApplication;
import com.xunmeng.pinduoduo.social.common.entity.HistoryEntranceInfo;
import com.xunmeng.pinduoduo.social.common.entity.User;
import com.xunmeng.pinduoduo.social.common.ugc.UgcOutBean;
import com.xunmeng.pinduoduo.timeline.entity.InteractionBadgeTrackable;
import com.xunmeng.pinduoduo.timeline.entity.MomentListData;
import com.xunmeng.pinduoduo.timeline.entity.MomentResp;
import com.xunmeng.pinduoduo.timeline.entity.MomentsListResponse;
import com.xunmeng.pinduoduo.timeline.work.room.WorkSpec;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class da implements MessageReceiver {

    /* renamed from: a  reason: collision with root package name */
    public static com.android.efix.a f24826a;
    private static Boolean af;
    private static final boolean ag = com.xunmeng.pinduoduo.timeline.b.ap.aM();
    private List<com.xunmeng.pinduoduo.timeline.new_moments.d.ai> ah;
    private List<com.xunmeng.pinduoduo.timeline.new_moments.d.ag> ai;
    @Deprecated
    private final Map<String, List<com.xunmeng.pinduoduo.timeline.new_moments.d.ai>> aj;
    @Deprecated
    private List<User> ak;
    private List<UgcOutBean> al;
    private List<WorkSpec> am;
    private List<com.xunmeng.pinduoduo.social.common.comment.u> an;
    public boolean b;
    public int c;
    public int d;
    public int e;
    public String f;
    public long g;
    public MomentListData h;
    @Deprecated
    public MomentsListResponse i;
    @Deprecated
    public String j;
    @Deprecated
    public long k;
    @Deprecated
    public String l;
    @Deprecated
    public int m;
    @Deprecated
    public JsonObject n;
    @Deprecated
    public boolean o;
    @Deprecated
    public JsonObject p;
    @Deprecated
    public HistoryEntranceInfo q;
    @Deprecated
    public boolean r;
    public int s;
    @Deprecated
    public boolean t;
    public InteractionBadgeTrackable u;
    public boolean v;
    public boolean w;
    public boolean x;
    public boolean y;

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: Pdd */
    /* loaded from: classes6.dex */
    public static class a {

        /* renamed from: a  reason: collision with root package name */
        public static final da f24827a = new da();
    }

    public static boolean A() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f24826a, true, 17715);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        if (af == null) {
            af = Boolean.valueOf(com.xunmeng.pinduoduo.timeline.b.ap.aX());
        }
        return com.xunmeng.pinduoduo.aop_defensor.p.g(af);
    }

    private String ao(boolean z) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{new Byte(z ? (byte) 1 : (byte) 0)}, this, f24826a, false, 17726);
        if (c.f1422a) {
            return (String) c.b;
        }
        String g = com.aimi.android.common.auth.b.g();
        String str = "com.xunmeng.pinduoduo.moments.new.cache." + g;
        if (z) {
            str = "com.xunmeng.pinduoduo.moments.new.cache.19." + g;
        }
        PLog.logI("Timeline.MomentsCacheManager", "getMomentsCacheKey: userUid = " + g + ", cacheKey = " + str, "0");
        return str;
    }

    public List<String> B() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, f24826a, false, 17716);
        if (c.f1422a) {
            return (List) c.b;
        }
        ArrayList arrayList = new ArrayList(1);
        arrayList.add("moments_badge_update_like_and_comment");
        return arrayList;
    }

    public void C(String str, List<com.xunmeng.pinduoduo.timeline.new_moments.d.ai> list) {
        Map<String, List<com.xunmeng.pinduoduo.timeline.new_moments.d.ai>> map;
        if (!com.android.efix.d.c(new Object[]{str, list}, this, f24826a, false, 17718).f1422a && (map = this.aj) != null) {
            com.xunmeng.pinduoduo.aop_defensor.l.I(map, str, list);
        }
    }

    public List<com.xunmeng.pinduoduo.timeline.new_moments.d.ai> D(String str) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{str}, this, f24826a, false, 17719);
        if (c.f1422a) {
            return (List) c.b;
        }
        Map<String, List<com.xunmeng.pinduoduo.timeline.new_moments.d.ai>> map = this.aj;
        if (map != null) {
            return (List) com.xunmeng.pinduoduo.aop_defensor.l.h(map, str);
        }
        return null;
    }

    @Deprecated
    public String E() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, f24826a, false, 17721);
        if (c.f1422a) {
            return (String) c.b;
        }
        PLog.logI(com.pushsdk.a.d, "\u0005\u00075p6\u0005\u0007%s\u0005\u0007%s\u0005\u0007%s\u0005\u0007%s", "0", Integer.valueOf(this.c), Integer.valueOf(this.d), Long.valueOf(this.g), com.aimi.android.common.auth.b.N());
        return (this.c + this.d + this.g) + com.aimi.android.common.auth.b.N();
    }

    public boolean F() {
        int i;
        boolean z;
        boolean z2;
        boolean z3;
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, f24826a, false, 17722);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        if (A()) {
            int b = com.xunmeng.pinduoduo.aop_defensor.p.b((Integer) com.xunmeng.pinduoduo.arch.foundation.b.f.c(this.h).h(db.f24828a).h(dc.f24829a).j(1));
            if (ag && (b == 2 || b == 3)) {
                PLog.logI("Timeline.MomentsCacheManager", "isCacheLegal is false, timelineType = " + b, "0");
                return false;
            }
        } else if (ag && ((i = this.m) == 2 || i == 3)) {
            PLog.logI("Timeline.MomentsCacheManager", "isCacheLegal is false, lastTimelineType = " + this.m, "0");
            return false;
        }
        boolean G = G();
        if (ap() == 2) {
            z = true;
        } else {
            z = false;
        }
        int i2 = -1;
        if (A()) {
            List<com.xunmeng.pinduoduo.timeline.new_moments.d.ai> P = P();
            if (P != null) {
                i2 = com.xunmeng.pinduoduo.aop_defensor.l.u(P);
            }
        } else {
            Map<String, List<com.xunmeng.pinduoduo.timeline.new_moments.d.ai>> map = this.aj;
            if (map != null) {
                List list = (List) com.xunmeng.pinduoduo.aop_defensor.l.h(map, E());
                if (list != null) {
                    i2 = com.xunmeng.pinduoduo.aop_defensor.l.u(list);
                }
            } else {
                i2 = 0;
            }
        }
        if (i2 > 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (Math.abs(this.c) > 0) {
            z3 = true;
        } else {
            z3 = false;
        }
        PLog.logI(com.pushsdk.a.d, "\u0005\u00075p9\u0005\u0007%s\u0005\u0007%s\u0005\u0007%s\u0005\u0007%s\u0005\u0007%s", "0", Boolean.valueOf(G), Boolean.valueOf(z), Boolean.valueOf(z2), Integer.valueOf(i2), Integer.valueOf(this.c));
        return z2 && G && z && z3;
    }

    public boolean G() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, f24826a, false, 17723);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        boolean z = (com.xunmeng.pinduoduo.aop_defensor.p.c(TimeStamp.getRealLocalTime()) - this.g) / 1000 < com.xunmeng.pinduoduo.basekit.commonutil.b.f(Configuration.getInstance().getConfiguration("timeline.moment_cache_time_limit", "180"), 180L);
        PLog.logI("Timeline.MomentsCacheManager", "isInLimitTime = " + z, "0");
        return z;
    }

    public boolean H() {
        boolean z = false;
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, f24826a, false, 17724);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        long c2 = com.xunmeng.pinduoduo.aop_defensor.p.c(TimeStamp.getRealLocalTime());
        int aw = com.xunmeng.pinduoduo.timeline.b.ap.aw();
        int av = com.xunmeng.pinduoduo.timeline.b.ap.av();
        long j = (c2 - this.g) / 1000;
        if (j > av && j < aw) {
            z = true;
        }
        PLog.logI("Timeline.MomentsCacheManager", "isMatchInterval = " + z, "0");
        return z;
    }

    public void I() {
        if (com.android.efix.d.c(new Object[0], this, f24826a, false, 17725).f1422a) {
            return;
        }
        J();
        String ao = ao(false);
        String ao2 = ao(true);
        Context context = NewBaseApplication.getContext();
        if (context != null) {
            com.xunmeng.pinduoduo.amui.cache.a.a(context).d(3).l(ao);
            com.xunmeng.pinduoduo.amui.cache.a.a(context).d(3).l(ao2);
        }
    }

    public void J() {
        if (com.android.efix.d.c(new Object[0], this, f24826a, false, 17727).f1422a) {
            return;
        }
        Map<String, List<com.xunmeng.pinduoduo.timeline.new_moments.d.ai>> map = this.aj;
        if (map != null) {
            map.clear();
        }
        this.s = 0;
        this.j = com.pushsdk.a.d;
        this.k = 0L;
        this.l = com.pushsdk.a.d;
        this.m = 1;
        this.n = null;
        this.o = false;
        this.p = null;
        this.q = null;
        this.r = false;
        List<com.xunmeng.pinduoduo.timeline.new_moments.d.ai> list = this.ah;
        if (list != null) {
            list.clear();
        }
        List<com.xunmeng.pinduoduo.timeline.new_moments.d.ag> list2 = this.ai;
        if (list2 != null) {
            list2.clear();
        }
        this.h = null;
        this.i = null;
        List<User> list3 = this.ak;
        if (list3 != null) {
            list3.clear();
        }
        this.t = false;
        List<UgcOutBean> list4 = this.al;
        if (list4 != null) {
            list4.clear();
        }
        PLog.logI(com.pushsdk.a.d, "\u0005\u00075pF", "0");
    }

    public List<User> K() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, f24826a, false, 17728);
        if (c.f1422a) {
            return (List) c.b;
        }
        if (this.ak == null) {
            this.ak = new ArrayList(0);
        }
        return this.ak;
    }

    public void M() {
        this.u = null;
    }

    public List<com.xunmeng.pinduoduo.timeline.new_moments.d.ag> N() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, f24826a, false, 17729);
        if (c.f1422a) {
            return (List) c.b;
        }
        if (this.ai == null) {
            this.ai = new ArrayList(0);
        }
        return this.ai;
    }

    public List<UgcOutBean> R() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, f24826a, false, 17730);
        if (c.f1422a) {
            return (List) c.b;
        }
        if (this.al == null) {
            this.al = new ArrayList(0);
        }
        return this.al;
    }

    public void S(List<UgcOutBean> list) {
        if (com.android.efix.d.c(new Object[]{list}, this, f24826a, false, 17731).f1422a) {
            return;
        }
        if (this.al == null) {
            this.al = new ArrayList(0);
        }
        this.al.clear();
        if (list != null) {
            this.al.addAll(list);
        }
    }

    public List<WorkSpec> T() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, f24826a, false, 17732);
        if (c.f1422a) {
            return (List) c.b;
        }
        if (this.am == null) {
            this.am = new ArrayList(0);
        }
        return this.am;
    }

    public void U(List<WorkSpec> list) {
        if (com.android.efix.d.c(new Object[]{list}, this, f24826a, false, 17733).f1422a) {
            return;
        }
        if (this.am == null) {
            this.am = new ArrayList(0);
        }
        this.am.clear();
        if (list != null) {
            this.am.addAll(list);
        }
    }

    public void V(WorkSpec workSpec) {
        List<WorkSpec> list;
        if (!com.android.efix.d.c(new Object[]{workSpec}, this, f24826a, false, 17734).f1422a && workSpec != null && (list = this.am) != null) {
            list.add(workSpec);
        }
    }

    public void W(WorkSpec workSpec) {
        List<WorkSpec> list;
        if (!com.android.efix.d.c(new Object[]{workSpec}, this, f24826a, false, 17735).f1422a && workSpec != null && (list = this.am) != null) {
            list.remove(workSpec);
        }
    }

    public List<com.xunmeng.pinduoduo.social.common.comment.u> X() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, f24826a, false, 17736);
        if (c.f1422a) {
            return (List) c.b;
        }
        if (this.an == null) {
            this.an = new ArrayList(0);
        }
        return this.an;
    }

    public void Y(List<com.xunmeng.pinduoduo.social.common.comment.u> list) {
        if (com.android.efix.d.c(new Object[]{list}, this, f24826a, false, 17737).f1422a) {
            return;
        }
        if (this.an == null) {
            this.an = new ArrayList(0);
        }
        this.an.clear();
        if (list != null) {
            this.an.addAll(list);
        }
    }

    public void Z(com.xunmeng.pinduoduo.social.common.comment.u uVar) {
        List<com.xunmeng.pinduoduo.social.common.comment.u> list;
        if (!com.android.efix.d.c(new Object[]{uVar}, this, f24826a, false, 17738).f1422a && uVar != null && (list = this.an) != null) {
            list.add(uVar);
        }
    }

    public void aa(com.xunmeng.pinduoduo.social.common.comment.u uVar) {
        List<com.xunmeng.pinduoduo.social.common.comment.u> list;
        if (!com.android.efix.d.c(new Object[]{uVar}, this, f24826a, false, 17739).f1422a && uVar != null && (list = this.an) != null) {
            list.remove(uVar);
        }
    }

    public void ab(boolean z) {
        if (com.android.efix.d.c(new Object[]{new Byte(z ? (byte) 1 : (byte) 0)}, this, f24826a, false, 17740).f1422a) {
            return;
        }
        ac(z, false);
    }

    public void ac(boolean z, boolean z2) {
        if (com.android.efix.d.c(new Object[]{new Byte(z ? (byte) 1 : (byte) 0), new Byte(z2 ? (byte) 1 : (byte) 0)}, this, f24826a, false, 17741).f1422a) {
            return;
        }
        this.v = z;
        if (z2) {
            com.xunmeng.pinduoduo.social.common.util.y.r(z);
        }
    }

    public void ad(boolean z) {
        if (com.android.efix.d.c(new Object[]{new Byte(z ? (byte) 1 : (byte) 0)}, this, f24826a, false, 17742).f1422a) {
            return;
        }
        ae(z, false);
    }

    public void ae(boolean z, boolean z2) {
        if (com.android.efix.d.c(new Object[]{new Byte(z ? (byte) 1 : (byte) 0), new Byte(z2 ? (byte) 1 : (byte) 0)}, this, f24826a, false, 17743).f1422a) {
            return;
        }
        this.w = z;
        if (z2) {
            com.xunmeng.pinduoduo.social.common.util.y.t(z);
        }
    }

    @Override // com.xunmeng.pinduoduo.basekit.message.MessageReceiver
    public void onReceive(Message0 message0) {
        List<com.xunmeng.pinduoduo.timeline.new_moments.d.ai> D;
        if (!com.android.efix.d.c(new Object[]{message0}, this, f24826a, false, 17717).f1422a && com.xunmeng.pinduoduo.aop_defensor.l.R("moments_badge_update_like_and_comment", message0.name)) {
            MomentResp momentResp = (MomentResp) message0.payload.opt("timeline");
            if (momentResp == null) {
                PLog.logI(com.pushsdk.a.d, "\u0005\u00075oH", "0");
                return;
            }
            if (A()) {
                D = P();
            } else {
                D = D(E());
            }
            if (!com.xunmeng.pinduoduo.social.common.util.a.c(D) && dk.a(null, D, momentResp.getList())) {
                PLog.logI(com.pushsdk.a.d, "\u0005\u00075p5", "0");
            }
        }
    }

    public String toString() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, f24826a, false, 17744);
        if (c.f1422a) {
            return (String) c.b;
        }
        return "MomentsCacheManager{isForceScrollTopAndRefresh=" + this.b + ", top=" + this.c + ", position=" + this.d + ", positionUniTag=" + this.f + ", timestamp=" + this.g + ", lastScid='" + this.j + "', lastTimestamp=" + this.k + ", lastCursor=" + this.l + ", lastTimelineType=" + this.m + ", lastRecCursor=" + this.n + ", lastIsRequestHot=" + this.o + ", lastHistoryCursor=" + this.p + ", hasMorePage=" + this.r + ", timelineState=" + this.s + '}';
    }

    private da() {
        this.aj = new HashMap();
        this.s = 0;
        this.al = new ArrayList(0);
        this.am = new ArrayList(0);
        this.an = new ArrayList(0);
        ab(com.xunmeng.pinduoduo.social.common.util.y.q());
        ad(com.xunmeng.pinduoduo.social.common.util.y.s());
    }

    public void L(List<User> list) {
        this.ak = list;
    }

    public void O(List<com.xunmeng.pinduoduo.timeline.new_moments.d.ag> list) {
        this.ai = list;
    }

    public void Q(List<com.xunmeng.pinduoduo.timeline.new_moments.d.ai> list) {
        this.ah = list;
    }

    private int ap() {
        return this.s;
    }

    public static final da z() {
        return a.f24827a;
    }

    public List<com.xunmeng.pinduoduo.timeline.new_moments.d.ai> P() {
        return this.ah;
    }
}
