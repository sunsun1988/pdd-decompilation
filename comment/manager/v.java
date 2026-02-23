package com.xunmeng.pinduoduo.comment.manager;

import com.xunmeng.pinduoduo.comment_base.WorksTrackData;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class v {
    private final Map<String, WorksTrackData> f = new HashMap();

    public WorksTrackData a(String str) {
        WorksTrackData worksTrackData = (WorksTrackData) com.xunmeng.pinduoduo.aop_defensor.l.h(this.f, str);
        if (worksTrackData == null) {
            WorksTrackData worksTrackData2 = new WorksTrackData();
            worksTrackData2.setWorkId(str);
            com.xunmeng.pinduoduo.aop_defensor.l.I(this.f, str, worksTrackData2);
            return worksTrackData2;
        }
        return worksTrackData;
    }

    public void b(String str, WorksTrackData worksTrackData) {
        if (worksTrackData != null) {
            com.xunmeng.pinduoduo.aop_defensor.l.I(this.f, str, worksTrackData);
        }
    }

    public ArrayList<WorksTrackData> d(List<String> list) {
        ArrayList<WorksTrackData> arrayList = new ArrayList<>();
        Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(list);
        while (V.hasNext()) {
            arrayList.add(a((String) V.next()));
        }
        return arrayList;
    }

    public ArrayList<WorksTrackData> e(String str) {
        ArrayList<WorksTrackData> arrayList = new ArrayList<>();
        arrayList.add(a(str));
        return arrayList;
    }

    public void c(String str, String str2, String str3, String str4, String str5, String str6, int i) {
        WorksTrackData a2 = a(str);
        a2.setMotionId(str2);
        a2.setMotionType(str3);
        a2.setMakeupValue(str4);
        a2.setPsType(str5);
        a2.setPsCategory(str6);
        a2.setAiType(i);
        com.xunmeng.pinduoduo.aop_defensor.l.I(this.f, str, a2);
    }
}
