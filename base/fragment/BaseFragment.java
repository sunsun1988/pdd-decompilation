package com.xunmeng.pinduoduo.base.fragment;

import android.content.Context;
import android.os.Bundle;
import android.os.Looper;
import android.support.v4.app.Fragment;
import android.support.v4.app.FragmentActivity;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import android.widget.FrameLayout;
import com.aimi.android.common.callback.ICommonCallBack;
import com.aimi.android.common.entity.ForwardProps;
import com.aimi.android.common.http.HttpCall;
import com.aimi.android.common.http.downgrade.NetworkDowngradeManager;
import com.aimi.android.common.http.netdetect.BadNetDetectService;
import com.aimi.android.common.interfaces.TagFactory;
import com.aimi.android.common.interfaces.c;
import com.aimi.android.common.interfaces.d;
import com.aimi.android.common.interfaces.e;
import com.aimi.android.common.mvp.MvpBasePresenter;
import com.aimi.android.common.stat.EventStat;
import com.aimi.android.common.stat.EventTrackInfo;
import com.aimi.android.common.stat.EventWrapper;
import com.aimi.android.common.stat.IEvent;
import com.aimi.android.common.stat.ManualPV;
import com.aimi.android.common.stat.Mask;
import com.aimi.android.common.util.ToastUtil;
import com.aimi.android.common.util.j;
import com.google.devtools.build.android.desugar.runtime.ThrowableExtension;
import com.xunmeng.core.ab.AbTest;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.aop_defensor.k;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.aop_defensor.p;
import com.xunmeng.pinduoduo.app_base_activity.service.IPagePreloadService;
import com.xunmeng.pinduoduo.app_base_ui.widget.ErrorState;
import com.xunmeng.pinduoduo.app_base_ui.widget.ErrorStateView;
import com.xunmeng.pinduoduo.app_base_ui.widget.OnRetryListener;
import com.xunmeng.pinduoduo.base.activity.BaseActivity;
import com.xunmeng.pinduoduo.base.activity.b;
import com.xunmeng.pinduoduo.base.track.EpvTracker;
import com.xunmeng.pinduoduo.basekit.message.Message0;
import com.xunmeng.pinduoduo.basekit.message.MessageCenter;
import com.xunmeng.pinduoduo.basekit.message.MessageReceiver;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.basekit.util.StringUtil;
import com.xunmeng.pinduoduo.basekit.util.v;
import com.xunmeng.pinduoduo.common.track.EventTrackSafetyUtils;
import com.xunmeng.pinduoduo.interfaces.h;
import com.xunmeng.pinduoduo.popup.i;
import com.xunmeng.pinduoduo.popup.interfaces.IPopupManager;
import com.xunmeng.pinduoduo.popup.network.WhereCondition;
import com.xunmeng.pinduoduo.threadpool.MainIdleTask;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;
import com.xunmeng.pinduoduo.util.ImString;
import com.xunmeng.router.Router;
import java.io.Serializable;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Random;
import java.util.UUID;
import org.json.JSONException;
import org.json.JSONObject;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public abstract class BaseFragment<T extends MvpBasePresenter> extends Fragment implements TagFactory, c, e, com.aimi.android.common.mvp.a, OnRetryListener {
    @Deprecated
    public static final String EXTRA_ACTION = "EXTRA_ACTION";
    @Deprecated
    public static final String EXTRA_KEY_PROPS = "props";
    @Deprecated
    public static final String EXTRA_KEY_PUSH_URL = "url";
    @Deprecated
    public static final String EXTRA_KEY_REFERER = "referer_";
    @Deprecated
    public static final String EXTRA_KEY_SCENE = "scene";
    @Deprecated
    public static final String EXTRA_REUSE_PAGE_CONTEXT = "reuse_page_context";
    protected EpvTracker epvTracker;
    private String forwardProp;
    protected int index;
    private Boolean isManulPv;
    private boolean isReusePageContext;
    private String listId;
    private ErrorStateView mErrorStateView;
    private Map<Field, EventTrackInfo> mEventTrackInfoCacheMap;
    private ForwardProps mProp;
    private ICommonCallBack mSwipeBackInterceptor;
    protected c pageContextDelegate;
    protected String pageId;
    protected String pageTitle;
    protected IPopupManager popupManager;
    private T presenter;
    protected View rootView;
    protected String typeName;
    protected final List<String> eventList = new ArrayList();
    public List<Object> requestTags = new ArrayList();
    protected Map<String, String> pageContext = new HashMap();
    protected Map<String, String> referPageContext = new HashMap();
    protected final b pageSourceProxy = b.a.c();
    protected int pvCount = 0;
    private int bindFloat = -1;
    protected int exposureTimes = 0;
    private ArrayList<h> fragmentLifecycles = new ArrayList<>(0);
    private BadNetDetectService.a cb = new BadNetDetectService.a() { // from class: com.xunmeng.pinduoduo.base.fragment.BaseFragment.1
        @Override // com.aimi.android.common.http.netdetect.BadNetDetectService.a
        public void a(final BadNetDetectService.NetInterceptDetectResultEnum netInterceptDetectResultEnum) {
            ThreadPool.getInstance().getMainHandler(ThreadBiz.PddUI).post("BaseFragment#detectEndWithResult", new Runnable() { // from class: com.xunmeng.pinduoduo.base.fragment.BaseFragment.1.1
                @Override // java.lang.Runnable
                public void run() {
                    if (!BaseFragment.this.isAdded()) {
                        Logger.logE(com.pushsdk.a.d, "\u0005\u00072HL", "0");
                    } else if (netInterceptDetectResultEnum == BadNetDetectService.NetInterceptDetectResultEnum.EnumResultNetIntercept) {
                        if (BaseFragment.this.mErrorStateView != null) {
                            BaseFragment.this.mErrorStateView.updateState(ErrorState.BLOCK);
                            if (BaseFragment.this.isStillBlock) {
                                ToastUtil.showCustomToast(ImString.get(R.string.app_base_activity_network_still_block));
                                return;
                            }
                            return;
                        }
                        ToastUtil.showCustomToast(ImString.get(R.string.app_base_activity_network_block_toast));
                    } else {
                        BaseFragment.this.isStillBlock = false;
                    }
                }
            });
        }
    };
    protected MessageReceiver receiver = new MessageReceiver() { // from class: com.xunmeng.pinduoduo.base.fragment.BaseFragment.2
        @Override // com.xunmeng.pinduoduo.basekit.message.MessageReceiver
        public void onReceive(Message0 message0) {
            if (message0 == null) {
                return;
            }
            BaseFragment.this.onReceive(message0);
        }
    };
    private boolean isStillBlock = false;

    /* JADX INFO: Access modifiers changed from: protected */
    public boolean hasPageContext() {
        return true ^ isNestedFragment(true);
    }

    public abstract void onReceive(Message0 message0);

    @Deprecated
    protected void showErrorStateView() {
        showErrorStateView(-1);
    }

    public void statPV() {
        statPV(null);
    }

    public boolean supportPopup() {
        if (isNestedFragment(false)) {
            return false;
        }
        return i.a().b((String) l.h(getPageContext(), "page_sn"), this);
    }

    public boolean supportSlideBack() {
        if (isNestedFragment(false)) {
            return false;
        }
        String str = (String) l.h(this.pageContext, "page_sn");
        String y = com.xunmeng.pinduoduo.apollo.a.l().y("swipe.unsupport_swipe_page_sn", com.pushsdk.a.d);
        if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(y)) {
            for (String str2 : l.k(y, ",")) {
                if (TextUtils.equals(str2, str)) {
                    return false;
                }
            }
        }
        return defaultSupportSlideBack();
    }

    private void bindFloatBiz() {
        ForwardProps forwardProps = this.mProp;
        if (forwardProps != null && !TextUtils.isEmpty(forwardProps.getProps())) {
            try {
                String props = this.mProp.getProps();
                this.forwardProp = props;
                if (props == null) {
                    props = com.pushsdk.a.d;
                }
                this.bindFloat = k.a(props).optInt("bind_float", -1);
            } catch (JSONException e) {
                Logger.e("Pdd.BaseFragment", e);
            }
        }
        if (!isHidden() && this.bindFloat >= 0 && !TextUtils.isEmpty(this.forwardProp)) {
            Message0 message0 = new Message0("msg_start_target_fragment");
            message0.put("bind_float_prop", this.forwardProp);
            message0.put("bind_float_frag", this);
            MessageCenter.getInstance().send(message0);
        }
    }

    private boolean isManualPv() {
        boolean z;
        if (this.isManulPv == null) {
            ManualPV manualPV = (ManualPV) getClass().getAnnotation(ManualPV.class);
            if (manualPV != null && manualPV.manual()) {
                z = true;
            } else {
                z = false;
            }
            Boolean valueOf = Boolean.valueOf(z);
            this.isManulPv = valueOf;
            if (p.g(valueOf)) {
                if (manualPV.mask()) {
                    setReusePageContext(true);
                }
            } else {
                this.isManulPv = Boolean.valueOf(isMask());
            }
        }
        return p.g(this.isManulPv);
    }

    public void addLifecycle(h hVar) {
        this.fragmentLifecycles.add(hVar);
    }

    public boolean checkLeavePopup() {
        IPopupManager iPopupManager = this.popupManager;
        if (iPopupManager != null && iPopupManager.checkPopupAndShow(2)) {
            return true;
        }
        return false;
    }

    protected void clearPopups() {
        IPopupManager iPopupManager = this.popupManager;
        if (iPopupManager != null) {
            iPopupManager.clearAllPopup();
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void dismissErrorStateView() {
        ErrorStateView errorStateView = this.mErrorStateView;
        if (errorStateView != null) {
            errorStateView.updateState(ErrorState.NONE);
        }
    }

    public ErrorStateView getErrorStateView() {
        if (this.mErrorStateView == null) {
            this.mErrorStateView = initErrorStateView();
        }
        return this.mErrorStateView;
    }

    @Override // com.aimi.android.common.interfaces.c
    public Map<String, String> getExPassThroughContext() {
        c cVar = this.pageContextDelegate;
        if (cVar != null) {
            return cVar.getExPassThroughContext();
        }
        return getExPassThroughContext(0);
    }

    @Override // com.aimi.android.common.interfaces.c
    public Map<String, String> getExPassThroughContext(int i) {
        c cVar = this.pageContextDelegate;
        if (cVar != null) {
            return cVar.getExPassThroughContext(i);
        }
        FragmentActivity activity = getActivity();
        if (activity instanceof c) {
            return ((c) activity).getExPassThroughContext(this.index);
        }
        return null;
    }

    public String getListId() {
        String str = this.listId;
        if (str == null) {
            return com.pushsdk.a.d;
        }
        return str;
    }

    public Map<String, String> getPageContext() {
        c cVar = this.pageContextDelegate;
        if (cVar != null) {
            return cVar.getPageContext();
        }
        if (isReusePageContext()) {
            return getReferPageContext();
        }
        if (!hasPageContext()) {
            return getContainerPageContext();
        }
        refreshEventTrackInfoToPageContext(this.pageContext);
        if (!this.pageContext.containsKey("page_id")) {
            String str = (String) l.h(this.pageContext, "page_sn");
            String str2 = (String) l.h(this.pageContext, "page_name");
            if (!TextUtils.isEmpty(str)) {
                this.pageId = str + com.aimi.android.common.stat.c.l();
            } else if (!TextUtils.isEmpty(str2)) {
                this.pageId = str2 + com.aimi.android.common.stat.c.l();
            }
            if (!TextUtils.isEmpty(this.pageId)) {
                l.I(this.pageContext, "page_id", this.pageId);
            }
        }
        FragmentActivity activity = getActivity();
        if (!TextUtils.isEmpty(this.pageId) && (activity instanceof BaseActivity)) {
            ((BaseActivity) activity).updatePageStack(1, this.pageId);
        }
        return this.pageContext;
    }

    public String getPageId() {
        String str = this.pageId;
        if (str == null) {
            return com.pushsdk.a.d;
        }
        return str;
    }

    public String getPageTitle() {
        String str = this.pageTitle;
        if (str == null) {
            return "拼多多";
        }
        return str;
    }

    @Override // com.aimi.android.common.interfaces.c
    public Map<String, String> getPassThroughContext() {
        c cVar = this.pageContextDelegate;
        if (cVar != null) {
            return cVar.getPassThroughContext();
        }
        return getPassThroughContext(0);
    }

    @Override // com.aimi.android.common.interfaces.c
    public Map<String, String> getPassThroughContext(int i) {
        c cVar = this.pageContextDelegate;
        if (cVar != null) {
            return cVar.getPassThroughContext(i);
        }
        FragmentActivity activity = getActivity();
        if (activity instanceof c) {
            return ((c) activity).getPassThroughContext(this.index);
        }
        return null;
    }

    public Map<String, String> getReferPageContext() {
        c cVar = this.pageContextDelegate;
        if (cVar != null) {
            return cVar.getReferPageContext();
        }
        FragmentActivity activity = getActivity();
        if (activity instanceof c) {
            this.referPageContext = ((c) activity).getReferPageContext();
        }
        return this.referPageContext;
    }

    public String getTypeName() {
        String str = this.typeName;
        if (str == null) {
            return com.pushsdk.a.d;
        }
        return str;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void handleOnStop() {
        EpvTracker epvTracker = this.epvTracker;
        if (epvTracker != null) {
            epvTracker.d(false);
        }
    }

    protected boolean hasValidPopup(int i) {
        IPopupManager iPopupManager = this.popupManager;
        if (iPopupManager != null) {
            return iPopupManager.hasValidPopup(i);
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public ErrorStateView initErrorStateView() {
        ErrorStateView errorStateView;
        View view = this.rootView;
        if (view != null) {
            errorStateView = (ErrorStateView) view.findViewById(R.id.pdd_res_0x7f09011d);
        } else {
            errorStateView = null;
        }
        if (errorStateView != null) {
            errorStateView.setNetworkOffInfoIconOnClickListener(new View.OnClickListener() { // from class: com.xunmeng.pinduoduo.base.fragment.BaseFragment.5
                @Override // android.view.View.OnClickListener
                public void onClick(View view2) {
                    Router.build("error_info").go(BaseFragment.this.getContext());
                }
            });
            errorStateView.setOnRetryListener(this);
        }
        return errorStateView;
    }

    protected boolean isVisibleErrorStateView() {
        ErrorStateView errorStateView = this.mErrorStateView;
        if (errorStateView != null && errorStateView.getVisibility() == 0) {
            return true;
        }
        return false;
    }

    public boolean onBackPressed() {
        IPopupManager iPopupManager = this.popupManager;
        if (iPopupManager != null && iPopupManager.onBackPress()) {
            return true;
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void refreshEventTrackInfoToPageContext(Map<String, String> map) {
        EventTrackInfo eventTrackInfo;
        try {
            int i = 0;
            if (this.mEventTrackInfoCacheMap == null && Thread.currentThread() != Looper.getMainLooper().getThread()) {
                Field[] declaredFields = getClass().getDeclaredFields();
                int length = declaredFields.length;
                while (i < length) {
                    Field field = declaredFields[i];
                    if (field.isAnnotationPresent(EventTrackInfo.class) && (eventTrackInfo = (EventTrackInfo) field.getAnnotation(EventTrackInfo.class)) != null) {
                        String key = eventTrackInfo.key();
                        String value = eventTrackInfo.value();
                        if (TextUtils.isEmpty(value)) {
                            field.setAccessible(true);
                            value = String.valueOf(field.get(this));
                        }
                        map.put(key, value);
                    }
                    i++;
                }
                return;
            }
            if (this.mEventTrackInfoCacheMap == null) {
                this.mEventTrackInfoCacheMap = new HashMap();
                Field[] declaredFields2 = getClass().getDeclaredFields();
                int length2 = declaredFields2.length;
                while (i < length2) {
                    Field field2 = declaredFields2[i];
                    if (field2.isAnnotationPresent(EventTrackInfo.class)) {
                        this.mEventTrackInfoCacheMap.put(field2, (EventTrackInfo) field2.getAnnotation(EventTrackInfo.class));
                    }
                    i++;
                }
            }
            for (Map.Entry<Field, EventTrackInfo> entry : this.mEventTrackInfoCacheMap.entrySet()) {
                Field key2 = entry.getKey();
                EventTrackInfo value2 = entry.getValue();
                if (value2 != null) {
                    String key3 = value2.key();
                    String value3 = value2.value();
                    if (TextUtils.isEmpty(value3)) {
                        key2.setAccessible(true);
                        value3 = String.valueOf(key2.get(this));
                    }
                    map.put(key3, value3);
                }
            }
        } catch (Throwable th) {
            Logger.logE("Pdd.BaseFragment", "et-e=" + l.r(th), "0");
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void registerEpvTracker() {
        this.epvTracker = new EpvTracker(this);
    }

    public void registerEvent(List<String> list) {
        if (list != null && l.u(list) != 0) {
            synchronized (this.eventList) {
                Iterator V = l.V(list);
                while (V.hasNext()) {
                    String str = (String) V.next();
                    if (!this.eventList.contains(str)) {
                        this.eventList.add(str);
                    }
                }
                MessageCenter.getInstance().register(this.receiver, this.eventList);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void registerEvent(String... strArr) {
        if (strArr != null && strArr.length != 0) {
            synchronized (this.eventList) {
                for (String str : strArr) {
                    if (!this.eventList.contains(str)) {
                        this.eventList.add(str);
                    }
                }
                MessageCenter.getInstance().register(this.receiver, this.eventList);
            }
        }
    }

    public void removeLifecycle(h hVar) {
        this.fragmentLifecycles.remove(hVar);
    }

    public final void requestPopupAndShow(Map<String, Object> map, WhereCondition whereCondition) {
        IPopupManager iPopupManager = this.popupManager;
        if (iPopupManager != null) {
            iPopupManager.requestPopupAndShow(map, whereCondition);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void resetPopupManager() {
        IPopupManager iPopupManager = this.popupManager;
        if (iPopupManager != null) {
            iPopupManager.destroy();
            this.popupManager = null;
            initPopupManager();
        }
    }

    @Override // com.aimi.android.common.interfaces.c
    public void setExPassThroughContext(Map<String, String> map) {
        c cVar = this.pageContextDelegate;
        if (cVar != null) {
            cVar.setExPassThroughContext(map);
            return;
        }
        FragmentActivity activity = getActivity();
        if (activity instanceof c) {
            ((c) activity).setExPassThroughContext(map);
        }
    }

    protected void setGoTopViewPosition() {
        int[] iArr = new int[2];
        FragmentActivity activity = getActivity();
        if (activity instanceof BaseActivity) {
            BaseActivity baseActivity = (BaseActivity) activity;
            if (baseActivity.U != null && baseActivity.U.containsKey("go_top_margin_right") && baseActivity.U.containsKey("go_top_margin_bottom")) {
                iArr[0] = com.xunmeng.pinduoduo.basekit.commonutil.b.a((String) l.h(baseActivity.U, "go_top_margin_right"));
                iArr[1] = com.xunmeng.pinduoduo.basekit.commonutil.b.a((String) l.h(baseActivity.U, "go_top_margin_bottom"));
            } else {
                String y = com.xunmeng.pinduoduo.apollo.a.l().y("ui.go_top_position", "{\"margin_right\":16,\"margin_bottom\":76}");
                Logger.logI("Pdd.BaseFragment", "go_top position is :" + y, "0");
                if (!TextUtils.isEmpty(y) && y != null) {
                    try {
                        JSONObject a2 = k.a(y);
                        iArr[0] = a2.optInt("margin_right");
                        iArr[1] = a2.optInt("margin_bottom");
                        if (baseActivity.U != null) {
                            Map<String, String> map = baseActivity.U;
                            l.I(map, "go_top_margin_right", com.pushsdk.a.d + l.b(iArr, 0));
                            Map<String, String> map2 = baseActivity.U;
                            l.I(map2, "go_top_margin_bottom", com.pushsdk.a.d + l.b(iArr, 1));
                        }
                    } catch (JSONException e) {
                        Logger.logI(com.pushsdk.a.d, "\u0005\u00072HR", "0");
                        ThrowableExtension.printStackTrace(e);
                    }
                }
            }
            initGoTopPosition(baseActivity, iArr);
        }
    }

    @Override // com.aimi.android.common.interfaces.c
    public void setPassThroughContext(Map<String, String> map) {
        c cVar = this.pageContextDelegate;
        if (cVar != null) {
            cVar.setPassThroughContext(map);
            return;
        }
        FragmentActivity activity = getActivity();
        if (activity instanceof c) {
            ((c) activity).setPassThroughContext(map);
        }
    }

    public void setPopupBlock(boolean z) {
        IPopupManager iPopupManager = this.popupManager;
        if (iPopupManager != null) {
            iPopupManager.setBlock(z);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void showErrorStateView(int i) {
        if (this.mErrorStateView == null) {
            this.mErrorStateView = initErrorStateView();
        }
        if (this.mErrorStateView != null) {
            if (NetworkDowngradeManager.e().h()) {
                Logger.logI("Pdd.BaseFragment", "showErrorStateView(), new year down grade, errorCode = " + i, "0");
                this.mErrorStateView.updateState(ErrorState.DOWN_GRADE);
                return;
            } else if (this.mErrorStateView.getState() == ErrorState.BLOCK) {
                this.isStillBlock = true;
            } else if (!j.l(getActivity())) {
                this.mErrorStateView.updateState(ErrorState.NETWORK_OFF);
            } else if (i == 54001) {
                this.mErrorStateView.updateState(ErrorState.RISK);
            } else if (i == 700001) {
                this.mErrorStateView.updateState(ErrorState.FUSING);
            } else if (i == -1) {
                this.mErrorStateView.updateState(ErrorState.NETWORK_OFF);
            } else if (i == 40001) {
                this.mErrorStateView.updateState(ErrorState.INVALID_LOG);
            } else {
                this.mErrorStateView.updateState(ErrorState.FAILED);
            }
        }
        BadNetDetectService.f().g(this.cb);
        BadNetDetectService.f().i();
    }

    public void unRegisterEvent(List<String> list) {
        if (list != null && l.u(list) != 0) {
            synchronized (this.eventList) {
                Iterator V = l.V(list);
                while (V.hasNext()) {
                    String str = (String) V.next();
                    if (this.eventList.contains(str)) {
                        MessageCenter.getInstance().unregister(this.receiver, str);
                        this.eventList.remove(str);
                    }
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void unRegisterEvent(String... strArr) {
        if (strArr != null && strArr.length != 0) {
            synchronized (this.eventList) {
                for (String str : strArr) {
                    if (this.eventList.contains(str)) {
                        MessageCenter.getInstance().unregister(this.receiver, str);
                        this.eventList.remove(str);
                    }
                }
            }
        }
    }

    public void updateEpvActionOnHiddenChanged(boolean z) {
        EpvTracker epvTracker = this.epvTracker;
        if (epvTracker != null) {
            epvTracker.j(z);
        }
    }

    public void updateEpvActionOnStart() {
        EpvTracker epvTracker = this.epvTracker;
        if (epvTracker != null) {
            epvTracker.h();
        }
    }

    public void updateEpvActionOnStop() {
        EpvTracker epvTracker = this.epvTracker;
        if (epvTracker != null) {
            epvTracker.i();
        }
    }

    private void cancelFloatBiz() {
        if (!isHidden() && this.bindFloat >= 0 && !TextUtils.isEmpty(this.forwardProp)) {
            Message0 message0 = new Message0("msg_stop_target_fragment");
            message0.put("bind_float_prop", this.forwardProp);
            message0.put("bind_float_frag", this);
            MessageCenter.getInstance().send(message0);
            this.bindFloat = -1;
            this.forwardProp = null;
        }
    }

    private boolean isMask() {
        boolean z;
        Mask mask = (Mask) getClass().getAnnotation(Mask.class);
        if (mask != null && mask.mask()) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            setReusePageContext(true);
        }
        return z;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void checkLoadPopups() {
        IPopupManager iPopupManager;
        if (!isHidden() && (iPopupManager = this.popupManager) != null) {
            iPopupManager.autoRequestPopupAndShow(null);
        }
    }

    protected void checkPreRender() {
        ThreadPool.getInstance().addMainIdleHandler(new MainIdleTask(ThreadBiz.PddUI, "BaseFragment#checkPreRender") { // from class: com.xunmeng.pinduoduo.base.fragment.BaseFragment.4
            @Override // android.os.MessageQueue.IdleHandler
            public boolean queueIdle() {
                com.xunmeng.pinduoduo.prerender.b.f().a(BaseFragment.this);
                if (Router.hasRoute("PAGE_PRELOAD_ROUTER")) {
                    ((IPagePreloadService) Router.build("PAGE_PRELOAD_ROUTER").getGlobalService(IPagePreloadService.class)).onPageIdleToPreload(BaseFragment.this);
                    return false;
                }
                return false;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final void finish() {
        FragmentActivity activity = getActivity();
        if (activity != null) {
            activity.finish();
        }
    }

    public void generateListId() {
        String uuid = UUID.randomUUID().toString();
        if (!TextUtils.isEmpty(uuid)) {
            String replace = uuid.replace("-", com.pushsdk.a.d);
            if (l.m(replace) > 10) {
                replace = com.xunmeng.pinduoduo.aop_defensor.i.b(replace, 0, 10);
            }
            this.listId = replace;
            return;
        }
        this.listId = com.xunmeng.pinduoduo.aop_defensor.h.i(Locale.US, "%010d", Integer.valueOf(new Random().nextInt(Integer.MAX_VALUE)));
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public Map<String, String> getContainerPageContext() {
        BaseFragment<T> b = com.xunmeng.pinduoduo.app_base_activity.a.c.b(this);
        if (b == this) {
            return new HashMap();
        }
        return b.getPageContext();
    }

    public String getDefultOfficialText(int i) {
        if (isAdded()) {
            return ImString.getStringForAop(getResources(), i);
        }
        return com.pushsdk.a.d;
    }

    @Override // com.aimi.android.common.interfaces.c
    public c getEventTrackDelegate() {
        return d.a(this);
    }

    public ForwardProps getForwardProps() {
        Bundle arguments = getArguments();
        if (arguments != null) {
            Serializable serializable = arguments.getSerializable(EXTRA_KEY_PROPS);
            if (serializable instanceof ForwardProps) {
                return (ForwardProps) serializable;
            }
            if (serializable != null) {
                Logger.logE("Pdd.BaseFragment", serializable.toString(), "0");
                return null;
            }
            return null;
        }
        return null;
    }

    public IEvent getPVEvent() {
        Map<String, String> pageContext = getPageContext();
        if (pageContext == null) {
            return null;
        }
        String str = (String) l.h(pageContext, "page_name");
        if (TextUtils.isEmpty((String) l.h(pageContext, "page_sn")) && TextUtils.isEmpty(str)) {
            return null;
        }
        return new EventWrapper(EventStat.Op.PV);
    }

    @Override // com.aimi.android.common.interfaces.e
    public String getPageName() {
        Map<String, String> pageContext = getPageContext();
        if (pageContext != null) {
            String str = (String) l.h(pageContext, "page_name");
            if (!TextUtils.isEmpty(str) && str != null) {
                return str;
            }
            return com.pushsdk.a.d;
        }
        return com.pushsdk.a.d;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void initGoTopPosition(final BaseActivity baseActivity, final int[] iArr) {
        ThreadPool.getInstance().addMainIdleHandler(new MainIdleTask(ThreadBiz.PddUI, "BaseFragment#initGoTopPosition") { // from class: com.xunmeng.pinduoduo.base.fragment.BaseFragment.3
            @Override // android.os.MessageQueue.IdleHandler
            public boolean queueIdle() {
                View findViewById;
                int[] iArr2 = iArr;
                iArr2[1] = iArr2[1] - baseActivity.getBottomBarHeight();
                if (BaseFragment.this.rootView != null && (findViewById = BaseFragment.this.rootView.findViewById(R.id.pdd_res_0x7f090856)) != null && (findViewById.getParent() instanceof FrameLayout)) {
                    FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) findViewById.getLayoutParams();
                    layoutParams.rightMargin = ScreenUtil.dip2px(iArr[0]);
                    layoutParams.bottomMargin = ScreenUtil.dip2px(iArr[1]);
                    findViewById.setLayoutParams(layoutParams);
                }
                return false;
            }
        });
    }

    protected void initPopupManager() {
        if (supportPopup() && this.popupManager == null) {
            IPopupManager iPopupManager = (IPopupManager) Router.build("PopupManager").getModuleService(IPopupManager.class);
            this.popupManager = iPopupManager;
            iPopupManager.init(this);
        }
    }

    public boolean isNestedFragment(boolean z) {
        return com.xunmeng.pinduoduo.app_base_activity.a.c.a(this);
    }

    @Override // android.support.v4.app.Fragment
    public void onActivityCreated(Bundle bundle) {
        super.onActivityCreated(bundle);
        Logger.logI(com.pushsdk.a.d, "\u0005\u00072HO\u0005\u0007%s", "0", toString());
        ForwardProps forwardProps = getForwardProps();
        if (forwardProps != null) {
            updatePageStack(forwardProps);
            this.mProp = forwardProps;
            Logger.logI("Pdd.BaseFragment", getClass().getSimpleName() + " onActivityCreated() props" + forwardProps, "0");
        } else {
            Logger.logI("Pdd.BaseFragment", getClass().getSimpleName() + " onActivityCreated() props null", "0");
        }
        setGoTopViewPosition();
    }

    @Override // android.support.v4.app.Fragment
    public void onAttach(Context context) {
        super.onAttach(context);
        T createPresenter = createPresenter();
        this.presenter = createPresenter;
        if (createPresenter != null) {
            createPresenter.attachView(this);
        }
    }

    @Override // android.support.v4.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Logger.logI(com.pushsdk.a.d, "\u0005\u00072Hh\u0005\u0007%s", "0", this);
        if (bundle != null) {
            String string = bundle.getString("key_fragment_type");
            if (!TextUtils.isEmpty(string)) {
                setTypeName(string);
            }
            Serializable serializable = bundle.getSerializable("key_page_context");
            if (serializable instanceof Map) {
                try {
                    this.pageContext.putAll((Map) serializable);
                } catch (Exception e) {
                    ThrowableExtension.printStackTrace(e);
                }
            }
            int i = bundle.getInt("key_pv_count");
            if (i > 0) {
                this.pvCount = i;
            }
        }
        if (hasPageContext()) {
            registerEpvTracker();
        }
        initPopupManager();
        Iterator W = l.W(this.fragmentLifecycles);
        while (W.hasNext()) {
            ((h) W.next()).b(bundle);
        }
        com.xunmeng.pinduoduo.router.preload.d.d(this);
    }

    @Override // android.support.v4.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        Logger.logI(com.pushsdk.a.d, "\u0005\u00072J2\u0005\u0007%s", "0", toString());
        unRegisterReceiver();
        BadNetDetectService.f().h(this.cb);
        HttpCall.cancel(this.requestTags);
        com.xunmeng.pinduoduo.router.preload.d.c(getArguments());
        Iterator W = l.W(this.fragmentLifecycles);
        while (W.hasNext()) {
            ((h) W.next()).e();
        }
    }

    @Override // android.support.v4.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        Iterator W = l.W(this.fragmentLifecycles);
        while (W.hasNext()) {
            ((h) W.next()).d();
        }
    }

    @Override // android.support.v4.app.Fragment
    public void onDetach() {
        super.onDetach();
        T t = this.presenter;
        if (t != null) {
            t.detachView(getRetainInstance());
        }
    }

    @Override // android.support.v4.app.Fragment
    public void onHiddenChanged(boolean z) {
        EpvTracker epvTracker;
        super.onHiddenChanged(z);
        if (!z && isResumed()) {
            this.exposureTimes++;
        }
        updateEpvActionOnHiddenChanged(z);
        if (!z && !isManualPv()) {
            statPV();
            EpvTracker epvTracker2 = this.epvTracker;
            if (epvTracker2 != null) {
                epvTracker2.g();
            }
        } else if (z && !isManualPv() && (epvTracker = this.epvTracker) != null) {
            epvTracker.d(false);
        }
        IPopupManager iPopupManager = this.popupManager;
        if (iPopupManager != null) {
            iPopupManager.notifyFragmentHideChange(z);
        }
        checkPreRender();
    }

    @Override // android.support.v4.app.Fragment
    public void onPause() {
        super.onPause();
        Logger.logI(com.pushsdk.a.d, "\u0005\u00072IZ\u0005\u0007%s", "0", toString());
    }

    @Override // android.support.v4.app.Fragment
    public void onResume() {
        super.onResume();
        Logger.logI(com.pushsdk.a.d, "\u0005\u00072Is\u0005\u0007%s", "0", toString());
        if (!isHidden()) {
            this.exposureTimes++;
        }
        checkLoadPopups();
        checkPreRender();
        handleOnResume();
    }

    @Override // android.support.v4.app.Fragment
    public void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        Logger.logI(com.pushsdk.a.d, "\u0005\u00072It\u0005\u0007%s", "0", toString());
        String typeName = getTypeName();
        if (bundle != null && AbTest.instance().isFlowControl("ab_base_save_page_context_into_os_4590", false)) {
            if (!TextUtils.isEmpty(typeName)) {
                bundle.putString("key_fragment_type", typeName);
            }
            bundle.putSerializable("key_page_context", (Serializable) this.pageContext);
            bundle.putInt("key_pv_count", this.pvCount);
        }
    }

    @Override // android.support.v4.app.Fragment
    public void onStart() {
        super.onStart();
        Logger.logI(com.pushsdk.a.d, "\u0005\u00072Iq\u0005\u0007%s", "0", toString());
        updateEpvActionOnStart();
        if (!isHidden() && !isManualPv()) {
            statPV();
            EpvTracker epvTracker = this.epvTracker;
            if (epvTracker != null) {
                epvTracker.g();
            }
        }
        bindFloatBiz();
    }

    @Override // android.support.v4.app.Fragment
    public void onStop() {
        super.onStop();
        Logger.logI("Pdd.BaseFragment", "onStop %s", "0", toString());
        updateEpvActionOnStop();
        if (!isHidden() && !isManualPv() && this.epvTracker != null) {
            handleOnStop();
        }
        cancelFloatBiz();
    }

    @Override // android.support.v4.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        Iterator W = l.W(this.fragmentLifecycles);
        while (W.hasNext()) {
            ((h) W.next()).c(view, bundle);
        }
    }

    @Override // com.aimi.android.common.interfaces.TagFactory
    public Object requestTag() {
        String str = StringUtil.get32UUID();
        this.requestTags.add(str);
        return str;
    }

    public void setNavigationBarColor(int i) {
        FragmentActivity activity = getActivity();
        if (activity instanceof BaseActivity) {
            ((BaseActivity) activity).setNavigationBarColor(i);
        }
    }

    public void setTouchEventListener(a aVar) {
        FragmentActivity activity = getActivity();
        if (activity != null && (activity instanceof BaseActivity)) {
            ((BaseActivity) activity).setTouchEventListener(aVar);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void showNetworkErrorToast() {
        if (NetworkDowngradeManager.e().h()) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00072Jt", "0");
        } else {
            ToastUtil.showSafeToast(getActivity(), ImString.getString((int) R.string.app_base_activity_net_has_problem_check_net));
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void showServerErrorToast() {
        if (NetworkDowngradeManager.e().h()) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00072Ju", "0");
        } else if (com.xunmeng.pinduoduo.util.a.d(getActivity())) {
            Logger.logW(com.pushsdk.a.d, "\u0005\u00072Jv", "0");
        } else {
            ToastUtil.showSafeToast(getActivity(), ImString.getString((int) R.string.app_base_activity_server_has_problem_try_again_later));
        }
    }

    public void statPV(Map<String, String> map) {
        if (!isAdded() || !hasPageContext()) {
            return;
        }
        FragmentActivity activity = getActivity();
        IEvent pVEvent = getPVEvent();
        if (pVEvent == null) {
            return;
        }
        if (map == null) {
            map = new HashMap<>(32);
        }
        Map<String, String> map2 = null;
        if (activity instanceof b) {
            map2 = ((b) activity).getPageSource(false, getIndex());
        }
        if (map2 != null && !map2.isEmpty()) {
            map.putAll(map2);
        }
        Map<String, String> extraAttributesForPageView = extraAttributesForPageView();
        if (extraAttributesForPageView != null && !extraAttributesForPageView.isEmpty()) {
            map.putAll(extraAttributesForPageView);
        }
        if (this.pvCount > 0) {
            EpvTracker epvTracker = this.epvTracker;
            if (epvTracker != null) {
                epvTracker.e();
            }
        } else {
            EventTrackSafetyUtils.trackEvent(getContext(), pVEvent, map);
        }
        this.pvCount++;
    }

    public void toggleSoftInput(View view) {
        InputMethodManager inputMethodManager = (InputMethodManager) l.P(view.getContext(), "input_method");
        inputMethodManager.showSoftInput(view, 2);
        inputMethodManager.toggleSoftInput(2, 1);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void unRegisterReceiver() {
        MessageCenter.getInstance().unregister(this.receiver);
    }

    protected void updatePageStack(ForwardProps forwardProps) {
        String type = forwardProps.getType();
        FragmentActivity activity = getActivity();
        if (activity instanceof BaseActivity) {
            BaseActivity baseActivity = (BaseActivity) activity;
            if (this == baseActivity.currentFragment()) {
                baseActivity.updatePageStack(0, type);
                String h = com.xunmeng.pinduoduo.api_router.a.a.h(forwardProps);
                if (!TextUtils.isEmpty(h) && !l.R("web", type)) {
                    baseActivity.updatePageStack(4, h);
                }
                baseActivity.updatePageStack(6, (String) l.h(this.pageContext, "page_sn"));
            }
        }
    }

    public void hideSoftInputFromWindow(Context context, View view) {
        v.a(context, view);
    }

    public boolean onKeyDown(int i, KeyEvent keyEvent) {
        return false;
    }

    public void showSoftInputFromWindow(Context context, View view) {
        v.b(context, view);
    }

    public T createPresenter() {
        return null;
    }

    public boolean defaultSupportSlideBack() {
        return true;
    }

    protected Map<String, String> extraAttributesForPageView() {
        return null;
    }

    public Map<String, String> getEpvBackExtra() {
        return null;
    }

    public Map<String, String> getEpvLeaveExtra() {
        return null;
    }

    public EpvTracker getEpvTracker() {
        return this.epvTracker;
    }

    public List<String> getEventList() {
        return this.eventList;
    }

    public int getExposureTimes() {
        return this.exposureTimes;
    }

    public int getIndex() {
        return this.index;
    }

    public MessageReceiver getReceiver() {
        return this.receiver;
    }

    public ICommonCallBack getSwipeBackInterceptor() {
        return this.mSwipeBackInterceptor;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void handleOnResume() {
    }

    public boolean isReusePageContext() {
        return this.isReusePageContext;
    }

    public void onFinished() {
    }

    public void onRetry() {
    }

    public void onSwipeToFinish() {
    }

    public boolean onInterceptSlide(int i) {
        return false;
    }

    public void onSlide(int i) {
    }

    public void setIndex(int i) {
        this.index = i;
    }

    public void setPageContextDelegate(c cVar) {
        this.pageContextDelegate = cVar;
    }

    public void setReusePageContext(boolean z) {
        this.isReusePageContext = z;
    }

    public void setSwipeBackInterceptor(ICommonCallBack iCommonCallBack) {
        this.mSwipeBackInterceptor = iCommonCallBack;
    }

    public void setTypeName(String str) {
        this.typeName = str;
    }
}
