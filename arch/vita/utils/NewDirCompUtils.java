package com.xunmeng.pinduoduo.arch.vita.utils;

import com.google.gson.annotations.SerializedName;
import com.xunmeng.core.ab.AbTest;
import com.xunmeng.pinduoduo.basekit.util.JSONFormatUtils;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class NewDirCompUtils {
    private static boolean c;
    private static volatile List<String> d = new ArrayList();

    private static List<String> e() {
        if (!c) {
            f();
            com.xunmeng.pinduoduo.arch.vita.b.a.h().e("component.comp_use_new_dir_key_map", false, b.b);
            c = true;
        }
        return new ArrayList(d);
    }

    public static boolean a(String str) {
        List<String> e;
        if (!com.xunmeng.pinduoduo.arch.vita.b.a.b().u() || com.xunmeng.pinduoduo.vita.patch.b.d.b(str) || (e = e()) == null) {
            return false;
        }
        return e.contains(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void f() {
        NewDirCompGrayModel newDirCompGrayModel = (NewDirCompGrayModel) JSONFormatUtils.fromJson(com.xunmeng.pinduoduo.arch.vita.b.a.h().b("component.comp_use_new_dir_key_map", "{}"), NewDirCompGrayModel.class);
        if (newDirCompGrayModel == null) {
            d = new ArrayList();
            return;
        }
        ArrayList arrayList = new ArrayList(newDirCompGrayModel.getNewDirComps());
        for (Map.Entry<String, String> entry : newDirCompGrayModel.getGrayComps().entrySet()) {
            String str = (String) com.xunmeng.pinduoduo.aop_defensor.l.h(newDirCompGrayModel.getGrayComps(), entry.getKey());
            if (!com.xunmeng.pinduoduo.vita.patch.b.d.b(str) && AbTest.isTrue(str, false)) {
                arrayList.add(entry.getKey());
            }
        }
        d = arrayList;
    }

    /* compiled from: Pdd */
    /* loaded from: classes3.dex */
    public static class NewDirCompGrayModel {
        @SerializedName("new_dir_gray_components")
        private Map<String, String> grayComps = new HashMap();
        @SerializedName("new_dir_components")
        private List<String> newDirComps = new ArrayList();

        public Map<String, String> getGrayComps() {
            return this.grayComps;
        }

        public List<String> getNewDirComps() {
            return this.newDirComps;
        }
    }
}
