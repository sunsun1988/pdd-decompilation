package com.xunmeng.pinduoduo.wallet.common.f;

import android.text.TextUtils;
import com.android.efix.d;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.basekit.http.entity.HttpError;
import com.xunmeng.pinduoduo.putils.NewBaseApplication;
import com.xunmeng.pinduoduo.util.ImString;
import com.xunmeng.pinduoduo.wallet.common.error.WalletMarmot;
import com.xunmeng.pinduoduo.wallet.common.network.Action;
import com.xunmeng.pinduoduo.wallet.common.network.g;
import com.xunmeng.pinduoduo.wallet.common.util.n;
import com.xunmeng.pinduoduo.wallet.common.util.q;
import java.util.HashMap;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class c {

    /* renamed from: a  reason: collision with root package name */
    public static com.android.efix.a f25534a;

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: Pdd */
    /* loaded from: classes6.dex */
    public interface a {
        void d();

        void e(int i, String str);

        void f();
    }

    public static void b(String str, com.xunmeng.pinduoduo.wallet.common.f.a aVar) {
        if (d.c(new Object[]{str, aVar}, null, f25534a, true, 18340).f1422a) {
            return;
        }
        i(1, str, aVar, 10);
    }

    public static void c(String str, com.xunmeng.pinduoduo.wallet.common.f.a aVar) {
        if (d.c(new Object[]{str, aVar}, null, f25534a, true, 18341).f1422a) {
            return;
        }
        i(2, str, aVar, 10);
    }

    public static void d(String str, com.xunmeng.pinduoduo.wallet.common.f.a aVar) {
        if (d.c(new Object[]{str, aVar}, null, f25534a, true, 18342).f1422a) {
            return;
        }
        i(3, str, aVar, 10);
    }

    public static void e(String str, com.xunmeng.pinduoduo.wallet.common.f.a aVar) {
        if (d.c(new Object[]{str, aVar}, null, f25534a, true, 18343).f1422a) {
            return;
        }
        i(4, str, aVar, 10);
    }

    public static void f(final int i, final String str, final int i2, final int i3, final com.xunmeng.pinduoduo.wallet.common.f.a aVar) {
        if (d.c(new Object[]{new Integer(i), str, new Integer(i2), new Integer(i3), aVar}, null, f25534a, true, 18345).f1422a) {
            return;
        }
        Logger.logI(com.pushsdk.a.d, "\u0005\u00075Fu\u0005\u0007%s\u0005\u0007%s\u0005\u0007%s", "0", Integer.valueOf(i), str, Integer.valueOf(i2));
        if (!aVar.c()) {
            aVar.f("无法轮询结果");
        } else if (i2 > i3) {
            aVar.f("检查次数超限");
        } else {
            n.h(null, new g().c("service_code", 100020).c("biz_type", Integer.valueOf(i)).c("biz_id", str).c("query_times", Integer.valueOf(i2)), new com.xunmeng.pinduoduo.wallet.common.network.a<b>() { // from class: com.xunmeng.pinduoduo.wallet.common.f.c.1

                /* renamed from: a  reason: collision with root package name */
                public static com.android.efix.a f25535a;

                @Override // com.xunmeng.pinduoduo.wallet.common.network.i
                /* renamed from: g */
                public void onResponseErrorWithAction(int i4, HttpError httpError, b bVar, Action action) {
                    if (d.c(new Object[]{new Integer(i4), httpError, bVar, action}, this, f25535a, false, 18335).f1422a) {
                        return;
                    }
                    Logger.logI(com.pushsdk.a.d, "\u0005\u00075Fm", "0");
                    com.xunmeng.pinduoduo.wallet.common.f.a.this.e(i4, httpError);
                }

                @Override // com.xunmeng.pinduoduo.wallet.common.network.i
                /* renamed from: h */
                public void onResponseSuccess(int i4, final b bVar) {
                    if (d.c(new Object[]{new Integer(i4), bVar}, this, f25535a, false, 18337).f1422a) {
                        return;
                    }
                    Logger.logI(com.pushsdk.a.d, "\u0005\u00075Fn", "0");
                    if (bVar != null) {
                        c.g(bVar, new a() { // from class: com.xunmeng.pinduoduo.wallet.common.f.c.1.1

                            /* renamed from: a  reason: collision with root package name */
                            public static com.android.efix.a f25536a;

                            @Override // com.xunmeng.pinduoduo.wallet.common.f.c.a
                            public void d() {
                                if (d.c(new Object[0], this, f25536a, false, 18336).f1422a) {
                                    return;
                                }
                                Logger.logI(com.pushsdk.a.d, "\u0005\u00075Fk", "0");
                                com.xunmeng.pinduoduo.wallet.common.f.a.this.d(bVar);
                            }

                            @Override // com.xunmeng.pinduoduo.wallet.common.f.c.a
                            public void e(int i5, String str2) {
                                if (d.c(new Object[]{new Integer(i5), str2}, this, f25536a, false, 18338).f1422a) {
                                    return;
                                }
                                Logger.logI(com.pushsdk.a.d, "\u0005\u00075Fl\u0005\u0007%s", "0", str2);
                                HttpError httpError = new HttpError();
                                httpError.setError_code(i5);
                                httpError.setError_msg(str2);
                                com.xunmeng.pinduoduo.wallet.common.f.a.this.e(i5, httpError);
                            }

                            @Override // com.xunmeng.pinduoduo.wallet.common.f.c.a
                            public void f() {
                                if (d.c(new Object[0], this, f25536a, false, 18339).f1422a) {
                                    return;
                                }
                                Logger.logI(com.pushsdk.a.d, "\u0005\u00075FP", "0");
                                c.f(i, str, i2 + 1, i3, com.xunmeng.pinduoduo.wallet.common.f.a.this);
                            }
                        });
                    } else {
                        com.xunmeng.pinduoduo.wallet.common.f.a.this.f("no response");
                    }
                }
            });
        }
    }

    public static void g(b bVar, final a aVar) {
        String stringForAop;
        if (d.c(new Object[]{bVar, aVar}, null, f25534a, true, 18346).f1422a) {
            return;
        }
        if (bVar == null) {
            aVar.e(0, ImString.getStringForAop(NewBaseApplication.getContext(), R.string.wallet_common_service_checker_no_resp));
            return;
        }
        int i = bVar.b;
        if (!TextUtils.isEmpty(bVar.d)) {
            stringForAop = bVar.d;
        } else {
            stringForAop = ImString.getStringForAop(NewBaseApplication.getContext(), R.string.wallet_common_service_checker_def_rtn_msg);
        }
        if (i != 1) {
            if (i != 3) {
                aVar.e(bVar.c, stringForAop);
                return;
            } else if (bVar.e > 0) {
                q.b("DDPay.ServiceChecker#parseServiceCheckResponse", new Runnable() { // from class: com.xunmeng.pinduoduo.wallet.common.f.c.2

                    /* renamed from: a  reason: collision with root package name */
                    public static com.android.efix.a f25537a;

                    @Override // java.lang.Runnable
                    public void run() {
                        if (d.c(new Object[0], this, f25537a, false, 18334).f1422a) {
                            return;
                        }
                        a.this.f();
                    }
                }, bVar.e * 1000);
                return;
            } else {
                aVar.e(bVar.c, stringForAop);
                return;
            }
        }
        aVar.d();
    }

    private static void i(int i, String str, com.xunmeng.pinduoduo.wallet.common.f.a aVar, int i2) {
        if (d.c(new Object[]{new Integer(i), str, aVar, new Integer(i2)}, null, f25534a, true, 18344).f1422a) {
            return;
        }
        if (TextUtils.isEmpty(str)) {
            Logger.logI("DDPay.ServiceChecker", "bizId is null , bizType is " + str, "0");
            HashMap hashMap = new HashMap();
            l.I(hashMap, "bizType", String.valueOf(i));
            WalletMarmot.d(WalletMarmot.MarmotError.BIZID_NULL).g(hashMap).l();
        } else if (aVar != null) {
            f(i, str, 1, i2, aVar);
        } else {
            Logger.logE(com.pushsdk.a.d, "\u0005\u00075Ft", "0");
        }
    }

    public static boolean h(int i) {
        if (2000038 == i) {
            return true;
        }
        return false;
    }
}
