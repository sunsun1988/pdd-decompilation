package com.xunmeng.pinduoduo.timeline.badge;

import android.text.TextUtils;
import android.util.Pair;
import com.aimi.android.common.cmt.CMTCallback;
import com.bumptech.glide.load.engine.DiskCacheStrategy;
import com.google.devtools.build.android.desugar.runtime.ThrowableExtension;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.core.config.Configuration;
import com.xunmeng.pdd_av_foundation.pdd_live_push.remoteVideoRecord.CommandConfig;
import com.xunmeng.pdd_av_foundation.pddvideocapturekitapi.base.monitor.Consts;
import com.xunmeng.pinduoduo.adapter_sdk.message.BotMessageConstants;
import com.xunmeng.pinduoduo.aop_defensor.p;
import com.xunmeng.pinduoduo.app_badge.a;
import com.xunmeng.pinduoduo.base.fragment.BaseFragment;
import com.xunmeng.pinduoduo.basekit.common.NewAppConfig;
import com.xunmeng.pinduoduo.basekit.message.Message0;
import com.xunmeng.pinduoduo.basekit.message.MessageCenter;
import com.xunmeng.pinduoduo.basekit.message.MessageReceiver;
import com.xunmeng.pinduoduo.basekit.util.JSONFormatUtils;
import com.xunmeng.pinduoduo.basekit.util.TimeStamp;
import com.xunmeng.pinduoduo.glide.GlideUtils;
import com.xunmeng.pinduoduo.home.api.IHome;
import com.xunmeng.pinduoduo.home.api.IHomePageBasic;
import com.xunmeng.pinduoduo.putils.NewBaseApplication;
import com.xunmeng.pinduoduo.social.common.SocialConsts;
import com.xunmeng.pinduoduo.social.common.badge.NoticeEntity;
import com.xunmeng.pinduoduo.social.common.util.y;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;
import com.xunmeng.pinduoduo.timeline.b.ap;
import com.xunmeng.pinduoduo.timeline.b.aw;
import com.xunmeng.pinduoduo.timeline.extension.badge.entity.Entrance;
import com.xunmeng.pinduoduo.timeline.extension.badge.entity.EntranceExtraElements;
import com.xunmeng.pinduoduo.timeline.extension.badge.entity.EntranceTab;
import com.xunmeng.pinduoduo.timeline.extension.badge.entity.PxqPrePicBrief;
import com.xunmeng.pinduoduo.timeline.extension.interfaces.ModuleServiceCallback;
import com.xunmeng.pinduoduo.timeline.service.TimelineInternalService;
import com.xunmeng.pinduoduo.timeline.service.TimelineInternalServiceImpl;
import com.xunmeng.pinduoduo.timeline.service.da;
import com.xunmeng.pinduoduo.timeline.service.dg;
import com.xunmeng.pinduoduo.timeline.service.di;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class a implements com.xunmeng.core.config.d, MessageReceiver, IHome.a, IHome.b {
    private static volatile a M;
    public static com.android.efix.a c;
    private Boolean L;
    private final TimelineInternalService N;
    private SceneConfig O;
    private long Q;
    public JSONObject d;
    public NoticeEntity e;
    public JSONObject f;
    public int h;
    public int k;
    public boolean l;
    public int g = -1;
    public long i = 0;
    public int j = 0;
    private int P = -1;
    private final boolean R = ap.aq();

    private SceneConfig S() {
        com.android.efix.e c2 = com.android.efix.d.c(new Object[0], this, c, false, 15906);
        if (c2.f1422a) {
            return (SceneConfig) c2.b;
        }
        String configuration = Configuration.getInstance().getConfiguration("timeline.badge_request_interval_time", "{\"update_scid_interval_time\": 86400000}");
        SceneConfig sceneConfig = (SceneConfig) JSONFormatUtils.fromJson(configuration, SceneConfig.class);
        if (sceneConfig == null) {
            sceneConfig = new SceneConfig();
        }
        PLog.logI(com.pushsdk.a.d, "\u0005\u00075aJ\u0005\u0007%s\u0005\u0007%s", "0", configuration, sceneConfig);
        return sceneConfig;
    }

    private void T(Message0 message0) {
        if (com.android.efix.d.c(new Object[]{message0}, this, c, false, 15908).f1422a) {
            return;
        }
        if (message0.payload.optBoolean("app_state")) {
            long c2 = p.c(TimeStamp.getRealLocalTime());
            long j = this.Q;
            long j2 = c2 - j;
            if (j > 0) {
                if (j2 > SocialConsts.c) {
                    PLog.logI(com.pushsdk.a.d, "\u0005\u00075ce", "0");
                    V("foregroundChange");
                }
                if (j2 > SocialConsts.b) {
                    r();
                    return;
                }
                return;
            }
            return;
        }
        this.Q = p.c(TimeStamp.getRealLocalTime());
    }

    private void U() {
        if (com.android.efix.d.c(new Object[0], this, c, false, 15910).f1422a) {
            return;
        }
        da.z().ac(true, true);
        da.z().ae(true, true);
    }

    private void V(String str) {
        if (com.android.efix.d.c(new Object[]{str}, this, c, false, 15911).f1422a) {
            return;
        }
        W(str, 0L);
    }

    private void W(String str, final long j) {
        if (com.android.efix.d.c(new Object[]{str, new Long(j)}, this, c, false, 15912).f1422a) {
            return;
        }
        PLog.logI(com.pushsdk.a.d, "\u0005\u00075cL\u0005\u0007%s\u0005\u0007%s", "0", str, Long.valueOf(j));
        if (j > 0) {
            ThreadPool.getInstance().uiTaskDelay(ThreadBiz.PXQ, "MomentBadgeManager#updateMyInfo", new Runnable(this, j) { // from class: com.xunmeng.pinduoduo.timeline.badge.h

                /* renamed from: a  reason: collision with root package name */
                private final a f22998a;
                private final long b;

                @Override // java.lang.Runnable
                public void run() {
                    this.f22998a.J(this.b);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f22998a = this;
                    this.b = j;
                }
            }, j);
        } else {
            J(j);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: X */
    public void J(final long j) {
        if (com.android.efix.d.c(new Object[]{new Long(j)}, this, c, false, 15913).f1422a) {
            return;
        }
        com.xunmeng.pinduoduo.timeline.service.a.a().b(new CMTCallback<JSONObject>() { // from class: com.xunmeng.pinduoduo.timeline.badge.a.1

            /* renamed from: a  reason: collision with root package name */
            public static com.android.efix.a f22991a;

            @Override // com.xunmeng.pinduoduo.basekit.http.callback.CommonCallback
            /* renamed from: d */
            public void onResponseSuccess(int i, JSONObject jSONObject) {
                if (com.android.efix.d.c(new Object[]{new Integer(i), jSONObject}, this, f22991a, false, 15898).f1422a) {
                    return;
                }
                MessageCenter.getInstance().send(new Message0("PDD_MOMENT_MY_INFO_CHANGE"));
                PLog.logI(com.pushsdk.a.d, "\u0005\u000759y\u0005\u0007%s", "0", Long.valueOf(j));
                if (j > 0) {
                    a.this.t();
                }
            }
        });
    }

    private void Y(JSONObject jSONObject) {
        final int i;
        int i2 = 0;
        if (com.android.efix.d.c(new Object[]{jSONObject}, this, c, false, 15914).f1422a) {
            return;
        }
        final int optInt = jSONObject.optInt(Consts.PAGE_SOURCE);
        final int optInt2 = jSONObject.optInt("push_type");
        if (com.xunmeng.pinduoduo.app_status.c.a()) {
            i = 1;
        } else {
            i = 3;
        }
        PLog.logI(com.pushsdk.a.d, "\u0005\u00075do\u0005\u0007%s\u0005\u0007%s\u0005\u0007%s", "0", Integer.valueOf(optInt), Integer.valueOf(optInt2), Integer.valueOf(i));
        switch (optInt) {
            case 1:
                ah(7, optInt2, optInt);
                return;
            case 2:
                aj(9, optInt2, optInt, i, true);
                return;
            case 3:
                if (com.xunmeng.pinduoduo.app_status.c.a()) {
                    ah(7, optInt2, optInt);
                    return;
                }
                return;
            case 4:
            case 5:
                if (5 == optInt) {
                    i2 = CommandConfig.VIDEO_DUMP;
                }
                if (i2 > 0) {
                    ThreadPool.getInstance().uiTaskDelay(ThreadBiz.PXQ, "MomentBadgeManager#getEntranceMark", new Runnable(this, optInt2, optInt, i) { // from class: com.xunmeng.pinduoduo.timeline.badge.i

                        /* renamed from: a  reason: collision with root package name */
                        private final a f22999a;
                        private final int b;
                        private final int c;
                        private final int d;

                        @Override // java.lang.Runnable
                        public void run() {
                            this.f22999a.I(this.b, this.c, this.d);
                        }

                        /* JADX INFO: Access modifiers changed from: package-private */
                        {
                            this.f22999a = this;
                            this.b = optInt2;
                            this.c = optInt;
                            this.d = i;
                        }
                    }, i2);
                    return;
                } else {
                    aj(9, optInt2, optInt, i, true);
                    return;
                }
            case 6:
                ThreadPool.getInstance().uiTaskDelay(ThreadBiz.PXQ, "MomentBadgeManager#getEntranceHomePageQuit", new Runnable(this, optInt2, optInt, i) { // from class: com.xunmeng.pinduoduo.timeline.badge.j

                    /* renamed from: a  reason: collision with root package name */
                    private final a f23000a;
                    private final int b;
                    private final int c;
                    private final int d;

                    @Override // java.lang.Runnable
                    public void run() {
                        this.f23000a.H(this.b, this.c, this.d);
                    }

                    /* JADX INFO: Access modifiers changed from: package-private */
                    {
                        this.f23000a = this;
                        this.b = optInt2;
                        this.c = optInt;
                        this.d = i;
                    }
                }, com.xunmeng.pinduoduo.social.common.e.a.b.t());
                return;
            default:
                return;
        }
    }

    private void Z(Message0 message0) {
        boolean z = false;
        if (com.android.efix.d.c(new Object[]{message0}, this, c, false, 15915).f1422a) {
            return;
        }
        int optInt = message0.payload.optInt("type");
        if (optInt != 0 && optInt != 1) {
            return;
        }
        if (optInt == 0) {
            z = true;
        }
        PLog.logI("Timeline.MomentBadgeManager", "updateSceneConfigAfterLogin: message login_status_changed, login = " + z, "0");
        if (z) {
            com.xunmeng.pinduoduo.timeline.service.a.a().e();
            com.xunmeng.pinduoduo.timeline.extension.b.b.d();
            u(6);
            com.xunmeng.pinduoduo.social.common.star_friend.a.c().g();
            com.xunmeng.pinduoduo.social.common.star_friend.a.c().h(1);
            return;
        }
        PLog.logI(com.pushsdk.a.d, "\u0005\u00075dX", "0");
        v();
        t();
        da.z().I();
        com.xunmeng.pinduoduo.timeline.work.c.c().l();
    }

    private void aa(boolean z) {
        if (com.android.efix.d.c(new Object[]{new Byte(z ? (byte) 1 : (byte) 0)}, this, c, false, 15918).f1422a) {
            return;
        }
        t();
        if (z) {
            MessageCenter.getInstance().send(new Message0("timeline_notify_interaction_by_get_entrance"));
        }
    }

    private void ab(final boolean z) {
        if (com.android.efix.d.c(new Object[]{new Byte(z ? (byte) 1 : (byte) 0)}, this, c, false, 15920).f1422a) {
            return;
        }
        com.xunmeng.pinduoduo.social.common.h.a.a(new Runnable(this, z) { // from class: com.xunmeng.pinduoduo.timeline.badge.k

            /* renamed from: a  reason: collision with root package name */
            private final a f23001a;
            private final boolean b;

            @Override // java.lang.Runnable
            public void run() {
                this.f23001a.G(this.b);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f23001a = this;
                this.b = z;
            }
        }, "MomentBadgeManager#sendMomentBadgeChangedMessage");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: ac */
    public void G(boolean z) {
        int i;
        int i2;
        boolean z2;
        if (com.android.efix.d.c(new Object[]{new Byte(z ? (byte) 1 : (byte) 0)}, this, c, false, 15921).f1422a) {
            return;
        }
        JSONObject C = C();
        JSONObject optJSONObject = C.optJSONObject("track_map");
        if (optJSONObject != null) {
            this.g = optJSONObject.optInt("timeline_status");
        }
        String jSONObject = C.toString();
        if (NewAppConfig.debuggable()) {
            PLog.logI(com.pushsdk.a.d, "\u0005\u00075eK\u0005\u0007%s", "0", jSONObject);
        }
        di.J(jSONObject);
        this.d = C;
        final Message0 message0 = new Message0(BotMessageConstants.MOMENTS_BADGE_CHANGE);
        message0.payload = C;
        JSONObject optJSONObject2 = C.optJSONObject("entrance_tab");
        if (optJSONObject2 != null) {
            i = optJSONObject2.optInt("entrance_tab_type", 0);
        } else {
            i = 0;
        }
        if (optJSONObject2 != null) {
            i2 = optJSONObject2.optInt("count", 0);
        } else {
            i2 = 0;
        }
        ad(i, i2);
        if (z) {
            final boolean y = y.y();
            NoticeEntity noticeEntity = this.e;
            if (noticeEntity != null && noticeEntity.isTabRedPointGrey()) {
                z2 = true;
            } else {
                z2 = false;
            }
            final int i3 = i;
            final int i4 = i2;
            final boolean z3 = z2;
            ThreadPool.getInstance().computeTask(ThreadBiz.PXQ, "MomentBadgeManager#internalSendMessage", new Runnable(this, message0, i3, i4, y, z3) { // from class: com.xunmeng.pinduoduo.timeline.badge.l

                /* renamed from: a  reason: collision with root package name */
                private final a f23002a;
                private final Message0 b;
                private final int c;
                private final int d;
                private final boolean e;
                private final boolean f;

                @Override // java.lang.Runnable
                public void run() {
                    this.f23002a.F(this.b, this.c, this.d, this.e, this.f);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f23002a = this;
                    this.b = message0;
                    this.c = i3;
                    this.d = i4;
                    this.e = y;
                    this.f = z3;
                }
            });
        }
    }

    private void ad(int i, int i2) {
        boolean z;
        if (com.android.efix.d.c(new Object[]{new Integer(i), new Integer(i2)}, this, c, false, 15922).f1422a) {
            return;
        }
        PLog.logI(com.pushsdk.a.d, "\u0005\u00075fl\u0005\u0007%s\u0005\u0007%s", "0", Integer.valueOf(i), Integer.valueOf(i2));
        if (com.xunmeng.pinduoduo.timeline.extension.badge.dispatcher.a.a(i)) {
            PLog.logI(com.pushsdk.a.d, "\u0005\u00075fT", "0");
            this.P = 0;
            z = true;
        } else if (com.xunmeng.pinduoduo.timeline.extension.badge.dispatcher.a.b(i)) {
            PLog.logI(com.pushsdk.a.d, "\u0005\u00075gr\u0005\u0007%s\u0005\u0007%s", "0", Integer.valueOf(this.P), Integer.valueOf(i2));
            if (this.P != i2) {
                z = true;
            } else {
                z = false;
            }
            this.P = i2;
        } else {
            z = false;
        }
        PLog.logI(com.pushsdk.a.d, "\u0005\u00075gX\u0005\u0007%s", "0", Boolean.valueOf(z));
        if (z) {
            IHomePageBasic.b.f16339a.showHomeTopTabDot("index.html");
        }
    }

    private void ae() {
        if (com.android.efix.d.c(new Object[0], this, c, false, 15923).f1422a) {
            return;
        }
        IHomePageBasic.b.f16339a.clearHomeTopTabDot("index.html");
    }

    private void af(boolean z) {
        int i;
        EntranceTab entranceTab;
        if (com.android.efix.d.c(new Object[]{new Byte(z ? (byte) 1 : (byte) 0)}, this, c, false, 15924).f1422a) {
            return;
        }
        PLog.logI(com.pushsdk.a.d, "\u0005\u00075hA\u0005\u0007%s", "0", Boolean.valueOf(z));
        if (z) {
            ae();
            return;
        }
        JSONObject jSONObject = this.d;
        if (jSONObject != null) {
            JSONObject optJSONObject = jSONObject.optJSONObject("entrance_tab");
            if (optJSONObject != null && optJSONObject.length() > 0 && (entranceTab = (EntranceTab) JSONFormatUtils.fromJson(optJSONObject, EntranceTab.class)) != null) {
                i = entranceTab.getEntranceTabType();
            } else {
                i = 0;
            }
            PLog.logI(com.pushsdk.a.d, "\u0005\u00075i5\u0005\u0007%s", "0", Integer.valueOf(i));
            if (com.xunmeng.pinduoduo.timeline.extension.badge.dispatcher.a.a(i)) {
                PLog.logI(com.pushsdk.a.d, "\u0005\u00075iI", "0");
                ae();
            }
        }
    }

    private void ag(int i, int i2, boolean z, boolean z2) {
        boolean z3 = false;
        if (com.android.efix.d.c(new Object[]{new Integer(i), new Integer(i2), new Byte(z ? (byte) 1 : (byte) 0), new Byte(z2 ? (byte) 1 : (byte) 0)}, this, c, false, 15925).f1422a) {
            return;
        }
        PLog.logI(com.pushsdk.a.d, "\u0005\u00075jj\u0005\u0007%s\u0005\u0007%s\u0005\u0007%s", "0", Integer.valueOf(i), Integer.valueOf(i2), Boolean.valueOf(z));
        a.C0390a g = com.xunmeng.pinduoduo.app_badge.a.g("dot_timeline");
        a.C0390a g2 = com.xunmeng.pinduoduo.app_badge.a.g("badge_timeline");
        if (com.xunmeng.pinduoduo.timeline.extension.badge.dispatcher.a.a(i)) {
            if (g2 != null) {
                g2.c(0);
                PLog.logI(com.pushsdk.a.d, "\u0005\u00075jW", "0");
            }
            if (g != null) {
                boolean z4 = !z ? 1 : 0;
                PLog.logI(com.pushsdk.a.d, "\u0005\u00075kt\u0005\u0007%s\u0005\u0007%s", "0", Boolean.valueOf(z4), Boolean.valueOf(z2));
                if (!z2 && z4) {
                    z3 = true;
                }
                g.d(z3);
            }
        } else if (com.xunmeng.pinduoduo.timeline.extension.badge.dispatcher.a.b(i)) {
            if (g != null) {
                PLog.logI(com.pushsdk.a.d, "\u0005\u00075l3", "0");
                g.d(false);
            }
            if (g2 != null) {
                PLog.logI(com.pushsdk.a.d, "\u0005\u00075lD\u0005\u0007%s\u0005\u0007%s", "0", Integer.valueOf(g2.g()), Integer.valueOf(i2));
                if (z) {
                    i2 = 0;
                }
                g2.c(i2);
            }
        } else {
            if (g != null) {
                PLog.logI(com.pushsdk.a.d, "\u0005\u00075me", "0");
                g.d(false);
            }
            if (g2 != null) {
                g2.c(0);
                PLog.logI(com.pushsdk.a.d, "\u0005\u00075mQ", "0");
            }
        }
    }

    private void ai(int i, int i2, int i3, int i4) {
        if (com.android.efix.d.c(new Object[]{new Integer(i), new Integer(i2), new Integer(i3), new Integer(i4)}, this, c, false, 15928).f1422a) {
            return;
        }
        aj(i, i2, i3, i4, false);
    }

    private void aj(int i, int i2, int i3, int i4, boolean z) {
        if (com.android.efix.d.c(new Object[]{new Integer(i), new Integer(i2), new Integer(i3), new Integer(i4), new Byte(z ? (byte) 1 : (byte) 0)}, this, c, false, 15929).f1422a) {
            return;
        }
        PLog.logI(com.pushsdk.a.d, "\u0005\u00075r5\u0005\u0007%s\u0005\u0007%s\u0005\u0007%s\u0005\u0007%s\u0005\u0007%s", "0", Integer.valueOf(i), Integer.valueOf(i2), Integer.valueOf(i3), Integer.valueOf(i4), Boolean.valueOf(z));
        if (ar()) {
            PLog.logI(com.pushsdk.a.d, "\u0005\u00075rM", "0");
            ak(i, i2, i3, i4, z);
            return;
        }
        PLog.logI(com.pushsdk.a.d, "\u0005\u00075sq", "0");
        u(i);
    }

    private void ak(final int i, int i2, final int i3, int i4, final boolean z) {
        int i5;
        if (com.android.efix.d.c(new Object[]{new Integer(i), new Integer(i2), new Integer(i3), new Integer(i4), new Byte(z ? (byte) 1 : (byte) 0)}, this, c, false, 15930).f1422a) {
            return;
        }
        JSONObject jSONObject = new JSONObject();
        if (i == -1) {
            i5 = 0;
        } else {
            i5 = i;
        }
        try {
            jSONObject.put("push_type", i2);
            jSONObject.put("app_state", i4);
            jSONObject.put(BaseFragment.EXTRA_KEY_SCENE, i5);
            jSONObject.put("entered_timeline", di.g());
            jSONObject.put("timeline_not_empty", di.i());
            jSONObject.put("back_entrance_time_interval", al());
        } catch (JSONException e) {
            ThrowableExtension.printStackTrace(e);
        }
        PLog.logI(com.pushsdk.a.d, "\u0005\u00075t5\u0005\u0007%s\u0005\u0007%s", "0", jSONObject, Integer.valueOf(i3));
        TimelineInternalService timelineInternalService = this.N;
        if (timelineInternalService != null) {
            timelineInternalService.getTimelineNotice(NewBaseApplication.getContext(), jSONObject.toString(), new ModuleServiceCallback(this, i, z, i3) { // from class: com.xunmeng.pinduoduo.timeline.badge.n

                /* renamed from: a  reason: collision with root package name */
                private final a f23004a;
                private final int b;
                private final boolean c;
                private final int d;

                @Override // com.xunmeng.pinduoduo.timeline.extension.interfaces.ModuleServiceCallback
                public void onAction(Object obj) {
                    this.f23004a.D(this.b, this.c, this.d, (JSONObject) obj);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f23004a = this;
                    this.b = i;
                    this.c = z;
                    this.d = i3;
                }

                @Override // com.xunmeng.pinduoduo.timeline.extension.interfaces.ModuleServiceCallback
                public void onError(int i6, String str) {
                    com.xunmeng.pinduoduo.timeline.extension.interfaces.e.a(this, i6, str);
                }

                @Override // com.xunmeng.pinduoduo.timeline.extension.interfaces.ModuleServiceCallback
                public void onError(int i6, String str, String str2) {
                    com.xunmeng.pinduoduo.timeline.extension.interfaces.e.b(this, i6, str, str2);
                }
            });
        }
    }

    private long al() {
        com.android.efix.e c2 = com.android.efix.d.c(new Object[0], this, c, false, 15931);
        if (c2.f1422a) {
            return ((Long) c2.b).longValue();
        }
        if (da.z().x) {
            return 0L;
        }
        long j = da.z().g;
        long c3 = p.c(TimeStamp.getRealLocalTime());
        if (j == 0 || c3 < j) {
            return -1L;
        }
        return c3 - j;
    }

    private void am(int i) {
        if (com.android.efix.d.c(new Object[]{new Integer(i)}, this, c, false, 15932).f1422a) {
            return;
        }
        if (i == 1) {
            di.j(p.c(TimeStamp.getRealLocalTime()));
        } else if (i == 3) {
            di.m(p.c(TimeStamp.getRealLocalTime()));
        } else if (i == 4) {
            di.o(p.c(TimeStamp.getRealLocalTime()));
        }
    }

    private void an(EntranceExtraElements entranceExtraElements) {
        int i = 0;
        if (com.android.efix.d.c(new Object[]{entranceExtraElements}, this, c, false, 15933).f1422a || entranceExtraElements == null) {
            return;
        }
        Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(entranceExtraElements.getTimelinePicList());
        while (V.hasNext()) {
            Iterator V2 = com.xunmeng.pinduoduo.aop_defensor.l.V(((PxqPrePicBrief) V.next()).getPicUrls());
            while (V2.hasNext()) {
                String str = (String) V2.next();
                if (!TextUtils.isEmpty(str) && i < 20) {
                    com.xunmeng.pinduoduo.social.common.util.e.a(NewBaseApplication.getContext()).load(str).imageCDNParams(GlideUtils.ImageCDNParams.HALF_SCREEN).diskCacheStrategy(DiskCacheStrategy.SOURCE).build().preload();
                    i++;
                }
            }
        }
    }

    private int ao() {
        com.android.efix.e c2 = com.android.efix.d.c(new Object[0], this, c, false, 15936);
        if (c2.f1422a) {
            return ((Integer) c2.b).intValue();
        }
        int i = this.j;
        if (x() == 1) {
            int i2 = this.k;
            if (i > 0) {
                return i;
            }
            if (i2 > 0) {
                return i2;
            }
        }
        return i;
    }

    private void aq(int i) {
        if (!com.android.efix.d.c(new Object[]{new Integer(i)}, this, c, false, 15940).f1422a && i != 0 && i != -1) {
            com.xunmeng.pinduoduo.timeline.service.a.a().g(i);
        }
    }

    private boolean ar() {
        com.android.efix.e c2 = com.android.efix.d.c(new Object[0], this, c, false, 15941);
        if (c2.f1422a) {
            return ((Boolean) c2.b).booleanValue();
        }
        int x = x();
        return (-1 == x || x == 0) ? false : true;
    }

    private void av() {
        this.P = 0;
    }

    private String aw(int i) {
        if (i == 1) {
            return "SCENE_REFRESH";
        }
        if (i == 2) {
            return "SCENE_COLD_STARTUP";
        }
        if (i == 3) {
            return "SCENE_RETURN_FROM_BACKGROUND";
        }
        if (i == 4) {
            return "SCENE_PAGE_BACK";
        }
        if (i == 5) {
            return "SCENE_MOMENTS_GRAY_STATE_CHANGED";
        }
        if (i == 6) {
            return "SCENE_LOGIN_USER_INFO";
        }
        if (i == 7) {
            return "SCENE_INBOX";
        }
        if (i == 8) {
            return "SCENE_FRIEND";
        }
        if (i == 9) {
            return "SCENE_MARK";
        }
        if (i == 10) {
            return "SCENE_SWITCH_TAB";
        }
        if (i == 11) {
            return "SCENE_PXQ_PAGE_QUIT";
        }
        return "SCENE_UNKNOWN";
    }

    public static a m() {
        com.android.efix.e c2 = com.android.efix.d.c(new Object[0], null, c, true, 15899);
        if (c2.f1422a) {
            return (a) c2.b;
        }
        if (M == null) {
            synchronized (a.class) {
                if (M == null) {
                    M = new a();
                }
            }
        }
        return M;
    }

    public Boolean A() {
        com.android.efix.e c2 = com.android.efix.d.c(new Object[0], this, c, false, 15942);
        if (c2.f1422a) {
            return (Boolean) c2.b;
        }
        if (this.L == null) {
            this.L = Boolean.valueOf(com.xunmeng.pinduoduo.e.e.c("ab_timeline_enable_use_memory_timeline_state_6520", false));
        }
        PLog.logI(com.pushsdk.a.d, "\u0005\u00075xJ\u0005\u0007%s", "0", this.L);
        return this.L;
    }

    public void B() {
        if (com.android.efix.d.c(new Object[0], this, c, false, 15943).f1422a) {
            return;
        }
        W("afterTransformUserPublish", com.xunmeng.pinduoduo.social.common.e.a.b.s());
        q();
        y(2);
        aw.d();
    }

    @Override // com.xunmeng.pinduoduo.home.api.IHome.a
    public void a(int i) {
        if (com.android.efix.d.c(new Object[]{new Integer(i)}, this, c, false, 15904).f1422a) {
            return;
        }
        PLog.logI(com.pushsdk.a.d, "\u0005\u000759z\u0005\u0007%s", "0", Integer.valueOf(i));
        if (i != 2) {
            u(i);
            if (NewAppConfig.e()) {
                av();
                a.C0390a g = com.xunmeng.pinduoduo.app_badge.a.g("dot_timeline");
                a.C0390a g2 = com.xunmeng.pinduoduo.app_badge.a.g("badge_timeline");
                if (g != null) {
                    g.d(false);
                }
                if (g2 != null) {
                    g2.c(0);
                }
            }
        }
    }

    @Override // com.xunmeng.pinduoduo.home.api.IHome.b
    public void b(String str, String str2) {
        if (com.android.efix.d.c(new Object[]{str, str2}, this, c, false, 15905).f1422a) {
            return;
        }
        PLog.logI(com.pushsdk.a.d, "\u0005\u00075ab\u0005\u0007%s\u0005\u0007%s", "0", str, str2);
        if (!TextUtils.isEmpty(str2) && TextUtils.equals(str2, "index.html")) {
            int ao = ao();
            PLog.logI(com.pushsdk.a.d, "\u0005\u00075ac\u0005\u0007%s", "0", Integer.valueOf(ao));
            if (ao > 0) {
                w();
            }
            boolean y = y.y();
            PLog.logI(com.pushsdk.a.d, "\u0005\u00075aI\u0005\u0007%s", "0", Boolean.valueOf(y));
            if (y) {
                ah(10, 0, 8);
            }
        }
    }

    /* renamed from: n */
    public void K() {
        if (com.android.efix.d.c(new Object[0], this, c, false, 15900).f1422a) {
            return;
        }
        try {
            da z = da.z();
            MessageCenter.getInstance().register(z, z.B());
            MessageCenter.getInstance().register(m(), s());
            dg a2 = dg.a();
            MessageCenter.getInstance().register(a2, a2.b());
            com.xunmeng.pinduoduo.social.common.star_friend.d a3 = com.xunmeng.pinduoduo.social.common.star_friend.d.a();
            MessageCenter.getInstance().register(a3, a3.b());
        } catch (Throwable th) {
            PLog.e("Timeline.MomentBadgeManager", "registerMessage", th);
        }
    }

    public void o() {
        if (com.android.efix.d.c(new Object[0], this, c, false, 15901).f1422a) {
            return;
        }
        IHome.d.f16338a.addHomeOnStartListener(this);
        IHome.d.f16338a.addHomeSwitchTabListener(this);
    }

    @Override // com.xunmeng.core.config.d
    public void onConfigChanged(String str, String str2, String str3) {
        if (!com.android.efix.d.c(new Object[]{str, str2, str3}, this, c, false, 15903).f1422a && TextUtils.equals(str, "timeline.badge_request_interval_time")) {
            this.O = S();
        }
    }

    public void p() {
        if (com.android.efix.d.c(new Object[0], this, c, false, 15902).f1422a) {
            return;
        }
        IHome.d.f16338a.removeHomeOnStartListener(this);
        IHome.d.f16338a.removeHomeSwitchTabListener(this);
    }

    public void q() {
        if (com.android.efix.d.c(new Object[0], this, c, false, 15909).f1422a) {
            return;
        }
        U();
        da.z().J();
        da.z().c = 0;
    }

    public void r() {
        if (com.android.efix.d.c(new Object[0], this, c, false, 15916).f1422a) {
            return;
        }
        com.xunmeng.pinduoduo.timeline.k.a.b();
    }

    public List<String> s() {
        com.android.efix.e c2 = com.android.efix.d.c(new Object[0], this, c, false, 15917);
        if (c2.f1422a) {
            return (List) c2.b;
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add("im_message_friend_red_dot_changed");
        arrayList.add(BotMessageConstants.MOMENTS_TIMELINE_DOT_CHANGED);
        arrayList.add("PDDTimelineOpenedFromH5");
        arrayList.add("PDDTimelineClosedFromH5");
        arrayList.add("PDDTimelineClosedFromLego");
        arrayList.add(BotMessageConstants.LOGIN_STATUS_CHANGED);
        arrayList.add("push_message_sync_except_box");
        arrayList.add("home_page_clear_recom_tab_red_dot_requires");
        arrayList.add("PDD_TIMELINE_CONTACT_FRIENDS_ENTRY");
        arrayList.add("msg_timeline_enter_impr_at_home");
        arrayList.add("msg_timeline_pxq_entry_on_imr");
        arrayList.add(BotMessageConstants.APP_GO_TO_FRONT);
        arrayList.add(BotMessageConstants.APP_GO_TO_BACK);
        arrayList.add("moments_notify_refresh_badge_changed_message");
        return arrayList;
    }

    public void t() {
        if (com.android.efix.d.c(new Object[0], this, c, false, 15919).f1422a) {
            return;
        }
        ab(true);
    }

    public void u(final int i) {
        if (com.android.efix.d.c(new Object[]{new Integer(i)}, this, c, false, 15926).f1422a) {
            return;
        }
        if (!com.aimi.android.common.auth.b.K()) {
            if (i != 2) {
                t();
            } else {
                ab(false);
            }
            PLog.logI(com.pushsdk.a.d, "\u0005\u00075nn\u0005\u0007%s", "0", Integer.valueOf(i));
            return;
        }
        TimelineInternalService timelineInternalService = this.N;
        if (timelineInternalService != null) {
            timelineInternalService.getTimelinePublish(NewBaseApplication.getContext(), false, i == 2, new ModuleServiceCallback(this, i) { // from class: com.xunmeng.pinduoduo.timeline.badge.m

                /* renamed from: a  reason: collision with root package name */
                private final a f23003a;
                private final int b;

                @Override // com.xunmeng.pinduoduo.timeline.extension.interfaces.ModuleServiceCallback
                public void onAction(Object obj) {
                    this.f23003a.E(this.b, (Pair) obj);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f23003a = this;
                    this.b = i;
                }

                @Override // com.xunmeng.pinduoduo.timeline.extension.interfaces.ModuleServiceCallback
                public void onError(int i2, String str) {
                    com.xunmeng.pinduoduo.timeline.extension.interfaces.e.a(this, i2, str);
                }

                @Override // com.xunmeng.pinduoduo.timeline.extension.interfaces.ModuleServiceCallback
                public void onError(int i2, String str, String str2) {
                    com.xunmeng.pinduoduo.timeline.extension.interfaces.e.b(this, i2, str, str2);
                }
            });
        }
    }

    public void v() {
        if (com.android.efix.d.c(new Object[0], this, c, false, 15934).f1422a) {
            return;
        }
        this.i = 0L;
        this.P = 0;
        this.j = 0;
        this.k = 0;
        y(0);
        this.d = null;
        au(null);
        this.f = null;
        this.g = -1;
        di.c(0L);
    }

    public void w() {
        if (com.android.efix.d.c(new Object[0], this, c, false, 15935).f1422a) {
            return;
        }
        JSONObject jSONObject = this.d;
        if (NewAppConfig.debuggable()) {
            PLog.logI(com.pushsdk.a.d, "\u0005\u00075tV\u0005\u0007%s", "0", jSONObject);
        }
        if (jSONObject == null) {
            jSONObject = C();
        }
        int optInt = jSONObject.optInt("type");
        PLog.logI(com.pushsdk.a.d, "\u0005\u00075uO\u0005\u0007%s", "0", Integer.valueOf(optInt));
        if (optInt == 2) {
            long j = this.i;
            if (j > di.b()) {
                di.c(j);
            }
        } else if (optInt == 7 || optInt == 9) {
            int x = x();
            PLog.logI(com.pushsdk.a.d, "\u0005\u00075vo\u0005\u0007%s", "0", Integer.valueOf(x));
            if (x == 2) {
                long j2 = this.i;
                if (j2 > di.b()) {
                    di.c(j2);
                }
            }
        }
    }

    public int x() {
        com.android.efix.e c2 = com.android.efix.d.c(new Object[0], this, c, false, 15937);
        if (c2.f1422a) {
            return ((Integer) c2.b).intValue();
        }
        int i = this.h;
        PLog.logI(com.pushsdk.a.d, "\u0005\u00075vX\u0005\u0007%s", "0", Integer.valueOf(i));
        if (i == 0 || -1 == i) {
            int z = z();
            PLog.logI(com.pushsdk.a.d, "\u0005\u00075wz\u0005\u0007%s", "0", Integer.valueOf(z));
            return z;
        }
        return i;
    }

    public void y(int i) {
        if (com.android.efix.d.c(new Object[]{new Integer(i)}, this, c, false, 15938).f1422a) {
            return;
        }
        PLog.logI(com.pushsdk.a.d, "\u0005\u00075xa\u0005\u0007%s", "0", Integer.valueOf(i));
        ap(i);
        aq(i);
    }

    public int z() {
        com.android.efix.e c2 = com.android.efix.d.c(new Object[0], this, c, false, 15939);
        if (c2.f1422a) {
            return ((Integer) c2.b).intValue();
        }
        return com.xunmeng.pinduoduo.timeline.service.a.a().f();
    }

    private void ah(int i, int i2, int i3) {
        int i4;
        int i5;
        if (com.android.efix.d.c(new Object[]{new Integer(i), new Integer(i2), new Integer(i3)}, this, c, false, 15927).f1422a) {
            return;
        }
        if (com.xunmeng.pinduoduo.app_status.c.a()) {
            i4 = 1;
        } else {
            i4 = 3;
        }
        PLog.logI(com.pushsdk.a.d, "\u0005\u00075nY\u0005\u0007%s\u0005\u0007%s", "0", Integer.valueOf(i4), aw(i));
        if (i == 1) {
            long k = di.k();
            long c2 = p.c(TimeStamp.getRealLocalTime()) - k;
            long sceneRefreshIntervalTime = this.O.getSceneRefreshIntervalTime();
            PLog.logI(com.pushsdk.a.d, "\u0005\u00075oF\u0005\u0007%s\u0005\u0007%s", "0", Long.valueOf(c2), Long.valueOf(sceneRefreshIntervalTime));
            if (k > 0 && c2 < sceneRefreshIntervalTime) {
                return;
            }
            i4 = 1;
        }
        if (i == 3) {
            long l = di.l();
            long c3 = p.c(TimeStamp.getRealLocalTime()) - l;
            long sceneReturnFromBackgroundIntervalTime = this.O.getSceneReturnFromBackgroundIntervalTime();
            PLog.logI(com.pushsdk.a.d, "\u0005\u00075p8\u0005\u0007%s\u0005\u0007%s", "0", Long.valueOf(c3), Long.valueOf(sceneReturnFromBackgroundIntervalTime));
            if (l > 0 && c3 < sceneReturnFromBackgroundIntervalTime) {
                return;
            }
            i4 = 1;
        }
        if (i == 4) {
            long n = di.n();
            long c4 = p.c(TimeStamp.getRealLocalTime()) - n;
            i5 = 1;
            PLog.logI(com.pushsdk.a.d, "\u0005\u00075pI\u0005\u0007%s\u0005\u0007%s", "0", Long.valueOf(c4), Long.valueOf(this.O.getScenePageBackIntervalTime()));
            if (n > 0 && c4 < this.O.getScenePageBackIntervalTime()) {
                return;
            }
        } else {
            i5 = i4;
        }
        PLog.logI(com.pushsdk.a.d, "\u0005\u00075qm", "0");
        ai(i, i2, i3, i5);
    }

    public JSONObject C() {
        String str;
        boolean z;
        boolean z2;
        boolean z3;
        int i = 0;
        com.android.efix.e c2 = com.android.efix.d.c(new Object[0], this, c, false, 15944);
        if (c2.f1422a) {
            return (JSONObject) c2.b;
        }
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObject2 = new JSONObject();
        NoticeEntity noticeEntity = this.e;
        try {
            str = (String) com.xunmeng.pinduoduo.arch.foundation.b.f.c(noticeEntity).h(o.f23005a).j(null);
            if (TextUtils.isEmpty(str)) {
                str = "timeline.html?soc_from=6";
            }
            jSONObject.put("route_url", str);
            jSONObject.put("title", "拼小圈");
        } catch (Exception e) {
            ThrowableExtension.printStackTrace(e);
        }
        if (!com.aimi.android.common.auth.b.K()) {
            jSONObject2.put("timeline_status", 12);
            jSONObject2.put("timeline_state", 0);
            Entrance patchDefaultEntrance = Entrance.patchDefaultEntrance();
            patchDefaultEntrance.setUrl(str);
            patchDefaultEntrance.setStatus(12);
            jSONObject.put("entrance", new JSONObject(JSONFormatUtils.toJson(patchDefaultEntrance)));
            jSONObject.put("track_map", jSONObject2);
            PLog.logI(com.pushsdk.a.d, "\u0005\u00075yo\u0005\u0007%s", "0", jSONObject);
            return jSONObject;
        }
        boolean z4 = da.z().x;
        if (!z4) {
            boolean A = y.A();
            if (this.R && A) {
                boolean G = da.z().G();
                if (G) {
                    if (da.z().H()) {
                        int intValue = ((Integer) com.xunmeng.pinduoduo.arch.foundation.b.f.c(noticeEntity).h(d.f22994a).h(e.f22995a).j(0)).intValue();
                        String[] ay = ap.ay();
                        int length = ay.length;
                        while (true) {
                            if (i < length) {
                                int i2 = length;
                                if (ay[i].equals(String.valueOf(intValue))) {
                                    if (!ap.az()) {
                                        z3 = true;
                                    } else {
                                        z3 = false;
                                    }
                                    z = z3;
                                    PLog.logI(com.pushsdk.a.d, "\u0005\u00075za\u0005\u0007%s\u0005\u0007%s", "0", Integer.valueOf(intValue), JSONFormatUtils.toJson(ay));
                                } else {
                                    i++;
                                    length = i2;
                                }
                            } else {
                                z = true;
                                break;
                            }
                        }
                        if (da.z().y) {
                            String[] ax = ap.ax();
                            int length2 = ax.length;
                            int i3 = 0;
                            while (true) {
                                if (i3 >= length2) {
                                    break;
                                }
                                int i4 = length2;
                                if (ax[i3].equals(String.valueOf(intValue))) {
                                    if (!ap.az()) {
                                        z2 = true;
                                    } else {
                                        z2 = false;
                                    }
                                    z = z2;
                                    PLog.logI(com.pushsdk.a.d, "\u0005\u00075zH\u0005\u0007%s\u0005\u0007%s", "0", Integer.valueOf(intValue), JSONFormatUtils.toJson(ax));
                                } else {
                                    i3++;
                                    length2 = i4;
                                }
                            }
                        }
                        z4 = z;
                    } else {
                        z4 = true;
                    }
                }
                PLog.logI(com.pushsdk.a.d, "\u0005\u00075Ab\u0005\u0007%s\u0005\u0007%s", "0", Integer.valueOf(this.h), Boolean.valueOf(G));
            } else {
                boolean F = da.z().F();
                PLog.logI(com.pushsdk.a.d, "\u0005\u00075AO\u0005\u0007%s\u0005\u0007%s", "0", Integer.valueOf(this.h), Boolean.valueOf(F));
                z4 = F;
            }
        } else {
            PLog.logI(com.pushsdk.a.d, "\u0005\u00075Bq\u0005\u0007%s", "0", Integer.valueOf(this.h));
        }
        if (this.h == 2 && z4) {
            jSONObject2.put("timeline_status", 8);
            jSONObject2.put("timeline_state", 2);
            Entrance patchDefaultEntrance2 = Entrance.patchDefaultEntrance();
            patchDefaultEntrance2.setUrl("timeline.html?timeline_state=" + this.h + "&soc_from=6&entrance_source=8");
            patchDefaultEntrance2.setStatus(8);
            jSONObject.put("entrance", new JSONObject(JSONFormatUtils.toJson(patchDefaultEntrance2)));
            jSONObject.put("track_map", jSONObject2);
            return jSONObject;
        }
        boolean y = y.y();
        int x = x();
        PLog.logI(com.pushsdk.a.d, "\u0005\u00075C4\u0005\u0007%s\u0005\u0007%d", "0", Boolean.valueOf(y), Integer.valueOf(x));
        if (y || x == 3 || x == -1) {
            jSONObject.put("force_hide_entrance", true);
        }
        JSONObject jSONObject3 = (JSONObject) com.xunmeng.pinduoduo.arch.foundation.b.f.c(noticeEntity).h(f.f22996a).j(null);
        if (jSONObject3 != null) {
            jSONObject.put("entrance", jSONObject3);
        }
        JSONObject jSONObject4 = (JSONObject) com.xunmeng.pinduoduo.arch.foundation.b.f.c(noticeEntity).h(g.f22997a).j(null);
        if (jSONObject4 != null) {
            jSONObject.put("entrance_tab", jSONObject4);
        }
        jSONObject.put("track_map", this.f);
        this.f = null;
        if (NewAppConfig.debuggable()) {
            PLog.logI(com.pushsdk.a.d, "\u0005\u00075CI\u0005\u0007%s", "0", jSONObject);
        }
        return jSONObject;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0021 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0022  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final /* synthetic */ void D(int r5, boolean r6, int r7, org.json.JSONObject r8) {
        /*
            r4 = this;
            if (r8 == 0) goto Lb2
            r0 = 0
            java.lang.String r1 = "entry_response"
            java.lang.Object r1 = r8.get(r1)     // Catch: org.json.JSONException -> L1a
            boolean r2 = r1 instanceof com.xunmeng.pinduoduo.social.common.badge.NoticeEntity     // Catch: org.json.JSONException -> L1a
            if (r2 == 0) goto L10
            com.xunmeng.pinduoduo.social.common.badge.NoticeEntity r1 = (com.xunmeng.pinduoduo.social.common.badge.NoticeEntity) r1     // Catch: org.json.JSONException -> L1a
            goto L11
        L10:
            r1 = r0
        L11:
            java.lang.String r2 = "entry_track_map"
            org.json.JSONObject r0 = r8.optJSONObject(r2)     // Catch: org.json.JSONException -> L18
            goto L1f
        L18:
            r8 = move-exception
            goto L1c
        L1a:
            r8 = move-exception
            r1 = r0
        L1c:
            com.google.devtools.build.android.desugar.runtime.ThrowableExtension.printStackTrace(r8)
        L1f:
            if (r1 != 0) goto L22
            return
        L22:
            r4.am(r5)
            r4.au(r1)
            r4.f = r0
            com.xunmeng.pinduoduo.social.common.badge.NeverOpenTimelineEntrance r8 = r1.getNeverOpenTimelineEntrance()
            int r8 = r8.getUnreadFriendApplicationCount()
            r4.at(r8)
            int r8 = r1.getUnreadInteractionCount()
            r4.as(r8)
            com.xunmeng.pinduoduo.timeline.extension.badge.entity.EntranceExtraElements r0 = r1.getExtraElements()
            r4.an(r0)
            r0 = -1
            r2 = 0
            if (r5 == r0) goto L95
            r0 = 1
            if (r5 == r0) goto L95
            r0 = 2
            if (r5 == r0) goto L95
            r0 = 3
            if (r5 == r0) goto L95
            r3 = 4
            if (r5 == r3) goto L95
            r3 = 5
            if (r5 == r3) goto L95
            r3 = 6
            if (r5 == r3) goto L95
            r3 = 8
            if (r5 == r3) goto L95
            r3 = 9
            if (r5 == r3) goto L95
            r3 = 10
            if (r5 == r3) goto L95
            r3 = 11
            if (r5 != r3) goto L6a
            goto L95
        L6a:
            r8 = 7
            if (r5 != r8) goto Lb2
            if (r7 != r0) goto L91
            java.util.List r5 = r1.getTimelines()
            boolean r7 = com.xunmeng.pinduoduo.social.common.util.a.c(r5)
            if (r7 != 0) goto L88
            java.lang.Object r5 = com.xunmeng.pinduoduo.aop_defensor.l.y(r5, r2)
            com.xunmeng.pinduoduo.social.common.badge.Notice r5 = (com.xunmeng.pinduoduo.social.common.badge.Notice) r5
            if (r5 == 0) goto L91
            long r7 = r5.getTimestamp()
            r4.i = r7
            goto L91
        L88:
            java.lang.String r5 = ""
            java.lang.String r7 = "\u0005\u00075Dg"
            java.lang.String r8 = "0"
            com.tencent.mars.xlog.PLog.logI(r5, r7, r8)
        L91:
            r4.aa(r6)
            goto Lb2
        L95:
            if (r8 > 0) goto Laf
            java.util.List r5 = r1.getTimelines()
            boolean r7 = com.xunmeng.pinduoduo.social.common.util.a.c(r5)
            if (r7 != 0) goto Laf
            java.lang.Object r5 = com.xunmeng.pinduoduo.aop_defensor.l.y(r5, r2)
            com.xunmeng.pinduoduo.social.common.badge.Notice r5 = (com.xunmeng.pinduoduo.social.common.badge.Notice) r5
            if (r5 == 0) goto Laf
            long r7 = r5.getTimestamp()
            r4.i = r7
        Laf:
            r4.aa(r6)
        Lb2:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xunmeng.pinduoduo.timeline.badge.a.D(int, boolean, int, org.json.JSONObject):void");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void E(int i, Pair pair) {
        if (pair != null) {
            JSONObject jSONObject = (JSONObject) pair.first;
            int b = p.b((Integer) pair.second);
            PLog.logI(com.pushsdk.a.d, "\u0005\u00075E3\u0005\u0007%s\u0005\u0007%s", "0", jSONObject, Integer.valueOf(b));
            if (jSONObject != null) {
                com.xunmeng.pinduoduo.timeline.service.a.a().d(jSONObject);
            }
            y(b);
            if (i == 2 && b == 0) {
                this.l = true;
            }
            if (b == 1) {
                ah(i, 0, 7);
            } else if (b == 2) {
                ah(i, 0, 7);
            } else {
                PLog.logI(com.pushsdk.a.d, "\u0005\u00075ED", "0");
                t();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void H(int i, int i2, int i3) {
        aj(11, i, i2, i3, true);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void I(int i, int i2, int i3) {
        aj(9, i, i2, i3, true);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // com.xunmeng.pinduoduo.basekit.message.MessageReceiver
    public void onReceive(Message0 message0) {
        char c2;
        if (com.android.efix.d.c(new Object[]{message0}, this, c, false, 15907).f1422a) {
            return;
        }
        JSONObject jSONObject = message0.payload;
        String str = message0.name;
        if (TextUtils.isEmpty(str)) {
            return;
        }
        PLog.logI(com.pushsdk.a.d, "\u0005\u00075bf\u0005\u0007%s", "0", message0.name);
        switch (com.xunmeng.pinduoduo.aop_defensor.l.i(str)) {
            case -2008640565:
                if (com.xunmeng.pinduoduo.aop_defensor.l.R(str, BotMessageConstants.APP_GO_TO_BACK)) {
                    c2 = 7;
                    break;
                }
                c2 = 65535;
                break;
            case -1714385190:
                if (com.xunmeng.pinduoduo.aop_defensor.l.R(str, "PDD_TIMELINE_CONTACT_FRIENDS_ENTRY")) {
                    c2 = '\n';
                    break;
                }
                c2 = 65535;
                break;
            case -1309539089:
                if (com.xunmeng.pinduoduo.aop_defensor.l.R(str, "home_page_clear_recom_tab_red_dot_requires")) {
                    c2 = '\t';
                    break;
                }
                c2 = 65535;
                break;
            case -844089281:
                if (com.xunmeng.pinduoduo.aop_defensor.l.R(str, BotMessageConstants.APP_GO_TO_FRONT)) {
                    c2 = 6;
                    break;
                }
                c2 = 65535;
                break;
            case -829515148:
                if (com.xunmeng.pinduoduo.aop_defensor.l.R(str, "PDDTimelineClosedFromH5")) {
                    c2 = 4;
                    break;
                }
                c2 = 65535;
                break;
            case -602230799:
                if (com.xunmeng.pinduoduo.aop_defensor.l.R(str, "msg_timeline_pxq_entry_on_imr")) {
                    c2 = '\f';
                    break;
                }
                c2 = 65535;
                break;
            case -472398558:
                if (com.xunmeng.pinduoduo.aop_defensor.l.R(str, "im_message_friend_red_dot_changed")) {
                    c2 = 2;
                    break;
                }
                c2 = 65535;
                break;
            case 7064146:
                if (com.xunmeng.pinduoduo.aop_defensor.l.R(str, "moments_notify_refresh_badge_changed_message")) {
                    c2 = '\r';
                    break;
                }
                c2 = 65535;
                break;
            case 144668505:
                if (com.xunmeng.pinduoduo.aop_defensor.l.R(str, "msg_timeline_enter_impr_at_home")) {
                    c2 = 11;
                    break;
                }
                c2 = 65535;
                break;
            case 239112113:
                if (com.xunmeng.pinduoduo.aop_defensor.l.R(str, "PDDTimelineOpenedFromH5")) {
                    c2 = 5;
                    break;
                }
                c2 = 65535;
                break;
            case 250447724:
                if (com.xunmeng.pinduoduo.aop_defensor.l.R(str, "push_message_sync_except_box")) {
                    c2 = '\b';
                    break;
                }
                c2 = 65535;
                break;
            case 997811965:
                if (com.xunmeng.pinduoduo.aop_defensor.l.R(str, BotMessageConstants.LOGIN_STATUS_CHANGED)) {
                    c2 = 0;
                    break;
                }
                c2 = 65535;
                break;
            case 1131593964:
                if (com.xunmeng.pinduoduo.aop_defensor.l.R(str, BotMessageConstants.MOMENTS_TIMELINE_DOT_CHANGED)) {
                    c2 = 1;
                    break;
                }
                c2 = 65535;
                break;
            case 1700028424:
                if (com.xunmeng.pinduoduo.aop_defensor.l.R(str, "PDDTimelineClosedFromLego")) {
                    c2 = 3;
                    break;
                }
                c2 = 65535;
                break;
            default:
                c2 = 65535;
                break;
        }
        if (c2 != '\r') {
            switch (c2) {
                case 0:
                    Z(message0);
                    return;
                case 1:
                    Y(jSONObject);
                    return;
                case 2:
                    ah(8, 0, 0);
                    return;
                case 3:
                    q();
                    y(3);
                    W("PDDTimelineClosedFromLego", com.xunmeng.pinduoduo.social.common.e.a.b.s());
                    return;
                case 4:
                    q();
                    y(3);
                    W("PDDTimelineClosedFromH5", com.xunmeng.pinduoduo.social.common.e.a.b.s());
                    return;
                case 5:
                    q();
                    y(2);
                    W("PDDTimelineOpenedFromH5", com.xunmeng.pinduoduo.social.common.e.a.b.s());
                    com.xunmeng.pinduoduo.timeline.service.a.a().c(0);
                    return;
                case 6:
                    message0.put("app_state", true);
                    T(message0);
                    return;
                case 7:
                    message0.put("app_state", false);
                    T(message0);
                    return;
                case '\b':
                    long p = di.p();
                    long c3 = p.c(TimeStamp.getRealLocalTime()) - p;
                    PLog.logI(com.pushsdk.a.d, "\u0005\u00075bH\u0005\u0007%s\u0005\u0007%s", "0", Long.valueOf(c3), Long.valueOf(this.O.getUpdateCountInBackgroundIntervalTime()));
                    if ((p <= 0 || c3 >= this.O.getUpdateCountInBackgroundIntervalTime()) && !com.xunmeng.pinduoduo.app_status.c.a()) {
                        PLog.logI(com.pushsdk.a.d, "\u0005\u00075bI", "0");
                        ah(7, 0, 0);
                        di.q(p.c(TimeStamp.getRealLocalTime()));
                        return;
                    }
                    return;
                case '\t':
                    af(message0.payload.optBoolean("is_count_num_scene"));
                    return;
                case '\n':
                    r();
                    return;
                default:
                    return;
            }
        }
        t();
    }

    private a() {
        ThreadPool.getInstance().uiTask(ThreadBiz.PXQ, "MomentBadgeManager#registerPxqMessages", new Runnable(this) { // from class: com.xunmeng.pinduoduo.timeline.badge.b

            /* renamed from: a  reason: collision with root package name */
            private final a f22992a;

            @Override // java.lang.Runnable
            public void run() {
                this.f22992a.K();
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f22992a = this;
            }
        });
        Configuration.getInstance().staticRegisterListener("timeline.badge_request_interval_time", false, new com.xunmeng.core.config.d(this) { // from class: com.xunmeng.pinduoduo.timeline.badge.c

            /* renamed from: a  reason: collision with root package name */
            private final a f22993a;

            @Override // com.xunmeng.core.config.d
            public void onConfigChanged(String str, String str2, String str3) {
                this.f22993a.onConfigChanged(str, str2, str3);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f22993a = this;
            }
        });
        this.N = new TimelineInternalServiceImpl();
        this.O = S();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void F(Message0 message0, int i, int i2, boolean z, boolean z2) {
        MessageCenter.getInstance().send(message0);
        ag(i, i2, z, z2);
    }

    private void ap(int i) {
        this.h = i;
    }

    private void as(int i) {
        this.j = i;
    }

    private void at(int i) {
        this.k = i;
    }

    private void au(NoticeEntity noticeEntity) {
        this.e = noticeEntity;
    }
}
