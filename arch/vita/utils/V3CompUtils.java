package com.xunmeng.pinduoduo.arch.vita.utils;

import android.text.TextUtils;
import com.google.gson.annotations.SerializedName;
import com.xunmeng.pinduoduo.basekit.util.JSONFormatUtils;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class V3CompUtils {
    private static boolean c;
    private static V3CompGrayModel d;

    /* compiled from: Pdd */
    /* loaded from: classes3.dex */
    public static class V3CompGrayModel {
        private List<String> v3WhiteComps;
        private List<String> v3WhiteCompsPrefix;
        @SerializedName("v3_gray_components")
        private Map<String, String> grayComps = new HashMap();
        @SerializedName("v3_components")
        private List<String> v3Comps = new ArrayList();
        @SerializedName("prefix_components")
        private Map<String, String> prefixComponents = new HashMap();

        public List<String> getV3Comps() {
            List<String> list = this.v3WhiteComps;
            if (list == null) {
                list = new ArrayList<>(this.v3Comps);
                for (String str : this.grayComps.keySet()) {
                    if (com.xunmeng.pinduoduo.aop_defensor.h.g(com.xunmeng.pinduoduo.arch.vita.b.a.h().c((String) com.xunmeng.pinduoduo.aop_defensor.l.h(this.grayComps, str), "false"))) {
                        list.add(str);
                    }
                }
                this.v3WhiteComps = list;
            }
            return list;
        }

        public List<String> getV3CompsPrefix() {
            List<String> list = this.v3WhiteCompsPrefix;
            if (list == null) {
                list = new ArrayList<>();
                for (String str : this.prefixComponents.keySet()) {
                    if (com.xunmeng.pinduoduo.aop_defensor.h.g(com.xunmeng.pinduoduo.arch.vita.b.a.h().c((String) com.xunmeng.pinduoduo.aop_defensor.l.h(this.prefixComponents, str), "false"))) {
                        list.add(str);
                    }
                }
                this.v3WhiteCompsPrefix = list;
            }
            return list;
        }
    }

    public static boolean a(String str) {
        if ((!w.j() && !w.i()) || TextUtils.isEmpty(str)) {
            return false;
        }
        if (w.f()) {
            return true;
        }
        V3CompGrayModel e = e();
        if (e == null) {
            return false;
        }
        if (e.getV3Comps().contains(str)) {
            return true;
        }
        Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(e.getV3CompsPrefix());
        while (V.hasNext()) {
            if (str.startsWith((String) V.next())) {
                return true;
            }
        }
        return false;
    }

    private static V3CompGrayModel e() {
        if (!g.b()) {
            return null;
        }
        if (!c) {
            f();
            com.xunmeng.pinduoduo.arch.vita.b.a.h().e("component.comp_v3_migrate_key_map", false, c.b);
            c = true;
        }
        return d;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void f() {
        V3CompGrayModel v3CompGrayModel = (V3CompGrayModel) JSONFormatUtils.fromJson(com.xunmeng.pinduoduo.arch.vita.b.a.h().b("component.comp_v3_migrate_key_map", com.pushsdk.a.d), V3CompGrayModel.class);
        if (v3CompGrayModel == null) {
            v3CompGrayModel = new V3CompGrayModel();
        }
        d = v3CompGrayModel;
    }
}
