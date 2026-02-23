package com.xunmeng.pinduoduo.web.base;

import android.text.TextUtils;
import com.xunmeng.pinduoduo.aop_defensor.i;
import com.xunmeng.pinduoduo.web.j.h;
import java.io.Serializable;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class WebInterceptorPage implements Serializable {
    private String ab;
    private String url;

    public boolean needIntercept(String str) {
        if (TextUtils.isEmpty(this.url) || TextUtils.isEmpty(str)) {
            return false;
        }
        if (h.a().q()) {
            return true;
        }
        int indexOf = str.indexOf(63);
        if (indexOf != -1) {
            str = i.b(str, 0, indexOf);
        }
        if (!str.endsWith(this.url)) {
            return false;
        }
        if (!TextUtils.isEmpty(this.ab) && !com.xunmeng.pinduoduo.apollo.a.l().s(this.ab, false)) {
            return false;
        }
        return true;
    }

    public void setAb(String str) {
        this.ab = str;
    }

    public void setUrl(String str) {
        this.url = str;
    }

    public String getAb() {
        return this.ab;
    }

    public String getUrl() {
        return this.url;
    }
}
