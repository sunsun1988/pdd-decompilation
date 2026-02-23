package com.xunmeng.pinduoduo.debug.a;

import android.app.PddActivityThread;
import android.content.Context;
import android.database.ContentObserver;
import android.net.Uri;
import android.os.Environment;
import android.os.Handler;
import android.text.TextUtils;
import com.aimi.android.common.http.HttpCall;
import com.aimi.android.common.util.ToastUtil;
import com.aimi.android.common.util.h;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.core.a.a;
import com.xunmeng.core.ab.AbTest;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pdd_av_foundation.pddvideocapturekitapi.base.service.EditAndPublishJsService;
import com.xunmeng.pinduoduo.adapter_sdk.message.BotMessageConstants;
import com.xunmeng.pinduoduo.aop_defensor.i;
import com.xunmeng.pinduoduo.aop_defensor.k;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.aop_defensor.p;
import com.xunmeng.pinduoduo.api_login.LoginInfo;
import com.xunmeng.pinduoduo.base.fragment.BaseFragment;
import com.xunmeng.pinduoduo.basekit.message.Message0;
import com.xunmeng.pinduoduo.basekit.message.MessageCenter;
import com.xunmeng.pinduoduo.basekit.message.MessageReceiver;
import com.xunmeng.pinduoduo.basekit.util.JSONFormatUtils;
import com.xunmeng.pinduoduo.basekit.util.StringUtil;
import com.xunmeng.pinduoduo.common_upgrade.upgrade.bean.PatchUpgradeInfo;
import com.xunmeng.pinduoduo.permission.scene_manager.f;
import com.xunmeng.pinduoduo.putils.NewBaseApplication;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;
import com.xunmeng.pinduoduo.util.ImString;
import java.io.File;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import org.json.JSONException;
import org.json.JSONObject;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class d extends ContentObserver implements MessageReceiver {

    /* renamed from: a  reason: collision with root package name */
    final boolean f13904a;
    private final Context f;

    @Override // com.xunmeng.pinduoduo.basekit.message.MessageReceiver
    public void onReceive(Message0 message0) {
        char c = 0;
        Logger.logI(com.pushsdk.a.d, "\u0005\u00073ik\u0005\u0007%s\u0005\u0007%s", "0", message0.name, message0.payload);
        String str = message0.name;
        if (((l.i(str) == -844089281 && l.R(str, BotMessageConstants.APP_GO_TO_FRONT)) ? (char) 65535 : (char) 65535) == 0) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00073iw", "0");
            onChange(true, com.xunmeng.pinduoduo.bridge.a.f8862a.buildUpon().appendPath("scan_debugger.scan_qr_code_result").build());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: g */
    public void d() {
        String str;
        try {
            File file = new File(com.xunmeng.pinduoduo.sensitive_api.storage.a.b(Environment.DIRECTORY_DOWNLOADS, "htj"), "debug");
            String currentProcessName = PddActivityThread.currentProcessName();
            if (currentProcessName != null && currentProcessName.contains(":")) {
                str = currentProcessName.replace(":", "_");
            } else {
                str = currentProcessName + "_main";
            }
            File file2 = new File(file, str + "_thread.txt");
            StringBuilder sb = new StringBuilder(4096);
            b(sb);
            sb.append("\n\n");
            sb.append(h.a(PddActivityThread.currentApplication()));
            com.aimi.android.common.util.g.e(file2.getAbsolutePath(), sb.toString().getBytes());
            sb.setLength(0);
            com.aimi.android.common.util.g.a("/proc/self/status", new File(file, str + "_stauts.txt").getAbsolutePath());
        } catch (Exception e) {
            Logger.e("Debug.PddObserver", e);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: i */
    public void e() {
        try {
            File file = new File(new File(com.xunmeng.pinduoduo.sensitive_api.storage.a.b(Environment.DIRECTORY_DOWNLOADS, "htj"), "debug"), "pddInternalFile.zip");
            File parentFile = NewBaseApplication.c().getFilesDir().getParentFile();
            if (parentFile != null) {
                new g(file).a(parentFile);
            }
        } catch (Exception e) {
            Logger.e("Debug.PddObserver", e);
        }
    }

    @Override // android.database.ContentObserver
    public void onChange(boolean z, Uri uri) {
        String path;
        String str;
        String str2;
        String str3;
        super.onChange(z, uri);
        if (uri == null) {
            path = null;
        } else {
            path = uri.getPath();
        }
        if (TextUtils.isEmpty(path)) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00073gM", "0");
            return;
        }
        if (path.startsWith("/")) {
            path = i.a(path, 1);
        }
        if (com.xunmeng.pinduoduo.bridge.c.a().c(path)) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00073gZ\u0005\u0007%s", "0", path);
            return;
        }
        String w = com.xunmeng.pinduoduo.bridge.a.w(path);
        if (w == null) {
            w = com.pushsdk.a.d;
        }
        com.xunmeng.pinduoduo.bridge.a.d(NewBaseApplication.getContext());
        String w2 = com.xunmeng.pinduoduo.bridge.a.w(path);
        if (w2 == null) {
            w2 = com.pushsdk.a.d;
        }
        if (this.f13904a && path.endsWith("scan_debugger.scan_qr_code_result") && z) {
            if (TextUtils.isEmpty(w2)) {
                Logger.logI(com.pushsdk.a.d, "\u0005\u00073h0", "0");
                return;
            }
            try {
                str2 = k.a(w).optString(BaseFragment.EXTRA_KEY_PUSH_URL);
            } catch (JSONException e) {
                e = e;
                str2 = com.pushsdk.a.d;
            }
            try {
                str3 = k.a(w2).optString(BaseFragment.EXTRA_KEY_PUSH_URL);
            } catch (JSONException e2) {
                e = e2;
                Logger.i("Debug.PddObserver", e);
                str3 = com.pushsdk.a.d;
                Logger.logI(com.pushsdk.a.d, "\u0005\u00073ho\u0005\u0007%s\u0005\u0007%s", "0", str2, str3);
                if (!TextUtils.equals(str2, str3)) {
                }
                Logger.logI(com.pushsdk.a.d, "\u0005\u00073hz", "0");
                return;
            }
            Logger.logI(com.pushsdk.a.d, "\u0005\u00073ho\u0005\u0007%s\u0005\u0007%s", "0", str2, str3);
            if (!TextUtils.equals(str2, str3) || TextUtils.isEmpty(str3)) {
                Logger.logI(com.pushsdk.a.d, "\u0005\u00073hz", "0");
                return;
            }
        }
        if (this.f13904a) {
            Logger.logI("Debug.PddObserver", com.xunmeng.pinduoduo.aop_defensor.h.h("onChange path:%s, value:%s->%s", path, w, w2), "0");
            Message0 message0 = new Message0(BotMessageConstants.HTJ_VALUE_CHANGED);
            message0.put("key", path);
            message0.put("oldValue", w);
            message0.put("newValue", w2);
            MessageCenter.getInstance().send(message0);
        }
        if (!com.xunmeng.pinduoduo.bridge.a.f()) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00073hA", "0");
            return;
        }
        if (l.R(path, "log.log_level")) {
            PLog.setLevel(com.xunmeng.pinduoduo.bridge.a.z(path));
        }
        com.xunmeng.pinduoduo.vita.a.b e3 = com.xunmeng.pinduoduo.vita.a.a.e();
        if (e3 != null) {
            e3.a(path);
        }
        com.xunmeng.pinduoduo.arch.config.scandebugger.c cVar = com.xunmeng.pinduoduo.arch.config.scandebugger.d.f8275a;
        if (cVar != null) {
            cVar.a(path);
        }
        if (l.R("common.hotfix_file", path)) {
            if (!this.f13904a) {
                return;
            }
            Context context = this.f;
            if (context != null) {
                com.xunmeng.pinduoduo.volantis.kenithelper.a.i(context);
            }
            if (!h(NewBaseApplication.getContext())) {
                Logger.logE("Debug.PddObserver", ImString.get(R.string.app_debug_no_permission), "0");
                j(R.string.app_debug_no_permission);
            } else if (l.G(new File(com.xunmeng.pinduoduo.sensitive_api.storage.a.a("htj"), w2))) {
                j(R.string.app_debug_start_patch);
                Logger.logE("Debug.PddObserver", ImString.get(R.string.app_debug_start_patch), "0");
            } else {
                Logger.logE("Debug.PddObserver", ImString.get(R.string.app_debug_no_patch), "0");
                j(R.string.app_debug_no_patch);
            }
        } else if (l.R("common.delete_patch", path)) {
            a.InterfaceC0181a a2 = com.xunmeng.core.a.b.c().a("pdd_volantis_upgrade_conf", true);
            com.xunmeng.pinduoduo.volantis.kenithelper.a.i(this.f);
            a2.i("patch_version", 0L);
            a2.i("patching_version", 0L);
        } else if (l.R("common.scan_patch", path)) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00073hO", "0");
            try {
                if (!this.f13904a) {
                    return;
                }
                PatchUpgradeInfo patchUpgradeInfo = (PatchUpgradeInfo) JSONFormatUtils.getGson().fromJson(w2, (Class<Object>) PatchUpgradeInfo.class);
                patchUpgradeInfo.isDebug = true;
                int i = patchUpgradeInfo.type;
                if (i != 0) {
                    if (i == 3) {
                        com.android.efix.load.e.e(this.f).x(patchUpgradeInfo);
                    }
                } else {
                    com.xunmeng.pinduoduo.volantis.c.a.c(this.f).x(patchUpgradeInfo);
                }
                j(R.string.app_debug_start_patch);
            } catch (Exception e4) {
                Logger.i("Debug.PddObserver", e4);
            }
        } else if (l.R("common.copy_file", path)) {
            if (!h(NewBaseApplication.getContext())) {
                Logger.logE("Debug.PddObserver", ImString.get(R.string.app_debug_no_permission), "0");
                j(R.string.app_debug_no_permission);
                return;
            }
            File file = new File(com.xunmeng.pinduoduo.sensitive_api.storage.a.b(Environment.DIRECTORY_DOWNLOADS, "htj"), "debug");
            if (!l.G(file)) {
                com.xunmeng.pinduoduo.app_storage.monitor.a.a(file, "com.xunmeng.pinduoduo.debug.hutaojie.a_0#onChange");
            }
            if (this.f13904a) {
                ThreadPool.getInstance().ioTask(ThreadBiz.HTJ, "PddObserver#onChange#copyInternalFile", new Runnable(this) { // from class: com.xunmeng.pinduoduo.debug.a.e

                    /* renamed from: a  reason: collision with root package name */
                    private final d f13906a;

                    @Override // java.lang.Runnable
                    public void run() {
                        this.f13906a.e();
                    }

                    /* JADX INFO: Access modifiers changed from: package-private */
                    {
                        this.f13906a = this;
                    }
                });
            }
        } else if (l.R("common.ab_switch", path)) {
            if (!TextUtils.isEmpty(w2)) {
                try {
                    JSONObject jSONObject = new JSONObject(w2);
                    String optString = jSONObject.optString("key");
                    if (!TextUtils.isEmpty(optString)) {
                        boolean optBoolean = jSONObject.optBoolean("value");
                        boolean isFlowControl = AbTest.instance().isFlowControl(optString, false);
                        if (isFlowControl != AbTest.instance().isFlowControl(optString, true) || isFlowControl != optBoolean) {
                            AbTest.optional().b(optString);
                        }
                        String format = ImString.format(R.string.app_debug_ab_hint, optString, Boolean.valueOf(optBoolean));
                        Logger.logE("Debug.PddObserver", format, "0");
                        ToastUtil.showCustomToast(format);
                        MessageCenter.getInstance().send(new Message0("APOLLO_AB_CHANGED"));
                    }
                } catch (Exception e5) {
                    Logger.e("Debug.PddObserver", e5);
                }
            }
        } else if (l.R("common.white_list", path)) {
            AbTest.optional().a(com.xunmeng.pinduoduo.aop_defensor.h.g(w2));
            MessageCenter.getInstance().send(new Message0("APOLLO_AB_CHANGED"));
        } else if (l.R("common.dump_thread", path)) {
            if (!h(NewBaseApplication.getContext())) {
                Logger.logE("Debug.PddObserver", ImString.get(R.string.app_debug_no_permission), "0");
                j(R.string.app_debug_no_permission);
                return;
            }
            File file2 = new File(com.xunmeng.pinduoduo.sensitive_api.storage.a.b(Environment.DIRECTORY_DOWNLOADS, "htj"), "debug");
            if (!l.G(file2)) {
                com.xunmeng.pinduoduo.app_storage.monitor.a.a(file2, "com.xunmeng.pinduoduo.debug.hutaojie.a_0#onChange");
            }
            ThreadPool.getInstance().ioTask(ThreadBiz.HTJ, "PddObserver#onChange#dumpStatus", new Runnable(this) { // from class: com.xunmeng.pinduoduo.debug.a.f

                /* renamed from: a  reason: collision with root package name */
                private final d f13907a;

                @Override // java.lang.Runnable
                public void run() {
                    this.f13907a.d();
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f13907a = this;
                }
            });
        } else if (l.R(path, "log.log_2_logcat")) {
            PLog.setLogToLocat(p.g(com.xunmeng.pinduoduo.bridge.a.x("log.log_2_logcat")));
        } else if (!l.R(path, "common.rec_type") && !l.R(path, "common.search_type")) {
            if (l.R(path, "network.https_open")) {
                boolean g = p.g(com.xunmeng.pinduoduo.bridge.a.x("network.https_open"));
                com.aimi.android.common.http.policy.a.b().h(g);
                com.aimi.android.common.http.policy.a.b().f(g);
            } else if (l.R(path, "qq_auth.result")) {
                LoginInfo loginInfo = new LoginInfo();
                loginInfo.loginType = LoginInfo.LoginType.QQ;
                loginInfo.result = com.xunmeng.pinduoduo.bridge.a.z("qq_auth.result");
                if (loginInfo.result == 1) {
                    String w3 = com.xunmeng.pinduoduo.bridge.a.w("qq_auth.info");
                    Logger.logI(com.pushsdk.a.d, "\u0005\u00073hY\u0005\u0007%s", "0", w3);
                    try {
                        loginInfo.authInfo = k.a(w3);
                    } catch (JSONException unused) {
                        Logger.logE(com.pushsdk.a.d, "\u0005\u00073hZ\u0005\u0007%s", "0", w3);
                        loginInfo.result = 2;
                    }
                }
                if (l.R("htj_qqsync", loginInfo.authInfo.optString(EditAndPublishJsService.LEGO_REQUEST_NAME_ACTION))) {
                    str = "auth_message";
                } else {
                    str = "login_message";
                }
                Message0 message02 = new Message0(str);
                message02.put("extra", loginInfo);
                MessageCenter.getInstance().send(message02);
            }
        } else {
            c();
        }
    }

    public d(Context context, Handler handler) {
        super(handler);
        String currentProcessName = PddActivityThread.currentProcessName();
        String F = l.F(context);
        this.f = context;
        boolean equals = TextUtils.equals(currentProcessName, F);
        this.f13904a = equals;
        if (equals) {
            MessageCenter.getInstance().register(this, BotMessageConstants.APP_GO_TO_FRONT);
        }
    }

    private boolean h(Context context) {
        if (com.xunmeng.pinduoduo.permission.scene_manager.f.a(com.xunmeng.pinduoduo.permission.scene_manager.a.f().a("htj").b("android.permission.WRITE_EXTERNAL_STORAGE")) == f.a.d) {
            return true;
        }
        return false;
    }

    private void j(int i) {
        try {
            ToastUtil.showCustomToast(ImString.getStringForAop(NewBaseApplication.getContext(), i));
        } catch (Exception e) {
            Logger.e("Debug.PddObserver", e);
        }
    }

    void b(StringBuilder sb) {
        Map<Thread, StackTraceElement[]> allStackTraces = Thread.getAllStackTraces();
        sb.append("Thread.getAllStackTraces count: ");
        sb.append(l.M(allStackTraces));
        sb.append("\n");
        sb.append("\n");
        Set<Thread> keySet = allStackTraces.keySet();
        ArrayList arrayList = new ArrayList(keySet.size());
        for (Thread thread : keySet) {
            arrayList.add(thread.getName() + " State " + thread.getState());
        }
        if (!arrayList.isEmpty()) {
            Collections.sort(arrayList);
            Iterator V = l.V(arrayList);
            while (V.hasNext()) {
                sb.append((String) V.next());
                sb.append("\n");
            }
            sb.append("\n");
        }
        int i = 1;
        for (Thread thread2 : keySet) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append("NO.");
            int i2 = i + 1;
            sb2.append(i);
            sb2.append(" [");
            sb2.append(thread2.getName());
            sb2.append("] tid: ");
            sb2.append(thread2.getId());
            sb2.append(" state: ");
            sb2.append(thread2.getState());
            String sb3 = sb2.toString();
            Logger.logI("Debug.PddObserver", sb3, "0");
            StackTraceElement[] stackTraceElementArr = (StackTraceElement[]) l.h(allStackTraces, thread2);
            if (stackTraceElementArr != null) {
                sb.append(sb3);
                sb.append("\n");
                for (StackTraceElement stackTraceElement : stackTraceElementArr) {
                    Logger.logI("Debug.PddObserver", stackTraceElement.toString(), "0");
                    sb.append(stackTraceElement.toString());
                    sb.append("\n");
                }
                Logger.logI("Debug.PddObserver", "\r\n", "0");
                sb.append("\r\n");
                sb.append("\n");
            }
            i = i2;
        }
    }

    public void c() {
        String str;
        if (!com.xunmeng.pinduoduo.bridge.a.f()) {
            return;
        }
        int z = com.xunmeng.pinduoduo.bridge.a.z("common.rec_type");
        int z2 = com.xunmeng.pinduoduo.bridge.a.z("common.search_type");
        String str2 = com.pushsdk.a.d;
        if (z == 1) {
            str = "rec=rec";
        } else if (z == 2) {
            str = "rec=xrec";
        } else if (z == 3) {
            str = "rec=arec";
        } else if (z == 4) {
            str = "rec=brec";
        } else {
            str = com.pushsdk.a.d;
        }
        if (z2 == 1) {
            str2 = "search=search";
        } else if (z2 == 2) {
            str2 = "search=xsearch";
        } else if (z2 == 3) {
            str2 = "search=bsearch";
        }
        if (!StringUtil.isEmpty(str) && !StringUtil.isEmpty(str2)) {
            str = str + ";";
        }
        final String str3 = str + str2;
        if (StringUtil.isEmpty(str3)) {
            HttpCall.removeExtraCommonHeader("chiru-org");
            return;
        }
        HttpCall.addExtraCommonHeader("chiru-org", str3);
        com.xunmeng.pinduoduo.web.p.b.a().b(new com.xunmeng.pinduoduo.web.p.a() { // from class: com.xunmeng.pinduoduo.debug.a.d.1
            @Override // com.xunmeng.pinduoduo.web.p.a
            public Map<String, String> c(String str4) {
                HashMap hashMap = new HashMap();
                l.I(hashMap, r2, str3);
                return hashMap;
            }
        });
    }
}
