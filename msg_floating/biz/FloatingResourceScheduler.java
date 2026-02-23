package com.xunmeng.pinduoduo.msg_floating.biz;

import android.text.TextUtils;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.basekit.util.JSONFormatUtils;
import com.xunmeng.pinduoduo.market_ad_common.scheduler.g;
import com.xunmeng.pinduoduo.msg_base_resource.util.ReadyImprCode;
import com.xunmeng.pinduoduo.msg_floating.data.DisplayControlData;
import com.xunmeng.pinduoduo.msg_floating.data.FloatingData;
import com.xunmeng.router.GlobalService;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class FloatingResourceScheduler extends b implements GlobalService {
    private static final Map<Integer, String> imprOccasionsMap;
    private static final List<Integer> occasions;

    @Override // com.xunmeng.pinduoduo.msg_floating.biz.b, com.xunmeng.pinduoduo.market_ad_common.scheduler.c
    public com.xunmeng.pinduoduo.market_ad_common.scheduler.g bizLocalReadyImpr(int i, com.xunmeng.pinduoduo.market_ad_common.scheduler.e eVar) {
        ReadyImprCode d;
        Logger.logI(com.pushsdk.a.d, "\u0005\u000743e\u0005\u0007%d", "0", Integer.valueOf(i));
        g.a q = com.xunmeng.pinduoduo.market_ad_common.scheduler.g.q();
        String str = (String) com.xunmeng.pinduoduo.aop_defensor.l.h(imprOccasionsMap, Integer.valueOf(i));
        if (occasions.contains(Integer.valueOf(i)) && str != null) {
            updateCurrentState(i);
            final FloatingData a2 = com.xunmeng.pinduoduo.msg_floating.data.a.a();
            com.xunmeng.pinduoduo.msg_floating.a.a.m(i, a2, q);
            if (a2 == null) {
                Logger.logI(com.pushsdk.a.d, "\u0005\u000743o", "0");
                return q.b(ReadyImprCode.EMPTY_DATA.getCode()).a();
            } else if (a2.localValid() && a2.isValid()) {
                a2.setImprOccasion(i);
                try {
                    if (com.xunmeng.pinduoduo.msg_floating.a.a.s() && com.xunmeng.pinduoduo.msg_floating.a.a.q()) {
                        Logger.logI("LFS.FloatingResourceScheduler", "open", "0");
                    } else {
                        Logger.logI(com.pushsdk.a.d, "\u0005\u000743O", "0");
                        if (i != 0) {
                            if (i != 1) {
                                if (i != 3) {
                                    if (i != 4) {
                                        if (i != 6) {
                                            if (i == 7 && !c.y()) {
                                                Logger.logI(com.pushsdk.a.d, "\u0005\u000744D", "0");
                                                return q.b(ReadyImprCode.AB_NOT_HIT.getCode()).a();
                                            }
                                        } else if (!c.w()) {
                                            Logger.logI(com.pushsdk.a.d, "\u0005\u000743Z", "0");
                                            return q.b(ReadyImprCode.AB_NOT_HIT.getCode()).a();
                                        }
                                    } else if (!c.f()) {
                                        Logger.logI(com.pushsdk.a.d, "\u0005\u000743Y", "0");
                                        return q.b(ReadyImprCode.AB_NOT_HIT.getCode()).a();
                                    }
                                } else {
                                    g.a().c(true, true);
                                }
                            } else {
                                g.a().c(false, false);
                                Logger.logI(com.pushsdk.a.d, "\u0005\u000743X", "0");
                                return q.b(ReadyImprCode.SCREEN_OFF.getCode()).a();
                            }
                        } else {
                            com.xunmeng.pinduoduo.msg_floating.a.a.j(a2);
                            if (com.xunmeng.pinduoduo.market_ad_common.util.b.f("ab_channel_a_disable_ipr_when_screen_on_67600", false)) {
                                Logger.logI(com.pushsdk.a.d, "\u0005\u000743P", "0");
                                return q.b(ReadyImprCode.SCREEN_ON.getCode()).a();
                            } else if (!c.b()) {
                                Logger.logI(com.pushsdk.a.d, "\u0005\u000743Q", "0");
                                return q.b(ReadyImprCode.SCREEN_ON.getCode()).a();
                            }
                        }
                    }
                } catch (Exception e) {
                    Logger.e("LFS.FloatingResourceScheduler", e);
                }
                if (i == 2 && c.z()) {
                    d = g.a().e(a2);
                } else {
                    d = g.a().d(str, a2);
                }
                Logger.logI(com.pushsdk.a.d, "\u0005\u000744K\u0005\u0007%s", "0", d.name());
                if (!d.isReady()) {
                    if (i == 5) {
                        Logger.logI(com.pushsdk.a.d, "\u0005\u000744L", "0");
                        com.xunmeng.pinduoduo.msg_base_resource.util.g.b("LFS#preFetch", new Runnable(a2) { // from class: com.xunmeng.pinduoduo.msg_floating.biz.a

                            /* renamed from: a  reason: collision with root package name */
                            private final FloatingData f18191a;

                            @Override // java.lang.Runnable
                            public void run() {
                                m.a().b(this.f18191a);
                            }

                            /* JADX INFO: Access modifiers changed from: package-private */
                            {
                                this.f18191a = a2;
                            }
                        });
                    }
                    return q.b(d.getCode()).a();
                }
                return q.b(ReadyImprCode.READY.getCode()).a();
            } else {
                com.xunmeng.pinduoduo.msg_floating.data.a.c();
                Logger.logI(com.pushsdk.a.d, "\u0005\u000743p", "0");
                return q.b(ReadyImprCode.INVALID_DATA.getCode()).a();
            }
        }
        Logger.logI("LFS.FloatingResourceScheduler", "ReadyImprResult: READY_IMPR_CODE_INVALID_OCCASION, " + i, "0");
        ReadyImprCode readyImprCode = ReadyImprCode.INVALID_OCCASION;
        com.xunmeng.pinduoduo.msg_base_resource.util.h.d(i, readyImprCode, "impr scene not found: " + i, null);
        return q.b(ReadyImprCode.INVALID_OCCASION.getCode()).a();
    }

    @Override // com.xunmeng.pinduoduo.msg_floating.biz.b, com.xunmeng.pinduoduo.market_ad_common.scheduler.c
    public void onReceiveData(JSONObject jSONObject, int i) {
        Logger.logI(com.pushsdk.a.d, "\u0005\u0007439\u0005\u0007%s\u0005\u0007%d", "0", jSONObject, Integer.valueOf(i));
        FloatingData floatingData = (FloatingData) JSONFormatUtils.fromJson(jSONObject, FloatingData.class);
        if (floatingData != null && floatingData.isValid() && floatingData.getPopupInfo() != null) {
            floatingData.setBizType(FloatingData.BIZ_TYPE_NORMAL);
            DisplayControlData popupInfo = floatingData.getPopupInfo();
            floatingData.getPerformanceData().setReceiveDataTime(System.currentTimeMillis());
            com.xunmeng.pinduoduo.msg_floating.data.a.b(floatingData);
            Logger.logI(com.pushsdk.a.d, "\u0005\u000743a", "0");
            if (floatingData.isDebugMode()) {
                Logger.logI(com.pushsdk.a.d, "\u0005\u000743b", "0");
                g.a().i(floatingData, popupInfo);
                return;
            }
            Logger.logI(com.pushsdk.a.d, "\u0005\u000743c", "0");
            return;
        }
        Logger.logI(com.pushsdk.a.d, "\u0005\u000743d", "0");
    }

    @Override // com.xunmeng.pinduoduo.msg_floating.biz.b, com.xunmeng.pinduoduo.market_ad_common.scheduler.c
    public void startImpr(g.b bVar, int i, com.xunmeng.pinduoduo.market_ad_common.scheduler.b bVar2, com.xunmeng.pinduoduo.market_ad_common.scheduler.a<Integer> aVar) {
        Logger.logI(com.pushsdk.a.d, "\u0005\u000745t\u0005\u0007%d", "0", Integer.valueOf(i));
        Map<Integer, String> map = imprOccasionsMap;
        if (!map.containsKey(Integer.valueOf(i))) {
            Logger.logE(com.pushsdk.a.d, "\u0005\u000745B", "0");
            g.j(aVar, false, "occa_invalid");
            return;
        }
        Logger.logI(com.pushsdk.a.d, "\u0005\u000745C\u0005\u0007%s", "0", com.xunmeng.pinduoduo.aop_defensor.l.h(map, Integer.valueOf(i)));
        FloatingData a2 = com.xunmeng.pinduoduo.msg_floating.data.a.a();
        if (a2 != null && a2.isValid() && a2.getPopupInfo() != null) {
            DisplayControlData popupInfo = a2.getPopupInfo();
            if (popupInfo == null) {
                Logger.logE(com.pushsdk.a.d, "\u0005\u000746a", "0");
                g.j(aVar, false, "cd_invalid");
                return;
            }
            if (bVar != null) {
                a2.setImprProcessObject(bVar.a());
                a2.setImprExtendTrackObject(bVar.e());
            }
            a2.setImprOccasion(i);
            g.a().f(a2, popupInfo, aVar, (String) com.xunmeng.pinduoduo.aop_defensor.l.h(map, Integer.valueOf(i)));
            return;
        }
        Logger.logE(com.pushsdk.a.d, "\u0005\u0007469", "0");
        g.j(aVar, false, "fd_invalid");
    }

    @Override // com.xunmeng.pinduoduo.msg_floating.biz.b, com.xunmeng.pinduoduo.market_ad_common.scheduler.c
    public void clearLocalCache() {
        Logger.logI(com.pushsdk.a.d, "\u0005\u000746m", "0");
        com.xunmeng.pinduoduo.msg_floating.data.a.c();
    }

    @Override // com.xunmeng.pinduoduo.msg_floating.biz.b
    public void startImpr(int i, com.xunmeng.pinduoduo.market_ad_common.scheduler.b bVar, com.xunmeng.pinduoduo.market_ad_common.scheduler.a<Integer> aVar) {
        Logger.logI(com.pushsdk.a.d, "\u0005\u000745s", "0");
        startImpr((g.b) null, i, bVar, aVar);
    }

    static {
        Map<Integer, String> e = com.xunmeng.pinduoduo.msg_floating.a.h.e();
        imprOccasionsMap = e;
        occasions = new ArrayList(e.keySet());
    }

    @Override // com.xunmeng.pinduoduo.msg_floating.biz.b
    public String bizType() {
        FloatingData a2 = com.xunmeng.pinduoduo.msg_floating.data.a.a();
        if (a2 == null) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u000742w", "0");
            return FloatingData.BIZ_TYPE_NORMAL;
        } else if (TextUtils.isEmpty(a2.getBizType())) {
            return FloatingData.BIZ_TYPE_NORMAL;
        } else {
            return a2.getBizType();
        }
    }

    @Override // com.xunmeng.pinduoduo.msg_floating.biz.b, com.xunmeng.pinduoduo.market_ad_common.scheduler.c
    public com.xunmeng.pinduoduo.market_ad_common.scheduler.f localData(int i) {
        FloatingData a2 = com.xunmeng.pinduoduo.msg_floating.data.a.a();
        if (a2 != null) {
            DisplayControlData popupInfo = a2.getPopupInfo();
            if (popupInfo != null) {
                Logger.logI(com.pushsdk.a.d, "\u0005\u0007436\u0005\u0007%s\u0005\u0007%d\u0005\u0007%s", "0", a2.getResourceType(), Long.valueOf(a2.getPerformanceData().getReceiveDataTime()), popupInfo.getAckId());
                return com.xunmeng.pinduoduo.market_ad_common.scheduler.f.h().b(a2.getResourceType()).c(a2.getPerformanceData().getReceiveDataTime()).d(popupInfo.getAckId()).e(popupInfo.getCardId()).f(a2.getBizType()).g(a2.getRequestId()).a();
            }
            Logger.logI(com.pushsdk.a.d, "\u0005\u0007437", "0");
            return null;
        }
        Logger.logI(com.pushsdk.a.d, "\u0005\u0007438", "0");
        return null;
    }

    @Override // com.xunmeng.pinduoduo.msg_floating.biz.b, com.xunmeng.pinduoduo.market_ad_common.scheduler.c
    public List<Integer> observeAction() {
        return occasions;
    }
}
