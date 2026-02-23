package com.xunmeng.pinduoduo.popup.r;

import com.xunmeng.core.track.ITracker;
import com.xunmeng.core.track.api.pmm.params.c;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.popup.entity.PopupEntity;
import java.util.HashMap;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class c {
    public static void a(PopupEntity popupEntity, int i, String str) {
        HashMap hashMap = new HashMap();
        l.I(hashMap, "track_key", "delay_load_ui_setting");
        l.I(hashMap, "identity", popupEntity.getPopupName());
        l.I(hashMap, "popup_name", popupEntity.getPopupNameForPMM());
        l.I(hashMap, "page_sn", str);
        HashMap hashMap2 = new HashMap();
        l.I(hashMap2, "delay_loading_time", Float.valueOf(i));
        com.aimi.android.common.cmt.a.a().A(10260L, hashMap, null, hashMap2);
    }

    public static void b(PopupEntity popupEntity, String str) {
        HashMap hashMap = new HashMap();
        l.I(hashMap, "track_key", "set_page_context_delegate");
        l.I(hashMap, "identity", popupEntity.getPopupName());
        l.I(hashMap, "popup_name", popupEntity.getPopupNameForPMM());
        l.I(hashMap, "page_sn", str);
        ITracker.PMMReport().customReport(new c.a().q(10260L).l(hashMap).v());
    }
}
