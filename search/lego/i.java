package com.xunmeng.pinduoduo.search.lego;

import android.os.Looper;
import android.text.TextUtils;
import com.google.gson.JsonElement;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.aop_defensor.p;
import com.xunmeng.pinduoduo.basekit.util.JSONFormatUtils;
import com.xunmeng.pinduoduo.lego.service.ILegoViewTemplateFetchResult;
import com.xunmeng.pinduoduo.putils.NewBaseApplication;
import com.xunmeng.pinduoduo.search.entity.SearchDynamicViewEntity;
import com.xunmeng.pinduoduo.search.s.u;
import com.xunmeng.pinduoduo.search.s.z;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;
import com.xunmeng.router.Router;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class i {
    public static boolean e(Object obj, int i) {
        JSONArray optJSONArray;
        if (obj instanceof SearchDynamicViewEntity) {
            SearchDynamicViewEntity searchDynamicViewEntity = (SearchDynamicViewEntity) obj;
            String packageName = searchDynamicViewEntity.getPackageName();
            if (searchDynamicViewEntity.isNeedTransfer2Fass()) {
                searchDynamicViewEntity.setDyTemplate(null);
                searchDynamicViewEntity.setDynamicTemplateEntity(null);
            }
            if (packageName != null && !packageName.isEmpty()) {
                Map<String, ? extends ILegoViewTemplateFetchResult.a> b = b(searchDynamicViewEntity.getDyTemplateFaasApi(), packageName);
                if (b == null) {
                    Logger.logI(com.pushsdk.a.d, "\u0005\u00074Mf", "0");
                    return false;
                }
                ILegoViewTemplateFetchResult.a aVar = (ILegoViewTemplateFetchResult.a) com.xunmeng.pinduoduo.aop_defensor.l.h(b, packageName);
                if (aVar != null && !TextUtils.isEmpty(aVar.b)) {
                    if (z.h(aVar.c.optString("android_support_min_version")) && (optJSONArray = aVar.c.optJSONArray("support_list_style")) != null && optJSONArray.length() != 0) {
                        boolean z = false;
                        for (int i2 = 0; i2 < optJSONArray.length(); i2++) {
                            try {
                                Object obj2 = optJSONArray.get(i2);
                                if (obj2 instanceof Integer) {
                                    if (i == p.b((Integer) obj2)) {
                                        z = true;
                                    } else {
                                        z = false;
                                    }
                                    if (z) {
                                        break;
                                    }
                                }
                            } catch (JSONException unused) {
                                return false;
                            }
                        }
                        if (!z) {
                            Logger.logI("Search.LLCH", "support style: " + optJSONArray, "0");
                            return false;
                        }
                        JSONObject optJSONObject = aVar.c.optJSONObject("file_info");
                        if (optJSONObject != null && optJSONObject.length() > 0) {
                            try {
                                optJSONObject.put("template_content", aVar.b);
                                searchDynamicViewEntity.setDyTemplate((JsonElement) JSONFormatUtils.fromJson(aVar.c, JsonElement.class));
                            } catch (JSONException unused2) {
                                return false;
                            }
                        } else {
                            Logger.logI("Search.LLCH", "fileInfoObj: " + optJSONObject, "0");
                        }
                    }
                    return false;
                }
                Logger.logI("Search.LLCH", "fetchResult: " + aVar, "0");
                return false;
            }
            Logger.logI("Search.LLCH", "packageName: " + packageName, "0");
            return false;
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ void g(JsonElement jsonElement, n nVar) {
        if (jsonElement != null) {
            nVar.a(jsonElement);
        } else {
            nVar.b();
        }
    }

    private static List<String> k() {
        ArrayList arrayList = new ArrayList();
        JSONObject f = u.f();
        if (f == null) {
            Logger.logW(com.pushsdk.a.d, "\u0005\u00074LJ", "0");
            arrayList.add("pdd_search_single_iphone_card");
            arrayList.add("pdd_search_single_last_visited_card");
            arrayList.add("pdd_search_single_billboard_card");
            arrayList.add("pdd_search_single_billion_subsidy_aggregation_card");
            arrayList.add("pdd_search_double_col_buy_vegetable");
            arrayList.add("pdd_search_scene_mall_top_list");
            return arrayList;
        }
        JSONArray optJSONArray = f.optJSONArray("package_names");
        if (optJSONArray == null) {
            Logger.logW(com.pushsdk.a.d, "\u0005\u00074LN", "0");
            return arrayList;
        }
        for (int i = 0; i < optJSONArray.length(); i++) {
            try {
                Object obj = optJSONArray.get(i);
                if ((obj instanceof String) && !TextUtils.isEmpty((String) obj)) {
                    arrayList.add((String) obj);
                }
            } catch (JSONException e) {
                Logger.logW("Search.LLCH", "JSONException: " + e, "0");
            }
        }
        return arrayList;
    }

    private static JsonElement l(String str, String str2, int i) {
        JSONArray optJSONArray;
        if (str != null && !str.isEmpty()) {
            Map<String, ? extends ILegoViewTemplateFetchResult.a> b = b(str2, str);
            if (b == null) {
                Logger.logI(com.pushsdk.a.d, "\u0005\u00074Mf", "0");
                return null;
            }
            ILegoViewTemplateFetchResult.a aVar = (ILegoViewTemplateFetchResult.a) com.xunmeng.pinduoduo.aop_defensor.l.h(b, str);
            if (aVar != null && !TextUtils.isEmpty(aVar.b)) {
                if (!z.f(aVar.c.optJSONArray("android_version_black_list")) && z.h(aVar.c.optString("android_support_min_version")) && (optJSONArray = aVar.c.optJSONArray("support_list_style")) != null && optJSONArray.length() != 0) {
                    boolean z = false;
                    for (int i2 = 0; i2 < optJSONArray.length(); i2++) {
                        try {
                            Object obj = optJSONArray.get(i2);
                            if (obj instanceof Integer) {
                                if (i == p.b((Integer) obj)) {
                                    z = true;
                                } else {
                                    z = false;
                                }
                                if (z) {
                                    break;
                                }
                            }
                        } catch (JSONException unused) {
                            return null;
                        }
                    }
                    if (!z) {
                        Logger.logI("Search.LLCH", "support style: " + optJSONArray, "0");
                        return null;
                    }
                    JSONObject optJSONObject = aVar.c.optJSONObject("file_info");
                    if (optJSONObject != null && optJSONObject.length() > 0) {
                        try {
                            optJSONObject.put("template_content", aVar.b);
                            return (JsonElement) JSONFormatUtils.fromJson(aVar.c, JsonElement.class);
                        } catch (JSONException unused2) {
                            return null;
                        }
                    }
                    Logger.logI("Search.LLCH", "fileInfoObj: " + optJSONObject, "0");
                }
                return null;
            }
            Logger.logI("Search.LLCH", "fetchResult: " + aVar, "0");
            return null;
        }
        Logger.logI("Search.LLCH", "packageName: " + str, "0");
        return null;
    }

    public static void a() {
        if (z.i()) {
            return;
        }
        long h = com.xunmeng.pinduoduo.app_search_common.g.i.h();
        if (h == 0) {
            com.xunmeng.pinduoduo.app_search_common.g.i.i();
            h = com.xunmeng.pinduoduo.app_search_common.g.i.h();
        }
        long currentTimeMillis = System.currentTimeMillis();
        long g = u.g();
        if (Math.abs(currentTimeMillis - h) < g) {
            Logger.logI("Search.LLCH", "lastUpdateTime: " + h + ", curTime: " + currentTimeMillis + ", interval: " + g, "0");
            return;
        }
        com.xunmeng.pinduoduo.app_search_common.g.i.i();
        ThreadPool.getInstance().ioTask(ThreadBiz.Search, "Search#preloadLegoTmp", j.f20349a);
    }

    public static Map<String, ? extends ILegoViewTemplateFetchResult.a> b(String str, final String str2) {
        if (z.i()) {
            return null;
        }
        return c(str, new ArrayList<String>(1, str2) { // from class: com.xunmeng.pinduoduo.search.lego.LegoLocalCacheHelper$1
            final /* synthetic */ String val$packageName;

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.val$packageName = str2;
                add(str2);
            }
        });
    }

    public static Map<String, ? extends ILegoViewTemplateFetchResult.a> c(String str, List<String> list) {
        if (!u.c()) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00074Lh", "0");
            return null;
        }
        String j = j(str);
        if (list.isEmpty()) {
            Logger.logW(com.pushsdk.a.d, "\u0005\u00074Li", "0");
            return null;
        }
        return ((ILegoViewTemplateFetchResult) Router.build("lego.ILegoViewTemplateFetchResult").getModuleService(ILegoViewTemplateFetchResult.class)).fetchLegoViewTemplate(j, list, k.b);
    }

    public static void d(final String str, final String str2, final int i, final n nVar) {
        if (Thread.currentThread() == Looper.getMainLooper().getThread()) {
            ThreadPool.getInstance().ioTask(ThreadBiz.Search, "Search#fetchSpecificLegoTmp", new Runnable(str, str2, i, nVar) { // from class: com.xunmeng.pinduoduo.search.lego.m

                /* renamed from: a  reason: collision with root package name */
                private final String f20351a;
                private final String b;
                private final int c;
                private final n d;

                @Override // java.lang.Runnable
                public void run() {
                    i.m(this.f20351a, this.b, this.c, this.d);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f20351a = str;
                    this.b = str2;
                    this.c = i;
                    this.d = nVar;
                }
            });
        } else {
            m(str, str2, i, nVar);
        }
    }

    private static String j(String str) {
        if (TextUtils.isEmpty(str)) {
            str = u.e();
            Logger.logI("Search.LLCH", "fassApi: " + str, "0");
        }
        return com.xunmeng.pinduoduo.aj.b.a(NewBaseApplication.getContext()) + str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void m(String str, String str2, int i, final n nVar) {
        final JsonElement l = l(str, str2, i);
        ThreadPool.getInstance().uiTask(ThreadBiz.Search, "Search#fetchSpecificLegoTmp", new Runnable(l, nVar) { // from class: com.xunmeng.pinduoduo.search.lego.l

            /* renamed from: a  reason: collision with root package name */
            private final JsonElement f20350a;
            private final n b;

            @Override // java.lang.Runnable
            public void run() {
                i.g(this.f20350a, this.b);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f20350a = l;
                this.b = nVar;
            }
        });
    }
}
