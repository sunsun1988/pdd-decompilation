package com.xunmeng.pinduoduo.chat.mallsdk.impl;

import android.content.Context;
import android.text.TextUtils;
import com.google.gson.reflect.TypeToken;
import com.xunmeng.pinduoduo.chat.api.foundation.m;
import com.xunmeng.pinduoduo.chat.mallsdk.impl.g;
import com.xunmeng.pinduoduo.chat.mallsdk.impl.node.InstructMessageSyncNode;
import com.xunmeng.pinduoduo.chat.mallsdk.impl.node.user.MallUserInfoRefreshNode;
import com.xunmeng.pinduoduo.chat.mallsdk.model.MallUserInfo;
import com.xunmeng.pinduoduo.mmkv.MMKVCompat;
import com.xunmeng.pinduoduo.mmkv.constants.MMKVModuleSource;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class g extends e {
    private static com.xunmeng.pinduoduo.mmkv.a s = new MMKVCompat.a(MMKVModuleSource.Chat, "app_chat_mall_user_info_save").f();
    private Context q;
    private String r;

    /* compiled from: Pdd */
    /* renamed from: com.xunmeng.pinduoduo.chat.mallsdk.impl.g$1  reason: invalid class name */
    /* loaded from: classes4.dex */
    public class AnonymousClass1 implements com.xunmeng.pinduoduo.chat.api.foundation.g<List<MallUserInfoRefreshNode.RequestUser>> {
        final /* synthetic */ com.xunmeng.pinduoduo.chat.api.foundation.g c;

        AnonymousClass1(com.xunmeng.pinduoduo.chat.api.foundation.g gVar) {
            this.c = gVar;
        }

        @Override // com.xunmeng.pinduoduo.chat.api.foundation.g
        public void b(String str, Object obj) {
            com.xunmeng.pinduoduo.chat.api.foundation.g gVar = this.c;
            if (gVar != null) {
                gVar.b(str, obj);
            }
        }

        @Override // com.xunmeng.pinduoduo.chat.api.foundation.g
        /* renamed from: e */
        public void a(List<MallUserInfoRefreshNode.RequestUser> list) {
            final ArrayList arrayList = new ArrayList();
            m.b.i(list).m(new com.xunmeng.pinduoduo.chat.api.foundation.c(this, arrayList) { // from class: com.xunmeng.pinduoduo.chat.mallsdk.impl.j

                /* renamed from: a  reason: collision with root package name */
                private final g.AnonymousClass1 f11885a;
                private final List b;

                @Override // com.xunmeng.pinduoduo.chat.api.foundation.c
                public void accept(Object obj) {
                    this.f11885a.f(this.b, (MallUserInfoRefreshNode.RequestUser) obj);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f11885a = this;
                    this.b = arrayList;
                }
            });
            com.xunmeng.pinduoduo.chat.api.foundation.g gVar = this.c;
            if (gVar != null) {
                gVar.a(arrayList);
            }
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public final /* synthetic */ void f(List list, MallUserInfoRefreshNode.RequestUser requestUser) {
            MallUserInfo mallUserInfo = new MallUserInfo(requestUser.host_id, requestUser.uid, requestUser.nickname, requestUser.avatar);
            list.add(mallUserInfo);
            g.this.n(mallUserInfo);
        }
    }

    @Override // com.xunmeng.pinduoduo.chat.mallsdk.impl.e
    public boolean m(InstructMessageSyncNode.SyncUserInfoData syncUserInfoData) {
        if (syncUserInfoData != null && syncUserInfoData.users != null) {
            com.xunmeng.pinduoduo.chat.mallsdk.b.a.a(c(), syncUserInfoData.toString());
            m.b.i(syncUserInfoData.users).m(new com.xunmeng.pinduoduo.chat.api.foundation.c(this) { // from class: com.xunmeng.pinduoduo.chat.mallsdk.impl.i

                /* renamed from: a  reason: collision with root package name */
                private final g f11884a;

                @Override // com.xunmeng.pinduoduo.chat.api.foundation.c
                public void accept(Object obj) {
                    this.f11884a.o((InstructMessageSyncNode.SyncUserInfo) obj);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f11884a = this;
                }
            });
        }
        return true;
    }

    public boolean n(MallUserInfo mallUserInfo) {
        if (mallUserInfo == null) {
            return false;
        }
        z(w(mallUserInfo.getMallId(), mallUserInfo.getUserId()), com.xunmeng.pinduoduo.chat.api.foundation.f.e(mallUserInfo));
        v(mallUserInfo.getMallId(), mallUserInfo.getUserId());
        g(Arrays.asList(mallUserInfo));
        return true;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ MallUserInfoRefreshNode.Params p(String str, String str2) {
        return new MallUserInfoRefreshNode.Params(str, str2);
    }

    private void t(List<MallUserInfoRefreshNode.Params> list, com.xunmeng.pinduoduo.chat.api.foundation.g<List<MallUserInfo>> gVar) {
        MallUserInfoRefreshNode.a(list, new AnonymousClass1(gVar));
    }

    private String w(String str, String str2) {
        return "Mall_User_Info_" + this.r + "_" + str + "_" + str2;
    }

    private String x(String str) {
        return "Mall_User_Id_Set_" + this.r + "_" + str;
    }

    private String y(String str) {
        return s.b(str);
    }

    private void z(String str, String str2) {
        s.putString(str, str2);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.xunmeng.pinduoduo.chat.base.b.c
    public String d() {
        return this.r + " MallUserInfoServiceImpl";
    }

    @Override // com.xunmeng.pinduoduo.chat.mallsdk.impl.e
    public void k(String str, String str2) {
        t(Collections.singletonList(new MallUserInfoRefreshNode.Params(str, str2)), null);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void o(InstructMessageSyncNode.SyncUserInfo syncUserInfo) {
        n(new MallUserInfo(syncUserInfo.host_id, syncUserInfo.uid, syncUserInfo.nickname, syncUserInfo.avatar));
    }

    public g(Context context, String str) {
        this.q = context;
        this.r = str;
    }

    private Set<String> u(String str) {
        Set<String> set = (Set) com.xunmeng.pinduoduo.chat.api.foundation.f.b(y(x(str)), new TypeToken<HashSet<String>>() { // from class: com.xunmeng.pinduoduo.chat.mallsdk.impl.MallUserInfoServiceImpl$2
        }.getType());
        if (set == null) {
            return new HashSet();
        }
        return set;
    }

    private void v(String str, String str2) {
        Set<String> u = u(str);
        u.add(str2);
        z(x(str), com.xunmeng.pinduoduo.chat.api.foundation.f.e(u));
    }

    @Override // com.xunmeng.pinduoduo.chat.mallsdk.impl.e
    public void a(final String str, com.xunmeng.pinduoduo.chat.api.foundation.g<List<MallUserInfo>> gVar) {
        t(m.b.i(new ArrayList(u(str))).n(new com.xunmeng.pinduoduo.arch.foundation.a.c(str) { // from class: com.xunmeng.pinduoduo.chat.mallsdk.impl.h

            /* renamed from: a  reason: collision with root package name */
            private final String f11883a;

            @Override // com.xunmeng.pinduoduo.arch.foundation.a.c, com.xunmeng.pinduoduo.arch.foundation.a.b
            public Object apply(Object obj) {
                return g.p(this.f11883a, (String) obj);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f11883a = str;
            }
        }).k(), gVar);
    }

    @Override // com.xunmeng.pinduoduo.chat.mallsdk.impl.e
    public MallUserInfo l(String str, String str2) {
        String y = y(w(str, str2));
        if (TextUtils.isEmpty(y)) {
            return null;
        }
        return (MallUserInfo) com.xunmeng.pinduoduo.chat.api.foundation.f.a(y, MallUserInfo.class);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.xunmeng.pinduoduo.chat.base.b.c
    public String c() {
        return "MallChatManager";
    }
}
