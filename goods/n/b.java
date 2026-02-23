package com.xunmeng.pinduoduo.goods.n;

import android.content.Context;
import android.content.DialogInterface;
import android.text.TextUtils;
import android.view.View;
import com.aimi.android.common.callback.ICommonCallBack;
import com.aimi.android.common.util.ToastUtil;
import com.aimi.android.hybrid.module.AMNotification;
import com.google.gson.JsonObject;
import com.google.gson.g;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.app_base_ui.helper.AlertDialogHelper;
import com.xunmeng.pinduoduo.basekit.message.Message0;
import com.xunmeng.pinduoduo.goods.ProductDetailFragment;
import com.xunmeng.pinduoduo.goods.entity.RemotePushMessageBody;
import com.xunmeng.pinduoduo.goods.model.m;
import com.xunmeng.pinduoduo.goods.navigation.bottom.c;
import com.xunmeng.pinduoduo.goods.util.ag;
import com.xunmeng.pinduoduo.goods.util.n;
import com.xunmeng.pinduoduo.util.ImString;
import com.xunmeng.pinduoduo.util.x;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class b {
    private final WeakReference<ProductDetailFragment> e;
    private final com.xunmeng.pinduoduo.goods.n.a f;
    private final c.a g;

    /* compiled from: Pdd */
    /* loaded from: classes4.dex */
    public static class a implements DialogInterface.OnShowListener, View.OnClickListener {

        /* renamed from: a  reason: collision with root package name */
        private WeakReference<Context> f16090a;
        private int b;

        public void onClick(View view) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00073Eg", "0");
            Context context = this.f16090a.get();
            if (x.a(context)) {
                com.xunmeng.pinduoduo.goods.utils.track.b.b(context).b(this.b).n().p();
                return;
            }
            Logger.logE(com.pushsdk.a.d, "\u0005\u00073Eh", "0");
            com.xunmeng.pinduoduo.goods.m.a.c.b(context, 50000, "GoodsDetail.GoodsNotificationRemotePresenter#click", "fragment is invalid");
        }

        @Override // android.content.DialogInterface.OnShowListener
        public void onShow(DialogInterface dialogInterface) {
            Context context = this.f16090a.get();
            if (x.a(context)) {
                com.xunmeng.pinduoduo.goods.utils.track.b.b(context).b(this.b).o().p();
            }
        }

        public a(Context context, int i) {
            this.f16090a = new WeakReference<>(context);
            this.b = i;
        }
    }

    private Context h() {
        if (this.e.get() != null) {
            return this.e.get().getContext();
        }
        return null;
    }

    private void i(m mVar) {
        if (mVar != null && mVar.d() != null) {
            Message0 message0 = new Message0("goods_detail_remote_noitification_changed");
            message0.put(mVar.u(), Long.valueOf(ag.o(mVar.d())));
            AMNotification.get().broadcast(message0.name, message0.payload);
        }
    }

    public boolean a() {
        if (this.e.get() != null && this.e.get().isAdded()) {
            return false;
        }
        return true;
    }

    public ProductDetailFragment b() {
        return this.e.get();
    }

    public b(ProductDetailFragment productDetailFragment, c.a aVar) {
        this.e = new WeakReference<>(productDetailFragment);
        this.f = new com.xunmeng.pinduoduo.goods.n.a(productDetailFragment.getContext());
        this.g = aVar;
    }

    private void j(RemotePushMessageBody remotePushMessageBody) {
        ProductDetailFragment b = b();
        if (!n.b(b) || remotePushMessageBody == null || b.z() == null) {
            return;
        }
        c.a aVar = this.g;
        if (aVar != null) {
            aVar.a();
        }
        if (remotePushMessageBody.getReserveWindow() == 1) {
            k(remotePushMessageBody);
            return;
        }
        String string = ImString.getString((int) R.string.goods_detail_spike_remind_success_content_new);
        AlertDialogHelper.build(h()).title(ImString.getString((int) R.string.goods_detail_spike_remind_success_title_new)).content(string).confirm(ImString.getString((int) R.string.goods_detail_spike_remind_success_confirm_btn_text_new)).showCloseBtn(true).onConfirm(new a(h(), 99218) { // from class: com.xunmeng.pinduoduo.goods.n.b.1
            @Override // com.xunmeng.pinduoduo.goods.n.b.a, android.view.View.OnClickListener
            public void onClick(View view) {
                Logger.logI(com.pushsdk.a.d, "\u0005\u00073Eg", "0");
                if (b.this.a()) {
                    Logger.logE(com.pushsdk.a.d, "\u0005\u00073Em", "0");
                    com.xunmeng.pinduoduo.goods.m.a.c.a(50000, "GoodsDetail.GoodsNotificationRemotePresenter#click", "fragment not attach");
                    return;
                }
                b.this.b().x();
                super.onClick(view);
            }
        }).cancel(ImString.get(R.string.goods_detail_cancel)).onCancel(new a(h(), 99219)).onShow(new a(h(), 99220)).show();
    }

    private void k(RemotePushMessageBody remotePushMessageBody) {
        Context h = h();
        if (h != null && remotePushMessageBody != null) {
            JsonObject jsonObject = new JsonObject();
            jsonObject.addProperty("reserveTips", remotePushMessageBody.getReserveTips());
            jsonObject.addProperty("wannaTips", remotePushMessageBody.getWannaTips());
            jsonObject.addProperty("shareTips", remotePushMessageBody.getShareTips());
            jsonObject.addProperty("buttonTips", remotePushMessageBody.getButtonTips());
            jsonObject.addProperty("reserveWindow", Integer.valueOf(remotePushMessageBody.getReserveWindow()));
            jsonObject.addProperty("success", Integer.valueOf(remotePushMessageBody.isSuccess() ? 1 : 0));
            List<RemotePushMessageBody.UserInfo> wannaList = remotePushMessageBody.getWannaList();
            if (wannaList == null) {
                wannaList = new ArrayList<>();
            }
            g gVar = new g();
            Iterator V = l.V(wannaList);
            while (V.hasNext()) {
                RemotePushMessageBody.UserInfo userInfo = (RemotePushMessageBody.UserInfo) V.next();
                if (userInfo != null && !TextUtils.isEmpty(userInfo.getAvatar())) {
                    gVar.c(userInfo.getAvatar());
                }
            }
            jsonObject.add("wannaList", gVar);
            new com.xunmeng.pinduoduo.goods.t.a().c(h, jsonObject, null);
        }
    }

    public void c(final m mVar) {
        if (!com.aimi.android.common.auth.b.K()) {
            com.xunmeng.pinduoduo.api_login.b.a.a().b().a(h());
        } else {
            this.f.a(mVar, new ICommonCallBack(this, mVar) { // from class: com.xunmeng.pinduoduo.goods.n.c

                /* renamed from: a  reason: collision with root package name */
                private final b f16091a;
                private final m b;

                @Override // com.aimi.android.common.callback.ICommonCallBack
                public void invoke(int i, Object obj) {
                    this.f16091a.d(this.b, i, (RemotePushMessageBody) obj);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f16091a = this;
                    this.b = mVar;
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void d(m mVar, int i, RemotePushMessageBody remotePushMessageBody) {
        if (!x.a(h())) {
            return;
        }
        if (i == 0 && remotePushMessageBody != null && remotePushMessageBody.isSuccess()) {
            j(remotePushMessageBody);
            i(mVar);
            return;
        }
        ToastUtil.showCustomToast(ImString.get(R.string.goods_detail_local_push_request_failure));
    }
}
