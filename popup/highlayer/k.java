package com.xunmeng.pinduoduo.popup.highlayer;

import android.app.Activity;
import android.app.Application;
import android.support.v4.app.FragmentManager;
import android.text.TextUtils;
import android.view.ViewGroup;
import com.aimi.android.common.callback.ICommonCallBack;
import com.aimi.android.common.util.ActivityToastUtil;
import com.aimi.android.common.util.ToastUtil;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.aop_defensor.r;
import com.xunmeng.pinduoduo.basekit.util.JSONFormatUtils;
import com.xunmeng.pinduoduo.basekit.util.StringUtil;
import com.xunmeng.pinduoduo.basekit.util.TimeStamp;
import com.xunmeng.pinduoduo.popup.base.PopupState;
import com.xunmeng.pinduoduo.popup.entity.PopupEntity;
import com.xunmeng.pinduoduo.popup.highlayer.a.b;
import com.xunmeng.pinduoduo.popup.highlayer.model.ForwardModel;
import com.xunmeng.pinduoduo.util.ImString;
import com.xunmeng.pinduoduo.util.ac;
import com.xunmeng.router.Router;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import org.json.JSONObject;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class k implements com.xunmeng.pinduoduo.popup.highlayer.a.b {
    private final Map<String, Object> F = new HashMap();
    private PopupEntity G = new PopupEntity();
    private com.xunmeng.pinduoduo.popup.highlayer.a.a H = null;
    private e I = null;
    private com.aimi.android.common.interfaces.c J = null;
    private int K = -1;
    private b.a L = null;
    private final com.xunmeng.pinduoduo.popup.template.base.l M = new com.xunmeng.pinduoduo.popup.template.base.l() { // from class: com.xunmeng.pinduoduo.popup.highlayer.k.1
        @Override // com.xunmeng.pinduoduo.popup.template.base.l
        public void b(com.xunmeng.pinduoduo.popup.base.c cVar, ForwardModel forwardModel) {
            PopupEntity popupEntity = cVar.getPopupEntity();
            com.xunmeng.pinduoduo.popup.l.a q = com.xunmeng.pinduoduo.popup.j.q();
            q.c("关闭", cVar, "弹窗[" + popupEntity.getPopupName() + "], 确认按钮点击, 弹窗结束");
            com.xunmeng.pinduoduo.popup.r.f.j(popupEntity, forwardModel);
        }

        @Override // com.xunmeng.pinduoduo.popup.template.base.l
        public void c(com.xunmeng.pinduoduo.popup.base.c cVar, int i) {
            PopupEntity popupEntity = cVar.getPopupEntity();
            com.xunmeng.pinduoduo.popup.l.a q = com.xunmeng.pinduoduo.popup.j.q();
            q.c("关闭", cVar, "弹窗[" + popupEntity.getPopupName() + "], 关闭按钮点击, 弹窗结束");
            com.xunmeng.pinduoduo.popup.r.f.i(popupEntity, i);
        }

        @Override // com.xunmeng.pinduoduo.popup.template.base.l
        public void d(com.xunmeng.pinduoduo.popup.base.c cVar, boolean z, int i) {
            PopupEntity popupEntity = cVar.getPopupEntity();
            com.xunmeng.pinduoduo.popup.j.t().a(popupEntity, z, i);
            com.xunmeng.pinduoduo.popup.l.a q = com.xunmeng.pinduoduo.popup.j.q();
            q.c("关闭", cVar, "弹窗[" + popupEntity.getPopupName() + "], 关闭, 关闭类型 = " + i + " 弹窗结束");
        }

        @Override // com.xunmeng.pinduoduo.popup.template.base.l
        public void f(com.xunmeng.pinduoduo.popup.base.c cVar, int i, String str) {
            PopupEntity popupEntity = cVar.getPopupEntity();
            com.xunmeng.pinduoduo.popup.l.a q = com.xunmeng.pinduoduo.popup.j.q();
            q.c("加载失败", cVar, "弹窗[" + popupEntity.getPopupName() + "], 渲染失败, ErrorCode: " + i + ", ErrorMsg: " + str);
            if (com.xunmeng.pinduoduo.popup.j.o().d(cVar)) {
                ToastUtil.showCustomToast(ImString.get(R.string.app_popup_network_timeout));
            }
            com.xunmeng.pinduoduo.popup.r.f.f(popupEntity, str);
        }

        @Override // com.xunmeng.pinduoduo.popup.template.base.l
        public void g(com.xunmeng.pinduoduo.popup.base.c cVar, PopupState popupState, PopupState popupState2) {
            PopupEntity popupEntity = cVar.getPopupEntity();
            com.xunmeng.pinduoduo.popup.l.a q = com.xunmeng.pinduoduo.popup.j.q();
            String name = popupState2.getName();
            q.c(name, cVar, "弹窗[" + popupEntity.getPopupName() + "], 生命周期状态迁移 " + popupState.getName() + " -> " + popupState2.getName());
            int i = AnonymousClass3.f19436a[popupState2.ordinal()];
            if (i != 1) {
                if (i == 2) {
                    popupEntity.getPopupSession().c().a("TEMPLATE_IMPR");
                    com.xunmeng.pinduoduo.popup.j.j().b(popupEntity);
                    popupEntity.markImpr();
                    com.xunmeng.pinduoduo.popup.r.f.g(popupEntity);
                    return;
                }
                return;
            }
            popupEntity.markLoad();
            com.xunmeng.pinduoduo.popup.r.f.c(cVar);
        }

        @Override // com.xunmeng.pinduoduo.popup.template.base.l
        public void i(com.xunmeng.pinduoduo.popup.base.c cVar, String str, String str2) {
            com.xunmeng.pinduoduo.popup.template.base.m.h(this, cVar, str, str2);
        }

        @Override // com.xunmeng.pinduoduo.popup.template.base.l
        public void h(com.xunmeng.pinduoduo.popup.base.c cVar) {
            com.xunmeng.pinduoduo.popup.template.base.m.f(this, cVar);
        }

        @Override // com.xunmeng.pinduoduo.popup.template.base.l
        public void e(com.xunmeng.pinduoduo.popup.base.c cVar, boolean z) {
            com.xunmeng.pinduoduo.popup.template.base.m.c(this, cVar, z);
        }
    };

    /* renamed from: a  reason: collision with root package name */
    public static List<a> f19434a = new ArrayList();
    private static e N = new e() { // from class: com.xunmeng.pinduoduo.popup.highlayer.k.2
        @Override // com.xunmeng.pinduoduo.popup.highlayer.e
        public void e(a aVar, PopupState popupState, PopupState popupState2) {
            super.e(aVar, popupState, popupState2);
            int i = AnonymousClass3.f19436a[popupState2.ordinal()];
            if (i != 1) {
                if (i == 3) {
                    k.f19434a.remove(aVar);
                    return;
                }
                return;
            }
            k.f19434a.add(aVar);
        }
    };

    @Override // com.xunmeng.pinduoduo.popup.highlayer.a.b
    public a A(Activity activity) {
        if (activity == null) {
            Logger.logE(com.pushsdk.a.d, "\u0005\u00074tQ", "0");
            com.xunmeng.pinduoduo.popup.j.r().b(this.G.getPopupNameForPMM(), this.G.getTemplateId(), "host activity is null");
            return null;
        }
        Logger.logI(com.pushsdk.a.d, "\u0005\u00074tR\u0005\u0007%s", "0", this.G.toString());
        S(this.G);
        if (!T(this.G, activity)) {
            Logger.logE(com.pushsdk.a.d, "\u0005\u00074tg", "0");
            return null;
        }
        O(this.G, activity);
        com.xunmeng.pinduoduo.popup.i.b bVar = new com.xunmeng.pinduoduo.popup.i.b(activity);
        bVar.d(this.J);
        com.xunmeng.pinduoduo.popup.base.c b = ((com.xunmeng.pinduoduo.popup.template.b.a) Router.build("POPUP_TEMPLATE_FACTORY").getGlobalService(com.xunmeng.pinduoduo.popup.template.b.a.class)).b(bVar, this.G);
        if (!(b instanceof com.xunmeng.pinduoduo.popup.template.highlayer.a)) {
            Logger.logE(com.pushsdk.a.d, "\u0005\u00074tT", "0");
            com.xunmeng.pinduoduo.popup.j.r().b(this.G.getPopupNameForPMM(), this.G.getTemplateId(), "create HighLayerTemplate failed");
            return null;
        }
        P(b);
        if (this.K > 0 && b.getPopupTemplateConfig().delayLoadingUiTime == null) {
            b.getPopupTemplateConfig().delayLoadingUiTime = Integer.valueOf(this.K);
        }
        o oVar = new o((com.xunmeng.pinduoduo.popup.template.highlayer.a) b);
        oVar.addHighLayerListener(this.I);
        oVar.addHighLayerListener(N);
        b.load();
        return oVar;
    }

    @Override // com.xunmeng.pinduoduo.popup.highlayer.a.b
    public a B(Activity activity, ViewGroup viewGroup, FragmentManager fragmentManager) {
        Logger.logI(com.pushsdk.a.d, "\u0005\u00074uo\u0005\u0007%s", "0", this.G.toString());
        S(this.G);
        if (!T(this.G, activity)) {
            Logger.logE(com.pushsdk.a.d, "\u0005\u00074tg", "0");
            return null;
        } else if (viewGroup != null && fragmentManager != null && activity != null) {
            if (com.xunmeng.pinduoduo.popup.j.o().b(this.G)) {
                Logger.logE(com.pushsdk.a.d, "\u0005\u00074ur", "0");
                com.xunmeng.pinduoduo.popup.j.r().b(this.G.getPopupNameForPMM(), this.G.getTemplateId(), "view level highlayer can not use new window");
                return null;
            } else if (com.xunmeng.pinduoduo.popup.constant.a.c(this.G.getDisplayType())) {
                Logger.logE(com.pushsdk.a.d, "\u0005\u00074us", "0");
                com.xunmeng.pinduoduo.popup.j.r().b(this.G.getPopupNameForPMM(), this.G.getTemplateId(), "view level highlayer can not use fullscreen display, please use floating");
                return null;
            } else {
                O(this.G, activity);
                com.xunmeng.pinduoduo.popup.i.g gVar = new com.xunmeng.pinduoduo.popup.i.g(activity, viewGroup, fragmentManager);
                gVar.d(this.J);
                com.xunmeng.pinduoduo.popup.base.c b = ((com.xunmeng.pinduoduo.popup.template.b.a) Router.build("POPUP_TEMPLATE_FACTORY").getGlobalService(com.xunmeng.pinduoduo.popup.template.b.a.class)).b(gVar, this.G);
                if (!(b instanceof com.xunmeng.pinduoduo.popup.template.highlayer.a)) {
                    Logger.logE(com.pushsdk.a.d, "\u0005\u00074tT", "0");
                    com.xunmeng.pinduoduo.popup.j.r().b(this.G.getPopupNameForPMM(), this.G.getTemplateId(), "create HighLayerTemplate failed");
                    return null;
                }
                P(b);
                o oVar = new o((com.xunmeng.pinduoduo.popup.template.highlayer.a) b);
                oVar.addHighLayerListener(this.I);
                oVar.addHighLayerListener(N);
                b.load();
                return oVar;
            }
        } else {
            com.xunmeng.pinduoduo.popup.j.r().b(this.G.getPopupNameForPMM(), this.G.getTemplateId(), "empty param when load view highlayer");
            Logger.logE(com.pushsdk.a.d, "\u0005\u00074uq", "0");
            return null;
        }
    }

    @Override // com.xunmeng.pinduoduo.popup.highlayer.a.b
    public a z(Application application) {
        Logger.logI(com.pushsdk.a.d, "\u0005\u00074tf\u0005\u0007%s", "0", this.G.toString());
        S(this.G);
        if (!T(this.G, null)) {
            Logger.logE(com.pushsdk.a.d, "\u0005\u00074tg", "0");
            return null;
        }
        if (this.J != null && com.xunmeng.pinduoduo.operation.a.a.f18618a) {
            Activity b = com.xunmeng.pinduoduo.aa.a.a().b();
            ActivityToastUtil.showCustomActivityToast(b, "弹窗：" + this.G.getPopupName() + ", 全局HighLayer不支持PageContextDelegate", com.pushsdk.a.e, 17);
        }
        this.J = null;
        O(this.G, com.xunmeng.pinduoduo.aa.a.a().c());
        com.xunmeng.pinduoduo.popup.base.c a2 = ((com.xunmeng.pinduoduo.popup.template.b.a) Router.build("POPUP_TEMPLATE_FACTORY").getGlobalService(com.xunmeng.pinduoduo.popup.template.b.a.class)).a(new com.xunmeng.pinduoduo.popup.i.a(), this.G);
        if (!(a2 instanceof com.xunmeng.pinduoduo.popup.appfloat.b.a)) {
            Logger.logE(com.pushsdk.a.d, "\u0005\u00074tP", "0");
            com.xunmeng.pinduoduo.popup.j.r().b(this.G.getPopupNameForPMM(), this.G.getTemplateId(), "create AppTemplate failed");
            return null;
        }
        P(a2);
        com.xunmeng.pinduoduo.popup.appfloat.b.a aVar = (com.xunmeng.pinduoduo.popup.appfloat.b.a) a2;
        aVar.h(new com.xunmeng.pinduoduo.popup.appfloat.a.b(this.G));
        if (this.K > 0 && a2.getPopupTemplateConfig().delayLoadingUiTime == null) {
            a2.getPopupTemplateConfig().delayLoadingUiTime = Integer.valueOf(this.K);
        }
        i iVar = new i(aVar);
        iVar.addHighLayerListener(this.I);
        iVar.addHighLayerListener(N);
        a2.load();
        return iVar;
    }

    /* compiled from: Pdd */
    /* renamed from: com.xunmeng.pinduoduo.popup.highlayer.k$3  reason: invalid class name */
    /* loaded from: classes5.dex */
    static /* synthetic */ class AnonymousClass3 {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f19436a;

        static {
            int[] iArr = new int[PopupState.values().length];
            f19436a = iArr;
            try {
                iArr[PopupState.LOADING.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f19436a[PopupState.IMPRN.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f19436a[PopupState.DISMISSED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    private void P(com.xunmeng.pinduoduo.popup.base.c cVar) {
        cVar.addTemplateListener(this.M);
        if (cVar instanceof g) {
            for (Map.Entry<String, Object> entry : this.F.entrySet()) {
                ((g) cVar).k(entry.getKey(), entry.getValue());
            }
            ((g) cVar).m(this.L);
        }
        if (this.H != null) {
            cVar.setCompleteCallback(new ICommonCallBack(this) { // from class: com.xunmeng.pinduoduo.popup.highlayer.m

                /* renamed from: a  reason: collision with root package name */
                private final k f19437a;

                @Override // com.aimi.android.common.callback.ICommonCallBack
                public void invoke(int i, Object obj) {
                    this.f19437a.D(i, (JSONObject) obj);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f19437a = this;
                }
            });
        }
    }

    private String Q(Activity activity) {
        if (activity instanceof com.aimi.android.common.interfaces.c) {
            return (String) com.xunmeng.pinduoduo.aop_defensor.l.h(((com.aimi.android.common.interfaces.c) activity).getPageContext(), "page_sn");
        }
        return com.pushsdk.a.d;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void D(int i, JSONObject jSONObject) {
        this.H.a(jSONObject);
    }

    @Override // com.xunmeng.pinduoduo.popup.highlayer.a.b
    public com.xunmeng.pinduoduo.popup.highlayer.a.b b(String str) {
        this.G.setTemplateId(str);
        return this;
    }

    @Override // com.xunmeng.pinduoduo.popup.highlayer.a.b
    public com.xunmeng.pinduoduo.popup.highlayer.a.b d(String str) {
        this.G.setData(str);
        return this;
    }

    @Override // com.xunmeng.pinduoduo.popup.highlayer.a.b
    public com.xunmeng.pinduoduo.popup.highlayer.a.b e(JSONObject jSONObject) {
        this.G.setData(jSONObject.toString());
        return this;
    }

    @Override // com.xunmeng.pinduoduo.popup.highlayer.a.b
    public com.xunmeng.pinduoduo.popup.highlayer.a.b f(Object obj) {
        this.G.setData(JSONFormatUtils.toJson(obj));
        return this;
    }

    @Override // com.xunmeng.pinduoduo.popup.highlayer.a.b
    public com.xunmeng.pinduoduo.popup.highlayer.a.b g(String str) {
        this.G.setStatData(str);
        return this;
    }

    @Override // com.xunmeng.pinduoduo.popup.highlayer.a.b
    public com.xunmeng.pinduoduo.popup.highlayer.a.b h(Map<String, String> map) {
        this.G.setStatData(new JSONObject(map).toString());
        return this;
    }

    @Override // com.xunmeng.pinduoduo.popup.highlayer.a.b
    public com.xunmeng.pinduoduo.popup.highlayer.a.b i() {
        this.G.setDisplayType(0);
        return this;
    }

    @Override // com.xunmeng.pinduoduo.popup.highlayer.a.b
    public com.xunmeng.pinduoduo.popup.highlayer.a.b j() {
        this.G.setDisplayType(1);
        this.G.setBlockLoading(0);
        return this;
    }

    @Override // com.xunmeng.pinduoduo.popup.highlayer.a.b
    public com.xunmeng.pinduoduo.popup.highlayer.a.b k(boolean z) {
        if (z) {
            this.G.setBlockLoading(1);
        } else {
            this.G.setBlockLoading(0);
        }
        return this;
    }

    @Override // com.xunmeng.pinduoduo.popup.highlayer.a.b
    public com.xunmeng.pinduoduo.popup.highlayer.a.b m() {
        this.G.setDisplayType(0);
        this.G.getFullscreenControl().setNewWindow(1);
        this.G.setBlockLoading(1);
        return this;
    }

    @Override // com.xunmeng.pinduoduo.popup.highlayer.a.b
    public com.xunmeng.pinduoduo.popup.highlayer.a.b n() {
        this.G.setDisplayType(0);
        this.G.getFullscreenControl().setNewWindow(2);
        this.G.setBlockLoading(1);
        return this;
    }

    @Override // com.xunmeng.pinduoduo.popup.highlayer.a.b
    public com.xunmeng.pinduoduo.popup.highlayer.a.b p() {
        this.G.setOccasion(2);
        return this;
    }

    @Override // com.xunmeng.pinduoduo.popup.highlayer.a.b
    public com.xunmeng.pinduoduo.popup.highlayer.a.b q() {
        if (this.H == null) {
            this.H = l.b;
        }
        return this;
    }

    @Override // com.xunmeng.pinduoduo.popup.highlayer.a.b
    public com.xunmeng.pinduoduo.popup.highlayer.a.b t(String str) {
        this.G.getControlModel().getLegoControl().setFsTemplate(str);
        return this;
    }

    @Override // com.xunmeng.pinduoduo.popup.highlayer.a.b
    public com.xunmeng.pinduoduo.popup.highlayer.a.b u(String str) {
        this.G.getControlModel().getH5Control().setFsTemplate(str);
        return this;
    }

    @Override // com.xunmeng.pinduoduo.popup.highlayer.a.b
    public com.xunmeng.pinduoduo.popup.highlayer.a.b y() {
        this.G.getFloatControl().setAllowConsumeBackPress(true);
        return this;
    }

    public k() {
        this.G.setRenderId(10);
        this.G.setDisplayType(0);
        this.G.setBlockLoading(1);
        this.G.setGlobalId(-1L);
    }

    private void O(PopupEntity popupEntity, Activity activity) {
        popupEntity.setId(StringUtil.get32UUID());
        popupEntity.setDisplay(1);
        popupEntity.setStartTime(0L);
        popupEntity.setSource(1);
        popupEntity.setPriority(1000000);
        popupEntity.setPageSn(Q(activity));
        popupEntity.setReqLogId(R());
        popupEntity.setEndTime(com.xunmeng.pinduoduo.aop_defensor.p.c(TimeStamp.getRealLocalTime()) + 100000);
        popupEntity.setPopupSession(new com.xunmeng.pinduoduo.popup.p.b());
        com.xunmeng.pinduoduo.popup.l.a q = com.xunmeng.pinduoduo.popup.j.q();
        PopupEntity popupEntity2 = this.G;
        q.b("拉起", popupEntity2, "本地拉起弹窗 [" + this.G.getPopupName() + "]");
    }

    private String R() {
        String b = com.xunmeng.pinduoduo.aop_defensor.i.b(UUID.randomUUID().toString(), 0, 4);
        return "local-" + b;
    }

    private void S(PopupEntity popupEntity) {
        String templateId = popupEntity.getTemplateId();
        if (!TextUtils.isEmpty(templateId) && TextUtils.isEmpty(popupEntity.getModuleId())) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00074uX\u0005\u0007%s", "0", templateId);
            com.xunmeng.pinduoduo.operation.a.b.a().post("HighLayerBuildImpl#showAlertInDebug", n.f19438a);
            String lastPathSegment = r.a(templateId).getLastPathSegment();
            if (lastPathSegment != null && lastPathSegment.endsWith(".html")) {
                lastPathSegment = lastPathSegment.replace(".html", com.pushsdk.a.d);
            }
            if (!ac.d(lastPathSegment)) {
                this.G.setModuleId(lastPathSegment);
            }
        }
    }

    private boolean T(PopupEntity popupEntity, Activity activity) {
        String a2;
        if (ac.d(popupEntity.getTemplateId())) {
            Logger.logE(com.pushsdk.a.d, "\u0005\u00074uY", "0");
            com.xunmeng.pinduoduo.popup.j.r().b(popupEntity.getPopupNameForPMM(), com.pushsdk.a.d, "highlayer url is null");
            return false;
        } else if (this.G.getFullscreenControl().isNewWindow() && this.G.getBlockLoading() == 0) {
            Logger.logE(com.pushsdk.a.d, "\u0005\u00074vD", "0");
            if (com.xunmeng.pinduoduo.operation.a.a.f18618a) {
                ToastUtil.showActivityToast(com.xunmeng.pinduoduo.aa.a.a().b(), "new window highlayer must use blockLoading");
            }
            com.xunmeng.pinduoduo.popup.j.r().b(popupEntity.getPopupNameForPMM(), popupEntity.getTemplateId(), "new window highlayer must use blockLoading");
            return false;
        } else {
            int i = this.K;
            if (i > 0) {
                if (i > 1000 && this.G.getBlockLoading() == 1) {
                    if (com.xunmeng.pinduoduo.operation.a.a.f18618a) {
                        Activity b = com.xunmeng.pinduoduo.aa.a.a().b();
                        ActivityToastUtil.showCustomActivityToast(b, "弹窗：" + this.G.getPopupName() + ", delay loading time 不支持超过1000ms, 有需求请联系 弹窗负责人", com.pushsdk.a.e, 17);
                    }
                    this.K = 1000;
                }
                PopupEntity popupEntity2 = this.G;
                int i2 = this.K;
                if (activity == null) {
                    a2 = "-10001";
                } else {
                    a2 = com.xunmeng.pinduoduo.popup.u.f.a(activity);
                }
                com.xunmeng.pinduoduo.popup.r.c.a(popupEntity2, i2, a2);
            }
            com.aimi.android.common.interfaces.c cVar = this.J;
            if (cVar != null) {
                com.xunmeng.pinduoduo.popup.r.c.b(this.G, com.xunmeng.pinduoduo.popup.u.f.e(cVar));
            }
            return true;
        }
    }

    @Override // com.xunmeng.pinduoduo.popup.highlayer.a.b
    public com.xunmeng.pinduoduo.popup.highlayer.a.b c(String str) {
        if (!ac.d(str)) {
            this.G.setModuleId(str);
        }
        return this;
    }

    @Override // com.xunmeng.pinduoduo.popup.highlayer.a.b
    @Deprecated
    public com.xunmeng.pinduoduo.popup.highlayer.a.b l() {
        return m();
    }

    @Override // com.xunmeng.pinduoduo.popup.highlayer.a.b
    @Deprecated
    public com.xunmeng.pinduoduo.popup.highlayer.a.b v(String str, Object obj) {
        if (!ac.d(str) && obj != null) {
            com.xunmeng.pinduoduo.aop_defensor.l.I(this.F, str, obj);
        }
        return this;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ void E(JSONObject jSONObject) {
    }

    @Override // com.xunmeng.pinduoduo.popup.highlayer.a.b
    public com.xunmeng.pinduoduo.popup.highlayer.a.b o(int i) {
        this.K = i;
        return this;
    }

    @Override // com.xunmeng.pinduoduo.popup.highlayer.a.b
    public com.xunmeng.pinduoduo.popup.highlayer.a.b r(com.xunmeng.pinduoduo.popup.highlayer.a.a aVar) {
        this.H = aVar;
        return this;
    }

    @Override // com.xunmeng.pinduoduo.popup.highlayer.a.b
    public com.xunmeng.pinduoduo.popup.highlayer.a.b s(e eVar) {
        this.I = eVar;
        return this;
    }

    @Override // com.xunmeng.pinduoduo.popup.highlayer.a.b
    public com.xunmeng.pinduoduo.popup.highlayer.a.b w(b.a aVar) {
        this.L = aVar;
        return this;
    }

    @Override // com.xunmeng.pinduoduo.popup.highlayer.a.b
    public com.xunmeng.pinduoduo.popup.highlayer.a.b x(com.aimi.android.common.interfaces.c cVar) {
        this.J = cVar;
        return this;
    }
}
