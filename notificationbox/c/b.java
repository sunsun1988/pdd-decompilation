package com.xunmeng.pinduoduo.notificationbox.c;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.lego.v8.view.LegoView;
import com.xunmeng.pinduoduo.notificationbox.entity.NotificationItem;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class b extends com.xunmeng.pinduoduo.notificationbox.a.a<a> {
    private int g;
    private boolean h;

    /* compiled from: Pdd */
    /* loaded from: classes5.dex */
    public static class a extends com.xunmeng.pinduoduo.notificationbox.a.b {
        private int n;
        private FrameLayout o;
        private LegoView p;
        private NotificationItem q;

        @Override // com.xunmeng.pinduoduo.ui.widget.SimpleHolder
        /* renamed from: a */
        public void bindData(NotificationItem notificationItem) {
            PLog.logI("LegoCardBinder", "type: %d", "0", Integer.valueOf(this.n));
            this.q = notificationItem;
            if (this.p == null) {
                this.p = com.xunmeng.pinduoduo.notificationbox.b.a.a(this.itemView.getContext(), this.o, this.n, new Runnable() { // from class: com.xunmeng.pinduoduo.notificationbox.c.b.a.1
                    @Override // java.lang.Runnable
                    public void run() {
                        a.this.b();
                    }
                });
            }
            try {
                this.p.j(com.xunmeng.pinduoduo.notificationbox.b.a.b(this.n));
                JsonObject jsonObject = new JsonObject();
                jsonObject.add("item", (JsonElement) com.xunmeng.pinduoduo.chat.api.foundation.f.a(notificationItem.originMsgData, JsonObject.class));
                jsonObject.addProperty("width", Integer.valueOf(ScreenUtil.px2dip(ScreenUtil.getDisplayWidthV2(this.itemView.getContext())) - 24));
                this.p.l(jsonObject);
            } catch (Exception e) {
                PLog.i("LegoCardBinder", e);
            }
        }

        public void b() {
            NotificationItem notificationItem = this.q;
            if (notificationItem != null) {
                new com.xunmeng.pinduoduo.notificationbox.an(notificationItem).a(this.itemView.getContext());
            }
        }

        @Override // com.xunmeng.pinduoduo.notificationbox.a.b
        public boolean j() {
            if (this.n == 17) {
                return true;
            }
            return super.j();
        }

        public a(View view, int i) {
            super(view);
            this.n = i;
            this.o = (FrameLayout) view.findViewById(R.id.pdd_res_0x7f0906b9);
        }

        @Override // com.xunmeng.pinduoduo.notificationbox.a.b
        public boolean k() {
            return super.k();
        }
    }

    @Override // com.xunmeng.pinduoduo.notificationbox.a.a
    /* renamed from: e */
    public a b(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        return new a(com.xunmeng.pinduoduo.notificationbox.a.b.d(layoutInflater, viewGroup, R.layout.pdd_res_0x7f0c038d, this.h), this.g);
    }

    public b(int i) {
        this.h = true;
        this.g = i;
    }

    public b(int i, boolean z) {
        this.h = true;
        this.g = i;
        this.h = z;
    }

    @Override // com.xunmeng.pinduoduo.notificationbox.a.a
    /* renamed from: f */
    public void c(a aVar, NotificationItem notificationItem) {
        aVar.bindData(notificationItem);
    }
}
