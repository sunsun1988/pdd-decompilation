package com.xunmeng.pinduoduo.number;

import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.number.api.NumberStatus;
import com.xunmeng.pinduoduo.number.api.PhoneNumberService;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class PhoneNumberServiceImpl implements PhoneNumberService {
    private final Map<Integer, a> backendMap = new HashMap();

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ void lambda$oneKeyBind$1$PhoneNumberServiceImpl(com.xunmeng.pinduoduo.number.api.b bVar, Map map) {
        Logger.logD(com.pushsdk.a.d, "\u0005\u00074fG\u0005\u0007%s", "0", map);
        bVar.accept(map);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ void lambda$oneKeyLogin$0$PhoneNumberServiceImpl(com.xunmeng.pinduoduo.number.api.b bVar, Map map) {
        Logger.logD(com.pushsdk.a.d, "\u0005\u00074f4\u0005\u0007%s", "0", map);
        bVar.accept(map);
    }

    @Override // com.xunmeng.pinduoduo.number.api.PhoneNumberService
    public com.xunmeng.pinduoduo.number.api.c getFuzzyNumber(int i) {
        Logger.logI(com.pushsdk.a.d, "\u0005\u00074eA\u0005\u0007%d", "0", Integer.valueOf(i));
        if (((a) l.h(this.backendMap, Integer.valueOf(i))) == null) {
            init(i);
        }
        a aVar = (a) l.h(this.backendMap, Integer.valueOf(i));
        if (aVar == null) {
            return null;
        }
        return aVar.m();
    }

    @Override // com.xunmeng.pinduoduo.number.api.PhoneNumberService
    public void getFuzzyNumber(int i, com.xunmeng.pinduoduo.number.api.b<com.xunmeng.pinduoduo.number.api.c> bVar) {
        Logger.logI(com.pushsdk.a.d, "\u0005\u00074eF\u0005\u0007%d", "0", Integer.valueOf(i));
        if (((a) l.h(this.backendMap, Integer.valueOf(i))) == null) {
            init(i);
        }
        a aVar = (a) l.h(this.backendMap, Integer.valueOf(i));
        if (aVar == null) {
            bVar.accept(null);
        } else {
            aVar.n(bVar);
        }
    }

    @Override // com.xunmeng.pinduoduo.number.api.PhoneNumberService
    public List<String> getLocalNumber(int i) {
        Logger.logI(com.pushsdk.a.d, "\u0005\u00074ez\u0005\u0007%d", "0", Integer.valueOf(i));
        a aVar = (a) l.h(this.backendMap, Integer.valueOf(i));
        if (aVar == null) {
            return null;
        }
        return aVar.l();
    }

    @Override // com.xunmeng.pinduoduo.number.api.PhoneNumberService
    public NumberStatus getStatus(int i) {
        Logger.logI(com.pushsdk.a.d, "\u0005\u00074fR\u0005\u0007%d", "0", Integer.valueOf(i));
        a aVar = (a) l.h(this.backendMap, Integer.valueOf(i));
        if (aVar == null) {
            return NumberStatus.NONE;
        }
        return aVar.i;
    }

    @Override // com.xunmeng.pinduoduo.number.api.PhoneNumberService
    public void init(int i) {
        Logger.logI(com.pushsdk.a.d, "\u0005\u00074ey\u0005\u0007%d", "0", Integer.valueOf(i));
        this.backendMap.remove(Integer.valueOf(i));
        a aVar = new a(i);
        aVar.j(a.f18589a);
        aVar.k();
        l.I(this.backendMap, Integer.valueOf(i), aVar);
    }

    @Override // com.xunmeng.pinduoduo.number.api.PhoneNumberService
    public Map<String, String> oneKeyBind(int i, int i2) {
        Map<String, String> q;
        Logger.logI(com.pushsdk.a.d, "\u0005\u00074ff\u0005\u0007%d\u0005\u0007%d", "0", Integer.valueOf(i), Integer.valueOf(i2));
        a aVar = (a) l.h(this.backendMap, Integer.valueOf(i));
        if (aVar == null) {
            q = null;
        } else {
            q = aVar.q(i2);
        }
        Logger.logD(com.pushsdk.a.d, "\u0005\u00074fG\u0005\u0007%s", "0", q);
        return q;
    }

    @Override // com.xunmeng.pinduoduo.number.api.PhoneNumberService
    public void oneKeyBind(int i, int i2, final com.xunmeng.pinduoduo.number.api.b<Map<String, String>> bVar) {
        Logger.logI(com.pushsdk.a.d, "\u0005\u00074fH\u0005\u0007%d\u0005\u0007%d", "0", Integer.valueOf(i), Integer.valueOf(i2));
        a aVar = (a) l.h(this.backendMap, Integer.valueOf(i));
        if (aVar == null) {
            Logger.logD(com.pushsdk.a.d, "\u0005\u00074fQ", "0");
            bVar.accept(null);
            return;
        }
        aVar.r(i2, new com.xunmeng.pinduoduo.number.api.b(bVar) { // from class: com.xunmeng.pinduoduo.number.e

            /* renamed from: a  reason: collision with root package name */
            private final com.xunmeng.pinduoduo.number.api.b f18605a;

            @Override // com.xunmeng.pinduoduo.number.api.b
            public void accept(Object obj) {
                PhoneNumberServiceImpl.lambda$oneKeyBind$1$PhoneNumberServiceImpl(this.f18605a, (Map) obj);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f18605a = bVar;
            }
        });
    }

    @Override // com.xunmeng.pinduoduo.number.api.PhoneNumberService
    public Map<String, String> oneKeyLogin(int i, int i2) {
        Map<String, String> o;
        Logger.logI(com.pushsdk.a.d, "\u0005\u00074f3\u0005\u0007%d\u0005\u0007%d", "0", Integer.valueOf(i), Integer.valueOf(i2));
        a aVar = (a) l.h(this.backendMap, Integer.valueOf(i));
        if (aVar == null) {
            o = null;
        } else {
            o = aVar.o(i2);
        }
        Logger.logD(com.pushsdk.a.d, "\u0005\u00074f4\u0005\u0007%s", "0", o);
        return o;
    }

    @Override // com.xunmeng.pinduoduo.number.api.PhoneNumberService
    public void oneKeyLogin(int i, int i2, final com.xunmeng.pinduoduo.number.api.b<Map<String, String>> bVar) {
        Logger.logI(com.pushsdk.a.d, "\u0005\u00074f5\u0005\u0007%d\u0005\u0007%d", "0", Integer.valueOf(i), Integer.valueOf(i2));
        a aVar = (a) l.h(this.backendMap, Integer.valueOf(i));
        if (aVar == null) {
            Logger.logD(com.pushsdk.a.d, "\u0005\u00074f6", "0");
            bVar.accept(null);
            return;
        }
        aVar.p(i2, new com.xunmeng.pinduoduo.number.api.b(bVar) { // from class: com.xunmeng.pinduoduo.number.d

            /* renamed from: a  reason: collision with root package name */
            private final com.xunmeng.pinduoduo.number.api.b f18604a;

            @Override // com.xunmeng.pinduoduo.number.api.b
            public void accept(Object obj) {
                PhoneNumberServiceImpl.lambda$oneKeyLogin$0$PhoneNumberServiceImpl(this.f18604a, (Map) obj);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f18604a = bVar;
            }
        });
    }
}
