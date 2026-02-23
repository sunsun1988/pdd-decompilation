package com.xunmeng.pinduoduo.apm.crash.service;

import android.app.IntentService;
import android.content.Intent;
import android.text.TextUtils;
import android.util.Log;
import com.xunmeng.pdd_av_foundation.pddlive.common.messagelist.rich.LiveChatRichSpan;
import com.xunmeng.pinduoduo.aop_defensor.j;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.apm.common.b;
import com.xunmeng.pinduoduo.apm.common.b.e;
import com.xunmeng.pinduoduo.apm.common.utils.d;
import com.xunmeng.pinduoduo.apm.common.utils.g;
import com.xunmeng.pinduoduo.apm.crash.a.a;
import com.xunmeng.pinduoduo.apm.crash.core.c;
import com.xunmeng.pinduoduo.apm.crash.data.CrashIntent;
import java.io.File;
import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class CrashReportIntentService extends IntentService {
    public CrashReportIntentService() {
        super("CrashReportIntentService");
    }

    private void b(Intent intent) {
        final File file;
        JSONObject jSONObject;
        try {
            final CrashIntent crashIntent = (CrashIntent) intent.getParcelableExtra("crashIntent");
            if (crashIntent == null) {
                b.d("Papm.Crash.Report.Service", "crash intent is null ");
                c();
                return;
            }
            final boolean booleanExtra = intent.getBooleanExtra("hasCrashInfo", false);
            b.d("Papm.Crash.Report.Service", "extraHasCrashInfo: " + booleanExtra);
            JSONObject jSONObject2 = null;
            if (booleanExtra) {
                String stringExtra = intent.getStringExtra("crashInfo");
                if (!TextUtils.isEmpty(stringExtra)) {
                    jSONObject = new JSONObject(stringExtra);
                } else {
                    jSONObject = null;
                }
                file = null;
                jSONObject2 = jSONObject;
            } else {
                String i = crashIntent.i();
                if (!TextUtils.isEmpty(i)) {
                    File file2 = new File(i);
                    file = file2;
                    jSONObject2 = c.o(file2);
                } else {
                    file = null;
                }
            }
            if (jSONObject2 == null) {
                b.d("Papm.Crash.Report.Service", "read json obj is null ");
                c();
                return;
            }
            final long optLong = 1000 * jSONObject2.optJSONObject(LiveChatRichSpan.CONTENT_TYPE_CONTENT).optJSONObject("crashInfoBase").optLong("crashTime");
            final String optString = jSONObject2.optJSONObject(LiveChatRichSpan.CONTENT_TYPE_CONTENT).optJSONObject("appBase").optJSONObject("otherData").optString("crashStackMd5");
            if (!a.c(1, optLong, crashIntent.k(), crashIntent.l(), optString)) {
                b.d("Papm.Crash.Report.Service", "uploadCrash can not upload frequent, return. crashTime: " + optLong + " currentTime: " + com.xunmeng.pinduoduo.apm.crash.core.a.R());
                if (file != null) {
                    file.delete();
                }
                c();
                return;
            }
            com.xunmeng.pinduoduo.apm.common.d.b.b(jSONObject2, new e() { // from class: com.xunmeng.pinduoduo.apm.crash.service.CrashReportIntentService.1
                @Override // com.xunmeng.pinduoduo.apm.common.b.e
                public void f() {
                    String str;
                    b.d("Papm.Crash.Report.Service", "upload crash success");
                    File file3 = file;
                    if (file3 != null) {
                        file3.delete();
                    }
                    boolean z = true;
                    a.d(1, optLong, optString);
                    if (!booleanExtra) {
                        String a2 = com.xunmeng.pinduoduo.apm.crash.a.b.a(crashIntent.i());
                        com.xunmeng.pinduoduo.apm.crash.data.a aVar = (com.xunmeng.pinduoduo.apm.crash.data.a) g.d(d.d(a2), com.xunmeng.pinduoduo.apm.crash.data.a.class);
                        if (aVar != null && aVar.d != null) {
                            if (!l.R(aVar.d, "CRASH") && !l.R(aVar.d, "ANR")) {
                                z = false;
                            }
                            if (z) {
                                if (l.R(aVar.d, "CRASH")) {
                                    str = "CRASH_PARSED";
                                } else {
                                    str = "ANR_PARSED";
                                }
                                com.xunmeng.pinduoduo.apm.crash.a.b.f(a2, str, false);
                                b.d("Papm.Crash.Report.Service", "report buddy info done.");
                            }
                        }
                    }
                    CrashReportIntentService.this.c();
                }

                @Override // com.xunmeng.pinduoduo.apm.common.b.e
                public void g(int i2, String str) {
                    b.d("Papm.Crash.Report.Service", "upload java crash failed " + str);
                    CrashReportIntentService.this.c();
                }
            }, crashIntent.j());
        } catch (Throwable th) {
            b.d("Papm.Crash.Report.Service", Log.getStackTraceString(th));
        }
    }

    @Override // android.app.IntentService
    protected void onHandleIntent(Intent intent) {
        if (intent != null) {
            if (l.R("papm.crash.service.action.crashReport", intent.getAction())) {
                b(intent);
                return;
            } else {
                c();
                return;
            }
        }
        c();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void c() {
        Runtime.getRuntime().exit(0);
    }

    @Override // android.app.IntentService, android.app.Service
    public void onCreate() {
        super.onCreate();
        b.d("Papm.Crash.Report.Service", "onCreate.");
    }

    @Override // android.app.IntentService, android.app.Service
    public int onStartCommand(Intent intent, int i, int i2) {
        super.onStartCommand(intent, i, i2);
        if (intent == null) {
            c();
            return 2;
        }
        if (j.a(intent, "isStartForeground", false)) {
            com.xunmeng.pinduoduo.apm.crash.core.a.l().p().P(this);
        }
        return 2;
    }
}
