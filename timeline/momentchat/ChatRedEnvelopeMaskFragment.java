package com.xunmeng.pinduoduo.timeline.momentchat;

import android.net.Uri;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.aimi.android.common.cmt.CMTCallback;
import com.aimi.android.common.http.HttpCall;
import com.aimi.android.common.util.ToastUtil;
import com.google.devtools.build.android.desugar.runtime.ThrowableExtension;
import com.xunmeng.pinduoduo.api_router.interfaces.RouterService;
import com.xunmeng.pinduoduo.basekit.http.entity.HttpError;
import com.xunmeng.pinduoduo.basekit.util.JSONFormatUtils;
import com.xunmeng.pinduoduo.popup.highlayer.PDDHighLayerFragment;
import com.xunmeng.pinduoduo.popup.highlayer.model.PopupDataModel;
import com.xunmeng.pinduoduo.popup.highlayer.model.ShowOptions;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;
import com.xunmeng.pinduoduo.timeline.momentchat.entity.ChatReceiveInfo;
import com.xunmeng.pinduoduo.timeline.momentchat.view.ChatRedPacketMaskView;
import com.xunmeng.pinduoduo.util.x;
import java.util.concurrent.Callable;
import org.json.JSONException;
import org.json.JSONObject;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class ChatRedEnvelopeMaskFragment extends PDDHighLayerFragment {
    private ChatRedPacketMaskView p;
    private String q;
    private String r;
    private ChatReceiveInfo s;
    private String t;
    private boolean u;

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ ChatReceiveInfo k(PopupDataModel popupDataModel) throws Exception {
        return (ChatReceiveInfo) JSONFormatUtils.fromJson(popupDataModel.data, ChatReceiveInfo.class);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void y(boolean z) {
        String str;
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("detail_data", this.t);
        } catch (JSONException e) {
            ThrowableExtension.printStackTrace(e);
        }
        Uri.Builder appendQueryParameter = com.xunmeng.pinduoduo.aop_defensor.r.a("moments_red_packet_chat_detail.html").buildUpon().appendQueryParameter("activity_style_", "2");
        if (z) {
            str = "1";
        } else {
            str = "0";
        }
        RouterService.getInstance().builder(getActivity(), appendQueryParameter.appendQueryParameter("focus", str).appendQueryParameter("red_envelope_request_id", this.r).build().toString()).s(jSONObject).C(0, 0).r();
        ThreadPool.getInstance().getMainHandler(ThreadBiz.PXQ).postDelayed("ChatRedEnvelopeMaskFragment#close", new Runnable(this) { // from class: com.xunmeng.pinduoduo.timeline.momentchat.j

            /* renamed from: a  reason: collision with root package name */
            private final ChatRedEnvelopeMaskFragment f23803a;

            @Override // java.lang.Runnable
            public void run() {
                this.f23803a.h();
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f23803a = this;
            }
        }, 500L);
        this.u = true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void z() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("change_to_received", com.xunmeng.pinduoduo.arch.foundation.b.f.c(this.s).h(k.f23804a).j(false));
        } catch (JSONException e) {
            ThrowableExtension.printStackTrace(e);
        }
        this.d.f(jSONObject);
    }

    public void f() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("msg_id", this.q);
            jSONObject.put("red_envelope_sn", this.r);
        } catch (JSONException e) {
            ThrowableExtension.printStackTrace(e);
        }
        HttpCall.get().method("post").tag(requestTag()).params(jSONObject.toString()).url(com.xunmeng.pinduoduo.timeline.constant.b.as()).header(com.xunmeng.pinduoduo.aj.c.b()).callback(new CMTCallback<String>() { // from class: com.xunmeng.pinduoduo.timeline.momentchat.ChatRedEnvelopeMaskFragment.2
            @Override // com.xunmeng.pinduoduo.basekit.http.callback.CommonCallback
            /* renamed from: b */
            public void onResponseSuccess(int i, String str) {
                ChatRedEnvelopeMaskFragment.this.t = str;
                ChatRedEnvelopeMaskFragment.this.g((ChatReceiveInfo) JSONFormatUtils.fromJson(str, ChatReceiveInfo.class));
            }

            @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
            public void onFailure(Exception exc) {
                ChatRedEnvelopeMaskFragment.this.g(null);
            }

            @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
            public void onResponseError(int i, HttpError httpError) {
                ChatRedEnvelopeMaskFragment.this.g(null);
            }
        }).build().execute();
    }

    private void v(View view) {
        this.p = (ChatRedPacketMaskView) view.findViewById(R.id.pdd_res_0x7f091344);
    }

    private void w(ChatReceiveInfo chatReceiveInfo) {
        if (ChatReceiveInfo.checkTypeValid(chatReceiveInfo) && this.d.b(new ShowOptions())) {
            this.q = chatReceiveInfo.getMsgId();
            this.r = chatReceiveInfo.getRedEnvelopeSn();
            this.p.b(chatReceiveInfo, new ChatRedPacketMaskView.a() { // from class: com.xunmeng.pinduoduo.timeline.momentchat.ChatRedEnvelopeMaskFragment.1
                @Override // com.xunmeng.pinduoduo.timeline.momentchat.view.ChatRedPacketMaskView.a
                public void b() {
                    ChatRedEnvelopeMaskFragment.this.f();
                }

                @Override // com.xunmeng.pinduoduo.timeline.momentchat.view.ChatRedPacketMaskView.a
                public void c() {
                    ChatRedEnvelopeMaskFragment.this.x();
                }

                @Override // com.xunmeng.pinduoduo.timeline.momentchat.view.ChatRedPacketMaskView.a
                public void d() {
                    ChatRedEnvelopeMaskFragment.this.z();
                }

                @Override // com.xunmeng.pinduoduo.timeline.momentchat.view.ChatRedPacketMaskView.a
                public void e() {
                    ChatRedEnvelopeMaskFragment.this.y(false);
                }
            });
            return;
        }
        z();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void x() {
        if (!x.a(getActivity())) {
            return;
        }
        if (ChatReceiveInfo.showErrorToast(this.s)) {
            ToastUtil.showCustomToast(ChatReceiveInfo.getErrorToastString(this.s));
            this.p.d();
        } else if (ChatReceiveInfo.showDialog(this.s)) {
            this.p.c(this.s);
        } else {
            y(true);
        }
    }

    public void g(ChatReceiveInfo chatReceiveInfo) {
        if (!x.a(getActivity())) {
            return;
        }
        this.s = chatReceiveInfo;
        this.p.M();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void h() {
        z();
        this.u = false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ Boolean i() throws Exception {
        return Boolean.valueOf(x.a(getContext()));
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.PDDFragment
    protected View initView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View inflate = layoutInflater.inflate(R.layout.pdd_res_0x7f0c0623, viewGroup, false);
        v(inflate);
        return inflate;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ Boolean j(com.xunmeng.pinduoduo.bolts.b bVar) throws Exception {
        w((ChatReceiveInfo) bVar.l());
        return true;
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.BaseFragment, android.support.v4.app.Fragment
    public void onStop() {
        super.onStop();
        if (this.u) {
            z();
        }
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.BaseFragment, android.support.v4.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        final PopupDataModel d = this.d.d();
        this.t = d.data;
        com.xunmeng.pinduoduo.bolts.b.f(ThreadBiz.PXQ, "ChatRedEnvelopeMaskFragment#onViewCreated", new Callable(d) { // from class: com.xunmeng.pinduoduo.timeline.momentchat.g

            /* renamed from: a  reason: collision with root package name */
            private final PopupDataModel f23800a;

            @Override // java.util.concurrent.Callable
            public Object call() {
                return ChatRedEnvelopeMaskFragment.k(this.f23800a);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f23800a = d;
            }
        }).h("handleReceiveInfo", new com.xunmeng.pinduoduo.bolts.j(this) { // from class: com.xunmeng.pinduoduo.timeline.momentchat.h
            private final ChatRedEnvelopeMaskFragment b;

            @Override // com.xunmeng.pinduoduo.bolts.j
            public Object a(com.xunmeng.pinduoduo.bolts.b bVar) {
                return this.b.j(bVar);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.b = this;
            }
        }, new Callable(this) { // from class: com.xunmeng.pinduoduo.timeline.momentchat.i

            /* renamed from: a  reason: collision with root package name */
            private final ChatRedEnvelopeMaskFragment f23801a;

            @Override // java.util.concurrent.Callable
            public Object call() {
                return this.f23801a.i();
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f23801a = this;
            }
        });
    }
}
