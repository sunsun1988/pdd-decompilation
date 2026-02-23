package com.xunmeng.pinduoduo.popup.template.base;

import android.app.Activity;
import android.os.Build;
import android.os.Looper;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.ViewManager;
import android.view.ViewParent;
import android.widget.FrameLayout;
import com.aimi.android.common.callback.ICommonCallBack;
import com.aimi.android.common.stat.IEvent;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.basekit.util.JSONFormatUtils;
import com.xunmeng.pinduoduo.basekit.util.StringUtil;
import com.xunmeng.pinduoduo.common.track.EventTrackSafetyUtils;
import com.xunmeng.pinduoduo.popup.base.PopupState;
import com.xunmeng.pinduoduo.popup.base.PopupTemplateConfig;
import com.xunmeng.pinduoduo.popup.container.UniPopupContainer;
import com.xunmeng.pinduoduo.popup.container.p;
import com.xunmeng.pinduoduo.popup.entity.PopupEntity;
import com.xunmeng.pinduoduo.popup.highlayer.model.CompleteModel;
import com.xunmeng.pinduoduo.popup.highlayer.model.ForwardModel;
import com.xunmeng.pinduoduo.popup.highlayer.model.ShowModel;
import com.xunmeng.pinduoduo.popup.i.e;
import com.xunmeng.pinduoduo.popup.view.UniPopupRoot;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public abstract class a implements com.xunmeng.pinduoduo.popup.base.c {
    @Deprecated
    public Activity activityContext;
    protected ICommonCallBack completeCallback;
    protected CompleteModel completeModel;
    public Object completeResult;
    protected com.xunmeng.pinduoduo.interfaces.n dataEntity;
    public Activity hostActivity;
    protected com.xunmeng.pinduoduo.popup.base.c parentTemplate;
    public final PopupEntity popupEntity;
    protected UniPopupRoot popupRoot;
    protected com.xunmeng.pinduoduo.popup.i.e popupTemplateHost;
    protected int renderId;
    protected JSONObject statJson;
    protected com.xunmeng.pinduoduo.popup.base.h templateDelegate;
    protected String templateId;
    protected UniPopupContainer uniPopupHostContainer;
    private String b = StringUtil.get32UUID();
    protected boolean popupRootVisibility = false;
    protected boolean businessVisibility = true;
    protected boolean coordinatorVisibility = true;
    protected Map<String, String> statData = new HashMap();
    private PopupState c = PopupState.INIT;
    protected List<l> stateChangeListeners = new ArrayList();
    protected ShowModel showModel = null;
    protected boolean isShowingLoadingUi = false;
    private final com.xunmeng.pinduoduo.popup.base.g d = new com.xunmeng.pinduoduo.popup.base.g();
    protected PopupTemplateConfig config = new PopupTemplateConfig();
    private Map<String, Object> f = new ConcurrentHashMap();
    private final e.b g = new e.b(this) { // from class: com.xunmeng.pinduoduo.popup.template.base.b
        private final a b;

        @Override // com.xunmeng.pinduoduo.popup.i.e.b
        public void a(boolean z) {
            this.b.lambda$new$3$AbstractPopupTemplate(z);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        {
            this.b = this;
        }
    };
    private final com.xunmeng.pinduoduo.popup.container.b e = new p(this);

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public void complete(int i, Object obj) {
        Object[] objArr = {Integer.valueOf(i), obj};
        String str = com.pushsdk.a.d;
        Logger.logI(com.pushsdk.a.d, "\u0005\u00074AQ\u0005\u0007%s\u0005\u0007%s", "0", objArr);
        if (isDismissed()) {
            Logger.logW(com.pushsdk.a.d, "\u0005\u00074AU", "0");
            return;
        }
        ICommonCallBack iCommonCallBack = this.completeCallback;
        if (iCommonCallBack != null) {
            this.completeResult = obj;
            try {
                iCommonCallBack.invoke(i, obj);
            } catch (Exception e) {
                com.xunmeng.pinduoduo.popup.base.f.b("Popup.AbstractPopupTemplate", e, this.popupEntity);
                Logger.e("Popup.AbstractPopupTemplate", "Caught exception when invoke complete callback", e);
            }
            dismiss(-8);
        } else if (i == 0) {
            if (!(obj instanceof JSONObject)) {
                dismiss();
                return;
            }
            CompleteModel completeModel = (CompleteModel) JSONFormatUtils.fromJson((JSONObject) obj, CompleteModel.class);
            if (completeModel == null) {
                dismiss();
                return;
            }
            this.completeModel = completeModel;
            switch (completeModel.type) {
                case 1:
                    dismiss(true);
                    return;
                case 2:
                    dismissWithHost();
                    return;
                case 3:
                    dismissAndForward(completeModel.getForwardModel());
                    return;
                case 4:
                    dismissWithHostAndForward(completeModel.getForwardModel());
                    return;
                case 5:
                    dismiss(5);
                    return;
                case 6:
                    dismiss(6);
                    break;
            }
            dismiss();
        } else {
            if (obj != null) {
                str = obj.toString();
            }
            dismissWithError(i, str);
        }
    }

    public void dismiss() {
        dismiss(false);
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x0030, code lost:
        if (r6 != 6) goto L22;
     */
    @Override // com.xunmeng.pinduoduo.popup.base.c
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void dismiss(int r6) {
        /*
            r5 = this;
            r0 = 1
            java.lang.Object[] r1 = new java.lang.Object[r0]
            java.lang.Integer r2 = java.lang.Integer.valueOf(r6)
            r3 = 0
            r1[r3] = r2
            java.lang.String r2 = ""
            java.lang.String r3 = "\u0005\u00074xW\u0005\u0007%s"
            java.lang.String r4 = "0"
            com.xunmeng.core.log.Logger.logI(r2, r3, r4, r1)
            boolean r1 = r5.isDismissed()
            if (r1 == 0) goto L1f
            java.lang.String r6 = "\u0005\u00074xZ"
            com.xunmeng.core.log.Logger.logE(r2, r6, r4)
            return
        L1f:
            boolean r1 = com.xunmeng.pinduoduo.popup.highlayer.model.CompleteModel.isBusinessDismiss(r6)
            if (r1 == 0) goto L47
            if (r6 == 0) goto L3e
            if (r6 == r0) goto L33
            r0 = 2
            if (r6 == r0) goto L3e
            r0 = 5
            if (r6 == r0) goto L3e
            r0 = 6
            if (r6 == r0) goto L3e
            goto L47
        L33:
            boolean r0 = r5.isImpring()
            if (r0 == 0) goto L47
            r0 = 0
            r5.onClickConfirm(r0)
            goto L47
        L3e:
            boolean r0 = r5.isImpring()
            if (r0 == 0) goto L47
            r5.onClickDismiss(r6)
        L47:
            boolean r0 = r5.isImpring()
            r5.realDismiss(r6)
            r5.onDismiss(r0, r6)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xunmeng.pinduoduo.popup.template.base.a.dismiss(int):void");
    }

    public void dismiss(boolean z) {
        Logger.logI(com.pushsdk.a.d, "\u0005\u00074xV\u0005\u0007%s", "0", Boolean.valueOf(z));
        dismiss(z ? 1 : 0);
    }

    public void dismissAndForward(ForwardModel forwardModel) {
        Logger.logI(com.pushsdk.a.d, "\u0005\u00074y2\u0005\u0007%s", "0", forwardModel);
        if (isDismissed()) {
            Logger.logE(com.pushsdk.a.d, "\u0005\u00074y0", "0");
            return;
        }
        forward(forwardModel);
        dismiss(3);
    }

    @Override // com.xunmeng.pinduoduo.popup.base.c
    public void dismissWithError(int i, String str) {
        Logger.logI(com.pushsdk.a.d, "\u0005\u00074zs\u0005\u0007%s", "0", Integer.valueOf(i));
        if (isDismissed()) {
            Logger.logE(com.pushsdk.a.d, "\u0005\u00074zt", "0");
        } else if (isImpring()) {
            dismiss();
        } else {
            onLoadError(i, str);
            if (i == 630602) {
                dismiss(-1);
            } else {
                dismiss(-2);
            }
            if (getPopupEntity().getOccasion() == 2) {
                realDismissHost();
            }
        }
    }

    public void dismissWithHostAndForward(ForwardModel forwardModel) {
        Logger.logI(com.pushsdk.a.d, "\u0005\u00074yN\u0005\u0007%s", "0", forwardModel);
        if (isDismissed()) {
            Logger.logE(com.pushsdk.a.d, "\u0005\u00074yM", "0");
            return;
        }
        forward(forwardModel);
        dismiss(4);
        realDismissHost();
    }

    public abstract Class<? extends com.xunmeng.pinduoduo.interfaces.n> getSupportDataEntityClazz();

    @Override // com.xunmeng.pinduoduo.popup.base.c
    public void load() {
        Logger.logI("Popup.AbstractPopupTemplate", "[%s] load", "0", this.popupEntity.getPopupName());
        if (com.xunmeng.pinduoduo.popup.j.o().d(this)) {
            int delayLoadingUiTime = this.config.getDelayLoadingUiTime();
            Logger.logV(com.pushsdk.a.d, "\u0005\u00074xi\u0005\u0007%s", "0", Integer.valueOf(delayLoadingUiTime));
            com.xunmeng.pinduoduo.operation.a.b.a().postAtTime("AbstractPopupTemplate#showLoading", new Runnable(this) { // from class: com.xunmeng.pinduoduo.popup.template.base.c

                /* renamed from: a  reason: collision with root package name */
                private final a f19478a;

                @Override // java.lang.Runnable
                public void run() {
                    this.f19478a.lambda$load$0$AbstractPopupTemplate();
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f19478a = this;
                }
            }, this, SystemClock.uptimeMillis() + delayLoadingUiTime);
            com.xunmeng.pinduoduo.operation.a.b.a().postDelayed("AbstractPopupTemplate#loadiingTimeout", new Runnable(this) { // from class: com.xunmeng.pinduoduo.popup.template.base.d

                /* renamed from: a  reason: collision with root package name */
                private final a f19479a;

                @Override // java.lang.Runnable
                public void run() {
                    this.f19479a.lambda$load$1$AbstractPopupTemplate();
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f19479a = this;
                }
            }, this, this.config.loadingTimeout);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void onClickConfirm(ForwardModel forwardModel) {
        Logger.logI(com.pushsdk.a.d, "\u0005\u00074zx\u0005\u0007%s", "0", forwardModel);
        Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(new ArrayList(this.stateChangeListeners));
        while (V.hasNext()) {
            ((l) V.next()).b(this, forwardModel);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void onClickDismiss(int i) {
        Logger.logI(com.pushsdk.a.d, "\u0005\u00074zy\u0005\u0007%s", "0", Integer.valueOf(i));
        Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(new ArrayList(this.stateChangeListeners));
        while (V.hasNext()) {
            ((l) V.next()).c(this, i);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void onCreate() {
        Logger.logI(com.pushsdk.a.d, "\u0005\u00074x9\u0005\u0007%s", "0", this.popupEntity.getPopupName());
        this.popupTemplateHost.a(this.g);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void onDestroy() {
        Logger.logI(com.pushsdk.a.d, "\u0005\u00074xg\u0005\u0007%s", "0", this.popupEntity.getPopupName());
        UniPopupRoot uniPopupRoot = this.popupRoot;
        if (uniPopupRoot != null && uniPopupRoot.getParent() != null) {
            ViewParent parent = this.popupRoot.getParent();
            if (parent instanceof ViewManager) {
                ((ViewManager) parent).removeView(this.popupRoot);
            }
        }
        this.popupTemplateHost.b(this.g);
        com.xunmeng.pinduoduo.popup.j.c().i(this);
        hideLoading();
        com.xunmeng.pinduoduo.operation.a.b.a().removeCallbacksAndMessages(this);
        if (this instanceof n) {
            this.uniPopupHostContainer.f(this.e);
        }
    }

    protected void onDismiss(boolean z, int i) {
        Logger.logI(com.pushsdk.a.d, "\u0005\u00074zB\u0005\u0007%s\u0005\u0007%s", "0", getPopupEntity().getReadableKey(), Integer.valueOf(i));
        Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(new ArrayList(this.stateChangeListeners));
        while (V.hasNext()) {
            ((l) V.next()).d(this, z, i);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void onImpr() {
        Logger.logI(com.pushsdk.a.d, "\u0005\u00074xf\u0005\u0007%s", "0", this.popupEntity.getPopupName());
        if (this instanceof n) {
            this.uniPopupHostContainer.e(this.e);
        }
    }

    protected void onVisibilityChange(boolean z) {
        Logger.logI(com.pushsdk.a.d, "\u0005\u00074Ao\u0005\u0007%s\u0005\u0007%s", "0", Boolean.valueOf(this.popupRootVisibility), Boolean.valueOf(z));
        if (z != this.popupRootVisibility) {
            this.popupRootVisibility = z;
            Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(new ArrayList(this.stateChangeListeners));
            while (V.hasNext()) {
                ((l) V.next()).e(this, z);
            }
        }
    }

    public void setBusinessVisibility(boolean z) {
        Logger.logI(com.pushsdk.a.d, "\u0005\u00074Al\u0005\u0007%s\u0005\u0007%s", "0", this.popupEntity.getPopupName(), Boolean.valueOf(z));
        this.businessVisibility = z;
        updatePopupRootVisibility();
    }

    @Override // com.xunmeng.pinduoduo.popup.base.c
    public void setCoordinatorVisibility(boolean z) {
        Logger.logI(com.pushsdk.a.d, "\u0005\u00074Ak\u0005\u0007%s\u0005\u0007%s", "0", this.popupEntity.getPopupName(), Boolean.valueOf(z));
        this.coordinatorVisibility = z;
        updatePopupRootVisibility();
    }

    public boolean show() {
        Logger.logI("Popup.AbstractPopupTemplate", "[%s] show", "0", this.popupEntity.getPopupName());
        if (getPopupState() != PopupState.LOADING) {
            return false;
        }
        hideLoading();
        if (this.popupTemplateHost.a(this.popupEntity)) {
            lambda$moveToState$2$AbstractPopupTemplate(PopupState.IMPRN);
            return true;
        }
        dismiss(-5);
        return false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: Pdd */
    /* renamed from: com.xunmeng.pinduoduo.popup.template.base.a$1  reason: invalid class name */
    /* loaded from: classes5.dex */
    public static /* synthetic */ class AnonymousClass1 {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f19477a;

        static {
            int[] iArr = new int[PopupState.values().length];
            f19477a = iArr;
            try {
                iArr[PopupState.LOADING.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f19477a[PopupState.IMPRN.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f19477a[PopupState.DISMISSED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f19477a[PopupState.INIT.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    private void a() {
        Logger.logI(com.pushsdk.a.d, "\u0005\u00074zz", "0");
        Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(new ArrayList(this.stateChangeListeners));
        while (V.hasNext()) {
            ((l) V.next()).h(this);
        }
    }

    private void a(PopupState popupState) {
        int b = com.xunmeng.pinduoduo.aop_defensor.l.b(AnonymousClass1.f19477a, popupState.ordinal());
        if (b != 1) {
            if (b != 2) {
                if (b == 3) {
                    this.d.d = SystemClock.uptimeMillis();
                    return;
                }
                return;
            }
            this.d.c = SystemClock.uptimeMillis();
            return;
        }
        this.d.b = SystemClock.uptimeMillis();
    }

    public static boolean checkStateMovement(PopupState popupState, PopupState popupState2) {
        int b = com.xunmeng.pinduoduo.aop_defensor.l.b(AnonymousClass1.f19477a, popupState.ordinal());
        if (b != 1) {
            if (b != 2) {
                if (b != 4) {
                    return false;
                }
                if (popupState2 != PopupState.LOADING && popupState2 != PopupState.DISMISSED) {
                    return false;
                }
                return true;
            } else if (popupState2 != PopupState.DISMISSED) {
                return false;
            } else {
                return true;
            }
        } else if (popupState2 != PopupState.IMPRN && popupState2 != PopupState.DISMISSED) {
            return false;
        } else {
            return true;
        }
    }

    @Override // com.xunmeng.pinduoduo.popup.base.c
    public void addTemplateListener(l lVar) {
        Logger.logI(com.pushsdk.a.d, "\u0005\u00074Bn", "0");
        if (lVar != null) {
            this.stateChangeListeners.add(lVar);
        }
    }

    @Override // com.xunmeng.pinduoduo.popup.base.c
    public void build(com.xunmeng.pinduoduo.popup.i.e eVar, PopupEntity popupEntity, com.xunmeng.pinduoduo.interfaces.n nVar) {
        this.popupTemplateHost = eVar;
        this.dataEntity = nVar;
        Activity activity = eVar.getActivity();
        this.hostActivity = activity;
        this.activityContext = activity;
        if (!TextUtils.isEmpty(popupEntity.getStatData())) {
            try {
                this.statData = JSONFormatUtils.json2Map(new JSONObject(popupEntity.getStatData()));
            } catch (Exception unused) {
            }
        }
        this.uniPopupHostContainer = eVar.getUniPopupContainer();
        this.popupRoot = createPopupRoot();
        com.xunmeng.pinduoduo.popup.j.c().h(this);
        onCreate();
    }

    protected UniPopupRoot createPopupRoot() {
        boolean z;
        UniPopupRoot uniPopupRoot = new UniPopupRoot(getHostActivity());
        if (this.popupEntity.getDisplayType() == 0) {
            z = true;
        } else {
            z = false;
        }
        uniPopupRoot.setClickable(z);
        uniPopupRoot.setDisplayType(this.popupEntity.getDisplayType());
        uniPopupRoot.setPriority(this.popupEntity.getPriority());
        uniPopupRoot.setVisibility(4);
        uniPopupRoot.setPopupTemplate(this);
        this.uniPopupHostContainer.addView(uniPopupRoot, new FrameLayout.LayoutParams(-1, -1));
        return uniPopupRoot;
    }

    public void dismissWithHost() {
        Logger.logI(com.pushsdk.a.d, "\u0005\u00074yG", "0");
        if (isDismissed()) {
            Logger.logE(com.pushsdk.a.d, "\u0005\u00074yK", "0");
            return;
        }
        dismiss(2);
        realDismissHost();
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            return this.popupEntity.equals(((a) obj).popupEntity);
        }
        return false;
    }

    @Override // com.xunmeng.pinduoduo.popup.base.c
    public int getBackPressConsumedTimes() {
        return this.d.f19381a;
    }

    public int getDisplayType() {
        return this.popupEntity.getDisplayType();
    }

    @Override // com.xunmeng.pinduoduo.popup.base.c
    public Object getExtraData(String str) {
        com.xunmeng.pinduoduo.popup.base.c cVar = this.parentTemplate;
        if (cVar == null) {
            return com.xunmeng.pinduoduo.aop_defensor.l.h(this.f, str);
        }
        return cVar.getExtraData(str);
    }

    public Activity getHostActivity() {
        Activity activity = this.popupTemplateHost.getActivity();
        if (activity == null) {
            return this.hostActivity;
        }
        return activity;
    }

    @Override // com.xunmeng.pinduoduo.popup.base.c
    public Map<String, String> getHostPageContext() {
        Map<String, String> pageContext = this.popupTemplateHost.getPageContext();
        if (pageContext == null) {
            return new HashMap();
        }
        return pageContext;
    }

    public int getOccasion() {
        return this.popupEntity.getOccasion();
    }

    @Override // com.xunmeng.pinduoduo.popup.base.c
    public k getParentTemplate() {
        return (k) this.parentTemplate;
    }

    public int hashCode() {
        return this.popupEntity.hashCode();
    }

    public void hideLoading() {
        Logger.logI(com.pushsdk.a.d, "\u0005\u00074Bq", "0");
        if (this.isShowingLoadingUi) {
            this.isShowingLoadingUi = false;
        }
    }

    public boolean isRepeatable() {
        return this.popupEntity.isRepeatable();
    }

    @Override // com.xunmeng.pinduoduo.popup.base.c
    public final boolean onBackPressed() {
        boolean z = false;
        if (!this.popupTemplateHost.c()) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00074zC", "0");
            return false;
        } else if (this.popupEntity.getDisplayType() == 1) {
            if (isImpring() && this.popupRoot.getVisibility() == 0) {
                if (com.xunmeng.pinduoduo.popup.u.k.a(this)) {
                    z = onTemplateBackPressed();
                }
                if (z) {
                    this.d.f19381a++;
                    a();
                }
            }
            return z;
        } else if (isLoading()) {
            if (!com.xunmeng.pinduoduo.popup.j.o().d(this)) {
                return false;
            }
            if (this.config.disableBackTimeWhenLoading > 0 && SystemClock.uptimeMillis() <= this.config.disableBackTimeWhenLoading + this.d.b) {
                Logger.logI(com.pushsdk.a.d, "\u0005\u00074Ae", "0");
            } else {
                Logger.logI(com.pushsdk.a.d, "\u0005\u00074Af", "0");
                dismiss(-3);
            }
            return true;
        } else if (!isImpring()) {
            return false;
        } else {
            if (com.xunmeng.pinduoduo.popup.u.k.a(this)) {
                z = onTemplateBackPressed();
            }
            if (z) {
                this.d.f19381a++;
                a();
            } else {
                dismiss(-3);
                Logger.logI(com.pushsdk.a.d, "\u0005\u00074Aj", "0");
            }
            return true;
        }
    }

    public void onLoadError(int i, String str) {
        Logger.logI(com.pushsdk.a.d, "\u0005\u00074zA", "0");
        Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(new ArrayList(this.stateChangeListeners));
        while (V.hasNext()) {
            ((l) V.next()).f(this, i, str);
        }
    }

    public boolean onTemplateBackPressed() {
        com.xunmeng.pinduoduo.popup.base.h hVar = this.templateDelegate;
        if (hVar != null) {
            return hVar.d();
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void overlaySystemBars(boolean z, boolean z2) {
        int i;
        boolean z3;
        int i2;
        if (!(this.popupTemplateHost instanceof e.a)) {
            Logger.logW(com.pushsdk.a.d, "\u0005\u00074Bu", "0");
        } else if (this.popupRoot != null) {
            Activity hostActivity = getHostActivity();
            com.xunmeng.pinduoduo.popup.entity.a a2 = com.xunmeng.pinduoduo.popup.u.c.a(hostActivity);
            if (z) {
                i = 0;
            } else {
                i = a2.b;
            }
            if (!com.xunmeng.pinduoduo.basekit.c.f.d(hostActivity) && !com.xunmeng.pinduoduo.basekit.c.f.b(hostActivity) && !com.xunmeng.pinduoduo.basekit.c.f.a(hostActivity) && !com.xunmeng.pinduoduo.basekit.c.f.c(hostActivity)) {
                z3 = false;
            } else {
                z3 = true;
            }
            if (!z3 && !z2 && Build.VERSION.SDK_INT >= 21) {
                i2 = a2.f19414a;
            } else {
                i2 = 0;
            }
            this.popupRoot.setPadding(0, i, 0, i2);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void realDismissHost() {
        this.popupTemplateHost.a();
    }

    @Override // com.xunmeng.pinduoduo.popup.base.c
    public void removeTemplateListener(l lVar) {
        Logger.logI(com.pushsdk.a.d, "\u0005\u00074Bo", "0");
        this.stateChangeListeners.remove(lVar);
    }

    @Override // com.xunmeng.pinduoduo.popup.base.c
    public void setBackgroundColor(int i) {
        com.xunmeng.pinduoduo.popup.base.h hVar = this.templateDelegate;
        if (hVar != null) {
            hVar.a(i);
            return;
        }
        UniPopupRoot uniPopupRoot = this.popupRoot;
        if (uniPopupRoot != null) {
            uniPopupRoot.setBackgroundColor(i);
        }
    }

    @Override // com.xunmeng.pinduoduo.popup.base.c
    public void setExtraData(String str, Object obj) {
        com.xunmeng.pinduoduo.popup.base.c cVar = this.parentTemplate;
        if (cVar == null) {
            com.xunmeng.pinduoduo.aop_defensor.l.I(this.f, str, obj);
        } else {
            cVar.setExtraData(str, obj);
        }
    }

    public boolean show(ShowModel showModel) {
        this.showModel = showModel;
        return show();
    }

    public void showLoading() {
        Logger.logI(com.pushsdk.a.d, "\u0005\u00074Bp", "0");
        if (!this.isShowingLoadingUi) {
            this.isShowingLoadingUi = true;
        }
    }

    public String toString() {
        return this.popupEntity.getReadableKey();
    }

    public void trackEvent(IEvent iEvent, Map<String, String> map) {
        HashMap hashMap = new HashMap();
        Map<String, String> map2 = this.statData;
        if (map2 != null) {
            hashMap.putAll(map2);
        }
        if (map != null) {
            hashMap.putAll(map);
        }
        EventTrackSafetyUtils.trackEvent(getHostActivity(), iEvent, hashMap);
    }

    @Override // com.xunmeng.pinduoduo.popup.base.c
    public void updateTemplateHost(com.xunmeng.pinduoduo.popup.i.e eVar) {
        UniPopupContainer uniPopupContainer;
        UniPopupContainer uniPopupContainer2;
        if (!this.popupTemplateHost.equals(eVar) && !isDismissed() && (uniPopupContainer = this.popupTemplateHost.getUniPopupContainer()) != null && (uniPopupContainer2 = eVar.getUniPopupContainer()) != null && uniPopupContainer != uniPopupContainer2) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00074Bv\u0005\u0007%s\u0005\u0007%s\u0005\u0007%s", "0", this.popupEntity.getPopupName(), uniPopupContainer.getPageSn(), eVar.getPageSn());
            this.popupTemplateHost = eVar;
            com.xunmeng.pinduoduo.popup.container.b popLayer = getPopLayer();
            uniPopupContainer.removeView(this.popupRoot);
            uniPopupContainer.f(popLayer);
            uniPopupContainer2.e(popLayer);
            uniPopupContainer2.addView(this.popupRoot);
        }
    }

    public a(PopupEntity popupEntity) {
        this.popupEntity = popupEntity;
        this.templateId = popupEntity.getTemplateId();
        this.renderId = popupEntity.getRenderId();
    }

    public void dismissAndForward(String str) {
        if (isDismissed()) {
            Logger.logE(com.pushsdk.a.d, "\u0005\u00074y0", "0");
        } else if (TextUtils.isEmpty(str)) {
            Logger.logE(com.pushsdk.a.d, "\u0005\u00074y1", "0");
            dismiss(1);
        } else {
            dismissAndForward(new ForwardModel(str));
        }
    }

    public void dismissWithHostAndForward(String str) {
        if (TextUtils.isEmpty(str)) {
            Logger.logE(com.pushsdk.a.d, "\u0005\u00074yL", "0");
            dismissWithHost();
        } else if (isDismissed()) {
            Logger.logE(com.pushsdk.a.d, "\u0005\u00074yM", "0");
        } else {
            dismissWithHostAndForward(new ForwardModel(str));
        }
    }

    public void forward(ForwardModel forwardModel) {
        if (isDismissed()) {
            Logger.logE(com.pushsdk.a.d, "\u0005\u00074xl", "0");
        } else if (!isImpring()) {
            Logger.logE(com.pushsdk.a.d, "\u0005\u00074xm", "0");
        } else {
            forwardModel.setImprCallback(com.xunmeng.pinduoduo.popup.t.g.b(this.popupEntity));
            com.xunmeng.pinduoduo.popup.j.e().a(getHostActivity(), forwardModel, this);
            onClickConfirm(forwardModel);
        }
    }

    public void forward(String str) {
        if (TextUtils.isEmpty(str)) {
            Logger.logE(com.pushsdk.a.d, "\u0005\u00074xk", "0");
        } else {
            forward(new ForwardModel(str));
        }
    }

    public com.xunmeng.pinduoduo.popup.highlayer.b.c getGesture() {
        return com.xunmeng.pinduoduo.popup.base.d.g(this);
    }

    @Override // com.xunmeng.pinduoduo.popup.base.c
    public String getPageSn() {
        k parentTemplate = getParentTemplate();
        if (parentTemplate != null) {
            return parentTemplate.getPageSn();
        }
        return this.popupTemplateHost.getPageSn();
    }

    public boolean isDismissed() {
        return com.xunmeng.pinduoduo.popup.base.d.f(this);
    }

    @Override // com.xunmeng.pinduoduo.popup.base.c
    public boolean isDisplaying() {
        return com.xunmeng.pinduoduo.popup.base.d.c(this);
    }

    @Override // com.xunmeng.pinduoduo.popup.base.c
    public boolean isImpring() {
        return com.xunmeng.pinduoduo.popup.base.d.e(this);
    }

    @Override // com.xunmeng.pinduoduo.popup.base.c
    public boolean isLoading() {
        return com.xunmeng.pinduoduo.popup.base.d.d(this);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void lambda$load$0$AbstractPopupTemplate() {
        if (isLoading()) {
            showLoading();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void lambda$load$1$AbstractPopupTemplate() {
        if (isLoading()) {
            dismissWithError(630602, "loading timeout!");
        }
    }

    /* renamed from: moveToState */
    public void lambda$moveToState$2$AbstractPopupTemplate(final PopupState popupState) {
        if (Looper.myLooper() != Looper.getMainLooper()) {
            com.xunmeng.pinduoduo.operation.a.b.a().post("AbstractPopupTemplate#moveToState", new Runnable(this, popupState) { // from class: com.xunmeng.pinduoduo.popup.template.base.e

                /* renamed from: a  reason: collision with root package name */
                private final a f19480a;
                private final PopupState b;

                @Override // java.lang.Runnable
                public void run() {
                    this.f19480a.lambda$moveToState$2$AbstractPopupTemplate(this.b);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f19480a = this;
                    this.b = popupState;
                }
            });
            return;
        }
        Logger.logI(com.pushsdk.a.d, "\u0005\u00074Br\u0005\u0007%s\u0005\u0007%s\u0005\u0007%s", "0", getPopupEntity().getPopupName(), this.c.name(), popupState.name());
        if (!checkStateMovement(this.c, popupState)) {
            Logger.logW(com.pushsdk.a.d, "\u0005\u00074Bs", "0");
            return;
        }
        PopupState popupState2 = this.c;
        this.c = popupState;
        a(popupState);
        Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(new ArrayList(this.stateChangeListeners));
        while (V.hasNext()) {
            ((l) V.next()).g(this, popupState2, popupState);
        }
        updatePopupRootVisibility();
        if (popupState == PopupState.IMPRN) {
            onImpr();
        }
        if (popupState == PopupState.DISMISSED) {
            onDestroy();
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Deprecated
    public void realDismiss() {
        if (isDisplaying()) {
            ViewParent parent = this.popupRoot.getParent();
            if (parent instanceof ViewManager) {
                ((ViewManager) parent).removeView(this.popupRoot);
            }
            lambda$moveToState$2$AbstractPopupTemplate(PopupState.DISMISSED);
        }
    }

    protected void updatePopupRootVisibility() {
        if (isImpring() && this.coordinatorVisibility && this.businessVisibility) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00074Am\u0005\u0007%s", "0", this.popupEntity.getPopupName());
            this.popupRoot.setVisibility(0);
            onVisibilityChange(true);
            return;
        }
        Logger.logI(com.pushsdk.a.d, "\u0005\u00074An\u0005\u0007%s", "0", this.popupEntity.getPopupName());
        this.popupRoot.setVisibility(4);
        onVisibilityChange(false);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void lambda$new$3$AbstractPopupTemplate(boolean z) {
        updatePopupRootVisibility();
    }

    @Override // com.xunmeng.pinduoduo.popup.base.c
    public void onPopupEntityUpdate(PopupEntity popupEntity) {
        com.xunmeng.pinduoduo.popup.base.d.a(this, popupEntity);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void realDismiss(int i) {
        realDismiss();
    }

    @Override // com.xunmeng.pinduoduo.popup.base.c
    public void setCompleteCallback(ICommonCallBack iCommonCallBack) {
        this.completeCallback = iCommonCallBack;
    }

    @Override // com.xunmeng.pinduoduo.popup.base.c
    public void setParentTemplate(com.xunmeng.pinduoduo.popup.base.c cVar) {
        this.parentTemplate = cVar;
    }

    public void setPopupEntity(PopupEntity popupEntity) {
        com.xunmeng.pinduoduo.popup.base.d.b(this, popupEntity);
    }

    @Override // com.xunmeng.pinduoduo.popup.base.c
    public void setPopupTemplateConfig(PopupTemplateConfig popupTemplateConfig) {
        this.config = popupTemplateConfig;
    }

    @Override // com.xunmeng.pinduoduo.popup.base.c
    public void setTemplateDelegate(com.xunmeng.pinduoduo.popup.base.h hVar) {
        this.templateDelegate = hVar;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public boolean delayShow() {
        return false;
    }

    public ICommonCallBack getCompleteCallback() {
        return this.completeCallback;
    }

    @Override // com.xunmeng.pinduoduo.popup.base.c
    public CompleteModel getCompleteModel() {
        return this.completeModel;
    }

    @Override // com.xunmeng.pinduoduo.popup.base.c
    public Object getCompleteResult() {
        return this.completeResult;
    }

    @Override // com.xunmeng.pinduoduo.popup.base.c
    public String getId() {
        return this.b;
    }

    @Override // com.xunmeng.pinduoduo.popup.base.c
    public com.xunmeng.pinduoduo.popup.container.b getPopLayer() {
        return this.e;
    }

    @Override // com.xunmeng.pinduoduo.popup.base.c
    public PopupEntity getPopupEntity() {
        return this.popupEntity;
    }

    @Override // com.xunmeng.pinduoduo.popup.base.c
    public UniPopupRoot getPopupRoot() {
        return this.popupRoot;
    }

    @Override // com.xunmeng.pinduoduo.popup.base.c
    public PopupState getPopupState() {
        return this.c;
    }

    @Override // com.xunmeng.pinduoduo.popup.base.c
    public PopupTemplateConfig getPopupTemplateConfig() {
        return this.config;
    }

    @Override // com.xunmeng.pinduoduo.popup.base.c
    public com.xunmeng.pinduoduo.popup.i.e getPopupTemplateHost() {
        return this.popupTemplateHost;
    }

    public com.xunmeng.pinduoduo.popup.base.g getRecord() {
        return this.d;
    }

    public int getRenderId() {
        return this.renderId;
    }

    @Override // com.xunmeng.pinduoduo.popup.base.c
    public ShowModel getShowModel() {
        return this.showModel;
    }

    public com.xunmeng.pinduoduo.popup.base.h getTemplateDelegate() {
        return this.templateDelegate;
    }

    @Override // com.xunmeng.pinduoduo.popup.base.c
    public boolean isShowingLoadingUi() {
        return this.isShowingLoadingUi;
    }
}
