package com.xunmeng.pinduoduo.effect.effect_ui.filter;

import android.content.Context;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.widget.FrameLayout;
import com.xunmeng.effect_core_api.foundation.o;
import com.xunmeng.pdd_av_foundation.gift_player_core.config.GiftEffectInfo;
import com.xunmeng.pdd_av_foundation.pdd_live_push.config.VideoResolutionLevel;
import com.xunmeng.pinduoduo.aop_defensor.p;
import com.xunmeng.pinduoduo.effect.base.api.support.def.EffectBiz;
import com.xunmeng.pinduoduo.effect.e_component.utils.Suppliers;
import com.xunmeng.pinduoduo.effect.effect_ui.api.filter.ErrorCode;
import com.xunmeng.pinduoduo.effect.effect_ui.filter.constant.PreviewStatus;
import com.xunmeng.pinduoduo.effect.effect_ui.filter.utils.FilterPreviewStage;
import com.xunmeng.pinduoduo.effect.effect_ui.filter.utils.GiftEffectViewContainer;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class EffectFilterView extends FrameLayout implements com.xunmeng.pdd_av_foundation.gift_player_core.c.a {
    private static ConcurrentHashMap<Long, com.xunmeng.pinduoduo.effect.effect_ui.filter.b.a> R = new ConcurrentHashMap<>();
    private long A;
    private final com.xunmeng.pinduoduo.effect.e_component.utils.i<Integer> B;
    private long C;
    private AtomicBoolean D;
    private com.xunmeng.pinduoduo.effect.effect_ui.filter.a.a E;
    private GiftEffectViewContainer F;
    private final com.xunmeng.pinduoduo.effectservice.service.b G;
    private AtomicBoolean N;
    private AtomicReference<FilterPreviewStage> O;
    private AtomicReference<String> P;
    private AtomicReference<PreviewStatus> Q;
    private com.xunmeng.pdd_av_foundation.chris_api.f.a S;
    private AtomicBoolean T;
    private com.xunmeng.pinduoduo.effectservice.c.f U;
    private Context V;
    private AttributeSet W;
    private final int aa;
    private final int ab;
    private final Runnable ac;
    private final String y;
    private String z;

    public EffectFilterView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    private void ae(long j, final long j2) {
        this.U = new com.xunmeng.pinduoduo.effectservice.c.f() { // from class: com.xunmeng.pinduoduo.effect.effect_ui.filter.EffectFilterView.2
            @Override // com.xunmeng.pinduoduo.effectservice.c.f
            public void onDownLoadFailed(String str, int i) {
                com.xunmeng.effect_core_api.foundation.d.a().LOG().f(EffectFilterView.this.y, "onDownLoadFailed: %s, errorCode:%s", str, Integer.valueOf(i));
                EffectFilterView.this.ah(j2, i);
            }

            @Override // com.xunmeng.pinduoduo.effectservice.c.f
            public void onDownLoadSucc(String str, String str2) {
                com.xunmeng.effect_core_api.foundation.d.a().LOG().f(EffectFilterView.this.y, "onDownLoadSucc url: %s, localPath:%s", str, str2);
                HashMap<String, String> a2 = com.xunmeng.pinduoduo.effect.effect_ui.filter.utils.a.a(str2);
                String str3 = (String) com.xunmeng.pinduoduo.aop_defensor.l.L(a2, "video");
                String str4 = (String) com.xunmeng.pinduoduo.aop_defensor.l.L(a2, "vshader");
                String str5 = (String) com.xunmeng.pinduoduo.aop_defensor.l.L(a2, "fshader");
                if (TextUtils.isEmpty(str3)) {
                    com.xunmeng.effect_core_api.foundation.d.a().LOG().j(EffectFilterView.this.y, "onDownLoadSucc but filterPath is invalid ");
                    EffectFilterView.this.ah(j2, ErrorCode.RESOURCE_DOWNLOAD_ERROR.getCode());
                    return;
                }
                com.xunmeng.pinduoduo.aop_defensor.l.J(EffectFilterView.R, Long.valueOf(j2), new com.xunmeng.pinduoduo.effect.effect_ui.filter.b.a(str3, str4, str5));
                EffectFilterView.this.af(j2, str3, str4, str5);
            }

            @Override // com.xunmeng.pinduoduo.effectservice.c.f
            public void onHitCache() {
                com.xunmeng.effect_core_api.foundation.d.a().LOG().e(EffectFilterView.this.y, "onHitCache");
                EffectFilterView.this.D.set(true);
            }

            @Override // com.xunmeng.pinduoduo.effectservice.c.f
            public void onProgress(String str, int i) {
                com.xunmeng.effect_core_api.foundation.d.a().LOG().f(EffectFilterView.this.y, "onProgress: %s, onProgress:%s", str, Integer.valueOf(i));
            }

            @Override // com.xunmeng.pinduoduo.effectservice.c.f
            public void onDownLoadSucc(com.xunmeng.pinduoduo.effectservice.entity.a aVar) {
                com.xunmeng.pinduoduo.effectservice.c.g.a(this, aVar);
            }
        };
        this.G.loadEffectFilterById(j, j2, p.b(this.B.get()), this.U);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void af(final long j, String str, final String str2, final String str3) {
        if (this.O.get() != null) {
            this.O.get().downloadResultTime = System.currentTimeMillis();
        }
        this.P.set(str);
        ao(new Runnable(this, str2, str3, j) { // from class: com.xunmeng.pinduoduo.effect.effect_ui.filter.f

            /* renamed from: a  reason: collision with root package name */
            private final EffectFilterView f14434a;
            private final String b;
            private final String c;
            private final long d;

            @Override // java.lang.Runnable
            public void run() {
                this.f14434a.n(this.b, this.c, this.d);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f14434a = this;
                this.b = str2;
                this.c = str3;
                this.d = j;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ah(long j, int i) {
        FilterPreviewStage filterPreviewStage = this.O.get();
        if (filterPreviewStage != null) {
            filterPreviewStage.material_id = j;
            filterPreviewStage.downloadResultTime = System.currentTimeMillis();
            filterPreviewStage.net_error_code = i;
        }
        an(ErrorCode.RESOURCE_DOWNLOAD_ERROR);
    }

    private void ai() {
        FilterPreviewStage filterPreviewStage = this.O.get();
        if (filterPreviewStage == null) {
            filterPreviewStage = new FilterPreviewStage(null);
            filterPreviewStage.event_id = "effect_filter";
            filterPreviewStage.group_type = "play";
        }
        filterPreviewStage.biz_type = this.z;
        filterPreviewStage.status = "INIT";
        filterPreviewStage.startTime = System.currentTimeMillis();
        this.O.set(filterPreviewStage);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: aj */
    public void o() {
        if (TextUtils.isEmpty(this.P.get())) {
            com.xunmeng.effect_core_api.foundation.d.a().LOG().j(this.y, "filterPath is null");
            an(ErrorCode.RESOURCE_DOWNLOAD_ERROR);
        } else if (!this.N.get()) {
            com.xunmeng.effect_core_api.foundation.d.a().LOG().g(this.y, "shouldPlay is false");
            an(ErrorCode.RESOURCE_PLAY_CANCEL);
        } else {
            m();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void g(ErrorCode errorCode) {
        com.xunmeng.pinduoduo.effect.effect_ui.filter.a.a aVar = this.E;
        if (aVar != null) {
            aVar.i(this.C, errorCode);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void h() {
        com.xunmeng.pinduoduo.effect.effect_ui.filter.a.a aVar = this.E;
        if (aVar != null) {
            aVar.h(this.C);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void i() {
        GiftEffectViewContainer giftEffectViewContainer = this.F;
        if (giftEffectViewContainer != null) {
            giftEffectViewContainer.c();
            this.F.f();
        }
        ao(new Runnable(this) { // from class: com.xunmeng.pinduoduo.effect.effect_ui.filter.c

            /* renamed from: a  reason: collision with root package name */
            private final EffectFilterView f14431a;

            @Override // java.lang.Runnable
            public void run() {
                this.f14431a.j();
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f14431a = this;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void k() {
        GiftEffectViewContainer giftEffectViewContainer = this.F;
        if (giftEffectViewContainer != null) {
            giftEffectViewContainer.e();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void l() {
        GiftEffectViewContainer giftEffectViewContainer = this.F;
        if (giftEffectViewContainer != null) {
            giftEffectViewContainer.c();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void n(String str, String str2, long j) {
        if (this.O.get() != null) {
            this.O.get().addViewStartTime = System.currentTimeMillis();
        }
        ag(str, str2);
        if (this.O.get() != null) {
            this.O.get().addViewEndTime = System.currentTimeMillis();
        }
        com.xunmeng.pinduoduo.effect.effect_ui.filter.a.a aVar = this.E;
        if (aVar != null) {
            aVar.g(j);
        }
        ap(new Runnable(this) { // from class: com.xunmeng.pinduoduo.effect.effect_ui.filter.d

            /* renamed from: a  reason: collision with root package name */
            private final EffectFilterView f14432a;

            @Override // java.lang.Runnable
            public void run() {
                this.f14432a.o();
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f14432a = this;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void p(long j, long j2) {
        com.xunmeng.pdd_av_foundation.chris_api.f.a aVar = this.S;
        if (aVar != null && !aVar.b(this.z)) {
            com.xunmeng.effect_core_api.foundation.d.a().LOG().j(this.y, "android version limit");
            an(ErrorCode.ANDROID_VERSION_LIMIT);
            return;
        }
        long j3 = this.C;
        if (j3 >= 0 && com.xunmeng.pinduoduo.aop_defensor.l.g(R, Long.valueOf(j3)) != null && this.Q.get() == PreviewStatus.PLAYING) {
            com.xunmeng.effect_core_api.foundation.d.a().LOG().f(this.y, "current filter is playing, tabId=%s, materialId=%s", Long.valueOf(j), Long.valueOf(j2));
            am();
        } else if (j > 0 && j2 > 0) {
            com.xunmeng.pinduoduo.effectservice.service.b bVar = this.G;
            if (bVar != null) {
                bVar.removeListener(this.U);
            }
            this.N.set(true);
            this.Q.set(PreviewStatus.DOWNLOADING);
            com.xunmeng.pinduoduo.effect.effect_ui.filter.b.a aVar2 = (com.xunmeng.pinduoduo.effect.effect_ui.filter.b.a) com.xunmeng.pinduoduo.aop_defensor.l.g(R, Long.valueOf(this.C));
            if (aVar2 != null) {
                com.xunmeng.effect_core_api.foundation.d.a().LOG().e(this.y, "material path is already exist");
                af(j2, aVar2.a(), aVar2.c(), aVar2.b());
                return;
            }
            ae(j, j2);
        } else {
            com.xunmeng.effect_core_api.foundation.d.a().LOG().j(this.y, "invalid input");
            an(ErrorCode.INVALID_RESOURCE_ERROR);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void q() {
        this.B.get();
    }

    public EffectFilterView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.y = com.xunmeng.pinduoduo.effect.effect_ui.font.utils.b.a("EffectFilterView_" + com.xunmeng.pinduoduo.aop_defensor.l.q(this));
        this.z = "UnKnown";
        this.B = Suppliers.a(a.f14429a);
        this.D = new AtomicBoolean(false);
        this.G = com.xunmeng.pinduoduo.effectserivce_plugin.legacy.a.b();
        this.N = new AtomicBoolean(false);
        this.O = new AtomicReference<>(null);
        this.P = new AtomicReference<>(com.pushsdk.a.d);
        this.Q = new AtomicReference<>(PreviewStatus.INIT);
        this.T = new AtomicBoolean(false);
        this.aa = 70056;
        this.ab = VideoResolutionLevel.DEFAULT_MAX_HARD_ENCODE_KBPS;
        this.ac = new Runnable() { // from class: com.xunmeng.pinduoduo.effect.effect_ui.filter.EffectFilterView.1
            @Override // java.lang.Runnable
            public void run() {
                com.xunmeng.effect_core_api.foundation.d.a().LOG().e(EffectFilterView.this.y, "onFirstFrameTimeOutReportRunnable run() called");
                HashMap hashMap = new HashMap();
                com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "eType", "onFirstFrameTimeOut");
                HashMap hashMap2 = new HashMap();
                HashMap hashMap3 = new HashMap();
                com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap3, "effectPath", (String) EffectFilterView.this.P.get());
                com.xunmeng.effect_core_api.foundation.d.a().PMM().b(70056, hashMap, hashMap3, hashMap2, new HashMap());
            }
        };
        ad(context, attributeSet);
        ag(null, null);
    }

    private void ad(Context context, AttributeSet attributeSet) {
        com.xunmeng.effect_core_api.foundation.d.a().LOG().e(this.y, "init");
        this.V = context;
        this.W = attributeSet;
        this.S = com.xunmeng.pdd_av_foundation.chris_api.b.f3546a.createEffectPermission(this.y);
        this.G.initService();
        com.xunmeng.effect_core_api.foundation.d.a().THREAD().b().a(new Runnable(this) { // from class: com.xunmeng.pinduoduo.effect.effect_ui.filter.b

            /* renamed from: a  reason: collision with root package name */
            private final EffectFilterView f14430a;

            @Override // java.lang.Runnable
            public void run() {
                this.f14430a.q();
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f14430a = this;
            }
        }, "EffectFilterView#initViewData");
    }

    private void ag(String str, String str2) {
        boolean z;
        GiftEffectViewContainer giftEffectViewContainer;
        com.xunmeng.effect_core_api.foundation.d.a().LOG().e(this.y, "addGiftView() called");
        com.xunmeng.pdd_av_foundation.chris_api.f.a aVar = this.S;
        if (aVar != null && !aVar.b(this.z)) {
            com.xunmeng.effect_core_api.foundation.d.a().LOG().g(this.y, "rom is too old, forbid addGiftView!");
            return;
        }
        boolean z2 = true;
        if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
            z = true;
        } else {
            z = false;
        }
        GiftEffectViewContainer giftEffectViewContainer2 = this.F;
        if (giftEffectViewContainer2 == null || ((!p.g((Boolean) giftEffectViewContainer2.getTag()) || z) && (p.g((Boolean) this.F.getTag()) || !z))) {
            z2 = false;
        }
        m mVar = null;
        if (z2 && (giftEffectViewContainer = this.F) != null) {
            giftEffectViewContainer.a();
            removeAllViews();
            this.F = null;
        }
        if (this.F == null) {
            if (z) {
                mVar = new m(str, str2);
            }
            GiftEffectViewContainer giftEffectViewContainer3 = new GiftEffectViewContainer(this.V, this.W, mVar);
            this.F = giftEffectViewContainer3;
            giftEffectViewContainer3.setTag(Boolean.valueOf(z));
            this.F.setOnPlayerStateListener(this);
            addView(this.F, -1, -1);
            this.F.setVisibility(0);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: ak */
    public void m() {
        com.xunmeng.effect_core_api.foundation.d.a().LOG().e(this.y, "do start");
        if (this.Q.get() == PreviewStatus.PLAYING) {
            com.xunmeng.effect_core_api.foundation.d.a().LOG().g(this.y, "already start");
            return;
        }
        this.N.set(true);
        this.Q.set(PreviewStatus.PLAYING);
        if (this.O.get() != null) {
            this.O.get().playStartTime = System.currentTimeMillis();
        }
        if (!TextUtils.isEmpty(this.P.get()) && this.F != null) {
            al();
            this.F.b(this.P.get());
        }
    }

    private void al() {
        com.xunmeng.effect_core_api.foundation.d.a().LOG().e(this.y, "postTimeoutReportTask() called");
        aq();
        com.xunmeng.effect_core_api.foundation.d.a().HANDLER_FACTORY().b().postDelayed("GiftEffectViewContainer#OnFirstFrameTimeoutReport", this.ac, 2000L);
    }

    private void am() {
        com.xunmeng.effect_core_api.foundation.d.a().LOG().e(this.y, "handleSuccess");
        ao(new Runnable(this) { // from class: com.xunmeng.pinduoduo.effect.effect_ui.filter.k

            /* renamed from: a  reason: collision with root package name */
            private final EffectFilterView f14439a;

            @Override // java.lang.Runnable
            public void run() {
                this.f14439a.h();
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f14439a = this;
            }
        });
        FilterPreviewStage filterPreviewStage = this.O.get();
        this.O.set(null);
        if (filterPreviewStage != null) {
            filterPreviewStage.playResultTime = System.currentTimeMillis();
            filterPreviewStage.status = "SUCCESS";
            filterPreviewStage.downloadHitCache = this.D.get();
            com.xunmeng.effect_core_api.foundation.d.a().LOG().f(this.y, "do report success:%s", filterPreviewStage);
            filterPreviewStage.reportFirstTime(false);
        }
    }

    private void an(final ErrorCode errorCode) {
        String str;
        com.xunmeng.effect_core_api.foundation.d.a().LOG().f(this.y, "handleError: %s", errorCode);
        this.Q.set(PreviewStatus.STOP);
        ao(new Runnable(this, errorCode) { // from class: com.xunmeng.pinduoduo.effect.effect_ui.filter.l

            /* renamed from: a  reason: collision with root package name */
            private final EffectFilterView f14440a;
            private final ErrorCode b;

            @Override // java.lang.Runnable
            public void run() {
                this.f14440a.g(this.b);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f14440a = this;
                this.b = errorCode;
            }
        });
        FilterPreviewStage filterPreviewStage = this.O.get();
        this.O.set(null);
        if (filterPreviewStage != null) {
            if (errorCode == ErrorCode.RESOURCE_PLAY_CANCEL) {
                str = "CANCEL";
            } else {
                str = "FAIL";
            }
            filterPreviewStage.status = str;
            filterPreviewStage.playResultTime = System.currentTimeMillis();
            filterPreviewStage.error_code = errorCode.getCode();
            filterPreviewStage.downloadHitCache = this.D.get();
            filterPreviewStage.error_message = errorCode.getErrorMsg();
            filterPreviewStage.sub_error_code = errorCode.getSubErrorCode();
            com.xunmeng.effect_core_api.foundation.d.a().LOG().f(this.y, "do report error:%s", filterPreviewStage);
            filterPreviewStage.reportFirstTime(false);
        }
    }

    private void ao(Runnable runnable) {
        com.xunmeng.effect_core_api.foundation.d.a().THREAD().c().a(runnable, "EffectFilterView#RunOnUIThread");
    }

    private void ap(Runnable runnable) {
        com.xunmeng.effect_core_api.foundation.d.a().THREAD().b().a(runnable, "EffectFilterView#RunOnIOThread");
    }

    private void aq() {
        com.xunmeng.effect_core_api.foundation.d.a().LOG().e(this.y, "removeTimeoutReportTask() called");
        com.xunmeng.effect_core_api.foundation.d.a().HANDLER_FACTORY().b().removeCallbacks(this.ac);
    }

    @Override // com.xunmeng.pdd_av_foundation.gift_player_core.c.a
    public void I() {
        com.xunmeng.effect_core_api.foundation.d.a().LOG().e(this.y, "onPrepared() called");
    }

    @Override // com.xunmeng.pdd_av_foundation.gift_player_core.c.a
    public void J() {
        com.xunmeng.effect_core_api.foundation.d.a().LOG().e(this.y, "onFirstFrame() called");
        this.T.set(true);
        am();
        aq();
    }

    @Override // com.xunmeng.pdd_av_foundation.gift_player_core.c.a
    public void K() {
        com.xunmeng.effect_core_api.foundation.d.a().LOG().e(this.y, "onCompletion() called");
    }

    @Override // com.xunmeng.pdd_av_foundation.gift_player_core.c.a
    public void L(int i, int i2, String str) {
        ErrorCode errorCode;
        ErrorCode errorCode2;
        o LOG = com.xunmeng.effect_core_api.foundation.d.a().LOG();
        String str2 = this.y;
        LOG.j(str2, "onError() called with: errorCode = [" + i + "], extra = [" + i2 + "], errorMsg = [" + str + "]");
        boolean z = false;
        this.N.set(false);
        this.T.set(true);
        if (this.Q.get().ordinal() >= PreviewStatus.PAUSE.ordinal()) {
            z = true;
        }
        if (z) {
            errorCode = ErrorCode.RESOURCE_PLAY_CANCEL;
        } else {
            errorCode = ErrorCode.RESOURCE_PLAY_ERROR;
        }
        errorCode.setSubErrorCode(i);
        if (z) {
            errorCode2 = ErrorCode.RESOURCE_PLAY_CANCEL;
        } else {
            errorCode2 = ErrorCode.RESOURCE_PLAY_ERROR;
        }
        an(errorCode2);
        aq();
    }

    public void a(String str) {
        ai();
        com.xunmeng.effect_core_api.foundation.d.a().LOG().f(this.y, "play(materialJson) materialJson=%s", str);
        com.xunmeng.pinduoduo.effect.effect_ui.filter.a.a aVar = this.E;
        if (aVar != null) {
            aVar.a();
        }
        long[] a2 = com.xunmeng.pinduoduo.effect.effect_ui.api.filter.a.a(str);
        if (a2 != null && a2.length >= 2) {
            this.A = com.xunmeng.pinduoduo.aop_defensor.l.c(a2, 0);
            long c = com.xunmeng.pinduoduo.aop_defensor.l.c(a2, 1);
            this.C = c;
            b(this.A, c);
            return;
        }
        com.xunmeng.effect_core_api.foundation.d.a().LOG().k(this.y, "play() params invalid materialJson=%s", str);
        an(ErrorCode.INVALID_RESOURCE_ERROR);
    }

    public void b(final long j, final long j2) {
        com.xunmeng.effect_core_api.foundation.d.a().LOG().f(this.y, "play(tabId,materialId) tabId=%s, materialId=%s", Long.valueOf(j), Long.valueOf(j2));
        this.A = j;
        this.C = j2;
        com.xunmeng.pinduoduo.effect.effect_ui.filter.a.a aVar = this.E;
        if (aVar != null) {
            aVar.a();
        }
        ai();
        if (this.O.get() != null) {
            this.O.get().tab_id = this.A;
            this.O.get().material_id = this.C;
        }
        ap(new Runnable(this, j, j2) { // from class: com.xunmeng.pinduoduo.effect.effect_ui.filter.e

            /* renamed from: a  reason: collision with root package name */
            private final EffectFilterView f14433a;
            private final long b;
            private final long c;

            @Override // java.lang.Runnable
            public void run() {
                this.f14433a.p(this.b, this.c);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f14433a = this;
                this.b = j;
                this.c = j2;
            }
        });
    }

    public void c() {
        com.xunmeng.effect_core_api.foundation.d.a().LOG().e(this.y, "resume");
        if (this.A > 0 && this.C > 0) {
            this.N.set(true);
            if (this.Q.get() == PreviewStatus.PLAYING) {
                com.xunmeng.effect_core_api.foundation.d.a().LOG().f(this.y, "needn't handle resume(), status:%s", this.Q.get());
                return;
            }
            GiftEffectViewContainer giftEffectViewContainer = this.F;
            if (giftEffectViewContainer != null) {
                giftEffectViewContainer.setVisibility(0);
            }
            ap(new Runnable(this) { // from class: com.xunmeng.pinduoduo.effect.effect_ui.filter.g

                /* renamed from: a  reason: collision with root package name */
                private final EffectFilterView f14435a;

                @Override // java.lang.Runnable
                public void run() {
                    this.f14435a.m();
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f14435a = this;
                }
            });
            return;
        }
        com.xunmeng.effect_core_api.foundation.d.a().LOG().g(this.y, "invalid input");
    }

    public void d() {
        com.xunmeng.effect_core_api.foundation.d.a().LOG().e(this.y, "pause");
        this.N.set(false);
        if (this.Q.get().ordinal() >= PreviewStatus.PLAYING.ordinal() && this.Q.get().ordinal() < PreviewStatus.PAUSE.ordinal()) {
            this.Q.set(PreviewStatus.PAUSE);
            ap(new Runnable(this) { // from class: com.xunmeng.pinduoduo.effect.effect_ui.filter.h

                /* renamed from: a  reason: collision with root package name */
                private final EffectFilterView f14436a;

                @Override // java.lang.Runnable
                public void run() {
                    this.f14436a.l();
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f14436a = this;
                }
            });
            if (!this.T.get()) {
                an(ErrorCode.RESOURCE_PLAY_CANCEL);
                return;
            }
            return;
        }
        com.xunmeng.effect_core_api.foundation.d.a().LOG().f(this.y, "needn't handle pause(), status:%s", this.Q.get());
        this.Q.set(PreviewStatus.PAUSE);
    }

    public void e() {
        com.xunmeng.effect_core_api.foundation.d.a().LOG().e(this.y, "clear");
        this.N.set(false);
        if (this.Q.get().ordinal() >= PreviewStatus.PAUSE.ordinal()) {
            com.xunmeng.effect_core_api.foundation.d.a().LOG().e(this.y, "clear with already pause");
            return;
        }
        this.Q.set(PreviewStatus.PAUSE);
        ap(new Runnable(this) { // from class: com.xunmeng.pinduoduo.effect.effect_ui.filter.i

            /* renamed from: a  reason: collision with root package name */
            private final EffectFilterView f14437a;

            @Override // java.lang.Runnable
            public void run() {
                this.f14437a.k();
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f14437a = this;
            }
        });
    }

    public void f() {
        com.xunmeng.effect_core_api.foundation.d.a().LOG().e(this.y, com.pushsdk.a.c);
        this.N.set(false);
        this.Q.set(PreviewStatus.STOP);
        ap(new Runnable(this) { // from class: com.xunmeng.pinduoduo.effect.effect_ui.filter.j

            /* renamed from: a  reason: collision with root package name */
            private final EffectFilterView f14438a;

            @Override // java.lang.Runnable
            public void run() {
                this.f14438a.i();
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f14438a = this;
            }
        });
        if (!this.T.get()) {
            an(ErrorCode.RESOURCE_PLAY_CANCEL);
        }
        this.G.stopService();
        com.xunmeng.pinduoduo.effect.effect_ui.filter.a.a aVar = this.E;
        if (aVar != null) {
            aVar.b();
        }
    }

    public void setBizType(String str) {
        com.xunmeng.effect_core_api.foundation.d.a().LOG().f(this.y, "setBizType=%s", str);
        this.z = str;
        GiftEffectViewContainer giftEffectViewContainer = this.F;
        if (giftEffectViewContainer != null) {
            giftEffectViewContainer.setGiftPlayerBizId(EffectBiz.e(str));
        }
    }

    public void setEffectListener(com.xunmeng.pinduoduo.effect.effect_ui.api.filter.b bVar) {
        com.xunmeng.effect_core_api.foundation.d.a().LOG().f(this.y, "setEffectListener:%s", bVar);
        this.E = new com.xunmeng.pinduoduo.effect.effect_ui.filter.a.a(bVar);
    }

    @Override // com.xunmeng.pdd_av_foundation.gift_player_core.c.a
    public void H(GiftEffectInfo giftEffectInfo) {
        com.xunmeng.pdd_av_foundation.gift_player_core.c.b.a(this, giftEffectInfo);
    }

    @Override // com.xunmeng.pdd_av_foundation.gift_player_core.c.a
    public void M(Map map) {
        com.xunmeng.pdd_av_foundation.gift_player_core.c.b.b(this, map);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void j() {
        removeAllViews();
    }
}
