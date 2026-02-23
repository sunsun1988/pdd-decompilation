package com.xunmeng.pinduoduo.wallet.common.base;

import android.content.Intent;
import android.os.Bundle;
import android.support.v4.app.Fragment;
import android.support.v4.app.FragmentManager;
import android.support.v4.app.FragmentTransaction;
import android.text.TextUtils;
import android.util.Log;
import com.aimi.android.common.stat.EventTrackInfo;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.wallet.common.base.services.LiveDataBus;
import com.xunmeng.pinduoduo.wallet.common.error.WalletMarmot;
import java.lang.reflect.Field;
import java.util.Deque;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.Map;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public abstract class WalletBaseFragmentActivity extends WalletBaseActivity implements b {
    protected FragmentManager aK;
    protected LiveDataBus aL;
    protected WalletBaseFragment aM;
    protected Deque<WalletBaseFragment> aN = new LinkedList();
    protected boolean aO = false;

    protected abstract void a();

    protected void aT(WalletBaseFragment walletBaseFragment) {
        aW(walletBaseFragment, false, true);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void aU(WalletBaseFragment walletBaseFragment, boolean z) {
        aW(walletBaseFragment, z, false);
    }

    protected abstract com.xunmeng.pinduoduo.wallet.common.accountbiz.b.a s();

    private Bundle q(Bundle bundle) {
        if (bundle != null) {
            bundle.remove("android:support:fragments");
        }
        return bundle;
    }

    @Override // com.xunmeng.pinduoduo.wallet.common.base.WalletBaseActivity
    protected boolean aJ() {
        if (this.aN.size() != 0 && m()) {
            return true;
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void aP() {
        Logger.logI(com.pushsdk.a.d, "\u0005\u00075D2", "0");
        if (!this.aN.isEmpty()) {
            aT(this.aN.pop());
        } else {
            finish();
        }
    }

    public void aR() {
        Intent intent;
        Logger.logI(com.pushsdk.a.d, "\u0005\u00075DP", "0");
        com.xunmeng.pinduoduo.wallet.common.accountbiz.b.a s = s();
        Intent intent2 = null;
        if (s != null) {
            intent = s.a().j;
        } else {
            intent = null;
        }
        if (intent != null) {
            intent.putExtra("callback", true);
        }
        setResult(-1, intent);
        if (s != null) {
            intent2 = s.a().i;
        }
        if (intent2 != null && intent2.getComponent() != null) {
            String className = intent2.getComponent().getClassName();
            try {
                Logger.logI(com.pushsdk.a.d, "\u0005\u00075Ej", "0");
                intent2.setClassName(this, className);
                intent2.putExtra("callback", true);
                com.xunmeng.pinduoduo.sa.aop.b.a(this, intent2, "com.xunmeng.pinduoduo.wallet.common.base.WalletBaseFragmentActivity#j");
            } catch (Exception e) {
                Logger.e("DDPay.WalletBaseFragmentActivity", e);
                HashMap hashMap = new HashMap();
                l.I(hashMap, "className", className);
                l.I(hashMap, "error_stack", Log.getStackTraceString(e));
                WalletMarmot.d(WalletMarmot.MarmotError.ACTIVITY_NOT_FOUND).g(hashMap).l();
            }
        }
        super.finish();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void aV(WalletBaseFragment walletBaseFragment) {
        this.aM = walletBaseFragment;
        this.am = walletBaseFragment;
    }

    protected void aW(WalletBaseFragment walletBaseFragment, boolean z, boolean z2) {
        WalletBaseFragment walletBaseFragment2;
        if (walletBaseFragment != null && walletBaseFragment != this.aM) {
            FragmentTransaction beginTransaction = this.aK.beginTransaction();
            if (z2) {
                WalletBaseFragment walletBaseFragment3 = this.aM;
                if (walletBaseFragment3 != null && !walletBaseFragment3.backFromSlide()) {
                    beginTransaction.setCustomAnimations(R.anim.pdd_res_0x7f0100b3, R.anim.pdd_res_0x7f0100b5);
                }
            } else if (this.aO) {
                beginTransaction.setCustomAnimations(R.anim.pdd_res_0x7f0100b6, R.anim.pdd_res_0x7f0100b7);
            }
            this.aO = true;
            WalletBaseFragment walletBaseFragment4 = this.aM;
            if (walletBaseFragment4 != null) {
                beginTransaction.hide(walletBaseFragment4);
            }
            if (walletBaseFragment.isAdded()) {
                walletBaseFragment.resetSlide();
                beginTransaction.show(walletBaseFragment);
            } else {
                beginTransaction.add(R.id.pdd_res_0x7f0915c1, walletBaseFragment, walletBaseFragment.getTagName());
            }
            walletBaseFragment.setSlideFragmentTag(walletBaseFragment.getTagName(), this);
            if (z && (walletBaseFragment2 = this.aM) != null) {
                this.aN.push(walletBaseFragment2);
            }
            beginTransaction.commitAllowingStateLoss();
            aV(walletBaseFragment);
            walletBaseFragment.onFragmentShown();
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void aY() {
        this.aN.clear();
    }

    @Override // com.xunmeng.pinduoduo.wallet.common.base.WalletBaseActivity, com.xunmeng.pinduoduo.base.activity.BaseActivity, android.app.Activity
    public void finish() {
        Intent intent;
        Logger.logI(com.pushsdk.a.d, "\u0005\u00075Dy", "0");
        com.xunmeng.pinduoduo.wallet.common.accountbiz.b.a s = s();
        if (s != null) {
            intent = s.a().h;
        } else {
            intent = null;
        }
        if (intent != null && intent.getComponent() != null) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00075Dz", "0");
            intent.setClassName(this, intent.getComponent().getClassName());
            com.xunmeng.pinduoduo.sa.aop.b.a(this, intent, "com.xunmeng.pinduoduo.wallet.common.base.WalletBaseFragmentActivity#finish");
            aQ();
            return;
        }
        aQ();
    }

    @Override // com.xunmeng.pinduoduo.wallet.common.base.WalletBaseActivity, com.xunmeng.pinduoduo.app_swipe.a
    public boolean m() {
        WalletBaseFragment walletBaseFragment = this.aM;
        if (walletBaseFragment != null && !walletBaseFragment.isLoading()) {
            return true;
        }
        return false;
    }

    @Override // com.xunmeng.pinduoduo.wallet.common.base.WalletBaseActivity
    public void aF() {
        super.aF();
        WalletBaseFragment walletBaseFragment = this.aM;
        if (walletBaseFragment != null && walletBaseFragment.isSelfLoading()) {
            this.aM.hideLoadingSelf();
        }
    }

    public void aS(String str) {
        if (isFinishing()) {
            Logger.logW(com.pushsdk.a.d, "\u0005\u00075Eu", "0");
        } else {
            com.xunmeng.pinduoduo.wallet.common.widget.dialog.e.c(this, str);
        }
    }

    public <T extends WalletBaseFragment> T aX(Class<T> cls) {
        Fragment findFragmentByTag = this.aK.findFragmentByTag(cls.getCanonicalName());
        if (findFragmentByTag != null && findFragmentByTag.getClass() == cls) {
            return (T) findFragmentByTag;
        }
        return null;
    }

    @Override // com.xunmeng.pinduoduo.wallet.common.base.b
    public Map<String, String> ba() {
        Field[] declaredFields;
        EventTrackInfo eventTrackInfo;
        try {
            for (Field field : getClass().getDeclaredFields()) {
                if (field.isAnnotationPresent(EventTrackInfo.class) && (eventTrackInfo = (EventTrackInfo) field.getAnnotation(EventTrackInfo.class)) != null) {
                    String key = eventTrackInfo.key();
                    String value = eventTrackInfo.value();
                    if (TextUtils.isEmpty(value)) {
                        field.setAccessible(true);
                        value = String.valueOf(field.get(this));
                    }
                    this.af.put(key, value);
                }
            }
        } catch (Throwable th) {
            Logger.e("DDPay.WalletBaseFragmentActivity", th);
        }
        return this.af;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.xunmeng.pinduoduo.wallet.common.base.WalletBaseActivity, com.xunmeng.pinduoduo.base.activity.BaseActivity, com.xunmeng.pinduoduo.base.activity.BaseFragmentActivity, android.support.v4.app.FragmentActivity, android.support.v4.app.SupportActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(q(bundle));
        setContentView(R.layout.pdd_res_0x7f0c090d);
        this.aK = getSupportFragmentManager();
        a();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final void aQ() {
        super.finish();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public Fragment aZ() {
        return this.aM;
    }

    @Override // com.xunmeng.pinduoduo.base.activity.BaseFragmentActivity
    public Fragment currentFragment() {
        return this.aM;
    }
}
