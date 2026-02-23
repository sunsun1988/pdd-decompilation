package com.xunmeng.pinduoduo.wallet.common.base;

import android.content.Context;
import android.graphics.Rect;
import android.os.Build;
import android.os.Bundle;
import android.support.v4.app.DialogFragment;
import android.support.v4.app.FragmentActivity;
import android.support.v4.app.FragmentManager;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.view.inputmethod.InputMethodManager;
import android.widget.EditText;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.app_base_ui.widget.PddTitleBar;
import com.xunmeng.pinduoduo.base.fragment.SlidePDDFragment;
import com.xunmeng.pinduoduo.base.lifecycle.VisibleType;
import com.xunmeng.pinduoduo.base.widget.loading.LoadingType;
import com.xunmeng.pinduoduo.basekit.message.Message0;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.util.aa;
import com.xunmeng.pinduoduo.wallet.common.base.services.LiveDataBus;
import com.xunmeng.pinduoduo.wallet.common.keyboard.m;
import com.xunmeng.pinduoduo.wallet.common.keyboard.r;
import com.xunmeng.pinduoduo.wallet.common.widget.PddTitleBarHelper;
import java.util.Map;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public abstract class WalletBaseFragment extends SlidePDDFragment implements View.OnTouchListener, com.xunmeng.pinduoduo.fragment_slide.b.b, c, e {
    public static final String FRAGMENT_TAG_LOADING = "frag_tag_loading";
    private static final String TAG = "DDPay.WalletBaseFragment";
    private boolean hasBecomeVisible;
    protected EditText lastFocusEditText;
    protected LiveDataBus mEventBus;
    protected com.xunmeng.pinduoduo.wallet.common.keyboard.a mKeyBoard;
    private com.xunmeng.pinduoduo.wallet.common.base.services.b mLoadingHandler;
    private ViewTreeObserver.OnWindowFocusChangeListener mOnWindowFocusChangeListener;
    private boolean isFragmentHidden = false;
    private int mSlideDx = 0;
    private int mPayPasswordStatus = 0;
    private final com.xunmeng.pinduoduo.wallet.common.base.services.a dialogFragmentManager = new com.xunmeng.pinduoduo.wallet.common.base.services.a(TAG, this);
    protected final com.xunmeng.pinduoduo.wallet.common.base.services.c mServiceRegistry = new com.xunmeng.pinduoduo.wallet.common.base.services.c();
    protected boolean isLoading = false;
    private String tagName = getClass().getCanonicalName();

    public void hideLoadingSelf() {
        this.isLoading = false;
        com.xunmeng.pinduoduo.wallet.common.base.services.b bVar = this.mLoadingHandler;
        if (bVar != null) {
            bVar.a();
        }
        removeDialogFragment(FRAGMENT_TAG_LOADING);
        super.hideLoading();
    }

    public void loadingWithDelay(String str) {
        this.isLoading = true;
        if (this.mLoadingHandler == null) {
            this.mLoadingHandler = new com.xunmeng.pinduoduo.wallet.common.base.services.b(this);
        }
        this.mLoadingHandler.b(str);
    }

    public void onFragmentShown() {
        this.pvCount = 0;
    }

    public void registerWalletKeyboardEt(View view) {
        registerWalletKeyboardEt(view, 1);
    }

    public void resetSlide() {
        this.mSlideDx = 0;
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.PDDFragment
    public void showLoading(String str, LoadingType loadingType) {
        showLoading(str, loadingType.name);
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.PDDFragment
    public void showLoading(String str, boolean z, String... strArr) {
        this.isLoading = true;
        com.xunmeng.pinduoduo.wallet.common.base.services.b bVar = this.mLoadingHandler;
        if (bVar != null) {
            bVar.a();
        }
        super.showLoading(str, z, LoadingType.MESSAGE.name);
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.PDDFragment
    public void showLoading(String str, String... strArr) {
        showLoading(str, false, strArr);
    }

    public boolean backFromSlide() {
        if (this.mSlideDx > 0) {
            return true;
        }
        return false;
    }

    public boolean hasLastFocusEditText() {
        if (this.lastFocusEditText != null) {
            return true;
        }
        return false;
    }

    public boolean hasSetPassword() {
        if (this.mPayPasswordStatus == 1) {
            return true;
        }
        return false;
    }

    public void hideWalletKeyboard() {
        com.xunmeng.pinduoduo.wallet.common.keyboard.a aVar = this.mKeyBoard;
        if (aVar != null) {
            aVar.m();
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public PddTitleBarHelper initPddTitleBar(PddTitleBar pddTitleBar) {
        return initPddTitleBar(pddTitleBar, new PddTitleBarHelper.TitleBarListenerAdapter() { // from class: com.xunmeng.pinduoduo.wallet.common.base.WalletBaseFragment.2
            @Override // com.xunmeng.pinduoduo.wallet.common.widget.PddTitleBarHelper.TitleBarListenerAdapter, com.xunmeng.pinduoduo.app_base_ui.widget.PddTitleBar.OnTitleBarListener
            public void onBack(View view) {
                WalletBaseFragment.this.onActivityBackPressed();
            }
        });
    }

    public void initWalletKeyboard(boolean z) {
        if (this.mKeyBoard == null) {
            com.xunmeng.pinduoduo.wallet.common.keyboard.a aVar = new com.xunmeng.pinduoduo.wallet.common.keyboard.a(new r());
            this.mKeyBoard = aVar;
            aVar.e = z;
        }
    }

    public boolean isKeyboardShowing() {
        com.xunmeng.pinduoduo.wallet.common.keyboard.a aVar = this.mKeyBoard;
        if (aVar != null && aVar.n()) {
            return true;
        }
        return false;
    }

    public boolean isLoading() {
        if (this.isLoading) {
            return true;
        }
        FragmentActivity activity = getActivity();
        if (activity != null && !activity.isFinishing() && (activity instanceof WalletBaseActivity)) {
            return ((WalletBaseActivity) activity).aA();
        }
        return false;
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.PDDFragment
    public void onBecomeVisible(boolean z, VisibleType visibleType) {
        this.hasBecomeVisible = z;
        onBecomeVisible(z);
    }

    protected void registerServices(Context context) {
        String str;
        if (context instanceof FragmentActivity) {
            this.mEventBus = LiveDataBus.getInstance((FragmentActivity) context);
        } else {
            Object[] objArr = new Object[1];
            if (context != null) {
                str = context.getClass().getName();
            } else {
                str = null;
            }
            objArr[0] = str;
            Logger.logW(com.pushsdk.a.d, "\u0005\u00075Ec\u0005\u0007%s", "0", objArr);
            this.mEventBus = new LiveDataBus();
        }
        this.mServiceRegistry.b(LiveDataBus.class, this.mEventBus);
    }

    public void removeDialogFragment(DialogFragment dialogFragment) {
        this.dialogFragmentManager.c(dialogFragment);
    }

    public void removeDialogFragment(String str) {
        this.dialogFragmentManager.b(str);
    }

    public void showDialogFragment(DialogFragment dialogFragment, String str) {
        this.dialogFragmentManager.a(dialogFragment, str);
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.PDDFragment
    protected void visibilityChangeOnHiddenChange(boolean z) {
        onBecomeVisible(!z, VisibleType.onHiddenChange);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public boolean checkClickable(View view) {
        if (aa.a()) {
            Logger.logW(getTag(), "\u0005\u00075EK\u0005\u0007%s", "0", view);
            return false;
        } else if (this.isFragmentHidden) {
            Logger.logW(com.pushsdk.a.d, "\u0005\u00075EL", "0");
            return false;
        } else if (isLoading()) {
            Logger.logW(getTag(), "\u0005\u00075EM\u0005\u0007%s", "0", view);
            return false;
        } else {
            FragmentActivity activity = getActivity();
            if (activity instanceof WalletBaseActivity) {
                WalletBaseActivity walletBaseActivity = (WalletBaseActivity) activity;
                if (!walletBaseActivity.isFinishing() && !walletBaseActivity.aB()) {
                    Logger.logW(com.pushsdk.a.d, "\u0005\u00075EN\u0005\u0007%s", "0", view);
                    return false;
                }
            }
            return true;
        }
    }

    @Override // com.xunmeng.pinduoduo.wallet.common.base.c
    public FragmentManager getDialogFragmentManager() {
        return getFragmentManager();
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.BaseFragment, com.aimi.android.common.interfaces.c
    public Map<String, String> getPageContext() {
        FragmentActivity activity = getActivity();
        Map<String, String> pageContext = super.getPageContext();
        if (activity instanceof b) {
            pageContext.putAll(((b) activity).ba());
        }
        return pageContext;
    }

    @Override // com.xunmeng.pinduoduo.fragment_slide.b.b
    public boolean hideInputAfterEnd() {
        return com.xunmeng.pinduoduo.fragment_slide.b.c.a(this);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void hideInputBoard(View view) {
        FragmentActivity activity = getActivity();
        if (activity != null && view != null) {
            InputMethodManager inputMethodManager = (InputMethodManager) activity.getSystemService("input_method");
            if (inputMethodManager != null && inputMethodManager.isActive()) {
                inputMethodManager.hideSoftInputFromWindow(view.getWindowToken(), 0);
            }
            hideWalletKeyboard();
        }
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.PDDFragment
    public void hideLoading() {
        hideLoadingSelf();
        FragmentActivity activity = getActivity();
        if (activity != null && !activity.isFinishing() && (activity instanceof WalletBaseActivity)) {
            ((WalletBaseActivity) activity).aF();
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public PddTitleBarHelper initPddTitleBar(PddTitleBar pddTitleBar, PddTitleBar.OnTitleBarListener onTitleBarListener) {
        return PddTitleBarHelper.initTitleBar(pddTitleBar, onTitleBarListener);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public PddTitleBarHelper initPddTitleBar(PddTitleBar pddTitleBar, String str) {
        PddTitleBarHelper initPddTitleBar = initPddTitleBar(pddTitleBar);
        initPddTitleBar.setTitleText(str);
        return initPddTitleBar;
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.PDDFragment
    protected View initView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        boolean z;
        int displayWidth = ScreenUtil.getDisplayWidth(getContext());
        int displayHeight = ScreenUtil.getDisplayHeight(getContext());
        Logger.logI(TAG, "[initView] width = " + displayWidth + " height = " + displayHeight, "0");
        if (displayWidth > 0 && displayHeight > 0 && displayHeight * 0.75f < displayWidth) {
            z = true;
        } else {
            z = false;
        }
        m.f25570a = z;
        return layoutInflater.inflate(getPageLayoutResourceId(), viewGroup, false);
    }

    protected void initWalletKeyboardIfNull() {
        initWalletKeyboard(allowKeyboardFold());
    }

    @Override // com.xunmeng.pinduoduo.wallet.common.base.c
    public boolean isLegallyLoading() {
        if (isAdded() && this.isLoading) {
            return true;
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void onActivityBackPressed() {
        FragmentActivity activity = getActivity();
        if (activity != null) {
            activity.onBackPressed();
        }
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.SlidePDDFragment, com.xunmeng.pinduoduo.base.fragment.BaseFragment, android.support.v4.app.Fragment
    public void onActivityCreated(Bundle bundle) {
        super.onActivityCreated(bundle);
        setOnSwipeListener(this);
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.BaseFragment, android.support.v4.app.Fragment
    public void onAttach(Context context) {
        super.onAttach(context);
        registerServices(context);
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.BaseFragment, android.support.v4.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        registerEvent("onWalletPayPasswordSetCompleted");
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.PDDFragment, android.support.v4.app.Fragment
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View onCreateView = super.onCreateView(layoutInflater, viewGroup, bundle);
        if (onCreateView != null) {
            onCreateView.setClickable(true);
            onCreateView.setOnTouchListener(this);
        }
        return onCreateView;
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.SlidePDDFragment, com.xunmeng.pinduoduo.base.fragment.BaseFragment, android.support.v4.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        unRegisterEvent("onWalletPayPasswordSetCompleted");
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.PDDFragment, com.xunmeng.pinduoduo.base.fragment.BaseFragment, android.support.v4.app.Fragment
    public void onHiddenChanged(boolean z) {
        super.onHiddenChanged(z);
        this.isFragmentHidden = z;
        Logger.logI(getTag(), "\u0005\u00075DS\u0005\u0007%s", "0", Boolean.valueOf(z));
        visibilityChangeOnHiddenChange(z);
        com.xunmeng.pinduoduo.wallet.common.keyboard.a aVar = this.mKeyBoard;
        if (aVar != null) {
            aVar.d = z;
        }
        if (this.lastFocusEditText != null) {
            if (z) {
                Logger.logI(getTag(), "\u0005\u00075DT", "0");
                hideInputBoard(this.lastFocusEditText);
                return;
            }
            Logger.logI(getTag(), "\u0005\u00075DU", "0");
            showInputBoard(this.lastFocusEditText);
        }
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.PDDFragment, com.xunmeng.pinduoduo.base.fragment.BaseFragment, android.support.v4.app.Fragment
    public void onPause() {
        super.onPause();
        visibilityChangeOnPause();
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.PDDFragment, com.xunmeng.pinduoduo.base.fragment.BaseFragment
    public void onReceive(Message0 message0) {
        super.onReceive(message0);
        if (message0 != null && l.R("onWalletPayPasswordSetCompleted", message0.name)) {
            setPayPasswordStatus(1);
        }
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.PDDFragment, com.xunmeng.pinduoduo.base.fragment.BaseFragment, android.support.v4.app.Fragment
    public void onResume() {
        super.onResume();
        visibilityChangeOnResume();
    }

    public void onRootTouched(MotionEvent motionEvent) {
        FragmentActivity activity = getActivity();
        if (this.mKeyBoard != null && activity != null && isAdded()) {
            this.mKeyBoard.i(motionEvent, activity.getCurrentFocus());
        }
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.BaseFragment
    public void onSlide(int i) {
        super.onSlide(i);
        this.mSlideDx = i;
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        onRootTouched(motionEvent);
        return false;
    }

    public void registerNormalKeyboardEt(View... viewArr) {
        initWalletKeyboardIfNull();
        this.mKeyBoard.f(viewArr);
    }

    public void registerWalletKeyboardEt(View view, int i) {
        initWalletKeyboardIfNull();
        com.xunmeng.pinduoduo.wallet.common.keyboard.a aVar = this.mKeyBoard;
        if (aVar != null) {
            aVar.h(view, i);
        }
    }

    public void setLastFocusEditText(EditText editText) {
        initWalletKeyboardIfNull();
        EditText editText2 = this.lastFocusEditText;
        if (editText2 == editText) {
            Logger.logI(getTag(), "\u0005\u00075D6", "0");
            return;
        }
        if (editText2 != null) {
            if (Build.VERSION.SDK_INT >= 18) {
                Logger.logI(getTag(), "\u0005\u00075D7", "0");
                this.lastFocusEditText.getViewTreeObserver().removeOnWindowFocusChangeListener(this.mOnWindowFocusChangeListener);
            }
        } else if (editText != null) {
            Logger.logI(getTag(), "\u0005\u00075Dq", "0");
            showInputBoard(editText);
        }
        this.lastFocusEditText = editText;
        if (Build.VERSION.SDK_INT >= 18) {
            if (this.mOnWindowFocusChangeListener == null) {
                Logger.logI(getTag(), "\u0005\u00075Dr", "0");
                this.mOnWindowFocusChangeListener = new ViewTreeObserver.OnWindowFocusChangeListener() { // from class: com.xunmeng.pinduoduo.wallet.common.base.WalletBaseFragment.1
                    @Override // android.view.ViewTreeObserver.OnWindowFocusChangeListener
                    public void onWindowFocusChanged(boolean z) {
                        Logger.logI(WalletBaseFragment.this.getTag(), "\u0005\u00075D5\u0005\u0007%s", "0", Boolean.valueOf(z));
                        if (z) {
                            WalletBaseFragment walletBaseFragment = WalletBaseFragment.this;
                            walletBaseFragment.showInputBoard(walletBaseFragment.lastFocusEditText);
                            return;
                        }
                        WalletBaseFragment.this.hideWalletKeyboardFromWindowFocusLost();
                    }
                };
            }
            Logger.logI(getTag(), "\u0005\u00075Ds", "0");
            EditText editText3 = this.lastFocusEditText;
            if (editText3 != null) {
                ViewTreeObserver viewTreeObserver = editText3.getViewTreeObserver();
                viewTreeObserver.removeOnWindowFocusChangeListener(this.mOnWindowFocusChangeListener);
                viewTreeObserver.addOnWindowFocusChangeListener(this.mOnWindowFocusChangeListener);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void showInputBoard(EditText editText) {
        if (getActivity() == null) {
            return;
        }
        if (this.isFragmentHidden) {
            Logger.logI(getTag(), "\u0005\u00075Ed", "0");
        } else if (editText != null && editText.getHeight() > 0 && editText.getWidth() > 0 && !editText.getGlobalVisibleRect(new Rect())) {
            Logger.logI(getTag(), "\u0005\u00075Ex", "0");
        } else {
            com.xunmeng.pinduoduo.wallet.common.keyboard.a aVar = this.mKeyBoard;
            if (aVar != null) {
                aVar.l(editText);
            }
        }
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.PDDFragment
    protected void visibilityChangeOnPause() {
        if (isHidden()) {
            return;
        }
        onBecomeVisible(false, VisibleType.onResumeChange);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.xunmeng.pinduoduo.base.fragment.PDDFragment
    public void visibilityChangeOnResume() {
        if (isHidden()) {
            return;
        }
        onBecomeVisible(true, VisibleType.onResumeChange);
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.PDDFragment
    public void onBecomeVisible(boolean z) {
    }

    public void setPayPasswordStatus(int i) {
        this.mPayPasswordStatus = i;
    }

    protected boolean allowKeyboardFold() {
        return false;
    }

    protected int getPageLayoutResourceId() {
        return 0;
    }

    public int getPayPasswordStatus() {
        return this.mPayPasswordStatus;
    }

    public String getTagName() {
        return this.tagName;
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.PDDFragment
    public boolean hasBecomeVisible() {
        return this.hasBecomeVisible;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void hideWalletKeyboardFromWindowFocusLost() {
        hideWalletKeyboard();
    }

    public boolean isSelfLoading() {
        return this.isLoading;
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.SlidePDDFragment, com.xunmeng.pinduoduo.base.fragment.BaseFragment
    public boolean supportSlideBack() {
        return true;
    }
}
