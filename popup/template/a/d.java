package com.xunmeng.pinduoduo.popup.template.a;

import android.os.Bundle;
import android.text.TextUtils;
import com.aimi.android.common.callback.ICommonCallBack;
import com.aimi.android.common.entity.ForwardProps;
import com.aimi.android.common.util.NavigatorHelper;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pdd_av_foundation.pddvideocapturekitapi.base.service.EditAndPublishJsService;
import com.xunmeng.pinduoduo.aop_defensor.k;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.base.fragment.BaseFragment;
import com.xunmeng.pinduoduo.popup.base.PopupState;
import com.xunmeng.pinduoduo.popup.entity.PopupEntity;
import com.xunmeng.pinduoduo.popup.template.base.i;
import com.xunmeng.pinduoduo.popup.template.base.n;
import com.xunmeng.router.Router;
import java.util.HashMap;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class d extends i implements com.xunmeng.pinduoduo.popup.k.a, n {
    private PopupEntity c;
    private String d;

    private boolean e() {
        return this.popupTemplateHost.b();
    }

    @Override // com.xunmeng.pinduoduo.popup.template.base.a, com.xunmeng.pinduoduo.popup.base.c
    public void load() {
        lambda$moveToState$2$AbstractPopupTemplate(PopupState.LOADING);
        if (!e()) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00074wV", "0");
            dismiss(-5);
            return;
        }
        ForwardProps forwardProps = new ForwardProps(this.templateId);
        forwardProps.setType("web");
        this.d = a.a();
        a.b(this.d, new ICommonCallBack(this) { // from class: com.xunmeng.pinduoduo.popup.template.a.e

            /* renamed from: a  reason: collision with root package name */
            private final d f19467a;

            @Override // com.aimi.android.common.callback.ICommonCallBack
            public void invoke(int i, Object obj) {
                this.f19467a.complete(i, (JSONObject) obj);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f19467a = this;
            }
        });
        HashMap hashMap = new HashMap();
        if (this.hostActivity instanceof com.aimi.android.common.interfaces.c) {
            hashMap.putAll(((com.aimi.android.common.interfaces.c) this.hostActivity).getPageContext());
        }
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("activity_style_", 1);
            jSONObject.put("render_id", this.c.getRenderId());
            jSONObject.put(BaseFragment.EXTRA_KEY_PUSH_URL, this.templateId);
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("complete", this.d);
            jSONObject2.put("stat_data", this.c.getStatData());
            if (hashMap.containsKey("page_sn")) {
                jSONObject2.put("page_sn", l.L(hashMap, "page_sn"));
            }
            String data = this.c.getData();
            if (!TextUtils.isEmpty(data)) {
                jSONObject2.put(EditAndPublishJsService.LEGO_REQUEST_NAME_DATA, data);
                try {
                    jSONObject2.put("result", k.a(data));
                } catch (JSONException unused) {
                    Logger.logE(com.pushsdk.a.d, "\u0005\u00074wX\u0005\u0007%s", "0", data);
                }
            }
            jSONObject.put("extra", jSONObject2);
            jSONObject.put("POPUP_ID", getId());
        } catch (JSONException unused2) {
        }
        forwardProps.setProps(jSONObject.toString());
        forwardProps.setType("uni_popup");
        Bundle bundle = new Bundle();
        bundle.putSerializable(BaseFragment.EXTRA_KEY_PROPS, forwardProps);
        bundle.putSerializable(BaseFragment.EXTRA_KEY_REFERER, hashMap);
        bundle.putSerializable("support_transition_animation_in_mask_activity", true);
        Router.build("NewPageMaskActivity").with(bundle).anim(0, 0).go(this.hostActivity);
        super.load();
    }

    @Override // com.xunmeng.pinduoduo.popup.template.base.a
    public boolean show() {
        Logger.logV("Popup.AbstractPopupTemplate", "show", "0");
        hideLoading();
        lambda$moveToState$2$AbstractPopupTemplate(PopupState.IMPRN);
        return true;
    }

    public d(PopupEntity popupEntity) {
        super(popupEntity);
        this.c = popupEntity;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void a() {
        NavigatorHelper.a().c(this.d);
    }

    @Override // com.xunmeng.pinduoduo.popup.template.base.a
    public void hideLoading() {
        super.hideLoading();
        if (this.templateDelegate != null) {
            this.templateDelegate.c();
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.xunmeng.pinduoduo.popup.template.base.a
    public void onDestroy() {
        super.onDestroy();
        com.xunmeng.pinduoduo.operation.a.b.a().post("H5PopupTemplate#onDestroy", new Runnable(this) { // from class: com.xunmeng.pinduoduo.popup.template.a.f

            /* renamed from: a  reason: collision with root package name */
            private final d f19468a;

            @Override // java.lang.Runnable
            public void run() {
                this.f19468a.a();
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f19468a = this;
            }
        });
    }

    @Override // com.xunmeng.pinduoduo.popup.template.base.a
    public void showLoading() {
        super.showLoading();
        if (this.templateDelegate != null) {
            this.templateDelegate.b();
        }
    }

    @Override // com.xunmeng.pinduoduo.popup.template.base.a
    public Class<? extends com.xunmeng.pinduoduo.interfaces.n> getSupportDataEntityClazz() {
        return null;
    }
}
