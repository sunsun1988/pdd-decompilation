package com.xunmeng.pinduoduo.popup.local;

import android.app.Activity;
import android.net.Uri;
import android.support.v4.app.Fragment;
import android.support.v4.app.FragmentManager;
import android.text.TextUtils;
import android.view.ViewGroup;
import com.aimi.android.common.util.ActivityToastUtil;
import com.aimi.android.common.util.ToastUtil;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.aop_defensor.i;
import com.xunmeng.pinduoduo.aop_defensor.p;
import com.xunmeng.pinduoduo.basekit.util.StringUtil;
import com.xunmeng.pinduoduo.basekit.util.TimeStamp;
import com.xunmeng.pinduoduo.popup.base.PopupState;
import com.xunmeng.pinduoduo.popup.entity.PopupEntity;
import com.xunmeng.pinduoduo.popup.entity.control.ControlModel;
import com.xunmeng.pinduoduo.popup.entity.control.H5Control;
import com.xunmeng.pinduoduo.popup.entity.control.LegoControl;
import com.xunmeng.pinduoduo.popup.highlayer.model.ForwardModel;
import com.xunmeng.pinduoduo.popup.i.d;
import com.xunmeng.pinduoduo.popup.i.e;
import com.xunmeng.pinduoduo.popup.i.g;
import com.xunmeng.pinduoduo.popup.j;
import com.xunmeng.pinduoduo.popup.r.f;
import com.xunmeng.pinduoduo.popup.template.base.l;
import com.xunmeng.pinduoduo.popup.template.base.m;
import com.xunmeng.pinduoduo.util.ImString;
import com.xunmeng.pinduoduo.util.ac;
import com.xunmeng.router.Router;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.UUID;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class c implements b {
    public List<com.xunmeng.pinduoduo.popup.base.c> f = new ArrayList();
    private l g = new l() { // from class: com.xunmeng.pinduoduo.popup.local.c.2
        @Override // com.xunmeng.pinduoduo.popup.template.base.l
        public void b(com.xunmeng.pinduoduo.popup.base.c cVar, ForwardModel forwardModel) {
            PopupEntity popupEntity = cVar.getPopupEntity();
            com.xunmeng.pinduoduo.popup.l.a q = j.q();
            q.c("关闭", cVar, "弹窗[" + popupEntity.getPopupName() + "], 确认按钮点击, 弹窗结束");
            f.j(popupEntity, forwardModel);
        }

        @Override // com.xunmeng.pinduoduo.popup.template.base.l
        public void c(com.xunmeng.pinduoduo.popup.base.c cVar, int i) {
            PopupEntity popupEntity = cVar.getPopupEntity();
            com.xunmeng.pinduoduo.popup.l.a q = j.q();
            q.c("关闭", cVar, "弹窗[" + popupEntity.getPopupName() + "], 关闭按钮点击, 弹窗结束");
            f.i(popupEntity, i);
        }

        @Override // com.xunmeng.pinduoduo.popup.template.base.l
        public void d(com.xunmeng.pinduoduo.popup.base.c cVar, boolean z, int i) {
            PopupEntity popupEntity = cVar.getPopupEntity();
            j.t().a(popupEntity, z, i);
            com.xunmeng.pinduoduo.popup.l.a q = j.q();
            q.c("关闭", cVar, "弹窗[" + popupEntity.getPopupName() + "], 关闭, 关闭类型 = " + i + " 弹窗结束");
        }

        @Override // com.xunmeng.pinduoduo.popup.template.base.l
        public void f(com.xunmeng.pinduoduo.popup.base.c cVar, int i, String str) {
            PopupEntity popupEntity = cVar.getPopupEntity();
            com.xunmeng.pinduoduo.popup.l.a q = j.q();
            q.c("加载失败", cVar, "弹窗[" + popupEntity.getPopupName() + "], 渲染失败, ErrorCode: " + i + ", ErrorMsg: " + str);
            if (com.xunmeng.pinduoduo.popup.base.b.a(i) && popupEntity.getBlockLoading() != 0 && popupEntity.getDisplayType() == 0) {
                ToastUtil.showCustomToast(ImString.get(R.string.app_popup_network_timeout));
            }
            f.f(popupEntity, str);
        }

        @Override // com.xunmeng.pinduoduo.popup.template.base.l
        public void g(com.xunmeng.pinduoduo.popup.base.c cVar, PopupState popupState, PopupState popupState2) {
            PopupEntity popupEntity = cVar.getPopupEntity();
            com.xunmeng.pinduoduo.popup.l.a q = j.q();
            String name = popupState2.getName();
            q.c(name, cVar, "弹窗[" + popupEntity.getPopupName() + "], 生命周期状态迁移 " + popupState.getName() + " -> " + popupState2.getName());
            int i = AnonymousClass3.f19452a[popupState2.ordinal()];
            if (i != 1) {
                if (i != 2) {
                    if (i == 3) {
                        c.this.f.remove(cVar);
                        return;
                    }
                    return;
                }
                popupEntity.getPopupSession().c().a("TEMPLATE_IMPR");
                j.j().b(popupEntity);
                popupEntity.markImpr();
                f.g(popupEntity);
                return;
            }
            popupEntity.markLoad();
            f.c(cVar);
            c.this.f.add(cVar);
        }

        @Override // com.xunmeng.pinduoduo.popup.template.base.l
        public void i(com.xunmeng.pinduoduo.popup.base.c cVar, String str, String str2) {
            m.h(this, cVar, str, str2);
        }

        @Override // com.xunmeng.pinduoduo.popup.template.base.l
        public void h(com.xunmeng.pinduoduo.popup.base.c cVar) {
            m.f(this, cVar);
        }

        @Override // com.xunmeng.pinduoduo.popup.template.base.l
        public void e(com.xunmeng.pinduoduo.popup.base.c cVar, boolean z) {
            m.c(this, cVar, z);
        }
    };

    @Override // com.xunmeng.pinduoduo.popup.local.b
    public com.xunmeng.pinduoduo.popup.highlayer.a b(Fragment fragment, HighLayerData highLayerData) {
        String str = com.pushsdk.a.d;
        if (fragment != null && fragment.getActivity() != null && fragment.getView() != null && !fragment.getActivity().isFinishing() && fragment.isAdded()) {
            PopupEntity popupEntity = new PopupEntity();
            popupEntity.setTemplateId(highLayerData.getUrl());
            popupEntity.setDisplayType(highLayerData.getDisplayType());
            popupEntity.setPriority(highLayerData.getPriority());
            popupEntity.setData(highLayerData.getData());
            popupEntity.setStatData(highLayerData.getStatData());
            popupEntity.setOccasion(highLayerData.getOccasion());
            popupEntity.setBlockLoading(highLayerData.getBlockLoading());
            if (!TextUtils.isEmpty(highLayerData.getName())) {
                str = highLayerData.getName();
            }
            popupEntity.setModuleId(str);
            popupEntity.setRenderId(highLayerData.getRenderId());
            popupEntity.setControlModel(highLayerData.getControlModel());
            m(highLayerData, popupEntity);
            h(popupEntity, fragment.getActivity());
            if (popupEntity.getRenderId() == 8) {
                l(popupEntity);
            }
            com.xunmeng.pinduoduo.popup.base.c i = i(popupEntity, new d(fragment), highLayerData);
            if (i instanceof com.xunmeng.pinduoduo.popup.highlayer.a) {
                i.setCompleteCallback(highLayerData.getCompleteCallback());
                return (com.xunmeng.pinduoduo.popup.highlayer.a) i;
            }
            return null;
        }
        Logger.logE(com.pushsdk.a.d, "\u0005\u00074uE", "0");
        return null;
    }

    @Override // com.xunmeng.pinduoduo.popup.local.b
    public com.xunmeng.pinduoduo.popup.highlayer.a c(Activity activity, ViewGroup viewGroup, FragmentManager fragmentManager, HighLayerData highLayerData) {
        String str = com.pushsdk.a.d;
        if (activity != null && !activity.isFinishing() && viewGroup != null && fragmentManager != null) {
            PopupEntity popupEntity = new PopupEntity();
            popupEntity.setTemplateId(highLayerData.getUrl());
            popupEntity.setDisplayType(highLayerData.getDisplayType());
            popupEntity.setPriority(highLayerData.getPriority());
            popupEntity.setData(highLayerData.getData());
            popupEntity.setStatData(highLayerData.getStatData());
            popupEntity.setOccasion(highLayerData.getOccasion());
            popupEntity.setBlockLoading(highLayerData.getBlockLoading());
            if (!TextUtils.isEmpty(highLayerData.getName())) {
                str = highLayerData.getName();
            }
            popupEntity.setModuleId(str);
            popupEntity.setRenderId(highLayerData.getRenderId());
            popupEntity.setControlModel(highLayerData.getControlModel());
            m(highLayerData, popupEntity);
            h(popupEntity, activity);
            if (popupEntity.getRenderId() == 8) {
                l(popupEntity);
            }
            com.xunmeng.pinduoduo.popup.base.c i = i(popupEntity, new g(activity, viewGroup, fragmentManager), highLayerData);
            if (i instanceof com.xunmeng.pinduoduo.popup.highlayer.a) {
                i.setCompleteCallback(highLayerData.getCompleteCallback());
                return (com.xunmeng.pinduoduo.popup.highlayer.a) i;
            }
            return null;
        }
        Logger.logE(com.pushsdk.a.d, "\u0005\u00074uE", "0");
        return null;
    }

    @Override // com.xunmeng.pinduoduo.popup.local.b
    public com.xunmeng.pinduoduo.popup.k.a d(Activity activity, a aVar) {
        String str = com.pushsdk.a.d;
        if (activity != null && !activity.isFinishing()) {
            PopupEntity popupEntity = new PopupEntity();
            popupEntity.setTemplateId(aVar.getUrl());
            popupEntity.setPriority(aVar.getPriority());
            popupEntity.setData(aVar.getData());
            popupEntity.setStatData(aVar.getStatData());
            popupEntity.setOccasion(aVar.getOccasion());
            popupEntity.setBlockLoading(aVar.getBlockLoading());
            popupEntity.setRenderId(0);
            popupEntity.setDisplayType(0);
            if (!TextUtils.isEmpty(aVar.getName())) {
                str = aVar.getName();
            }
            popupEntity.setModuleId(str);
            h(popupEntity, activity);
            com.xunmeng.pinduoduo.popup.base.c i = i(popupEntity, new com.xunmeng.pinduoduo.popup.i.b(activity), aVar);
            if (i instanceof com.xunmeng.pinduoduo.popup.k.a) {
                i.setCompleteCallback(aVar.getCompleteCallback());
                return (com.xunmeng.pinduoduo.popup.k.a) i;
            }
            return null;
        }
        Logger.logE(com.pushsdk.a.d, "\u0005\u00074uE", "0");
        return null;
    }

    /* compiled from: Pdd */
    /* renamed from: com.xunmeng.pinduoduo.popup.local.c$3  reason: invalid class name */
    /* loaded from: classes5.dex */
    static /* synthetic */ class AnonymousClass3 {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f19452a;

        static {
            int[] iArr = new int[PopupState.values().length];
            f19452a = iArr;
            try {
                iArr[PopupState.LOADING.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f19452a[PopupState.IMPRN.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f19452a[PopupState.DISMISSED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    private String j(Activity activity) {
        if (activity instanceof com.aimi.android.common.interfaces.c) {
            return (String) com.xunmeng.pinduoduo.aop_defensor.l.h(((com.aimi.android.common.interfaces.c) activity).getPageContext(), "page_sn");
        }
        return com.pushsdk.a.d;
    }

    private void m(HighLayerData highLayerData, PopupEntity popupEntity) {
        if (highLayerData != null && popupEntity != null) {
            ControlModel controlModel = popupEntity.getControlModel();
            if (controlModel == null) {
                controlModel = new ControlModel();
                popupEntity.setControlModel(controlModel);
            }
            H5Control h5Control = controlModel.getH5Control();
            if (h5Control == null) {
                h5Control = new H5Control();
                controlModel.setH5Control(h5Control);
            }
            LegoControl legoControl = controlModel.getLegoControl();
            if (legoControl == null) {
                legoControl = new LegoControl();
                controlModel.setLegoControl(legoControl);
            }
            if (!ac.d(highLayerData.getFirstScreenTemplate())) {
                int renderId = highLayerData.getRenderId();
                if (renderId != 4) {
                    if (renderId == 8 && ac.d(legoControl.getFsTemplate())) {
                        legoControl.setFsTemplate(highLayerData.getFirstScreenTemplate());
                    }
                } else if (ac.d(h5Control.getFsTemplate())) {
                    h5Control.setFsTemplate(highLayerData.getFirstScreenTemplate());
                }
            }
        }
    }

    @Override // com.xunmeng.pinduoduo.popup.local.b
    public com.xunmeng.pinduoduo.popup.highlayer.a a(Activity activity, HighLayerData highLayerData) {
        String str = com.pushsdk.a.d;
        if (activity != null && !activity.isFinishing()) {
            if (highLayerData.getFullscreenControl().isActivityWindow() && !com.xunmeng.pinduoduo.aa.a.a().d()) {
                Logger.logE(com.pushsdk.a.d, "\u0005\u00074uF", "0");
                return null;
            }
            PopupEntity popupEntity = new PopupEntity();
            popupEntity.setTemplateId(highLayerData.getUrl());
            popupEntity.setDisplayType(highLayerData.getDisplayType());
            popupEntity.setPriority(highLayerData.getPriority());
            popupEntity.setData(highLayerData.getData());
            popupEntity.setStatData(highLayerData.getStatData());
            popupEntity.setOccasion(highLayerData.getOccasion());
            popupEntity.setBlockLoading(highLayerData.getBlockLoading());
            if (!TextUtils.isEmpty(highLayerData.getName())) {
                str = highLayerData.getName();
            }
            popupEntity.setModuleId(str);
            popupEntity.setRenderId(highLayerData.getRenderId());
            popupEntity.setControlModel(highLayerData.getControlModel());
            m(highLayerData, popupEntity);
            h(popupEntity, activity);
            if (popupEntity.getRenderId() == 8) {
                l(popupEntity);
            }
            com.xunmeng.pinduoduo.popup.base.c i = i(popupEntity, new com.xunmeng.pinduoduo.popup.i.b(activity), highLayerData);
            if (!(i instanceof com.xunmeng.pinduoduo.popup.highlayer.a)) {
                return null;
            }
            i.setCompleteCallback(highLayerData.getCompleteCallback());
            return (com.xunmeng.pinduoduo.popup.highlayer.a) i;
        }
        Logger.logE(com.pushsdk.a.d, "\u0005\u00074uE", "0");
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x00a4 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:28:0x00a5  */
    @Override // com.xunmeng.pinduoduo.popup.local.b
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public com.xunmeng.pinduoduo.popup.v.a e(android.app.Activity r10, java.lang.Class<? extends com.xunmeng.pinduoduo.popup.template.app.a> r11, com.xunmeng.pinduoduo.popup.local.NativePopupData r12) {
        /*
            Method dump skipped, instructions count: 321
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xunmeng.pinduoduo.popup.local.c.e(android.app.Activity, java.lang.Class, com.xunmeng.pinduoduo.popup.local.NativePopupData):com.xunmeng.pinduoduo.popup.v.a");
    }

    public c() {
        com.xunmeng.pinduoduo.aa.a.a().f(new com.xunmeng.pinduoduo.aa.b() { // from class: com.xunmeng.pinduoduo.popup.local.c.1
            @Override // com.xunmeng.pinduoduo.aa.b, com.xunmeng.pinduoduo.a.b, android.app.Application.ActivityLifecycleCallbacks
            public void onActivityDestroyed(Activity activity) {
                super.onActivityDestroyed(activity);
                Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(c.this.f);
                if (V.hasNext() && ((com.xunmeng.pinduoduo.popup.base.c) V.next()).getPopupTemplateHost().getActivity() == activity) {
                    V.remove();
                }
            }
        });
    }

    private void h(PopupEntity popupEntity, Activity activity) {
        popupEntity.setId(StringUtil.get32UUID());
        popupEntity.setGlobalId(-1L);
        popupEntity.setDisplay(1);
        popupEntity.setStartTime(0L);
        popupEntity.setSource(1);
        popupEntity.setPageSn(j(activity));
        popupEntity.setReqLogId(k());
        popupEntity.setEndTime(p.c(TimeStamp.getRealLocalTime()) + 100000);
        popupEntity.setPopupSession(new com.xunmeng.pinduoduo.popup.p.b());
    }

    private com.xunmeng.pinduoduo.popup.base.c i(PopupEntity popupEntity, e eVar, PopupData popupData) {
        if (popupEntity.getRenderId() == 8 && com.aimi.android.common.build.a.q) {
            Logger.logE(com.pushsdk.a.d, "\u0005\u00074vS", "0");
            return null;
        }
        com.xunmeng.pinduoduo.popup.base.c b = ((com.xunmeng.pinduoduo.popup.template.b.a) Router.build("POPUP_TEMPLATE_FACTORY").getGlobalService(com.xunmeng.pinduoduo.popup.template.b.a.class)).b(eVar, popupEntity);
        if (b == null) {
            return null;
        }
        if (popupData.getDelayLoadingUiTime() > 1000) {
            if (com.xunmeng.pinduoduo.operation.a.a.f18618a) {
                Activity activity = eVar.getActivity();
                ActivityToastUtil.showCustomActivityToast(activity, "弹窗：" + popupData.getName() + ", delay loading time 不支持超过1000ms, 有需求请联系 弹窗负责人", com.pushsdk.a.e, 17);
            }
            popupData.setDelayLoadingUiTime(1000);
        }
        if (popupData.getDelayLoadingUiTime() > 0) {
            com.xunmeng.pinduoduo.popup.r.c.a(b.getPopupEntity(), popupData.getDelayLoadingUiTime(), com.xunmeng.pinduoduo.popup.u.f.a(eVar.getActivity()));
            if (b.getPopupTemplateConfig().delayLoadingUiTime == null) {
                b.getPopupTemplateConfig().delayLoadingUiTime = Integer.valueOf(popupData.getDelayLoadingUiTime());
            }
        }
        b.addTemplateListener(this.g);
        com.xunmeng.pinduoduo.popup.l.a q = j.q();
        q.b("拉起", popupEntity, "本地拉起弹窗 [" + popupEntity.getPopupName() + "]");
        popupEntity.getPopupSession().c().a("TEMPLATE_LOAD");
        b.load();
        return b;
    }

    private String k() {
        String b = i.b(UUID.randomUUID().toString(), 0, 4);
        return "local-" + b;
    }

    private void l(PopupEntity popupEntity) {
        String templateId = popupEntity.getTemplateId();
        if (ac.d(templateId)) {
            return;
        }
        try {
            Uri parse = Uri.parse(templateId);
            if (parse.isHierarchical() && parse.getPath().endsWith(".lego")) {
                popupEntity.setTemplateId(com.xunmeng.pinduoduo.lego.service.b.a.a("pdd_lego_v8_container.html").g(templateId).f("5.0.0").h());
            }
        } catch (Exception unused) {
            Logger.logE(com.pushsdk.a.d, "\u0005\u00074vW\u0005\u0007%s", "0", popupEntity.getTemplateId());
        }
    }
}
