package com.xunmeng.pinduoduo.router;

import android.net.Uri;
import android.text.TextUtils;
import com.aimi.android.common.entity.ForwardProps;
import com.google.gson.annotations.SerializedName;
import com.xunmeng.core.config.Configuration;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.aop_defensor.q;
import com.xunmeng.pinduoduo.aop_defensor.r;
import com.xunmeng.pinduoduo.basekit.common.NewAppConfig;
import com.xunmeng.pinduoduo.basekit.commonutil.VersionUtils;
import com.xunmeng.pinduoduo.basekit.util.JSONFormatUtils;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class TypeRewrite implements com.xunmeng.core.config.d {
    private static volatile TypeRewrite h;

    /* renamed from: a  reason: collision with root package name */
    public List<List<String>> f19999a = new LinkedList();
    public List<List<Rules>> b = new LinkedList();

    private boolean j(Rules rules) {
        if (rules == null || TextUtils.isEmpty(rules.dst)) {
            return false;
        }
        if (TextUtils.isEmpty(rules.minVersion) || !VersionUtils.versionCompare(com.aimi.android.common.build.a.h, rules.minVersion)) {
            if (TextUtils.isEmpty(rules.maxVersion) || !VersionUtils.versionCompare(rules.maxVersion, com.aimi.android.common.build.a.h)) {
                if ((rules.lite != 1 || NewAppConfig.e()) && (rules.lite != 2 || !NewAppConfig.e())) {
                    return true;
                }
                Logger.logI("Router.TypeRewrite", "rules ignore, dst: " + rules.dst + " ,isLite: " + NewAppConfig.e() + ", rules.lite: " + rules.lite, "0");
                return false;
            }
            return false;
        }
        return false;
    }

    private boolean n(Rules rules, String str) {
        String a2;
        if (rules != null && rules.queryList != null && !TextUtils.isEmpty(str)) {
            if (!TextUtils.isEmpty(rules.ab) && !com.xunmeng.pinduoduo.router.utils.b.d(rules.ab, false)) {
                Logger.logI("Router.TypeRewrite", "queryList " + rules.ab, "0");
            } else {
                Logger.logI(com.pushsdk.a.d, "\u0005\u00074Hg", "0");
                Uri a3 = r.a(com.xunmeng.pinduoduo.router.utils.b.a(str));
                Iterator V = l.V(rules.queryList);
                while (V.hasNext()) {
                    a aVar = (a) V.next();
                    if (aVar != null && !TextUtils.isEmpty(aVar.f20002a) && (a2 = q.a(a3, aVar.f20002a)) != null) {
                        if (!TextUtils.isEmpty(aVar.b)) {
                            if (!TextUtils.isEmpty(aVar.b) && TextUtils.equals(aVar.b, a2)) {
                                return true;
                            }
                        } else {
                            return true;
                        }
                    }
                }
            }
        }
        return false;
    }

    public static TypeRewrite c() {
        if (h == null) {
            synchronized (TypeRewrite.class) {
                if (h == null) {
                    h = new TypeRewrite();
                }
            }
        }
        return h;
    }

    private void i() {
        Logger.logI(com.pushsdk.a.d, "\u0005\u00074GR", "0");
        this.f19999a.clear();
        this.b.clear();
        final String configuration = Configuration.getInstance().getConfiguration("router.type_rewrite_config", "[{\"srcs\":[\"pdd_goods_detail\"],\"rules\":[{\"dst\":\"web\",\"min_version\":\"5.56.0\",\"lite\":1,\"query\":[{\"key\":\"need_lego\",\"value\":\"1\"}]}]}]");
        if (TextUtils.isEmpty(configuration)) {
            Logger.logW(com.pushsdk.a.d, "\u0005\u00074GS", "0");
        } else {
            ThreadPool.getInstance().computeTask(ThreadBiz.Router, "TypeRewrite#config", new Runnable() { // from class: com.xunmeng.pinduoduo.router.TypeRewrite.1
                @Override // java.lang.Runnable
                public void run() {
                    final LinkedList linkedList = new LinkedList();
                    final LinkedList linkedList2 = new LinkedList();
                    TypeRewrite.this.d(configuration, linkedList, linkedList2);
                    ThreadPool.getInstance().uiTask(ThreadBiz.Router, "TypeRewrite#config_set", new Runnable() { // from class: com.xunmeng.pinduoduo.router.TypeRewrite.1.1
                        @Override // java.lang.Runnable
                        public void run() {
                            Logger.logI(com.pushsdk.a.d, "\u0005\u00074GO", "0");
                            TypeRewrite.this.f19999a = linkedList;
                            TypeRewrite.this.b = linkedList2;
                        }
                    });
                }
            });
        }
    }

    private List<Rules> k(String str) {
        Iterator V = l.V(this.f19999a);
        int i = 0;
        boolean z = false;
        while (V.hasNext()) {
            Iterator V2 = l.V((List) V.next());
            while (true) {
                if (!V2.hasNext()) {
                    break;
                } else if (l.R(str, (String) V2.next())) {
                    z = true;
                    break;
                }
            }
            if (z) {
                break;
            }
            i++;
        }
        if (i >= l.u(this.b)) {
            return Collections.emptyList();
        }
        return (List) l.y(this.b, i);
    }

    public void d(String str, List<List<String>> list, List<List<Rules>> list2) {
        JSONArray optJSONArray;
        try {
            Logger.logI("Router.TypeRewrite", "config: " + str, "0");
            JSONArray jSONArray = new JSONArray(str);
            for (int i = 0; i < jSONArray.length(); i++) {
                JSONObject optJSONObject = jSONArray.optJSONObject(i);
                if (optJSONObject != null && (optJSONArray = optJSONObject.optJSONArray("srcs")) != null) {
                    LinkedList linkedList = new LinkedList();
                    int i2 = 0;
                    while (true) {
                        if (i2 >= optJSONArray.length()) {
                            break;
                        }
                        String optString = optJSONArray.optString(i2);
                        if (!TextUtils.isEmpty(optString)) {
                            if ("web".equals(optString)) {
                                Logger.logW("Router.TypeRewrite", "illegal type web at " + i, "0");
                                linkedList.clear();
                                break;
                            }
                            linkedList.add(optString);
                        }
                        i2++;
                    }
                    JSONArray optJSONArray2 = optJSONObject.optJSONArray("rules");
                    if (optJSONArray2 != null) {
                        LinkedList linkedList2 = new LinkedList();
                        for (int i3 = 0; i3 < optJSONArray2.length(); i3++) {
                            JSONObject optJSONObject2 = optJSONArray2.optJSONObject(i3);
                            if (optJSONObject2 != null) {
                                Rules rules = (Rules) JSONFormatUtils.fromJson(optJSONObject2, Rules.class);
                                if (!j(rules)) {
                                    Logger.logW("Router.TypeRewrite", "false rules at " + i + " " + i3, "0");
                                } else {
                                    linkedList2.add(rules);
                                }
                            }
                        }
                        if (!linkedList.isEmpty() && !linkedList2.isEmpty()) {
                            list.add(linkedList);
                            list2.add(linkedList2);
                        }
                    }
                }
            }
        } catch (Throwable th) {
            Logger.w("Router.TypeRewrite", th);
        }
    }

    @Override // com.xunmeng.core.config.d
    public void onConfigChanged(String str, String str2, String str3) {
        if (l.R("router.type_rewrite_config", str)) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00074GQ", "0");
            i();
        }
    }

    private TypeRewrite() {
        i();
        Configuration.getInstance().registerListener("router.type_rewrite_config", this);
    }

    private boolean l(String str, ForwardProps forwardProps) {
        String props = forwardProps.getProps();
        if (TextUtils.isEmpty(props)) {
            return false;
        }
        try {
        } catch (Throwable th) {
            Logger.w("Router.TypeRewrite", th);
        }
        if (!new JSONObject(props).has(str)) {
            return false;
        }
        return true;
    }

    private void m(List<Rules> list, ForwardProps forwardProps) {
        String type = forwardProps.getType();
        Iterator V = l.V(list);
        while (V.hasNext()) {
            Rules rules = (Rules) V.next();
            if (rules.queryList != null) {
                if (n(rules, forwardProps.getUrl())) {
                    Logger.logI("Router.TypeRewrite", "query hit," + type + " -->" + rules.dst, "0");
                    forwardProps.setType(rules.dst);
                    return;
                }
            } else if (!TextUtils.isEmpty(rules.ab)) {
                if (com.xunmeng.pinduoduo.router.utils.b.d(rules.ab, false)) {
                    Logger.logI("Router.TypeRewrite", "ab " + rules.ab + " hit " + type + " --> " + rules.dst, "0");
                    forwardProps.setType(rules.dst);
                    return;
                }
                Logger.logI("Router.TypeRewrite", "ab " + rules.ab + ": false", "0");
            } else if (!TextUtils.isEmpty(rules.urlParam)) {
                if (l(rules.urlParam, forwardProps)) {
                    Logger.logI("Router.TypeRewrite", "urlParam hit " + rules.urlParam + " hit " + type + " --> " + rules.dst, "0");
                    forwardProps.setType(rules.dst);
                    return;
                }
            } else {
                Logger.logI("Router.TypeRewrite", "default rules hit " + type + " --> " + rules.dst, "0");
                forwardProps.setType(rules.dst);
                return;
            }
        }
    }

    public boolean e(String str) {
        if (l.u(k(str)) > 0) {
            return true;
        }
        return false;
    }

    public void f(ForwardProps forwardProps) {
        String type = forwardProps.getType();
        if (TextUtils.isEmpty(type)) {
            return;
        }
        List<Rules> k = k(type);
        ArrayList arrayList = new ArrayList(l.u(k));
        Iterator V = l.V(k);
        while (V.hasNext()) {
            Rules rules = (Rules) V.next();
            if (rules.post == 1) {
                arrayList.add(rules);
            }
        }
        Logger.logI("Router.TypeRewrite", "post rulesList size: " + l.u(arrayList), "0");
        m(arrayList, forwardProps);
    }

    public void g(ForwardProps forwardProps) {
        String type = forwardProps.getType();
        if (TextUtils.isEmpty(type)) {
            return;
        }
        m(k(type), forwardProps);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: Pdd */
    /* loaded from: classes5.dex */
    public static class Rules {
        private String ab;
        private String dst;
        @SerializedName("lite")
        private int lite;
        @SerializedName("max_version")
        private String maxVersion;
        @SerializedName("min_version")
        private String minVersion;
        @SerializedName("post")
        private int post;
        @SerializedName("query")
        private List<a> queryList;
        @SerializedName("url_param")
        private String urlParam;

        private Rules() {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: Pdd */
    /* loaded from: classes5.dex */
    public static class a {
        @SerializedName("key")

        /* renamed from: a  reason: collision with root package name */
        public String f20002a;
        @SerializedName("value")
        public String b;

        private a() {
        }
    }
}
