package com.xunmeng.pinduoduo.share;

import android.content.Context;
import android.text.TextUtils;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.basekit.util.JSONFormatUtils;
import com.xunmeng.pinduoduo.share.c.b.c;
import com.xunmeng.pinduoduo.share.c.c.c;
import com.xunmeng.pinduoduo.timeline.extension.interfaces.ModuleServiceCallback;
import com.xunmeng.pinduoduo.timeline.extension.interfaces.TimelineService;
import com.xunmeng.router.Router;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class ab {
    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ void b(List list, com.xunmeng.pinduoduo.share.b.a aVar, aa aaVar, com.xunmeng.pinduoduo.share.c.c.c cVar) {
        Logger.logI("AppShare.ShareChannelFilter", "types:%s", "0", JSONFormatUtils.toJson(cVar));
        if (!com.aimi.android.common.auth.b.K()) {
            com.xunmeng.pinduoduo.share.utils.c.a(list, ShareChannel.WX_TIMELINE);
            com.xunmeng.pinduoduo.share.utils.c.a(list, ShareChannel.WX_TIMELINE_IMAGE);
        }
        if (!af.g(aVar.c)) {
            com.xunmeng.pinduoduo.share.utils.c.a(list, ShareChannel.CONTACTS);
        }
        if (cVar == null) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00074RJ", "0");
            com.xunmeng.pinduoduo.share.utils.c.a(list, ShareChannel.WX_TIMELINE);
            com.xunmeng.pinduoduo.share.utils.c.a(list, ShareChannel.WX_TIMELINE_IMAGE);
            aaVar.a(list);
            return;
        }
        aVar.i = cVar.f20738a;
        Set<c.a> b = cVar.b();
        if (b == null) {
            com.xunmeng.pinduoduo.share.utils.c.a(list, ShareChannel.WX_TIMELINE);
            com.xunmeng.pinduoduo.share.utils.c.a(list, ShareChannel.WX_TIMELINE_IMAGE);
            aaVar.a(list);
            return;
        }
        HashMap hashMap = new HashMap();
        for (c.a aVar2 : b) {
            com.xunmeng.pinduoduo.aop_defensor.l.K(hashMap, Integer.valueOf(aVar2.f20739a), aVar2);
        }
        ArrayList arrayList = new ArrayList();
        Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(list);
        while (V.hasNext()) {
            ShareChannel shareChannel = (ShareChannel) V.next();
            if (shareChannel.shareType != 0 && shareChannel.shareType != 10000 && shareChannel.shareType != 10001) {
                if (hashMap.keySet().contains(Integer.valueOf(shareChannel.shareType))) {
                    g((c.a) com.xunmeng.pinduoduo.aop_defensor.l.L(hashMap, Integer.valueOf(shareChannel.shareType)), shareChannel, aVar);
                    if ((!shareChannel.allMethods.contains("DISABLE_WEBPAGE") && !shareChannel.allMethods.contains("DISABLE_MP")) || ((TextUtils.isEmpty(aVar.w) && !shareChannel.allMethods.contains("DISABLE_WEBPAGE")) || (!TextUtils.isEmpty(aVar.w) && !shareChannel.allMethods.contains("DISABLE_MP")))) {
                        arrayList.add(shareChannel);
                    } else {
                        Logger.logI(com.pushsdk.a.d, "\u0005\u00074S7", "0");
                    }
                }
            } else {
                arrayList.add(shareChannel);
            }
        }
        aaVar.a(arrayList);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void a(Context context, final com.xunmeng.pinduoduo.share.b.a aVar, final List<ShareChannel> list, final long j, final aa<List<ShareChannel>> aaVar) {
        Logger.logI(com.pushsdk.a.d, "\u0005\u00074R5", "0");
        e(context, aVar, list, new aa(aVar, list, aaVar, j) { // from class: com.xunmeng.pinduoduo.share.ac
            private final com.xunmeng.pinduoduo.share.b.a b;
            private final List c;
            private final aa d;
            private final long e;

            @Override // com.xunmeng.pinduoduo.share.aa
            public void a(Object obj) {
                ab.d(this.b, this.c, this.d, this.e, (List) obj);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.b = aVar;
                this.c = list;
                this.d = aaVar;
                this.e = j;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ void c(List list, aa aaVar, Boolean bool) {
        if (bool == null || !com.xunmeng.pinduoduo.aop_defensor.p.g(bool)) {
            com.xunmeng.pinduoduo.share.utils.c.a(list, ShareChannel.PDD_TIMELINE);
            com.xunmeng.pinduoduo.share.utils.c.a(list, ShareChannel.PDD_TIMELINE_WITH_NOTIFICATION);
            com.xunmeng.pinduoduo.share.utils.c.a(list, ShareChannel.PDD_SESSION);
        }
        aaVar.a(list);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ void d(com.xunmeng.pinduoduo.share.b.a aVar, List list, aa aaVar, long j, List list2) {
        Logger.logI(com.pushsdk.a.d, "\u0005\u00074Sf", "0");
        if (!h(aVar)) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00074Sg", "0");
            com.xunmeng.pinduoduo.share.utils.c.a(list, ShareChannel.WX_TIMELINE);
            com.xunmeng.pinduoduo.share.utils.c.a(list, ShareChannel.WX_TIMELINE_IMAGE);
            if (!af.g(aVar.c)) {
                com.xunmeng.pinduoduo.share.utils.c.a(list, ShareChannel.CONTACTS);
            }
            aaVar.a(list);
            return;
        }
        f(aVar, list2, j, aaVar);
    }

    private static void e(Context context, com.xunmeng.pinduoduo.share.b.a aVar, final List<ShareChannel> list, final aa<List<ShareChannel>> aaVar) {
        if (!Router.hasRoute("app_route_timeline_service")) {
            com.xunmeng.pinduoduo.share.utils.c.a(list, ShareChannel.PDD_TIMELINE);
            com.xunmeng.pinduoduo.share.utils.c.a(list, ShareChannel.PDD_TIMELINE_WITH_NOTIFICATION);
            com.xunmeng.pinduoduo.share.utils.c.a(list, ShareChannel.PDD_SESSION);
            aaVar.a(list);
            return;
        }
        ((TimelineService) Router.build("app_route_timeline_service").getModuleService(TimelineService.class)).enableShowTimelineShareEntrance(context, aVar.v, new ModuleServiceCallback(list, aaVar) { // from class: com.xunmeng.pinduoduo.share.ad

            /* renamed from: a  reason: collision with root package name */
            private final List f20707a;
            private final aa b;

            @Override // com.xunmeng.pinduoduo.timeline.extension.interfaces.ModuleServiceCallback
            public void onAction(Object obj) {
                ab.c(this.f20707a, this.b, (Boolean) obj);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f20707a = list;
                this.b = aaVar;
            }

            @Override // com.xunmeng.pinduoduo.timeline.extension.interfaces.ModuleServiceCallback
            public void onError(int i, String str, String str2) {
                com.xunmeng.pinduoduo.timeline.extension.interfaces.e.b(this, i, str, str2);
            }

            @Override // com.xunmeng.pinduoduo.timeline.extension.interfaces.ModuleServiceCallback
            public void onError(int i, String str) {
                com.xunmeng.pinduoduo.timeline.extension.interfaces.e.a(this, i, str);
            }
        });
    }

    private static void f(final com.xunmeng.pinduoduo.share.b.a aVar, final List<ShareChannel> list, long j, final aa<List<ShareChannel>> aaVar) {
        Logger.logI(com.pushsdk.a.d, "\u0005\u00074R6", "0");
        com.xunmeng.pinduoduo.share.c.a.a(((c.C0852c) ((c.C0852c) ((c.C0852c) new c.C0852c().b("native")).c(aVar.c)).d(aVar.h)).i(aVar).h().i(), j, new aa(list, aVar, aaVar) { // from class: com.xunmeng.pinduoduo.share.ae
            private final List b;
            private final com.xunmeng.pinduoduo.share.b.a c;
            private final aa d;

            @Override // com.xunmeng.pinduoduo.share.aa
            public void a(Object obj) {
                ab.b(this.b, this.c, this.d, (com.xunmeng.pinduoduo.share.c.c.c) obj);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.b = list;
                this.c = aVar;
                this.d = aaVar;
            }
        });
        com.xunmeng.pinduoduo.share.c.b.a(aVar.c, aVar.f);
    }

    private static void g(c.a aVar, ShareChannel shareChannel, com.xunmeng.pinduoduo.share.b.a aVar2) {
        Set<String> c;
        Logger.logI(com.pushsdk.a.d, "\u0005\u00074R7", "0");
        if (aVar == null || (c = aVar.c()) == null) {
            return;
        }
        Logger.logI("AppShare.ShareChannelFilter", "methods:" + c, "0");
        shareChannel.allMethods.addAll(c);
        if (aVar2.L) {
            shareChannel.method = "CUSTOM_LINK";
        } else if (shareChannel == ShareChannel.WX && c.contains("CIPHER_TEXT") && aVar2.K) {
            shareChannel.method = "CIPHER_TEXT";
        } else if (c.contains("NORMAL")) {
            shareChannel.method = "NORMAL";
        } else if (c.contains("DOMAIN")) {
            shareChannel.method = "DOMAIN";
        } else if (c.contains("LINK")) {
            shareChannel.method = "LINK";
        } else if (c.contains("CIPHER_TEXT")) {
            shareChannel.method = "CIPHER_TEXT";
        } else if (c.contains("IMAGE_OUT_LINK")) {
            shareChannel.method = "IMAGE_OUT_LINK";
        } else if (c.contains("IMAGE_CIPHER")) {
            shareChannel.method = "IMAGE_CIPHER";
        } else if (c.contains("IMAGE_PH_CIPHER")) {
            shareChannel.method = "IMAGE_PH_CIPHER";
        } else if (c.contains("IMAGE")) {
            shareChannel.method = "IMAGE";
        } else if (c.contains("COPY")) {
            shareChannel.method = "COPY";
        }
        Logger.logI("AppShare.ShareChannelFilter", "channel.name=" + shareChannel.name + ", channel.method=" + shareChannel.method, "0");
    }

    private static boolean h(com.xunmeng.pinduoduo.share.b.a aVar) {
        if (!af.a() && TextUtils.isEmpty(aVar.t)) {
            return false;
        }
        return true;
    }
}
