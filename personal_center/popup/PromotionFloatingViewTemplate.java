package com.xunmeng.pinduoduo.personal_center.popup;

import android.view.View;
import android.view.ViewGroup;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.aop_defensor.k;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.basekit.util.JSONFormatUtils;
import com.xunmeng.pinduoduo.interfaces.n;
import com.xunmeng.pinduoduo.personal_center.PersonalFragment;
import com.xunmeng.pinduoduo.personal_center.util.e;
import com.xunmeng.pinduoduo.popup.entity.PopupEntity;
import com.xunmeng.pinduoduo.popup.highlayer.model.ForwardModel;
import java.util.HashMap;
import org.json.JSONException;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class PromotionFloatingViewTemplate extends com.xunmeng.pinduoduo.popup.template.app.a {
    public String mContentId;
    private String mLastEntityData;

    private void bindData(final b bVar) {
        Logger.logI(com.pushsdk.a.d, "\u0005\u00074lX", "0");
        if (this.fragment instanceof PersonalFragment) {
            ((PersonalFragment) this.fragment).E(this.view, bVar, new Runnable() { // from class: com.xunmeng.pinduoduo.personal_center.popup.PromotionFloatingViewTemplate.1
                @Override // java.lang.Runnable
                public void run() {
                    PromotionFloatingViewTemplate.this.show();
                }
            });
            this.view.setOnClickListener(new View.OnClickListener() { // from class: com.xunmeng.pinduoduo.personal_center.popup.PromotionFloatingViewTemplate.2
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    if (bVar.d != null) {
                        HashMap hashMap = new HashMap(2);
                        l.I(hashMap, "refer_content_id", PromotionFloatingViewTemplate.this.mContentId);
                        PromotionFloatingViewTemplate.this.forward(new ForwardModel(bVar.d, hashMap));
                    }
                }
            });
        }
    }

    @Override // com.xunmeng.pinduoduo.popup.template.app.a
    protected View onCreateView(ViewGroup viewGroup) {
        Logger.logI("Personal.PromotionFloatingViewTemplate", "onCreateView, fragment: " + this.fragment + " ," + this.dataEntity + " ,content_id " + this.mContentId, "0");
        if (this.fragment instanceof PersonalFragment) {
            return ((PersonalFragment) this.fragment).i();
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.xunmeng.pinduoduo.popup.template.app.a
    public void onViewCreated(View view) {
        if (view == null) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00074lW", "0");
            dismiss();
            return;
        }
        bindData((b) this.dataEntity);
    }

    public PromotionFloatingViewTemplate(PopupEntity popupEntity) {
        super(popupEntity);
        if (popupEntity != null) {
            this.mLastEntityData = popupEntity.getData();
            try {
                this.mContentId = k.a(popupEntity.getStatData()).optString("content_id");
            } catch (JSONException e) {
                Logger.i("Personal.PromotionFloatingViewTemplate", e);
            }
        }
    }

    @Override // com.xunmeng.pinduoduo.popup.template.base.a, com.xunmeng.pinduoduo.popup.base.c
    public void onPopupEntityUpdate(PopupEntity popupEntity) {
        b bVar;
        setPopupEntity(popupEntity);
        String data = popupEntity.getData();
        Logger.logI("Personal.PromotionFloatingViewTemplate", "onPopupEntityUpdate data: " + data, "0");
        if (data != null && !l.R(data, this.mLastEntityData) && (bVar = (b) JSONFormatUtils.fromJson(data, b.class)) != null) {
            bindData(bVar);
        }
        this.mLastEntityData = data;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.xunmeng.pinduoduo.popup.template.base.a
    public void realDismiss(int i) {
        if (e.z() && isDisplaying() && (this.fragment instanceof PersonalFragment)) {
            ((PersonalFragment) this.fragment).F();
        }
        super.realDismiss(i);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.xunmeng.pinduoduo.popup.template.base.a
    public boolean delayShow() {
        return true;
    }

    @Override // com.xunmeng.pinduoduo.popup.template.base.a
    public Class<? extends n> getSupportDataEntityClazz() {
        return b.class;
    }
}
