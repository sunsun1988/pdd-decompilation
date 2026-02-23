package com.xunmeng.pinduoduo.popup.highlayer;

import com.xunmeng.pinduoduo.popup.base.PopupState;
import com.xunmeng.pinduoduo.popup.entity.PopupEntity;
import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public interface a {
    void addHighLayerListener(e eVar);

    void dismiss();

    void dismiss(int i);

    Object getCompleteResult();

    String getId();

    PopupEntity getPopupEntity();

    PopupState getPopupState();

    boolean getUserVisibleHint();

    boolean onBackPressed();

    void removeHighLayerListener(e eVar);

    void sendNotification(String str, JSONObject jSONObject);

    void setUserVisibleHint(boolean z);

    void setVisibility(boolean z);
}
