package com.xunmeng.pinduoduo.app_default_home.util;

import android.support.v7.widget.LinearLayoutManager;
import android.support.v7.widget.RecyclerView;
import android.support.v7.widget.StaggeredGridLayoutManager;
import android.support.v7.widget.aa;
import android.text.TextUtils;
import android.view.View;
import com.google.devtools.build.android.desugar.runtime.ThrowableExtension;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.pinduoduo.aop_defensor.r;
import com.xunmeng.pinduoduo.app_default_home.dualcolumn.body.HomeBodyEntity;
import com.xunmeng.pinduoduo.basekit.commonutil.MD5Utils;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;
import java.io.UnsupportedEncodingException;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class i {

    /* renamed from: a  reason: collision with root package name */
    public static com.android.efix.a f7271a;

    public static void b() {
        if (com.android.efix.d.c(new Object[0], null, f7271a, true, 3746).f1422a) {
            return;
        }
        try {
            com.aimi.android.common.util.c.f1119a.remove(MD5Utils.digest("key_home_page_product"));
            com.aimi.android.common.util.c.f1119a.remove(MD5Utils.digest("home_top_banner_0821"));
            com.aimi.android.common.util.c.f1119a.remove(MD5Utils.digest("home_activity_banner_0703"));
            com.aimi.android.common.util.c.f1119a.remove(MD5Utils.digest("cache_key_home_icon_0829"));
        } catch (Exception e) {
            PLog.e("PddHome.DefaultHomeFragmentUtil", e);
        }
    }

    public static int c(RecyclerView recyclerView) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{recyclerView}, null, f7271a, true, 3748);
        if (c.f1422a) {
            return ((Integer) c.b).intValue();
        }
        if (recyclerView == null) {
            PLog.logE(com.pushsdk.a.d, "\u0005\u000723J", "0");
            return -1;
        }
        RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
        if (layoutManager instanceof LinearLayoutManager) {
            return ((LinearLayoutManager) layoutManager).findFirstCompletelyVisibleItemPosition();
        }
        if (!(layoutManager instanceof StaggeredGridLayoutManager)) {
            return -1;
        }
        int[] u = ((StaggeredGridLayoutManager) layoutManager).u(null);
        return Math.min(com.xunmeng.pinduoduo.aop_defensor.l.b(u, 0), com.xunmeng.pinduoduo.aop_defensor.l.b(u, u.length - 1));
    }

    public static int d(RecyclerView recyclerView) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{recyclerView}, null, f7271a, true, 3750);
        if (c.f1422a) {
            return ((Integer) c.b).intValue();
        }
        if (recyclerView == null) {
            PLog.logE(com.pushsdk.a.d, "\u0005\u0007249", "0");
            return -1;
        }
        RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
        if (layoutManager instanceof LinearLayoutManager) {
            return ((LinearLayoutManager) layoutManager).findLastVisibleItemPosition();
        }
        if (!(layoutManager instanceof StaggeredGridLayoutManager)) {
            return -1;
        }
        int[] v = ((StaggeredGridLayoutManager) layoutManager).v(null);
        return Math.max(com.xunmeng.pinduoduo.aop_defensor.l.b(v, 0), com.xunmeng.pinduoduo.aop_defensor.l.b(v, v.length - 1));
    }

    public static int e(RecyclerView recyclerView) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{recyclerView}, null, f7271a, true, 3752);
        if (c.f1422a) {
            return ((Integer) c.b).intValue();
        }
        if (recyclerView == null) {
            PLog.logE(com.pushsdk.a.d, "\u0005\u000724k", "0");
            return -1;
        }
        RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
        if (layoutManager instanceof LinearLayoutManager) {
            return ((LinearLayoutManager) layoutManager).findFirstVisibleItemPosition();
        }
        if (!(layoutManager instanceof StaggeredGridLayoutManager)) {
            return -1;
        }
        int[] t = ((StaggeredGridLayoutManager) layoutManager).t(null);
        return Math.min(com.xunmeng.pinduoduo.aop_defensor.l.b(t, 0), com.xunmeng.pinduoduo.aop_defensor.l.b(t, t.length - 1));
    }

    public static HashMap<String, String> f(JSONObject jSONObject) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{jSONObject}, null, f7271a, true, 3756);
        if (c.f1422a) {
            return (HashMap) c.b;
        }
        if (jSONObject == null) {
            return null;
        }
        HashMap<String, String> hashMap = new HashMap<>();
        Iterator<String> keys = jSONObject.keys();
        while (keys.hasNext()) {
            String next = keys.next();
            Object opt = jSONObject.opt(next);
            if (opt != null) {
                com.xunmeng.pinduoduo.aop_defensor.l.K(hashMap, next, opt.toString());
            }
        }
        return hashMap;
    }

    public static void g(Map<String, String> map, JsonObject jsonObject) {
        if (com.android.efix.d.c(new Object[]{map, jsonObject}, null, f7271a, true, 3760).f1422a) {
            return;
        }
        for (Map.Entry<String, JsonElement> entry : jsonObject.entrySet()) {
            if (entry != null) {
                String key = entry.getKey();
                JsonElement value = entry.getValue();
                if (!TextUtils.isEmpty(key) && value != null && !TextUtils.isEmpty(value.toString())) {
                    com.xunmeng.pinduoduo.aop_defensor.l.I(map, key, com.xunmeng.pinduoduo.basekit.util.l.b(value));
                }
            }
        }
    }

    public static boolean h(String str) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{str}, null, f7271a, true, 3763);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return com.xunmeng.pinduoduo.aop_defensor.l.R("rec", str);
    }

    public static boolean i(String str) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{str}, null, f7271a, true, 3764);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return com.xunmeng.pinduoduo.aop_defensor.l.R("arec", str);
    }

    public static boolean j(String str) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{str}, null, f7271a, true, 3766);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return com.xunmeng.pinduoduo.aop_defensor.l.R("brec", str);
    }

    public static int k(int i) {
        if (i != -1) {
            if (i == 0) {
                return 10;
            }
            return i;
        }
        return 14;
    }

    public static void l(Map<String, String> map, Map<String, String> map2) {
        if (!com.android.efix.d.c(new Object[]{map, map2}, null, f7271a, true, 3768).f1422a && map != null && map2 != null) {
            for (Map.Entry<String, String> entry : map2.entrySet()) {
                String key = entry.getKey();
                String value = entry.getValue();
                if (!TextUtils.isEmpty(key) && !TextUtils.isEmpty(value)) {
                    com.xunmeng.pinduoduo.aop_defensor.l.I(map, key, value);
                }
            }
        }
    }

    public static void m(Map<String, String> map, String str, String str2) {
        if (!com.android.efix.d.c(new Object[]{map, str, str2}, null, f7271a, true, 3770).f1422a && map != null && !TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
            com.xunmeng.pinduoduo.aop_defensor.l.I(map, str, str2);
        }
    }

    public static Map<String, String> n(JSONObject jSONObject) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{jSONObject}, null, f7271a, true, 3771);
        if (c.f1422a) {
            return (Map) c.b;
        }
        HashMap hashMap = new HashMap();
        if (jSONObject != null) {
            Iterator<String> keys = jSONObject.keys();
            while (keys.hasNext()) {
                try {
                    String next = keys.next();
                    m(hashMap, next, r.d(jSONObject.getString(next), "UTF-8"));
                } catch (UnsupportedEncodingException e) {
                    ThrowableExtension.printStackTrace(e);
                } catch (JSONException e2) {
                    ThrowableExtension.printStackTrace(e2);
                }
            }
        }
        return hashMap;
    }

    public static void o(String str, Runnable runnable) {
        if (com.android.efix.d.c(new Object[]{str, runnable}, null, f7271a, true, 3773).f1422a) {
            return;
        }
        ThreadPool.getInstance().uiTask(ThreadBiz.Home, str, runnable);
    }

    public static void p(String str, Runnable runnable) {
        if (com.android.efix.d.c(new Object[]{str, runnable}, null, f7271a, true, 3775).f1422a) {
            return;
        }
        ThreadPool.getInstance().ioTask(ThreadBiz.Home, str, runnable);
    }

    public static void q(List<HomeBodyEntity> list, List<HomeBodyEntity> list2) {
        if (!com.android.efix.d.c(new Object[]{list, list2}, null, f7271a, true, 3777).f1422a && list != null && list2 != null) {
            Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(list2);
            if (b.t()) {
                HashSet hashSet = new HashSet(list);
                while (V.hasNext()) {
                    HomeBodyEntity homeBodyEntity = (HomeBodyEntity) V.next();
                    if (hashSet.contains(homeBodyEntity)) {
                        V.remove();
                        PLog.logI("PddHome.DefaultHomeFragmentUtil", "removeDuplicate oriEntity is " + homeBodyEntity.toSimpleString() + ", duplicate is " + homeBodyEntity.toSimpleString(), "0");
                    }
                }
                return;
            }
            while (V.hasNext()) {
                HomeBodyEntity homeBodyEntity2 = (HomeBodyEntity) V.next();
                int indexOf = list.indexOf(homeBodyEntity2);
                if (indexOf >= 0 && indexOf < com.xunmeng.pinduoduo.aop_defensor.l.u(list)) {
                    V.remove();
                    PLog.logI("PddHome.DefaultHomeFragmentUtil", "removeDuplicate oriEntity is " + ((HomeBodyEntity) com.xunmeng.pinduoduo.aop_defensor.l.y(list, indexOf)).toSimpleString() + ", duplicate is " + homeBodyEntity2.toSimpleString(), "0");
                }
            }
        }
    }

    public static int r(String str, com.xunmeng.pinduoduo.app_default_home.a.b.d dVar) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{str, dVar}, null, f7271a, true, 3782);
        if (c.f1422a) {
            return ((Integer) c.b).intValue();
        }
        if (!TextUtils.isEmpty(str) && dVar != null) {
            List<HomeBodyEntity> a2 = dVar.a();
            for (int i = 0; i < com.xunmeng.pinduoduo.aop_defensor.l.u(a2); i++) {
                HomeBodyEntity homeBodyEntity = (HomeBodyEntity) com.xunmeng.pinduoduo.aop_defensor.l.y(a2, i);
                if (homeBodyEntity != null && TextUtils.equals(str, homeBodyEntity.getGoodsId())) {
                    return i;
                }
            }
        }
        return -1;
    }

    public static void s(RecyclerView recyclerView, int i, int i2) {
        if (com.android.efix.d.c(new Object[]{recyclerView, new Integer(i), new Integer(i2)}, null, f7271a, true, 3784).f1422a || recyclerView == null) {
            return;
        }
        RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
        if (layoutManager instanceof StaggeredGridLayoutManager) {
            ((StaggeredGridLayoutManager) layoutManager).C(i, -i2);
        }
    }

    public static void t(final RecyclerView recyclerView, final int i, int i2, final int i3, final int i4, boolean z) {
        if (com.android.efix.d.c(new Object[]{recyclerView, new Integer(i), new Integer(i2), new Integer(i3), new Integer(i4), new Byte(z ? (byte) 1 : (byte) 0)}, null, f7271a, true, 3786).f1422a || recyclerView == null) {
            return;
        }
        PLog.logI("PddHome.DefaultHomeFragmentUtil", "scrollToPosition " + i + " with middlePosition " + i2, "0");
        final RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
        if (layoutManager instanceof StaggeredGridLayoutManager) {
            int e = e(recyclerView);
            if (e >= 0) {
                if (e > i2) {
                    recyclerView.scrollToPosition(i2);
                }
                Runnable runnable = new Runnable(i3, recyclerView, i, i4, layoutManager) { // from class: com.xunmeng.pinduoduo.app_default_home.util.j

                    /* renamed from: a  reason: collision with root package name */
                    private final int f7272a;
                    private final RecyclerView b;
                    private final int c;
                    private final int d;
                    private final RecyclerView.LayoutManager e;

                    @Override // java.lang.Runnable
                    public void run() {
                        i.u(this.f7272a, this.b, this.c, this.d, this.e);
                    }

                    /* JADX INFO: Access modifiers changed from: package-private */
                    {
                        this.f7272a = i3;
                        this.b = recyclerView;
                        this.c = i;
                        this.d = i4;
                        this.e = layoutManager;
                    }
                };
                if (z) {
                    ThreadPool.getInstance().uiTaskDelay(ThreadBiz.Home, "DefaultHomeUtil#smoothScrollToPositionWithOffset", runnable, 100L);
                    return;
                } else {
                    ThreadPool.getInstance().uiTask(ThreadBiz.Home, "DefaultHomeUtil#smoothScrollToPositionWithOffset", runnable);
                    return;
                }
            }
            PLog.logE(com.pushsdk.a.d, "\u0005\u000724G", "0");
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ void u(final int i, RecyclerView recyclerView, int i2, final int i3, RecyclerView.LayoutManager layoutManager) {
        if (com.xunmeng.pinduoduo.home.base.util.a.h()) {
            com.xunmeng.pinduoduo.home.base.b.b.b().n(false);
        }
        if (i == 0) {
            recyclerView.smoothScrollToPosition(i2);
            return;
        }
        aa aaVar = new aa(recyclerView.getContext()) { // from class: com.xunmeng.pinduoduo.app_default_home.util.i.1
            public static com.android.efix.a s;

            @Override // android.support.v7.widget.aa, android.support.v7.widget.RecyclerView.n
            public void g(View view, RecyclerView.State state, RecyclerView.n.a aVar) {
                if (com.android.efix.d.c(new Object[]{view, state, aVar}, this, s, false, 3739).f1422a) {
                    return;
                }
                super.g(view, state, aVar);
                int r = r(view, m());
                int q = q(view, -1);
                int k = k((int) Math.sqrt((r * r) + (q * q)));
                if (k > 0) {
                    aVar.d(-r, (-q) - i, k + Math.max(0, i3), this.b);
                }
            }
        };
        aaVar.u(i2);
        layoutManager.startSmoothScroll(aaVar);
    }
}
