package com.xunmeng.pinduoduo.base.activity;

import android.os.Bundle;
import android.os.Process;
import android.os.SystemClock;
import android.support.v4.app.Fragment;
import android.support.v4.app.FragmentActivity;
import android.text.TextUtils;
import android.view.inputmethod.InputMethodManager;
import com.aimi.android.common.interfaces.e;
import com.aimi.android.common.stat.EventTrackInfo;
import com.aimi.android.common.util.h;
import com.google.devtools.build.android.desugar.runtime.ThrowableExtension;
import com.xunmeng.core.ab.AbTest;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.aop_defensor.p;
import com.xunmeng.pinduoduo.base.activity.b;
import com.xunmeng.pinduoduo.basekit.common.NewAppConfig;
import com.xunmeng.pinduoduo.basekit.util.q;
import java.io.Serializable;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* compiled from: Pdd */
@Deprecated
/* loaded from: classes.dex */
public abstract class BaseFragmentActivity extends FragmentActivity implements com.aimi.android.common.interfaces.c, e, b {
    protected static List<String> al;
    protected static boolean ao;
    private static Integer q;

    /* renamed from: a  reason: collision with root package name */
    private boolean f8671a;
    protected long ae;
    protected Map<String, String> ah;
    protected Fragment am;
    protected boolean ap;
    public int aq;
    protected long ad = SystemClock.elapsedRealtime();
    protected Map<String, String> af = new ConcurrentHashMap();
    protected Map<String, String> ag = new HashMap();
    protected Map<String, String> ai = new HashMap(4);
    protected Map<String, String> aj = new HashMap(4);
    protected List<String> ak = new ArrayList(0);
    protected final b an = b.a.c();

    @Override // com.aimi.android.common.interfaces.c
    public Map<String, String> getExPassThroughContext() {
        return getExPassThroughContext(0);
    }

    @Override // com.aimi.android.common.interfaces.c
    public Map<String, String> getPassThroughContext() {
        return getPassThroughContext(0);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public static int getPid() {
        if (q == null) {
            q = Integer.valueOf(Process.myPid());
        }
        return p.b(q);
    }

    private void initPageContext(Bundle bundle) {
        if (bundle != null) {
            Serializable serializable = bundle.getSerializable("key_page_context");
            if (serializable instanceof Map) {
                try {
                    this.af.putAll((Map) serializable);
                } catch (Exception e) {
                    ThrowableExtension.printStackTrace(e);
                }
            }
        }
    }

    private boolean isReferExKey(String str) {
        if (str != null && str.startsWith("_ex_")) {
            return true;
        }
        return false;
    }

    protected void dumpPageContext() {
        printPageContext("pageContext", this.af);
        printPageContext("referPageContext", this.ag);
        printPageContext("injectReferContext", this.ah);
    }

    @Override // com.xunmeng.pinduoduo.base.activity.b
    public Map<String, String> getPageSource(boolean z, int i) {
        return this.an.getPageSource(z, i);
    }

    @Override // com.xunmeng.pinduoduo.base.activity.b
    public int getPageSourceIndex() {
        return this.an.getPageSourceIndex();
    }

    public void initReferPageContext(Map<String, String> map) {
        if (q.f(this.ag)) {
            this.ag = new HashMap();
        }
        this.ag.clear();
        if (map == null) {
            return;
        }
        for (Map.Entry<String, String> entry : map.entrySet()) {
            String key = entry.getKey();
            String value = entry.getValue();
            if (this.ak.contains(key)) {
                l.I(this.ag, "refer_" + key, value);
            } else if (!TextUtils.isEmpty(key) && key.startsWith("refer_")) {
                l.I(this.ag, key, value);
            }
        }
        Map<String, String> map2 = this.ah;
        if (map2 != null) {
            this.ag.putAll(map2);
        }
    }

    public void injectChannelContext(Map<String, String> map) {
        if (this.ah == null) {
            this.ah = new HashMap();
        }
        if (map != null && !map.isEmpty()) {
            for (Map.Entry<String, String> entry : map.entrySet()) {
                if (entry != null) {
                    String key = entry.getKey();
                    String value = entry.getValue();
                    if (isReferChannelKey(key)) {
                        l.I(this.ah, "refer_channel_" + key, value);
                    } else if (isReferExKey(key)) {
                        l.I(this.ah, key.replace("_ex_", "refer_"), value);
                    }
                }
            }
            Map<String, String> map2 = this.ah;
            if (map2 != null) {
                this.ag.putAll(map2);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void printPageContext(String str, Map<String, String> map) {
        if (map == null || map.isEmpty()) {
            return;
        }
        StringBuilder sb = new StringBuilder(str);
        if (!map.isEmpty()) {
            sb.append(" { ");
            for (Map.Entry<String, String> entry : map.entrySet()) {
                sb.append("\"");
                sb.append(entry.getKey());
                sb.append("\"");
                sb.append(":");
                sb.append("\"");
                sb.append(entry.getValue());
                sb.append("\"");
                sb.append(",");
            }
            if (sb.toString().endsWith(",")) {
                sb.deleteCharAt(sb.length() - 1);
            }
            sb.append(" }");
        }
        Logger.logI("Pdd.BaseFragmentActivity", sb.toString(), "0");
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public String reflectGetReferrer() {
        try {
            Field declaredField = Class.forName("android.app.Activity").getDeclaredField("mReferrer");
            declaredField.setAccessible(true);
            return (String) declaredField.get(this);
        } catch (Throwable th) {
            Logger.logE("reflectGetReferrer", l.r(th), "0");
            return null;
        }
    }

    @Override // com.aimi.android.common.interfaces.c
    public void setExPassThroughContext(Map<String, String> map) {
        this.aj.clear();
        if (map != null) {
            this.aj.putAll(map);
        }
    }

    @Override // com.xunmeng.pinduoduo.base.activity.b
    public void setPageSourceMap(int i, Map<String, String> map) {
        this.an.setPageSourceMap(i, map);
    }

    @Override // com.aimi.android.common.interfaces.c
    public void setPassThroughContext(Map<String, String> map) {
        this.ai.clear();
        if (map != null) {
            this.ai.putAll(map);
        }
    }

    public void showKeyboard(boolean z) {
        InputMethodManager inputMethodManager = (InputMethodManager) getSystemService("input_method");
        if (z) {
            if (getCurrentFocus() == null) {
                inputMethodManager.toggleSoftInput(2, 0);
            } else {
                inputMethodManager.showSoftInput(getCurrentFocus(), 0);
            }
        } else if (getCurrentFocus() != null) {
            inputMethodManager.hideSoftInputFromWindow(getCurrentFocus().getWindowToken(), 2);
        }
    }

    public BaseFragmentActivity() {
        boolean z = true;
        if (!NewAppConfig.debuggable() && !com.xunmeng.pinduoduo.e.e.a("ab_base_activity_enable_reload_650", true, true)) {
            z = false;
        }
        this.ap = z;
        this.aq = 0;
    }

    private boolean isReferChannelKey(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        if (al == null) {
            al = Arrays.asList("src", "campaign", "cid", "msgid");
        }
        return al.contains(str);
    }

    protected void dumpMemory() {
        Logger.logI(getClass().getName(), h.b().toString(), "0");
    }

    @Override // com.aimi.android.common.interfaces.c
    public com.aimi.android.common.interfaces.c getEventTrackDelegate() {
        return com.aimi.android.common.interfaces.d.a(this);
    }

    public Map<String, String> getPageContext() {
        String str;
        Fragment currentFragment = currentFragment();
        if (currentFragment instanceof com.aimi.android.common.interfaces.c) {
            return ((com.aimi.android.common.interfaces.c) currentFragment).getPageContext();
        }
        refreshEventTrackInfoToPageContext(this.af);
        if (!this.af.containsKey("page_id")) {
            String str2 = (String) l.h(this.af, "page_sn");
            String str3 = (String) l.h(this.af, "page_name");
            if (!TextUtils.isEmpty(str2)) {
                str = str2 + com.aimi.android.common.stat.c.l();
            } else if (!TextUtils.isEmpty(str3)) {
                str = str3 + com.aimi.android.common.stat.c.l();
            } else {
                str = com.pushsdk.a.d;
            }
            if (!TextUtils.isEmpty(str)) {
                l.I(this.af, "page_id", str);
            }
        }
        return this.af;
    }

    @Override // com.aimi.android.common.interfaces.e
    public String getPageName() {
        Fragment currentFragment = currentFragment();
        if (currentFragment instanceof e) {
            return ((e) currentFragment).getPageName();
        }
        return com.pushsdk.a.d;
    }

    @Override // android.support.v4.app.FragmentActivity, android.app.Activity
    public void onBackPressed() {
        c.a(this);
        showKeyboard(false);
        finish();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.support.v4.app.FragmentActivity, android.support.v4.app.SupportActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        initPageContext(bundle);
        this.ak.add("page_id");
        this.ak.add("page_section");
        this.ak.add("page_element");
        this.ak.add("page_name");
        this.ak.add("page_sn");
        this.ak.add("page_el_sn");
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.support.v4.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        this.f8671a = true;
        dumpMemory();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.app.Activity
    public void onPostCreate(Bundle bundle) {
        super.onPostCreate(bundle);
        dumpPageContext();
        dumpMemory();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.support.v4.app.FragmentActivity, android.support.v4.app.SupportActivity, android.app.Activity
    public void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        if (!this.af.isEmpty() && AbTest.instance().isFlowControl("ab_base_save_page_context_into_os_4590", false)) {
            bundle.putSerializable("key_page_context", (Serializable) this.af);
        }
        if (this.ap) {
            if (com.aimi.android.common.build.b.i() || com.aimi.android.common.build.b.k()) {
                int pid = getPid();
                Logger.logI("Pdd.BaseFragmentActivitysave", "saveInstance=" + this + "pid=" + pid, "0");
                bundle.putInt("key_pdd_pid", pid);
                bundle.putBoolean("key_enable_pid_reload", true);
            }
        }
    }

    protected void refreshEventTrackInfoToPageContext(Map<String, String> map) {
        Field[] declaredFields;
        EventTrackInfo eventTrackInfo;
        try {
            for (Field field : getClass().getDeclaredFields()) {
                if (field.isAnnotationPresent(EventTrackInfo.class) && (eventTrackInfo = (EventTrackInfo) field.getAnnotation(EventTrackInfo.class)) != null) {
                    String key = eventTrackInfo.key();
                    String value = eventTrackInfo.value();
                    if (TextUtils.isEmpty(value)) {
                        field.setAccessible(true);
                        value = String.valueOf(field.get(this));
                    }
                    map.put(key, value);
                }
            }
        } catch (Throwable th) {
            l.r(th);
        }
    }

    public Fragment currentFragment() {
        return this.am;
    }

    @Override // com.aimi.android.common.interfaces.c
    public Map<String, String> getReferPageContext() {
        return this.ag;
    }

    @Deprecated
    public boolean isDestroy() {
        return this.f8671a;
    }

    public boolean isInBackground() {
        return ao;
    }

    @Override // com.aimi.android.common.interfaces.c
    public Map<String, String> getExPassThroughContext(int i) {
        return this.aj;
    }

    @Override // com.aimi.android.common.interfaces.c
    public Map<String, String> getPassThroughContext(int i) {
        return this.ai;
    }

    public void setPageContextDelegate(com.aimi.android.common.interfaces.c cVar) {
    }
}
