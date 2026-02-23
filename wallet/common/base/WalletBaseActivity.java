package com.xunmeng.pinduoduo.wallet.common.base;

import android.app.Activity;
import android.content.Intent;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.support.v4.app.DialogFragment;
import android.support.v4.app.Fragment;
import android.support.v4.app.FragmentActivity;
import android.support.v4.app.FragmentManager;
import android.text.TextUtils;
import android.view.MotionEvent;
import com.google.gson.reflect.TypeToken;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.aop_defensor.j;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.base.activity.BaseActivity;
import com.xunmeng.pinduoduo.base.fragment.BaseFragment;
import com.xunmeng.pinduoduo.base.fragment.SlidePDDFragment;
import com.xunmeng.pinduoduo.base.widget.loading.LoadingType;
import com.xunmeng.pinduoduo.base.widget.loading.LoadingViewHolder;
import com.xunmeng.pinduoduo.basekit.util.JSONFormatUtils;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class WalletBaseActivity extends BaseActivity implements com.xunmeng.pinduoduo.app_swipe.a, c {

    /* renamed from: a  reason: collision with root package name */
    private com.xunmeng.pinduoduo.wallet.common.base.services.b f25467a;
    private LoadingViewHolder q = new LoadingViewHolder();
    private final com.xunmeng.pinduoduo.wallet.common.base.services.a r = new com.xunmeng.pinduoduo.wallet.common.base.services.a("DDPay.WalletBaseActivity", this);
    private boolean s = false;
    private com.xunmeng.pinduoduo.app_swipe.c t;

    public void aC() {
        aD(null);
    }

    public void aD(String str) {
        aE(str, null);
    }

    public void az(String str) {
        this.s = true;
        if (this.f25467a == null) {
            this.f25467a = new com.xunmeng.pinduoduo.wallet.common.base.services.b(this);
        }
        this.f25467a.b(str);
    }

    private void u() {
        try {
            if (this.t == null) {
                com.xunmeng.pinduoduo.app_swipe.c cVar = new com.xunmeng.pinduoduo.app_swipe.c(this);
                int v = v();
                if (v > 0) {
                    cVar.c = (int) ((v * ScreenUtil.getDisplayDensity()) + 0.5f);
                }
                this.t = cVar;
            }
        } catch (Exception e) {
            Logger.e("DDPay.WalletBaseActivity", e);
            finish();
        }
    }

    public void aG(DialogFragment dialogFragment, String str) {
        this.r.a(dialogFragment, str);
    }

    public void aH(String str) {
        this.r.b(str);
    }

    public void aI(DialogFragment dialogFragment) {
        this.r.c(dialogFragment);
    }

    @Override // com.xunmeng.pinduoduo.base.activity.BaseActivity, android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (this.t != null) {
            Fragment d = com.xunmeng.pinduoduo.fragment_slide.a.c.d(com.xunmeng.pinduoduo.fragment_slide.a.c.f(this));
            if (d instanceof SlidePDDFragment) {
                SlidePDDFragment slidePDDFragment = (SlidePDDFragment) d;
                if (slidePDDFragment.fragSwipeHelper != null && slidePDDFragment.supportSlideBack() && aJ()) {
                    if (!slidePDDFragment.dealWithTouchEvent(motionEvent) && !super.dispatchTouchEvent(motionEvent)) {
                        return false;
                    }
                    return true;
                } else if (!this.t.l(motionEvent) && !super.dispatchTouchEvent(motionEvent)) {
                    return false;
                } else {
                    return true;
                }
            } else if (!this.t.l(motionEvent) && !super.dispatchTouchEvent(motionEvent)) {
                return false;
            } else {
                return true;
            }
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // com.xunmeng.pinduoduo.app_swipe.a
    public void o(com.xunmeng.pinduoduo.app_swipe.a.b bVar) {
        com.xunmeng.pinduoduo.app_swipe.c cVar = this.t;
        if (cVar != null) {
            cVar.n(bVar);
        }
    }

    private int v() {
        if (m() && (currentFragment() instanceof BaseFragment)) {
            BaseFragment baseFragment = (BaseFragment) currentFragment();
            if (baseFragment.supportSlideBack()) {
                try {
                    Integer num = (Integer) ((LinkedHashMap) JSONFormatUtils.getGson().fromJson(com.xunmeng.pinduoduo.apollo.a.l().y("swipe.page_edge_size", "{}"), new TypeToken<LinkedHashMap<String, Integer>>() { // from class: com.xunmeng.pinduoduo.wallet.common.base.WalletBaseActivity.1
                    }.getType())).get((String) l.h(baseFragment.getPageContext(), "page_sn"));
                    if (num != null && num.intValue() > 0) {
                        return num.intValue();
                    }
                } catch (Exception e) {
                    Logger.e("DDPay.WalletBaseActivity", e);
                }
            }
        }
        return 0;
    }

    public void aE(String str, String... strArr) {
        LoadingType loadingType;
        if (isFinishing()) {
            Logger.logW(com.pushsdk.a.d, "\u0005\u00075Da", "0");
            return;
        }
        this.s = true;
        com.xunmeng.pinduoduo.wallet.common.base.services.b bVar = this.f25467a;
        if (bVar != null) {
            bVar.a();
        }
        if (strArr == null || strArr.length == 0) {
            strArr = new String[1];
            if (!TextUtils.isEmpty(str)) {
                loadingType = LoadingType.MESSAGE;
            } else {
                loadingType = LoadingType.BLACK;
            }
            strArr[0] = loadingType.name;
        }
        this.q.showLoading(findViewById(16908290), str, true, strArr);
    }

    public void aF() {
        if (isFinishing()) {
            Logger.logW(com.pushsdk.a.d, "\u0005\u00075Do", "0");
            return;
        }
        this.s = false;
        com.xunmeng.pinduoduo.wallet.common.base.services.b bVar = this.f25467a;
        if (bVar != null) {
            bVar.a();
        }
        this.q.hideLoading();
        aH(WalletBaseFragment.FRAGMENT_TAG_LOADING);
    }

    protected void ay() {
        Map<String, String> map;
        Intent intent = getIntent();
        if (intent != null && (map = (Map) j.i(intent, BaseFragment.EXTRA_KEY_REFERER)) != null) {
            if (l.R("true", l.h(map, BaseFragment.EXTRA_REUSE_PAGE_CONTEXT))) {
                if (this.ag == null) {
                    this.ag = new HashMap();
                }
                this.ag.clear();
                map.remove(BaseFragment.EXTRA_REUSE_PAGE_CONTEXT);
                this.ag.putAll(map);
                return;
            }
            initReferPageContext(map);
        }
    }

    @Override // com.xunmeng.pinduoduo.base.activity.BaseActivity, android.app.Activity
    public void finish() {
        if (ax()) {
            overridePendingTransition(R.anim.pdd_res_0x7f0100b3, R.anim.pdd_res_0x7f0100b5);
        }
        super.finish();
    }

    @Override // com.xunmeng.pinduoduo.wallet.common.base.c
    public FragmentManager getDialogFragmentManager() {
        return getSupportFragmentManager();
    }

    @Override // com.xunmeng.pinduoduo.wallet.common.base.c
    public boolean isLegallyLoading() {
        if (!isFinishing() && this.s) {
            return true;
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.xunmeng.pinduoduo.base.activity.BaseActivity, com.xunmeng.pinduoduo.base.activity.BaseFragmentActivity, android.support.v4.app.FragmentActivity, android.support.v4.app.SupportActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        ay();
        u();
    }

    @Override // com.xunmeng.pinduoduo.app_swipe.a.c
    public Bitmap p() {
        return com.xunmeng.pinduoduo.app_swipe.b.a(this);
    }

    @Override // com.xunmeng.pinduoduo.wallet.common.base.c
    public void showLoading(String str, String... strArr) {
        aD(str);
    }

    public boolean aA() {
        return this.s;
    }

    public boolean aB() {
        return true;
    }

    protected boolean aJ() {
        return true;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public boolean ax() {
        return true;
    }

    @Override // com.xunmeng.pinduoduo.app_swipe.a
    public Activity b() {
        return this;
    }

    @Override // com.xunmeng.pinduoduo.wallet.common.base.c
    public FragmentActivity getActivity() {
        return this;
    }

    @Override // com.xunmeng.pinduoduo.base.activity.BaseActivity
    protected int getStatusBarColor() {
        return 0;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.xunmeng.pinduoduo.base.activity.BaseActivity
    public boolean isChangeStatusBarColor() {
        return true;
    }

    @Override // com.xunmeng.pinduoduo.app_swipe.a
    public boolean m() {
        return true;
    }

    @Override // com.xunmeng.pinduoduo.app_swipe.a
    public boolean n() {
        return true;
    }
}
