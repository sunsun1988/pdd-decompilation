package com.xunmeng.pinduoduo.search.s;

import android.content.Context;
import android.text.TextUtils;
import com.xunmeng.pinduoduo.n.a;
import com.xunmeng.pinduoduo.search.fragment.SearchConstants;
import com.xunmeng.pinduoduo.share.AppShareChannel;
import java.util.ArrayList;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class n {
    private com.xunmeng.pinduoduo.n.a e;

    public static List<AppShareChannel> d() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(AppShareChannel.T_WX);
        arrayList.add(AppShareChannel.T_QQ);
        arrayList.add(AppShareChannel.T_QQ_ZONE);
        arrayList.add(AppShareChannel.T_COPY_URL);
        return arrayList;
    }

    public void b() {
        this.e.d();
    }

    public void c() {
        this.e.e();
    }

    public n(Context context) {
        this.e = new com.xunmeng.pinduoduo.n.a(context);
    }

    public void a(String str, String str2, a.InterfaceC0742a interfaceC0742a) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        this.e.c(v.a(str, com.pushsdk.a.d, SearchConstants.c(str2)), d(), 4120396, 4120396);
        this.e.b = interfaceC0742a;
    }
}
