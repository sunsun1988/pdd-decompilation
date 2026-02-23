package com.xunmeng.pinduoduo.wallet.common.dc;

import com.google.gson.reflect.TypeToken;
import com.xunmeng.core.config.Configuration;
import com.xunmeng.pinduoduo.basekit.util.JSONFormatUtils;
import com.xunmeng.pinduoduo.wallet.common.network.g;
import java.util.HashSet;
import java.util.Set;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class a {
    private static volatile Set<String> b;

    public static void a(g gVar) {
        boolean z;
        if (!gVar.i("golden_arch_sig")) {
            if (b.o() && b.a().d() && c().contains(gVar.k())) {
                z = true;
            } else {
                z = false;
            }
            gVar.b(z);
        }
    }

    private static Set<String> c() {
        if (b == null) {
            synchronized (b.class) {
                if (b == null) {
                    b = new HashSet();
                    Set set = (Set) JSONFormatUtils.c(Configuration.getInstance().getConfiguration("wallet.digital_cert_service_code_registry", "[\"100011\", \"100012\", \"100037\", \"100039\",\"100160\",\"100153\",\"100190\"]"), new TypeToken<HashSet<String>>() { // from class: com.xunmeng.pinduoduo.wallet.common.dc.a_0$1
                    });
                    if (set != null) {
                        b.addAll(set);
                    }
                }
            }
        }
        return b;
    }
}
