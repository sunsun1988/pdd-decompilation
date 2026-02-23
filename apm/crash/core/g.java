package com.xunmeng.pinduoduo.apm.crash.core;

import android.text.TextUtils;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.apm.common.d.c;
import com.xunmeng.pinduoduo.apm.common.protocol.EventType;
import com.xunmeng.pinduoduo.apm.common.utils.k;
import java.io.File;
import java.io.FilenameFilter;
import java.util.HashMap;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class g {
    private static File[] b() {
        File file = new File(com.xunmeng.pinduoduo.apm.crash.a.c.b());
        if (l.G(file) && file.canRead()) {
            return file.listFiles(new FilenameFilter() { // from class: com.xunmeng.pinduoduo.apm.crash.core.g.1
                @Override // java.io.FilenameFilter
                public boolean accept(File file2, String str) {
                    if (TextUtils.isEmpty(str) || !str.endsWith(".tombstone")) {
                        return false;
                    }
                    return true;
                }
            });
        }
        com.xunmeng.pinduoduo.apm.common.b.d("Papm.Crash.Tombstone", "getNeedUploadTombstoneFileList dir not exist or unread, return.");
        return null;
    }

    public static void a() {
        File[] b = b();
        if (b != null && b.length != 0) {
            if (!k.b()) {
                com.xunmeng.pinduoduo.apm.common.b.d("Papm.Crash.Tombstone", "checkNeedUploadTombstoneFile not wifi net, return.");
                return;
            }
            for (File file : b) {
                try {
                    String name = file.getName();
                    com.xunmeng.pinduoduo.apm.common.b.d("Papm.Crash.Tombstone", "checkNeedUploadTombstoneFile fileName: " + name);
                    String[] split = name.split("_");
                    if (a.R() - com.xunmeng.pinduoduo.apm.common.c.b.a(split[1]) >= 172800000) {
                        com.xunmeng.pinduoduo.apm.common.b.d("Papm.Crash.Tombstone", "checkNeedUploadTombstoneFile too old. delete: " + file.getPath());
                        file.delete();
                    } else {
                        String a2 = com.xunmeng.pinduoduo.apm.common.d.c.a(file.getPath(), new c.a() { // from class: com.xunmeng.pinduoduo.apm.crash.core.g.2
                            @Override // com.xunmeng.pinduoduo.apm.common.d.c.a
                            public void a(String str) {
                                com.xunmeng.pinduoduo.apm.common.b.d("Papm.Crash.Tombstone", "checkNeedUploadTombstoneFile onStart.");
                            }

                            @Override // com.xunmeng.pinduoduo.apm.common.d.c.a
                            public void b(long j, long j2, String str) {
                                com.xunmeng.pinduoduo.apm.common.b.d("Papm.Crash.Tombstone", "checkNeedUploadTombstoneFile onProcessChange: " + j + "/" + j2);
                            }

                            @Override // com.xunmeng.pinduoduo.apm.common.d.c.a
                            public void c(int i, String str, String str2, String str3) {
                                com.xunmeng.pinduoduo.apm.common.b.d("Papm.Crash.Tombstone", "checkNeedUploadTombstoneFile onFinish, errorCode: " + i + " errorMsg: " + str);
                                if (i == 0) {
                                    new File(str2).delete();
                                }
                            }
                        }, false, "text/plain");
                        com.xunmeng.pinduoduo.apm.common.b.d("Papm.Crash.Tombstone", "checkNeedUploadTombstoneFile uploadTombstoneFile resp: " + a2);
                        if (!TextUtils.isEmpty(a2)) {
                            String str = split[0];
                            com.xunmeng.pinduoduo.apm.common.b.d("Papm.Crash.Tombstone", "checkNeedUploadTombstoneFile tell rhino server rich extra info: " + str);
                            HashMap hashMap = new HashMap();
                            hashMap.put("tombstone_file_url", a2);
                            com.xunmeng.pinduoduo.apm.common.d.b.e(str, EventType.CRASH, hashMap);
                        }
                    }
                } catch (Exception e) {
                    com.xunmeng.pinduoduo.apm.common.b.e("Papm.Crash.Tombstone", "checkNeedUploadTombstoneFile error.", e);
                }
            }
            return;
        }
        com.xunmeng.pinduoduo.apm.common.b.d("Papm.Crash.Tombstone", "checkNeedUploadTombstoneFile tombstone file path list is empty, return.");
    }
}
