package com.xunmeng.pinduoduo.web_network_tool.rule.control;

import android.os.Build;
import android.text.TextUtils;
import android.util.LruCache;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.basekit.util.q;
import java.io.Serializable;
import java.util.Map;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class WebNetToolInterceptedResourceDataCenter implements Serializable {
    private static final long serialVersionUID = 1;
    private LruCache<Integer, WebNetToolInterceptedResource> data = new LruCache<>(10);

    public void addAll(Map<Integer, WebNetToolInterceptedResource> map) {
        if (map == null) {
            return;
        }
        for (Map.Entry<Integer, WebNetToolInterceptedResource> entry : map.entrySet()) {
            this.data.put(entry.getKey(), entry.getValue());
        }
    }

    public Map<Integer, WebNetToolInterceptedResource> getAll() {
        return this.data.snapshot();
    }

    public int getSize() {
        return this.data.size();
    }

    public void remove(String str) {
        this.data.remove(Integer.valueOf(q.b(str)));
    }

    public void setMaxSize(int i) {
        if (Build.VERSION.SDK_INT >= 21) {
            this.data.resize(i);
        } else if (Build.VERSION.SDK_INT >= 17) {
            this.data.trimToSize(i);
        }
    }

    public void addOrUpdate(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        WebNetToolInterceptedResource find = find(str);
        if (find == null) {
            this.data.put(Integer.valueOf(l.i(str)), new WebNetToolInterceptedResource(str, System.currentTimeMillis()));
            return;
        }
        find.setStartTimestamp(System.currentTimeMillis());
    }

    public WebNetToolInterceptedResource find(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        return this.data.get(Integer.valueOf(l.i(str)));
    }
}
