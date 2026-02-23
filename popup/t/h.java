package com.xunmeng.pinduoduo.popup.t;

import com.xunmeng.core.log.Logger;
import com.xunmeng.pdd_av_foundation.pddvideocapturekitapi.base.monitor.Consts;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.popup.entity.PopupEntity;
import java.util.Arrays;
import java.util.HashMap;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class h implements j {
    @Override // com.xunmeng.pinduoduo.popup.t.j
    public void a(String str, Exception exc, PopupEntity popupEntity) {
        String popupName;
        String popupName2;
        Object[] objArr = new Object[3];
        objArr[0] = str;
        objArr[1] = exc;
        String str2 = com.pushsdk.a.d;
        if (popupEntity == null) {
            popupName = com.pushsdk.a.d;
        } else {
            popupName = popupEntity.getPopupName();
        }
        objArr[2] = popupName;
        Logger.logI(com.pushsdk.a.d, "\u0005\u00074vy\u0005\u0007%s\u0005\u0007%s\u0005\u0007%s", "0", objArr);
        HashMap hashMap = new HashMap();
        HashMap hashMap2 = new HashMap();
        l.I(hashMap, "type", "2");
        if (popupEntity == null) {
            popupName2 = com.pushsdk.a.d;
        } else {
            popupName2 = popupEntity.getPopupName();
        }
        l.I(hashMap, "identity", popupName2);
        if (popupEntity != null) {
            str2 = popupEntity.getPopupNameForPMM();
        }
        l.I(hashMap, "popup_name", str2);
        l.I(hashMap2, "tag", str);
        l.I(hashMap2, "exception_class", exc.getClass().getSimpleName());
        l.I(hashMap2, "exception_message", l.s(exc));
        l.I(hashMap2, "exception_stack", Arrays.toString(exc.getStackTrace()));
        com.aimi.android.common.cmt.a.a().A(10693L, hashMap, hashMap2, null);
        com.xunmeng.pinduoduo.popup.r.g.b(com.xunmeng.pinduoduo.aa.a.a().b(), 630609, l.s(exc), popupEntity);
    }

    @Override // com.xunmeng.pinduoduo.popup.t.j
    public void b(String str, String str2, String str3) {
        HashMap hashMap = new HashMap();
        HashMap hashMap2 = new HashMap();
        l.I(hashMap, "type", "show_highlayer_failed");
        l.I(hashMap, "identity", str);
        l.I(hashMap2, "popup_url", str2);
        l.I(hashMap2, Consts.ERROR_MSG, str3);
        Logger.logI(com.pushsdk.a.d, "\u0005\u00074vz\u0005\u0007%s\u0005\u0007%s", "0", hashMap, hashMap2);
        com.aimi.android.common.cmt.a.a().A(10693L, hashMap, hashMap2, null);
    }
}
