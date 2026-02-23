package com.xunmeng.pinduoduo.image_search.new_version;

import android.app.Dialog;
import android.arch.lifecycle.Lifecycle;
import android.content.Context;
import android.os.Looper;
import android.support.v4.app.FragmentActivity;
import android.text.TextUtils;
import android.view.View;
import com.aimi.android.common.cmt.CMTCallback;
import com.aimi.android.common.http.HttpCall;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.app_base_ui.helper.AlertDialogHelper;
import com.xunmeng.pinduoduo.app_base_ui.widget.StandardDialog;
import com.xunmeng.pinduoduo.base.fragment.BaseFragment;
import com.xunmeng.pinduoduo.basekit.http.entity.HttpError;
import com.xunmeng.pinduoduo.basekit.message.Message0;
import com.xunmeng.pinduoduo.basekit.message.MessageCenter;
import com.xunmeng.pinduoduo.basekit.message.MessageReceiver;
import com.xunmeng.pinduoduo.basekit.util.StringUtil;
import com.xunmeng.pinduoduo.chat.api.foundation.m;
import com.xunmeng.pinduoduo.common.track.EventTrackSafetyUtils;
import com.xunmeng.pinduoduo.image_search.entity.box.ImageSearchBox;
import com.xunmeng.pinduoduo.threadpool.HandlerBuilder;
import com.xunmeng.pinduoduo.threadpool.PddHandler;
import com.xunmeng.pinduoduo.threadpool.PddScheduledExecutor;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;
import com.xunmeng.pinduoduo.util.ImString;
import java.util.HashMap;
import java.util.List;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicLong;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class ac extends com.xunmeng.pinduoduo.image_search.i implements com.xunmeng.pinduoduo.image_search.e.a {
    private x T;
    private Dialog W;
    private ScheduledFuture Y;
    private PddHandler Z;
    private AtomicLong U = new AtomicLong(0);
    private AtomicBoolean V = new AtomicBoolean(true);
    Runnable y = new Runnable() { // from class: com.xunmeng.pinduoduo.image_search.new_version.ac.1
        @Override // java.lang.Runnable
        public void run() {
            PLog.logI("Pdd.NewImageCapturePresenter", "The capture task in new thread manager is running with timer = " + toString(), "0");
            if (ac.this.f16481a != null) {
                ac.this.b = true;
                ac.this.f16481a.a();
            }
        }
    };
    private MessageReceiver aa = new MessageReceiver() { // from class: com.xunmeng.pinduoduo.image_search.new_version.ac.2
        @Override // com.xunmeng.pinduoduo.basekit.message.MessageReceiver
        public void onReceive(Message0 message0) {
            if (com.xunmeng.pinduoduo.aop_defensor.l.R("open_popup_for_54001", message0.name)) {
                if (message0.payload.optBoolean("open54001Popup")) {
                    ac.this.z();
                } else {
                    ac.this.t();
                }
            }
        }
    };
    private PddScheduledExecutor X = ThreadPool.getInstance().obtainSingleExecutor(ThreadBiz.Search);

    private synchronized void af() {
        Dialog dialog = this.W;
        if (dialog != null) {
            if (dialog.isShowing()) {
                this.W.dismiss();
            }
            this.W = null;
        }
    }

    public void z() {
        u(true);
    }

    private void ab(int i, boolean z) {
        int n;
        int i2;
        PLog.logI("Pdd.NewImageCapturePresenter", "startCaptureTask called with delay = " + i, "0");
        if (this.f16481a != null && !this.f16481a.k()) {
            PLog.logI(com.pushsdk.a.d, "\u0005\u00073Jx", "0");
        } else if (this.W != null) {
            PLog.logI(com.pushsdk.a.d, "\u0005\u00073Jy", "0");
        } else if (!this.V.get()) {
            PLog.logI(com.pushsdk.a.d, "\u0005\u00073Jz", "0");
        } else {
            if (com.xunmeng.pinduoduo.image_search.new_version.localFocus.p.b().e()) {
                i2 = y.a().o();
                PLog.logI(com.pushsdk.a.d, "\u0005\u00073JE\u0005\u0007%s", "0", Integer.valueOf(i2));
            } else {
                y a2 = y.a();
                if (z) {
                    n = a2.e();
                } else {
                    n = a2.n();
                }
                PLog.logI(com.pushsdk.a.d, "\u0005\u00073K8\u0005\u0007%s\u0005\u0007%s", "0", Integer.valueOf(n), Boolean.valueOf(z));
                i2 = n;
            }
            synchronized (this) {
                ScheduledFuture scheduledFuture = this.Y;
                if (scheduledFuture != null) {
                    scheduledFuture.cancel(false);
                }
                if (com.xunmeng.pinduoduo.image_search.h.d.r()) {
                    Logger.logI(com.pushsdk.a.d, "\u0005\u00073K9", "0");
                    this.Y = ThreadPool.getInstance().periodTask(ThreadBiz.Search, "NewImageCapturePresenter#startCaptureTaskDelayed", this.y, i, i2);
                } else {
                    PddScheduledExecutor pddScheduledExecutor = this.X;
                    if (pddScheduledExecutor != null) {
                        this.Y = pddScheduledExecutor.scheduleWithFixedDelay(ThreadBiz.Search, "NewImageCapturePresenter#startCaptureTaskDelayed", this.y, i, i2, TimeUnit.MILLISECONDS);
                    }
                }
            }
            this.V.set(false);
            this.b = false;
        }
    }

    private boolean ac(com.xunmeng.pinduoduo.image_search.entity.f fVar) {
        PLog.logI(com.pushsdk.a.d, "\u0005\u00073Ll", "0");
        if (fVar.q()) {
            PLog.logE(com.pushsdk.a.d, "\u0005\u00073Lm", "0");
            return false;
        } else if (com.xunmeng.pinduoduo.image_search.new_version.localFocus.p.b().g()) {
            PLog.logI(com.pushsdk.a.d, "\u0005\u00073Ln", "0");
            return false;
        } else if (this.V.get()) {
            return false;
        } else {
            return true;
        }
    }

    private void ag(Context context, String str, View.OnClickListener onClickListener, final View.OnClickListener onClickListener2, View.OnClickListener onClickListener3) {
        if (this.f16481a != null && (context instanceof FragmentActivity)) {
            FragmentActivity fragmentActivity = (FragmentActivity) context;
            if (!fragmentActivity.isFinishing() && fragmentActivity.getLifecycle().c().isAtLeast(Lifecycle.State.RESUMED)) {
                StandardDialog create = AlertDialogHelper.build(context).title(str).cancelable(false).canceledOnTouchOutside(false).confirm(ImString.get(R.string.app_image_search_failure_try_again)).onConfirm(onClickListener).cancel().onCancel(new View.OnClickListener(this, onClickListener2) { // from class: com.xunmeng.pinduoduo.image_search.new_version.ao

                    /* renamed from: a  reason: collision with root package name */
                    private final ac f16524a;
                    private final View.OnClickListener b;

                    @Override // android.view.View.OnClickListener
                    public void onClick(View view) {
                        this.f16524a.G(this.b, view);
                    }

                    /* JADX INFO: Access modifiers changed from: package-private */
                    {
                        this.f16524a = this;
                        this.b = onClickListener2;
                    }
                }).showCloseBtn(true).setOnCloseBtnClickListener(onClickListener3).create();
                this.W = create;
                if (create != null) {
                    create.show();
                }
                PLog.logE("Pdd.NewImageCapturePresenter", "showFailureAlertDialog: " + str, "0");
            }
        }
    }

    public void D() {
        this.U.set(0L);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void G(View.OnClickListener onClickListener, View view) {
        if (onClickListener != null) {
            onClickListener.onClick(view);
        }
        if (this.f16481a != null) {
            this.f16481a.e();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void H(com.xunmeng.pinduoduo.image_search.entity.i iVar) {
        if (this.f16481a != null && this.f16481a.getContext() != null) {
            z();
            this.f16481a.c(iVar.o(), null, (List) m.b.a(iVar).g(ar.f16527a).g(as.f16528a).b(), true);
            C("realtime", B(iVar));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void I(com.xunmeng.pinduoduo.image_search.entity.i iVar) {
        if (this.f16481a != null && this.f16481a.getContext() != null) {
            z();
            this.f16481a.c(iVar.o(), null, com.xunmeng.pinduoduo.image_search.h.q.h((List) m.b.a(iVar).g(af.f16515a).g(ag.f16516a).b()), false);
            C("realtime", B(iVar));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void J() {
        if (this.f16481a != null && this.f16481a.j()) {
            ag(this.f16481a.getContext(), ImString.getString((int) R.string.app_image_search_capture_alert_failure), new View.OnClickListener(this) { // from class: com.xunmeng.pinduoduo.image_search.new_version.ah

                /* renamed from: a  reason: collision with root package name */
                private final ac f16517a;

                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    this.f16517a.M(view);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f16517a = this;
                }
            }, new View.OnClickListener(this) { // from class: com.xunmeng.pinduoduo.image_search.new_version.ai

                /* renamed from: a  reason: collision with root package name */
                private final ac f16518a;

                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    this.f16518a.L(view);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f16518a = this;
                }
            }, new View.OnClickListener(this) { // from class: com.xunmeng.pinduoduo.image_search.new_version.aj

                /* renamed from: a  reason: collision with root package name */
                private final ac f16519a;

                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    this.f16519a.K(view);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f16519a = this;
                }
            });
            EventTrackSafetyUtils.with(this.f16481a.getContext()).pageElSn(8491679).impr().track();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void K(View view) {
        EventTrackSafetyUtils.with(this.f16481a.getContext()).pageElSn(8491681).click().track();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void L(View view) {
        EventTrackSafetyUtils.with(this.f16481a.getContext()).pageElSn(8491680).click().track();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void N() {
        if (this.f16481a != null && this.f16481a.j()) {
            ag(this.f16481a.getContext(), ImString.get(R.string.app_image_search_general_error), new View.OnClickListener(this) { // from class: com.xunmeng.pinduoduo.image_search.new_version.ak

                /* renamed from: a  reason: collision with root package name */
                private final ac f16520a;

                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    this.f16520a.O(view);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f16520a = this;
                }
            }, null, null);
        }
    }

    @Override // com.xunmeng.pinduoduo.image_search.e.a
    public void b(final com.xunmeng.pinduoduo.image_search.entity.i iVar, int i) {
        if (iVar == null) {
            PLog.logI(com.pushsdk.a.d, "\u0005\u00073Lo", "0");
        } else if (this.V.get()) {
            PLog.logI("Pdd.NewImageCapturePresenter", "The timer is already cancelled, and the task should also make no effects, which is " + iVar.toString(), "0");
        } else if (i != 2) {
            if (i != 9) {
                if (i != 10) {
                    if (i != 12) {
                        if (i == 13) {
                            ThreadPool.getInstance().getMainHandler(ThreadBiz.Search).post("NewImageCaptureFragment#onSendImageStatus", new com.xunmeng.pinduoduo.image_search.f.b(new Runnable(this, iVar) { // from class: com.xunmeng.pinduoduo.image_search.new_version.an

                                /* renamed from: a  reason: collision with root package name */
                                private final ac f16523a;
                                private final com.xunmeng.pinduoduo.image_search.entity.i b;

                                @Override // java.lang.Runnable
                                public void run() {
                                    this.f16523a.H(this.b);
                                }

                                /* JADX INFO: Access modifiers changed from: package-private */
                                {
                                    this.f16523a = this;
                                    this.b = iVar;
                                }
                            }));
                            return;
                        }
                        return;
                    }
                    ThreadPool.getInstance().getMainHandler(ThreadBiz.Search).post("NewImageCaptureFragment#onSendImageStatus", new com.xunmeng.pinduoduo.image_search.f.b(new Runnable(this, iVar) { // from class: com.xunmeng.pinduoduo.image_search.new_version.am

                        /* renamed from: a  reason: collision with root package name */
                        private final ac f16522a;
                        private final com.xunmeng.pinduoduo.image_search.entity.i b;

                        @Override // java.lang.Runnable
                        public void run() {
                            this.f16522a.I(this.b);
                        }

                        /* JADX INFO: Access modifiers changed from: package-private */
                        {
                            this.f16522a = this;
                            this.b = iVar;
                        }
                    }));
                    return;
                }
                C("realtime", B(iVar));
                return;
            }
            PLog.logI(com.pushsdk.a.d, "\u0005\u00073Lq", "0");
            z();
            if (this.f16481a != null) {
                this.f16481a.b(iVar.o(), null);
            }
            C("realtime", B(iVar));
        } else if (iVar.m() == this.U.get()) {
            x k = iVar.k();
            if (k != null && this.f16481a != null) {
                boolean a2 = k.a();
                ImageSearchBox d = k.d();
                k.f(iVar.m());
                if (a2) {
                    PLog.logI(com.pushsdk.a.d, "\u0005\u00073Lp", "0");
                    z();
                    this.f16481a.b(iVar.o(), d);
                    this.T = null;
                    return;
                }
                this.f16481a.d(k);
                this.T = k;
                return;
            }
            this.T = k;
        } else {
            this.T = null;
        }
    }

    @Override // com.xunmeng.pinduoduo.image_search.e.a
    public String e(long j) {
        String str;
        x xVar = this.T;
        if (xVar != null && j == xVar.e() + 1) {
            str = this.T.b();
        } else {
            str = null;
        }
        this.T = null;
        return str;
    }

    @Override // com.xunmeng.pinduoduo.image_search.i
    public void s(com.xunmeng.pinduoduo.image_search.entity.f fVar) {
        PLog.logI(com.pushsdk.a.d, "\u0005\u00073Kf", "0");
        if (!this.b) {
            PLog.logI(com.pushsdk.a.d, "\u0005\u00073KP", "0");
            return;
        }
        com.xunmeng.pinduoduo.image_search.entity.i iVar = new com.xunmeng.pinduoduo.image_search.entity.i();
        iVar.n(this.U.incrementAndGet());
        iVar.p(fVar);
        iVar.g(n());
        if (fVar.q()) {
            PLog.logE(com.pushsdk.a.d, "\u0005\u00073KQ", "0");
            return;
        }
        if (this.U.get() >= y.a().m()) {
            z();
            Runnable runnable = new Runnable(this) { // from class: com.xunmeng.pinduoduo.image_search.new_version.ae

                /* renamed from: a  reason: collision with root package name */
                private final ac f16514a;

                @Override // java.lang.Runnable
                public void run() {
                    this.f16514a.N();
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f16514a = this;
                }
            };
            PLog.logI("Pdd.NewImageCapturePresenter", "server scan out of max time: " + y.a().m(), "0");
            if (Thread.currentThread() == Looper.getMainLooper().getThread()) {
                runnable.run();
            } else {
                ThreadPool.getInstance().getMainHandler(ThreadBiz.Search).post("NewImageCaptureFragment#uploadCaptureSnapshot", new com.xunmeng.pinduoduo.image_search.f.b(runnable));
            }
        }
        com.xunmeng.pinduoduo.image_search.controller.b.a().h(iVar, fVar, this);
    }

    @Override // com.xunmeng.pinduoduo.image_search.i
    public void u(boolean z) {
        PLog.logI(com.pushsdk.a.d, "\u0005\u00073Kd", "0");
        if (this.V.get()) {
            PLog.logI(com.pushsdk.a.d, "\u0005\u00073Ke", "0");
            return;
        }
        synchronized (this) {
            com.xunmeng.pinduoduo.chat.api.foundation.m.a(this.Y, ad.f16513a);
        }
        this.U.set(0L);
        if (z) {
            com.xunmeng.pinduoduo.app_search_common.g.n.g();
        }
        this.V.set(true);
        this.b = false;
    }

    public ac() {
        if (com.xunmeng.pinduoduo.image_search.h.k.k()) {
            this.Z = HandlerBuilder.getMainHandler(ThreadBiz.Search);
        }
    }

    public static String B(com.xunmeng.pinduoduo.image_search.entity.i iVar) {
        String str = (String) m.b.a(iVar).g(ap.f16525a).g(aq.f16526a).b();
        PLog.logD("Pdd.NewImageCapturePresenter", "focusInfo:" + str, "0");
        return str;
    }

    public static void C(String str, String str2) {
        if (TextUtils.isEmpty(str2)) {
            PLog.logI(com.pushsdk.a.d, "\u0005\u00073Lt", "0");
            return;
        }
        HashMap<String, String> hashMap = new HashMap<>();
        com.xunmeng.pinduoduo.aop_defensor.l.K(hashMap, BaseFragment.EXTRA_KEY_SCENE, str);
        com.xunmeng.pinduoduo.aop_defensor.l.K(hashMap, "log", str2);
        HttpCall.get().method("POST").url(com.xunmeng.pinduoduo.aj.b.i("/api/search-img/log", null)).header(com.xunmeng.pinduoduo.aj.c.b()).params(hashMap).callback(new CMTCallback<String>() { // from class: com.xunmeng.pinduoduo.image_search.new_version.ac.3
            @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
            public void onResponseError(int i, HttpError httpError) {
                super.onResponseError(i, httpError);
                PLog.logI("Pdd.NewImageCapturePresenter", "new guide response error = " + i + ", runnable = " + httpError, "0");
            }

            @Override // com.xunmeng.pinduoduo.basekit.http.callback.CommonCallback
            /* renamed from: a */
            public void onResponseSuccess(int i, String str3) {
            }
        }).build().execute();
    }

    private void ad() {
        MessageCenter.getInstance().register(this.aa, "open_popup_for_54001");
    }

    private void ae() {
        MessageCenter.getInstance().unregister(this.aa, "open_popup_for_54001");
    }

    public void A(com.xunmeng.pinduoduo.image_search.entity.f fVar) {
        if (!ac(fVar)) {
            return;
        }
        com.xunmeng.pinduoduo.image_search.entity.i iVar = new com.xunmeng.pinduoduo.image_search.entity.i();
        iVar.n(this.U.incrementAndGet());
        iVar.p(fVar);
        iVar.g(n());
        if (!y.a().p(this.U)) {
            z();
            ThreadPool.getInstance().getMainHandler(ThreadBiz.Search).post("NewImageCaptureFragment#focusCaptureSnapshotOnLocal", new com.xunmeng.pinduoduo.image_search.f.b(new Runnable(this) { // from class: com.xunmeng.pinduoduo.image_search.new_version.al

                /* renamed from: a  reason: collision with root package name */
                private final ac f16521a;

                @Override // java.lang.Runnable
                public void run() {
                    this.f16521a.J();
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f16521a = this;
                }
            }));
            return;
        }
        PLog.logI(com.pushsdk.a.d, "\u0005\u00073KU", "0");
        com.xunmeng.pinduoduo.image_search.new_version.localFocus.u uVar = new com.xunmeng.pinduoduo.image_search.new_version.localFocus.u(iVar, fVar, this, this.U.intValue());
        uVar.a(this.Z);
        com.xunmeng.pinduoduo.image_search.controller.b.a().i(uVar);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void M(View view) {
        af();
        t();
        EventTrackSafetyUtils.with(this.f16481a.getContext()).pageElSn(8491679).click().track();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void O(View view) {
        af();
        t();
    }

    @Override // com.xunmeng.pinduoduo.image_search.i, com.aimi.android.common.mvp.MvpBasePresenter
    /* renamed from: d */
    public void attachView(com.xunmeng.pinduoduo.image_search.c.c cVar) {
        super.attachView(cVar);
        ad();
        com.xunmeng.pinduoduo.image_search.controller.b.a().c("Pdd.NewImageCapturePresenter", this);
    }

    @Override // com.xunmeng.pinduoduo.image_search.i, com.aimi.android.common.mvp.MvpBasePresenter
    public void detachView(boolean z) {
        super.detachView(z);
        ae();
        com.xunmeng.pinduoduo.image_search.controller.b.a().k("Pdd.NewImageCapturePresenter", !z);
    }

    @Override // com.xunmeng.pinduoduo.image_search.i
    public void r(Context context, com.xunmeng.pinduoduo.image_search.entity.f fVar, String str, String str2, String str3) {
        k(context, fVar.d(), str2, str3, str, fVar);
    }

    @Override // com.xunmeng.pinduoduo.image_search.i
    public void t() {
        ab(y.a().j(), true);
    }

    @Override // com.xunmeng.pinduoduo.image_search.i
    public void v(com.xunmeng.pinduoduo.image_search.entity.f fVar, au auVar) {
        com.xunmeng.pinduoduo.image_search.controller.b.a().g(StringUtil.get36UUID(), fVar, auVar, fVar.r(), l(), p(), o(), null, null, n());
    }

    @Override // com.xunmeng.pinduoduo.image_search.i
    public String w(com.xunmeng.pinduoduo.image_search.entity.f fVar, String str, au auVar) {
        return com.xunmeng.pinduoduo.image_search.controller.b.a().g(StringUtil.get36UUID(), fVar, auVar, fVar.r(), l(), m(), o(), null, str, n());
    }

    @Override // com.xunmeng.pinduoduo.upload_base.interfaces.b
    public void ao(com.xunmeng.pinduoduo.upload_base.entity.a aVar) {
        com.xunmeng.pinduoduo.image_search.e.b.b(this, aVar);
    }

    @Override // com.xunmeng.pinduoduo.image_search.i
    public void c(View view) {
        super.c(view);
    }

    @Override // com.xunmeng.pinduoduo.image_search.e.a
    public void c(com.xunmeng.pinduoduo.image_search.entity.f fVar) {
    }

    @Override // com.xunmeng.pinduoduo.upload_base.interfaces.b
    public void an(com.xunmeng.pinduoduo.upload_base.entity.a aVar, int i) {
        com.xunmeng.pinduoduo.image_search.e.b.a(this, aVar, i);
    }
}
