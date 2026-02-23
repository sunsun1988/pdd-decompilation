package com.xunmeng.pinduoduo.search.holder.header;

import android.content.Context;
import android.graphics.Rect;
import android.os.Build;
import android.support.v4.app.Fragment;
import android.support.v7.widget.GridLayoutManager;
import android.support.v7.widget.LinearLayoutManager;
import android.support.v7.widget.RecyclerView;
import android.text.Editable;
import android.text.SpannableString;
import android.text.SpannedString;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.text.style.AbsoluteSizeSpan;
import android.view.GestureDetector;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.view.WindowManager;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import com.aimi.android.common.cmt.CMTCallback;
import com.aimi.android.common.stat.util.NewEventTrackerUtils;
import com.aimi.android.common.util.ToastUtil;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.pinduoduo.adapter_sdk.message.BotMessageConstants;
import com.xunmeng.pinduoduo.base.fragment.PDDFragment;
import com.xunmeng.pinduoduo.basekit.http.entity.HttpError;
import com.xunmeng.pinduoduo.basekit.message.Message0;
import com.xunmeng.pinduoduo.basekit.message.MessageCenter;
import com.xunmeng.pinduoduo.basekit.message.MessageReceiver;
import com.xunmeng.pinduoduo.basekit.util.JSONFormatUtils;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.basekit.util.v;
import com.xunmeng.pinduoduo.config.RegexConfig;
import com.xunmeng.pinduoduo.glide.GlideUtils;
import com.xunmeng.pinduoduo.interfaces.IContactsService;
import com.xunmeng.pinduoduo.putils.NewBaseApplication;
import com.xunmeng.pinduoduo.search.recharge.internal.MobileHistoryResponse;
import com.xunmeng.pinduoduo.search.recharge.internal.RechargeInfoResponse;
import com.xunmeng.pinduoduo.search.widgets.PhoneEditView;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;
import com.xunmeng.pinduoduo.ui.widget.KeyboardAwareLinearLayout;
import com.xunmeng.pinduoduo.util.ImString;
import com.xunmeng.pinduoduo.util.aa;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import okhttp3.ah;
import org.json.JSONObject;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class SearchRechargeCallsHolder extends RecyclerView.ViewHolder implements android.arch.lifecycle.f, View.OnClickListener, View.OnTouchListener, IContactsService.a, com.xunmeng.pinduoduo.search.recharge.internal.a, PhoneEditView.a {
    private String chargeCenterUrl;
    private GestureDetector gestureDetector;
    private boolean isListenerAdded;
    private List<MobileHistoryResponse.Record> mAddressRecords;
    private View mClearMobileIconView;
    private View mContactsIconView;
    private Map<String, String> mContactsMap;
    private Context mContext;
    private Map<String, String> mErrorMsgMap;
    private final List<String> mEventList;
    private List<MobileHistoryResponse.Record> mHistoryChargeRecords;
    private final ImageView mImageLeft;
    private boolean mIsAttach;
    private ViewTreeObserver.OnGlobalLayoutListener mLayoutListener;
    private PhoneEditView mMobileEditText;
    private List<String> mMobileList;
    private TextView mMobileSubTextView;
    private String mMobileText;
    private TextView mMobileUnusuallyTextView;
    private boolean mNeedConsume;
    private boolean mOnlyOneRefresh;
    private Map<String, String> mProvinceOperatorMap;
    private MessageReceiver mReceiver;
    private com.xunmeng.pinduoduo.search.recharge.internal.f mRechargeGridAdapter;
    private List<RechargeInfoResponse.RechargeInfo> mRechargeInfoList;
    private com.xunmeng.pinduoduo.search.recharge.internal.c mRechargeView;
    private com.xunmeng.pinduoduo.search.recharge.internal.k mRecordAdapter;
    private List<com.xunmeng.pinduoduo.search.recharge.internal.d> mRecordInfoList;
    private RecyclerView mRecordRecyclerView;
    private final Rect mRect;
    private View mRootView;
    private View mSearchMobileContainer;
    private RechargeInfoResponse.SearchRechargeBanner mSearchRechargeBannerInfo;
    private boolean mShowKeyBoard;
    private View mSubSpace;
    private View mTrafficContainer;
    private com.xunmeng.pinduoduo.search.recharge.internal.n mTrafficInfo;
    private TextView mTrafficRechargeTextView;
    private b mUnableScrollerListener;
    private c mUnableWhenInContainerListener;
    private WeakReference<PDDFragment> mWeakReference;
    private WindowManager mWindowManager;
    private float maskTouchStartX;
    private float maskTouchStartY;

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: Pdd */
    /* loaded from: classes5.dex */
    public class a implements TextWatcher, View.OnFocusChangeListener {
        private EditText b;

        private a(EditText editText) {
            this.b = editText;
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
            String mobileString = SearchRechargeCallsHolder.this.getMobileString();
            if (com.xunmeng.pinduoduo.search.recharge.internal.m.f(mobileString)) {
                int m = com.xunmeng.pinduoduo.aop_defensor.l.m(mobileString);
                if (m >= 11) {
                    SearchRechargeCallsHolder.this.mMobileText = mobileString;
                    v.a(SearchRechargeCallsHolder.this.mContext, this.b);
                    SearchRechargeCallsHolder.this.mobileEditComplete();
                } else if (m > 0) {
                    com.xunmeng.pinduoduo.aop_defensor.l.T(SearchRechargeCallsHolder.this.mClearMobileIconView, 0);
                    com.xunmeng.pinduoduo.aop_defensor.l.T(SearchRechargeCallsHolder.this.mContactsIconView, 8);
                    com.xunmeng.pinduoduo.aop_defensor.l.O(SearchRechargeCallsHolder.this.mMobileSubTextView, com.pushsdk.a.d);
                    com.xunmeng.pinduoduo.aop_defensor.l.O(SearchRechargeCallsHolder.this.mMobileUnusuallyTextView, com.pushsdk.a.d);
                    com.xunmeng.pinduoduo.aop_defensor.l.T(SearchRechargeCallsHolder.this.mSubSpace, 0);
                    SearchRechargeCallsHolder.this.mRechargeInfoList = null;
                    SearchRechargeCallsHolder.this.mSearchRechargeBannerInfo = null;
                    SearchRechargeCallsHolder.this.updateGoodsItem();
                    SearchRechargeCallsHolder.this.updateRecords();
                } else {
                    com.xunmeng.pinduoduo.aop_defensor.l.T(SearchRechargeCallsHolder.this.mClearMobileIconView, 8);
                    com.xunmeng.pinduoduo.aop_defensor.l.T(SearchRechargeCallsHolder.this.mContactsIconView, 0);
                    com.xunmeng.pinduoduo.aop_defensor.l.O(SearchRechargeCallsHolder.this.mMobileSubTextView, com.pushsdk.a.d);
                    com.xunmeng.pinduoduo.aop_defensor.l.O(SearchRechargeCallsHolder.this.mMobileUnusuallyTextView, com.pushsdk.a.d);
                    SearchRechargeCallsHolder.this.setSpaceStatus();
                    SearchRechargeCallsHolder.this.mRechargeInfoList = null;
                    SearchRechargeCallsHolder.this.mSearchRechargeBannerInfo = null;
                    SearchRechargeCallsHolder.this.updateGoodsItem();
                    SearchRechargeCallsHolder.this.updateRecords();
                }
            }
        }

        @Override // android.view.View.OnFocusChangeListener
        public void onFocusChange(View view, boolean z) {
            if (!SearchRechargeCallsHolder.this.isDestroy() && !z) {
                SearchRechargeCallsHolder.this.showRechargeMask(false);
            }
        }

        /* JADX WARN: Code restructure failed: missing block: B:41:0x00aa, code lost:
            if (r10 == 1) goto L36;
         */
        @Override // android.text.TextWatcher
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public void onTextChanged(java.lang.CharSequence r8, int r9, int r10, int r11) {
            /*
                Method dump skipped, instructions count: 262
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: com.xunmeng.pinduoduo.search.holder.header.SearchRechargeCallsHolder.a.onTextChanged(java.lang.CharSequence, int, int, int):void");
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: Pdd */
    /* loaded from: classes5.dex */
    public class b implements RecyclerView.i {
        private float b;
        private float c;

        private b() {
        }

        @Override // android.support.v7.widget.RecyclerView.i
        public boolean onInterceptTouchEvent(RecyclerView recyclerView, MotionEvent motionEvent) {
            int scaledTouchSlop = ViewConfiguration.get(SearchRechargeCallsHolder.this.mContext).getScaledTouchSlop();
            int action = motionEvent.getAction();
            if (action != 0) {
                if (action == 1) {
                    float x = motionEvent.getX();
                    float y = motionEvent.getY();
                    float f = scaledTouchSlop;
                    if (Math.abs(x - this.b) < f && Math.abs(y - this.c) < f) {
                        return false;
                    }
                }
                return true;
            }
            this.b = motionEvent.getX();
            this.c = motionEvent.getY();
            return false;
        }

        @Override // android.support.v7.widget.RecyclerView.i
        public void onRequestDisallowInterceptTouchEvent(boolean z) {
        }

        @Override // android.support.v7.widget.RecyclerView.i
        public void onTouchEvent(RecyclerView recyclerView, MotionEvent motionEvent) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: Pdd */
    /* loaded from: classes5.dex */
    public class c implements RecyclerView.i {
        private float b;
        private float c;

        private c() {
        }

        @Override // android.support.v7.widget.RecyclerView.i
        public boolean onInterceptTouchEvent(RecyclerView recyclerView, MotionEvent motionEvent) {
            if (SearchRechargeCallsHolder.this.isInSearchMobileContainer((int) motionEvent.getRawX(), (int) motionEvent.getRawY())) {
                int scaledTouchSlop = ViewConfiguration.get(SearchRechargeCallsHolder.this.mContext).getScaledTouchSlop();
                int action = motionEvent.getAction();
                if (action != 0) {
                    if (action == 1) {
                        float x = motionEvent.getX();
                        float y = motionEvent.getY();
                        float f = scaledTouchSlop;
                        if (Math.abs(x - this.b) < f && Math.abs(y - this.c) < f) {
                            return false;
                        }
                    }
                    return true;
                }
                this.b = motionEvent.getX();
                this.c = motionEvent.getY();
            }
            return false;
        }

        @Override // android.support.v7.widget.RecyclerView.i
        public void onRequestDisallowInterceptTouchEvent(boolean z) {
        }

        @Override // android.support.v7.widget.RecyclerView.i
        public void onTouchEvent(RecyclerView recyclerView, MotionEvent motionEvent) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean isInSearchMobileContainer(int i, int i2) {
        int[] iArr = new int[2];
        this.mSearchMobileContainer.getLocationOnScreen(iArr);
        int b2 = com.xunmeng.pinduoduo.aop_defensor.l.b(iArr, 0);
        int b3 = com.xunmeng.pinduoduo.aop_defensor.l.b(iArr, 1);
        int measuredWidth = this.mSearchMobileContainer.getMeasuredWidth() + b2;
        int measuredHeight = this.mSearchMobileContainer.getMeasuredHeight() + b3;
        if (i2 < b3 || i2 > measuredHeight || i < b2 || i > measuredWidth) {
            return false;
        }
        return true;
    }

    @Override // com.xunmeng.pinduoduo.search.recharge.internal.a
    public void clearHistoryMobile() {
        this.mRecordInfoList = null;
        updateRecords();
        requestClearHistory();
        showRechargeMask(true);
    }

    @Override // com.xunmeng.pinduoduo.interfaces.IContactsService.a
    public void invoke(int i, JSONObject jSONObject) {
        String str;
        String str2;
        if (i != 0) {
            if (i != 1) {
                if (i == 3) {
                    PLog.logE("SearchRechargeCallsHold", "#invoke(). get contacts error, response = " + jSONObject, "0");
                }
            } else if (jSONObject != null) {
                JSONObject optJSONObject = jSONObject.optJSONObject(this.mMobileText);
                if (optJSONObject != null) {
                    str = optJSONObject.optString("name");
                } else {
                    str = com.pushsdk.a.d;
                }
                if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(this.mMobileText)) {
                    com.xunmeng.pinduoduo.aop_defensor.l.I(this.mContactsMap, this.mMobileText, str);
                }
                List<String> list = this.mMobileList;
                if (list != null) {
                    Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(list);
                    while (V.hasNext()) {
                        String str3 = (String) V.next();
                        if (!com.xunmeng.pinduoduo.aop_defensor.l.R(str3, this.mMobileText)) {
                            JSONObject optJSONObject2 = jSONObject.optJSONObject(str3);
                            if (optJSONObject2 != null) {
                                str2 = optJSONObject2.optString("name");
                            } else {
                                str2 = com.pushsdk.a.d;
                            }
                            if (!TextUtils.isEmpty(str2)) {
                                com.xunmeng.pinduoduo.aop_defensor.l.I(this.mContactsMap, str3, str2);
                            }
                        }
                    }
                    this.mMobileList = null;
                }
            }
        } else if (jSONObject != null) {
            String optString = jSONObject.optString("name");
            String optString2 = jSONObject.optString("mobile");
            this.mMobileText = optString2;
            this.mMobileText = delete86(optString2);
            if (!TextUtils.isEmpty(optString) && !TextUtils.isEmpty(this.mMobileText)) {
                com.xunmeng.pinduoduo.aop_defensor.l.I(this.mContactsMap, this.mMobileText, optString);
            }
            this.mRechargeInfoList = null;
            this.mSearchRechargeBannerInfo = null;
            setMobileString();
            if (!TextUtils.isEmpty(this.mMobileText)) {
                requestMobileCharge(this.mMobileText);
            }
        }
    }

    @Override // com.xunmeng.pinduoduo.search.widgets.PhoneEditView.a
    public void onPaste() {
        this.mNeedConsume = true;
    }

    public void onViewAttachedToWindow() {
        this.mIsAttach = true;
        View view = this.mRootView;
        if (view != null) {
            view.getViewTreeObserver().addOnGlobalLayoutListener(this.mLayoutListener);
        }
        MessageCenter.getInstance().register(this.mReceiver, this.mEventList);
        addItemInContainerTouchListener();
    }

    public void onViewDetachedFromWindow() {
        this.mIsAttach = false;
        if (this.mRootView != null) {
            if (Build.VERSION.SDK_INT > 15) {
                this.mRootView.getViewTreeObserver().removeOnGlobalLayoutListener(this.mLayoutListener);
            } else {
                this.mRootView.getViewTreeObserver().removeGlobalOnLayoutListener(this.mLayoutListener);
            }
        }
        MessageCenter.getInstance().unregister(this.mReceiver, this.mEventList);
        removeItemInContainerTouchListener();
    }

    private void addItemInContainerTouchListener() {
        RecyclerView L = this.mRechargeView.L();
        if (L != null) {
            L.addOnItemTouchListener(this.mUnableWhenInContainerListener);
        }
    }

    private void addItemTouchListener() {
        RecyclerView L = this.mRechargeView.L();
        if (L != null && !this.isListenerAdded) {
            this.isListenerAdded = true;
            L.addOnItemTouchListener(this.mUnableScrollerListener);
        }
    }

    private void bindEditTextListener(EditText editText) {
        a aVar = new a(editText);
        editText.addTextChangedListener(aVar);
        editText.setOnFocusChangeListener(aVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void drawHeight(View view) {
        int i;
        int height = this.mSearchMobileContainer.getHeight() + this.mRecordRecyclerView.getMeasuredHeight();
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (this.mRechargeView.N()) {
            i = ScreenUtil.getStatusBarHeight(this.mContext);
        } else {
            i = 0;
        }
        layoutParams.height = ((((View) view.getParent()).getHeight() - height) - NewBaseApplication.getContext().getResources().getDimensionPixelSize(R.dimen.pdd_res_0x7f080127)) - i;
        view.setLayoutParams(layoutParams);
        com.xunmeng.pinduoduo.aop_defensor.l.T(view, 0);
    }

    private boolean fragmentIsHidden() {
        PDDFragment pDDFragment = this.mWeakReference.get();
        if (pDDFragment != null && pDDFragment.isHidden()) {
            return true;
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String getMobileString() {
        Editable text;
        PhoneEditView phoneEditView = this.mMobileEditText;
        if (phoneEditView == null || (text = phoneEditView.getText()) == null) {
            return com.pushsdk.a.d;
        }
        String obj = text.toString();
        if (TextUtils.isEmpty(obj)) {
            return com.pushsdk.a.d;
        }
        return com.xunmeng.pinduoduo.search.recharge.internal.m.g(obj);
    }

    private void goTop() {
        RecyclerView L = this.mRechargeView.L();
        if (L != null && L.canScrollVertically(-1)) {
            L.scrollToPosition(0);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean isDestroy() {
        if (this.mIsAttach && !com.xunmeng.pinduoduo.search.recharge.internal.m.e(this.mContext)) {
            return false;
        }
        return true;
    }

    private boolean isMobileInRecords(Collection<MobileHistoryResponse.Record> collection, String str) {
        if (collection != null) {
            for (MobileHistoryResponse.Record record : collection) {
                if (record != null && com.xunmeng.pinduoduo.aop_defensor.l.R(str, record.getMobile())) {
                    return true;
                }
            }
            return false;
        }
        return false;
    }

    private ViewTreeObserver.OnGlobalLayoutListener monitorSoftKeyboard(final View view, final KeyboardAwareLinearLayout.OnKeyboardChangedListener onKeyboardChangedListener) {
        if (view == null) {
            return null;
        }
        this.mRootView = view;
        ViewTreeObserver.OnGlobalLayoutListener onGlobalLayoutListener = new ViewTreeObserver.OnGlobalLayoutListener() { // from class: com.xunmeng.pinduoduo.search.holder.header.SearchRechargeCallsHolder.3
            @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
            public void onGlobalLayout() {
                boolean z;
                view.getWindowVisibleDisplayFrame(SearchRechargeCallsHolder.this.mRect);
                if (com.xunmeng.pinduoduo.basekit.util.h.a(SearchRechargeCallsHolder.this.mWindowManager).b() - SearchRechargeCallsHolder.this.mRect.bottom > ScreenUtil.dip2px(100.0f)) {
                    z = true;
                } else {
                    z = false;
                }
                if (SearchRechargeCallsHolder.this.mShowKeyBoard != z) {
                    SearchRechargeCallsHolder.this.mShowKeyBoard = z;
                    KeyboardAwareLinearLayout.OnKeyboardChangedListener onKeyboardChangedListener2 = onKeyboardChangedListener;
                    if (onKeyboardChangedListener2 != null) {
                        onKeyboardChangedListener2.onChanged(z);
                    }
                }
            }
        };
        view.getViewTreeObserver().addOnGlobalLayoutListener(onGlobalLayoutListener);
        return onGlobalLayoutListener;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: onReceive */
    public void bridge$lambda$0$SearchRechargeCallsHolder(Message0 message0) {
        char c2;
        String str = message0.name;
        if (com.xunmeng.pinduoduo.aop_defensor.l.i(str) == 997811965 && com.xunmeng.pinduoduo.aop_defensor.l.R(str, BotMessageConstants.LOGIN_STATUS_CHANGED)) {
            c2 = 0;
        } else {
            c2 = 65535;
        }
        if (c2 == 0) {
            requestMobileHistory();
        }
    }

    private void registerEvent() {
        this.mContactsIconView.setOnTouchListener(new View.OnTouchListener() { // from class: com.xunmeng.pinduoduo.search.holder.header.SearchRechargeCallsHolder.5
            @Override // android.view.View.OnTouchListener
            public boolean onTouch(View view, MotionEvent motionEvent) {
                return SearchRechargeCallsHolder.this.onTouchAction(view, motionEvent);
            }
        });
        this.mClearMobileIconView.setOnTouchListener(new View.OnTouchListener() { // from class: com.xunmeng.pinduoduo.search.holder.header.SearchRechargeCallsHolder.6
            @Override // android.view.View.OnTouchListener
            public boolean onTouch(View view, MotionEvent motionEvent) {
                return SearchRechargeCallsHolder.this.onTouchAction(view, motionEvent);
            }
        });
        addItemInContainerTouchListener();
        PhoneEditView phoneEditView = this.mMobileEditText;
        if (phoneEditView != null) {
            phoneEditView.setOnTouchListener(this);
        }
        this.mTrafficContainer.setOnClickListener(this);
        bindEditTextListener(this.mMobileEditText);
        View M = this.mRechargeView.M();
        if (M != null) {
            M.setOnTouchListener(new View.OnTouchListener() { // from class: com.xunmeng.pinduoduo.search.holder.header.SearchRechargeCallsHolder.7
                @Override // android.view.View.OnTouchListener
                public boolean onTouch(View view, MotionEvent motionEvent) {
                    int scaledTouchSlop = ViewConfiguration.get(SearchRechargeCallsHolder.this.mContext).getScaledTouchSlop();
                    int action = motionEvent.getAction();
                    if (action != 0) {
                        if (action == 1) {
                            float x = motionEvent.getX();
                            float y = motionEvent.getY();
                            float f = scaledTouchSlop;
                            if (Math.abs(x - SearchRechargeCallsHolder.this.maskTouchStartX) < f && Math.abs(y - SearchRechargeCallsHolder.this.maskTouchStartY) < f) {
                                v.a(SearchRechargeCallsHolder.this.mContext, SearchRechargeCallsHolder.this.mMobileEditText);
                            }
                        }
                    } else {
                        SearchRechargeCallsHolder.this.maskTouchStartX = motionEvent.getX();
                        SearchRechargeCallsHolder.this.maskTouchStartY = motionEvent.getY();
                    }
                    return true;
                }
            });
        }
    }

    private void registerLifecycle(WeakReference<PDDFragment> weakReference) {
        PDDFragment pDDFragment;
        if (weakReference != null && (pDDFragment = weakReference.get()) != null) {
            this.mLayoutListener = monitorSoftKeyboard(pDDFragment.requireActivity().getWindow().getDecorView(), new KeyboardAwareLinearLayout.OnKeyboardChangedListener(this) { // from class: com.xunmeng.pinduoduo.search.holder.header.b

                /* renamed from: a  reason: collision with root package name */
                private final SearchRechargeCallsHolder f20298a;

                @Override // com.xunmeng.pinduoduo.ui.widget.KeyboardAwareLinearLayout.OnKeyboardChangedListener
                public void onChanged(boolean z) {
                    this.f20298a.lambda$registerLifecycle$0$SearchRechargeCallsHolder(z);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f20298a = this;
                }
            });
        }
    }

    private void removeItemInContainerTouchListener() {
        RecyclerView L = this.mRechargeView.L();
        if (L != null) {
            L.removeOnItemTouchListener(this.mUnableWhenInContainerListener);
        }
    }

    private void removeItemTouchListener() {
        RecyclerView L = this.mRechargeView.L();
        if (L != null && this.isListenerAdded) {
            this.isListenerAdded = false;
            L.removeOnItemTouchListener(this.mUnableScrollerListener);
        }
    }

    private void requestMobileCharge(String str) {
        com.xunmeng.pinduoduo.aop_defensor.l.T(this.mClearMobileIconView, 8);
        com.xunmeng.pinduoduo.aop_defensor.l.T(this.mContactsIconView, 0);
        if (com.aimi.android.common.auth.b.K()) {
            com.xunmeng.pinduoduo.search.recharge.internal.i.a(new CMTCallback<RechargeInfoResponse>() { // from class: com.xunmeng.pinduoduo.search.holder.header.SearchRechargeCallsHolder.9
                @Override // com.xunmeng.pinduoduo.basekit.http.callback.CommonCallback
                /* renamed from: b */
                public void onResponseSuccess(int i, RechargeInfoResponse rechargeInfoResponse) {
                    if (!SearchRechargeCallsHolder.this.isDestroy() && rechargeInfoResponse != null) {
                        if (!rechargeInfoResponse.isSuccess()) {
                            com.xunmeng.pinduoduo.aop_defensor.l.I(SearchRechargeCallsHolder.this.mErrorMsgMap, SearchRechargeCallsHolder.this.mMobileText, rechargeInfoResponse.getErrorMsg());
                        }
                        SearchRechargeCallsHolder.this.mRechargeInfoList = rechargeInfoResponse.getRechargeInfoList();
                        SearchRechargeCallsHolder.this.mSearchRechargeBannerInfo = rechargeInfoResponse.getRechargeBanner();
                        SearchRechargeCallsHolder.this.chargeCenterUrl = rechargeInfoResponse.getChargeCenterUrl();
                        SearchRechargeCallsHolder.this.updateUI();
                        SearchRechargeCallsHolder.this.updateGoodsItem();
                    }
                }

                @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
                public void onFailure(Exception exc) {
                    PLog.logW("SearchRechargeCallsHold", "#requestMobileCharge() ##onFailure() " + com.xunmeng.pinduoduo.aop_defensor.l.s(exc), "0");
                    SearchRechargeCallsHolder.this.showErrorToast();
                    SearchRechargeCallsHolder.this.updateGoodsItem();
                }

                @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
                public void onResponseError(int i, HttpError httpError) {
                    PLog.logE("SearchRechargeCallsHold", "#requestMobileCharge() ##onResponseError() " + httpError, "0");
                    SearchRechargeCallsHolder.this.showErrorToast();
                    SearchRechargeCallsHolder.this.updateGoodsItem();
                }
            }, str);
            return;
        }
        updateUI();
        updateGoodsItem();
    }

    private void setEditTextHintStyle() {
        SpannableString spannableString = new SpannableString(ImString.getString((int) R.string.app_search_please_input_mobile_number));
        spannableString.setSpan(new AbsoluteSizeSpan(20, true), 0, spannableString.length(), 33);
        PhoneEditView phoneEditView = this.mMobileEditText;
        if (phoneEditView != null) {
            phoneEditView.setHint(new SpannedString(spannableString));
            this.mMobileEditText.setCallback(this);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setMobileString() {
        if (this.mMobileEditText == null) {
            return;
        }
        if (!TextUtils.isEmpty(this.mMobileText)) {
            com.xunmeng.pinduoduo.aop_defensor.l.T(this.mSubSpace, 0);
            this.mMobileEditText.setText(this.mMobileText);
            return;
        }
        this.mMobileEditText.setText(com.pushsdk.a.d);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void showRechargeMask(boolean z) {
        final View M = this.mRechargeView.M();
        if (M != null) {
            if (z) {
                ThreadPool.getInstance().getMainHandler(ThreadBiz.Search).post("SearchRechargeCallsHolder#showRechargeMask", new Runnable() { // from class: com.xunmeng.pinduoduo.search.holder.header.SearchRechargeCallsHolder.4
                    @Override // java.lang.Runnable
                    public void run() {
                        SearchRechargeCallsHolder.this.drawHeight(M);
                    }
                });
            } else {
                com.xunmeng.pinduoduo.aop_defensor.l.T(M, 8);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void updateRecords() {
        List<com.xunmeng.pinduoduo.search.recharge.internal.d> list = this.mRecordInfoList;
        if (list != null && com.xunmeng.pinduoduo.aop_defensor.l.u(list) > 0) {
            this.mRecordRecyclerView.setVisibility(0);
            this.mRecordAdapter.a(this.mRecordInfoList, this.mContactsMap);
            return;
        }
        this.mRecordRecyclerView.setVisibility(8);
    }

    public void bindData() {
        if (this.mOnlyOneRefresh) {
            updateTrafficRecharge();
            updateUI();
            updateRecords();
            updateGoodsItem();
            requestMobileHistory();
            this.mOnlyOneRefresh = false;
        }
    }

    @Override // com.xunmeng.pinduoduo.search.recharge.internal.a
    public void selectHistoryMobile(com.xunmeng.pinduoduo.search.recharge.internal.d dVar) {
        if (dVar != null) {
            String a2 = dVar.a();
            this.mMobileText = a2;
            if (!TextUtils.isEmpty(a2)) {
                this.mRechargeInfoList = null;
                this.mSearchRechargeBannerInfo = null;
                setMobileString();
                updateUI();
                requestMobileCharge(this.mMobileText);
            }
        }
    }

    private SearchRechargeCallsHolder(View view, WeakReference<PDDFragment> weakReference, Context context, com.xunmeng.pinduoduo.search.recharge.internal.c cVar) {
        super(view);
        this.mIsAttach = false;
        this.mOnlyOneRefresh = true;
        this.mContactsMap = new HashMap();
        this.mProvinceOperatorMap = new HashMap();
        this.mErrorMsgMap = new HashMap();
        ArrayList arrayList = new ArrayList();
        this.mEventList = arrayList;
        this.mReceiver = new MessageReceiver(this) { // from class: com.xunmeng.pinduoduo.search.holder.header.a

            /* renamed from: a  reason: collision with root package name */
            private final SearchRechargeCallsHolder f20294a;

            @Override // com.xunmeng.pinduoduo.basekit.message.MessageReceiver
            public void onReceive(Message0 message0) {
                this.f20294a.bridge$lambda$0$SearchRechargeCallsHolder(message0);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f20294a = this;
            }
        };
        this.isListenerAdded = false;
        this.mUnableScrollerListener = new b();
        this.mUnableWhenInContainerListener = new c();
        this.gestureDetector = new GestureDetector(new GestureDetector.SimpleOnGestureListener() { // from class: com.xunmeng.pinduoduo.search.holder.header.SearchRechargeCallsHolder.2
            @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
            public boolean onSingleTapConfirmed(MotionEvent motionEvent) {
                return true;
            }
        });
        this.mRect = new Rect();
        this.mShowKeyBoard = false;
        this.mWindowManager = (WindowManager) com.xunmeng.pinduoduo.aop_defensor.l.P(context, "window");
        this.mRechargeView = cVar;
        this.mWeakReference = weakReference;
        this.mContext = context;
        this.mSearchMobileContainer = view.findViewById(R.id.pdd_res_0x7f090dbd);
        this.mMobileEditText = (PhoneEditView) view.findViewById(R.id.pdd_res_0x7f090612);
        this.mMobileSubTextView = (TextView) view.findViewById(R.id.pdd_res_0x7f0916e7);
        this.mMobileUnusuallyTextView = (TextView) view.findViewById(R.id.pdd_res_0x7f091c32);
        this.mSubSpace = view.findViewById(R.id.pdd_res_0x7f0914a8);
        this.mClearMobileIconView = view.findViewById(R.id.pdd_res_0x7f0909a0);
        this.mContactsIconView = view.findViewById(R.id.pdd_res_0x7f0909a1);
        this.mTrafficContainer = view.findViewById(R.id.pdd_res_0x7f090dbe);
        this.mTrafficRechargeTextView = (TextView) view.findViewById(R.id.pdd_res_0x7f091c0f);
        this.mImageLeft = (ImageView) view.findViewById(R.id.pdd_res_0x7f090adf);
        RecyclerView recyclerView = (RecyclerView) view.findViewById(R.id.pdd_res_0x7f091447);
        this.mRecordRecyclerView = (RecyclerView) view.findViewById(R.id.pdd_res_0x7f091448);
        PhoneEditView phoneEditView = this.mMobileEditText;
        if (phoneEditView != null) {
            phoneEditView.setImeOptions(6);
        }
        com.xunmeng.pinduoduo.search.recharge.internal.f fVar = new com.xunmeng.pinduoduo.search.recharge.internal.f(this.mContext);
        this.mRechargeGridAdapter = fVar;
        if (recyclerView != null) {
            recyclerView.setAdapter(fVar);
            recyclerView.setLayoutManager(new GridLayoutManager(view.getContext(), 3));
            recyclerView.addItemDecoration(new RecyclerView.ItemDecoration() { // from class: com.xunmeng.pinduoduo.search.holder.header.SearchRechargeCallsHolder.1
                @Override // android.support.v7.widget.RecyclerView.ItemDecoration
                public void getItemOffsets(Rect rect, int i, RecyclerView recyclerView2) {
                    rect.set(0, 0, ScreenUtil.dip2px(12.0f), ScreenUtil.dip2px(10.0f));
                }
            });
        }
        this.mRecordAdapter = new com.xunmeng.pinduoduo.search.recharge.internal.k(this);
        this.mRecordRecyclerView.setLayoutManager(new LinearLayoutManager(view.getContext()));
        this.mRecordRecyclerView.setAdapter(this.mRecordAdapter);
        registerEvent();
        registerLifecycle(weakReference);
        arrayList.add(BotMessageConstants.LOGIN_STATUS_CHANGED);
        MessageCenter.getInstance().register(this.mReceiver, arrayList);
        setEditTextHintStyle();
    }

    public static SearchRechargeCallsHolder create(LayoutInflater layoutInflater, ViewGroup viewGroup, WeakReference<PDDFragment> weakReference, Context context, com.xunmeng.pinduoduo.search.recharge.internal.c cVar) {
        return new SearchRechargeCallsHolder(layoutInflater.inflate(R.layout.pdd_res_0x7f0c04c7, viewGroup, false), weakReference, context, cVar);
    }

    private String delete86(String str) {
        if (!TextUtils.isEmpty(str)) {
            try {
                String g = com.xunmeng.pinduoduo.search.recharge.internal.m.g(str.replaceAll("^\u202d?\\+86", com.pushsdk.a.d));
                if (!TextUtils.isEmpty(g) && g.startsWith("86")) {
                    return g.substring(2, g.length());
                }
                return g;
            } catch (Exception unused) {
                PLog.logE("SearchRechargeCallsHold", "delete86() content = " + str, "0");
                return str;
            }
        }
        return str;
    }

    private void focusStatusUi() {
        updateUI();
        updateRecords();
        String mobileString = getMobileString();
        if (!TextUtils.isEmpty(mobileString)) {
            com.xunmeng.pinduoduo.aop_defensor.l.T(this.mClearMobileIconView, 0);
            com.xunmeng.pinduoduo.aop_defensor.l.T(this.mContactsIconView, 8);
            if (com.xunmeng.pinduoduo.aop_defensor.l.m(mobileString) != 11) {
                this.mRechargeInfoList = null;
                this.mSearchRechargeBannerInfo = null;
            }
        }
        updateGoodsItem();
    }

    private void initTrafficData() {
        com.xunmeng.pinduoduo.search.recharge.internal.n nVar = (com.xunmeng.pinduoduo.search.recharge.internal.n) JSONFormatUtils.fromJson(com.xunmeng.pinduoduo.apollo.a.l().y("search.recharge_traffic_info_5670", com.pushsdk.a.d), com.xunmeng.pinduoduo.search.recharge.internal.n.class);
        this.mTrafficInfo = nVar;
        if (nVar == null) {
            com.xunmeng.pinduoduo.search.recharge.internal.n nVar2 = new com.xunmeng.pinduoduo.search.recharge.internal.n();
            this.mTrafficInfo = nVar2;
            nVar2.f20397a = ImString.get(R.string.app_search_traffic_recharge);
            this.mTrafficInfo.b = "/deposit.html?source=onesearch&source_type=normal";
            this.mTrafficInfo.c = "https://funimg.pddpic.com/trip/eff56133-fd6d-4440-a3f9-30b6a012cc14.png.slim.png";
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean isMobileNumber(String str) {
        if (!TextUtils.isEmpty(str) && com.xunmeng.pinduoduo.search.recharge.internal.m.f(str) && com.xunmeng.pinduoduo.aop_defensor.l.m(str) >= 11) {
            return true;
        }
        return false;
    }

    private boolean isUsuallyMobile(String str) {
        if (TextUtils.isEmpty(str) && com.xunmeng.pinduoduo.aop_defensor.l.m(str) != 11) {
            return false;
        }
        if (!isMobileInRecords(this.mHistoryChargeRecords, str) && !isMobileInRecords(this.mAddressRecords, str) && com.xunmeng.pinduoduo.aop_defensor.l.h(this.mContactsMap, str) == null) {
            return false;
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void mobileEditComplete() {
        this.mMobileText = getMobileString();
        PhoneEditView phoneEditView = this.mMobileEditText;
        if (phoneEditView != null && phoneEditView.length() >= 11) {
            if (!this.mContactsMap.containsKey(this.mMobileText) && com.xunmeng.pinduoduo.search.s.b.c() != 2) {
                com.xunmeng.pinduoduo.search.s.b.b(this.mWeakReference.get(), Collections.singletonList(this.mMobileText), this);
            }
            requestMobileCharge(this.mMobileText);
            updateUI();
            this.mRecordRecyclerView.setVisibility(8);
            showRechargeMask(false);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean onTouchAction(View view, MotionEvent motionEvent) {
        PLog.logI("SearchRechargeCallsHold", motionEvent.toString(), "0");
        int scaledTouchSlop = ViewConfiguration.get(this.mContext).getScaledTouchSlop();
        int action = motionEvent.getAction();
        if (action != 0) {
            if (action != 1) {
                if (action == 3) {
                    touchActionInvoke(view);
                }
            } else {
                float x = motionEvent.getX();
                float y = motionEvent.getY();
                float f = scaledTouchSlop;
                if (Math.abs(x - this.maskTouchStartX) < f && Math.abs(y - this.maskTouchStartY) < f) {
                    touchActionInvoke(view);
                }
            }
        } else {
            this.maskTouchStartX = motionEvent.getX();
            this.maskTouchStartY = motionEvent.getY();
        }
        return true;
    }

    private void requestClearHistory() {
        if (com.aimi.android.common.auth.b.K()) {
            com.xunmeng.pinduoduo.search.recharge.internal.i.c(new CMTCallback<ah>() { // from class: com.xunmeng.pinduoduo.search.holder.header.SearchRechargeCallsHolder.10
                @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
                public void onFailure(Exception exc) {
                    PLog.logW("SearchRechargeCallsHold", "#requestClearHistory() ##onFailure() " + com.xunmeng.pinduoduo.aop_defensor.l.s(exc), "0");
                }

                @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
                public void onResponseError(int i, HttpError httpError) {
                    PLog.logE("SearchRechargeCallsHold", "#requestClearHistory() ##onResponseError() " + httpError, "0");
                }

                @Override // com.xunmeng.pinduoduo.basekit.http.callback.CommonCallback
                /* renamed from: b */
                public void onResponseSuccess(int i, ah ahVar) {
                }
            });
        }
    }

    private void requestMobileHistory() {
        if (com.aimi.android.common.auth.b.K()) {
            com.xunmeng.pinduoduo.search.recharge.internal.i.b(new CMTCallback<MobileHistoryResponse>() { // from class: com.xunmeng.pinduoduo.search.holder.header.SearchRechargeCallsHolder.8
                @Override // com.xunmeng.pinduoduo.basekit.http.callback.CommonCallback
                /* renamed from: b */
                public void onResponseSuccess(int i, MobileHistoryResponse mobileHistoryResponse) {
                    if (!SearchRechargeCallsHolder.this.isDestroy() && mobileHistoryResponse != null) {
                        SearchRechargeCallsHolder searchRechargeCallsHolder = SearchRechargeCallsHolder.this;
                        searchRechargeCallsHolder.mRecordInfoList = com.xunmeng.pinduoduo.search.recharge.internal.m.c(mobileHistoryResponse, searchRechargeCallsHolder.mProvinceOperatorMap);
                        if (com.xunmeng.pinduoduo.aop_defensor.l.u(SearchRechargeCallsHolder.this.mRecordInfoList) > 0) {
                            SearchRechargeCallsHolder searchRechargeCallsHolder2 = SearchRechargeCallsHolder.this;
                            searchRechargeCallsHolder2.mMobileList = com.xunmeng.pinduoduo.search.recharge.internal.m.d(searchRechargeCallsHolder2.mRecordInfoList);
                            if (com.xunmeng.pinduoduo.search.s.b.c() != 2) {
                                com.xunmeng.pinduoduo.search.s.b.b((Fragment) SearchRechargeCallsHolder.this.mWeakReference.get(), SearchRechargeCallsHolder.this.mMobileList, SearchRechargeCallsHolder.this);
                            }
                        }
                        SearchRechargeCallsHolder.this.mHistoryChargeRecords = mobileHistoryResponse.getRecords();
                        SearchRechargeCallsHolder.this.mAddressRecords = mobileHistoryResponse.getAddressRecords();
                        String defaultAddressMobile = mobileHistoryResponse.getDefaultAddressMobile();
                        String latestChargeMobile = mobileHistoryResponse.getLatestChargeMobile();
                        SearchRechargeCallsHolder searchRechargeCallsHolder3 = SearchRechargeCallsHolder.this;
                        if (!searchRechargeCallsHolder3.isMobileNumber(searchRechargeCallsHolder3.mMobileText)) {
                            if (!TextUtils.isEmpty(latestChargeMobile)) {
                                SearchRechargeCallsHolder.this.mMobileText = latestChargeMobile;
                            } else if (!TextUtils.isEmpty(defaultAddressMobile)) {
                                SearchRechargeCallsHolder.this.mMobileText = defaultAddressMobile;
                            }
                        }
                        if (!TextUtils.isEmpty(SearchRechargeCallsHolder.this.mMobileText)) {
                            SearchRechargeCallsHolder.this.setMobileString();
                        }
                    }
                }

                @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
                public void onFailure(Exception exc) {
                    PLog.logW("SearchRechargeCallsHold", "#requestMobileHistory() ##onFailure() " + com.xunmeng.pinduoduo.aop_defensor.l.s(exc), "0");
                }

                @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
                public void onResponseError(int i, HttpError httpError) {
                    PLog.logE("SearchRechargeCallsHold", "#requestMobileHistory() ##onResponseError() " + httpError, "0");
                }
            });
        }
    }

    private void setErrorTip() {
        String mobileString = getMobileString();
        int m = com.xunmeng.pinduoduo.aop_defensor.l.m(mobileString);
        this.mMobileSubTextView.setVisibility(0);
        if (this.mMobileSubTextView.getText() == null || TextUtils.isEmpty(this.mMobileSubTextView.getText().toString())) {
            this.mMobileSubTextView.setVisibility(8);
        }
        if (TextUtils.isEmpty(mobileString)) {
            com.xunmeng.pinduoduo.aop_defensor.l.O(this.mMobileUnusuallyTextView, com.pushsdk.a.d);
        } else if (m == 11 && !TextUtils.isEmpty((CharSequence) com.xunmeng.pinduoduo.aop_defensor.l.h(this.mErrorMsgMap, mobileString))) {
            com.xunmeng.pinduoduo.aop_defensor.l.O(this.mMobileUnusuallyTextView, (CharSequence) com.xunmeng.pinduoduo.aop_defensor.l.h(this.mErrorMsgMap, mobileString));
        } else if (m > 0 && m < 11) {
            com.xunmeng.pinduoduo.aop_defensor.l.O(this.mMobileUnusuallyTextView, ImString.getString((int) R.string.app_search_mobile_number_no_eleven));
        } else if (mobileString.matches(RegexConfig.getConfig().getMobile_invalid_regex())) {
            com.xunmeng.pinduoduo.aop_defensor.l.O(this.mMobileUnusuallyTextView, ImString.getString((int) R.string.app_search_mobile_number_error));
        } else if (!isUsuallyMobile(mobileString)) {
            com.xunmeng.pinduoduo.aop_defensor.l.O(this.mMobileUnusuallyTextView, ImString.getString((int) R.string.app_search_sub_unusually_mobile));
        } else {
            com.xunmeng.pinduoduo.aop_defensor.l.O(this.mMobileUnusuallyTextView, com.pushsdk.a.d);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setSpaceStatus() {
        if (TextUtils.isEmpty(getMobileString())) {
            com.xunmeng.pinduoduo.aop_defensor.l.T(this.mSubSpace, 8);
        } else {
            com.xunmeng.pinduoduo.aop_defensor.l.T(this.mSubSpace, 0);
        }
    }

    private void setSubString() {
        String mobileString = getMobileString();
        if (!TextUtils.isEmpty(mobileString) && com.xunmeng.pinduoduo.search.recharge.internal.m.f(mobileString)) {
            StringBuilder sb = new StringBuilder();
            String str = (String) com.xunmeng.pinduoduo.aop_defensor.l.h(this.mContactsMap, mobileString);
            String str2 = (String) com.xunmeng.pinduoduo.aop_defensor.l.h(this.mProvinceOperatorMap, mobileString);
            List<RechargeInfoResponse.RechargeInfo> list = this.mRechargeInfoList;
            if (list != null && com.xunmeng.pinduoduo.aop_defensor.l.u(list) > 0) {
                Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(this.mRechargeInfoList);
                while (true) {
                    if (!V.hasNext()) {
                        break;
                    }
                    RechargeInfoResponse.RechargeInfo rechargeInfo = (RechargeInfoResponse.RechargeInfo) V.next();
                    if (rechargeInfo != null) {
                        str2 = rechargeInfo.getCarrier();
                        break;
                    }
                }
            }
            if (!TextUtils.isEmpty(str)) {
                sb.append(str);
                if (!TextUtils.isEmpty(str2)) {
                    sb.append("  ");
                    sb.append(str2);
                }
            } else if (!TextUtils.isEmpty(str2)) {
                sb.append(str2);
            }
            String sb2 = sb.toString();
            if (!TextUtils.isEmpty(sb2)) {
                com.xunmeng.pinduoduo.aop_defensor.l.O(this.mMobileSubTextView, sb2);
                return;
            } else {
                com.xunmeng.pinduoduo.aop_defensor.l.O(this.mMobileSubTextView, com.pushsdk.a.d);
                return;
            }
        }
        com.xunmeng.pinduoduo.aop_defensor.l.O(this.mMobileSubTextView, com.pushsdk.a.d);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void showErrorToast() {
        ToastUtil.showCustomToast(ImString.getString((int) R.string.app_base_net_has_problem_check_net));
    }

    private void touchActionInvoke(View view) {
        if (view.getId() == R.id.pdd_res_0x7f0909a0) {
            this.mMobileText = null;
            this.mRechargeInfoList = null;
            this.mSearchRechargeBannerInfo = null;
            setMobileString();
            updateUI();
            updateGoodsItem();
        } else if (view.getId() == R.id.pdd_res_0x7f0909a1) {
            com.xunmeng.pinduoduo.search.s.b.a(this.mWeakReference.get(), this);
            NewEventTrackerUtils.with(this.itemView.getContext()).pageElSn(383418).click().track();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void updateGoodsItem() {
        String mobileString = getMobileString();
        this.mRechargeGridAdapter.a(this.mRechargeInfoList, this.mSearchRechargeBannerInfo, mobileString, this.mWeakReference.get(), isUsuallyMobile(mobileString));
    }

    private void updateTrafficRecharge() {
        initTrafficData();
        com.xunmeng.pinduoduo.aop_defensor.l.O(this.mTrafficRechargeTextView, this.mTrafficInfo.f20397a);
        GlideUtils.with(this.itemView.getContext()).load(this.mTrafficInfo.c).build().into(this.mImageLeft);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void updateUI() {
        setSubString();
        setErrorTip();
        com.xunmeng.pinduoduo.aop_defensor.l.T(this.mClearMobileIconView, 8);
        com.xunmeng.pinduoduo.aop_defensor.l.T(this.mContactsIconView, 0);
        setSpaceStatus();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void lambda$registerLifecycle$0$SearchRechargeCallsHolder(boolean z) {
        if (!isDestroy() && this.mMobileEditText != null && !fragmentIsHidden()) {
            this.mMobileEditText.setCursorVisible(z);
            String mobileString = getMobileString();
            this.mMobileText = mobileString;
            int m = com.xunmeng.pinduoduo.aop_defensor.l.m(mobileString);
            if (z) {
                if (m < 11) {
                    com.xunmeng.pinduoduo.aop_defensor.l.O(this.mMobileSubTextView, com.pushsdk.a.d);
                    com.xunmeng.pinduoduo.aop_defensor.l.O(this.mMobileUnusuallyTextView, com.pushsdk.a.d);
                }
                if (m > 0) {
                    com.xunmeng.pinduoduo.aop_defensor.l.T(this.mClearMobileIconView, 0);
                    com.xunmeng.pinduoduo.aop_defensor.l.T(this.mContactsIconView, 8);
                }
                focusStatusUi();
                addItemTouchListener();
                return;
            }
            if (m >= 11) {
                mobileEditComplete();
            } else {
                updateUI();
                if (this.mMobileEditText.isFocusable()) {
                    this.mRecordRecyclerView.setVisibility(8);
                }
            }
            showRechargeMask(false);
            removeItemTouchListener();
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        com.xunmeng.pinduoduo.search.recharge.internal.n nVar;
        if (!aa.a() && view.getId() == R.id.pdd_res_0x7f090dbe) {
            String str = this.chargeCenterUrl;
            Map<String, String> track = NewEventTrackerUtils.with(this.itemView.getContext()).pageElSn(383420).click().track();
            if (TextUtils.isEmpty(str) && (nVar = this.mTrafficInfo) != null) {
                str = nVar.b;
            }
            PLog.logI("search_charge_center_url", str, "0");
            com.xunmeng.pinduoduo.search.s.j.b(view.getContext(), str, track);
        }
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        if (motionEvent.getAction() == 3) {
            motionEvent.setAction(1);
        }
        if (motionEvent.getAction() == 1) {
            goTop();
            PhoneEditView phoneEditView = this.mMobileEditText;
            if (phoneEditView != null) {
                phoneEditView.requestFocus();
            }
            this.mRechargeInfoList = null;
            this.mSearchRechargeBannerInfo = null;
            focusStatusUi();
            showRechargeMask(true);
        }
        v.b(this.mContext, this.mMobileEditText);
        return this.gestureDetector.onTouchEvent(motionEvent);
    }
}
