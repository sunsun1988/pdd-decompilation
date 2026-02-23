package com.xunmeng.pinduoduo.arch.vita.client.pushpull.a;

import cc.suitalk.ipcinvoker.annotation.Singleton;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.arch.vita.client.QueryResp;
import com.xunmeng.pinduoduo.arch.vita.client.pushpull.MetaInfoDataCenter;
import com.xunmeng.pinduoduo.arch.vita.k;
import java.util.Arrays;

/* compiled from: Pdd */
@Singleton
/* loaded from: classes3.dex */
public class c implements cc.suitalk.ipcinvoker.b<e_2, f_2> {
    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ void c(cc.suitalk.ipcinvoker.c cVar, int i, QueryResp queryResp) {
        f_2 f_2Var = new f_2(queryResp);
        f_2Var.b = i;
        Logger.logI("Vita.PullPush.IPCAsyncMetaInfoQueryDelegate", "getAutoUpgradeList, code : %s, info : %s", "0", Integer.valueOf(i), Arrays.toString(queryResp.getLatestComponents().toArray()));
        cVar.i(f_2Var);
    }

    @Override // cc.suitalk.ipcinvoker.b
    /* renamed from: b */
    public void a(e_2 e_2Var, final cc.suitalk.ipcinvoker.c<f_2> cVar) {
        if (e_2Var != null && cVar != null) {
            k.a();
            MetaInfoDataCenter.b().d(e_2Var.a(), new com.xunmeng.pinduoduo.arch.vita.e.a(cVar) { // from class: com.xunmeng.pinduoduo.arch.vita.client.pushpull.a.d
                private final cc.suitalk.ipcinvoker.c b;

                @Override // com.xunmeng.pinduoduo.arch.vita.e.a
                public void a(int i, Object obj) {
                    c.c(this.b, i, (QueryResp) obj);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.b = cVar;
                }
            });
        }
    }
}
