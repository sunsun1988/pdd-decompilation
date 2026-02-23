package com.xunmeng.pinduoduo.chat.biz.inputPanelBiz.b;

import android.support.v7.widget.LinearLayoutManager;
import android.support.v7.widget.RecyclerView;
import android.text.TextUtils;
import android.view.MotionEvent;
import com.aimi.android.common.stat.util.NewEventTrackerUtils;
import com.google.gson.JsonObject;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.chat.api.entity.chat.ClickAction;
import com.xunmeng.pinduoduo.chat.api.foundation.m;
import com.xunmeng.pinduoduo.chat.base.c.r;
import com.xunmeng.pinduoduo.chat.newChat.base.msglist.MsgPageProps;
import com.xunmeng.pinduoduo.deprecated.chat.entity.TopAction;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class b {

    /* renamed from: a  reason: collision with root package name */
    public com.xunmeng.pinduoduo.deprecated.chat.adapter.b f9214a;
    private boolean j;
    private RecyclerView k;
    private boolean l = true;
    private List<TopAction> m;
    private a n;

    private void p(int i) {
        RecyclerView recyclerView = this.k;
        if (recyclerView != null) {
            NewEventTrackerUtils.with(recyclerView.getContext()).pageElSn(i).impr().track();
        }
    }

    public void b(List<TopAction> list, boolean z) {
        if (!this.l || this.k == null) {
            return;
        }
        if (list != null && l.u(list) > 0) {
            this.k.setVisibility(0);
            if (this.f9214a == null) {
                com.xunmeng.pinduoduo.deprecated.chat.adapter.b bVar = new com.xunmeng.pinduoduo.deprecated.chat.adapter.b(this.k.getContext(), this.j);
                this.f9214a = bVar;
                this.k.setAdapter(bVar);
                RecyclerView recyclerView = this.k;
                recyclerView.setLayoutManager(new LinearLayoutManager(recyclerView.getContext(), 0, false));
                this.f9214a.f13909a = this.n;
                RecyclerView recyclerView2 = this.k;
                recyclerView2.addOnItemTouchListener(new com.xunmeng.pinduoduo.chat.foundation.c.a(recyclerView2) { // from class: com.xunmeng.pinduoduo.chat.biz.inputPanelBiz.b.b.1
                    @Override // com.xunmeng.pinduoduo.chat.foundation.c.a
                    public void c(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
                        b.this.f9214a.d(-1);
                    }

                    @Override // com.xunmeng.pinduoduo.chat.foundation.c.a
                    public void d(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
                        b.this.f9214a.d(-1);
                    }

                    @Override // com.xunmeng.pinduoduo.chat.foundation.c.a
                    public void e(MotionEvent motionEvent) {
                        b.this.f9214a.d(-1);
                    }
                });
            }
            this.m = new ArrayList(list);
            this.f9214a.c(list);
            if (z) {
                o(list);
                return;
            }
            return;
        }
        this.k.setVisibility(8);
    }

    public void c() {
        RecyclerView recyclerView = this.k;
        if (recyclerView != null) {
            recyclerView.setVisibility(8);
        }
        this.l = false;
    }

    public void d(TopAction topAction) {
        List<TopAction> list;
        if (topAction != null && (list = this.m) != null) {
            Iterator V = l.V(list);
            while (V.hasNext()) {
                if (TextUtils.equals(((TopAction) V.next()).getText(), topAction.getText())) {
                    V.remove();
                }
            }
            b(this.m, false);
        }
    }

    public void e() {
        m.a(this.f9214a, e.f9218a);
    }

    public b(MsgPageProps msgPageProps, RecyclerView recyclerView, a aVar) {
        String str;
        boolean z = true;
        this.k = recyclerView;
        this.n = aVar;
        com.xunmeng.pinduoduo.chat.unifylayer.config.b a2 = com.xunmeng.pinduoduo.chat.unifylayer.config.b.a();
        if (msgPageProps != null) {
            str = msgPageProps.identifier;
        } else {
            str = null;
        }
        this.j = (a2.g(str) != 2 || TextUtils.equals((CharSequence) m.b.a(msgPageProps).g(c.f9216a).g(d.f9217a).b(), r.a())) ? false : false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ String f(TopAction topAction) {
        return (String) m.b.a(topAction).g(g.f9220a).g(h.f9221a).g(i.f9222a).c(com.pushsdk.a.d);
    }

    private void o(List<TopAction> list) {
        if (l.u(list) > 0) {
            StringBuilder sb = new StringBuilder("[");
            Iterator V = l.V(list);
            while (V.hasNext()) {
                sb.append("\"");
                sb.append(((TopAction) V.next()).getText());
                sb.append("\",");
            }
            sb.append("]");
            String replace = sb.toString().replace(",]", "]");
            List k = m.b.i(list).n(f.f9219a).k();
            StringBuilder sb2 = new StringBuilder("[");
            Iterator V2 = l.V(k);
            while (V2.hasNext()) {
                sb2.append((String) V2.next());
                sb2.append(",");
            }
            sb2.append("]");
            NewEventTrackerUtils.with(this.k.getContext()).pageElSn(5584090).append("name", replace).append("params", sb2.toString().replace(",]", "]")).impr().track();
            Iterator V3 = l.V(list);
            while (V3.hasNext()) {
                TopAction topAction = (TopAction) V3.next();
                if (topAction.getClick_action() != null) {
                    ClickAction click_action = topAction.getClick_action();
                    String str = null;
                    JsonObject params = click_action.getParams();
                    if (params != null && params.has("type")) {
                        str = params.get("type").getAsString();
                    }
                    if (l.R("pop_coupon_list", click_action.getName())) {
                        p(1186036);
                    } else if (l.R("common_order_list", click_action.getName()) && l.R("refund", str)) {
                        p(1185999);
                    } else if (l.R("common_order_list", click_action.getName()) && l.R("all", str)) {
                        p(1186070);
                    }
                }
            }
        }
    }
}
