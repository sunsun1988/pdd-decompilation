package com.xunmeng.pinduoduo.chat.base.lego;

import android.content.Context;
import android.text.TextUtils;
import com.xunmeng.el.v8.core.Parser;
import com.xunmeng.pinduoduo.common.track.EventTrackSafetyUtils;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public abstract class b {

    /* renamed from: a  reason: collision with root package name */
    public static HashMap<Integer, Integer> f9012a = new HashMap<Integer, Integer>() { // from class: com.xunmeng.pinduoduo.chat.base.lego.BaseLegoFunctionConfig$1
        /* JADX INFO: Access modifiers changed from: package-private */
        {
            put(3001, 8017);
            put(3003, 8018);
            put(3004, 8019);
            put(3005, 8115);
            put(3006, 8011);
            put(3007, 8010);
            put(3008, 8002);
            put(3010, 8012);
            put(3011, 8013);
            put(3012, 8014);
            put(3013, 8020);
            put(3014, 8003);
            put(3015, 8021);
            put(3016, 8015);
            put(3017, 8006);
            put(3018, 8007);
            put(3019, 8008);
            put(3020, 8001);
            put(3021, 8025);
            put(3022, 8026);
            put(3023, 8027);
            put(3024, 8016);
            put(3025, 8028);
            put(3026, 9000);
            put(3027, 8004);
            put(3028, 8029);
            put(3036, 8031);
            put(3037, 8009);
            put(3038, 8032);
            put(3039, 8033);
            put(3040, 8034);
            put(3041, 8035);
            put(3042, 8036);
            put(3043, 8030);
            put(3044, 8037);
            put(3049, 8130);
        }
    };
    public static HashMap<Integer, Integer> b = new HashMap<Integer, Integer>() { // from class: com.xunmeng.pinduoduo.chat.base.lego.BaseLegoFunctionConfig$2
        /* JADX INFO: Access modifiers changed from: package-private */
        {
            put(3027, 8063);
            put(3010, 8056);
            put(3011, 8057);
            put(3007, 8038);
            put(3028, 8064);
            put(3008, 8002);
            put(3029, 8040);
            put(3030, 8041);
            put(3031, 8065);
            put(3017, 8006);
            put(3018, 8007);
            put(3019, 8008);
            put(3020, 8001);
            put(3032, 8042);
            put(3033, 8039);
            put(3035, 8043);
            put(3036, 8004);
            put(3037, 8044);
            put(3038, 8045);
            put(3045, 8046);
            put(3046, 8047);
            put(3041, 8048);
            put(3042, 8049);
            put(3043, 8050);
            put(3044, 8051);
            put(3052, 8058);
            put(3053, 8059);
            put(3054, 8060);
            put(3057, 8061);
            put(3058, 8062);
        }
    };
    public static HashMap<Integer, Integer> c = new HashMap<Integer, Integer>() { // from class: com.xunmeng.pinduoduo.chat.base.lego.BaseLegoFunctionConfig$3
        /* JADX INFO: Access modifiers changed from: package-private */
        {
            put(3001, 8001);
            put(3002, 8002);
            put(3004, 8008);
            put(3005, 8066);
            put(3007, 8038);
            put(3008, 8002);
            put(3047, 8052);
            put(3048, 8053);
            put(3049, 8054);
            put(3051, 8067);
            put(3100, 8055);
            put(3101, 8005);
            put(3102, 8069);
            put(3103, 8007);
            put(3104, 8070);
            put(3105, 8056);
            put(3106, 8057);
            put(3107, 8061);
            put(3108, 8102);
            put(3109, 8103);
            put(3110, 8104);
            put(3111, 8105);
            put(3113, 8107);
            put(3114, 8089);
            put(3017, 8006);
            put(3115, 8108);
            put(3116, 8109);
            put(3117, 8110);
        }
    };
    public static HashMap<Integer, Integer> d = new HashMap<Integer, Integer>() { // from class: com.xunmeng.pinduoduo.chat.base.lego.BaseLegoFunctionConfig$4
        /* JADX INFO: Access modifiers changed from: package-private */
        {
            put(3004, 9000);
            put(3009, 9000);
            put(3001, 8001);
            put(3002, 8002);
            put(3003, 8071);
            put(3005, 8007);
            put(3006, 8008);
            put(3007, 8072);
            put(3008, 9000);
            put(3011, 8073);
            put(3013, 8074);
            put(3014, 8040);
            put(3015, 8041);
            put(3016, 8042);
            put(3017, 8077);
            put(3018, 8066);
            put(3019, 8004);
            put(3020, 8005);
            put(3021, 8078);
            put(3022, 8079);
            put(3023, 8046);
            put(3024, 8047);
            put(3047, 8058);
            put(3048, 8081);
            put(3049, 8059);
            put(3050, 8082);
            put(3051, 8083);
            put(3054, 8084);
            put(3055, 8085);
            put(3056, 8009);
            put(3057, 8086);
            put(3058, 8061);
            put(3059, 8087);
            put(3060, 8088);
            put(3061, 8089);
            put(3062, 8090);
            put(3063, 8091);
            put(3065, 8111);
        }
    };
    public static HashMap<Integer, Integer> e = new HashMap<Integer, Integer>() { // from class: com.xunmeng.pinduoduo.chat.base.lego.BaseLegoFunctionConfig$5
        /* JADX INFO: Access modifiers changed from: package-private */
        {
            put(3001, 8008);
            put(3002, 8002);
            put(3003, 8097);
        }
    };
    public static HashMap<Integer, Integer> f = new HashMap<Integer, Integer>() { // from class: com.xunmeng.pinduoduo.chat.base.lego.BaseLegoFunctionConfig$6
        /* JADX INFO: Access modifiers changed from: package-private */
        {
            put(3001, 8098);
            put(3002, 8099);
            put(3003, 8100);
            put(3004, 8002);
        }
    };
    public static HashMap<Integer, Integer> g = new HashMap<Integer, Integer>() { // from class: com.xunmeng.pinduoduo.chat.base.lego.BaseLegoFunctionConfig$7
        /* JADX INFO: Access modifiers changed from: package-private */
        {
            put(3001, 8001);
            put(3002, 8002);
            put(3003, 8023);
            put(3004, 8024);
            put(3005, 8101);
            put(3006, 9000);
            put(3007, 8008);
        }
    };
    public static HashMap<Integer, Integer> h = new HashMap<Integer, Integer>() { // from class: com.xunmeng.pinduoduo.chat.base.lego.BaseLegoFunctionConfig$8
        /* JADX INFO: Access modifiers changed from: package-private */
        {
            put(3001, 8001);
            put(3002, 8002);
            put(3003, 8096);
        }
    };
    private final HashMap<Integer, com.xunmeng.pinduoduo.arch.foundation.a.c<au, a>> E = new BaseLegoFunctionConfig$9(this);
    private final t F = new t();
    public Parser.Node i;
    public Parser.Node j;

    public abstract HashMap<Integer, com.xunmeng.pinduoduo.arch.foundation.a.c<au, a>> k();

    public abstract HashMap<Integer, Integer> l();

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ Object D(au auVar, List list, Context context) throws Exception {
        if (list != null && list.size() > 0) {
            String obj = list.get(0).toString();
            if (!TextUtils.isEmpty(obj)) {
                int a2 = com.xunmeng.pinduoduo.basekit.commonutil.b.a(obj);
                if (auVar.e != null) {
                    Object obj2 = auVar.e.get("registered_functions");
                    if (obj2 instanceof HashSet) {
                        return Boolean.valueOf(((HashSet) obj2).contains(Integer.valueOf(a2)));
                    }
                    return null;
                }
                return null;
            }
            return null;
        }
        return null;
    }

    public com.xunmeng.pinduoduo.lego.service.a n(final au auVar) {
        return new com.xunmeng.pinduoduo.lego.service.a(auVar) { // from class: com.xunmeng.pinduoduo.chat.base.lego.c
            private final au b;

            @Override // com.xunmeng.pinduoduo.lego.service.a
            public Object a(List list, Context context) {
                return b.D(this.b, list, context);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.b = auVar;
            }
        };
    }

    public com.xunmeng.pinduoduo.lego.service.a o(au auVar) {
        return this.F.b();
    }

    public com.xunmeng.pinduoduo.lego.service.a p(au auVar) {
        return this.F.c(auVar.c);
    }

    public com.xunmeng.pinduoduo.lego.v8.g.a q(au auVar) {
        return this.F.d(auVar.f9003a);
    }

    public com.xunmeng.pinduoduo.lego.service.a r(au auVar) {
        return this.F.e(auVar.c);
    }

    public com.xunmeng.pinduoduo.lego.service.a s(final au auVar) {
        return new com.xunmeng.pinduoduo.lego.service.a(auVar) { // from class: com.xunmeng.pinduoduo.chat.base.lego.d
            private final au b;

            @Override // com.xunmeng.pinduoduo.lego.service.a
            public Object a(List list, Context context) {
                return b.C(this.b, list, context);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.b = auVar;
            }
        };
    }

    public com.xunmeng.pinduoduo.lego.service.a t(final au auVar) {
        return new com.xunmeng.pinduoduo.lego.service.a(auVar) { // from class: com.xunmeng.pinduoduo.chat.base.lego.e
            private final au b;

            @Override // com.xunmeng.pinduoduo.lego.service.a
            public Object a(List list, Context context) {
                return b.B(this.b, list, context);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.b = auVar;
            }
        };
    }

    public com.xunmeng.pinduoduo.lego.service.a u(au auVar) {
        return this.F.i();
    }

    public com.xunmeng.pinduoduo.lego.v8.g.a v(au auVar) {
        return new com.xunmeng.pinduoduo.lego.v8.g.a(this) { // from class: com.xunmeng.pinduoduo.chat.base.lego.f
            private final b b;

            @Override // com.xunmeng.pinduoduo.lego.v8.g.a
            public Object a(List list, Context context) {
                return this.b.A(list, context);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.b = this;
            }
        };
    }

    public com.xunmeng.pinduoduo.lego.v8.g.a w(au auVar) {
        return new com.xunmeng.pinduoduo.lego.v8.g.a(this) { // from class: com.xunmeng.pinduoduo.chat.base.lego.g
            private final b b;

            @Override // com.xunmeng.pinduoduo.lego.v8.g.a
            public Object a(List list, Context context) {
                return this.b.z(list, context);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.b = this;
            }
        };
    }

    public com.xunmeng.pinduoduo.lego.service.a x(au auVar) {
        return this.F.j();
    }

    public com.xunmeng.pinduoduo.lego.service.a y(au auVar) {
        return this.F.k();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ Object z(List list, Context context) throws Exception {
        if (list != null && list.size() > 2) {
            this.j = (Parser.Node) list.get(2);
            return null;
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ Object B(au auVar, List list, Context context) throws Exception {
        if (!com.xunmeng.pinduoduo.chat.base.c.b.b(list)) {
            EventTrackSafetyUtils.Builder with = EventTrackSafetyUtils.with(auVar.c);
            Map<String, String> a2 = com.xunmeng.pinduoduo.chat.base.c.d.a(list.get(0).toString(), "BaseLegoFunctionConfig");
            if (a2 != null && !a2.isEmpty()) {
                with.append(a2);
            }
            with.click().track();
            return null;
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ Object C(au auVar, List list, Context context) throws Exception {
        if (!com.xunmeng.pinduoduo.chat.base.c.b.b(list)) {
            EventTrackSafetyUtils.Builder with = EventTrackSafetyUtils.with(auVar.c);
            Map<String, String> a2 = com.xunmeng.pinduoduo.chat.base.c.d.a(list.get(0).toString(), "BaseLegoFunctionConfig");
            if (a2 != null && !a2.isEmpty()) {
                with.append(a2);
            }
            with.impr().track();
            return null;
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ Object A(List list, Context context) throws Exception {
        if (!com.xunmeng.pinduoduo.chat.base.c.b.b(list)) {
            this.i = (Parser.Node) list.get(0);
            return null;
        }
        return null;
    }

    public HashMap<Integer, com.xunmeng.pinduoduo.arch.foundation.a.c<au, a>> m() {
        return this.E;
    }
}
