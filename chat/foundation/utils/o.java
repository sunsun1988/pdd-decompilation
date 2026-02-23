package com.xunmeng.pinduoduo.chat.foundation.utils;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.view.ContextThemeWrapper;
import com.google.gson.JsonObject;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.pinduoduo.base.fragment.BaseFragment;
import com.xunmeng.pinduoduo.basekit.message.Message0;
import com.xunmeng.pinduoduo.basekit.message.MessageCenter;
import com.xunmeng.pinduoduo.chat.biz.multiMedia.bd;
import com.xunmeng.pinduoduo.chat.unifylayer.dcenter.impl.datasdk.submsg.image.Photo;
import com.xunmeng.pinduoduo.drag.EasyTransitionOptions;
import com.xunmeng.router.Router;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class o {

    /* compiled from: Pdd */
    /* loaded from: classes4.dex */
    public static class a {

        /* renamed from: a  reason: collision with root package name */
        JsonObject f11383a = new JsonObject();
        String b;
        Context c;
        ArrayList<Photo> d;

        public a e(int i) {
            this.f11383a.addProperty("PHOTO_SELECT_POSITION", Integer.valueOf(i));
            return this;
        }

        public a f(String str) {
            this.f11383a.addProperty("min_msg_id", str);
            return this;
        }

        public a g(String str) {
            this.f11383a.addProperty("identifier", str);
            return this;
        }

        public a h(String str) {
            this.f11383a.addProperty("origin_merge_msg_id", str);
            return this;
        }

        public a i(boolean z) {
            this.f11383a.addProperty("enable_load_layout", Boolean.valueOf(z));
            return this;
        }

        public a j(boolean z) {
            this.f11383a.addProperty("could_forward", Boolean.valueOf(z));
            return this;
        }

        public a k(boolean z) {
            this.f11383a.addProperty("update_msg_when_video_cached", Boolean.valueOf(z));
            return this;
        }

        public a l(List<String> list) {
            if (list != null && com.xunmeng.pinduoduo.aop_defensor.l.u(list) > 0) {
                com.google.gson.g gVar = new com.google.gson.g();
                Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(list);
                while (V.hasNext()) {
                    gVar.c((String) V.next());
                }
                this.f11383a.add("on_screen_photo_id_list", gVar);
            }
            return this;
        }

        public a m(boolean z) {
            this.f11383a.addProperty("could_search", Boolean.valueOf(z));
            return this;
        }

        public a n(boolean z) {
            this.f11383a.addProperty("enable_long_click", Boolean.valueOf(z));
            return this;
        }

        public a q(boolean z) {
            this.f11383a.addProperty("no_compress_on_animation_back", Boolean.valueOf(z));
            return this;
        }

        public void r() {
            ArrayList<Photo> arrayList = this.d;
            if (arrayList != null && com.xunmeng.pinduoduo.aop_defensor.l.v(arrayList) > 0 && this.c != null) {
                this.f11383a.addProperty("session_id", this.b);
                Bundle bundle = new Bundle();
                bundle.putString(BaseFragment.EXTRA_KEY_PROPS, com.xunmeng.pinduoduo.chat.api.foundation.f.e(this.f11383a));
                Context context = this.c;
                if (context instanceof Activity) {
                    ((Activity) context).overridePendingTransition(0, 0);
                }
                if (this.c instanceof ContextThemeWrapper) {
                    Router.build("ViewChatImageActivity").with(bundle).go(this.c);
                    MessageCenter.getInstance().send(new Message0("global_message_open_chat_preview_page"));
                    return;
                }
                return;
            }
            PLog.logE(com.pushsdk.a.d, "\u0005\u00072Ys", "0");
        }

        public a(Context context, String str) {
            this.b = str;
            this.c = context;
        }

        public a o(ArrayList<Photo> arrayList) {
            bd.a().b(this.b, arrayList);
            this.d = arrayList;
            return this;
        }

        public a p(ArrayList<EasyTransitionOptions.ViewAttrs> arrayList) {
            bd.a().k(this.b, arrayList);
            return this;
        }
    }

    public static a a(Context context, String str) {
        return new a(context, str);
    }
}
