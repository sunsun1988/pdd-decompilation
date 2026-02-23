package com.xunmeng.pinduoduo.timeline.b;

import com.tencent.mars.xlog.PLog;
import com.xunmeng.core.config.Configuration;
import com.xunmeng.pinduoduo.basekit.util.JSONFormatUtils;
import com.xunmeng.pinduoduo.timeline.entity.MomentModuleData;
import com.xunmeng.pinduoduo.timeline.entity.NewTopUgcData;
import com.xunmeng.pinduoduo.timeline.entity.UgcBaseEntity;
import com.xunmeng.pinduoduo.timeline.entity.UgcEntity;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class at {
    private static final List<Integer> g;
    private static final List<Integer> h;

    static {
        ArrayList arrayList = new ArrayList();
        g = arrayList;
        ArrayList arrayList2 = new ArrayList();
        h = arrayList2;
        List fromJson2List = JSONFormatUtils.fromJson2List(Configuration.getInstance().getConfiguration("timeline.top_entrance_valid_types", com.pushsdk.a.d), Integer.class);
        if (fromJson2List != null && !fromJson2List.isEmpty()) {
            arrayList.addAll(fromJson2List);
        } else {
            arrayList.add(26);
        }
        List fromJson2List2 = JSONFormatUtils.fromJson2List(Configuration.getInstance().getConfiguration("timeline.top_entrance_divider_types", com.pushsdk.a.d), Integer.class);
        if (fromJson2List2 != null && !fromJson2List2.isEmpty()) {
            arrayList2.addAll(fromJson2List2);
        } else {
            arrayList2.add(26);
        }
    }

    public static boolean a(int i) {
        return h.contains(Integer.valueOf(i));
    }

    public static boolean b(int i) {
        return !g.contains(Integer.valueOf(i));
    }

    public static void e(List<MomentModuleData> list, final com.xunmeng.pinduoduo.timeline.presenter.bf bfVar) {
        if (bfVar == null) {
            PLog.logI(com.pushsdk.a.d, "\u0005\u000759s", "0");
            return;
        }
        Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(list);
        while (V.hasNext()) {
            MomentModuleData momentModuleData = (MomentModuleData) V.next();
            if (momentModuleData != null && momentModuleData.getType() == 28) {
                Object object = momentModuleData.getObject();
                final List<UgcEntity> list2 = null;
                if (object instanceof NewTopUgcData) {
                    list2 = ((NewTopUgcData) object).getUgcEntities();
                } else if (momentModuleData.getData() != null) {
                    list2 = JSONFormatUtils.fromJson2List(String.valueOf(momentModuleData.getData()), UgcEntity.class);
                }
                if (list2 == null) {
                    return;
                }
                com.xunmeng.pinduoduo.social.common.h.a.c(new Runnable(bfVar, list2) { // from class: com.xunmeng.pinduoduo.timeline.b.au

                    /* renamed from: a  reason: collision with root package name */
                    private final com.xunmeng.pinduoduo.timeline.presenter.bf f22960a;
                    private final List b;

                    @Override // java.lang.Runnable
                    public void run() {
                        at.f(this.f22960a, this.b);
                    }

                    /* JADX INFO: Access modifiers changed from: package-private */
                    {
                        this.f22960a = bfVar;
                        this.b = list2;
                    }
                });
                return;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ void f(com.xunmeng.pinduoduo.timeline.presenter.bf bfVar, List list) {
        if (bfVar != null) {
            PLog.logI(com.pushsdk.a.d, "\u0005\u000759C", "0");
            bfVar.U(list);
        }
    }

    public static void c(List<UgcEntity> list) {
        Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(list);
        while (V.hasNext()) {
            UgcEntity ugcEntity = (UgcEntity) V.next();
            if (ugcEntity == null || b(ugcEntity.getType())) {
                V.remove();
            }
        }
    }

    public static <T extends UgcBaseEntity> void d(List<T> list) {
        Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(list);
        while (V.hasNext()) {
            UgcBaseEntity ugcBaseEntity = (UgcBaseEntity) V.next();
            if (ugcBaseEntity != null && ugcBaseEntity.getUgcEntranceTrackInfo() == null) {
                ugcBaseEntity.setUgcEntranceTrackInfo(f.a(ugcBaseEntity.getTrackParams()));
            }
        }
    }
}
