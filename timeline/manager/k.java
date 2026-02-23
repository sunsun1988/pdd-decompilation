package com.xunmeng.pinduoduo.timeline.manager;

import android.content.Context;
import android.text.TextUtils;
import com.aimi.android.common.cmt.CMTCallback;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.core.config.Configuration;
import com.xunmeng.pinduoduo.base.fragment.BaseFragment;
import com.xunmeng.pinduoduo.basekit.http.entity.HttpError;
import com.xunmeng.pinduoduo.basekit.util.StringUtil;
import com.xunmeng.pinduoduo.social.common.entity.AddRecUserFriends;
import com.xunmeng.pinduoduo.social.new_moments.a.ab;
import com.xunmeng.pinduoduo.timeline.b.ap;
import com.xunmeng.pinduoduo.timeline.extension.customize.ConcurrentHashMapImpl;
import com.xunmeng.pinduoduo.timeline.manager.k;
import com.xunmeng.pinduoduo.timeline.new_moments.d.aa;
import com.xunmeng.pinduoduo.timeline.new_moments.d.ai;
import com.xunmeng.pinduoduo.timeline.service.df;
import java.util.Iterator;
import java.util.Map;
import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class k {

    /* renamed from: a  reason: collision with root package name */
    public static com.android.efix.a f23489a;
    private static volatile k k;
    private static Integer n;
    public String b;
    private final Map<String, String> l = new ConcurrentHashMapImpl();
    private Boolean m;

    /* compiled from: Pdd */
    /* loaded from: classes6.dex */
    public interface a {
        void a(boolean z, AddRecUserFriends addRecUserFriends);
    }

    public static k c() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f23489a, true, 23528);
        if (c.f1422a) {
            return (k) c.b;
        }
        k kVar = k;
        if (kVar == null) {
            synchronized (k.class) {
                kVar = k;
                if (kVar == null) {
                    kVar = new k();
                    k = kVar;
                }
            }
        }
        return kVar;
    }

    public static void g(String str, com.xunmeng.pinduoduo.timeline.new_moments.base.a aVar, final Context context, com.xunmeng.pinduoduo.social.common.g.d dVar, com.xunmeng.pinduoduo.social.common.g.b bVar, final a aVar2) {
        boolean z;
        boolean z2 = true;
        if (!com.android.efix.d.c(new Object[]{str, aVar, context, dVar, bVar, aVar2}, null, f23489a, true, 23534).f1422a && aVar.F() && dVar != null) {
            String str2 = c().b;
            z2 = (c().f(str) && !TextUtils.isEmpty(str2) && TextUtils.equals(str2, str)) ? false : false;
            if (bVar instanceof com.xunmeng.pinduoduo.timeline.new_moments.c.a) {
                z = ((com.xunmeng.pinduoduo.timeline.new_moments.c.a) bVar).ca(str);
            } else {
                z = false;
            }
            PLog.logI("AddFriendsManager", "handleShowAddFriendsComponent: canShowComponent = " + z2 + ", canInsertAddFriendComponent" + z + ", recordClickBroadcastSn = " + str2 + ", momentBroadcastSn = " + str, "0");
            if (z2 && z) {
                c().o(context, new a(context, aVar2) { // from class: com.xunmeng.pinduoduo.timeline.manager.l
                    private final Context b;
                    private final k.a c;

                    @Override // com.xunmeng.pinduoduo.timeline.manager.k.a
                    public void a(boolean z3, AddRecUserFriends addRecUserFriends) {
                        k.j(this.b, this.c, z3, addRecUserFriends);
                    }

                    /* JADX INFO: Access modifiers changed from: package-private */
                    {
                        this.b = context;
                        this.c = aVar2;
                    }
                });
            } else {
                aVar2.a(false, null);
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:32:0x0099, code lost:
        r5 = r5 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x009a, code lost:
        if (r5 >= r0) goto L45;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x009c, code lost:
        if (r1 >= 5) goto L44;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x009e, code lost:
        if (r7 != false) goto L43;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x00a0, code lost:
        r9 = (com.xunmeng.pinduoduo.social.new_moments.b.a) com.xunmeng.pinduoduo.social.common.util.a.h(r10, r5);
        r7 = p(r9);
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x00ac, code lost:
        if ((r9 instanceof com.xunmeng.pinduoduo.timeline.new_moments.d.ai) == false) goto L42;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x00ae, code lost:
        r1 = r1 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x00b0, code lost:
        r5 = r5 + 1;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static boolean h(java.lang.String r9, java.util.List<com.xunmeng.pinduoduo.social.new_moments.b.a> r10) {
        /*
            r0 = 2
            java.lang.Object[] r0 = new java.lang.Object[r0]
            r1 = 0
            r0[r1] = r9
            r2 = 1
            r0[r2] = r10
            com.android.efix.a r3 = com.xunmeng.pinduoduo.timeline.manager.k.f23489a
            r4 = 0
            r5 = 23535(0x5bef, float:3.298E-41)
            com.android.efix.e r0 = com.android.efix.d.c(r0, r4, r3, r2, r5)
            boolean r3 = r0.f1422a
            if (r3 == 0) goto L1f
            java.lang.Object r9 = r0.b
            java.lang.Boolean r9 = (java.lang.Boolean) r9
            boolean r9 = r9.booleanValue()
            return r9
        L1f:
            boolean r0 = android.text.TextUtils.isEmpty(r9)
            java.lang.String r3 = "0"
            java.lang.String r4 = "AddFriendsManager"
            if (r0 != 0) goto Lb5
            boolean r0 = com.xunmeng.pinduoduo.social.common.util.a.c(r10)
            if (r0 != 0) goto Lb5
            int r0 = com.xunmeng.pinduoduo.aop_defensor.l.u(r10)
            r5 = 0
        L34:
            r6 = -1
            if (r5 >= r0) goto L61
            java.lang.Object r7 = com.xunmeng.pinduoduo.aop_defensor.l.y(r10, r5)
            com.xunmeng.pinduoduo.social.new_moments.b.a r7 = (com.xunmeng.pinduoduo.social.new_moments.b.a) r7
            boolean r8 = r7 instanceof com.xunmeng.pinduoduo.timeline.new_moments.d.ai
            if (r8 == 0) goto L5e
            com.xunmeng.pinduoduo.timeline.new_moments.d.ai r7 = (com.xunmeng.pinduoduo.timeline.new_moments.d.ai) r7
            com.xunmeng.pinduoduo.social.common.entity.Moment r7 = r7.u
            com.xunmeng.pinduoduo.arch.foundation.b.f r7 = com.xunmeng.pinduoduo.arch.foundation.b.f.c(r7)
            com.xunmeng.pinduoduo.arch.foundation.a.c r8 = com.xunmeng.pinduoduo.timeline.manager.m.f23491a
            com.xunmeng.pinduoduo.arch.foundation.b.f r7 = r7.h(r8)
            java.lang.String r8 = ""
            java.lang.Object r7 = r7.j(r8)
            java.lang.String r7 = (java.lang.String) r7
            boolean r7 = android.text.TextUtils.equals(r7, r9)
            if (r7 == 0) goto L5e
            goto L62
        L5e:
            int r5 = r5 + 1
            goto L34
        L61:
            r5 = -1
        L62:
            java.lang.StringBuilder r9 = new java.lang.StringBuilder
            r9.<init>()
            java.lang.String r7 = "canInsertAddFriendComponent: foundIndex = "
            r9.append(r7)
            r9.append(r5)
            java.lang.String r9 = r9.toString()
            com.tencent.mars.xlog.PLog.logI(r4, r9, r3)
            if (r5 == r6) goto Lb5
            int r9 = r5 + (-1)
            r6 = 0
            r7 = 0
        L7c:
            r8 = 5
            if (r9 < 0) goto L97
            if (r6 >= r8) goto L97
            if (r7 != 0) goto L97
            java.lang.Object r7 = com.xunmeng.pinduoduo.social.common.util.a.h(r10, r9)
            com.xunmeng.pinduoduo.social.new_moments.b.a r7 = (com.xunmeng.pinduoduo.social.new_moments.b.a) r7
            boolean r8 = p(r7)
            boolean r7 = r7 instanceof com.xunmeng.pinduoduo.timeline.new_moments.d.ai
            if (r7 == 0) goto L93
            int r6 = r6 + 1
        L93:
            int r9 = r9 + (-1)
            r7 = r8
            goto L7c
        L97:
            if (r7 != 0) goto Lb3
            int r5 = r5 + r2
        L9a:
            if (r5 >= r0) goto Lb3
            if (r1 >= r8) goto Lb3
            if (r7 != 0) goto Lb3
            java.lang.Object r9 = com.xunmeng.pinduoduo.social.common.util.a.h(r10, r5)
            com.xunmeng.pinduoduo.social.new_moments.b.a r9 = (com.xunmeng.pinduoduo.social.new_moments.b.a) r9
            boolean r7 = p(r9)
            boolean r9 = r9 instanceof com.xunmeng.pinduoduo.timeline.new_moments.d.ai
            if (r9 == 0) goto Lb0
            int r1 = r1 + 1
        Lb0:
            int r5 = r5 + 1
            goto L9a
        Lb3:
            r1 = r7 ^ 1
        Lb5:
            java.lang.StringBuilder r9 = new java.lang.StringBuilder
            r9.<init>()
            java.lang.String r10 = "canInsertAddFriendComponent: canInsertComponent = "
            r9.append(r10)
            r9.append(r1)
            java.lang.String r9 = r9.toString()
            com.tencent.mars.xlog.PLog.logI(r4, r9, r3)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xunmeng.pinduoduo.timeline.manager.k.h(java.lang.String, java.util.List):boolean");
    }

    public static int i() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f23489a, true, 23538);
        if (c.f1422a) {
            return ((Integer) c.b).intValue();
        }
        if (n == null) {
            n = Integer.valueOf(com.xunmeng.pinduoduo.basekit.commonutil.b.e(Configuration.getInstance().getConfiguration("timeline.request_opt_rec_friends_limit", "20"), 20));
        }
        return com.xunmeng.pinduoduo.aop_defensor.p.b(n);
    }

    private void o(Context context, final a aVar) {
        boolean z = false;
        if (com.android.efix.d.c(new Object[]{context, aVar}, this, f23489a, false, 23533).f1422a) {
            return;
        }
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put(BaseFragment.EXTRA_KEY_SCENE, "tl_friend_rec_optimize");
            jSONObject.put("list_id", StringUtil.get36UUID());
            jSONObject.put("limit", i());
            if (context != null && com.xunmeng.pinduoduo.social.common.util.b.c(context)) {
                z = true;
            }
            jSONObject.put("contact_permission", z);
        } catch (Exception e) {
            PLog.e("AddFriendsManager", "requestShowAddFriendsComponent", e);
        }
        df.a().url(com.xunmeng.pinduoduo.timeline.constant.b.bc()).params(jSONObject.toString()).callback(new CMTCallback<AddRecUserFriends>() { // from class: com.xunmeng.pinduoduo.timeline.manager.k.1

            /* renamed from: a  reason: collision with root package name */
            public static com.android.efix.a f23490a;

            @Override // com.xunmeng.pinduoduo.basekit.http.callback.CommonCallback
            /* renamed from: d */
            public void onResponseSuccess(int i, AddRecUserFriends addRecUserFriends) {
                if (com.android.efix.d.c(new Object[]{new Integer(i), addRecUserFriends}, this, f23490a, false, 23527).f1422a) {
                    return;
                }
                PLog.logI(com.pushsdk.a.d, "\u0005\u00076ir", "0");
                if (addRecUserFriends != null && !com.xunmeng.pinduoduo.social.common.util.a.c(addRecUserFriends.getRecUserFriendList())) {
                    aVar.a(true, addRecUserFriends);
                } else {
                    aVar.a(false, addRecUserFriends);
                }
            }

            @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
            public void onErrorWithOriginResponse(int i, HttpError httpError, String str) {
                if (com.android.efix.d.c(new Object[]{new Integer(i), httpError, str}, this, f23490a, false, 23531).f1422a) {
                    return;
                }
                PLog.logI("AddFriendsManager", "requestShowAddFriendsComponent: onErrorWithOriginResponse code = " + i + ", httpError = " + httpError + ", originResp = " + str, "0");
                aVar.a(false, null);
            }

            @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
            public void onFailure(Exception exc) {
                if (com.android.efix.d.c(new Object[]{exc}, this, f23490a, false, 23536).f1422a) {
                    return;
                }
                PLog.e("AddFriendsManager", "requestShowAddFriendsComponent: onFailure", exc);
                aVar.a(false, null);
            }
        }).build().execute();
    }

    private static boolean p(com.xunmeng.pinduoduo.social.new_moments.b.a aVar) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{aVar}, null, f23489a, true, 23537);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        if (aVar instanceof aa) {
            return true;
        }
        if (aVar instanceof ai) {
            Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(aVar.f());
            while (V.hasNext()) {
                if (((ab) V.next()) instanceof com.xunmeng.pinduoduo.timeline.new_moments.b.a) {
                    return true;
                }
            }
        }
        return false;
    }

    public boolean d() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, f23489a, false, 23529);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        if (this.m == null) {
            this.m = Boolean.valueOf(ap.bc());
        }
        return com.xunmeng.pinduoduo.aop_defensor.p.g(this.m);
    }

    public void e(String str) {
        if (!com.android.efix.d.c(new Object[]{str}, this, f23489a, false, 23530).f1422a && str != null && !TextUtils.isEmpty(str)) {
            com.xunmeng.pinduoduo.aop_defensor.l.I(this.l, str, str);
        }
    }

    public boolean f(String str) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{str}, this, f23489a, false, 23532);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        if (str == null || TextUtils.isEmpty(str)) {
            return false;
        }
        return this.l.containsKey(str);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ void j(Context context, a aVar, boolean z, AddRecUserFriends addRecUserFriends) {
        if (z && addRecUserFriends != null && !com.xunmeng.pinduoduo.social.common.util.a.c(addRecUserFriends.getRecUserFriendList()) && com.xunmeng.pinduoduo.util.x.a(context)) {
            aVar.a(true, addRecUserFriends);
        } else {
            aVar.a(false, null);
        }
    }
}
