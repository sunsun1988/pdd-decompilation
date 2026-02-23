package com.xunmeng.pinduoduo.pddplaycontrol.b;

import android.graphics.Bitmap;
import android.os.Bundle;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewParent;
import android.widget.FrameLayout;
import com.media.tronplayer.util.InnerPlayerGreyUtil;
import com.xunmeng.core.track.ITracker;
import com.xunmeng.core.track.api.pmm.params.c;
import com.xunmeng.pdd_av_foundation.playcontrol.control.IPlayController;
import com.xunmeng.pdd_av_foundation.playcontrol.control.a.a;
import com.xunmeng.pdd_av_foundation.playcontrol.data.BitStream;
import com.xunmeng.pdd_av_foundation.playcontrol.listener.IPlayDataListener;
import com.xunmeng.pdd_av_foundation.playcontrol.listener.IPlayErrorListener;
import com.xunmeng.pdd_av_foundation.playcontrol.listener.IPlayEventListener;
import com.xunmeng.pinduoduo.adapter_sdk.message.BotMessageConstants;
import com.xunmeng.pinduoduo.aop_defensor.p;
import com.xunmeng.pinduoduo.pddplaycontrol.a.a;
import com.xunmeng.pinduoduo.pddplaycontrol.b.a;
import com.xunmeng.pinduoduo.pddplaycontrol.player.BackgroundPlayChecker;
import com.xunmeng.pinduoduo.putils.NewBaseApplication;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.CopyOnWriteArraySet;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class b implements IPlayDataListener, IPlayErrorListener, IPlayEventListener, com.xunmeng.pdd_av_foundation.playcontrol.listener.a, com.xunmeng.pinduoduo.pddplaycontrol.b.a {
    private boolean aA;
    private boolean aB;
    private boolean aC;
    private int aD;
    private int aE;
    private boolean aF;
    private m aG;
    private JSONObject aH;
    private com.xunmeng.pdd_av_foundation.playcontrol.data.b aI;
    private final int aJ;
    private int aK;
    private boolean aL;
    private boolean aM;
    private int aN;
    private String aO;
    private final CopyOnWriteArrayList<Runnable> at;
    private j au;
    private FrameLayout av;
    private WeakReference<FrameLayout> aw;
    private boolean ax;
    private boolean ay;
    private final CopyOnWriteArraySet<a> az;
    public final com.xunmeng.pdd_av_foundation.biz_base.a.n h;
    IPlayController u;
    int v;
    public static final long i = com.xunmeng.pinduoduo.basekit.commonutil.b.b(com.xunmeng.pinduoduo.apollo.a.l().y("moore.audio_fade_in_duration_5510", "2000"));
    public static final boolean j = com.xunmeng.pinduoduo.apollo.a.l().s("ab_add_accurate_seek_option_5710", true);
    public static final boolean k = com.xunmeng.pinduoduo.apollo.a.l().s("ab_video_engine_start_add_on_video_displayed_60800", true);
    public static final boolean l = com.xunmeng.pinduoduo.apollo.a.l().s("ab_video_engine_enable_set_mute_flag_62100", true);
    public static final boolean m = com.xunmeng.pinduoduo.aop_defensor.h.g(com.xunmeng.pinduoduo.arch.config.m.j().y("ab_enable_play_controller_cost_monitor_64000", "true"));
    public static final boolean n = com.xunmeng.pinduoduo.aop_defensor.h.g(com.xunmeng.pinduoduo.arch.config.m.j().y("ab_fix_player_container_leak_6510", "false"));
    public static final boolean o = com.xunmeng.pinduoduo.aop_defensor.h.g(com.xunmeng.pinduoduo.arch.config.m.j().y("ab_video_engine_seek_to_65200", "true"));
    public static final boolean p = com.xunmeng.pinduoduo.aop_defensor.h.g(com.xunmeng.pinduoduo.arch.config.m.j().y("ab_video_engine_403_page_from_65200", "true"));
    public static final boolean q = com.xunmeng.pinduoduo.aop_defensor.h.g(com.xunmeng.pinduoduo.arch.config.m.j().y("ab_video_engine_add_landscape_fit_65300", "true"));
    public static final boolean r = com.xunmeng.pinduoduo.aop_defensor.h.g(com.xunmeng.pinduoduo.arch.config.m.j().y("ab_video_engine_fix_really_start_65300", "false"));
    public static final boolean s = InnerPlayerGreyUtil.isABWithSuffix("ab_video_engine_enable_rec_video_single_surface_view_67000", false);
    public static final boolean t = com.xunmeng.pinduoduo.aop_defensor.h.g(com.xunmeng.pinduoduo.arch.config.m.j().y("ab_video_engine_disable_seek_on_end_68500", "false"));
    private static boolean aP = true;
    private static boolean aQ = true;
    private static boolean aR = true;

    /* compiled from: Pdd */
    /* loaded from: classes5.dex */
    public interface a {
        void b();

        void c();

        void d();

        void f(m mVar);

        void g(m mVar);

        void h(int i, int i2);

        void i(int i);

        void j();

        void k();

        void l();

        void m(int i);

        void n(long j);

        void o(long j, boolean z);

        void o_();

        void p(boolean z, boolean z2);

        void q();

        void r(int i);

        void s();
    }

    public b() {
        this(0);
    }

    private void aS() {
        IPlayController iPlayController = this.u;
        if (iPlayController != null) {
            iPlayController.q(3);
            this.u.n();
            this.u.r(3);
        }
    }

    private boolean aT() {
        j jVar = this.au;
        if (jVar != null && jVar.d() == 2) {
            return true;
        }
        return false;
    }

    private void aU() {
        j jVar;
        k c;
        l d;
        if (this.u != null && (jVar = this.au) != null && (c = jVar.c()) != null && (d = c.d()) != null) {
            com.xunmeng.pdd_av_foundation.biz_base.a.n nVar = this.h;
            com.xunmeng.pdd_av_foundation.biz_base.a.a.d(nVar, "businessId:" + d.c() + ",subBusinessId:" + d.e());
            this.u.f(d.c(), d.e());
        }
    }

    private void aV() {
        int i2;
        j jVar = this.au;
        if (jVar == null) {
            com.xunmeng.pdd_av_foundation.biz_base.a.a.u(this.h, "pddVideoEnginePlayerDataSourceV2 empty");
            return;
        }
        if (this.aJ != 1) {
            i2 = 1;
        } else {
            i2 = 3;
        }
        com.xunmeng.pdd_av_foundation.playcontrol.data.b f = jVar.f(i2);
        this.aI = f;
        if (f == null) {
            com.xunmeng.pdd_av_foundation.biz_base.a.a.u(this.h, "initPlayerDataSource empty");
            return;
        }
        if (!j.f19022a) {
            aU();
        }
        this.aG.d(1);
        JSONObject jSONObject = new JSONObject();
        this.aH = jSONObject;
        try {
            jSONObject.putOpt("enablePlayControl_V4", "1");
            com.xunmeng.pdd_av_foundation.playcontrol.data.c cVar = new com.xunmeng.pdd_av_foundation.playcontrol.data.c();
            cVar.i("string_json_bus_context", this.aH.toString());
            IPlayController iPlayController = this.u;
            if (iPlayController != null) {
                iPlayController.B(1003, cVar);
            }
        } catch (JSONException e) {
            com.xunmeng.pdd_av_foundation.biz_base.a.a.v(this.h, e);
        }
    }

    private void aX(String str, long j2) {
        HashMap hashMap = new HashMap();
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "monitor_type", str);
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "request_type", Integer.toString(0));
        HashMap hashMap2 = new HashMap();
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap2, "cost", Float.valueOf((float) j2));
        ITracker.PMMReport().customReport(new c.a().q(90401L).l(hashMap).p(hashMap2).v());
    }

    private void aY(IPlayController iPlayController) {
        FrameLayout frameLayout;
        com.xunmeng.pdd_av_foundation.biz_base.a.a.g(this.h, "setupPlayController[%d]", Integer.valueOf(com.xunmeng.pinduoduo.aop_defensor.l.q(iPlayController)));
        boolean b = iPlayController.C(1005).b("bool_has_prepared");
        boolean b2 = iPlayController.C(BotMessageConstants.LOGIN_CODE_FAVORITE).b("bool_has_error");
        if (b) {
            this.aG.d(3);
            Iterator<a> it = this.az.iterator();
            while (it.hasNext()) {
                it.next().c();
            }
        } else if (b2) {
            this.aG.d(5);
            Iterator<a> it2 = this.az.iterator();
            while (it2.hasNext()) {
                it2.next().i(0);
            }
        } else if (iPlayController.z() != null) {
            this.aG.d(2);
        }
        iPlayController.q(4);
        if (this.aA) {
            iPlayController.q(0);
        }
        if (i.b && this.aD > 0) {
            iPlayController.B(1069, new com.xunmeng.pdd_av_foundation.playcontrol.data.c().e("long_seek_on_start_ms", this.aD));
            this.aD = 0;
        }
        if (i.c) {
            if (this.aJ != 1 && !this.aM) {
                al(5);
            }
        } else if (i.f19021a && this.aJ != 1 && !this.aM) {
            com.xunmeng.pdd_av_foundation.playcontrol.data.c cVar = new com.xunmeng.pdd_av_foundation.playcontrol.data.c();
            cVar.c("int32_set_render_type", 5);
            iPlayController.B(1015, cVar);
        }
        if (i.e()) {
            com.xunmeng.pdd_av_foundation.playcontrol.data.c cVar2 = new com.xunmeng.pdd_av_foundation.playcontrol.data.c();
            cVar2.c("int32_set_render_type", 5);
            iPlayController.B(1015, cVar2);
            com.xunmeng.pdd_av_foundation.biz_base.a.a.d(this.h, "setRenderType 5");
        }
        iPlayController.q(5);
        com.xunmeng.pdd_av_foundation.playcontrol.data.c cVar3 = new com.xunmeng.pdd_av_foundation.playcontrol.data.c();
        cVar3.a("bool_force_set_cover_image", true);
        iPlayController.B(1074, cVar3);
        if (!this.at.isEmpty()) {
            Iterator<Runnable> it3 = this.at.iterator();
            while (it3.hasNext()) {
                it3.next().run();
            }
            this.at.clear();
        }
        com.xunmeng.pdd_av_foundation.playcontrol.data.c cVar4 = new com.xunmeng.pdd_av_foundation.playcontrol.data.c();
        cVar4.e("int64_audio_faded_in_time", i);
        iPlayController.B(1009, cVar4);
        com.xunmeng.pdd_av_foundation.playcontrol.data.c cVar5 = new com.xunmeng.pdd_av_foundation.playcontrol.data.c();
        cVar5.a("bool_render_before_start", true);
        iPlayController.B(1004, cVar5);
        if (this.aC && l) {
            iPlayController.q(1);
        } else {
            iPlayController.r(1);
        }
        com.xunmeng.pdd_av_foundation.playcontrol.data.c cVar6 = new com.xunmeng.pdd_av_foundation.playcontrol.data.c();
        cVar6.c("int32_fill_mode", this.aE);
        iPlayController.B(1001, cVar6);
        if (q) {
            iPlayController.B(1075, new com.xunmeng.pdd_av_foundation.playcontrol.data.c().a("bool_render_landscape_fit", this.aF));
        }
        iPlayController.B(1046, new com.xunmeng.pdd_av_foundation.playcontrol.data.c().a("need_check_local_video_path", this.aL));
        if (j) {
            com.xunmeng.pdd_av_foundation.playcontrol.data.c cVar7 = new com.xunmeng.pdd_av_foundation.playcontrol.data.c();
            cVar7.a("bool_enable_accurate_seek", true);
            iPlayController.B(1010, cVar7);
        }
        if (this.aJ == 0) {
            com.xunmeng.pdd_av_foundation.playcontrol.data.c cVar8 = new com.xunmeng.pdd_av_foundation.playcontrol.data.c();
            cVar8.a("bool_set_cache_callback_option", true);
            iPlayController.B(1042, cVar8);
        }
        if (p.g(com.xunmeng.pinduoduo.pddplaycontrol.a.c())) {
            iPlayController.d(this);
        } else {
            iPlayController.c(this);
            iPlayController.b(this);
            iPlayController.a(this);
        }
        iPlayController.D(1, new com.xunmeng.pdd_av_foundation.playcontrol.control.a.a(this) { // from class: com.xunmeng.pinduoduo.pddplaycontrol.b.e
            private final b b;

            @Override // com.xunmeng.pdd_av_foundation.playcontrol.control.a.a
            public void a(JSONObject jSONObject, a.InterfaceC0322a interfaceC0322a) {
                this.b.ap(jSONObject, interfaceC0322a);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.b = this;
            }
        });
        if (n) {
            WeakReference<FrameLayout> weakReference = this.aw;
            if (weakReference != null) {
                frameLayout = weakReference.get();
            } else {
                frameLayout = null;
            }
            z(frameLayout);
        } else {
            z(this.av);
        }
        if (BackgroundPlayChecker.f19029a) {
            BackgroundPlayChecker.b().e(this);
        } else {
            BackgroundPlayChecker.b().d(iPlayController);
        }
    }

    private void aZ(int i2) {
        if (this.u == null) {
            return;
        }
        com.xunmeng.pdd_av_foundation.biz_base.a.a.a(this.h, "setSeekOnStart, seekTo=%d", Integer.valueOf(i2));
        long ac = ac();
        if (t && i2 > ac && ac > 0) {
            com.xunmeng.pdd_av_foundation.biz_base.a.a.d(this.h, "AB_VIDEO_ENGINE_DISABLE_SEEK_ON_END_68500 seekTo > duration");
            i2 = 0;
        }
        com.xunmeng.pdd_av_foundation.playcontrol.data.c cVar = new com.xunmeng.pdd_av_foundation.playcontrol.data.c();
        cVar.e("long_seek_on_start_ms", i2);
        this.u.B(1069, cVar);
        this.aG.p(i2);
    }

    private void ba(Runnable runnable) {
        if (this.u == null) {
            this.at.add(runnable);
        } else {
            runnable.run();
        }
    }

    private void bb(com.xunmeng.pdd_av_fundation.pddplayer.a.a aVar) {
        String j2 = aVar.j("string_json_bus_context");
        if (TextUtils.isEmpty(j2)) {
            com.xunmeng.pdd_av_foundation.biz_base.a.a.u(this.h, "businessContext is empty");
            return;
        }
        try {
            if (this.aH == null) {
                this.aH = new JSONObject();
            }
            JSONObject a2 = com.xunmeng.pinduoduo.aop_defensor.k.a(j2);
            Iterator<String> keys = a2.keys();
            while (keys.hasNext()) {
                String next = keys.next();
                this.aH.put(next, a2.getString(next));
            }
            com.xunmeng.pdd_av_foundation.playcontrol.data.c cVar = new com.xunmeng.pdd_av_foundation.playcontrol.data.c();
            cVar.i("string_json_bus_context", this.aH.toString());
            IPlayController iPlayController = this.u;
            if (iPlayController != null) {
                iPlayController.B(1003, cVar);
            }
        } catch (JSONException unused) {
            com.xunmeng.pdd_av_foundation.biz_base.a.a.u(this.h, "parse businessContext failed");
        }
    }

    private void bc(long j2, boolean z) {
        com.xunmeng.pdd_av_foundation.biz_base.a.n nVar = this.h;
        com.xunmeng.pdd_av_foundation.biz_base.a.a.d(nVar, "onReallyStart, realTime:" + j2 + " current:" + SystemClock.elapsedRealtime() + ";fromSDK=" + z);
        if (this.aG.g()) {
            this.aG.h(false);
            Iterator<a> it = this.az.iterator();
            while (it.hasNext()) {
                it.next().d();
            }
        }
        Iterator<a> it2 = this.az.iterator();
        while (it2.hasNext()) {
            it2.next().o(j2, z);
        }
    }

    private void bd(long j2) {
        com.xunmeng.pdd_av_foundation.biz_base.a.n nVar = this.h;
        com.xunmeng.pdd_av_foundation.biz_base.a.a.d(nVar, "onVideoDisplayed, realTime" + j2 + " current:" + SystemClock.elapsedRealtime());
        Iterator<a> it = this.az.iterator();
        while (it.hasNext()) {
            it.next().n(j2);
        }
    }

    private void be(Bundle bundle) {
        com.xunmeng.pdd_av_foundation.biz_base.a.a.d(this.h, "onPlayerStart");
        Iterator<a> it = this.az.iterator();
        while (it.hasNext()) {
            it.next().q();
        }
        if (bundle == null) {
            com.xunmeng.pdd_av_foundation.biz_base.a.a.u(this.h, "onStart bundle empty");
            return;
        }
        int i2 = bundle.getInt("key_play_index");
        if (i2 == this.aG.v()) {
            return;
        }
        this.aG.w(i2);
        com.xunmeng.pdd_av_foundation.biz_base.a.n nVar = this.h;
        com.xunmeng.pdd_av_foundation.biz_base.a.a.d(nVar, "VideoIndexChange :" + i2);
        Iterator<a> it2 = this.az.iterator();
        while (it2.hasNext()) {
            it2.next().m(i2);
        }
    }

    private void bf() {
        if (!this.aB && !this.ax) {
            com.xunmeng.pdd_av_foundation.biz_base.a.a.d(this.h, "onBufferingStart");
            this.aG.h(true);
            m mVar = this.aG;
            mVar.u(mVar.t() + 1);
            Iterator<a> it = this.az.iterator();
            while (it.hasNext()) {
                it.next().b();
            }
        }
    }

    private void bg() {
        com.xunmeng.pdd_av_foundation.biz_base.a.a.d(this.h, "onBufferingEnd");
        this.aG.h(false);
        Iterator<a> it = this.az.iterator();
        while (it.hasNext()) {
            it.next().d();
        }
    }

    private void bh(Bundle bundle) {
        com.xunmeng.pdd_av_foundation.biz_base.a.n nVar = this.h;
        com.xunmeng.pdd_av_foundation.biz_base.a.a.d(nVar, "onPrepared isStartOnPrepared=" + this.aG.e());
        if (this.aG.g()) {
            this.aG.h(false);
            Iterator<a> it = this.az.iterator();
            while (it.hasNext()) {
                it.next().d();
            }
        }
        this.aG.d(3);
        if (bundle != null) {
            int i2 = (int) bundle.getLong("int_arg3");
            if (i2 != this.aG.k()) {
                this.aG.l(i2);
            }
        } else {
            com.xunmeng.pdd_av_foundation.biz_base.a.a.u(this.h, "onPrepared bundle empty");
        }
        Iterator<a> it2 = this.az.iterator();
        while (it2.hasNext()) {
            it2.next().c();
        }
    }

    private void bi(Bundle bundle) {
        com.xunmeng.pdd_av_foundation.biz_base.a.a.d(this.h, "onSizeChange");
        if (bundle == null) {
            com.xunmeng.pdd_av_foundation.biz_base.a.a.d(this.h, "onSizeChange bundle empty");
            return;
        }
        int i2 = bundle.getInt("int_arg1");
        int i3 = bundle.getInt("int_arg2");
        Iterator<a> it = this.az.iterator();
        while (it.hasNext()) {
            it.next().h(i2, i3);
        }
    }

    private void bj() {
        boolean z;
        com.xunmeng.pdd_av_foundation.biz_base.a.a.d(this.h, "onComplete");
        if (this.aG.v() == this.aG.x() - 1) {
            z = true;
        } else {
            z = false;
        }
        this.ax = z;
        if (z) {
            m mVar = this.aG;
            mVar.s(mVar.r() + 1);
        }
        if (!this.aA) {
            this.aG.f(false);
        }
        Iterator<a> it = this.az.iterator();
        while (it.hasNext()) {
            it.next().g(this.aG);
        }
    }

    private void bk(Bundle bundle) {
        if (bundle == null) {
            com.xunmeng.pdd_av_foundation.biz_base.a.a.u(this.h, "onTimeUpdate bundle empty");
            return;
        }
        int i2 = (int) bundle.getLong("long_cur_pos");
        this.v = i2;
        int i3 = (int) bundle.getLong("long_duration");
        if (i2 != this.aG.o() || i3 != this.aG.k()) {
            this.aG.b(bundle.getLong("long_buffer_percent"));
            this.aG.p(i2);
            this.aG.l(i3);
            Iterator<a> it = this.az.iterator();
            while (it.hasNext()) {
                it.next().f(this.aG);
            }
        }
    }

    public void B(k kVar) {
        if (kVar == null) {
            return;
        }
        this.au = new j(kVar);
    }

    public void C() {
        int i2;
        j jVar = this.au;
        if (jVar == null) {
            return;
        }
        if (this.aJ != 1) {
            i2 = 1;
        } else {
            i2 = 3;
        }
        com.xunmeng.pdd_av_foundation.playcontrol.data.b f = jVar.f(i2);
        if (this.u != null && f != null) {
            this.aI = f;
            com.xunmeng.pdd_av_foundation.biz_base.a.n nVar = this.h;
            com.xunmeng.pdd_av_foundation.biz_base.a.a.d(nVar, "updatePlayModel playModel:" + f);
            com.xunmeng.pdd_av_foundation.playcontrol.data.c cVar = new com.xunmeng.pdd_av_foundation.playcontrol.data.c();
            cVar.k("obj_play_model", f);
            cVar.a("bool_need_vertify_quality", true);
            this.u.B(1002, cVar);
        }
    }

    public void D() {
        if (this.u != null && !this.aB) {
            com.xunmeng.pdd_av_foundation.biz_base.a.a.d(this.h, "stop");
            this.aB = true;
            this.u.r(2);
            this.aG.f(false);
            this.aG.j(false);
            this.aG.h(false);
            this.ax = false;
            if (com.xunmeng.pinduoduo.pddplaycontrol.data.a.e) {
                aS();
            } else {
                this.u.n();
            }
            this.aG.d(0);
            this.aG.w(0);
            this.aG.p(0);
            Iterator<a> it = this.az.iterator();
            while (it.hasNext()) {
                it.next().l();
            }
            return;
        }
        com.xunmeng.pdd_av_foundation.biz_base.a.a.d(this.h, "stop return");
    }

    public void E(final com.xunmeng.pdd_av_foundation.component.android.utils.b<Boolean> bVar) {
        ba(new Runnable(this, bVar) { // from class: com.xunmeng.pinduoduo.pddplaycontrol.b.d

            /* renamed from: a  reason: collision with root package name */
            private final b f19020a;
            private final com.xunmeng.pdd_av_foundation.component.android.utils.b b;

            @Override // java.lang.Runnable
            public void run() {
                this.f19020a.ar(this.b);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f19020a = this;
                this.b = bVar;
            }
        });
    }

    public void F() {
        boolean z;
        com.xunmeng.pdd_av_foundation.biz_base.a.a.a(this.h, "start, isStart=%s, state=%d", Boolean.valueOf(this.aG.e()), Integer.valueOf(this.aG.c()));
        if (this.u != null && this.aG.c() != 0 && !this.aG.e()) {
            this.aG.f(true);
            this.aG.j(false);
            this.aB = false;
            this.u.q(2);
            if (!this.aA && Math.abs(this.u.w() - this.u.y()) < 1000) {
                this.aG.d(4);
                this.u.p(0L);
            }
            Iterator<a> it = this.az.iterator();
            while (it.hasNext()) {
                it.next().j();
            }
            if (!r ? this.aG.c() >= 3 : this.aG.c() == 3) {
                z = true;
            } else {
                z = false;
            }
            if (z && this.u.C(1006).b("bool_has_start_command")) {
                com.xunmeng.pdd_av_foundation.biz_base.a.a.d(this.h, "start onFirstFrame");
                if (this.aG.g()) {
                    this.aG.h(false);
                    Iterator<a> it2 = this.az.iterator();
                    while (it2.hasNext()) {
                        it2.next().d();
                    }
                }
                this.u.l();
                com.xunmeng.pdd_av_foundation.biz_base.a.a.d(this.h, "real start");
                if (this.aJ != 1) {
                    this.aG.d(4);
                    if (k) {
                        bd(SystemClock.elapsedRealtime());
                    }
                    bc(SystemClock.elapsedRealtime(), false);
                    return;
                }
                return;
            }
            this.u.l();
            com.xunmeng.pdd_av_foundation.biz_base.a.a.d(this.h, "real start");
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x003f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void G() {
        /*
            r3 = this;
            com.xunmeng.pdd_av_foundation.biz_base.a.n r0 = r3.h
            java.lang.String r1 = "reset"
            com.xunmeng.pdd_av_foundation.biz_base.a.a.d(r0, r1)
            r0 = 0
            r3.ax = r0
            com.xunmeng.pinduoduo.pddplaycontrol.b.m r1 = new com.xunmeng.pinduoduo.pddplaycontrol.b.m
            r1.<init>()
            r3.aG = r1
            r1 = 0
            r3.au = r1
            r3.aD = r0
            com.xunmeng.pdd_av_foundation.playcontrol.control.IPlayController r0 = r3.u
            if (r0 == 0) goto L52
            r1 = 2
            r0.r(r1)
            java.lang.Boolean r0 = com.xunmeng.pinduoduo.pddplaycontrol.a.c()
            boolean r0 = com.xunmeng.pinduoduo.aop_defensor.p.g(r0)
            if (r0 == 0) goto L34
            com.xunmeng.pdd_av_foundation.playcontrol.control.IPlayController r0 = r3.u
            boolean r1 = r0 instanceof com.xunmeng.pinduoduo.pddplaycontrol.b.n
            if (r1 == 0) goto L34
            com.xunmeng.pinduoduo.pddplaycontrol.b.n r0 = (com.xunmeng.pinduoduo.pddplaycontrol.b.n) r0
            r0.K()
            goto L39
        L34:
            com.xunmeng.pdd_av_foundation.playcontrol.control.IPlayController r0 = r3.u
            r0.n()
        L39:
            int r0 = android.os.Build.VERSION.SDK_INT
            r1 = 21
            if (r0 < r1) goto L4b
            com.xunmeng.pdd_av_foundation.playcontrol.control.IPlayController r0 = r3.u
            r1 = 1007(0x3ef, float:1.411E-42)
            com.xunmeng.pdd_av_foundation.playcontrol.data.c r2 = new com.xunmeng.pdd_av_foundation.playcontrol.data.c
            r2.<init>()
            r0.B(r1, r2)
        L4b:
            com.xunmeng.pdd_av_foundation.biz_base.a.n r0 = r3.h
            java.lang.String r1 = "playController.stop()"
            com.xunmeng.pdd_av_foundation.biz_base.a.a.d(r0, r1)
        L52:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xunmeng.pinduoduo.pddplaycontrol.b.b.G():void");
    }

    public void H() {
        if (this.u != null) {
            com.xunmeng.pdd_av_foundation.biz_base.a.a.d(this.h, "destroy");
            if (p.g(com.xunmeng.pinduoduo.pddplaycontrol.a.c())) {
                this.u.e(this);
            }
            this.u.o();
        }
    }

    public void I(a aVar) {
        this.az.remove(aVar);
    }

    public boolean J() {
        FrameLayout frameLayout;
        View j2;
        boolean z;
        if (n) {
            WeakReference<FrameLayout> weakReference = this.aw;
            if (weakReference != null) {
                frameLayout = weakReference.get();
            } else {
                frameLayout = null;
            }
        } else {
            frameLayout = this.av;
        }
        IPlayController iPlayController = this.u;
        if (iPlayController == null || frameLayout == null || (j2 = iPlayController.j()) == null) {
            return false;
        }
        ViewParent parent = j2.getParent();
        com.xunmeng.pdd_av_foundation.biz_base.a.n nVar = this.h;
        StringBuilder sb = new StringBuilder();
        sb.append("isReAttachingToAnther ");
        if (parent != frameLayout) {
            z = true;
        } else {
            z = false;
        }
        sb.append(z);
        com.xunmeng.pdd_av_foundation.biz_base.a.a.d(nVar, sb.toString());
        if (parent == frameLayout) {
            return false;
        }
        return true;
    }

    public void K(int i2) {
        this.aK = i2;
        if (this.u != null) {
            com.xunmeng.pdd_av_foundation.biz_base.a.n nVar = this.h;
            com.xunmeng.pdd_av_foundation.biz_base.a.a.d(nVar, "setRenderTopMargin, height=" + i2);
            com.xunmeng.pdd_av_foundation.playcontrol.data.c cVar = new com.xunmeng.pdd_av_foundation.playcontrol.data.c();
            cVar.c("int32_render_height_from_top", i2);
            this.u.B(1056, cVar);
        }
    }

    public void L() {
        com.xunmeng.pdd_av_foundation.biz_base.a.a.d(this.h, "prepare");
        if (J()) {
            com.xunmeng.pdd_av_foundation.biz_base.a.a.d(this.h, "prepare isReAttachingToAnther");
            this.aG.d(0);
            this.aG.f(false);
            this.u = null;
        }
        if (this.aG.c() >= 2 && this.aG.c() < 5) {
            com.xunmeng.pdd_av_foundation.biz_base.a.n nVar = this.h;
            com.xunmeng.pdd_av_foundation.biz_base.a.a.d(nVar, "prepare return 1:" + this.aG.c());
        } else if (this.aG.c() != 3 && this.aG.c() != 4) {
            if (this.u == null) {
                com.xunmeng.pdd_av_foundation.biz_base.a.a.d(this.h, "playController is empty");
                aW();
            } else {
                com.xunmeng.pdd_av_foundation.biz_base.a.a.d(this.h, "playController is not empty");
            }
            this.aG.h(true);
            this.aG.d(2);
            if (this.u == null) {
                com.xunmeng.pdd_av_foundation.biz_base.a.a.u(this.h, "playController null");
                return;
            }
            aV();
            com.xunmeng.pdd_av_foundation.playcontrol.data.c cVar = new com.xunmeng.pdd_av_foundation.playcontrol.data.c();
            cVar.a("bool_use_hardware_h265_codec", aT());
            this.u.B(1008, cVar);
            this.aG.h(true);
            this.aG.d(2);
            if (this.aI != null) {
                com.xunmeng.pdd_av_foundation.biz_base.a.a.d(this.h, "real prepare");
                if (!i.d()) {
                    this.u.B(1053, new com.xunmeng.pdd_av_foundation.playcontrol.data.c().a("bool_render_fst_frame_when_stop", true));
                }
                long elapsedRealtime = SystemClock.elapsedRealtime();
                int i2 = this.aN;
                if (i2 > -1) {
                    aZ(i2);
                    this.aN = -1;
                }
                this.u.k(this.aI);
                if (m && aQ) {
                    aQ = false;
                    aX("play_controller_first_prepare", SystemClock.elapsedRealtime() - elapsedRealtime);
                }
            }
        } else {
            com.xunmeng.pdd_av_foundation.biz_base.a.n nVar2 = this.h;
            com.xunmeng.pdd_av_foundation.biz_base.a.a.d(nVar2, "prepare return 2:" + this.aG.c());
        }
    }

    public void M() {
        com.xunmeng.pdd_av_foundation.biz_base.a.a.d(this.h, "reAttachControl");
        if (this.u == null) {
            return;
        }
        this.aG.f(false);
        boolean J = J();
        com.xunmeng.pdd_av_foundation.biz_base.a.a.a(this.h, "syncState, reAttachingToAnther=%s", Boolean.valueOf(J));
        if (J) {
            aY(this.u);
        }
    }

    public void N(boolean z) {
        com.xunmeng.pdd_av_foundation.biz_base.a.n nVar = this.h;
        com.xunmeng.pdd_av_foundation.biz_base.a.a.d(nVar, "setAudioFocusLowestOwner " + z);
        IPlayController iPlayController = this.u;
        if (iPlayController != null) {
            iPlayController.B(1055, new com.xunmeng.pdd_av_foundation.playcontrol.data.c().a("bool_audio_focus_lowest_owner", z));
        }
    }

    public void O(boolean z) {
        this.aC = z;
        if (this.u != null) {
            com.xunmeng.pdd_av_foundation.biz_base.a.n nVar = this.h;
            com.xunmeng.pdd_av_foundation.biz_base.a.a.d(nVar, "mute " + z);
            if (z) {
                this.u.q(1);
            } else {
                this.u.r(1);
            }
        }
    }

    public void P(int i2) {
        if (o) {
            if (this.u != null && this.aG.c() >= 2) {
                com.xunmeng.pdd_av_foundation.biz_base.a.n nVar = this.h;
                com.xunmeng.pdd_av_foundation.biz_base.a.a.d(nVar, "seek to " + i2);
                this.u.p((long) i2);
                this.aG.p(i2);
                return;
            }
            this.aN = i2;
        } else if (this.u != null) {
            com.xunmeng.pdd_av_foundation.biz_base.a.n nVar2 = this.h;
            com.xunmeng.pdd_av_foundation.biz_base.a.a.d(nVar2, "seek to " + i2);
            this.u.p((long) i2);
            this.aG.p(i2);
        }
    }

    public void T(int i2) {
        if (i2 == this.aE) {
            return;
        }
        this.aE = i2;
        if (this.u == null) {
            return;
        }
        com.xunmeng.pdd_av_foundation.playcontrol.data.c cVar = new com.xunmeng.pdd_av_foundation.playcontrol.data.c();
        cVar.c("int32_fill_mode", i2);
        this.u.B(1001, cVar);
        com.xunmeng.pdd_av_foundation.biz_base.a.n nVar = this.h;
        com.xunmeng.pdd_av_foundation.biz_base.a.a.j(nVar, "setAspectRatio " + i2);
        Iterator<a> it = this.az.iterator();
        while (it.hasNext()) {
            it.next().r(i2);
        }
    }

    public void U(boolean z) {
        if (q && z != this.aF) {
            this.aF = z;
            IPlayController iPlayController = this.u;
            if (iPlayController == null) {
                return;
            }
            iPlayController.B(1075, new com.xunmeng.pdd_av_foundation.playcontrol.data.c().a("bool_render_landscape_fit", z));
        }
    }

    public void V(boolean z) {
        com.xunmeng.pdd_av_foundation.biz_base.a.n nVar = this.h;
        com.xunmeng.pdd_av_foundation.biz_base.a.a.j(nVar, "setLoop:" + z);
        this.aA = z;
        IPlayController iPlayController = this.u;
        if (iPlayController != null && z) {
            iPlayController.q(0);
        }
    }

    public void W(a aVar) {
        this.az.add(aVar);
    }

    public BitStream X() {
        j jVar = this.au;
        if (jVar != null) {
            return jVar.e();
        }
        return null;
    }

    public void Y(IPlayController iPlayController) {
        if (iPlayController != null && this.u == null) {
            com.xunmeng.pdd_av_foundation.biz_base.a.n nVar = this.h;
            com.xunmeng.pdd_av_foundation.biz_base.a.a.d(nVar, "setPlayController: " + com.xunmeng.pinduoduo.aop_defensor.l.q(iPlayController));
            this.u = iPlayController;
            aY(iPlayController);
        }
    }

    public boolean Z() {
        IPlayController iPlayController = this.u;
        if (iPlayController == null) {
            return false;
        }
        Object l2 = iPlayController.C(1057).l("object_get_playmodel");
        if (!(l2 instanceof com.xunmeng.pdd_av_foundation.playcontrol.data.b)) {
            return false;
        }
        com.xunmeng.pdd_av_foundation.playcontrol.data.b bVar = (com.xunmeng.pdd_av_foundation.playcontrol.data.b) l2;
        if (an() == null || !TextUtils.equals(an(), bVar.d())) {
            return false;
        }
        return true;
    }

    @Override // com.xunmeng.pinduoduo.pddplaycontrol.b.a
    public void a() {
        if (this.u != null && !this.aG.i() && this.aG.c() != 0) {
            com.xunmeng.pdd_av_foundation.biz_base.a.a.d(this.h, "pause");
            this.u.r(2);
            this.aG.j(true);
            this.u.m();
            if (this.aG.e()) {
                Iterator<a> it = this.az.iterator();
                while (it.hasNext()) {
                    it.next().k();
                }
                this.aG.f(false);
                return;
            }
            return;
        }
        com.xunmeng.pdd_av_foundation.biz_base.a.a.d(this.h, "pause return");
    }

    public void aa(int i2, com.xunmeng.pdd_av_fundation.pddplayer.a.a aVar) {
        if (this.u != null && aVar != null) {
            if (i2 == 1003) {
                bb(aVar);
            } else if (i.b) {
                this.u.B(i2, aVar);
            }
        }
    }

    public long ab(boolean z) {
        IPlayController iPlayController = this.u;
        if (iPlayController != null) {
            return iPlayController.x(z);
        }
        return 0L;
    }

    public long ac() {
        IPlayController iPlayController = this.u;
        if (iPlayController != null) {
            return iPlayController.y();
        }
        return 0L;
    }

    public boolean ad() {
        IPlayController iPlayController = this.u;
        if (iPlayController != null && iPlayController.t()) {
            return true;
        }
        return false;
    }

    public boolean ae() {
        IPlayController iPlayController = this.u;
        if (iPlayController != null && iPlayController.C(1049).b("bool_is_playing")) {
            return true;
        }
        return false;
    }

    public int af() {
        IPlayController iPlayController = this.u;
        if (iPlayController == null) {
            return 0;
        }
        return iPlayController.C(BotMessageConstants.LOGIN_CODE_GOODS_CODE).d("int32_get_video_width");
    }

    public int ag() {
        IPlayController iPlayController = this.u;
        if (iPlayController == null) {
            return 0;
        }
        return iPlayController.C(1014).d("int32_get_video_height");
    }

    public boolean ah() {
        if (this.u != null) {
            return true;
        }
        return false;
    }

    public boolean ai() {
        IPlayController iPlayController = this.u;
        if (iPlayController != null) {
            return iPlayController.C(1027).b("bool_has_render");
        }
        return false;
    }

    public long aj() {
        IPlayController iPlayController = this.u;
        if (iPlayController == null) {
            return 0L;
        }
        return iPlayController.C(1021).f("int64_video_fastforward_duration");
    }

    protected void am(Bundle bundle) {
        int i2 = bundle.getInt("int_data");
        boolean z = bundle.getBoolean("bool_audio_focus_external", true);
        com.xunmeng.pdd_av_foundation.biz_base.a.n nVar = this.h;
        com.xunmeng.pdd_av_foundation.biz_base.a.a.d(nVar, "PLAYER_EVENT_ON_AUDIO_FOCUS_CHANGE:" + i2 + "type: " + z);
        if (i2 != -1 && i2 != -2) {
            Iterator<a> it = this.az.iterator();
            while (it.hasNext()) {
                it.next().p(true, z);
            }
            return;
        }
        Iterator<a> it2 = this.az.iterator();
        while (it2.hasNext()) {
            it2.next().p(false, z);
        }
    }

    public String an() {
        j jVar = this.au;
        if (jVar != null && jVar.b != null) {
            return this.au.b.n();
        }
        return "-1";
    }

    public void ao(float f) {
        IPlayController iPlayController = this.u;
        if (iPlayController != null) {
            iPlayController.E(f);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void ap(JSONObject jSONObject, final a.InterfaceC0322a interfaceC0322a) {
        String optString;
        com.xunmeng.pdd_av_foundation.biz_base.a.a.d(this.h, "callPlayerCapability");
        if (jSONObject != null && interfaceC0322a != null) {
            String optString2 = jSONObject.optString("origin_url");
            String optString3 = jSONObject.optString("feed_id");
            if (p) {
                optString = this.aO;
            } else {
                optString = jSONObject.optString("page_from");
            }
            com.xunmeng.pdd_av_foundation.biz_base.a.n nVar = this.h;
            com.xunmeng.pdd_av_foundation.biz_base.a.a.d(nVar, "onRefreshLinkUrl, originUrl=" + optString2 + ", feedId=" + optString3 + ", pageFrom=" + optString);
            if (!TextUtils.isEmpty(optString2) && !TextUtils.isEmpty(optString3) && !TextUtils.isEmpty(optString)) {
                com.xunmeng.pinduoduo.pddplaycontrol.a.a.a(optString2, optString3, optString, new a.InterfaceC0775a(this, interfaceC0322a) { // from class: com.xunmeng.pinduoduo.pddplaycontrol.b.g
                    private final b b;
                    private final a.InterfaceC0322a c;

                    @Override // com.xunmeng.pinduoduo.pddplaycontrol.a.a.InterfaceC0775a
                    public void a(String str) {
                        this.b.aq(this.c, str);
                    }

                    /* JADX INFO: Access modifiers changed from: package-private */
                    {
                        this.b = this;
                        this.c = interfaceC0322a;
                    }
                });
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void aq(a.InterfaceC0322a interfaceC0322a, String str) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("http_forbidden_new_url", str);
        } catch (JSONException e) {
            com.xunmeng.pdd_av_foundation.biz_base.a.a.v(this.h, e);
        }
        interfaceC0322a.c(jSONObject);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void ar(final com.xunmeng.pdd_av_foundation.component.android.utils.b bVar) {
        IPlayController iPlayController = this.u;
        if (iPlayController != null) {
            iPlayController.D(4, new com.xunmeng.pdd_av_foundation.playcontrol.control.a.a() { // from class: com.xunmeng.pinduoduo.pddplaycontrol.b.b.1
                @Override // com.xunmeng.pdd_av_foundation.playcontrol.control.a.a
                public void a(JSONObject jSONObject, a.InterfaceC0322a interfaceC0322a) {
                    if (bVar != null && interfaceC0322a != null) {
                        com.xunmeng.pdd_av_foundation.biz_base.a aVar = new com.xunmeng.pdd_av_foundation.biz_base.a();
                        aVar.put("can_invisible_play", bVar.get());
                        interfaceC0322a.c(aVar);
                    }
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void as(Bitmap bitmap) {
        IPlayController iPlayController = this.u;
        if (iPlayController != null) {
            iPlayController.h(bitmap, false);
        }
    }

    @Override // com.xunmeng.pinduoduo.pddplaycontrol.b.a
    public long d() {
        IPlayController iPlayController = this.u;
        if (iPlayController != null) {
            return iPlayController.w();
        }
        return 0L;
    }

    @Override // com.xunmeng.pinduoduo.pddplaycontrol.b.a
    public void e(a.InterfaceC0776a interfaceC0776a, int i2) {
        IPlayController iPlayController = this.u;
        if (iPlayController != null) {
            interfaceC0776a.getClass();
            iPlayController.u(f.b(interfaceC0776a), i2);
            return;
        }
        interfaceC0776a.a(null);
    }

    @Override // com.xunmeng.pinduoduo.pddplaycontrol.b.a
    public int f() {
        IPlayController iPlayController = this.u;
        if (iPlayController == null) {
            return 0;
        }
        return iPlayController.C(1068).d("int32_get_audio_focus_priority");
    }

    @Override // com.xunmeng.pinduoduo.pddplaycontrol.b.a
    public void g(int i2, int i3) {
        if (this.u == null) {
            return;
        }
        com.xunmeng.pdd_av_foundation.playcontrol.data.c cVar = new com.xunmeng.pdd_av_foundation.playcontrol.data.c();
        cVar.c("int32_set_zoom_top_height", i2);
        cVar.c("int32_set_zoom_bottom_height", i3);
        this.u.B(1085, cVar);
    }

    @Override // com.xunmeng.pdd_av_foundation.playcontrol.listener.IPlayErrorListener
    public void onError(int i2, Bundle bundle) {
        com.xunmeng.pdd_av_foundation.biz_base.a.n nVar = this.h;
        com.xunmeng.pdd_av_foundation.biz_base.a.a.d(nVar, "onErrorEvent " + i2);
        this.ay = com.xunmeng.pdd_av_foundation.pddplayerkit.f.b.b(i2, bundle);
        IPlayController iPlayController = this.u;
        if (iPlayController != null) {
            iPlayController.r(2);
        }
        com.xunmeng.pdd_av_foundation.biz_base.a.a.d(this.h, "player error");
        this.aG.d(5);
        Iterator<a> it = this.az.iterator();
        while (it.hasNext()) {
            it.next().i(i2);
        }
    }

    @Override // com.xunmeng.pdd_av_foundation.playcontrol.listener.IPlayDataListener
    public void onPlayerData(int i2, byte[] bArr, Bundle bundle) {
        com.xunmeng.pdd_av_foundation.biz_base.a.a.d(this.h, "onPlayerData");
    }

    @Override // com.xunmeng.pdd_av_foundation.playcontrol.listener.IPlayEventListener
    public void onPlayerEvent(int i2, Bundle bundle) {
        switch (i2) {
            case 1001:
                bh(bundle);
                return;
            case 1002:
                com.xunmeng.pdd_av_foundation.biz_base.a.a.d(this.h, "onRenderStart");
                Iterator<a> it = this.az.iterator();
                while (it.hasNext()) {
                    it.next().s();
                }
                return;
            case 1003:
                bj();
                return;
            case 1004:
            case 1008:
            case BotMessageConstants.LOGIN_CODE_FAVORITE /* 1012 */:
            case 1014:
            case 1015:
            case 1016:
            default:
                return;
            case 1005:
                bf();
                return;
            case 1006:
                bg();
                return;
            case 1007:
                bi(bundle);
                return;
            case 1009:
                com.xunmeng.pdd_av_foundation.biz_base.a.a.d(this.h, "onSeekComplete");
                Iterator<a> it2 = this.az.iterator();
                while (it2.hasNext()) {
                    it2.next().o_();
                }
                return;
            case 1010:
                bk(bundle);
                return;
            case BotMessageConstants.LOGIN_CODE_COUPON /* 1011 */:
                com.xunmeng.pdd_av_foundation.biz_base.a.a.d(this.h, "onStart");
                be(bundle);
                return;
            case BotMessageConstants.LOGIN_CODE_GOODS_CODE /* 1013 */:
                am(bundle);
                return;
            case 1017:
                bd(bundle != null ? bundle.getLong("long_display_real_time", -1L) : -1L);
                return;
            case 1018:
                long j2 = bundle != null ? bundle.getLong("long_really_start", -1L) : -1L;
                if (r) {
                    this.aG.d(4);
                }
                bc(j2, true);
                return;
        }
    }

    public void x(boolean z) {
        this.aM = z;
        if (this.aJ != 1) {
            if (z) {
                al(4);
            } else {
                al(5);
            }
        }
    }

    public void y(final Bitmap bitmap) {
        boolean z;
        com.xunmeng.pdd_av_foundation.biz_base.a.n nVar = this.h;
        StringBuilder sb = new StringBuilder();
        sb.append("setCoverImage ");
        if (bitmap != null) {
            z = true;
        } else {
            z = false;
        }
        sb.append(z);
        com.xunmeng.pdd_av_foundation.biz_base.a.a.d(nVar, sb.toString());
        ba(new Runnable(this, bitmap) { // from class: com.xunmeng.pinduoduo.pddplaycontrol.b.c

            /* renamed from: a  reason: collision with root package name */
            private final b f19019a;
            private final Bitmap b;

            @Override // java.lang.Runnable
            public void run() {
                this.f19019a.as(this.b);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f19019a = this;
                this.b = bitmap;
            }
        });
    }

    public void z(FrameLayout frameLayout) {
        FrameLayout frameLayout2;
        if (frameLayout != null && this.aJ != 1) {
            ViewParent viewParent = null;
            if (n) {
                WeakReference<FrameLayout> weakReference = this.aw;
                if (weakReference != null) {
                    frameLayout2 = weakReference.get();
                } else {
                    frameLayout2 = null;
                }
                if (frameLayout2 == null || frameLayout2 != frameLayout) {
                    this.aw = new WeakReference<>(frameLayout);
                }
            } else {
                this.av = frameLayout;
            }
            IPlayController iPlayController = this.u;
            if (iPlayController != null) {
                View j2 = iPlayController.j();
                if (j2 != null) {
                    viewParent = j2.getParent();
                }
                if (viewParent == null) {
                    com.xunmeng.pdd_av_foundation.biz_base.a.a.d(this.h, "attachContainer");
                } else if (viewParent != frameLayout) {
                    com.xunmeng.pdd_av_foundation.biz_base.a.a.d(this.h, "attachContainerWhenPlaying");
                }
                this.u.g(frameLayout);
                K(this.aK);
            }
        }
    }

    public b(int i2) {
        com.xunmeng.pdd_av_foundation.biz_base.a.n nVar = new com.xunmeng.pdd_av_foundation.biz_base.a.n("PddVideoEngine", com.pushsdk.a.d + com.xunmeng.pinduoduo.aop_defensor.l.q(this));
        this.h = nVar;
        this.at = new CopyOnWriteArrayList<>();
        this.ay = true;
        this.az = new CopyOnWriteArraySet<>();
        this.aD = -1;
        this.aE = 1;
        this.aF = true;
        this.aG = new m();
        this.aK = 0;
        this.aM = i.c;
        this.aN = -1;
        com.xunmeng.pdd_av_foundation.biz_base.a.a.d(nVar, "new PddVideoEngine");
        this.aJ = i2;
    }

    private void aW() {
        com.xunmeng.pdd_av_foundation.playcontrol.control.d dVar;
        long elapsedRealtime = SystemClock.elapsedRealtime();
        if (s) {
            dVar = new com.xunmeng.pdd_av_foundation.playcontrol.control.d(NewBaseApplication.getContext(), true);
        } else {
            dVar = new com.xunmeng.pdd_av_foundation.playcontrol.control.d(NewBaseApplication.getContext());
        }
        if (p.g(com.xunmeng.pinduoduo.pddplaycontrol.a.c())) {
            this.u = new n(dVar);
        } else {
            this.u = dVar;
        }
        com.xunmeng.pdd_av_foundation.biz_base.a.n nVar = this.h;
        com.xunmeng.pdd_av_foundation.biz_base.a.a.j(nVar, "createController " + com.xunmeng.pinduoduo.aop_defensor.l.q(dVar));
        if (m && aP) {
            aP = false;
            aX("play_controller_first_create", SystemClock.elapsedRealtime() - elapsedRealtime);
        }
        aY(this.u);
    }

    public void A(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        k kVar = new k();
        ArrayList arrayList = new ArrayList();
        BitStream.Builder builder = new BitStream.Builder();
        builder.setDefaultStream(true);
        builder.setPlayUrl(str);
        arrayList.add(builder.build());
        kVar.g(arrayList);
        this.au = new j(kVar);
    }

    public void al(int i2) {
        long elapsedRealtime = SystemClock.elapsedRealtime();
        if (this.u != null) {
            if (i.e()) {
                com.xunmeng.pdd_av_foundation.playcontrol.data.c cVar = new com.xunmeng.pdd_av_foundation.playcontrol.data.c();
                cVar.c("int32_set_render_type", 5);
                this.u.B(1015, cVar);
                com.xunmeng.pdd_av_foundation.biz_base.a.a.d(this.h, "setRenderType 5");
            } else {
                com.xunmeng.pdd_av_foundation.playcontrol.data.c cVar2 = new com.xunmeng.pdd_av_foundation.playcontrol.data.c();
                cVar2.c("int32_set_render_type", i2);
                this.u.B(1015, cVar2);
                com.xunmeng.pdd_av_foundation.biz_base.a.n nVar = this.h;
                com.xunmeng.pdd_av_foundation.biz_base.a.a.d(nVar, "setRenderType " + i2);
            }
        }
        if (m && aR) {
            aR = false;
            aX("play_controller_first_set_render_type", SystemClock.elapsedRealtime() - elapsedRealtime);
        }
    }

    public void Q(int i2) {
        this.aN = i2;
    }

    public void R(String str) {
        this.aO = str;
    }

    public void S(int i2) {
        this.aD = i2;
    }

    public void w(boolean z) {
        this.aL = z;
    }

    public int ak() {
        return this.v;
    }

    @Override // com.xunmeng.pinduoduo.pddplaycontrol.b.a
    public m b() {
        return this.aG;
    }

    @Override // com.xunmeng.pinduoduo.pddplaycontrol.b.a
    public IPlayController c() {
        return this.u;
    }
}
