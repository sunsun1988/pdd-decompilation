package com.xunmeng.pinduoduo.popup.template.app.toast;

import android.view.View;
import android.view.ViewGroup;
import com.aimi.android.common.util.ToastUtil;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.interfaces.n;
import com.xunmeng.pinduoduo.popup.entity.PopupEntity;
import com.xunmeng.pinduoduo.popup.template.app.a;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class ToastPopupTemplate extends a {
    public static int GRAVITY_BOTTOM = 81;
    public static int GRAVITY_CENTER = 17;
    public static int GRAVITY_TOP = 48;
    private int graivty;
    private int toastDuration;
    private int toastLocation;
    private String toastText;

    @Override // com.xunmeng.pinduoduo.popup.template.app.a
    protected View onCreateView(ViewGroup viewGroup) {
        ToastPopupDataEntity toastPopupDataEntity = (ToastPopupDataEntity) this.dataEntity;
        this.toastText = toastPopupDataEntity.getToastText();
        this.toastLocation = toastPopupDataEntity.getLocation();
        this.toastDuration = toastPopupDataEntity.getTime();
        return new View(this.hostActivity);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.xunmeng.pinduoduo.popup.template.base.a
    public void onImpr() {
        super.onImpr();
        if (ToastPopupDataEntity.LOCATION_BOTTOM == this.toastLocation) {
            this.graivty = GRAVITY_BOTTOM;
        } else if (ToastPopupDataEntity.LOCATION_TOP == this.toastLocation) {
            this.graivty = GRAVITY_TOP;
        } else {
            this.graivty = GRAVITY_CENTER;
        }
        if (ToastPopupDataEntity.DURATION_LONG != this.toastDuration) {
            this.toastDuration = ToastPopupDataEntity.DURATION_SHORT;
        }
        Logger.logI(com.pushsdk.a.d, "\u0005\u00074wH\u0005\u0007%s\u0005\u0007%s\u0005\u0007%s", "0", Integer.valueOf(this.toastDuration), Integer.valueOf(this.toastLocation), this.toastText);
        ToastUtil.showCustomToast(this.toastText, this.graivty, this.toastDuration);
        dismiss(true);
    }

    public ToastPopupTemplate(PopupEntity popupEntity) {
        super(popupEntity);
    }

    @Override // com.xunmeng.pinduoduo.popup.template.base.a
    public Class<? extends n> getSupportDataEntityClazz() {
        return ToastPopupDataEntity.class;
    }

    @Override // com.xunmeng.pinduoduo.popup.template.app.a, com.xunmeng.pinduoduo.popup.template.base.a, com.xunmeng.pinduoduo.popup.base.c
    public void load() {
        super.load();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.xunmeng.pinduoduo.popup.template.base.a
    public void onDestroy() {
        super.onDestroy();
    }
}
