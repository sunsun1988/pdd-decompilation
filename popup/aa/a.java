package com.xunmeng.pinduoduo.popup.aa;

import android.os.SystemClock;
import com.aimi.android.common.util.p;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.popup.e.a;
import com.xunmeng.pinduoduo.popup.entity.PopupEntity;
import com.xunmeng.pinduoduo.popup.entity.b;
import com.xunmeng.pinduoduo.popup.j;
import com.xunmeng.pinduoduo.popup.network.PopupResponse;
import com.xunmeng.pinduoduo.util.ac;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class a extends a.AbstractC0786a {

    /* renamed from: a  reason: collision with root package name */
    private b f19368a;
    private a.AbstractC0786a d;

    @Override // com.xunmeng.pinduoduo.popup.e.a.AbstractC0786a
    public void c(com.xunmeng.pinduoduo.popup.network.b bVar, String str) {
        Logger.logE(com.pushsdk.a.d, "\u0005\u00074AT\u0005\u0007%s", "0", str);
        if (bVar.p()) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00074wF", "0");
            return;
        }
        bVar.k();
        this.d.c(bVar, str);
    }

    public a(a.AbstractC0786a abstractC0786a, b bVar) {
        this.d = abstractC0786a;
        this.f19368a = bVar;
    }

    @Override // com.xunmeng.pinduoduo.popup.e.a.AbstractC0786a
    public void b(com.xunmeng.pinduoduo.popup.network.b bVar, PopupResponse popupResponse) {
        boolean z;
        long elapsedRealtime = SystemClock.elapsedRealtime();
        bVar.g().b().b("RESPONSE_BACK_TO_MAIN_THREAD");
        if (bVar.p()) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00074wF", "0");
            this.d.c(bVar, "request has canceled");
            return;
        }
        bVar.k();
        if (popupResponse != null) {
            List<String> rmIdList = popupResponse.getRmIdList();
            if (!ac.a(rmIdList)) {
                j.n().c(rmIdList);
            }
            List<String> rmCloseList = popupResponse.getRmCloseList();
            if (!ac.a(rmCloseList)) {
                j.n().e(rmCloseList);
            }
            if (popupResponse.getBackupData() != null) {
                Logger.logI(com.pushsdk.a.d, "\u0005\u00074xd\u0005\u0007%s", "0", popupResponse.getBackupData());
                com.xunmeng.pinduoduo.popup.ac.a.b("backup_data", popupResponse.getBackupData());
            } else {
                Logger.logI(com.pushsdk.a.d, "\u0005\u00074xX", "0");
            }
            if (!ac.a(popupResponse.getList())) {
                Iterator V = l.V(popupResponse.getList());
                while (V.hasNext()) {
                    PopupEntity popupEntity = (PopupEntity) V.next();
                    popupEntity.setPopupRequest(bVar);
                    popupEntity.setPopupSession(bVar.g());
                    com.xunmeng.pinduoduo.popup.l.a q = j.q();
                    q.b("响应", popupEntity, "收到弹窗 [" + popupEntity.getPopupName() + "]");
                    if (com.aimi.android.common.build.b.h() < com.xunmeng.pinduoduo.popup.config.b.a()) {
                        z = true;
                    } else {
                        z = false;
                    }
                    popupEntity.setColdStart(z);
                    popupEntity.setRequestTime(SystemClock.uptimeMillis() - bVar.B());
                    Logger.logI(com.pushsdk.a.d, "\u0005\u00074yI\u0005\u0007%s\u0005\u0007%s", "0", popupEntity.getPopupName(), Boolean.valueOf(popupEntity.isDowngradeEntity()));
                    if (popupEntity.isDowngradeEntity() && j.g().b(popupEntity)) {
                        Logger.logI(com.pushsdk.a.d, "\u0005\u00074zv", "0");
                        V.remove();
                    } else if (bVar.j().contains(Integer.valueOf(popupEntity.getChannel()))) {
                        Logger.logI(com.pushsdk.a.d, "\u0005\u00074Ah\u0005\u0007%s\u0005\u0007%s", "0", popupEntity.getPopupName(), Integer.valueOf(popupEntity.getChannel()));
                        V.remove();
                    } else {
                        this.f19368a.a(popupEntity.getId());
                        j.n().a(popupEntity.getId());
                        j.i().b(popupEntity);
                    }
                }
            }
        }
        this.d.b(bVar, popupResponse);
        long elapsedRealtime2 = SystemClock.elapsedRealtime();
        if (p.f1125a) {
            HashMap hashMap = new HashMap();
            l.I(hashMap, "cost_time", Long.valueOf(elapsedRealtime2 - elapsedRealtime));
            p.e("popup_window", null, hashMap);
        }
    }
}
