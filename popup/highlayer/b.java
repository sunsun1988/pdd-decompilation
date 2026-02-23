package com.xunmeng.pinduoduo.popup.highlayer;

import android.graphics.Rect;
import com.xunmeng.pinduoduo.popup.base.FrameF;
import com.xunmeng.pinduoduo.popup.highlayer.model.CompleteModel;
import com.xunmeng.pinduoduo.popup.highlayer.model.ForwardModel;
import com.xunmeng.pinduoduo.popup.highlayer.model.IndexModel;
import com.xunmeng.pinduoduo.popup.highlayer.model.PopupDataModel;
import com.xunmeng.pinduoduo.popup.highlayer.model.ShowOptions;
import com.xunmeng.pinduoduo.popup.highlayer.model.ViewInfoModel;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public interface b {
    boolean a();

    boolean b(ShowOptions showOptions);

    void c(float f);

    PopupDataModel d();

    void e(PopupDataModel popupDataModel);

    void f(JSONObject jSONObject);

    void g(CompleteModel completeModel);

    void h(int i, String str);

    Map<String, String> i();

    IndexModel j();

    ViewInfoModel k(String str);

    void l(ForwardModel forwardModel);

    void m(Rect rect);

    boolean n(List<FrameF> list);

    void o(com.xunmeng.pinduoduo.popup.highlayer.b.a aVar);

    void p();

    void q(com.xunmeng.pinduoduo.popup.highlayer.b.b bVar);

    void r();

    void s(Map<String, String> map);

    void t(Map<String, String> map);

    com.xunmeng.pinduoduo.popup.base.c u();

    void v(String str, Object obj);

    Object w(String str);
}
