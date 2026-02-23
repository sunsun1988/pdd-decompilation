package com.xunmeng.pinduoduo.popup.highlayer;

import android.graphics.Rect;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.popup.base.FrameF;
import com.xunmeng.pinduoduo.popup.entity.PopupEntity;
import com.xunmeng.pinduoduo.popup.highlayer.model.CompleteModel;
import com.xunmeng.pinduoduo.popup.highlayer.model.ForwardModel;
import com.xunmeng.pinduoduo.popup.highlayer.model.IndexModel;
import com.xunmeng.pinduoduo.popup.highlayer.model.PopupDataModel;
import com.xunmeng.pinduoduo.popup.highlayer.model.ShowOptions;
import com.xunmeng.pinduoduo.popup.highlayer.model.ViewInfoModel;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class h implements b {
    private PopupDataModel x = new PopupDataModel();

    @Override // com.xunmeng.pinduoduo.popup.highlayer.b
    public boolean a() {
        return b(new ShowOptions());
    }

    @Override // com.xunmeng.pinduoduo.popup.highlayer.b
    public boolean b(ShowOptions showOptions) {
        Logger.logE(com.pushsdk.a.d, "\u0005\u00074tn", "0");
        return false;
    }

    @Override // com.xunmeng.pinduoduo.popup.highlayer.b
    public Map<String, String> i() {
        return new HashMap();
    }

    @Override // com.xunmeng.pinduoduo.popup.highlayer.b
    public IndexModel j() {
        return new IndexModel();
    }

    @Override // com.xunmeng.pinduoduo.popup.highlayer.b
    public com.xunmeng.pinduoduo.popup.base.c u() {
        return new com.xunmeng.pinduoduo.popup.template.base.a(new PopupEntity()) { // from class: com.xunmeng.pinduoduo.popup.highlayer.h.1
            @Override // com.xunmeng.pinduoduo.popup.template.base.a
            public Class<? extends com.xunmeng.pinduoduo.interfaces.n> getSupportDataEntityClazz() {
                return null;
            }
        };
    }

    @Override // com.xunmeng.pinduoduo.popup.highlayer.b
    public void c(float f) {
    }

    @Override // com.xunmeng.pinduoduo.popup.highlayer.b
    public void e(PopupDataModel popupDataModel) {
        this.x = popupDataModel;
    }

    @Override // com.xunmeng.pinduoduo.popup.highlayer.b
    public void f(JSONObject jSONObject) {
    }

    @Override // com.xunmeng.pinduoduo.popup.highlayer.b
    public void g(CompleteModel completeModel) {
    }

    @Override // com.xunmeng.pinduoduo.popup.highlayer.b
    public ViewInfoModel k(String str) {
        return null;
    }

    @Override // com.xunmeng.pinduoduo.popup.highlayer.b
    public void l(ForwardModel forwardModel) {
    }

    @Override // com.xunmeng.pinduoduo.popup.highlayer.b
    public void m(Rect rect) {
    }

    @Override // com.xunmeng.pinduoduo.popup.highlayer.b
    public boolean n(List<FrameF> list) {
        return false;
    }

    @Override // com.xunmeng.pinduoduo.popup.highlayer.b
    public void o(com.xunmeng.pinduoduo.popup.highlayer.b.a aVar) {
    }

    @Override // com.xunmeng.pinduoduo.popup.highlayer.b
    public void q(com.xunmeng.pinduoduo.popup.highlayer.b.b bVar) {
    }

    @Override // com.xunmeng.pinduoduo.popup.highlayer.b
    public void s(Map<String, String> map) {
    }

    @Override // com.xunmeng.pinduoduo.popup.highlayer.b
    public void t(Map<String, String> map) {
    }

    @Override // com.xunmeng.pinduoduo.popup.highlayer.b
    public Object w(String str) {
        return null;
    }

    @Override // com.xunmeng.pinduoduo.popup.highlayer.b
    public void h(int i, String str) {
    }

    @Override // com.xunmeng.pinduoduo.popup.highlayer.b
    public void v(String str, Object obj) {
    }

    @Override // com.xunmeng.pinduoduo.popup.highlayer.b
    public PopupDataModel d() {
        return this.x;
    }

    @Override // com.xunmeng.pinduoduo.popup.highlayer.b
    public void p() {
    }

    @Override // com.xunmeng.pinduoduo.popup.highlayer.b
    public void r() {
    }
}
