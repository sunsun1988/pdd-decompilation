package com.xunmeng.pinduoduo.ai;

import android.text.TextUtils;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class k implements h {
    private final ArrayList<String> b;

    public k(List<String> list) {
        ArrayList<String> arrayList = new ArrayList<>();
        this.b = arrayList;
        arrayList.addAll(list);
    }

    @Override // com.xunmeng.pinduoduo.ai.h
    public boolean a(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        String a2 = l.a(str);
        if (TextUtils.isEmpty(a2)) {
            return false;
        }
        Iterator W = com.xunmeng.pinduoduo.aop_defensor.l.W(this.b);
        while (W.hasNext()) {
            if (com.xunmeng.pinduoduo.aop_defensor.l.R(a2, (String) W.next())) {
                return true;
            }
        }
        return false;
    }
}
