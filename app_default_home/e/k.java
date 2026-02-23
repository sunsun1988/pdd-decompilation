package com.xunmeng.pinduoduo.app_default_home.e;

import android.graphics.Rect;
import android.util.SparseIntArray;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class k {
    private Map<String, i> g = new HashMap();
    private int h;

    /* compiled from: Pdd */
    /* loaded from: classes3.dex */
    private static class a {

        /* renamed from: a  reason: collision with root package name */
        public static k f7203a = new k();
    }

    private i i(List<i> list, String str, Map<String, String> map) {
        i iVar = (i) com.xunmeng.pinduoduo.aop_defensor.l.h(this.g, str);
        if (iVar != null) {
            list.add(iVar);
        } else {
            String str2 = "not find module: " + str;
            PLog.logI("PddHome.ModuleSnapshotManager", str2, "0");
            com.xunmeng.pinduoduo.aop_defensor.l.I(map, "msg_details", str2);
        }
        return iVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x00f3 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00f4 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private int j(java.util.List<com.xunmeng.pinduoduo.app_default_home.e.i> r18, android.util.SparseIntArray r19, java.util.Map<java.lang.Integer, java.lang.Integer> r20, java.util.Map<java.lang.String, java.lang.String> r21, int r22) {
        /*
            Method dump skipped, instructions count: 254
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xunmeng.pinduoduo.app_default_home.e.k.j(java.util.List, android.util.SparseIntArray, java.util.Map, java.util.Map, int):int");
    }

    private int k(List<i> list, int i) {
        i iVar = (i) com.xunmeng.pinduoduo.aop_defensor.l.h(this.g, "first_product");
        i iVar2 = (i) com.xunmeng.pinduoduo.aop_defensor.l.h(this.g, "second_product");
        if (iVar != null && iVar2 != null) {
            list.add(iVar);
            int dip2px = ScreenUtil.dip2px(7.0f) - ScreenUtil.dip2px(3.5f);
            Rect rect = new Rect();
            int i2 = i + dip2px;
            rect.top = i2;
            rect.left = dip2px;
            rect.bottom = rect.top + iVar.getRect().bottom;
            rect.right = rect.left + iVar.getRect().right;
            iVar.setSnapshotRect(rect);
            list.add(iVar2);
            Rect rect2 = new Rect();
            rect2.top = i2;
            rect2.left = rect.right;
            rect2.bottom = rect2.top + iVar2.getRect().bottom;
            rect2.right = rect2.left + iVar2.getRect().right;
            iVar2.setSnapshotRect(rect2);
            return rect2.bottom;
        }
        PLog.logI(com.pushsdk.a.d, "\u0005\u000723O", "0");
        return -1;
    }

    public void b(String str, i iVar) {
        com.xunmeng.pinduoduo.aop_defensor.l.I(this.g, str, iVar);
    }

    public void c() {
        this.g.clear();
    }

    public List<i> f(SparseIntArray sparseIntArray, Map<Integer, Integer> map, Map<String, String> map2, int i) {
        i iVar;
        ArrayList arrayList = new ArrayList();
        if (i(arrayList, "main_search", map2) == null || i(arrayList, "tab_layout", map2) == null || (iVar = (i) com.xunmeng.pinduoduo.aop_defensor.l.h(this.g, "pddTabView")) == null) {
            return null;
        }
        int i2 = iVar.getRect().top;
        PLog.logI("PddHome.ModuleSnapshotManager", "bottomBound = " + i2, "0");
        int j = j(arrayList, sparseIntArray, map, map2, i2);
        if (j < 0) {
            PLog.logI(com.pushsdk.a.d, "\u0005\u000723q", "0");
            return null;
        } else if (j < i2 && (j = k(arrayList, j)) < 0) {
            PLog.logI("PddHome.ModuleSnapshotManager", "not find home body module", "0");
            com.xunmeng.pinduoduo.aop_defensor.l.I(map2, "msg_details", "not find home body module");
            return null;
        } else {
            i i3 = i(arrayList, "pddTabView", map2);
            if (i3 == null) {
                return null;
            }
            if (i3.getRect().top > j) {
                PLog.logI("PddHome.ModuleSnapshotManager", "screen not filled", "0");
                com.xunmeng.pinduoduo.aop_defensor.l.I(map2, "msg_details", "screen not filled");
                return null;
            }
            return arrayList;
        }
    }

    public void e(int i) {
        this.h = i;
    }

    public static k a() {
        return a.f7203a;
    }

    public int d() {
        return this.h;
    }
}
