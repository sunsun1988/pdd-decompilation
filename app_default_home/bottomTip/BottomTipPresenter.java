package com.xunmeng.pinduoduo.app_default_home.bottomTip;

import android.arch.lifecycle.DefaultLifecycleObserver;
import android.arch.lifecycle.LifecycleOwner;
import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.aimi.android.common.cmt.CMTCallback;
import com.aimi.android.common.http.HttpCall;
import com.aimi.android.common.util.ActivityToastUtil;
import com.google.gson.JsonObject;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pdd_av_foundation.pdd_live_push.config.VideoResolutionLevel;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.aop_defensor.p;
import com.xunmeng.pinduoduo.app_default_home.c.c;
import com.xunmeng.pinduoduo.app_default_home.dualcolumn.DefaultHomeFragmentDouble;
import com.xunmeng.pinduoduo.app_default_home.entity.HomePageData;
import com.xunmeng.pinduoduo.app_dynamic_view.e.e;
import com.xunmeng.pinduoduo.app_dynamic_view.entity.DynamicTemplateEntity;
import com.xunmeng.pinduoduo.app_dynamic_view.entity.DynamicViewEntity;
import com.xunmeng.pinduoduo.base.fragment.BaseFragment;
import com.xunmeng.pinduoduo.base.fragment.PDDFragment;
import com.xunmeng.pinduoduo.basekit.c.d;
import com.xunmeng.pinduoduo.basekit.common.NewAppConfig;
import com.xunmeng.pinduoduo.basekit.http.entity.HttpError;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.basekit.util.TimeStamp;
import com.xunmeng.pinduoduo.e.i;
import com.xunmeng.pinduoduo.pay_core.error.ErrorPayload;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class BottomTipPresenter implements DefaultLifecycleObserver {
    private static Boolean isSupportBottomTip;
    private FrameLayout mBottomTipView;
    private com.xunmeng.pinduoduo.app_dynamic_view.f.b<DynamicViewEntity> mCurrentDynamicHolder = null;
    public DynamicViewEntity mCurrentDynamicViewEntity;
    private final PDDFragment mPddFragment;

    private boolean isTemplateChange(DynamicViewEntity dynamicViewEntity, DynamicViewEntity dynamicViewEntity2) {
        String str;
        if (dynamicViewEntity == null) {
            return true;
        }
        DynamicTemplateEntity dynamicTemplateEntity = dynamicViewEntity.getDynamicTemplateEntity();
        DynamicTemplateEntity dynamicTemplateEntity2 = dynamicViewEntity2.getDynamicTemplateEntity();
        String str2 = com.pushsdk.a.d;
        if (dynamicTemplateEntity != null) {
            str = dynamicTemplateEntity.getTemplateContent();
        } else {
            str = com.pushsdk.a.d;
        }
        if (dynamicTemplateEntity2 != null) {
            str2 = dynamicTemplateEntity2.getTemplateContent();
        }
        return !TextUtils.equals(str, str2);
    }

    private void addBottomTipView() {
        PDDFragment pDDFragment;
        if (this.mBottomTipView == null && (pDDFragment = this.mPddFragment) != null && pDDFragment.getContext() != null) {
            FrameLayout frameLayout = new FrameLayout(this.mPddFragment.getContext());
            this.mBottomTipView = frameLayout;
            frameLayout.setId(R.id.pdd_res_0x7f090218);
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, ScreenUtil.dip2px(36.0f));
            layoutParams.gravity = 80;
            this.mBottomTipView.setLayoutParams(layoutParams);
            if (this.mPddFragment.getView() instanceof ViewGroup) {
                ((ViewGroup) this.mPddFragment.getView()).addView(this.mBottomTipView);
            }
        }
        PDDFragment pDDFragment2 = this.mPddFragment;
        if (pDDFragment2 instanceof DefaultHomeFragmentDouble) {
            ((DefaultHomeFragmentDouble) pDDFragment2).l(36);
        }
    }

    private com.xunmeng.pinduoduo.app_dynamic_view.f.b<DynamicViewEntity> generateDyViewHolder(View view) {
        final com.xunmeng.pinduoduo.app_dynamic_view.f.b<DynamicViewEntity> bVar = new com.xunmeng.pinduoduo.app_dynamic_view.f.b<>(view, null, this.mPddFragment);
        bVar.am();
        bVar.an();
        bVar.u(ScreenUtil.getDisplayWidth(), ScreenUtil.dip2px(36.0f));
        bVar.ai(39002, new com.xunmeng.pinduoduo.lego.service.a(this, bVar) { // from class: com.xunmeng.pinduoduo.app_default_home.bottomTip.a
            private final BottomTipPresenter b;
            private final com.xunmeng.pinduoduo.app_dynamic_view.f.b c;

            @Override // com.xunmeng.pinduoduo.lego.service.a
            public Object a(List list, Context context) {
                return this.b.lambda$generateDyViewHolder$0$BottomTipPresenter(this.c, list, context);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.b = this;
                this.c = bVar;
            }
        });
        return bVar;
    }

    private String generateParams(boolean z) {
        JsonObject jsonObject = new JsonObject();
        jsonObject.addProperty("mini_size", Boolean.valueOf(isMiniSize()));
        if (z) {
            jsonObject.addProperty("close_btn_time", Long.valueOf(p.c(TimeStamp.getRealLocalTime()) / 1000));
        }
        return jsonObject.toString();
    }

    public static boolean isSupportBottomTip() {
        if (isSupportBottomTip == null) {
            boolean z = false;
            if (i.a("ab_default_home_bottom_tip_6870", false) && !d.a()) {
                z = true;
            }
            isSupportBottomTip = Boolean.valueOf(z);
        }
        return p.g(isSupportBottomTip);
    }

    private void requestCancel() {
        updateView(this.mPddFragment, "/api/growth/spain/index_goods_cpn/query_banner", true, false);
    }

    private void requestConfirm() {
        updateView(this.mPddFragment, "/api/growth/spain/index_goods_cpn/claim", false, true);
    }

    public void removeBottomTipView() {
        PDDFragment pDDFragment;
        if (this.mBottomTipView != null && (pDDFragment = this.mPddFragment) != null) {
            if (pDDFragment.getView() instanceof ViewGroup) {
                ((ViewGroup) this.mPddFragment.getView()).removeView(this.mBottomTipView);
            }
            this.mBottomTipView = null;
            this.mCurrentDynamicHolder = null;
            this.mCurrentDynamicViewEntity = null;
        }
        Logger.logI(com.pushsdk.a.d, "\u0005\u000721A", "0");
        PDDFragment pDDFragment2 = this.mPddFragment;
        if (pDDFragment2 instanceof DefaultHomeFragmentDouble) {
            ((DefaultHomeFragmentDouble) pDDFragment2).l(0);
        }
    }

    public void requestUpdate() {
        if (this.mCurrentDynamicHolder != null) {
            if (c.c()) {
                removeBottomTipView();
            } else {
                updateView(this.mPddFragment, "/api/growth/spain/index_goods_cpn/query_banner", false, false);
            }
        }
    }

    public BottomTipPresenter(PDDFragment pDDFragment) {
        this.mPddFragment = pDDFragment;
    }

    public static void appendParams(Map<String, String> map) {
        String str;
        if (isMiniSize()) {
            str = "1";
        } else {
            str = "0";
        }
        l.I(map, "small_screen", str);
    }

    private static boolean isMiniSize() {
        if (ScreenUtil.px2dip(ScreenUtil.getDisplayWidth()) < 375) {
            return true;
        }
        return false;
    }

    private void onReceiveHomeNotification(List<Object> list, Context context, com.xunmeng.pinduoduo.app_dynamic_view.f.b bVar) {
        JSONObject j = e.j(list);
        if (j != null) {
            String optString = j.optString("event_name");
            Logger.logI("BottomTipPresenter", "eventName = " + optString, "0");
            char c = 65535;
            switch (l.i(optString)) {
                case -1121856160:
                    if (l.R(optString, "delete_self")) {
                        c = 2;
                        break;
                    }
                    break;
                case 94756344:
                    if (l.R(optString, "close")) {
                        c = 0;
                        break;
                    }
                    break;
                case 951117504:
                    if (l.R(optString, ErrorPayload.STYLE_CONFIRM)) {
                        c = 1;
                        break;
                    }
                    break;
                case 1126556261:
                    if (l.R(optString, "show_toast")) {
                        c = 3;
                        break;
                    }
                    break;
            }
            if (c != 0) {
                if (c != 1) {
                    if (c != 2) {
                        if (c == 3) {
                            showToast(j.optString(ErrorPayload.STYLE_TOAST, com.pushsdk.a.d));
                            return;
                        }
                        return;
                    }
                    removeBottomTipView();
                    return;
                }
                requestConfirm();
                return;
            }
            requestCancel();
            removeBottomTipView();
        }
    }

    private void updateView(BaseFragment baseFragment, String str, boolean z, final boolean z2) {
        Object obj = null;
        HttpCall.Builder header = HttpCall.get().method("POST").url(com.xunmeng.pinduoduo.aj.b.i(str, null)).header(com.xunmeng.pinduoduo.aj.c.b());
        if (baseFragment != null) {
            obj = baseFragment.requestTag();
        }
        header.tag(obj).params(generateParams(z)).callback(new CMTCallback<b>() { // from class: com.xunmeng.pinduoduo.app_default_home.bottomTip.BottomTipPresenter.1
            @Override // com.xunmeng.pinduoduo.basekit.http.callback.CommonCallback
            /* renamed from: c */
            public void onResponseSuccess(int i, b bVar) {
                if (bVar == null) {
                    return;
                }
                if (!bVar.b) {
                    BottomTipPresenter.this.removeBottomTipView();
                } else if (BottomTipPresenter.this.mCurrentDynamicViewEntity != null) {
                    BottomTipPresenter.this.mCurrentDynamicViewEntity.setData(bVar.f7121a);
                    BottomTipPresenter bottomTipPresenter = BottomTipPresenter.this;
                    bottomTipPresenter.bindData(bottomTipPresenter.mCurrentDynamicViewEntity);
                }
            }

            @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
            public void onFailure(Exception exc) {
                super.onFailure(exc);
                if (z2) {
                    BottomTipPresenter.this.showToast("网络异常，请重试");
                }
            }

            @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
            public void onResponseError(int i, HttpError httpError) {
                super.onResponseError(i, httpError);
                if (z2) {
                    BottomTipPresenter.this.showToast("网络异常，请重试");
                }
            }
        }).build().execute();
    }

    public void bindData(HomePageData homePageData) {
        if (!homePageData.isGrayMode() && !com.aimi.android.common.auth.b.S() && !NewAppConfig.e() && homePageData.bottomTipEntity != null && !c.c()) {
            bindData(homePageData.bottomTipEntity);
            return;
        }
        Logger.logW(com.pushsdk.a.d, "\u0005\u0007215", "0");
        removeBottomTipView();
    }

    public void bindData(DynamicViewEntity dynamicViewEntity) {
        addBottomTipView();
        if (this.mBottomTipView == null) {
            return;
        }
        if (this.mCurrentDynamicHolder == null || isTemplateChange(this.mCurrentDynamicViewEntity, dynamicViewEntity)) {
            this.mCurrentDynamicHolder = generateDyViewHolder(this.mBottomTipView);
        }
        this.mCurrentDynamicViewEntity = dynamicViewEntity;
        this.mCurrentDynamicHolder.bindData(dynamicViewEntity);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ Object lambda$generateDyViewHolder$0$BottomTipPresenter(com.xunmeng.pinduoduo.app_dynamic_view.f.b bVar, List list, Context context) throws Exception {
        onReceiveHomeNotification(list, context, bVar);
        return null;
    }

    public void showToast(String str) {
        if (!TextUtils.isEmpty(str) && this.mPddFragment != null) {
            new ActivityToastUtil.a().a(this.mPddFragment.getActivity()).d(17).b(str).c(VideoResolutionLevel.DEFAULT_MAX_SOFT_ENCODE_KBPS).f();
        }
    }

    @Override // android.arch.lifecycle.DefaultLifecycleObserver, android.arch.lifecycle.FullLifecycleObserver
    public void onCreate(LifecycleOwner lifecycleOwner) {
        android.arch.lifecycle.c.a(this, lifecycleOwner);
    }

    @Override // android.arch.lifecycle.DefaultLifecycleObserver, android.arch.lifecycle.FullLifecycleObserver
    public void onDestroy(LifecycleOwner lifecycleOwner) {
        android.arch.lifecycle.c.f(this, lifecycleOwner);
    }

    @Override // android.arch.lifecycle.DefaultLifecycleObserver, android.arch.lifecycle.FullLifecycleObserver
    public void onPause(LifecycleOwner lifecycleOwner) {
        android.arch.lifecycle.c.d(this, lifecycleOwner);
    }

    @Override // android.arch.lifecycle.DefaultLifecycleObserver, android.arch.lifecycle.FullLifecycleObserver
    public void onResume(LifecycleOwner lifecycleOwner) {
        android.arch.lifecycle.c.c(this, lifecycleOwner);
    }

    @Override // android.arch.lifecycle.DefaultLifecycleObserver, android.arch.lifecycle.FullLifecycleObserver
    public void onStart(LifecycleOwner lifecycleOwner) {
        android.arch.lifecycle.c.b(this, lifecycleOwner);
    }

    @Override // android.arch.lifecycle.DefaultLifecycleObserver, android.arch.lifecycle.FullLifecycleObserver
    public void onStop(LifecycleOwner lifecycleOwner) {
        android.arch.lifecycle.c.e(this, lifecycleOwner);
    }
}
