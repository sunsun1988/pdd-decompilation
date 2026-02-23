package com.xunmeng.pinduoduo.chat.datasdk.sync;

import com.xunmeng.pinduoduo.aop_defensor.l;
import java.util.ArrayList;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class a {
    public static List<List<MsgSyncItem>> a(List<MsgSyncItem> list) {
        if (list != null && l.u(list) != 0) {
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add((MsgSyncItem) l.y(list, 0));
            arrayList.add(arrayList2);
            int d = d((MsgSyncItem) l.y(list, 0));
            for (int i = 1; i < l.u(list); i++) {
                int d2 = d((MsgSyncItem) l.y(list, i));
                if (d2 == d) {
                    ((List) l.y(arrayList, l.u(arrayList) - 1)).add((MsgSyncItem) l.y(list, i));
                } else {
                    ArrayList arrayList3 = new ArrayList();
                    arrayList3.add((MsgSyncItem) l.y(list, i));
                    arrayList.add(arrayList3);
                    d = d2;
                }
            }
            return arrayList;
        }
        return new ArrayList();
    }

    public static boolean b(MsgSyncItem msgSyncItem) {
        if (msgSyncItem.message.getType() != 1002 && msgSyncItem.message.getType() != 1006 && msgSyncItem.message.getType() != 1004) {
            return false;
        }
        return true;
    }

    public static boolean c(MsgSyncItem msgSyncItem) {
        if (msgSyncItem.message.getType() >= 1000 && msgSyncItem.message.getType() != 1002 && msgSyncItem.message.getType() != 1006 && msgSyncItem.message.getType() != 1004) {
            return false;
        }
        return true;
    }

    private static int d(MsgSyncItem msgSyncItem) {
        if (b(msgSyncItem)) {
            return 1;
        }
        return 2;
    }
}
