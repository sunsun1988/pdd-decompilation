package com.xunmeng.pinduoduo.app_default_home.floating;

import android.support.v4.app.Fragment;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.aimi.android.common.stat.EventStat;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.app_default_home.floating.d;
import com.xunmeng.pinduoduo.app_default_home.util.n;
import com.xunmeng.pinduoduo.basekit.util.JSONFormatUtils;
import com.xunmeng.pinduoduo.common.track.EventTrackSafetyUtils;
import com.xunmeng.pinduoduo.popup.base.PopupState;
import com.xunmeng.pinduoduo.popup.entity.PopupEntity;
import com.xunmeng.pinduoduo.popup.highlayer.model.ForwardModel;
import com.xunmeng.pinduoduo.popup.highlayer.model.ShowModel;
import com.xunmeng.pinduoduo.util.aa;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class PromotionFloatingViewTemplate extends com.xunmeng.pinduoduo.popup.template.app.a {
    private d floatingViewHost;

    private void forward(k kVar) {
        String str = kVar.page_url;
        PLog.logI("PddHome.PromotionFloatingViewTemplate", "url=" + str, "0");
        if (!TextUtils.isEmpty(str)) {
            HashMap hashMap = new HashMap();
            l.I(hashMap, "page_el_sn", "99680");
            l.I(hashMap, "page_section", "floating_window");
            l.I(hashMap, "content_id", kVar.id + com.pushsdk.a.d);
            l.I(hashMap, "jump_url", str);
            l.I(hashMap, "refer_content_id", kVar.id + com.pushsdk.a.d);
            if (kVar.i() != null) {
                com.xunmeng.pinduoduo.app_default_home.util.i.l(hashMap, n.c(kVar.i()));
            }
            EventTrackSafetyUtils.trackEvent(this.fragment, EventStat.Event.PROMOTION_OVERFLOW_CLICK, hashMap);
            ForwardModel forwardModel = new ForwardModel(str, hashMap);
            forwardModel.setStatExt(kVar.j());
            forward(forwardModel);
        }
    }

    public d getFloatingViewHost() {
        List<Fragment> fragments;
        if (this.floatingViewHost == null && (fragments = getFragment().getChildFragmentManager().getFragments()) != null) {
            Iterator V = l.V(fragments);
            while (true) {
                if (!V.hasNext()) {
                    break;
                }
                Fragment fragment = (Fragment) V.next();
                if (fragment instanceof d) {
                    this.floatingViewHost = (d) fragment;
                    break;
                }
            }
        }
        PLog.logI("PddHome.PromotionFloatingViewTemplate", "getFloatingViewHost host=" + this.floatingViewHost, "0");
        return this.floatingViewHost;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void lambda$onViewCreated$0$PromotionFloatingViewTemplate(k kVar) {
        if (kVar != null) {
            forward(kVar);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void lambda$onViewCreated$1$PromotionFloatingViewTemplate(Map map) {
        ShowModel showModel = new ShowModel();
        com.xunmeng.pinduoduo.app_default_home.util.i.l(showModel.statExt, map);
        show(showModel);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void lambda$onViewCreated$2$PromotionFloatingViewTemplate(View view) {
        if (!aa.a() && (this.dataEntity instanceof k)) {
            forward((k) this.dataEntity);
        }
    }

    @Override // com.xunmeng.pinduoduo.popup.template.app.a
    protected View onCreateView(ViewGroup viewGroup) {
        return LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.pdd_res_0x7f0c01c7, viewGroup, false);
    }

    @Override // com.xunmeng.pinduoduo.popup.template.base.a, com.xunmeng.pinduoduo.popup.base.c
    public void onPopupEntityUpdate(PopupEntity popupEntity) {
        setPopupEntity(popupEntity);
        d floatingViewHost = getFloatingViewHost();
        if (floatingViewHost != null) {
            k kVar = (k) JSONFormatUtils.fromJson(popupEntity.getData(), k.class);
            if (kVar != null) {
                if (kVar.checkValid()) {
                    floatingViewHost.H(kVar);
                    return;
                } else {
                    floatingViewHost.I();
                    return;
                }
            }
            floatingViewHost.I();
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.xunmeng.pinduoduo.popup.template.app.a
    public void onViewCreated(View view) {
        if (getFloatingViewHost() != null) {
            getFloatingViewHost().F(view, (k) this.dataEntity, new d.a(this) { // from class: com.xunmeng.pinduoduo.app_default_home.floating.b
                private final PromotionFloatingViewTemplate b;

                @Override // com.xunmeng.pinduoduo.app_default_home.floating.d.a
                public void a(Map map) {
                    this.b.lambda$onViewCreated$1$PromotionFloatingViewTemplate(map);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.b = this;
                }
            }, new android.support.v4.util.c(this) { // from class: com.xunmeng.pinduoduo.app_default_home.floating.a

                /* renamed from: a  reason: collision with root package name */
                private final PromotionFloatingViewTemplate f7213a;

                @Override // android.support.v4.util.c
                public void accept(Object obj) {
                    this.f7213a.lambda$onViewCreated$0$PromotionFloatingViewTemplate((k) obj);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f7213a = this;
                }
            });
        }
        if (view != null && !f.l()) {
            view.setOnClickListener(new View.OnClickListener(this) { // from class: com.xunmeng.pinduoduo.app_default_home.floating.c

                /* renamed from: a  reason: collision with root package name */
                private final PromotionFloatingViewTemplate f7214a;

                @Override // android.view.View.OnClickListener
                public void onClick(View view2) {
                    this.f7214a.lambda$onViewCreated$2$PromotionFloatingViewTemplate(view2);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f7214a = this;
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.xunmeng.pinduoduo.popup.template.base.a
    public void realDismiss() {
        d floatingViewHost = getFloatingViewHost();
        if (floatingViewHost != null) {
            floatingViewHost.I();
        }
        lambda$moveToState$2$AbstractPopupTemplate(PopupState.DISMISSED);
    }

    @Override // com.xunmeng.pinduoduo.popup.template.app.a
    public void setTemplateVisible(boolean z) {
        d floatingViewHost = getFloatingViewHost();
        if (floatingViewHost != null) {
            floatingViewHost.G(z);
        }
    }

    public PromotionFloatingViewTemplate(PopupEntity popupEntity) {
        super(popupEntity);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.xunmeng.pinduoduo.popup.template.base.a
    public boolean delayShow() {
        return true;
    }

    @Override // com.xunmeng.pinduoduo.popup.template.base.a
    public Class<? extends com.xunmeng.pinduoduo.interfaces.n> getSupportDataEntityClazz() {
        return k.class;
    }
}
