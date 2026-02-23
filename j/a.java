package com.xunmeng.pinduoduo.j;

import android.content.Context;
import com.tencent.mm.opensdk.openapi.IWXAPI;
import com.tencent.mm.opensdk.openapi.WXAPIFactory;
import com.xunmeng.pinduoduo.basekit.common.NewAppConfig;
import com.xunmeng.pinduoduo.putils.NewBaseApplication;
import com.xunmeng.pinduoduo.util.ImString;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class a {
    private String j;
    private String k;
    private String l;
    private String m;
    private String n;
    private final byte[] o;
    private final byte[] p;
    private final byte[] q;
    private final byte[] r;
    private String s;
    private String t;

    private a() {
        this.o = new byte[]{119, 120, 55, 55, 100, 53, 51, 98, 56, 52, 52, 51, 52, 98, 57, 100, 57, 97};
        this.p = new byte[]{119, 120, 55, 55, 51, 97, 50, 56, 54, 101, 97, 51, 55, 102, 48, 50, 49, 54};
        this.q = new byte[]{49, 49, 48, 52, 55, 57, 48, 49, 49, 49};
        this.r = new byte[]{51, 57, 48, 55, 52, 50, 49, 57, 56, 53};
        u(NewBaseApplication.getContext());
    }

    public static final a a() {
        return C0694a.b;
    }

    private void u(Context context) {
        String str;
        if (NewAppConfig.c()) {
            str = new String(this.p);
        } else {
            str = new String(this.o);
        }
        this.j = str;
        this.k = new String(this.q);
        this.n = new String(this.r);
        this.l = ImString.getStringForAop(context, R.string.pdd_sina_redirect_url);
        this.m = ImString.getStringForAop(context, R.string.pdd_sina_scope);
        this.t = ImString.getStringForAop(context, R.string.share_group_content);
        this.s = ImString.getStringForAop(context, R.string.share_goods_content);
    }

    public IWXAPI i(Context context) {
        IWXAPI createWXAPI = WXAPIFactory.createWXAPI(com.xunmeng.pinduoduo.bridge.a.b(com.xunmeng.pinduoduo.bridge.a.b(context)), a().b(), true);
        createWXAPI.setLogImpl(new b());
        return createWXAPI;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: Pdd */
    /* renamed from: com.xunmeng.pinduoduo.j.a$a  reason: collision with other inner class name */
    /* loaded from: classes4.dex */
    public static class C0694a {
        private static final a b = new a();
    }

    public String b() {
        return this.j;
    }

    public String c() {
        return this.k;
    }

    public String d() {
        return this.l;
    }

    public String e() {
        return this.m;
    }

    public String f() {
        return this.n;
    }

    public String g() {
        return this.s;
    }

    public String h() {
        return this.t;
    }
}
