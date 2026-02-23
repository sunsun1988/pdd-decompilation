package com.xunmeng.pinduoduo.social.topic.dialog;

import com.xunmeng.pinduoduo.social.topic.entity.CommentReadyResource;
import java.util.HashMap;
import java.util.Map;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class o {

    /* renamed from: a  reason: collision with root package name */
    public final CommentReadyResource f22585a;
    public String b;
    public String c;
    public boolean d;
    private Map<String, String> f;

    public o(Map<String, String> map, CommentReadyResource commentReadyResource) {
        HashMap hashMap = new HashMap();
        this.f = hashMap;
        hashMap.clear();
        this.f.putAll(map);
        this.f22585a = commentReadyResource;
    }

    public Map<String, String> e() {
        return this.f;
    }
}
