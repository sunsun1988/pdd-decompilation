package com.xunmeng.pinduoduo.image_search.featrueV4;

import android.animation.Animator;
import android.app.Activity;
import android.app.PddActivityThread;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.res.Configuration;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Looper;
import android.os.Vibrator;
import android.support.constraint.ConstraintLayout;
import android.support.v4.app.FragmentActivity;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.SurfaceHolder;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import com.aimi.android.common.cmt.CMTCallback;
import com.aimi.android.common.entity.ForwardProps;
import com.aimi.android.common.http.HttpCall;
import com.aimi.android.common.stat.EventTrackInfo;
import com.aimi.android.common.util.ActivityToastUtil;
import com.aimi.android.common.util.ToastUtil;
import com.google.devtools.build.android.desugar.runtime.ThrowableExtension;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.core.ab.AbTest;
import com.xunmeng.core.log.Logger;
import com.xunmeng.core.track.ITracker;
import com.xunmeng.core.track.api.pmm.params.c;
import com.xunmeng.pdd_av_foundation.androidcamera.config.j;
import com.xunmeng.pdd_av_foundation.androidcamera.listener.CameraOpenListener;
import com.xunmeng.pdd_av_foundation.androidcamera.listener.CameraSwitchListener;
import com.xunmeng.pdd_av_foundation.pdd_media_core.PDDMCBase.Size;
import com.xunmeng.pdd_av_foundation.pddlive.common.messagelist.rich.LiveChatRichSpan;
import com.xunmeng.pdd_av_foundation.pddvideocapturekitapi.base.monitor.Consts;
import com.xunmeng.pdd_av_foundation.pddvideocapturekitapi.base.service.EditAndPublishJsService;
import com.xunmeng.pinduoduo.api_router.interfaces.RouterService;
import com.xunmeng.pinduoduo.app_base_ui.helper.AlertDialogHelper;
import com.xunmeng.pinduoduo.base.activity.BaseActivity;
import com.xunmeng.pinduoduo.base.fragment.BaseFragment;
import com.xunmeng.pinduoduo.base.fragment.PDDFragment;
import com.xunmeng.pinduoduo.base.widget.loading.LoadingType;
import com.xunmeng.pinduoduo.basekit.commonutil.DeviceUtil;
import com.xunmeng.pinduoduo.basekit.http.entity.HttpError;
import com.xunmeng.pinduoduo.basekit.util.RomOsUtil;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.common.track.EventTrackSafetyUtils;
import com.xunmeng.pinduoduo.entity.BaseMedia;
import com.xunmeng.pinduoduo.image_search.a.b;
import com.xunmeng.pinduoduo.image_search.entity.box.ImageSearchBox;
import com.xunmeng.pinduoduo.image_search.entity.h;
import com.xunmeng.pinduoduo.image_search.featrueV4.ImageSearchFragmentV4;
import com.xunmeng.pinduoduo.image_search.h.q;
import com.xunmeng.pinduoduo.image_search.new_version.CaptureSurfaceView;
import com.xunmeng.pinduoduo.image_search.new_version.au;
import com.xunmeng.pinduoduo.image_search.new_version.localFocus.ImageSearchOutput;
import com.xunmeng.pinduoduo.image_search.new_version.localFocus.i;
import com.xunmeng.pinduoduo.image_search.new_version.localFocus.video.VideoScanTask;
import com.xunmeng.pinduoduo.image_search.widget.CodeJumpTipsView;
import com.xunmeng.pinduoduo.image_search.widget.sheet.AlbumBottomSheet;
import com.xunmeng.pinduoduo.popup.entity.PopupInfoModel;
import com.xunmeng.pinduoduo.popup.page.PopupLoadResult;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;
import com.xunmeng.pinduoduo.util.ImString;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class ImageSearchFragmentV4 extends PDDFragment implements View.OnClickListener, com.xunmeng.pinduoduo.image_search.c.c, au, com.xunmeng.pinduoduo.popup.page.a {
    private static int ar;
    private static boolean bf = com.xunmeng.pinduoduo.image_search.h.d.z();
    private static final boolean bg = com.xunmeng.pinduoduo.image_search.h.d.C();
    public static com.android.efix.a l;
    private com.xunmeng.pinduoduo.image_search.new_version.ac aB;
    private com.xunmeng.pinduoduo.image_search.new_version.w aC;
    private com.xunmeng.pinduoduo.image_search.entity.e aE;
    private View aF;
    private View aG;
    private View aH;
    private TextView aI;
    private CaptureSurfaceView aJ;
    private com.xunmeng.pdd_av_foundation.androidcamera.t aL;
    private int aM;
    private com.xunmeng.pinduoduo.image_search.new_version.localFocus.i aN;
    private AlbumBottomSheet aR;
    private ImageView aS;
    private SurfaceHolder aT;
    private com.xunmeng.pdd_av_foundation.androidcamera.g aU;
    private View aV;
    private byte[] aW;
    private int aX;
    private int aY;
    private int aZ;
    private String as;
    private String at;
    private String au;
    private Vibrator ax;
    private CodeJumpTipsView ay;
    private int ba;
    private volatile boolean bh;
    private com.xunmeng.pdd_av_foundation.pdd_media_core.PddFrame.h bp;
    boolean m;
    VideoScanTask n;
    @EventTrackInfo(key = "page_name", value = "pic_search")
    private String pageName;
    @EventTrackInfo(key = "pic_search_tab")
    private String searchTab;
    @EventTrackInfo(key = Consts.PAGE_SOURCE)
    private String source;
    @EventTrackInfo(key = "version", value = "new")
    private String version;
    @EventTrackInfo(key = "page_sn", value = "14038")
    private String pageSn = "14038";
    @EventTrackInfo(key = "search_met")
    private String searchMet = com.pushsdk.a.d;
    private int av = 0;
    private String aw = "search";
    private final boolean az = com.xunmeng.pinduoduo.image_search.api.a.a.a();
    private boolean aA = false;
    private boolean aD = false;
    private boolean aK = true;
    private boolean aO = false;
    private boolean aP = false;
    private boolean aQ = com.xunmeng.pinduoduo.image_search.h.d.d();
    private boolean bb = false;
    private boolean bc = false;
    private boolean bd = com.xunmeng.pinduoduo.image_search.h.d.u();
    private boolean be = com.xunmeng.pinduoduo.image_search.h.d.y();
    private boolean bi = true;
    private Runnable bj = new Runnable() { // from class: com.xunmeng.pinduoduo.image_search.featrueV4.ImageSearchFragmentV4.1
        @Override // java.lang.Runnable
        public void run() {
            if (!ImageSearchFragmentV4.this.isAdded() || ImageSearchFragmentV4.this.aI == null || !ImageSearchFragmentV4.this.aK || ImageSearchFragmentV4.this.aB == null) {
                return;
            }
            final String string = ImString.getString((int) R.string.app_image_search_capture_snapshot_focus_to_stable_hint);
            if (TextUtils.equals(ImageSearchFragmentV4.this.aI.getText(), string)) {
                PLog.logI(com.pushsdk.a.d, "\u0005\u00073IC", "0");
                return;
            }
            ImageSearchFragmentV4.this.aI.animate().cancel();
            if (ImageSearchFragmentV4.this.aI.getVisibility() == 0) {
                PLog.logI(com.pushsdk.a.d, "\u0005\u00073ID", "0");
                ImageSearchFragmentV4.this.aI.animate().setDuration(400L).alpha(0.0f).setListener(new com.xunmeng.pinduoduo.image_search.widget.e() { // from class: com.xunmeng.pinduoduo.image_search.featrueV4.ImageSearchFragmentV4.1.1
                    @Override // com.xunmeng.pinduoduo.image_search.widget.e, android.animation.Animator.AnimatorListener
                    public void onAnimationEnd(Animator animator) {
                        if (ImageSearchFragmentV4.this.aI != null) {
                            PLog.logI("Pdd.ImageSearchFragmentV4", "onAnimationEnd tvHint=" + ((Object) ImageSearchFragmentV4.this.aI.getText()), "0");
                            ImageSearchFragmentV4.this.aI.setAlpha(0.0f);
                            com.xunmeng.pinduoduo.aop_defensor.l.O(ImageSearchFragmentV4.this.aI, string);
                            ImageSearchFragmentV4.this.aI.animate().setListener(null).setDuration(400L).alpha(1.0f).start();
                        }
                    }
                }).start();
                return;
            }
            PLog.logI(com.pushsdk.a.d, "\u0005\u00073IE", "0");
            com.xunmeng.pinduoduo.aop_defensor.l.O(ImageSearchFragmentV4.this.aI, string);
        }
    };
    private volatile boolean bk = false;
    private boolean bl = false;
    private boolean bm = com.xunmeng.pinduoduo.apollo.a.l().s("app_image_search_camera_close_change_switch_5740", true);
    private Runnable bn = new Runnable(this) { // from class: com.xunmeng.pinduoduo.image_search.featrueV4.a

        /* renamed from: a  reason: collision with root package name */
        private final ImageSearchFragmentV4 f16442a;

        @Override // java.lang.Runnable
        public void run() {
            this.f16442a.aq();
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        {
            this.f16442a = this;
        }
    };
    private final com.xunmeng.pdd_av_foundation.androidcamera.c.e bo = new com.xunmeng.pdd_av_foundation.androidcamera.c.e() { // from class: com.xunmeng.pinduoduo.image_search.featrueV4.ImageSearchFragmentV4.3
        @Override // com.xunmeng.pdd_av_foundation.androidcamera.c.e
        public void c(byte[] bArr, int i, int i2, int i3, int i4) {
            ImageSearchFragmentV4.this.aW = bArr;
            ImageSearchFragmentV4.this.aX = i4;
            ImageSearchFragmentV4.this.aY = i;
            ImageSearchFragmentV4.this.aZ = i2;
            ImageSearchFragmentV4.this.ba = i3;
        }
    };
    private a bq = new a();

    /* compiled from: Pdd */
    /* renamed from: com.xunmeng.pinduoduo.image_search.featrueV4.ImageSearchFragmentV4$2  reason: invalid class name */
    /* loaded from: classes4.dex */
    public class AnonymousClass2 extends CMTCallback<com.xunmeng.pinduoduo.image_search.entity.h> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ ImageSearchOutput.QRCode f16434a;

        AnonymousClass2(ImageSearchOutput.QRCode qRCode) {
            this.f16434a = qRCode;
        }

        @Override // com.xunmeng.pinduoduo.basekit.http.callback.CommonCallback
        /* renamed from: c */
        public void onResponseSuccess(int i, com.xunmeng.pinduoduo.image_search.entity.h hVar) {
            h.a.C0686a a2;
            if (ImageSearchFragmentV4.this.isAdded() && hVar != null) {
                String c = hVar.c();
                if (hVar.e()) {
                    com.xunmeng.pinduoduo.image_search.g.c.b(ImageSearchFragmentV4.this.ay.getContext(), this.f16434a.getText(), c);
                    RouterService.getInstance().go(ImageSearchFragmentV4.this.getContext(), c, null);
                } else if (hVar.d()) {
                    h.a b = hVar.b();
                    if (b != null && (a2 = b.a()) != null) {
                        com.xunmeng.pinduoduo.image_search.g.c.b(ImageSearchFragmentV4.this.getContext(), null, a2.d());
                    }
                    com.xunmeng.pinduoduo.image_search.h.q.i(ImageSearchFragmentV4.this.getContext(), hVar.b(), new q.a() { // from class: com.xunmeng.pinduoduo.image_search.featrueV4.ImageSearchFragmentV4.2.1
                        @Override // com.xunmeng.pinduoduo.image_search.h.q.a
                        public void b(h.a.C0686a c0686a) {
                            if (c0686a != null && !TextUtils.isEmpty(c0686a.d())) {
                                RouterService.getInstance().go(ImageSearchFragmentV4.this.getContext(), c0686a.d(), null);
                                return;
                            }
                            ImageSearchFragmentV4.this.aA = false;
                            com.xunmeng.pinduoduo.chat.api.foundation.m.a(ImageSearchFragmentV4.this.aB, ad.f16446a);
                            ImageSearchFragmentV4.this.ay.setVisibility(8);
                        }

                        @Override // com.xunmeng.pinduoduo.image_search.h.q.a
                        public void c(h.a.C0686a c0686a) {
                            if (c0686a != null && !TextUtils.isEmpty(c0686a.d())) {
                                RouterService.getInstance().go(ImageSearchFragmentV4.this.getContext(), c0686a.d(), null);
                                return;
                            }
                            ImageSearchFragmentV4.this.aA = false;
                            com.xunmeng.pinduoduo.chat.api.foundation.m.a(ImageSearchFragmentV4.this.aB, ae.f16447a);
                            ImageSearchFragmentV4.this.ay.setVisibility(8);
                        }

                        @Override // com.xunmeng.pinduoduo.image_search.h.q.a
                        public void d() {
                            ImageSearchFragmentV4.this.aA = false;
                            com.xunmeng.pinduoduo.chat.api.foundation.m.a(ImageSearchFragmentV4.this.aB, af.f16448a);
                            ImageSearchFragmentV4.this.ay.setVisibility(8);
                        }

                        @Override // com.xunmeng.pinduoduo.image_search.h.q.a
                        public void e() {
                            com.xunmeng.pinduoduo.image_search.h.u.a(this);
                        }
                    });
                }
            }
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public final /* synthetic */ void d(DialogInterface dialogInterface) {
            ImageSearchFragmentV4.this.bc = false;
            ImageSearchFragmentV4.this.aA = false;
            ImageSearchFragmentV4.this.bs(0);
            ImageSearchFragmentV4.this.ay.setVisibility(8);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public final /* synthetic */ void e(DialogInterface dialogInterface) {
            ImageSearchFragmentV4.this.bc = false;
            ImageSearchFragmentV4.this.aA = false;
            ImageSearchFragmentV4.this.bs(0);
            ImageSearchFragmentV4.this.ay.setVisibility(8);
        }

        @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
        public void onEndCall() {
            super.onEndCall();
            if (!ImageSearchFragmentV4.this.isAdded()) {
                return;
            }
            ImageSearchFragmentV4.this.hideLoading();
        }

        @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
        public void onFailure(Exception exc) {
            super.onFailure(exc);
            if (!ImageSearchFragmentV4.this.isAdded()) {
                return;
            }
            Logger.e("Pdd.ImageSearchFragmentV4", "onFailure " + ImString.get(R.string.app_image_search_qr_code_fail) + "，flag=" + ImageSearchFragmentV4.this.bc, exc);
            if (ImageSearchFragmentV4.this.bc && com.xunmeng.pinduoduo.image_search.h.d.t()) {
                return;
            }
            ImageSearchFragmentV4.this.bc = true;
            AlertDialogHelper.build(ImageSearchFragmentV4.this.getContext()).title(ImString.get(R.string.app_image_search_qr_code_fail)).cancelable(false).showCloseBtn(true).canceledOnTouchOutside(false).confirm().cancel().onDismiss(new DialogInterface.OnDismissListener(this) { // from class: com.xunmeng.pinduoduo.image_search.featrueV4.ab

                /* renamed from: a  reason: collision with root package name */
                private final ImageSearchFragmentV4.AnonymousClass2 f16444a;

                @Override // android.content.DialogInterface.OnDismissListener
                public void onDismiss(DialogInterface dialogInterface) {
                    this.f16444a.e(dialogInterface);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f16444a = this;
                }
            }).show();
        }

        @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
        public void onResponseError(int i, HttpError httpError) {
            super.onResponseError(i, httpError);
            if (!ImageSearchFragmentV4.this.isAdded()) {
                return;
            }
            Logger.logE("Pdd.ImageSearchFragmentV4", "onResponseError " + ImString.get(R.string.app_image_search_qr_code_fail) + " " + i + "，flag=" + ImageSearchFragmentV4.this.bc, "0");
            if (ImageSearchFragmentV4.this.bc && com.xunmeng.pinduoduo.image_search.h.d.t()) {
                return;
            }
            ImageSearchFragmentV4.this.bc = true;
            AlertDialogHelper.build(ImageSearchFragmentV4.this.getContext()).title(ImString.get(R.string.app_image_search_qr_code_fail)).cancelable(false).showCloseBtn(true).canceledOnTouchOutside(false).confirm().cancel().onDismiss(new DialogInterface.OnDismissListener(this) { // from class: com.xunmeng.pinduoduo.image_search.featrueV4.ac

                /* renamed from: a  reason: collision with root package name */
                private final ImageSearchFragmentV4.AnonymousClass2 f16445a;

                @Override // android.content.DialogInterface.OnDismissListener
                public void onDismiss(DialogInterface dialogInterface) {
                    this.f16445a.d(dialogInterface);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f16445a = this;
                }
            }).show();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: Pdd */
    /* loaded from: classes4.dex */
    public class a implements com.xunmeng.pdd_av_foundation.androidcamera.listener.j {
        private a() {
        }

        @Override // com.xunmeng.pdd_av_foundation.androidcamera.listener.j
        public void af(com.xunmeng.pdd_av_foundation.pdd_media_core.PddFrame.g gVar) {
            if (ImageSearchFragmentV4.this.m) {
                PLog.logI(com.pushsdk.a.d, "\u0005\u00073IY", "0");
            }
            if (gVar instanceof com.xunmeng.pdd_av_foundation.pdd_media_core.PddFrame.h) {
                com.xunmeng.pdd_av_foundation.pdd_media_core.PddFrame.h hVar = (com.xunmeng.pdd_av_foundation.pdd_media_core.PddFrame.h) gVar;
                if (hVar.k() != null) {
                    ImageSearchFragmentV4.this.bp = hVar;
                    return;
                }
            }
            PLog.logE(com.pushsdk.a.d, "\u0005\u00073IZ", "0");
            ImageSearchFragmentV4.this.bV("1");
            ImageSearchFragmentV4.this.bp = null;
        }
    }

    /* compiled from: Pdd */
    /* loaded from: classes4.dex */
    public interface b {
        void a(boolean z, String str);
    }

    private void bA() {
        if (com.android.efix.d.c(new Object[0], this, l, false, 22144).f1422a || !isAdded()) {
            return;
        }
        if (!com.xunmeng.pinduoduo.image_search.api.a.e.a()) {
            com.xunmeng.pinduoduo.image_search.g.a.e(this, "android.permission.WRITE_EXTERNAL_STORAGE");
            com.xunmeng.pinduoduo.image_search.api.a.e.b(new com.xunmeng.pinduoduo.permission.scene_manager.c(this) { // from class: com.xunmeng.pinduoduo.image_search.featrueV4.d
                private final ImageSearchFragmentV4 c;

                @Override // com.xunmeng.pinduoduo.permission.scene_manager.c
                public void a(boolean z) {
                    this.c.y(z);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.c = this;
                }

                @Override // com.xunmeng.pinduoduo.permission.scene_manager.c
                public void b(boolean z, com.xunmeng.pinduoduo.permission.scene_manager.e eVar) {
                    com.xunmeng.pinduoduo.permission.scene_manager.d.a(this, z, eVar);
                }
            });
            return;
        }
        com.xunmeng.pinduoduo.image_search.h.q.f(this);
    }

    private void bB() {
        if (com.android.efix.d.c(new Object[0], this, l, false, 22148).f1422a) {
            return;
        }
        com.xunmeng.pinduoduo.image_search.g.a.f(this, "android.permission.WRITE_EXTERNAL_STORAGE", false);
    }

    private void bC() {
        if (com.android.efix.d.c(new Object[0], this, l, false, 22149).f1422a) {
            return;
        }
        com.xunmeng.pinduoduo.image_search.g.a.f(this, "android.permission.WRITE_EXTERNAL_STORAGE", true);
        bA();
    }

    private void bD(boolean z) {
        JSONObject jSONObject;
        String str;
        float f;
        boolean z2 = true;
        int i = 0;
        if (com.android.efix.d.c(new Object[]{new Byte(z ? (byte) 1 : (byte) 0)}, this, l, false, 22152).f1422a) {
            return;
        }
        if (z) {
            str = com.xunmeng.pinduoduo.image_search.new_version.localFocus.a.f();
            this.aK = true;
        } else {
            try {
                jSONObject = com.xunmeng.pinduoduo.aop_defensor.k.a(com.xunmeng.pinduoduo.apollo.a.l().y("search.image_search_capture_hint", "{}"));
            } catch (JSONException e) {
                PLog.e("Pdd.ImageSearchFragmentV4", e);
                jSONObject = new JSONObject();
            }
            String optString = jSONObject.optString(LiveChatRichSpan.CONTENT_TYPE_CONTENT, ImString.get(R.string.app_image_search_capture_snapshot_focus_hint));
            this.aK = jSONObject.optBoolean("show_hint", true);
            str = optString;
        }
        if (this.aI != null) {
            z2 = (TextUtils.isEmpty(this.at) || !com.xunmeng.pinduoduo.image_search.h.k.m()) ? false : false;
            TextView textView = this.aI;
            if (z2) {
                str = this.at;
            }
            com.xunmeng.pinduoduo.aop_defensor.l.O(textView, str);
            TextView textView2 = this.aI;
            if (com.xunmeng.pinduoduo.aop_defensor.l.R("10349", this.source) && z2) {
                f = com.xunmeng.pinduoduo.app_search_common.g.g.h;
            } else {
                f = 0.0f;
            }
            textView2.setLineSpacing(f, 1.0f);
            TextView textView3 = this.aI;
            if (!this.aK) {
                i = 8;
            }
            textView3.setVisibility(i);
        }
    }

    private void bE(View view) {
        FragmentActivity activity;
        Size size;
        if (com.android.efix.d.c(new Object[]{view}, this, l, false, 22174).f1422a || (activity = getActivity()) == null) {
            return;
        }
        this.aU = com.xunmeng.pdd_av_foundation.androidcamera.g.ag(activity, com.xunmeng.pdd_av_foundation.androidcamera.config.g.f().l(false).k(false).g(false).h(true).m());
        if (com.xunmeng.pinduoduo.image_search.h.d.j()) {
            size = new Size(720, 1280);
        } else {
            size = new Size(1080, 1920);
        }
        j.a v = com.xunmeng.pdd_av_foundation.androidcamera.config.j.a().u(1).v(this.m);
        this.aM = 0;
        j.a s = v.s(0);
        if (AbTest.instance().isFlowControl("ab_img_search_camera1_60400", false)) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00073L2", "0");
            s.r(1);
        } else if (AbTest.instance().isFlowControl("ab_img_search_fold_camera1_60400", false) && com.xunmeng.pinduoduo.basekit.c.d.a()) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00073Lc", "0");
            s.r(1);
        }
        com.xunmeng.pdd_av_foundation.androidcamera.t d = com.xunmeng.pdd_av_foundation.androidcamera.t.d(activity, com.xunmeng.pdd_av_foundation.androidcamera.config.j.a().z("image_search").s(0).y(activity).t(size).A());
        this.aL = d;
        this.aU.aw(d);
        if (com.xunmeng.pinduoduo.image_search.h.k.c()) {
            this.aU.aV(this.bo);
        } else {
            this.aU.aU(this.bo);
        }
        this.aV = this.aU.ax();
        if (view instanceof ViewGroup) {
            ((ViewGroup) view.findViewById(R.id.pdd_res_0x7f0903d1)).addView(this.aV, new FrameLayout.LayoutParams(-1, -1, 17));
        }
    }

    private void bF(View view) {
        Size size;
        if (com.android.efix.d.c(new Object[]{view}, this, l, false, 22177).f1422a) {
            return;
        }
        this.m = com.xunmeng.pinduoduo.apollo.a.l().s("app_image_search_xcamera_debug_mode_5540", false);
        com.xunmeng.pdd_av_foundation.androidcamera.CaptureSurfaceView captureSurfaceView = (com.xunmeng.pdd_av_foundation.androidcamera.CaptureSurfaceView) view.findViewById(R.id.pdd_res_0x7f0903db);
        j.a v = com.xunmeng.pdd_av_foundation.androidcamera.config.j.a().u(1).v(this.m);
        this.aM = 0;
        j.a s = v.s(0);
        if (AbTest.instance().isFlowControl("ab_img_search_camera1_60400", false)) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00073L2", "0");
            s.r(1);
        } else if (AbTest.instance().isFlowControl("ab_img_search_fold_camera1_60400", false) && com.xunmeng.pinduoduo.basekit.c.d.a()) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00073Lc", "0");
            s.r(1);
        }
        FragmentActivity activity = getActivity();
        if (activity != null) {
            s.y(activity);
        }
        if (com.xunmeng.pinduoduo.image_search.h.d.j()) {
            size = new Size(720, 1280);
        } else {
            size = new Size(1080, 1920);
        }
        if (activity instanceof BaseActivity) {
            com.xunmeng.pdd_av_foundation.androidcamera.t d = com.xunmeng.pdd_av_foundation.androidcamera.t.d(activity, s.A());
            this.aL = d;
            if (d != null) {
                d.ac(this.bq);
                this.aL.ak("image_search");
            }
        }
        if (captureSurfaceView != null) {
            if (com.xunmeng.pinduoduo.image_search.api.a.a.c() && Build.VERSION.SDK_INT > 24 && activity != null && activity.isInMultiWindowMode()) {
                Configuration configuration = getResources().getConfiguration();
                captureSurfaceView.setAspectRatio((configuration.screenHeightDp * 1.0f) / configuration.screenWidthDp);
            } else {
                captureSurfaceView.setAspectRatio(size.getHeight() / (size.getWidth() + 0.0f));
            }
            SurfaceHolder holder = captureSurfaceView.getHolder();
            holder.setFixedSize(size.getHeight(), size.getWidth());
            holder.addCallback(new SurfaceHolder.Callback() { // from class: com.xunmeng.pinduoduo.image_search.featrueV4.ImageSearchFragmentV4.4
                @Override // android.view.SurfaceHolder.Callback
                public void surfaceChanged(SurfaceHolder surfaceHolder, int i, int i2, int i3) {
                    PLog.logI(com.pushsdk.a.d, "\u0005\u00073IX", "0");
                }

                @Override // android.view.SurfaceHolder.Callback
                public void surfaceCreated(SurfaceHolder surfaceHolder) {
                    ImageSearchFragmentV4.this.aT = surfaceHolder;
                    boolean q = ImageSearchFragmentV4.this.q();
                    PLog.logI("Pdd.ImageSearchFragmentV4", "open camera surfaceCreated isAppBackground=" + q, "0");
                    if (!q && ImageSearchFragmentV4.this.aL != null && !ImageSearchFragmentV4.this.aL.t()) {
                        PLog.logI(com.pushsdk.a.d, "\u0005\u00073IA", "0");
                        if (ImageSearchFragmentV4.this.bG()) {
                            ImageSearchFragmentV4.this.bO();
                        }
                    }
                    ImageSearchFragmentV4.this.bb = true;
                }

                @Override // android.view.SurfaceHolder.Callback
                public void surfaceDestroyed(SurfaceHolder surfaceHolder) {
                    PLog.logI(com.pushsdk.a.d, "\u0005\u00073J8", "0");
                    ImageSearchFragmentV4.this.bb = false;
                    if (ImageSearchFragmentV4.this.aL != null) {
                        ImageSearchFragmentV4.this.aL.h();
                    }
                    ImageSearchFragmentV4.this.aT = null;
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean bG() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, l, false, 22190);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        if (!com.xunmeng.pinduoduo.apollo.a.l().s("app_image_search_me_front_judgment_switch_5560", true)) {
            return true;
        }
        if (!RomOsUtil.b()) {
            PLog.logI(com.pushsdk.a.d, "\u0005\u00073LO", "0");
            return true;
        }
        boolean k = k();
        PLog.logI("Pdd.ImageSearchFragmentV4", "isMiuiFilter  isTop:" + k, "0");
        return k;
    }

    private void bH() {
        if (com.android.efix.d.c(new Object[0], this, l, false, 22192).f1422a || this.aL == null) {
            return;
        }
        if (com.xunmeng.pinduoduo.image_search.h.k.d()) {
            this.aL.l(bI());
        } else {
            this.aL.k(this.aT, bI());
        }
    }

    private CameraSwitchListener bI() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, l, false, 22194);
        if (c.f1422a) {
            return (CameraSwitchListener) c.b;
        }
        return new CameraSwitchListener() { // from class: com.xunmeng.pinduoduo.image_search.featrueV4.ImageSearchFragmentV4.5
            @Override // com.xunmeng.pdd_av_foundation.androidcamera.listener.CameraSwitchListener
            public void onCameraSwitched(int i) {
                if (ImageSearchFragmentV4.this.aL != null && ImageSearchFragmentV4.this.aL.p() && ImageSearchFragmentV4.this.aC != null && Build.VERSION.SDK_INT >= 16) {
                    ImageSearchFragmentV4.this.aC.e();
                }
                ImageSearchFragmentV4.this.aM = i;
                if (com.xunmeng.pinduoduo.apollo.a.l().s("app_image_search_toggle_reset_feedId_5900", true) && ImageSearchFragmentV4.this.aB != null) {
                    ImageSearchFragmentV4.this.aB.D();
                }
                PLog.logI(com.pushsdk.a.d, "\u0005\u00073Iy\u0005\u0007%s", "0", Integer.valueOf(i));
            }

            @Override // com.xunmeng.pdd_av_foundation.androidcamera.listener.CameraSwitchListener
            public void onCameraSwitchError(int i) {
                if (com.xunmeng.pinduoduo.image_search.h.d.k()) {
                    com.xunmeng.pinduoduo.app_search_common.g.c.a(548881, ImString.get(R.string.app_image_search_toggle_camera_failed));
                }
                ActivityToastUtil.showActivityToast(ImageSearchFragmentV4.this.getActivity(), ImString.get(R.string.app_image_search_toggle_camera_failed));
            }
        };
    }

    private void bJ() {
        final com.xunmeng.pinduoduo.image_search.entity.f bK;
        if (com.android.efix.d.c(new Object[0], this, l, false, 22195).f1422a) {
            return;
        }
        Context context = getContext();
        if (context instanceof BaseActivity) {
            boolean w = com.xunmeng.pinduoduo.image_search.h.d.w();
            if (!((BaseActivity) context).isWindowFocus() && w) {
                Logger.logE(com.pushsdk.a.d, "\u0005\u00073M4", "0");
                return;
            }
        }
        PLog.logI(com.pushsdk.a.d, "\u0005\u00073M5", "0");
        com.xunmeng.pdd_av_foundation.pdd_media_core.PddFrame.h hVar = this.bp;
        if (com.xunmeng.pinduoduo.image_search.h.k.d()) {
            bK = bL(this.aW, this.aY, this.aZ, this.ba, this.aX);
        } else {
            bK = bK(hVar);
        }
        if (bK == null) {
            PLog.logE(com.pushsdk.a.d, "\u0005\u00073Mg", "0");
            return;
        }
        if (com.xunmeng.pinduoduo.image_search.new_version.localFocus.p.b().e()) {
            if (com.xunmeng.pinduoduo.image_search.h.d.D()) {
                com.xunmeng.pinduoduo.image_search.h.g.d(com.xunmeng.pinduoduo.image_search.h.g.f16470a);
            }
            ThreadPool.getInstance().computeTask(ThreadBiz.Search, "ImageSearchFragmentV4#snapCature", new Runnable(this, bK) { // from class: com.xunmeng.pinduoduo.image_search.featrueV4.g

                /* renamed from: a  reason: collision with root package name */
                private final ImageSearchFragmentV4 f16453a;
                private final com.xunmeng.pinduoduo.image_search.entity.f b;

                @Override // java.lang.Runnable
                public void run() {
                    this.f16453a.u(this.b);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f16453a = this;
                    this.b = bK;
                }
            });
        } else if (this.aB != null) {
            if (com.xunmeng.pinduoduo.image_search.h.d.D()) {
                com.xunmeng.pinduoduo.image_search.h.g.d(com.xunmeng.pinduoduo.image_search.h.g.b);
            }
            this.aB.s(bK);
        }
        this.bp = null;
    }

    private com.xunmeng.pinduoduo.image_search.entity.f bK(com.xunmeng.pdd_av_foundation.pdd_media_core.PddFrame.h hVar) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{hVar}, this, l, false, 22196);
        if (c.f1422a) {
            return (com.xunmeng.pinduoduo.image_search.entity.f) c.b;
        }
        if (hVar != null && hVar.k() != null) {
            return bL(hVar.k(), hVar.i(), hVar.j(), hVar.h(), hVar.b());
        }
        bV("2");
        PLog.logI(com.pushsdk.a.d, "\u0005\u00073Mh", "0");
        return null;
    }

    private com.xunmeng.pinduoduo.image_search.entity.f bL(byte[] bArr, int i, int i2, int i3, int i4) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{bArr, new Integer(i), new Integer(i2), new Integer(i3), new Integer(i4)}, this, l, false, 22197);
        if (c.f1422a) {
            return (com.xunmeng.pinduoduo.image_search.entity.f) c.b;
        }
        if (bArr == null) {
            return null;
        }
        com.xunmeng.pdd_av_foundation.pdd_media_core.util.i.a(bArr, "Pdd.ImageSearchFragmentV4");
        com.xunmeng.pinduoduo.image_search.entity.f c2 = new com.xunmeng.pinduoduo.image_search.entity.f().l(i3).n(false).b(this.aM).k(i4).e(com.xunmeng.pinduoduo.image_search.api.a.b.a()).c(new Size(i, i2));
        c2.i(ByteBuffer.wrap(bArr));
        return c2;
    }

    private void bM() {
        if (com.android.efix.d.c(new Object[0], this, l, false, 22200).f1422a) {
            return;
        }
        EventTrackSafetyUtils.with(this).pageElSn(1034334).impr().track();
        EventTrackSafetyUtils.with(this).pageElSn(8492401).impr().track();
        com.xunmeng.pinduoduo.image_search.api.a.e.d(new com.xunmeng.pinduoduo.permission.scene_manager.c(this) { // from class: com.xunmeng.pinduoduo.image_search.featrueV4.h
            private final ImageSearchFragmentV4 c;

            @Override // com.xunmeng.pinduoduo.permission.scene_manager.c
            public void a(boolean z) {
                this.c.t(z);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.c = this;
            }

            @Override // com.xunmeng.pinduoduo.permission.scene_manager.c
            public void b(boolean z, com.xunmeng.pinduoduo.permission.scene_manager.e eVar) {
                com.xunmeng.pinduoduo.permission.scene_manager.d.a(this, z, eVar);
            }
        });
    }

    private void bN() {
        boolean z;
        if (com.android.efix.d.c(new Object[0], this, l, false, 22201).f1422a) {
            return;
        }
        if (com.xunmeng.pinduoduo.image_search.h.k.d()) {
            com.xunmeng.pdd_av_foundation.androidcamera.t tVar = this.aL;
            if (tVar != null) {
                tVar.f(new CameraOpenListener() { // from class: com.xunmeng.pinduoduo.image_search.featrueV4.ImageSearchFragmentV4.6
                    @Override // com.xunmeng.pdd_av_foundation.androidcamera.listener.CameraOpenListener
                    public void onCameraOpened() {
                        int unused = ImageSearchFragmentV4.ar = 0;
                        ImageSearchFragmentV4.bT(true);
                        PLog.logI(com.pushsdk.a.d, "\u0005\u00073J0", "0");
                    }

                    @Override // com.xunmeng.pdd_av_foundation.androidcamera.listener.CameraOpenListener
                    public void onCameraOpenError(int i) {
                        ImageSearchFragmentV4.this.bP(i);
                    }
                });
                return;
            }
            return;
        }
        com.xunmeng.pdd_av_foundation.androidcamera.t tVar2 = this.aL;
        if (tVar2 != null && this.aT != null) {
            PLog.logI(com.pushsdk.a.d, "\u0005\u00073MD", "0");
            this.aL.g(this.aT, new CameraOpenListener() { // from class: com.xunmeng.pinduoduo.image_search.featrueV4.ImageSearchFragmentV4.7
                @Override // com.xunmeng.pdd_av_foundation.androidcamera.listener.CameraOpenListener
                public void onCameraOpened() {
                    int unused = ImageSearchFragmentV4.ar = 0;
                    ImageSearchFragmentV4.bT(true);
                    PLog.logI(com.pushsdk.a.d, "\u0005\u00073J0", "0");
                }

                @Override // com.xunmeng.pdd_av_foundation.androidcamera.listener.CameraOpenListener
                public void onCameraOpenError(int i) {
                    ImageSearchFragmentV4.this.bP(i);
                }
            });
            return;
        }
        Object[] objArr = new Object[2];
        if (tVar2 != null) {
            z = true;
        } else {
            z = false;
        }
        objArr[0] = String.valueOf(z);
        objArr[1] = String.valueOf(this.aT != null);
        Logger.logE(com.pushsdk.a.d, "\u0005\u00073ME\u0005\u0007%s\u0005\u0007%s", "0", objArr);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void bO() {
        if (com.android.efix.d.c(new Object[0], this, l, false, 22209).f1422a) {
            return;
        }
        if (com.xunmeng.pinduoduo.image_search.api.a.e.c()) {
            bN();
        } else {
            bM();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void bP(int i) {
        if (com.android.efix.d.c(new Object[]{new Integer(i)}, this, l, false, 22215).f1422a) {
            return;
        }
        bT(false);
        boolean c = com.xunmeng.pinduoduo.image_search.api.a.e.c();
        PLog.logE("Pdd.ImageSearchFragmentV4", "open camera failed, destroy this and go back Permission:" + c, "0");
        if (com.xunmeng.pinduoduo.image_search.h.d.k()) {
            HashMap hashMap = new HashMap();
            com.xunmeng.pinduoduo.aop_defensor.l.K(hashMap, "reason", String.valueOf(i));
            com.xunmeng.pinduoduo.aop_defensor.l.K(hashMap, "permission", String.valueOf(c));
            com.xunmeng.pinduoduo.app_search_common.g.c.b(548882, "打开相机失败", hashMap);
        }
        if (!c && com.xunmeng.pinduoduo.image_search.h.d.o()) {
            Logger.logE(com.pushsdk.a.d, "\u0005\u00073MQ", "0");
            bU();
            return;
        }
        bQ(getContext());
        Logger.logW("Pdd.ImageSearchFragmentV4", "onCameraOpenedError: " + i, "0");
        finish();
    }

    private void bQ(Context context) {
        int A;
        if (com.android.efix.d.c(new Object[]{context}, this, l, false, 22221).f1422a || (A = com.xunmeng.pinduoduo.image_search.h.d.A()) <= 0) {
            return;
        }
        int i = ar + 1;
        ar = i;
        if (i >= A) {
            Logger.logW("Pdd.ImageSearchFragmentV4", "recordAndShowTips: " + A, "0");
            ToastUtil.showLongToast(context, ImString.get(R.string.app_image_search_open_camera_error));
        }
    }

    private void bR() {
        if (com.android.efix.d.c(new Object[0], this, l, false, 22224).f1422a) {
            return;
        }
        this.aD = true;
        com.xunmeng.pinduoduo.image_search.g.a.f(this, "android.permission.CAMERA", false);
    }

    private void bS() {
        if (com.android.efix.d.c(new Object[0], this, l, false, 22228).f1422a) {
            return;
        }
        this.aD = true;
        com.xunmeng.pinduoduo.image_search.g.a.f(this, "android.permission.CAMERA", true);
        bN();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void bT(boolean z) {
        if (com.android.efix.d.c(new Object[]{new Byte(z ? (byte) 1 : (byte) 0)}, null, l, true, 22231).f1422a) {
            return;
        }
        boolean isFlowControl = AbTest.instance().isFlowControl("ab_image_search_camera_open_6190", false);
        String str = "0";
        Logger.logI("Pdd.ImageSearchFragmentV4", "camera open state=" + z, "0");
        if (!isFlowControl) {
            return;
        }
        HashMap hashMap = new HashMap();
        if (z) {
            str = "1";
        }
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "camera_open", str);
        ITracker.PMMReport().customReport(new c.a().q(90561L).l(hashMap).v());
    }

    private void bU() {
        if (com.android.efix.d.c(new Object[0], this, l, false, 22232).f1422a) {
            return;
        }
        final FragmentActivity activity = getActivity();
        if (activity == null) {
            ToastUtil.showCustomToast(ImString.getString((int) R.string.app_image_search_v4_camera_permission_toast));
        } else {
            AlertDialogHelper.build(getContext()).title(ImString.getString((int) R.string.app_image_search_v4_camera_permission_title)).content(ImString.getString((int) R.string.app_image_search_v4_camera_permission_content)).cancelable(false).showCloseBtn(true).canceledOnTouchOutside(false).confirm(ImString.getString((int) R.string.app_image_search_v4_camera_permission_confirm)).cancel(ImString.getString((int) R.string.app_image_search_v4_camera_permission_cancel)).onDismiss(new DialogInterface.OnDismissListener(this) { // from class: com.xunmeng.pinduoduo.image_search.featrueV4.i

                /* renamed from: a  reason: collision with root package name */
                private final ImageSearchFragmentV4 f16454a;

                @Override // android.content.DialogInterface.OnDismissListener
                public void onDismiss(DialogInterface dialogInterface) {
                    this.f16454a.s(dialogInterface);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f16454a = this;
                }
            }).onConfirm(new View.OnClickListener(this, activity) { // from class: com.xunmeng.pinduoduo.image_search.featrueV4.j

                /* renamed from: a  reason: collision with root package name */
                private final ImageSearchFragmentV4 f16455a;
                private final Activity b;

                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    this.f16455a.r(this.b, view);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f16455a = this;
                    this.b = activity;
                }
            }).show();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void bV(String str) {
        if (!com.android.efix.d.c(new Object[]{str}, this, l, false, 22239).f1422a && com.xunmeng.pinduoduo.apollo.a.l().s("app_image_search_report_data_error_5520", true)) {
            EventTrackSafetyUtils.with(getActivity()).pageElSn(4812752).append("error_type", str).impr().track();
        }
    }

    private void br(final BaseMedia baseMedia, final b bVar) {
        if (com.android.efix.d.c(new Object[]{baseMedia, bVar}, this, l, false, 22098).f1422a) {
            return;
        }
        ThreadPool.getInstance().computeTask(ThreadBiz.Search, "ImageSearchFragmentV4#saveBitmapToFile", new Runnable(this, baseMedia, bVar) { // from class: com.xunmeng.pinduoduo.image_search.featrueV4.b

            /* renamed from: a  reason: collision with root package name */
            private final ImageSearchFragmentV4 f16449a;
            private final BaseMedia b;
            private final ImageSearchFragmentV4.b c;

            @Override // java.lang.Runnable
            public void run() {
                this.f16449a.N(this.b, this.c);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f16449a = this;
                this.b = baseMedia;
                this.c = bVar;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void bs(int i) {
        AlbumBottomSheet albumBottomSheet;
        if (!com.android.efix.d.c(new Object[]{new Integer(i)}, this, l, false, 22113).f1422a && this.aB != null) {
            if (!this.az || (albumBottomSheet = this.aR) == null || !albumBottomSheet.K()) {
                PLog.logI(com.pushsdk.a.d, "\u0005\u00073JY\u0005\u0007%s", "0", Integer.valueOf(i));
                int f = com.xunmeng.pinduoduo.image_search.new_version.y.a().f();
                com.xunmeng.pinduoduo.image_search.new_version.y.a().i(i);
                if (i > f) {
                    com.xunmeng.pinduoduo.image_search.new_version.y.a().k(0);
                } else {
                    com.xunmeng.pinduoduo.image_search.new_version.y.a().k(Math.max(f - i, 0));
                }
                this.aB.t();
            }
        }
    }

    private void bt() {
        if (com.android.efix.d.c(new Object[0], this, l, false, 22116).f1422a) {
            return;
        }
        bu(true);
    }

    private void bu(boolean z) {
        com.xunmeng.pinduoduo.image_search.new_version.ac acVar;
        if (!com.android.efix.d.c(new Object[]{new Byte(z ? (byte) 1 : (byte) 0)}, this, l, false, 22117).f1422a && (acVar = this.aB) != null) {
            acVar.u(z);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: bv */
    public void aq() {
        if (com.android.efix.d.c(new Object[0], this, l, false, 22120).f1422a || bw()) {
            return;
        }
        if (Looper.myLooper() == Looper.getMainLooper()) {
            if (this.az) {
                AlbumBottomSheet albumBottomSheet = this.aR;
                if (albumBottomSheet != null) {
                    albumBottomSheet.setRecShowing(false);
                    return;
                }
                return;
            }
            this.aE = null;
            View view = this.aF;
            if (view != null) {
                com.xunmeng.pinduoduo.aop_defensor.l.T(view, 8);
            }
            com.xunmeng.pinduoduo.aop_defensor.l.T(this.aH, 8);
            return;
        }
        ThreadPool.getInstance().getMainHandler(ThreadBiz.Search).post("ImageSearchFragmentV4#hideGalleryRecPopup", this.bn);
    }

    private boolean bw() {
        View view;
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, l, false, 22124);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return (this.az || (view = this.aF) == null || view.getVisibility() == 0 || this.aH.getVisibility() == 0) ? false : true;
    }

    private void bx(View view) {
        boolean z;
        if (com.android.efix.d.c(new Object[]{view}, this, l, false, 22127).f1422a) {
            return;
        }
        final View findViewById = view.findViewById(R.id.pdd_res_0x7f0908ad);
        View findViewById2 = view.findViewById(R.id.pdd_res_0x7f0908c7);
        final View findViewById3 = view.findViewById(R.id.pdd_res_0x7f0908c9);
        View findViewById4 = view.findViewById(R.id.pdd_res_0x7f0908c4);
        this.aG = findViewById4;
        if (this.az && findViewById4 != null) {
            com.xunmeng.pinduoduo.aop_defensor.l.T(findViewById4, 8);
        }
        View findViewById5 = view.findViewById(R.id.pdd_res_0x7f090a9a);
        this.aF = view.findViewById(R.id.pdd_res_0x7f090e83);
        this.aH = view.findViewById(R.id.pdd_res_0x7f090c5a);
        this.aI = (TextView) view.findViewById(R.id.pdd_res_0x7f0918f2);
        this.aS = (ImageView) view.findViewById(R.id.pdd_res_0x7f090b77);
        final View findViewById6 = view.findViewById(R.id.pdd_res_0x7f090be7);
        boolean z2 = bg;
        if (z2 && findViewById6 != null) {
            com.xunmeng.pinduoduo.aop_defensor.l.T(findViewById6, 8);
        }
        TextView textView = this.aI;
        if (textView != null) {
            ConstraintLayout.LayoutParams layoutParams = (ConstraintLayout.LayoutParams) textView.getLayoutParams();
            if (com.xunmeng.pinduoduo.image_search.h.k.p() && this.az) {
                layoutParams.verticalBias = 0.58f;
            } else {
                layoutParams.verticalBias = 0.68f;
            }
            this.aI.setLayoutParams(layoutParams);
            if (z2) {
                this.aI.setLineSpacing(com.xunmeng.pinduoduo.business_ui.a.a.l, 1.0f);
            }
        }
        AlbumBottomSheet albumBottomSheet = (AlbumBottomSheet) view.findViewById(R.id.pdd_res_0x7f091cb1);
        this.aR = albumBottomSheet;
        if (albumBottomSheet != null) {
            if (this.az) {
                if (com.xunmeng.pinduoduo.app_search_common.g.a.c() && this.av == 1) {
                    z = true;
                } else {
                    z = false;
                }
                if (z) {
                    this.aR.setSheetCollapsed(false);
                    bt();
                    com.xunmeng.pinduoduo.aop_defensor.l.T(findViewById, 8);
                    View view2 = this.aG;
                    if (view2 != null) {
                        com.xunmeng.pinduoduo.aop_defensor.l.T(view2, 8);
                    }
                    com.xunmeng.pinduoduo.aop_defensor.l.T(findViewById3, 8);
                    if (findViewById6 != null) {
                        com.xunmeng.pinduoduo.aop_defensor.l.T(findViewById6, 8);
                    }
                    this.aR.L(false);
                } else {
                    com.xunmeng.pinduoduo.aop_defensor.l.T(findViewById3, 0);
                }
                this.aR.setSource(this.source);
                this.aR.setSearchMetPrefix(this.searchMet);
                this.aR.setSceneId(this.au);
                this.aR.setExt(this.as);
                this.aR.setVisibility(0);
                this.aR.setListener(new b.InterfaceC0682b(this) { // from class: com.xunmeng.pinduoduo.image_search.featrueV4.x
                    private final ImageSearchFragmentV4 b;

                    @Override // com.xunmeng.pinduoduo.image_search.a.b.InterfaceC0682b
                    public void a(BaseMedia baseMedia, int i) {
                        this.b.D(baseMedia, i);
                    }

                    /* JADX INFO: Access modifiers changed from: package-private */
                    {
                        this.b = this;
                    }
                });
                this.aR.setBottomSheetCallback(new AlbumBottomSheet.a(this, findViewById, findViewById3, findViewById6) { // from class: com.xunmeng.pinduoduo.image_search.featrueV4.y
                    private final ImageSearchFragmentV4 b;
                    private final View c;
                    private final View d;
                    private final View e;

                    @Override // com.xunmeng.pinduoduo.image_search.widget.sheet.AlbumBottomSheet.a
                    public void a(int i) {
                        this.b.C(this.c, this.d, this.e, i);
                    }

                    /* JADX INFO: Access modifiers changed from: package-private */
                    {
                        this.b = this;
                        this.c = findViewById;
                        this.d = findViewById3;
                        this.e = findViewById6;
                    }
                });
                this.aR.setTabSelecteListener(new AlbumBottomSheet.b(this) { // from class: com.xunmeng.pinduoduo.image_search.featrueV4.z
                    private final ImageSearchFragmentV4 b;

                    @Override // com.xunmeng.pinduoduo.image_search.widget.sheet.AlbumBottomSheet.b
                    public void a(String str) {
                        this.b.B(str);
                    }

                    /* JADX INFO: Access modifiers changed from: package-private */
                    {
                        this.b = this;
                    }
                });
                if (z) {
                    this.aR.setState(3);
                }
            } else {
                albumBottomSheet.setVisibility(8);
                com.xunmeng.pinduoduo.aop_defensor.l.T(findViewById3, 8);
            }
        }
        p(view, !this.az);
        CodeJumpTipsView codeJumpTipsView = (CodeJumpTipsView) view.findViewById(R.id.pdd_res_0x7f091cbf);
        this.ay = codeJumpTipsView;
        codeJumpTipsView.setFragment(this);
        this.ay.setOnClickListener(aa.f16443a);
        this.ay.setOnCancelListener(new View.OnClickListener(this) { // from class: com.xunmeng.pinduoduo.image_search.featrueV4.c

            /* renamed from: a  reason: collision with root package name */
            private final ImageSearchFragmentV4 f16450a;

            @Override // android.view.View.OnClickListener
            public void onClick(View view3) {
                this.f16450a.z(view3);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f16450a = this;
            }
        });
        findViewById.setOnClickListener(this);
        findViewById2.setOnClickListener(this);
        findViewById3.setOnClickListener(this);
        findViewById5.setOnClickListener(this);
        View view3 = this.aF;
        if (view3 != null) {
            view3.setOnClickListener(this);
        }
        View view4 = this.aG;
        if (view4 != null) {
            view4.setOnClickListener(this);
        }
        FragmentActivity activity = getActivity();
        if (activity instanceof BaseActivity) {
            this.aP = com.xunmeng.pinduoduo.image_search.c.b.h((BaseActivity) activity, findViewById);
            if (com.xunmeng.pinduoduo.image_search.h.k.d()) {
                bE(view);
            } else {
                bF(view);
            }
        }
        View findViewById7 = view.findViewById(R.id.pdd_res_0x7f091e08);
        if (com.xunmeng.pinduoduo.image_search.h.k.r()) {
            if (activity != null && findViewById7 != null) {
                com.xunmeng.pinduoduo.aop_defensor.l.T(findViewById7, 0);
                findViewById7.getLayoutParams().height = com.xunmeng.pinduoduo.image_search.h.h.i(activity);
            }
        } else if (findViewById7 != null) {
            com.xunmeng.pinduoduo.aop_defensor.l.T(findViewById7, 8);
        }
        if (Build.VERSION.SDK_INT >= 16) {
            com.xunmeng.pinduoduo.image_search.new_version.w wVar = new com.xunmeng.pinduoduo.image_search.new_version.w();
            this.aC = wVar;
            wVar.d(view, this.aL, this);
        }
        com.xunmeng.pinduoduo.image_search.new_version.ac acVar = this.aB;
        if (acVar != null) {
            acVar.c(view);
        }
        CaptureSurfaceView captureSurfaceView = (CaptureSurfaceView) view.findViewById(R.id.pdd_res_0x7f0903de);
        this.aJ = captureSurfaceView;
        if (captureSurfaceView != null) {
            captureSurfaceView.e(0, 0, ScreenUtil.getDisplayWidth(getActivity()), ScreenUtil.getDisplayHeight(getActivity()));
        }
        bD(com.xunmeng.pinduoduo.image_search.new_version.localFocus.i.e());
        this.aN = new com.xunmeng.pinduoduo.image_search.new_version.localFocus.i();
        if (findViewById6 != null) {
            findViewById6.setOnClickListener(this);
        }
    }

    private void by() {
        FragmentActivity activity;
        if (!com.android.efix.d.c(new Object[0], this, l, false, 22135).f1422a && isAdded() && (activity = getActivity()) != null) {
            activity.onBackPressed();
        }
    }

    private void bz() {
        if (com.android.efix.d.c(new Object[0], this, l, false, 22136).f1422a) {
            return;
        }
        ForwardProps forwardProps = new ForwardProps("search_image_history.html");
        forwardProps.setType("pdd_image_search_history");
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put(Consts.PAGE_SOURCE, this.source);
            jSONObject.put("scene_id", this.au);
        } catch (JSONException e) {
            PLog.e("Pdd.ImageSearchFragmentV4", e);
        }
        forwardProps.setProps(jSONObject.toString());
        com.xunmeng.pinduoduo.router.e.a(getContext(), forwardProps, null);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void C(View view, View view2, View view3, int i) {
        if (i == 4) {
            bs(0);
            com.xunmeng.pinduoduo.aop_defensor.l.T(view, 0);
            com.xunmeng.pinduoduo.aop_defensor.l.T(view2, 0);
            if (!bg && view3 != null) {
                com.xunmeng.pinduoduo.aop_defensor.l.T(view3, 0);
                return;
            }
            return;
        }
        bt();
        com.xunmeng.pinduoduo.aop_defensor.l.T(view, 8);
        View view4 = this.aG;
        if (view4 != null) {
            com.xunmeng.pinduoduo.aop_defensor.l.T(view4, 8);
        }
        com.xunmeng.pinduoduo.aop_defensor.l.T(view2, 8);
        if (view3 != null) {
            com.xunmeng.pinduoduo.aop_defensor.l.T(view3, 8);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void G(boolean z, String str) {
        if (z) {
            CaptureSurfaceView captureSurfaceView = this.aJ;
            if (captureSurfaceView != null) {
                captureSurfaceView.i();
            }
            com.xunmeng.pinduoduo.image_search.new_version.ac acVar = this.aB;
            if (acVar != null) {
                acVar.i(getContext(), str, "album", this.source);
            }
        } else {
            bs(0);
        }
        this.aO = false;
        this.aR.setRecShowing(false);
        hideLoading();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void K(final long j, final Boolean bool) {
        PLog.logI(com.pushsdk.a.d, "\u0005\u00073NQ\u0005\u0007%s", "0", bool);
        ThreadPool.getInstance().getMainHandler(ThreadBiz.Search).post("ImageSearchFragmentV4#onResume", new Runnable(this, j, bool) { // from class: com.xunmeng.pinduoduo.image_search.featrueV4.r

            /* renamed from: a  reason: collision with root package name */
            private final ImageSearchFragmentV4 f16461a;
            private final long b;
            private final Boolean c;

            @Override // java.lang.Runnable
            public void run() {
                this.f16461a.L(this.b, this.c);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f16461a = this;
                this.b = j;
                this.c = bool;
            }
        });
    }

    @Override // com.xunmeng.pinduoduo.popup.page.a
    public void Q(Map map) {
        if (com.android.efix.d.c(new Object[]{map}, this, l, false, 22242).f1422a) {
            return;
        }
        com.xunmeng.pinduoduo.popup.page.b.b(this, map);
    }

    @Override // com.xunmeng.pinduoduo.image_search.c.c
    public void a() {
        if (com.android.efix.d.c(new Object[0], this, l, false, 22143).f1422a) {
            return;
        }
        bJ();
    }

    @Override // com.xunmeng.pinduoduo.image_search.new_version.au
    public void a(String str, com.xunmeng.pinduoduo.image_search.entity.f fVar) {
        AlbumBottomSheet albumBottomSheet;
        if (com.android.efix.d.c(new Object[]{str, fVar}, this, l, false, 22141).f1422a) {
            return;
        }
        if (this.az && (albumBottomSheet = this.aR) != null && albumBottomSheet.K()) {
            return;
        }
        CaptureSurfaceView captureSurfaceView = this.aJ;
        if (captureSurfaceView != null) {
            captureSurfaceView.i();
        }
        com.xunmeng.pinduoduo.image_search.new_version.ac acVar = this.aB;
        if (acVar != null) {
            acVar.r(getContext(), fVar, str, "real_time_rec", this.source);
        }
        AlbumBottomSheet albumBottomSheet2 = this.aR;
        if (albumBottomSheet2 != null) {
            albumBottomSheet2.setRecShowing(false);
        }
    }

    @Override // com.xunmeng.pinduoduo.image_search.c.c
    public void b(com.xunmeng.pinduoduo.image_search.entity.f fVar, ImageSearchBox imageSearchBox) {
        if (!com.android.efix.d.c(new Object[]{fVar, imageSearchBox}, this, l, false, 22139).f1422a && isAdded() && fVar != null) {
            if (imageSearchBox != null) {
                imageSearchBox.setUserDefinedLoc(true);
                fVar.s(imageSearchBox);
            }
            com.xunmeng.pinduoduo.image_search.new_version.ac acVar = this.aB;
            if (acVar != null) {
                acVar.v(fVar, this);
            }
        }
    }

    @Override // com.xunmeng.pinduoduo.image_search.c.c
    public void c(com.xunmeng.pinduoduo.image_search.entity.f fVar, ImageSearchBox imageSearchBox, List<ImageSearchOutput.QRCode> list, boolean z) {
        String str;
        String str2;
        if (!com.android.efix.d.c(new Object[]{fVar, imageSearchBox, list, new Byte(z ? (byte) 1 : (byte) 0)}, this, l, false, 22153).f1422a && isAdded() && fVar != null) {
            CaptureSurfaceView captureSurfaceView = this.aJ;
            if (captureSurfaceView != null) {
                captureSurfaceView.i();
            }
            com.xunmeng.pinduoduo.image_search.new_version.ac acVar = this.aB;
            if (acVar != null) {
                acVar.z();
            }
            if (list != null) {
                ThreadPool.getInstance().getMainHandler(ThreadBiz.Search).post("ImageSearchFragmentV4#takeFinalPictureWithQRCode", new Runnable(this) { // from class: com.xunmeng.pinduoduo.image_search.featrueV4.e

                    /* renamed from: a  reason: collision with root package name */
                    private final ImageSearchFragmentV4 f16451a;

                    @Override // java.lang.Runnable
                    public void run() {
                        this.f16451a.x();
                    }

                    /* JADX INFO: Access modifiers changed from: package-private */
                    {
                        this.f16451a = this;
                    }
                });
            }
            String str3 = "qr";
            String str4 = null;
            if (list != null && com.xunmeng.pinduoduo.aop_defensor.l.u(list) > 1) {
                this.aA = true;
                this.ay.setVisibility(0);
                this.ay.setImageBitmap(fVar.u());
                com.xunmeng.pinduoduo.image_search.new_version.ac acVar2 = this.aB;
                if (acVar2 != null) {
                    str2 = acVar2.w(fVar, "qr", null);
                } else {
                    str2 = null;
                }
                CodeJumpTipsView codeJumpTipsView = this.ay;
                if (!z || com.xunmeng.pinduoduo.image_search.h.k.i()) {
                    str4 = str2;
                }
                codeJumpTipsView.n(list, str4);
            } else if (list != null && com.xunmeng.pinduoduo.aop_defensor.l.u(list) == 1) {
                ImageSearchOutput.QRCode qRCode = (ImageSearchOutput.QRCode) com.xunmeng.pinduoduo.aop_defensor.l.y(list, 0);
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put(EditAndPublishJsService.LEGO_REQUEST_NAME_DATA, qRCode.getText());
                    jSONObject.put(BaseFragment.EXTRA_KEY_SCENE, "search-img");
                    jSONObject.put("type", qRCode.getType());
                    if (!z || com.xunmeng.pinduoduo.image_search.h.k.i()) {
                        com.xunmeng.pinduoduo.image_search.new_version.ac acVar3 = this.aB;
                        if (acVar3 != null) {
                            if (!z) {
                                str3 = "bar";
                            }
                            str = acVar3.w(fVar, str3, null);
                        } else {
                            str = com.pushsdk.a.d;
                        }
                        jSONObject.put(BaseFragment.EXTRA_KEY_PUSH_URL, str);
                    }
                    HashMap<String, String> hashMap = new HashMap<>(2);
                    com.xunmeng.pinduoduo.aop_defensor.l.K(hashMap, "INSTALL-TOKEN", DeviceUtil.getUUID(PddActivityThread.getApplication()));
                    showLoading(ImString.getString((int) R.string.app_image_search_v4_jump_loading), LoadingType.MESSAGE);
                    HttpCall.get().method("POST").url(com.xunmeng.pinduoduo.aj.b.i(ImString.get(R.string.app_image_search_qrcode_url), null)).header(hashMap).params(jSONObject.toString()).tag(requestTag()).callback(new AnonymousClass2(qRCode)).build().execute();
                } catch (JSONException e) {
                    ThrowableExtension.printStackTrace(e);
                }
            }
        }
    }

    @Override // com.xunmeng.pinduoduo.popup.page.a
    public boolean cA() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, l, false, 22245);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return com.xunmeng.pinduoduo.popup.page.b.c(this);
    }

    @Override // com.xunmeng.pinduoduo.popup.page.a
    public void cB(Map map) {
        if (com.android.efix.d.c(new Object[]{map}, this, l, false, 22246).f1422a) {
            return;
        }
        com.xunmeng.pinduoduo.popup.page.b.d(this, map);
    }

    @Override // com.xunmeng.pinduoduo.popup.page.a
    public PopupLoadResult cC(PopupInfoModel popupInfoModel) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{popupInfoModel}, this, l, false, 22247);
        if (c.f1422a) {
            return (PopupLoadResult) c.b;
        }
        return com.xunmeng.pinduoduo.popup.page.b.e(this, popupInfoModel);
    }

    @Override // com.xunmeng.pinduoduo.image_search.c.c
    public void d(com.xunmeng.pinduoduo.image_search.new_version.x xVar) {
        CaptureSurfaceView captureSurfaceView;
        if (!com.android.efix.d.c(new Object[]{xVar}, this, l, false, 22142).f1422a && (captureSurfaceView = this.aJ) != null) {
            captureSurfaceView.j(xVar.c());
        }
    }

    @Override // com.xunmeng.pinduoduo.image_search.c.c
    public void e() {
        if (com.android.efix.d.c(new Object[0], this, l, false, 22171).f1422a) {
            return;
        }
        finish();
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.PDDFragment
    public View initView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{layoutInflater, viewGroup, bundle}, this, l, false, 22103);
        if (c.f1422a) {
            return (View) c.b;
        }
        PLog.logV(com.pushsdk.a.d, "\u0005\u00073IG", "0");
        View inflate = layoutInflater.inflate(R.layout.pdd_res_0x7f0c0297, viewGroup, false);
        bx(inflate);
        return inflate;
    }

    @Override // com.xunmeng.pinduoduo.image_search.c.c
    public boolean j() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, l, false, 22240);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return isAdded();
    }

    @Override // com.xunmeng.pinduoduo.image_search.c.c
    public boolean k() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, l, false, 22241);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return isResumed();
    }

    public void o() {
        AlbumBottomSheet albumBottomSheet;
        if (!com.android.efix.d.c(new Object[0], this, l, false, 22125).f1422a && com.xunmeng.pinduoduo.image_search.api.a.e.a() && this.az && (albumBottomSheet = this.aR) != null) {
            albumBottomSheet.H();
        }
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.BaseFragment, android.support.v4.app.Fragment
    public void onActivityCreated(Bundle bundle) {
        if (com.android.efix.d.c(new Object[]{bundle}, this, l, false, 22104).f1422a) {
            return;
        }
        super.onActivityCreated(bundle);
        CaptureSurfaceView captureSurfaceView = this.aJ;
        if (captureSurfaceView != null) {
            captureSurfaceView.f();
        }
    }

    @Override // android.support.v4.app.Fragment
    public void onActivityResult(int i, int i2, Intent intent) {
        if (com.android.efix.d.c(new Object[]{new Integer(i), new Integer(i2), intent}, this, l, false, 22102).f1422a) {
            return;
        }
        if (i == 1001 && i2 == -1) {
            if (this.aB != null) {
                this.aO = true;
            }
            ArrayList<String> k = com.xunmeng.pinduoduo.aop_defensor.j.k(intent, "select_result");
            if (k != null && !k.isEmpty()) {
                final String str = (String) com.xunmeng.pinduoduo.aop_defensor.l.y(k, 0);
                ThreadPool.getInstance().getMainHandler(ThreadBiz.Search).post("ImageSearchFragmentV4#onActivityResult", new Runnable(this, str) { // from class: com.xunmeng.pinduoduo.image_search.featrueV4.m

                    /* renamed from: a  reason: collision with root package name */
                    private final ImageSearchFragmentV4 f16457a;
                    private final String b;

                    @Override // java.lang.Runnable
                    public void run() {
                        this.f16457a.M(this.b);
                    }

                    /* JADX INFO: Access modifiers changed from: package-private */
                    {
                        this.f16457a = this;
                        this.b = str;
                    }
                });
            }
        }
        super.onActivityResult(i, i2, intent);
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.BaseFragment, android.support.v4.app.Fragment
    public void onAttach(Context context) {
        if (com.android.efix.d.c(new Object[]{context}, this, l, false, 22105).f1422a) {
            return;
        }
        super.onAttach(context);
        com.xunmeng.pinduoduo.image_search.new_version.y.a().b();
        com.xunmeng.pinduoduo.image_search.new_version.ac acVar = new com.xunmeng.pinduoduo.image_search.new_version.ac();
        this.aB = acVar;
        acVar.attachView(this);
        FragmentActivity activity = getActivity();
        if (activity == null) {
            return;
        }
        this.ax = (Vibrator) activity.getSystemService("vibrator");
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.PDDFragment
    public void onBecomeVisible(boolean z) {
        if (com.android.efix.d.c(new Object[]{new Byte(z ? (byte) 1 : (byte) 0)}, this, l, false, 22160).f1422a) {
            return;
        }
        super.onBecomeVisible(z);
        if (this.aQ) {
            if (z) {
                TextView textView = this.aI;
                if (textView != null) {
                    textView.animate().cancel();
                }
                bD(com.xunmeng.pinduoduo.image_search.new_version.localFocus.p.b().e());
                ThreadPool.getInstance().getMainHandler(ThreadBiz.Search).postDelayed("ImageSearchFragmentV4#onBecomeVisible", this.bj, 3500L);
                return;
            }
            ThreadPool.getInstance().getMainHandler(ThreadBiz.Search).removeCallbacks(this.bj);
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        com.xunmeng.pinduoduo.image_search.new_version.w wVar;
        com.xunmeng.pdd_av_foundation.androidcamera.t tVar;
        if (com.android.efix.d.c(new Object[]{view}, this, l, false, 22133).f1422a || com.xunmeng.pinduoduo.util.aa.a()) {
            return;
        }
        int id = view.getId();
        if (id == R.id.pdd_res_0x7f0908ad) {
            EventTrackSafetyUtils.with(this).pageElSn(1934656).click().track();
            by();
        } else if (id != R.id.pdd_res_0x7f0908c7 && id != R.id.pdd_res_0x7f0908c9) {
            if (id == R.id.pdd_res_0x7f090a9a) {
                EventTrackSafetyUtils.with(this).pageElSn(1934755).click().track();
                bA();
            } else if (id == R.id.pdd_res_0x7f090e83) {
                EventTrackSafetyUtils.with(this).pageElSn(1937041).click().track();
                if (this.aE != null && this.aB != null) {
                    CaptureSurfaceView captureSurfaceView = this.aJ;
                    if (captureSurfaceView != null) {
                        captureSurfaceView.i();
                    }
                    this.aB.i(getContext(), this.aE.a(), "suggestion", this.source);
                }
            } else if (id != R.id.pdd_res_0x7f091887 && id != R.id.pdd_res_0x7f090a8d) {
                if (id == R.id.pdd_res_0x7f090be7) {
                    if (com.xunmeng.pinduoduo.image_search.api.a.a.b()) {
                        com.xunmeng.pdd_av_foundation.androidcamera.t tVar2 = this.aL;
                        if (tVar2 != null && tVar2.t()) {
                            Logger.logI(com.pushsdk.a.d, "\u0005\u00073Kp", "0");
                            this.aL.h();
                        }
                    } else if (this.be && (tVar = this.aL) != null && tVar.t()) {
                        if (this.aL.p()) {
                            Logger.logI(com.pushsdk.a.d, "\u0005\u00073Kq", "0");
                            this.aL.h();
                        } else if (bf) {
                            Logger.logI(com.pushsdk.a.d, "\u0005\u00073KH", "0");
                            this.aL.h();
                        }
                    }
                    if (com.xunmeng.pinduoduo.image_search.h.k.f() && com.xunmeng.pinduoduo.basekit.c.g.g()) {
                        finish();
                        com.xunmeng.pinduoduo.image_search.h.q.c(getContext(), this.source);
                    } else {
                        com.xunmeng.pinduoduo.image_search.h.q.b(getContext());
                    }
                } else if (id == R.id.pdd_res_0x7f0908c4) {
                    bz();
                    EventTrackSafetyUtils.with(this).pageElSn(329366).click().track();
                }
            } else if (Build.VERSION.SDK_INT >= 16 && (wVar = this.aC) != null) {
                wVar.g();
            }
        } else {
            bH();
            EventTrackSafetyUtils.with(this).pageElSn(1934664).click().track();
        }
        aq();
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.BaseFragment, android.support.v4.app.Fragment
    public void onDestroy() {
        com.xunmeng.almighty.service.ai.a b2;
        if (com.android.efix.d.c(new Object[0], this, l, false, 22119).f1422a) {
            return;
        }
        this.bk = false;
        this.bh = true;
        this.aC = null;
        com.xunmeng.pinduoduo.image_search.new_version.ac acVar = this.aB;
        if (acVar != null) {
            acVar.h();
            this.aB.detachView(true ^ this.bi);
        }
        com.xunmeng.pdd_av_foundation.androidcamera.t tVar = this.aL;
        if (tVar != null) {
            tVar.o();
        }
        com.xunmeng.pinduoduo.chat.api.foundation.m.a(this.n, w.f16465a);
        super.onDestroy();
        com.xunmeng.pinduoduo.image_search.new_version.localFocus.p.b().f();
        com.xunmeng.pinduoduo.image_search.new_version.localFocus.i iVar = this.aN;
        if (iVar != null && (b2 = iVar.b()) != null) {
            b2.t();
        }
        com.xunmeng.pinduoduo.image_search.new_version.localFocus.n.b();
        com.xunmeng.pinduoduo.image_search.h.a.c();
        com.xunmeng.pinduoduo.image_search.h.k.A();
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.BaseFragment, android.support.v4.app.Fragment
    public void onDestroyView() {
        if (com.android.efix.d.c(new Object[0], this, l, false, 22172).f1422a) {
            return;
        }
        super.onDestroyView();
        ThreadPool.getInstance().getMainHandler(ThreadBiz.Search).removeCallbacks(this.bj);
        ThreadPool.getInstance().getMainHandler(ThreadBiz.Search).removeCallbacks(this.bn);
        com.xunmeng.pinduoduo.chat.api.foundation.m.b(this.aR, f.f16452a);
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.PDDFragment, com.xunmeng.pinduoduo.base.fragment.BaseFragment, android.support.v4.app.Fragment
    public void onHiddenChanged(boolean z) {
        if (com.android.efix.d.c(new Object[]{new Byte(z ? (byte) 1 : (byte) 0)}, this, l, false, 22154).f1422a) {
            return;
        }
        super.onHiddenChanged(z);
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.PDDFragment, com.xunmeng.pinduoduo.base.fragment.BaseFragment, android.support.v4.app.Fragment
    public void onPause() {
        com.xunmeng.pinduoduo.image_search.new_version.w wVar;
        if (com.android.efix.d.c(new Object[0], this, l, false, 22110).f1422a) {
            return;
        }
        long currentTimeMillis = System.currentTimeMillis();
        if (Build.VERSION.SDK_INT >= 16 && (wVar = this.aC) != null) {
            wVar.f();
        }
        com.xunmeng.pinduoduo.aop_defensor.l.U(this.aS, 0);
        if (!this.bm) {
            PLog.logI(com.pushsdk.a.d, "\u0005\u00073Jq", "0");
            com.xunmeng.pdd_av_foundation.androidcamera.t tVar = this.aL;
            if (tVar != null) {
                tVar.h();
            }
        }
        com.xunmeng.pinduoduo.image_search.new_version.ac acVar = this.aB;
        if (acVar != null) {
            acVar.x();
        }
        PLog.logI(com.pushsdk.a.d, "\u0005\u00073JL\u0005\u0007%s", "0", String.valueOf(System.currentTimeMillis() - currentTimeMillis));
        super.onPause();
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.PDDFragment, com.xunmeng.pinduoduo.base.fragment.BaseFragment, android.support.v4.app.Fragment
    public void onResume() {
        boolean z;
        boolean z2;
        com.xunmeng.pinduoduo.image_search.new_version.w wVar;
        if (com.android.efix.d.c(new Object[0], this, l, false, 22109).f1422a) {
            return;
        }
        super.onResume();
        boolean z3 = this.aO;
        if (!z3 && !this.aA) {
            com.xunmeng.pdd_av_foundation.androidcamera.t tVar = this.aL;
            if ((tVar != null && !tVar.t()) || com.xunmeng.pinduoduo.image_search.api.a.a.d()) {
                z = true;
            } else {
                z = false;
            }
            if (!com.xunmeng.pinduoduo.image_search.h.k.d() ? !(!this.bb || !z || this.aD) : !(!z || this.aD)) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (z2) {
                PLog.logI(com.pushsdk.a.d, "\u0005\u00073Jd", "0");
                bO();
            } else {
                PLog.logI(com.pushsdk.a.d, "\u0005\u00073Je", "0");
            }
            com.xunmeng.pinduoduo.aop_defensor.l.U(this.aS, 8);
            final long currentTimeMillis = System.currentTimeMillis();
            if (!this.bk && com.xunmeng.pinduoduo.image_search.new_version.localFocus.i.e() && !this.bl) {
                PLog.logI(com.pushsdk.a.d, "\u0005\u00073Jp", "0");
                this.bk = true;
                com.xunmeng.pinduoduo.image_search.new_version.localFocus.i iVar = this.aN;
                if (iVar == null) {
                    return;
                }
                iVar.c(new com.xunmeng.pinduoduo.arch.foundation.a.a(this, currentTimeMillis) { // from class: com.xunmeng.pinduoduo.image_search.featrueV4.u
                    private final ImageSearchFragmentV4 b;
                    private final long c;

                    @Override // com.xunmeng.pinduoduo.arch.foundation.a.a
                    public void a(Object obj) {
                        this.b.I(this.c, (i.a) obj);
                    }

                    /* JADX INFO: Access modifiers changed from: package-private */
                    {
                        this.b = this;
                        this.c = currentTimeMillis;
                    }
                }, this.aw);
            } else {
                bs(0);
            }
            if (Build.VERSION.SDK_INT >= 16 && (wVar = this.aC) != null) {
                wVar.b();
            }
            this.aS.post(new Runnable(this) { // from class: com.xunmeng.pinduoduo.image_search.featrueV4.v

                /* renamed from: a  reason: collision with root package name */
                private final ImageSearchFragmentV4 f16464a;

                @Override // java.lang.Runnable
                public void run() {
                    this.f16464a.o();
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f16464a = this;
                }
            });
            if (com.xunmeng.pinduoduo.image_search.h.d.D()) {
                com.xunmeng.pinduoduo.image_search.h.g.c();
            }
            AlbumBottomSheet albumBottomSheet = this.aR;
            if (albumBottomSheet != null) {
                albumBottomSheet.N();
                return;
            }
            return;
        }
        PLog.logI(com.pushsdk.a.d, "\u0005\u00073Jc\u0005\u0007%s\u0005\u0007%s", "0", String.valueOf(z3), String.valueOf(this.aA));
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.BaseFragment, android.support.v4.app.Fragment
    public void onSaveInstanceState(Bundle bundle) {
        if (com.android.efix.d.c(new Object[]{bundle}, this, l, false, 22118).f1422a) {
            return;
        }
        super.onSaveInstanceState(bundle);
        this.bi = false;
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.BaseFragment
    public void onSlide(int i) {
        if (com.android.efix.d.c(new Object[]{new Integer(i)}, this, l, false, 22112).f1422a) {
            return;
        }
        super.onSlide(i);
        if (i != 0) {
            bt();
        } else {
            bs(0);
        }
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.PDDFragment, com.xunmeng.pinduoduo.base.fragment.BaseFragment, android.support.v4.app.Fragment
    public void onStart() {
        if (com.android.efix.d.c(new Object[0], this, l, false, 22108).f1422a) {
            return;
        }
        super.onStart();
        if (!com.xunmeng.pinduoduo.image_search.h.k.r()) {
            FragmentActivity activity = getActivity();
            if (activity instanceof BaseActivity) {
                com.xunmeng.pinduoduo.image_search.c.b.j((BaseActivity) activity, this.aP);
            }
        }
        com.xunmeng.pinduoduo.image_search.h.o.a().b(getReferPageContext());
        com.xunmeng.pinduoduo.image_search.new_version.ac acVar = this.aB;
        if (acVar != null) {
            acVar.f();
        }
        if (this.az) {
            EventTrackSafetyUtils.with(this).pageElSn(4737209).impr().track();
            EventTrackSafetyUtils.with(this).pageElSn(4737206).impr().track();
        }
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.BaseFragment, android.support.v4.app.Fragment
    public void onStop() {
        com.xunmeng.pinduoduo.image_search.new_version.w wVar;
        if (com.android.efix.d.c(new Object[0], this, l, false, 22111).f1422a) {
            return;
        }
        super.onStop();
        if (!this.bd) {
            this.bb = false;
        } else {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00073JM", "0");
        }
        this.aD = false;
        com.xunmeng.pinduoduo.image_search.new_version.ac acVar = this.aB;
        if (acVar != null) {
            acVar.g();
        }
        if (this.bm) {
            PLog.logI(com.pushsdk.a.d, "\u0005\u00073JN", "0");
            com.xunmeng.pdd_av_foundation.androidcamera.t tVar = this.aL;
            if (tVar != null) {
                tVar.h();
            }
        }
        PLog.logI(com.pushsdk.a.d, "\u0005\u00073JO", "0");
        if (com.xunmeng.pinduoduo.image_search.h.d.F()) {
            bu(false);
        } else {
            bt();
        }
        if (Build.VERSION.SDK_INT >= 16 && (wVar = this.aC) != null) {
            wVar.c();
        }
        ThreadPool.getInstance().getMainHandler(ThreadBiz.Search).removeCallbacks(this.bn);
    }

    void p(View view, boolean z) {
        int i;
        int i2;
        int i3;
        int i4;
        int i5 = 0;
        if (com.android.efix.d.c(new Object[]{view, new Byte(z ? (byte) 1 : (byte) 0)}, this, l, false, 22130).f1422a) {
            return;
        }
        View findViewById = view.findViewById(R.id.pdd_res_0x7f090a99);
        if (findViewById != null) {
            if (z) {
                i4 = 0;
            } else {
                i4 = 8;
            }
            com.xunmeng.pinduoduo.aop_defensor.l.T(findViewById, i4);
        }
        View findViewById2 = view.findViewById(R.id.pdd_res_0x7f090a9a);
        if (findViewById2 != null) {
            if (z) {
                i3 = 0;
            } else {
                i3 = 8;
            }
            com.xunmeng.pinduoduo.aop_defensor.l.T(findViewById2, i3);
        }
        View findViewById3 = view.findViewById(R.id.pdd_res_0x7f090a9b);
        if (findViewById3 != null) {
            if (z) {
                i2 = 0;
            } else {
                i2 = 8;
            }
            com.xunmeng.pinduoduo.aop_defensor.l.T(findViewById3, i2);
        }
        View findViewById4 = view.findViewById(R.id.pdd_res_0x7f0908c7);
        if (findViewById4 != null) {
            if (z) {
                i = 0;
            } else {
                i = 8;
            }
            com.xunmeng.pinduoduo.aop_defensor.l.T(findViewById4, i);
        }
        View findViewById5 = view.findViewById(R.id.pdd_res_0x7f0908c8);
        if (findViewById5 != null) {
            if (!z) {
                i5 = 8;
            }
            com.xunmeng.pinduoduo.aop_defensor.l.T(findViewById5, i5);
        }
    }

    public boolean q() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, l, false, 22238);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return com.xunmeng.pinduoduo.util.a.f().b == 0;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void z(View view) {
        this.aA = false;
        bs(0);
        this.ay.setVisibility(8);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void E(BaseMedia baseMedia) {
        CaptureSurfaceView captureSurfaceView = this.aJ;
        if (captureSurfaceView != null) {
            captureSurfaceView.i();
        }
        com.xunmeng.pinduoduo.image_search.new_version.ac acVar = this.aB;
        if (acVar != null) {
            acVar.i(getContext(), baseMedia.path, "album", this.source);
        }
        this.aO = false;
        this.aR.setRecShowing(false);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void F(VideoScanTask.VideoSearchResult videoSearchResult) {
        if (!videoSearchResult.success) {
            bs(0);
        }
        hideLoading();
        this.aO = false;
        this.aR.setRecShowing(false);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void I(final long j, i.a aVar) {
        String i;
        if (this.bh) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00073Ni", "0");
            return;
        }
        PLog.logI(com.pushsdk.a.d, "\u0005\u00073Nj\u0005\u0007%s", "0", aVar.toString());
        if (aVar.f16566a) {
            if (aVar.b == 1) {
                i = com.xunmeng.pinduoduo.image_search.new_version.localFocus.a.g();
            } else if (aVar.b == 2) {
                i = com.xunmeng.pinduoduo.image_search.new_version.localFocus.a.h();
            } else {
                i = com.xunmeng.pinduoduo.image_search.new_version.localFocus.a.i();
            }
            PLog.logI(com.pushsdk.a.d, "\u0005\u00073NF\u0005\u0007%s", "0", i);
            com.xunmeng.almighty.service.ai.a k = com.xunmeng.pinduoduo.image_search.new_version.localFocus.a.k();
            if (k == null) {
                Logger.logE(com.pushsdk.a.d, "\u0005\u00073NG", "0");
                return;
            } else {
                com.xunmeng.pinduoduo.image_search.new_version.localFocus.p.b().c(k, com.xunmeng.pinduoduo.image_search.new_version.localFocus.a.a(i, this.aw), new com.xunmeng.pinduoduo.arch.foundation.a.a(this, j) { // from class: com.xunmeng.pinduoduo.image_search.featrueV4.p
                    private final ImageSearchFragmentV4 b;
                    private final long c;

                    @Override // com.xunmeng.pinduoduo.arch.foundation.a.a
                    public void a(Object obj) {
                        this.b.K(this.c, (Boolean) obj);
                    }

                    /* JADX INFO: Access modifiers changed from: package-private */
                    {
                        this.b = this;
                        this.c = j;
                    }
                });
                return;
            }
        }
        ThreadPool.getInstance().getMainHandler(ThreadBiz.Search).post("ImageSearchFragmentV4#onResume", new Runnable(this, j) { // from class: com.xunmeng.pinduoduo.image_search.featrueV4.q

            /* renamed from: a  reason: collision with root package name */
            private final ImageSearchFragmentV4 f16460a;
            private final long b;

            @Override // java.lang.Runnable
            public void run() {
                this.f16460a.J(this.b);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f16460a = this;
                this.b = j;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void M(String str) {
        CaptureSurfaceView captureSurfaceView = this.aJ;
        if (captureSurfaceView != null) {
            captureSurfaceView.i();
        }
        com.xunmeng.pinduoduo.image_search.new_version.ac acVar = this.aB;
        if (acVar != null) {
            acVar.i(getContext(), str, "album", this.source);
        }
        this.aO = false;
        AlbumBottomSheet albumBottomSheet = this.aR;
        if (albumBottomSheet != null) {
            albumBottomSheet.setRecShowing(false);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void N(BaseMedia baseMedia, b bVar) {
        Bitmap f = this.n.f((com.xunmeng.pinduoduo.app_album_resource.entity.d) baseMedia);
        final String a2 = com.xunmeng.pinduoduo.image_search.api.a.b.a();
        if (f != null) {
            final boolean s = com.xunmeng.pinduoduo.image_search.h.m.s(a2, com.xunmeng.pinduoduo.image_search.h.h.a(f));
            com.xunmeng.pinduoduo.chat.api.foundation.m.b(bVar, new com.xunmeng.pinduoduo.chat.api.foundation.c(s, a2) { // from class: com.xunmeng.pinduoduo.image_search.featrueV4.s

                /* renamed from: a  reason: collision with root package name */
                private final boolean f16462a;
                private final String b;

                @Override // com.xunmeng.pinduoduo.chat.api.foundation.c
                public void accept(Object obj) {
                    ((ImageSearchFragmentV4.b) obj).a(this.f16462a, this.b);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f16462a = s;
                    this.b = a2;
                }
            });
            return;
        }
        com.xunmeng.pinduoduo.chat.api.foundation.m.b(bVar, new com.xunmeng.pinduoduo.chat.api.foundation.c(a2) { // from class: com.xunmeng.pinduoduo.image_search.featrueV4.t

            /* renamed from: a  reason: collision with root package name */
            private final String f16463a;

            @Override // com.xunmeng.pinduoduo.chat.api.foundation.c
            public void accept(Object obj) {
                ((ImageSearchFragmentV4.b) obj).a(false, this.f16463a);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f16463a = a2;
            }
        });
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.BaseFragment, android.support.v4.app.Fragment
    public void onCreate(Bundle bundle) {
        if (com.android.efix.d.c(new Object[]{bundle}, this, l, false, 22107).f1422a) {
            return;
        }
        super.onCreate(bundle);
        this.bh = false;
        ForwardProps forwardProps = getForwardProps();
        if (forwardProps != null) {
            String props = forwardProps.getProps();
            if (TextUtils.isEmpty(props)) {
                return;
            }
            try {
                JSONObject a2 = com.xunmeng.pinduoduo.aop_defensor.k.a(props);
                this.source = a2.optString(Consts.PAGE_SOURCE);
                this.searchMet = a2.optString("search_met");
                this.as = a2.optString("ext");
                this.at = a2.optString("hint");
                this.au = a2.optString("scene_id");
                this.av = a2.optInt("album_sheet_expanded", 0);
                com.xunmeng.pinduoduo.image_search.new_version.ac acVar = this.aB;
                if (acVar != null) {
                    acVar.q(this.searchMet);
                }
                if (com.xunmeng.pinduoduo.aop_defensor.l.R("code", a2.optString("scan_mode", "search"))) {
                    this.aw = "code";
                }
                if (com.xunmeng.pinduoduo.image_search.h.d.s()) {
                    this.aw = "code";
                    Logger.logI(com.pushsdk.a.d, "\u0005\u00073IS", "0");
                }
            } catch (JSONException e) {
                PLog.e("Pdd.ImageSearchFragmentV4", e);
            }
        }
        com.xunmeng.pinduoduo.image_search.new_version.ac acVar2 = this.aB;
        if (acVar2 != null) {
            acVar2.e();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void r(Activity activity, View view) {
        try {
            Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
            Uri fromParts = Uri.fromParts("package", activity.getPackageName(), null);
            intent.setFlags(1342210048);
            intent.setData(fromParts);
            startActivity(intent);
        } catch (Exception e) {
            Logger.e("Pdd.ImageSearchFragmentV4", e);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void t(boolean z) {
        if (z) {
            bS();
        } else {
            bR();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void u(final com.xunmeng.pinduoduo.image_search.entity.f fVar) {
        com.xunmeng.pinduoduo.chat.api.foundation.m.a(this.aB, new com.xunmeng.pinduoduo.chat.api.foundation.c(fVar) { // from class: com.xunmeng.pinduoduo.image_search.featrueV4.k

            /* renamed from: a  reason: collision with root package name */
            private final com.xunmeng.pinduoduo.image_search.entity.f f16456a;

            @Override // com.xunmeng.pinduoduo.chat.api.foundation.c
            public void accept(Object obj) {
                ((com.xunmeng.pinduoduo.image_search.new_version.ac) obj).A(this.f16456a);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f16456a = fVar;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void x() {
        Vibrator vibrator = this.ax;
        if (vibrator != null && vibrator.hasVibrator()) {
            com.xunmeng.pinduoduo.sensitive_api.o.a.a(this.ax, 100L, "com.xunmeng.pinduoduo.image_search.featrueV4.ImageSearchFragmentV4");
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void y(boolean z) {
        if (z) {
            bC();
        } else {
            bB();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void B(String str) {
        bt();
        bs(0);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void D(final BaseMedia baseMedia, int i) {
        int i2;
        bt();
        EventTrackSafetyUtils.Builder append = EventTrackSafetyUtils.with(getContext()).pageElSn(4737212).click().append("img_idx", i);
        if (baseMedia.isVideo && (baseMedia instanceof com.xunmeng.pinduoduo.app_album_resource.entity.d)) {
            i2 = 1;
        } else {
            i2 = 0;
        }
        append.appendSafely("img_type", (Object) Integer.valueOf(i2)).track();
        if (this.aB != null) {
            this.aO = true;
        }
        if (baseMedia.isVideo && (baseMedia instanceof com.xunmeng.pinduoduo.app_album_resource.entity.d)) {
            showLoading(ImString.getString((int) R.string.app_image_search_v4_video_loading), true, LoadingType.MESSAGE.name);
            if (this.n == null) {
                this.n = new VideoScanTask(this.aN, getActivity(), this.aw, this.source, this.searchMet, this.as, this.au);
            }
            if (!this.bl) {
                PLog.logI(com.pushsdk.a.d, "\u0005\u00073N8", "0");
                br(baseMedia, new b(this) { // from class: com.xunmeng.pinduoduo.image_search.featrueV4.l
                    private final ImageSearchFragmentV4 b;

                    @Override // com.xunmeng.pinduoduo.image_search.featrueV4.ImageSearchFragmentV4.b
                    public void a(boolean z, String str) {
                        this.b.G(z, str);
                    }

                    /* JADX INFO: Access modifiers changed from: package-private */
                    {
                        this.b = this;
                    }
                });
                return;
            }
            PLog.logI(com.pushsdk.a.d, "\u0005\u00073N9", "0");
            this.n.g((com.xunmeng.pinduoduo.app_album_resource.entity.d) baseMedia, new com.xunmeng.pinduoduo.chat.api.foundation.c(this) { // from class: com.xunmeng.pinduoduo.image_search.featrueV4.n

                /* renamed from: a  reason: collision with root package name */
                private final ImageSearchFragmentV4 f16458a;

                @Override // com.xunmeng.pinduoduo.chat.api.foundation.c
                public void accept(Object obj) {
                    this.f16458a.F((VideoScanTask.VideoSearchResult) obj);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f16458a = this;
                }
            });
            return;
        }
        ThreadPool.getInstance().getMainHandler(ThreadBiz.Search).post("ImageSearchFragmentV4#initViews", new Runnable(this, baseMedia) { // from class: com.xunmeng.pinduoduo.image_search.featrueV4.o

            /* renamed from: a  reason: collision with root package name */
            private final ImageSearchFragmentV4 f16459a;
            private final BaseMedia b;

            @Override // java.lang.Runnable
            public void run() {
                this.f16459a.E(this.b);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f16459a = this;
                this.b = baseMedia;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void J(long j) {
        if (com.xunmeng.pinduoduo.image_search.h.d.E()) {
            this.bk = false;
        }
        bD(false);
        bs((int) (System.currentTimeMillis() - j));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void L(long j, Boolean bool) {
        if (com.xunmeng.pinduoduo.image_search.h.d.E()) {
            this.bk = false;
        }
        bs((int) (System.currentTimeMillis() - j));
        bD(com.xunmeng.pinduoduo.aop_defensor.p.g(bool));
        this.bl = com.xunmeng.pinduoduo.aop_defensor.p.g(bool);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ void A(View view) {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void s(DialogInterface dialogInterface) {
        finish();
    }

    @Override // com.xunmeng.pinduoduo.popup.page.a
    public boolean cz() {
        return false;
    }

    @Override // com.xunmeng.pinduoduo.image_search.c.c
    public String f() {
        return this.source;
    }

    @Override // com.xunmeng.pinduoduo.image_search.c.c
    public String g() {
        return this.searchMet;
    }

    @Override // com.xunmeng.pinduoduo.image_search.c.c
    public String h() {
        return this.au;
    }

    @Override // com.xunmeng.pinduoduo.image_search.c.c
    public String i() {
        return this.as;
    }
}
