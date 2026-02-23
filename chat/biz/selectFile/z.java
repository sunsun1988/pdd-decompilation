package com.xunmeng.pinduoduo.chat.biz.selectFile;

import android.text.TextUtils;
import com.xunmeng.pinduoduo.basekit.util.TimeStamp;
import java.util.ArrayList;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class z {
    private static volatile z f;
    private List<a> g = new ArrayList();
    private String h;

    public static z a() {
        if (f == null) {
            synchronized (z.class) {
                if (f == null) {
                    f = new z();
                }
            }
        }
        return f;
    }

    public String b() {
        String str = TimeStamp.getRealLocalTimeV2() + "_key_for_select_file";
        this.h = str;
        return str;
    }

    public void c() {
        this.g.clear();
    }

    public void d(List<a> list) {
        this.g.clear();
        if (list != null) {
            this.g.addAll(list);
        }
    }

    public List<a> e(String str) {
        if (!TextUtils.equals(this.h, str)) {
            return new ArrayList();
        }
        this.h = com.pushsdk.a.d;
        ArrayList arrayList = new ArrayList(com.xunmeng.pinduoduo.aop_defensor.l.u(this.g));
        arrayList.addAll(this.g);
        this.g.clear();
        return arrayList;
    }

    private z() {
    }
}
