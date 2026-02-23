package com.xunmeng.pinduoduo.popup.base;

import com.aimi.android.common.callback.ICommonCallBack;
import com.xunmeng.pinduoduo.interfaces.n;
import com.xunmeng.pinduoduo.popup.entity.PopupEntity;
import com.xunmeng.pinduoduo.popup.highlayer.model.CompleteModel;
import com.xunmeng.pinduoduo.popup.highlayer.model.ShowModel;
import com.xunmeng.pinduoduo.popup.template.base.k;
import com.xunmeng.pinduoduo.popup.template.base.l;
import com.xunmeng.pinduoduo.popup.view.UniPopupRoot;
import java.util.Map;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public interface c {
    void addTemplateListener(l lVar);

    void build(com.xunmeng.pinduoduo.popup.i.e eVar, PopupEntity popupEntity, n nVar);

    void dismiss(int i);

    void dismissWithError(int i, String str);

    int getBackPressConsumedTimes();

    CompleteModel getCompleteModel();

    Object getCompleteResult();

    Object getExtraData(String str);

    Map<String, String> getHostPageContext();

    String getId();

    String getPageSn();

    k getParentTemplate();

    com.xunmeng.pinduoduo.popup.container.b getPopLayer();

    PopupEntity getPopupEntity();

    UniPopupRoot getPopupRoot();

    PopupState getPopupState();

    PopupTemplateConfig getPopupTemplateConfig();

    com.xunmeng.pinduoduo.popup.i.e getPopupTemplateHost();

    ShowModel getShowModel();

    boolean isDisplaying();

    boolean isImpring();

    boolean isLoading();

    boolean isShowingLoadingUi();

    void load();

    boolean onBackPressed();

    void onPopupEntityUpdate(PopupEntity popupEntity);

    void removeTemplateListener(l lVar);

    void setBackgroundColor(int i);

    void setCompleteCallback(ICommonCallBack iCommonCallBack);

    void setCoordinatorVisibility(boolean z);

    void setExtraData(String str, Object obj);

    void setParentTemplate(c cVar);

    void setPopupTemplateConfig(PopupTemplateConfig popupTemplateConfig);

    void setTemplateDelegate(h hVar);

    void updateTemplateHost(com.xunmeng.pinduoduo.popup.i.e eVar);
}
