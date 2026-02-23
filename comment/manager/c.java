package com.xunmeng.pinduoduo.comment.manager;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.content.Context;
import android.support.v4.app.FragmentActivity;
import android.support.v4.view.ViewPager;
import android.text.TextUtils;
import android.util.Log;
import android.util.Pair;
import android.view.View;
import android.widget.TextView;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.android_ui.tablayout.TabLayout;
import com.xunmeng.core.log.Logger;
import com.xunmeng.core.track.ITracker;
import com.xunmeng.pdd_av_foundation.androidcamera.IEffectManager;
import com.xunmeng.pdd_av_foundation.androidcamera.IRealFaceDetect;
import com.xunmeng.pdd_av_foundation.androidcamera.callback.IEffectCallback;
import com.xunmeng.pinduoduo.base.widget.loading.LoadingViewHolder;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.comment.manager.b;
import com.xunmeng.pinduoduo.comment.manager.c;
import com.xunmeng.pinduoduo.comment.model.CommentCameraViewModel;
import com.xunmeng.pinduoduo.comment.model.h;
import com.xunmeng.pinduoduo.comment.view.VisibilityConstraintLayout;
import com.xunmeng.pinduoduo.comment.widget.DynamicEffectTabLayout;
import com.xunmeng.pinduoduo.comment_base.d.b.a;
import com.xunmeng.pinduoduo.comment_base.d.b.b;
import com.xunmeng.pinduoduo.effect.base.api.support.def.EffectBiz;
import com.xunmeng.pinduoduo.effectservice.c.f;
import com.xunmeng.pinduoduo.effectservice.entity.VideoEffectData;
import com.xunmeng.pinduoduo.effectservice.entity.VideoEffectTabData;
import com.xunmeng.pinduoduo.effectservice.entity.VideoEffectTabResult;
import com.xunmeng.pinduoduo.threadpool.PddHandler;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;
import com.xunmeng.pinduoduo.util.x;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class c implements View.OnClickListener, TabLayout.b, IRealFaceDetect, com.xunmeng.pdd_av_foundation.androidcamera.f.b, b.InterfaceC0585b, com.xunmeng.pinduoduo.comment_base.d.a.b {
    private static final int ac = ScreenUtil.dip2px(280.0f);
    private static final int ad = ScreenUtil.dip2px(42.0f);
    private static final int ae = ScreenUtil.dip2px(6.0f);
    private ViewPager af;
    private DynamicEffectTabLayout ag;
    private View ah;
    private LoadingViewHolder ai;
    private View aj;
    private final n ak;
    private a.C0594a al;
    private Pair<a.C0594a, com.xunmeng.pinduoduo.comment_base.d.b.b> am;
    private String an;
    private int ao;
    private com.xunmeng.pinduoduo.comment.model.h ap;
    private volatile boolean aq;
    private boolean ar;
    private com.xunmeng.pinduoduo.comment.j.h as;
    private final View.OnClickListener at;
    private boolean au;
    public Context c;
    public VisibilityConstraintLayout d;
    public final View e;
    public TextView f;
    public com.xunmeng.pinduoduo.comment.a.c g;
    public final PddHandler h = ThreadPool.getInstance().newMainHandler(ThreadBiz.Comment);
    public final com.xunmeng.pinduoduo.effectservice.service.b i;
    public final com.xunmeng.pdd_av_foundation.chris_api.h j;
    public List<h.b> k;
    public com.xunmeng.pinduoduo.comment_base.d.b.b l;
    public final a m;
    public List<a.C0594a> n;
    public boolean o;
    public boolean p;
    public boolean q;
    public boolean r;
    public boolean s;
    public boolean t;
    public final IEffectManager u;
    public CommentCameraViewModel v;
    public boolean w;
    public com.xunmeng.pinduoduo.comment.utils.c x;
    public final boolean y;

    /* compiled from: Pdd */
    /* renamed from: com.xunmeng.pinduoduo.comment.manager.c$5  reason: invalid class name */
    /* loaded from: classes4.dex */
    public class AnonymousClass5 implements IEffectCallback {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ com.xunmeng.pinduoduo.comment_base.d.b.b f13630a;

        AnonymousClass5(com.xunmeng.pinduoduo.comment_base.d.b.b bVar) {
            this.f13630a = bVar;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public final /* synthetic */ void c() {
            if (c.this.s && c.this.m != null && !c.this.x.p()) {
                c.this.m.bP();
                c.this.s = false;
            }
        }

        @Override // com.xunmeng.pdd_av_foundation.androidcamera.callback.IEffectCallback
        public void onEffectJsonPrepare(boolean z, String str) {
            PLog.logI("DynamicEffectHolder", "onEffectJsonPrepare.result:" + z + ", path:" + str, "0");
        }

        @Override // com.xunmeng.pdd_av_foundation.androidcamera.callback.IEffectCallback
        public void onEffectPrepare(boolean z, String str) {
            PLog.logI("DynamicEffectHolder", "onEffectPrepare.result:" + z + ", path:" + str, "0");
            if (!x.a(c.this.c)) {
                return;
            }
            if (z || !c.this.u.checkEffectRequireFace()) {
                if (c.this.m != null) {
                    c.this.m.bM(true);
                }
                if (c.this.u != null && c.this.u.checkEffectRequireFace()) {
                    ThreadPool.getInstance().uiTask(ThreadBiz.Comment, "DynamicEffectHolder#setEffect#onEffectPrepare", new Runnable(this) { // from class: com.xunmeng.pinduoduo.comment.manager.k

                        /* renamed from: a  reason: collision with root package name */
                        private final c.AnonymousClass5 f13641a;

                        @Override // java.lang.Runnable
                        public void run() {
                            this.f13641a.c();
                        }

                        /* JADX INFO: Access modifiers changed from: package-private */
                        {
                            this.f13641a = this;
                        }
                    });
                }
                if (c.this.m != null) {
                    c.this.m.bN(this.f13630a);
                }
            }
            if (c.this.l != null) {
                c.this.l.c.d(z);
            }
            c.this.P();
            if (c.this.x.q() != null) {
                c.this.x.q().supportPreviewInteract(c.this.v.b().f13623a);
            }
        }

        @Override // com.xunmeng.pdd_av_foundation.androidcamera.callback.IEffectCallback
        public void onEffectStart(float f) {
            PLog.logI("DynamicEffectHolder", "onEffectStart with duration = " + f, "0");
            if (com.xunmeng.pinduoduo.comment.utils.a.F() && com.xunmeng.pinduoduo.util.a.c(c.this.c)) {
                return;
            }
            c.this.x.N();
        }

        @Override // com.xunmeng.pdd_av_foundation.androidcamera.callback.IEffectCallback
        public void onEffectStop() {
            PLog.logI(com.pushsdk.a.d, "\u0005\u00073aK", "0");
        }

        @Override // com.xunmeng.pdd_av_foundation.androidcamera.callback.IEffectCallback
        public void onEffectDisableCustomWhiten(boolean z) {
            com.xunmeng.pdd_av_foundation.androidcamera.callback.a.a(this, z);
        }
    }

    /* compiled from: Pdd */
    /* renamed from: com.xunmeng.pinduoduo.comment.manager.c$6  reason: invalid class name */
    /* loaded from: classes4.dex */
    public class AnonymousClass6 extends AnimatorListenerAdapter {
        AnonymousClass6() {
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public final /* synthetic */ void b() {
            if (c.this.f != null && c.this.f.getVisibility() == 0) {
                c.this.f.setAlpha(1.0f);
                c.this.f.animate().alpha(0.0f).setDuration(200L).setListener(new AnimatorListenerAdapter() { // from class: com.xunmeng.pinduoduo.comment.manager.c.6.1
                    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                    public void onAnimationEnd(Animator animator) {
                        super.onAnimationEnd(animator);
                        if (c.this.f != null) {
                            c.this.f.setVisibility(8);
                        }
                        c.this.r = false;
                    }
                }).start();
                Logger.logI(com.pushsdk.a.d, "\u0005\u00073aJ", "0");
            }
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            super.onAnimationEnd(animator);
            c.this.h.postDelayed("DynamicEffectHolder#showDynamicTips", new Runnable(this) { // from class: com.xunmeng.pinduoduo.comment.manager.l

                /* renamed from: a  reason: collision with root package name */
                private final c.AnonymousClass6 f13642a;

                @Override // java.lang.Runnable
                public void run() {
                    this.f13642a.b();
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f13642a = this;
                }
            }, 3000L);
        }
    }

    /* compiled from: Pdd */
    /* renamed from: com.xunmeng.pinduoduo.comment.manager.c$7  reason: invalid class name */
    /* loaded from: classes4.dex */
    public class AnonymousClass7 extends AnimatorListenerAdapter {
        AnonymousClass7() {
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public final /* synthetic */ void b() {
            if (c.this.e.getVisibility() == 0) {
                c.this.e.setAlpha(1.0f);
                c.this.e.animate().alpha(0.0f).setDuration(200L).setListener(new AnimatorListenerAdapter() { // from class: com.xunmeng.pinduoduo.comment.manager.c.7.1
                    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                    public void onAnimationEnd(Animator animator) {
                        super.onAnimationEnd(animator);
                        com.xunmeng.pinduoduo.aop_defensor.l.T(c.this.e, 8);
                    }
                }).start();
            }
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            super.onAnimationEnd(animator);
            c.this.h.postDelayed("DynamicEffectHolder#showFaceDetectionHintWithAnim", new Runnable(this) { // from class: com.xunmeng.pinduoduo.comment.manager.m

                /* renamed from: a  reason: collision with root package name */
                private final c.AnonymousClass7 f13643a;

                @Override // java.lang.Runnable
                public void run() {
                    this.f13643a.b();
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f13643a = this;
                }
            }, 3000L);
        }
    }

    /* compiled from: Pdd */
    /* loaded from: classes4.dex */
    public interface a {
        void bL();

        void bM(boolean z);

        void bN(com.xunmeng.pinduoduo.comment_base.d.b.b bVar);

        void bO();

        void bP();

        void bQ(List<a.C0594a> list, List<h.b> list2, int i);

        void bR();
    }

    public void L() {
        this.c = null;
        this.i.stopService();
        if (this.u != null && !TextUtils.isEmpty(this.an)) {
            this.u.removeStickerPath(this.an);
        }
        this.h.removeCallbacksAndMessages(null);
    }

    @Override // com.xunmeng.pinduoduo.comment.manager.b.InterfaceC0585b
    public void b(com.xunmeng.pinduoduo.comment.model.h hVar) {
        h.b d;
        this.p = true;
        this.k.clear();
        this.ap = hVar;
        List<h.b> list = this.k;
        if (this.t) {
            d = hVar.e();
        } else {
            d = hVar.d();
        }
        list.add(d);
        a aVar = this.m;
        if (aVar != null && this.o && this.p && !this.q) {
            this.q = true;
            aVar.bQ(this.n, this.k, this.t ? 1 : 0);
        }
    }

    @Override // com.xunmeng.pdd_av_foundation.androidcamera.IRealFaceDetect
    public void onFaceAppear() {
        this.aq = true;
        R();
        if (this.r && this.l != null) {
            ThreadPool.getInstance().uiTask(ThreadBiz.Comment, "DynamicEffectHolder#onFaceAppear", new Runnable(this) { // from class: com.xunmeng.pinduoduo.comment.manager.h

                /* renamed from: a  reason: collision with root package name */
                private final c f13638a;

                @Override // java.lang.Runnable
                public void run() {
                    this.f13638a.X();
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f13638a = this;
                }
            });
        }
    }

    @Override // com.xunmeng.pdd_av_foundation.androidcamera.IRealFaceDetect
    public void onFaceDisappear() {
        this.aq = false;
        PLog.logI(com.pushsdk.a.d, "\u0005\u00073aT", "0");
        P();
    }

    private void aw() {
        int i;
        Logger.logI(com.pushsdk.a.d, "\u0005\u00073aM", "0");
        int effectSdkVersion = com.xunmeng.pdd_av_foundation.chris_api.b.f3546a.getEffectSdkVersion();
        com.xunmeng.pinduoduo.effectservice.service.b bVar = this.i;
        if (this.w) {
            i = 29;
        } else {
            i = 23;
        }
        bVar.loadTabIdList(i, effectSdkVersion, 0L, new com.xunmeng.pinduoduo.effectservice.c.a<VideoEffectTabResult>() { // from class: com.xunmeng.pinduoduo.comment.manager.c.1
            @Override // com.xunmeng.pinduoduo.effectservice.c.a
            /* renamed from: b */
            public void onResponseSuccess(int i2, VideoEffectTabResult videoEffectTabResult) {
                int u;
                boolean z;
                String localResourcePath;
                if (!x.a(c.this.c)) {
                    return;
                }
                Object[] objArr = new Object[1];
                if (videoEffectTabResult == null) {
                    u = -1;
                } else {
                    u = com.xunmeng.pinduoduo.aop_defensor.l.u(videoEffectTabResult.getResult());
                }
                objArr[0] = Integer.valueOf(u);
                Logger.logI(com.pushsdk.a.d, "\u0005\u00073aP\u0005\u0007%d", "0", objArr);
                if (videoEffectTabResult != null && x.a(c.this.c)) {
                    List<VideoEffectTabData> result = videoEffectTabResult.getResult();
                    if (com.xunmeng.pinduoduo.aop_defensor.l.u(result) <= 0) {
                        c.this.d.setVisibility(8);
                        return;
                    }
                    c cVar = c.this;
                    if (com.xunmeng.pinduoduo.aop_defensor.l.u(result) != 1) {
                        z = true;
                    } else {
                        z = false;
                    }
                    cVar.B(z);
                    c.this.A(false);
                    if (!c.this.w) {
                        c.this.d.setVisibility(0);
                    }
                    ArrayList arrayList = new ArrayList(com.xunmeng.pinduoduo.aop_defensor.l.u(result));
                    Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(result);
                    while (V.hasNext()) {
                        VideoEffectTabData videoEffectTabData = (VideoEffectTabData) V.next();
                        a.C0594a c0594a = new a.C0594a();
                        ArrayList arrayList2 = new ArrayList();
                        Iterator V2 = com.xunmeng.pinduoduo.aop_defensor.l.V(videoEffectTabData.getMaterials());
                        while (V2.hasNext()) {
                            VideoEffectData videoEffectData = (VideoEffectData) V2.next();
                            com.xunmeng.pinduoduo.comment_base.d.b.b bVar2 = new com.xunmeng.pinduoduo.comment_base.d.b.b();
                            bVar2.s(videoEffectData.getTitle());
                            bVar2.r(String.valueOf(videoEffectData.getId()));
                            bVar2.u(videoEffectData.getIconUrl());
                            bVar2.v(videoEffectData.getResourceUrl());
                            bVar2.x(videoEffectData);
                            bVar2.e = c.this.j.i(videoEffectData);
                            bVar2.w(videoEffectData.getFileFolder());
                            bVar2.t(String.valueOf(videoEffectData.getPasterType()));
                            if (!TextUtils.isEmpty(videoEffectData.effect_resource)) {
                                try {
                                    JSONObject jSONObject = com.xunmeng.pinduoduo.aop_defensor.k.a(videoEffectData.effect_resource).getJSONObject("tips");
                                    bVar2.f = jSONObject.getString("trigger");
                                    bVar2.g = jSONObject.getString("interact_method");
                                } catch (JSONException e) {
                                    Logger.logI("DynamicEffectHolder", Log.getStackTraceString(e), "0");
                                }
                            }
                            if (TextUtils.isEmpty(videoEffectData.getLocalResourcePath())) {
                                localResourcePath = null;
                            } else {
                                localResourcePath = videoEffectData.getLocalResourcePath();
                            }
                            bVar2.p(localResourcePath);
                            bVar2.q(new b.C0595b());
                            bVar2.x(videoEffectData);
                            arrayList2.add(bVar2);
                        }
                        c0594a.d = arrayList2;
                        c0594a.c = videoEffectTabData.title;
                        c0594a.b = String.valueOf(videoEffectTabData.tabId);
                        arrayList.add(c0594a);
                    }
                    if (!c.this.y) {
                        c.this.g.a(arrayList);
                    }
                    c.this.n.clear();
                    c.this.n.addAll(arrayList);
                    c.this.o = true;
                    if (c.this.m != null && c.this.o && c.this.p && !c.this.q) {
                        c.this.q = true;
                        c.this.m.bQ(arrayList, c.this.k, c.this.t ? 1 : 0);
                    }
                }
            }

            @Override // com.xunmeng.pinduoduo.effectservice.c.a
            public void onResponseError(int i2, String str) {
                c.this.A(true);
                if (c.this.m != null) {
                    c.this.m.bR();
                }
            }
        });
    }

    private void ay(String str) {
        Logger.logI("DynamicEffectHolder", "showDynamicTips.tips=" + str, "0");
        if (this.aq && this.f != null && !TextUtils.isEmpty(str)) {
            com.xunmeng.pinduoduo.comment_base.d.b.b bVar = this.l;
            if (bVar == null || bVar.h()) {
                if (this.e.getVisibility() == 0) {
                    com.xunmeng.pinduoduo.aop_defensor.l.T(this.e, 8);
                }
                this.f.setVisibility(0);
                this.f.setAlpha(0.0f);
                com.xunmeng.pinduoduo.aop_defensor.l.O(this.f, str);
                this.f.animate().alpha(1.0f).setDuration(200L).setListener(new AnonymousClass6()).start();
            }
        }
    }

    private void az() {
        Logger.logI(com.pushsdk.a.d, "\u0005\u00073bT", "0");
        com.xunmeng.pinduoduo.comment_base.d.b.b bVar = this.l;
        if (bVar != null && bVar.h()) {
            Q();
        }
        com.xunmeng.pinduoduo.aop_defensor.l.T(this.e, 0);
        this.e.setAlpha(0.0f);
        this.e.animate().alpha(1.0f).setDuration(200L).setListener(new AnonymousClass7()).start();
    }

    public void A(boolean z) {
        LoadingViewHolder loadingViewHolder = this.ai;
        if (loadingViewHolder != null) {
            loadingViewHolder.hideLoading();
            if (z) {
                com.xunmeng.pinduoduo.aop_defensor.l.T(this.aj, 0);
            }
        }
    }

    public void B(boolean z) {
        int i;
        int i2;
        DynamicEffectTabLayout dynamicEffectTabLayout = this.ag;
        int i3 = 8;
        if (z) {
            i = 0;
        } else {
            i = 8;
        }
        dynamicEffectTabLayout.setVisibility(i);
        View view = this.ah;
        if (z) {
            i3 = 0;
        }
        com.xunmeng.pinduoduo.aop_defensor.l.T(view, i3);
        this.af.setPadding(0, 0, 0, 0);
        if (z) {
            i2 = ac;
        } else {
            i2 = (ac - ad) + ae;
        }
        this.ao = i2;
    }

    @Override // com.xunmeng.pinduoduo.comment_base.d.a.b
    public void E(boolean z, a.C0594a c0594a, com.xunmeng.pinduoduo.comment_base.d.b.b bVar) {
        if (this.w) {
            for (int i = 0; i < this.g.getCount(); i++) {
                com.xunmeng.pinduoduo.comment.j.h b = this.g.b(i);
                if (this.as != b && b != null) {
                    b.p();
                }
            }
        }
        if (z) {
            this.am = new Pair<>(c0594a, bVar);
        }
        H(c0594a, bVar);
    }

    public void F(boolean z) {
        com.xunmeng.pinduoduo.comment.model.h hVar;
        if (this.m != null && !z && (hVar = this.ap) != null && hVar.e() != null) {
            this.t = !z;
            this.k.clear();
            this.k.add(this.ap.e());
            this.af.setCurrentItem(1);
            this.m.bQ(this.n, this.k, 1);
        }
        this.r = true;
    }

    public void G(int i, a.C0594a c0594a, com.xunmeng.pinduoduo.comment_base.d.b.b bVar, boolean z) {
        com.xunmeng.pinduoduo.comment.j.h b = this.g.b(this.af.getCurrentItem());
        if (b != null) {
            b.n(i, c0594a, bVar, z);
        }
    }

    public void H(a.C0594a c0594a, final com.xunmeng.pinduoduo.comment_base.d.b.b bVar) {
        long b;
        if (com.xunmeng.pinduoduo.basekit.util.q.a(bVar, this.l)) {
            return;
        }
        com.xunmeng.pinduoduo.comment_base.d.b.b bVar2 = this.l;
        if (bVar2 != null) {
            bVar2.c.d(false);
        }
        this.l = bVar;
        this.al = c0594a;
        P();
        if (bVar != null && !TextUtils.isEmpty(bVar.m())) {
            com.xunmeng.pinduoduo.comment.a.c cVar = this.g;
            if (cVar != null) {
                cVar.c(bVar);
            }
            final String m = bVar.m();
            VideoEffectData y = bVar.y();
            if (y != null) {
                this.j.h(y, new f.a() { // from class: com.xunmeng.pinduoduo.comment.manager.c.2
                    @Override // com.xunmeng.pinduoduo.effectservice.c.f
                    public void onDownLoadFailed(String str, int i) {
                        Logger.logI(com.pushsdk.a.d, "\u0005\u00073aQ\u0005\u0007%s\u0005\u0007%s\u0005\u0007%d", "0", bVar.j(), str, Integer.valueOf(i));
                        if (c.this.g != null) {
                            c.this.g.d(bVar, false);
                        }
                    }

                    @Override // com.xunmeng.pinduoduo.effectservice.c.f
                    public void onProgress(String str, int i) {
                        Logger.logI(com.pushsdk.a.d, "\u0005\u00073bm\u0005\u0007%s\u0005\u0007%s\u0005\u0007%d", "0", bVar.j(), str, Integer.valueOf(i));
                    }

                    @Override // com.xunmeng.pinduoduo.effectservice.c.f
                    public void onDownLoadSucc(String str, String str2) {
                        String str3;
                        if (!x.a(c.this.c)) {
                            return;
                        }
                        Logger.logI(com.pushsdk.a.d, "\u0005\u00073aL\u0005\u0007%s\u0005\u0007%s\u0005\u0007%s\u0005\u0007%s", "0", m, str, str2, bVar.n());
                        String str4 = str2 + bVar.n() + File.separator;
                        bVar.p(str4);
                        bVar.e = c.this.j.i(bVar.y());
                        if (c.this.g != null) {
                            c.this.g.d(bVar, true);
                        }
                        if (bVar == c.this.l && TextUtils.equals(c.this.l.m(), str)) {
                            c cVar2 = c.this;
                            com.xunmeng.pinduoduo.comment_base.d.b.b bVar3 = bVar;
                            if (bVar3.y() != null) {
                                str3 = bVar.y().getConfigInfoStr();
                            } else {
                                str3 = null;
                            }
                            cVar2.K(str4, bVar3, str3);
                        }
                    }
                });
                return;
            }
            com.xunmeng.pinduoduo.comment_base.a.b("dynamic effect");
            com.xunmeng.pinduoduo.effectservice.service.b bVar3 = this.i;
            if (c0594a == null) {
                b = 0;
            } else {
                b = com.xunmeng.pinduoduo.basekit.commonutil.b.b(c0594a.e());
            }
            bVar3.loadResource(m, b, com.xunmeng.pinduoduo.basekit.commonutil.b.a(bVar.i()), new f.a() { // from class: com.xunmeng.pinduoduo.comment.manager.c.3
                @Override // com.xunmeng.pinduoduo.effectservice.c.f
                public void onDownLoadFailed(String str, int i) {
                    Logger.logI(com.pushsdk.a.d, "\u0005\u00073aQ\u0005\u0007%s\u0005\u0007%s\u0005\u0007%d", "0", bVar.j(), str, Integer.valueOf(i));
                    if (c.this.g != null) {
                        c.this.g.d(bVar, false);
                    }
                    c.this.i.removeListener(this);
                }

                @Override // com.xunmeng.pinduoduo.effectservice.c.f
                public void onProgress(String str, int i) {
                    Logger.logI(com.pushsdk.a.d, "\u0005\u00073bm\u0005\u0007%s\u0005\u0007%s\u0005\u0007%d", "0", bVar.j(), str, Integer.valueOf(i));
                }

                @Override // com.xunmeng.pinduoduo.effectservice.c.f
                public void onDownLoadSucc(String str, String str2) {
                    String str3;
                    if (!x.a(c.this.c)) {
                        return;
                    }
                    Logger.logI(com.pushsdk.a.d, "\u0005\u00073aL\u0005\u0007%s\u0005\u0007%s\u0005\u0007%s\u0005\u0007%s", "0", m, str, str2, bVar.n());
                    String str4 = str2 + bVar.n() + File.separator;
                    bVar.p(str4);
                    if (bVar.y() != null) {
                        bVar.e = c.this.j.i(bVar.y());
                    }
                    if (c.this.g != null) {
                        c.this.g.d(bVar, true);
                    }
                    if (bVar == c.this.l && TextUtils.equals(c.this.l.m(), str)) {
                        c cVar2 = c.this;
                        com.xunmeng.pinduoduo.comment_base.d.b.b bVar4 = bVar;
                        if (bVar4.y() != null) {
                            str3 = bVar.y().getConfigInfoStr();
                        } else {
                            str3 = null;
                        }
                        cVar2.K(str4, bVar4, str3);
                    }
                    c.this.i.removeListener(this);
                }
            });
            return;
        }
        a aVar = this.m;
        if (aVar != null) {
            aVar.bM(false);
            this.m.bO();
            J();
        }
    }

    public void I() {
        String str;
        Logger.logI(com.pushsdk.a.d, "\u0005\u00073aS", "0");
        com.xunmeng.pinduoduo.comment_base.d.b.b bVar = this.l;
        if (bVar == null || TextUtils.isEmpty(bVar.o()) || !this.l.e) {
            return;
        }
        com.xunmeng.pinduoduo.comment_base.d.b.b bVar2 = this.l;
        if (bVar2 instanceof b.a) {
            return;
        }
        String o = bVar2.o();
        com.xunmeng.pinduoduo.comment_base.d.b.b bVar3 = this.l;
        if (bVar3.y() != null) {
            str = this.l.y().getConfigInfoStr();
        } else {
            str = null;
        }
        K(o, bVar3, str);
    }

    public void J() {
        this.h.removeCallbacksAndMessages(null);
        this.h.post("DynamicEffectHolder#hideAllTips", new Runnable() { // from class: com.xunmeng.pinduoduo.comment.manager.c.4
            @Override // java.lang.Runnable
            public void run() {
                c.this.Q();
                c.this.R();
            }
        });
    }

    public void K(String str, com.xunmeng.pinduoduo.comment_base.d.b.b bVar, String str2) {
        PLog.logI("DynamicEffectHolder", "setEffect " + str, "0");
        if (this.u == null) {
            return;
        }
        ax(bVar);
        if (!TextUtils.isEmpty(this.an)) {
            this.u.removeStickerPath(this.an);
        }
        this.an = str;
        this.u.addStickerPath(str, str2, new AnonymousClass5(bVar));
    }

    public String M() {
        a.C0594a c0594a = this.al;
        if (c0594a != null) {
            return c0594a.e();
        }
        return null;
    }

    public String N() {
        com.xunmeng.pinduoduo.comment_base.d.b.b bVar = this.l;
        if (bVar != null) {
            return bVar.i();
        }
        return null;
    }

    public String O() {
        com.xunmeng.pinduoduo.comment_base.d.b.b bVar = this.l;
        if (bVar != null) {
            return bVar.k();
        }
        return null;
    }

    public void P() {
        com.xunmeng.pinduoduo.comment_base.d.b.b bVar;
        IEffectManager iEffectManager;
        if (!this.aq && (bVar = this.l) != null && bVar.c.c() && (iEffectManager = this.u) != null && iEffectManager.checkEffectRequireFace()) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00073bl", "0");
            this.h.removeCallbacksAndMessages(null);
            this.h.post("DynamicEffectHolder#checkFaceDetectionState", new Runnable(this) { // from class: com.xunmeng.pinduoduo.comment.manager.g

                /* renamed from: a  reason: collision with root package name */
                private final c f13637a;

                @Override // java.lang.Runnable
                public void run() {
                    this.f13637a.Y();
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f13637a = this;
                }
            });
            return;
        }
        R();
    }

    public void Q() {
        Logger.logI(com.pushsdk.a.d, "\u0005\u00073bv", "0");
        TextView textView = this.f;
        if (textView != null && textView.getVisibility() == 0) {
            this.h.removeCallbacksAndMessages(null);
            this.h.post("DynamicEffectHolder#hideDynamicTips", new Runnable(this) { // from class: com.xunmeng.pinduoduo.comment.manager.i

                /* renamed from: a  reason: collision with root package name */
                private final c f13639a;

                @Override // java.lang.Runnable
                public void run() {
                    this.f13639a.W();
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f13639a = this;
                }
            });
        }
    }

    public void R() {
        if (this.e.getVisibility() == 0) {
            this.h.removeCallbacksAndMessages(null);
            Logger.logI(com.pushsdk.a.d, "\u0005\u00073bw", "0");
            this.h.post("DynamicEffectHolder#goneFaceDetectHint", new Runnable(this) { // from class: com.xunmeng.pinduoduo.comment.manager.j

                /* renamed from: a  reason: collision with root package name */
                private final c f13640a;

                @Override // java.lang.Runnable
                public void run() {
                    this.f13640a.V();
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f13640a = this;
                }
            });
        }
    }

    public void S() {
        com.xunmeng.pinduoduo.comment_base.d.b.b bVar = this.l;
        if (bVar != null && bVar.h()) {
            ay(this.l.g);
        }
    }

    public boolean T() {
        com.xunmeng.pinduoduo.comment_base.d.b.b bVar = this.l;
        if (bVar == null) {
            return false;
        }
        return bVar.h();
    }

    public void U() {
        if (this.y && this.g != null && !this.n.isEmpty() && !this.au) {
            this.g.a(this.n);
            this.au = true;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void V() {
        com.xunmeng.pinduoduo.aop_defensor.l.T(this.e, 8);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void W() {
        TextView textView = this.f;
        if (textView != null) {
            textView.setVisibility(8);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void X() {
        ax(this.l);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void Y() {
        if (!this.aq) {
            az();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void Z(View view) {
        if (this.g == null) {
            return;
        }
        Object tag = view.getTag(R.id.pdd_res_0x7f0905ed);
        if (tag instanceof Integer) {
            Integer num = (Integer) tag;
            Logger.logI("DynamicEffectHolder", "onClick.comment effect tab.position:" + num, "0");
            com.xunmeng.pinduoduo.comment.j.h b = this.g.b(com.xunmeng.pinduoduo.aop_defensor.p.b(num));
            if (b != null) {
                b.i();
            }
        }
    }

    @Override // com.xunmeng.pdd_av_foundation.androidcamera.f.b
    public void a(String str, String str2) {
        Logger.logI("DynamicEffectHolder", "onReceiveEvent.type=" + str + ",data=" + str2, "0");
        if (this.l != null && com.xunmeng.pinduoduo.aop_defensor.l.R(str, "result")) {
            ITracker.event().with(this.c).append("motion_qa_data", str2).append("motion_qa_id", this.l.i()).pageElSn(7078838).click().track();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void aa(com.xunmeng.pinduoduo.comment_base.d.b.b bVar) {
        ay(bVar.f);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void ab(int i) {
        boolean z;
        com.xunmeng.pinduoduo.comment.j.h b = this.g.b(this.af.getCurrentItem());
        if (b != null) {
            if (i == 0) {
                z = true;
            } else {
                z = false;
            }
            b.j(z);
        }
    }

    @Override // com.xunmeng.android_ui.tablayout.TabLayout.b
    public void onTabSelected(TabLayout.d dVar, boolean z, boolean z2) {
        com.xunmeng.pinduoduo.comment.j.h b;
        com.xunmeng.pinduoduo.comment.a.c cVar = this.g;
        if (cVar != null && (b = cVar.b(dVar.j())) != null) {
            this.as = b;
            boolean z3 = true;
            if (this.w && this.d.getVisibility() != 0) {
                z3 = false;
            }
            b.j(z3);
        }
    }

    @Override // com.xunmeng.android_ui.tablayout.TabLayout.b
    public void onTabUnselected(TabLayout.d dVar) {
        com.xunmeng.pinduoduo.comment.j.h b;
        com.xunmeng.pinduoduo.comment.a.c cVar = this.g;
        if (cVar != null && (b = cVar.b(dVar.j())) != null) {
            b.j(false);
        }
    }

    public void z(View view, String str, boolean z) {
        if (this.ar) {
            return;
        }
        Logger.logI("DynamicEffectHolder", "init", "0");
        this.w = z;
        av(view);
        aw();
        this.ar = true;
        b.b(view.getContext(), str, this);
    }

    public c(View view, IEffectManager iEffectManager, com.xunmeng.pinduoduo.comment.utils.c cVar, a aVar) {
        CommentCameraViewModel commentCameraViewModel;
        n nVar = new n();
        this.ak = nVar;
        com.xunmeng.pinduoduo.effectservice.service.b a2 = com.xunmeng.pinduoduo.effectservice.service.a.a();
        this.i = a2;
        this.j = com.xunmeng.pdd_av_foundation.chris_api.i.b(EffectBiz.EVALUATION.PUBLISH.VALUE);
        this.k = new ArrayList();
        this.n = new ArrayList();
        this.aq = false;
        this.s = true;
        this.at = new View.OnClickListener(this) { // from class: com.xunmeng.pinduoduo.comment.manager.d

            /* renamed from: a  reason: collision with root package name */
            private final c f13635a;

            @Override // android.view.View.OnClickListener
            public void onClick(View view2) {
                this.f13635a.Z(view2);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f13635a = this;
            }
        };
        this.y = com.xunmeng.pinduoduo.comment.utils.a.L();
        Context context = view.getContext();
        if (context instanceof FragmentActivity) {
            commentCameraViewModel = CommentCameraViewModel.a((FragmentActivity) context);
        } else {
            commentCameraViewModel = new CommentCameraViewModel();
        }
        this.v = commentCameraViewModel;
        this.e = view.findViewById(R.id.pdd_res_0x7f091869);
        this.f = (TextView) view.findViewById(R.id.pdd_res_0x7f091830);
        this.m = aVar;
        this.u = iEffectManager;
        if (iEffectManager != null) {
            nVar.a(iEffectManager.getEffectSDKVersion());
        }
        a2.initService();
        this.x = cVar;
        if (com.xunmeng.pinduoduo.comment.utils.a.x()) {
            cVar.r(this);
        }
    }

    private void av(View view) {
        this.c = view.getContext();
        this.ao = ac;
        this.d = (VisibilityConstraintLayout) view.findViewById(R.id.pdd_res_0x7f090469);
        view.findViewById(R.id.pdd_res_0x7f0908b4).setOnClickListener(this);
        this.af = (ViewPager) view.findViewById(R.id.pdd_res_0x7f091128);
        this.ag = (DynamicEffectTabLayout) view.findViewById(R.id.pdd_res_0x7f0907f2);
        this.ah = view.findViewById(R.id.pdd_res_0x7f091601);
        com.xunmeng.pinduoduo.comment.a.c cVar = new com.xunmeng.pinduoduo.comment.a.c(this.c, this.ak, this);
        this.g = cVar;
        this.af.setAdapter(cVar);
        this.ag.setupWithViewPager(this.af);
        this.ag.setIndicatorWidthWrapContent(true);
        this.ag.setTabFakeBold(true);
        this.ag.addOnTabSelectedListener(this);
        this.ag.setOnTabClickListener(this.at);
        this.d.setOnViewVisibilityChangeListener(new com.xunmeng.pinduoduo.comment.h.e(this) { // from class: com.xunmeng.pinduoduo.comment.manager.e
            private final c b;

            @Override // com.xunmeng.pinduoduo.comment.h.e
            public void a(int i) {
                this.b.ab(i);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.b = this;
            }
        });
        B(false);
        LoadingViewHolder loadingViewHolder = new LoadingViewHolder();
        this.ai = loadingViewHolder;
        loadingViewHolder.showLoading(view.findViewById(R.id.pdd_res_0x7f091cd7));
        this.aj = view.findViewById(R.id.pdd_res_0x7f09182f);
        if (this.w) {
            this.d.setVisibility(4);
        }
    }

    private void ax(final com.xunmeng.pinduoduo.comment_base.d.b.b bVar) {
        if (bVar.h()) {
            this.r = true;
            if (this.v.b().f13623a) {
                ay(bVar.g);
                this.h.postDelayed("DynamicEffectHolder#setEffect#delay", new Runnable(this, bVar) { // from class: com.xunmeng.pinduoduo.comment.manager.f

                    /* renamed from: a  reason: collision with root package name */
                    private final c f13636a;
                    private final com.xunmeng.pinduoduo.comment_base.d.b.b b;

                    @Override // java.lang.Runnable
                    public void run() {
                        this.f13636a.aa(this.b);
                    }

                    /* JADX INFO: Access modifiers changed from: package-private */
                    {
                        this.f13636a = this;
                        this.b = bVar;
                    }
                }, 5000L);
                return;
            }
            ay(bVar.f);
            return;
        }
        Q();
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (view.getId() == R.id.pdd_res_0x7f0908b4) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00073an", "0");
            a aVar = this.m;
            if (aVar != null) {
                aVar.bL();
            }
        }
    }

    @Override // com.xunmeng.android_ui.tablayout.TabLayout.b
    public void onTabReselected(TabLayout.d dVar) {
    }

    @Override // com.xunmeng.android_ui.tablayout.TabLayout.b
    public void onTabSelected(TabLayout.d dVar) {
        com.xunmeng.android_ui.tablayout.g.a(this, dVar);
    }

    public View C() {
        return this.d;
    }

    public int D() {
        return this.ao;
    }
}
