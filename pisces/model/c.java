package com.xunmeng.pinduoduo.pisces.model;

import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.pisces.entity.MediaEntity;
import com.xunmeng.pinduoduo.putils.NewBaseApplication;
import com.xunmeng.pinduoduo.sensitive_api.c;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class c implements b {
    int b = 0;

    private List<MediaEntity> d(List<c.a> list) {
        if (list != null && !list.isEmpty()) {
            this.b += l.u(list);
            ArrayList arrayList = new ArrayList();
            Iterator V = l.V(list);
            while (V.hasNext()) {
                c.a aVar = (c.a) V.next();
                if (aVar != null) {
                    String j = aVar.j();
                    if (!TextUtils.isEmpty(j) && com.xunmeng.pinduoduo.sensitive_api.c.l(j)) {
                        MediaEntity mediaEntity = new MediaEntity(j, aVar.f20562a, aVar.b, aVar.c, aVar.d, aVar.m(), 3);
                        mediaEntity.width = aVar.f;
                        mediaEntity.height = aVar.g;
                        arrayList.add(mediaEntity);
                    }
                }
            }
            return arrayList;
        }
        return null;
    }

    @Override // com.xunmeng.pinduoduo.pisces.model.b
    public List<MediaEntity> a(int i) {
        return c(i);
    }

    public List<MediaEntity> c(int i) {
        List<c.a> h;
        if (com.xunmeng.pinduoduo.pisces.d.f.b()) {
            Bundle bundle = new Bundle();
            bundle.putInt("android:query-arg-limit", com.xunmeng.pinduoduo.pisces.b.a.a(i));
            bundle.putInt("android:query-arg-offset", this.b);
            bundle.putString("android:query-arg-sql-sort-order", "date_modified DESC");
            bundle.putString("android:query-arg-sql-selection", a.c);
            bundle.putStringArray("android:query-arg-sql-selection-args", a.d);
            h = com.xunmeng.pinduoduo.sensitive_api.c.i(NewBaseApplication.getContext(), com.xunmeng.pinduoduo.sensitive_api.c.a("com.xunmeng.pinduoduo.pisces.model.ImageLoaderV2"), a.e(), bundle, null, "pinxiaoquan");
            PLog.logI(com.pushsdk.a.d, "\u0005\u00074oc\u0005\u0007%s\u0005\u0007%s", "0", Integer.valueOf(i), Integer.valueOf(this.b));
        } else {
            Context context = NewBaseApplication.getContext();
            Uri a2 = com.xunmeng.pinduoduo.sensitive_api.c.a("com.xunmeng.pinduoduo.pisces.model.ImageLoaderV2");
            String[] e = a.e();
            String str = a.c;
            String[] strArr = a.d;
            h = com.xunmeng.pinduoduo.sensitive_api.c.h(context, a2, e, str, strArr, a.f19302a[2] + " DESC limit " + com.xunmeng.pinduoduo.pisces.b.a.a(i) + " offset " + this.b, "pinxiaoquan");
            PLog.logI(com.pushsdk.a.d, "\u0005\u00074ov\u0005\u0007%s\u0005\u0007%s", "0", Integer.valueOf(i), Integer.valueOf(this.b));
        }
        return d(h);
    }
}
