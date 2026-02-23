package com.xunmeng.pinduoduo.shake.ui;

import android.app.Activity;
import android.os.Vibrator;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AlphaAnimation;
import android.view.animation.Animation;
import android.widget.ImageView;
import android.widget.TextView;
import com.aimi.android.common.cmt.CMTCallback;
import com.aimi.android.common.http.HttpCall;
import com.aimi.android.common.util.ToastUtil;
import com.aimi.android.hybrid.module.AMNotification;
import com.bumptech.glide.Priority;
import com.bumptech.glide.load.engine.DiskCacheStrategy;
import com.bumptech.glide.request.target.Target;
import com.xunmeng.core.log.Logger;
import com.xunmeng.core.track.api.IEventTrack;
import com.xunmeng.pdd_av_foundation.pddvideocapturekitapi.base.monitor.Consts;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.api_router.entity.PageStack;
import com.xunmeng.pinduoduo.base.fragment.BaseFragment;
import com.xunmeng.pinduoduo.basekit.http.entity.HttpError;
import com.xunmeng.pinduoduo.basekit.message.Message0;
import com.xunmeng.pinduoduo.basekit.message.MessageCenter;
import com.xunmeng.pinduoduo.basekit.util.JSONFormatUtils;
import com.xunmeng.pinduoduo.common.track.EventTrackSafetyUtils;
import com.xunmeng.pinduoduo.glide.GlideUtils;
import com.xunmeng.pinduoduo.glide.target.EmptyTarget;
import com.xunmeng.pinduoduo.interfaces.n;
import com.xunmeng.pinduoduo.popup.entity.PopupEntity;
import com.xunmeng.pinduoduo.putils.NewBaseApplication;
import com.xunmeng.pinduoduo.shake.model.ActivityModel;
import com.xunmeng.pinduoduo.shake.model.ActivityResponseModel;
import com.xunmeng.pinduoduo.shake.model.CandidateModel;
import com.xunmeng.pinduoduo.shake.model.PageListModel;
import com.xunmeng.pinduoduo.shake.ui.ShakePopupTemplate;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;
import com.xunmeng.pinduoduo.util.ImString;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class ShakePopupTemplate extends com.xunmeng.pinduoduo.popup.template.app.a {
    private List<String> STACK_TOP_PAGE_CHECK_IGNORE_QUERIES;
    public ActivityModel model;
    public ImageView secondShakeImageView;
    private ImageView shakeImageBgView;
    public ImageView shakeImageView;
    public TextView shakeJumpTextView;
    private View shakeView;
    private boolean usingBackupShakeImage;

    /* compiled from: Pdd */
    /* renamed from: com.xunmeng.pinduoduo.shake.ui.ShakePopupTemplate$2  reason: invalid class name */
    /* loaded from: classes5.dex */
    public class AnonymousClass2 extends CMTCallback<ActivityResponseModel> {
        AnonymousClass2() {
        }

        private void f() {
            final CandidateModel candidateModel = ShakePopupTemplate.this.model.getCandidateModel();
            if (candidateModel != null && !TextUtils.isEmpty(candidateModel.getLandPage())) {
                Activity b = com.xunmeng.pinduoduo.aa.a.a().b();
                String f = com.xunmeng.pinduoduo.shake.g.a.f();
                PageListModel blackPageList = candidateModel.getBlackPageList();
                if (blackPageList != null && (com.xunmeng.pinduoduo.shake.g.a.a(b, blackPageList.getPageSns()) || com.xunmeng.pinduoduo.shake.g.a.c(f, blackPageList.getUrls(), com.xunmeng.pinduoduo.shake.b.b.b().getIgnoreQueries()))) {
                    ShakePopupTemplate.this.dismissAndToastErrorMsg();
                    return;
                }
                ShakePopupTemplate.this.shakeJumpTextView.setText(R.string.is_forwarding);
                ThreadPool.getInstance().uiTaskDelay(ThreadBiz.Popup, "ShakePopupTemplate#jumpCandidateUrl", new Runnable(this, candidateModel) { // from class: com.xunmeng.pinduoduo.shake.ui.f

                    /* renamed from: a  reason: collision with root package name */
                    private final ShakePopupTemplate.AnonymousClass2 f20695a;
                    private final CandidateModel b;

                    @Override // java.lang.Runnable
                    public void run() {
                        this.f20695a.c(this.b);
                    }

                    /* JADX INFO: Access modifiers changed from: package-private */
                    {
                        this.f20695a = this;
                        this.b = candidateModel;
                    }
                }, com.xunmeng.pinduoduo.shake.b.b.b().getDefaultSilencePeriod());
                return;
            }
            ShakePopupTemplate.this.dismissAndToastErrorMsg();
        }

        @Override // com.xunmeng.pinduoduo.basekit.http.callback.CommonCallback
        /* renamed from: b */
        public void onResponseSuccess(int i, ActivityResponseModel activityResponseModel) {
            if (!ShakePopupTemplate.this.isImpring()) {
                return;
            }
            Logger.logI(com.pushsdk.a.d, "\u0005\u00074Ql\u0005\u0007%s", "0", activityResponseModel);
            if (!activityResponseModel.isSuccess()) {
                f();
                return;
            }
            final ActivityResponseModel.Result result = activityResponseModel.getResult();
            if (result != null) {
                if (com.xunmeng.pinduoduo.shake.g.a.c(com.xunmeng.pinduoduo.shake.g.a.f(), Collections.singletonList(result.getUrl()), com.xunmeng.pinduoduo.shake.b.b.b().getIgnoreQueries())) {
                    ShakePopupTemplate.this.updateShakeView(com.pushsdk.a.d, result.getCartoonUrl());
                    ThreadPool.getInstance().uiTaskDelay(ThreadBiz.Popup, "ShakePopupTemplate#isPageMatch", new Runnable(this, result) { // from class: com.xunmeng.pinduoduo.shake.ui.d

                        /* renamed from: a  reason: collision with root package name */
                        private final ShakePopupTemplate.AnonymousClass2 f20693a;
                        private final ActivityResponseModel.Result b;

                        @Override // java.lang.Runnable
                        public void run() {
                            this.f20693a.e(this.b);
                        }

                        /* JADX INFO: Access modifiers changed from: package-private */
                        {
                            this.f20693a = this;
                            this.b = result;
                        }
                    }, com.xunmeng.pinduoduo.shake.b.b.b().getDefaultSilencePeriod());
                    return;
                } else if (result.getSilencePeriod() > 0) {
                    ShakePopupTemplate.this.updateShakeView(result.getJumpText(), result.getCartoonUrl());
                    ThreadPool.getInstance().uiTaskDelay(ThreadBiz.Popup, "ShakePopupTemplate#jump2LandPageDelay", new Runnable(this, result) { // from class: com.xunmeng.pinduoduo.shake.ui.e

                        /* renamed from: a  reason: collision with root package name */
                        private final ShakePopupTemplate.AnonymousClass2 f20694a;
                        private final ActivityResponseModel.Result b;

                        @Override // java.lang.Runnable
                        public void run() {
                            this.f20694a.d(this.b);
                        }

                        /* JADX INFO: Access modifiers changed from: package-private */
                        {
                            this.f20694a = this;
                            this.b = result;
                        }
                    }, result.getSilencePeriod() * 1000);
                    return;
                } else {
                    ShakePopupTemplate.this.dismissAndForward(result.getUrl());
                    return;
                }
            }
            f();
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public final /* synthetic */ void c(CandidateModel candidateModel) {
            ShakePopupTemplate.this.dismissAndForward(candidateModel.getLandPage());
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public final /* synthetic */ void d(ActivityResponseModel.Result result) {
            ShakePopupTemplate.this.dismissAndForward(result.getUrl());
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public final /* synthetic */ void e(ActivityResponseModel.Result result) {
            ShakePopupTemplate.this.dismiss(true);
            ShakePopupTemplate.this.notifyShakeResultIsTopPage(result);
        }

        @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
        public void onFailure(Exception exc) {
            super.onFailure(exc);
            if (!ShakePopupTemplate.this.isImpring()) {
                return;
            }
            f();
        }

        @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
        public void onResponseError(int i, HttpError httpError) {
            super.onResponseError(i, httpError);
            if (!ShakePopupTemplate.this.isImpring()) {
                return;
            }
            f();
        }
    }

    public void dismissAndToastErrorMsg() {
        EventTrackSafetyUtils.with(this.hostActivity).op(IEventTrack.Op.IMPR).pageElSn(2505182).track();
        ToastUtil.showCustomToast(ImString.get(R.string.shake_network_error), 17, 1);
        dismiss(false);
    }

    public void notifyShakeResultIsTopPage(ActivityResponseModel.Result result) {
        String str;
        Logger.logI(com.pushsdk.a.d, "\u0005\u00074Rt", "0");
        JSONObject jSONObject = new JSONObject();
        PageStack d = com.xunmeng.pinduoduo.shake.g.a.d();
        Map<String, String> e = com.xunmeng.pinduoduo.shake.g.a.e();
        try {
            jSONObject.put(BaseFragment.EXTRA_KEY_PUSH_URL, result.getUrl());
            jSONObject.put("page_id", l.h(e, "page_id"));
            if (d == null) {
                str = com.pushsdk.a.d;
            } else {
                str = d.page_url;
            }
            jSONObject.put("page_url", str);
        } catch (Exception unused) {
            Logger.logE(com.pushsdk.a.d, "\u0005\u00074Ru", "0");
        }
        Message0 message0 = new Message0();
        message0.name = "onShakeResultIsTopPage";
        message0.payload = jSONObject;
        MessageCenter.getInstance().send(message0);
        AMNotification.get().broadcast("onShakeResultIsTopPage", jSONObject);
    }

    @Override // com.xunmeng.pinduoduo.popup.template.app.a
    protected View onCreateView(ViewGroup viewGroup) {
        View inflate = LayoutInflater.from(this.hostActivity).inflate(R.layout.pdd_res_0x7f0c08e6, viewGroup, false);
        this.shakeView = inflate.findViewById(R.id.pdd_res_0x7f091514);
        this.shakeJumpTextView = (TextView) inflate.findViewById(R.id.pdd_res_0x7f091512);
        this.shakeImageBgView = (ImageView) inflate.findViewById(R.id.pdd_res_0x7f091510);
        this.shakeImageView = (ImageView) inflate.findViewById(R.id.pdd_res_0x7f091511);
        this.secondShakeImageView = (ImageView) inflate.findViewById(R.id.pdd_res_0x7f0914e0);
        if (GlideUtils.isExistsLocalImageCache(this.hostActivity, com.xunmeng.pinduoduo.shake.b.b.b().getShakeGif())) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00074Qo", "0");
            GlideUtils.with(this.hostActivity).load(com.xunmeng.pinduoduo.shake.b.b.b().getShakeGif()).priority(Priority.IMMEDIATE).listener(new GlideUtils.Listener() { // from class: com.xunmeng.pinduoduo.shake.ui.ShakePopupTemplate.1
                @Override // com.xunmeng.pinduoduo.glide.GlideUtils.Listener
                public boolean onException(Exception exc, Object obj, Target target, boolean z) {
                    ShakePopupTemplate.this.dismiss();
                    return false;
                }

                @Override // com.xunmeng.pinduoduo.glide.GlideUtils.Listener
                public boolean onResourceReady(Object obj, Object obj2, Target target, boolean z, boolean z2) {
                    ShakePopupTemplate.this.show();
                    return false;
                }
            }).into(this.shakeImageView);
            String shakeGifBg = com.xunmeng.pinduoduo.shake.b.b.b().getShakeGifBg();
            if (!TextUtils.isEmpty(shakeGifBg)) {
                GlideUtils.with(this.hostActivity).load(shakeGifBg).priority(Priority.IMMEDIATE).into(this.shakeImageBgView);
            }
        } else {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00074QD", "0");
            this.usingBackupShakeImage = true;
            this.shakeImageView.setImageResource(R.drawable.pdd_res_0x7f0706ba);
            show();
        }
        return inflate;
    }

    public void updateShakeView(String str, String str2) {
        TextView textView = this.shakeJumpTextView;
        if (str == null) {
            str = com.pushsdk.a.d;
        }
        l.O(textView, str);
        if (!TextUtils.isEmpty(str2) && !this.usingBackupShakeImage) {
            if (GlideUtils.isExistsLocalImageCache(this.hostActivity, str2)) {
                Logger.logI(com.pushsdk.a.d, "\u0005\u00074QS\u0005\u0007%s", "0", str2);
                GlideUtils.with(this.hostActivity).load(str2).priority(Priority.IMMEDIATE).listener(new GlideUtils.Listener() { // from class: com.xunmeng.pinduoduo.shake.ui.ShakePopupTemplate.3
                    @Override // com.xunmeng.pinduoduo.glide.GlideUtils.Listener
                    public boolean onResourceReady(Object obj, Object obj2, Target target, boolean z, boolean z2) {
                        AlphaAnimation alphaAnimation = new AlphaAnimation(1.0f, 0.0f);
                        alphaAnimation.setDuration(200L);
                        alphaAnimation.setAnimationListener(new com.aimi.android.common.g.a.a() { // from class: com.xunmeng.pinduoduo.shake.ui.ShakePopupTemplate.3.1
                            @Override // com.aimi.android.common.g.a.a, android.view.animation.Animation.AnimationListener
                            public void onAnimationEnd(Animation animation) {
                                l.U(ShakePopupTemplate.this.shakeImageView, 4);
                            }
                        });
                        ShakePopupTemplate.this.shakeImageView.startAnimation(alphaAnimation);
                        l.U(ShakePopupTemplate.this.secondShakeImageView, 0);
                        AlphaAnimation alphaAnimation2 = new AlphaAnimation(0.0f, 1.0f);
                        alphaAnimation2.setDuration(200L);
                        ShakePopupTemplate.this.secondShakeImageView.startAnimation(alphaAnimation2);
                        return false;
                    }

                    @Override // com.xunmeng.pinduoduo.glide.GlideUtils.Listener
                    public boolean onException(Exception exc, Object obj, Target target, boolean z) {
                        return false;
                    }
                }).into(this.secondShakeImageView);
                return;
            }
            Logger.logI(com.pushsdk.a.d, "\u0005\u00074Rb", "0");
            GlideUtils.with(NewBaseApplication.getContext()).diskCacheStrategy(DiskCacheStrategy.ALL).load(str2).downloadOnly(new EmptyTarget<>());
            return;
        }
        Logger.logI(com.pushsdk.a.d, "\u0005\u00074QR", "0");
    }

    public ShakePopupTemplate(PopupEntity popupEntity) {
        super(popupEntity);
        this.usingBackupShakeImage = false;
        this.STACK_TOP_PAGE_CHECK_IGNORE_QUERIES = Collections.singletonList(Consts.PAGE_SOURCE);
    }

    private void request() {
        HttpCall.Builder builder = HttpCall.get();
        builder.url(com.xunmeng.pinduoduo.aj.b.a(NewBaseApplication.getContext()) + "/api/shake/current_material").requestTimeout(com.xunmeng.pinduoduo.shake.b.b.b().getRequestTimeout()).callback(new AnonymousClass2()).build().execute();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.xunmeng.pinduoduo.popup.template.app.a, com.xunmeng.pinduoduo.popup.template.base.a
    public void onCreate() {
        super.onCreate();
        this.model = (ActivityModel) JSONFormatUtils.fromJson(this.popupEntity.getData(), ActivityModel.class);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.xunmeng.pinduoduo.popup.template.base.a
    public void onImpr() {
        request();
        try {
            Vibrator vibrator = (Vibrator) this.hostActivity.getSystemService("vibrator");
            if (vibrator != null) {
                com.xunmeng.pinduoduo.sensitive_api.o.a.a(vibrator, 400L, "com.xunmeng.pinduoduo.shake.ui.ShakePopupTemplate");
            }
            com.xunmeng.pinduoduo.shake.a.b().e();
        } catch (Exception e) {
            Logger.e("ShakePopupTemplate", "exception when vibrate and play shake sound", e);
        }
        EventTrackSafetyUtils.with(this.hostActivity).op(IEventTrack.Op.IMPR).pageElSn(2505054).track();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.xunmeng.pinduoduo.popup.template.base.a
    public boolean delayShow() {
        return true;
    }

    @Override // com.xunmeng.pinduoduo.popup.template.base.a
    public Class<? extends n> getSupportDataEntityClazz() {
        return null;
    }
}
