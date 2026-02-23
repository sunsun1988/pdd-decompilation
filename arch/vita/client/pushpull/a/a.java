package com.xunmeng.pinduoduo.arch.vita.client.pushpull.a;

import cc.suitalk.ipcinvoker.annotation.Singleton;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.arch.vita.client.FetchResp;
import com.xunmeng.pinduoduo.arch.vita.client.pushpull.MetaInfoDataCenter;
import com.xunmeng.pinduoduo.arch.vita.k;
import java.util.Arrays;

/* compiled from: Pdd */
@Singleton
/* loaded from: classes3.dex */
public class a implements cc.suitalk.ipcinvoker.b<c_2, d_2> {
    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ void c(cc.suitalk.ipcinvoker.c cVar, int i, FetchResp fetchResp) {
        d_2 d_2Var = new d_2(fetchResp);
        d_2Var.b = i;
        Logger.logI("Vita.PullPush.IPCAsyncMetaInfoFetchDelegate", "fetchList, code : %s, info : %s", "0", Integer.valueOf(i), Arrays.toString(fetchResp.getLatestComponents().toArray()));
        cVar.i(d_2Var);
    }

    @Override // cc.suitalk.ipcinvoker.b
    /* renamed from: b */
    public void a(c_2 c_2Var, final cc.suitalk.ipcinvoker.c<d_2> cVar) {
        if (c_2Var != null && cVar != null) {
            k.a();
            MetaInfoDataCenter.b().e(c_2Var.a(), new com.xunmeng.pinduoduo.arch.vita.e.a(cVar) { // from class: com.xunmeng.pinduoduo.arch.vita.client.pushpull.a.b
                private final cc.suitalk.ipcinvoker.c b;

                @Override // com.xunmeng.pinduoduo.arch.vita.e.a
                public void a(int i, Object obj) {
                    a.c(this.b, i, (FetchResp) obj);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.b = cVar;
                }
            });
        }
    }
}
