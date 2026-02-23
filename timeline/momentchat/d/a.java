package com.xunmeng.pinduoduo.timeline.momentchat.d;

import com.aimi.android.common.cmt.CMTCallback;
import com.aimi.android.common.http.HttpCall;
import com.google.devtools.build.android.desugar.runtime.ThrowableExtension;
import com.xunmeng.pinduoduo.aj.c;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.basekit.http.entity.HttpError;
import com.xunmeng.pinduoduo.basekit.util.JSONFormatUtils;
import com.xunmeng.pinduoduo.social.common.interfaces.ITimelineFriendsInternalService;
import com.xunmeng.pinduoduo.social.common.r.a;
import com.xunmeng.pinduoduo.timeline.momentchat.entity.MomentsChatUserInfo;
import com.xunmeng.router.Router;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class a {

    /* compiled from: Pdd */
    /* renamed from: com.xunmeng.pinduoduo.timeline.momentchat.d.a$a  reason: collision with other inner class name */
    /* loaded from: classes6.dex */
    public interface InterfaceC0908a<T> {
        void f(T t);

        void g(T t);
    }

    /* compiled from: Pdd */
    /* loaded from: classes6.dex */
    private static class b {

        /* renamed from: a  reason: collision with root package name */
        public static final a f23792a = new a();
    }

    public void b(List<String> list, final CMTCallback<List<MomentsChatUserInfo>> cMTCallback) {
        final ArrayList arrayList = new ArrayList();
        c(list, 0, new InterfaceC0908a<List<MomentsChatUserInfo>>() { // from class: com.xunmeng.pinduoduo.timeline.momentchat.d.a.1
            @Override // com.xunmeng.pinduoduo.timeline.momentchat.d.a.InterfaceC0908a
            /* renamed from: d */
            public void g(List<MomentsChatUserInfo> list2) {
                if (list2 != null) {
                    arrayList.addAll(list2);
                }
                CMTCallback cMTCallback2 = cMTCallback;
                if (cMTCallback2 != null) {
                    cMTCallback2.onResponseSuccess(0, arrayList);
                }
                ((ITimelineFriendsInternalService) Router.build("app_timeline_ITimelineFriendOperate").getGlobalService(ITimelineFriendsInternalService.class)).syncUsers(a.b.h(list2).m(com.xunmeng.pinduoduo.timeline.momentchat.d.b.f23793a).j());
            }

            @Override // com.xunmeng.pinduoduo.timeline.momentchat.d.a.InterfaceC0908a
            /* renamed from: e */
            public void f(List<MomentsChatUserInfo> list2) {
                if (list2 != null) {
                    arrayList.addAll(list2);
                }
            }
        });
    }

    public void c(final List<String> list, int i, final InterfaceC0908a<List<MomentsChatUserInfo>> interfaceC0908a) {
        JSONObject jSONObject = new JSONObject();
        final int u = l.u(list);
        int i2 = i + 50;
        try {
            if (i2 < u) {
                jSONObject.put("other_scid_list", new JSONArray(JSONFormatUtils.toJson(list.subList(i, i2))));
                i = i2;
            } else {
                jSONObject.put("other_scid_list", new JSONArray(JSONFormatUtils.toJson(list.subList(i, u))));
                i = u;
            }
            jSONObject.put("contact_permission", String.valueOf(com.xunmeng.pinduoduo.social.common.util.b.c(com.xunmeng.pinduoduo.util.a.f().g())));
        } catch (Exception e) {
            ThrowableExtension.printStackTrace(e);
        }
        final int i3 = i;
        HttpCall.get().url(com.xunmeng.pinduoduo.timeline.momentchat.b.a.b()).method("post").params(jSONObject.toString()).header(c.b()).callback(new CMTCallback<List<MomentsChatUserInfo>>() { // from class: com.xunmeng.pinduoduo.timeline.momentchat.d.a.2
            @Override // com.xunmeng.pinduoduo.basekit.http.callback.CommonCallback
            /* renamed from: f */
            public void onResponseSuccess(int i4, List<MomentsChatUserInfo> list2) {
                if (i3 < u) {
                    interfaceC0908a.f(list2);
                    a.this.c(list, i3, interfaceC0908a);
                    return;
                }
                interfaceC0908a.g(list2);
            }

            /* JADX INFO: Access modifiers changed from: protected */
            @Override // com.xunmeng.pinduoduo.basekit.http.callback.CommonCallback
            /* renamed from: g */
            public List<MomentsChatUserInfo> parseResponseString(String str) throws Throwable {
                return parseResponseStringToEmbeddedList(str, "user_info_list");
            }

            @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
            public void onFailure(Exception exc) {
                interfaceC0908a.g(null);
            }

            @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
            public void onResponseError(int i4, HttpError httpError) {
                interfaceC0908a.g(null);
            }
        }).build().execute();
    }

    public static a a() {
        return b.f23792a;
    }
}
