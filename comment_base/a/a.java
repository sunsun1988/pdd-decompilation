package com.xunmeng.pinduoduo.comment_base.a;

import com.aimi.android.common.http.HttpCall;
import com.xunmeng.pinduoduo.basekit.util.StringUtil;
import java.util.ArrayList;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class a {
    public List<Object> n = new ArrayList();

    public void k() {
        HttpCall.cancel(this.n);
    }

    public Object o() {
        String str = StringUtil.get32UUID();
        this.n.add(str);
        return str;
    }
}
