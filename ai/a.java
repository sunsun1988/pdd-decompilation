package com.xunmeng.pinduoduo.ai;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class a {
    /* JADX INFO: Access modifiers changed from: package-private */
    public static List<b> a() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(b(R.string.multitask_core_task_title, Arrays.asList("garden_home.html", "garden/garden_home.html", "garden_qingming544.html", "cartoon_fruiter.html", "garden/cartoon_fruiter.html"), "MultiTaskNewPageActivity", "SingleTaskActivity", "10269", "6523483"));
        return arrayList;
    }

    private static b b(int i, List<String> list, String str, String str2, String str3, String str4) {
        b bVar = new b();
        bVar.f6172a = new k(list);
        bVar.b = new f(str, str2);
        bVar.c = new i(i);
        bVar.d = new j(str3, str4);
        return bVar;
    }
}
