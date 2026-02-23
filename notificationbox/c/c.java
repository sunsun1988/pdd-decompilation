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
public class c extends com.xunmeng.pinduoduo.notificationbox.a.a<a> {
    private int g;

    /* compiled from: Pdd */
    /* loaded from: classes5.dex */
    public static class a extends com.xunmeng.pinduoduo.notificationbox.a.b {
        private int o;
        private FrameLayout p;
        private LegoView q;
        private NotificationItem r;
        private final String s;

        @Override // com.xunmeng.pinduoduo.ui.widget.SimpleHolder
        /* renamed from: a */
        public void bindData(NotificationItem notificationItem) {
            PLog.logI("LegoCardBinder", "type: %d", "0", Integer.valueOf(this.o));
            this.r = notificationItem;
            if (this.q == null) {
                this.q = com.xunmeng.pinduoduo.notificationbox.b.a.a(this.itemView.getContext(), this.p, this.o, new Runnable() { // from class: com.xunmeng.pinduoduo.notificationbox.c.c.a.1
                    @Override // java.lang.Runnable
                    public void run() {
                        a.this.b();
                    }
                });
            }
            try {
                this.q.k(3106, d.b);
                this.q.j(com.xunmeng.pinduoduo.notificationbox.b.a.b(this.o));
                JsonObject jsonObject = new JsonObject();
                jsonObject.add("item", (JsonElement) com.xunmeng.pinduoduo.chat.api.foundation.f.a(notificationItem.originMsgData, JsonObject.class));
                jsonObject.addProperty("width", Integer.valueOf(ScreenUtil.px2dip(ScreenUtil.getDisplayWidth(this.itemView.getContext())) - 24));
                jsonObject.addProperty("type", this.s);
                this.q.l(jsonObject);
            } catch (Exception e) {
                PLog.i("LegoCardBinder", e);
            }
        }

        public void b() {
            NotificationItem notificationItem = this.r;
            if (notificationItem != null) {
                new com.xunmeng.pinduoduo.notificationbox.an(notificationItem).a(this.itemView.getContext());
            }
        }

        @Override // com.xunmeng.pinduoduo.notificationbox.a.b
        public void e(NotificationItem notificationItem, com.xunmeng.pinduoduo.notificationbox.au auVar) {
            this.itemView.setOnClickListener(new com.xunmeng.pinduoduo.notificationbox.an(notificationItem));
            this.itemView.setTag(notificationItem.pushEntity.getCid());
            this.itemView.setOnLongClickListener(auVar.b);
            this.itemView.setTag(R.id.pdd_res_0x7f09161e, notificationItem);
        }

        public a(View view, int i) {
            super(view);
            this.s = com.xunmeng.pinduoduo.notificationbox.utils.a.c();
            this.o = i;
            this.p = (FrameLayout) view.findViewById(R.id.pdd_res_0x7f0906b9);
        }
    }

    public c(int i) {
        this.g = i;
    }

    @Override // com.xunmeng.pinduoduo.notificationbox.a.a
    /* renamed from: e */
    public a b(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        return new a(layoutInflater.inflate(R.layout.pdd_res_0x7f0c0385, viewGroup, false), this.g);
    }

    @Override // com.xunmeng.pinduoduo.notificationbox.a.a
    /* renamed from: f */
    public void c(a aVar, NotificationItem notificationItem) {
        aVar.bindData(notificationItem);
    }
}
