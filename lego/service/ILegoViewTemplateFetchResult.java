package com.xunmeng.pinduoduo.lego.service;

import com.xunmeng.router.ModuleService;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public interface ILegoViewTemplateFetchResult extends ModuleService {

    /* compiled from: Pdd */
    /* loaded from: classes4.dex */
    public interface b {
        void a(Map<String, ? extends a> map, Exception exc);
    }

    Map<String, ? extends a> fetchLegoViewTemplate(String str, List<String> list, b bVar);

    /* compiled from: Pdd */
    /* loaded from: classes4.dex */
    public static class a {

        /* renamed from: a  reason: collision with root package name */
        public String f16753a;
        public String b;
        public JSONObject c;

        /* JADX INFO: Access modifiers changed from: protected */
        public a(String str, String str2, JSONObject jSONObject) {
            this.f16753a = str2;
            this.b = str;
            this.c = jSONObject;
        }
    }
}
