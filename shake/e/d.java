package com.xunmeng.pinduoduo.shake.e;

import android.app.Activity;
import android.util.Pair;
import com.xunmeng.pinduoduo.shake.activity.ShakeActivity;
import com.xunmeng.pinduoduo.shake.model.ActivityModel;
import com.xunmeng.pinduoduo.shake.model.PageListModel;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class d implements b {
    @Override // com.xunmeng.pinduoduo.shake.e.b
    public Pair<Boolean, String> a(ShakeActivity shakeActivity, c cVar) {
        ActivityModel i = shakeActivity.i();
        if (i != null && i.getWhitePageList() != null) {
            try {
                PageListModel whitePageList = i.getWhitePageList();
                Activity b = com.xunmeng.pinduoduo.aa.a.a().b();
                if (!com.xunmeng.pinduoduo.shake.g.a.b(com.xunmeng.pinduoduo.shake.g.a.f(), whitePageList.getUrls()) && !com.xunmeng.pinduoduo.shake.g.a.a(b, whitePageList.getPageSns())) {
                    return new Pair<>(false, "do not pass page filter");
                }
                return cVar.b(shakeActivity);
            } catch (Exception unused) {
                return new Pair<>(false, "exception when white page filter");
            }
        }
        return new Pair<>(false, "model is invalid");
    }
}
