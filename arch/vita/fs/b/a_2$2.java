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
public class a_2$2 extends BroadcastReceiver {

    /* renamed from: a  reason: collision with root package name */
    public static com.android.efix.a f8474a;
    final /* synthetic */ d b;

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, final Intent intent) {
        if (com.android.efix.d.c(new Object[]{context, intent}, this, f8474a, false, 4421).f1422a) {
            return;
        }
        if (intent == null) {
            Logger.logW(com.pushsdk.a.d, "\u0005\u00072vq", "0");
        } else {
            ThreadPool.getInstance().computeTask(ThreadBiz.BS, "DefaultLocalCompInfoManager#onReceiveUpdate", new Runnable(this, intent) { // from class: com.xunmeng.pinduoduo.arch.vita.fs.b.h

                /* renamed from: a  reason: collision with root package name */
                private final a_2$2 f8480a;
                private final Intent b;

                @Override // java.lang.Runnable
                public void run() {
                    this.f8480a.c(this.b);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f8480a = this;
                    this.b = intent;
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public a_2$2(d dVar) {
        this.b = dVar;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void c(Intent intent) {
        LocalComponentInfo localComponentInfo;
        try {
            String str = (String) intent.getSerializableExtra("sub_process_name");
            if (TextUtils.equals(str, AppUtils.d(com.xunmeng.pinduoduo.arch.vita.b.a.B().getApplicationContext()))) {
                Logger.logD(com.pushsdk.a.d, "\u0005\u00072vz", "0");
                return;
            }
            LocalComponentInfo localComponentInfo2 = (LocalComponentInfo) intent.getSerializableExtra("comp_info");
            if (localComponentInfo2 == null) {
                Logger.logW(com.pushsdk.a.d, "\u0005\u00072vA", "0");
                return;
            }
            String str2 = (String) intent.getSerializableExtra("intent_key_event_type");
            Logger.logI(com.pushsdk.a.d, "\u0005\u00072w2\u0005\u0007%s\u0005\u0007%s\u0005\u0007%s", "0", str, str2, localComponentInfo2);
            if (TextUtils.equals(str2, "upgrade_type_event")) {
                LocalComponentInfo localComponentInfo3 = (LocalComponentInfo) com.xunmeng.pinduoduo.aop_defensor.l.h(this.b.l, localComponentInfo2.uniqueName);
                this.b.l.put(localComponentInfo2.uniqueName, localComponentInfo2);
                for (a.InterfaceC0470a interfaceC0470a : this.b.o()) {
                    if (interfaceC0470a != null) {
                        if (localComponentInfo3 != null) {
                            if (v.b(localComponentInfo3.version, localComponentInfo2.version)) {
                                interfaceC0470a.e(localComponentInfo3, localComponentInfo2, false);
                            } else if (v.d(localComponentInfo3.version, localComponentInfo2.version)) {
                                interfaceC0470a.f(localComponentInfo3, localComponentInfo2, false);
                            }
                        } else {
                            interfaceC0470a.d(localComponentInfo2, false);
                        }
                    }
                }
            } else if (TextUtils.equals(str2, "remove_event")) {
                if (this.b.l.remove(localComponentInfo2.uniqueName) != null) {
                    for (a.InterfaceC0470a interfaceC0470a2 : this.b.o()) {
                        if (interfaceC0470a2 != null) {
                            interfaceC0470a2.b(localComponentInfo2, false);
                        }
                    }
                }
            } else if (TextUtils.equals(str2, "remove_check_version_event")) {
                LocalComponentInfo localComponentInfo4 = (LocalComponentInfo) com.xunmeng.pinduoduo.aop_defensor.l.h(this.b.l, localComponentInfo2.uniqueName);
                if (localComponentInfo4 != null && TextUtils.equals(localComponentInfo4.getCompVersion(), localComponentInfo2.getCompVersion())) {
                    this.b.l.remove(localComponentInfo2.uniqueName);
                    if (localComponentInfo4 != null) {
                        for (a.InterfaceC0470a interfaceC0470a3 : this.b.o()) {
                            if (interfaceC0470a3 != null) {
                                interfaceC0470a3.b(localComponentInfo2, false);
                            }
                        }
                    }
                }
            } else if (TextUtils.equals(str2, "update_event")) {
                LocalComponentInfo localComponentInfo5 = (LocalComponentInfo) com.xunmeng.pinduoduo.aop_defensor.l.h(this.b.l, localComponentInfo2.uniqueName);
                if (localComponentInfo5 != null) {
                    Logger.logI(com.pushsdk.a.d, "\u0005\u00072wf\u0005\u0007%s", "0", localComponentInfo5.version);
                    localComponentInfo5.upgradeType = localComponentInfo2.upgradeType;
                    localComponentInfo5.mcmGroupEnName = localComponentInfo2.mcmGroupEnName;
                    localComponentInfo5.basicInfoMd5 = localComponentInfo2.basicInfoMd5;
                    localComponentInfo5.isFileSeparatePatching = localComponentInfo2.isFileSeparatePatching;
                    localComponentInfo5.isUsedFileSeparatePatch = localComponentInfo2.isUsedFileSeparatePatch;
                    localComponentInfo5.dirName = localComponentInfo2.dirName;
                    localComponentInfo5.useNewDir = localComponentInfo2.useNewDir;
                    this.b.l.put(localComponentInfo5.uniqueName, localComponentInfo5);
                    for (a.InterfaceC0470a interfaceC0470a4 : this.b.o()) {
                        if (interfaceC0470a4 != null) {
                            interfaceC0470a4.h(localComponentInfo2, false);
                        }
                    }
                }
            } else if (TextUtils.equals(str2, "update_abs_files_dir_event") && (localComponentInfo = (LocalComponentInfo) com.xunmeng.pinduoduo.aop_defensor.l.h(this.b.l, localComponentInfo2.uniqueName)) != null && TextUtils.equals(localComponentInfo.getCompVersion(), localComponentInfo2.getCompVersion())) {
                LocalComponentInfo copyLocalComponentInfo = LocalComponentInfo.copyLocalComponentInfo(localComponentInfo);
                Logger.logI(com.pushsdk.a.d, "\u0005\u00072wD\u0005\u0007%s\u0005\u0007%s", "0", localComponentInfo.getAbsFilesDir(), localComponentInfo2.getAbsFilesDir());
                localComponentInfo.setAbsFilesDir(localComponentInfo2.getAbsFilesDir());
                this.b.l.put(localComponentInfo.uniqueName, localComponentInfo);
                if (copyLocalComponentInfo != null) {
                    for (a.InterfaceC0470a interfaceC0470a5 : this.b.o()) {
                        if (interfaceC0470a5 != null) {
                            interfaceC0470a5.g(copyLocalComponentInfo, localComponentInfo, false);
                        }
                    }
                }
            }
        } catch (Exception e) {
            Logger.e("Vita.DefaultLocalCompInfoManager", "updateLocalComponentList exception", e);
        }
    }
}
