package com.xunmeng.pinduoduo.arch.vita.fs.b;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.arch.vita.fs.b.a;
import com.xunmeng.pinduoduo.arch.vita.model.LocalComponentInfo;
import com.xunmeng.pinduoduo.arch.vita.utils.v;
import com.xunmeng.pinduoduo.basekit.commonutil.AppUtils;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class b_2$2 extends BroadcastReceiver {

    /* renamed from: a  reason: collision with root package name */
    public static com.android.efix.a f8475a;
    final /* synthetic */ i b;

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, final Intent intent) {
        if (com.android.efix.d.c(new Object[]{context, intent}, this, f8475a, false, 4427).f1422a) {
            return;
        }
        if (intent == null) {
            Logger.logW(com.pushsdk.a.d, "\u0005\u00072w4", "0");
        } else {
            ThreadPool.getInstance().computeTask(ThreadBiz.BS, "DefaultLocalCompInfoManager#onReceiveUpdate", new Runnable(this, intent) { // from class: com.xunmeng.pinduoduo.arch.vita.fs.b.m

                /* renamed from: a  reason: collision with root package name */
                private final b_2$2 f8485a;
                private final Intent b;

                @Override // java.lang.Runnable
                public void run() {
                    this.f8485a.c(this.b);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f8485a = this;
                    this.b = intent;
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public b_2$2(i iVar) {
        this.b = iVar;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void c(Intent intent) {
        try {
            String str = (String) intent.getSerializableExtra("sub_process_name");
            if (TextUtils.equals(str, AppUtils.d(com.xunmeng.pinduoduo.arch.vita.b.a.B().getApplicationContext()))) {
                Logger.logD(com.pushsdk.a.d, "\u0005\u00072w5", "0");
                return;
            }
            LocalComponentInfo localComponentInfo = (LocalComponentInfo) intent.getSerializableExtra("comp_info");
            if (localComponentInfo == null) {
                Logger.logW(com.pushsdk.a.d, "\u0005\u00072w6", "0");
                return;
            }
            LocalComponentInfo localComponentInfo2 = (LocalComponentInfo) intent.getSerializableExtra("old_comp_info");
            String str2 = (String) intent.getSerializableExtra("intent_key_event_type");
            Logger.logI(com.pushsdk.a.d, "\u0005\u00072w7\u0005\u0007%s\u0005\u0007%s\u0005\u0007%s\u0005\u0007%s", "0", str, str2, localComponentInfo2, localComponentInfo);
            if (TextUtils.equals(str2, "upgrade_type_event")) {
                for (a.InterfaceC0470a interfaceC0470a : this.b.m()) {
                    if (interfaceC0470a != null) {
                        if (localComponentInfo2 != null) {
                            if (v.b(localComponentInfo2.version, localComponentInfo.version)) {
                                interfaceC0470a.e(localComponentInfo2, localComponentInfo, false);
                            } else if (v.d(localComponentInfo2.version, localComponentInfo.version)) {
                                interfaceC0470a.f(localComponentInfo2, localComponentInfo, false);
                            }
                        } else {
                            interfaceC0470a.d(localComponentInfo, false);
                        }
                    }
                }
            } else if (TextUtils.equals(str2, "remove_event")) {
                for (a.InterfaceC0470a interfaceC0470a2 : this.b.m()) {
                    if (interfaceC0470a2 != null) {
                        interfaceC0470a2.b(localComponentInfo, false);
                    }
                }
            } else if (TextUtils.equals(str2, "update_event")) {
                for (a.InterfaceC0470a interfaceC0470a3 : this.b.m()) {
                    if (interfaceC0470a3 != null) {
                        interfaceC0470a3.h(localComponentInfo, false);
                    }
                }
            } else if (TextUtils.equals(str2, "update_abs_files_dir_event") && localComponentInfo2 != null) {
                for (a.InterfaceC0470a interfaceC0470a4 : this.b.m()) {
                    if (interfaceC0470a4 != null) {
                        interfaceC0470a4.g(localComponentInfo2, localComponentInfo, false);
                    }
                }
            }
        } catch (Exception e) {
            Logger.e("Vita.NewLocalCompInfoManager", "updateLocalComponentList exception", e);
        }
    }
}
