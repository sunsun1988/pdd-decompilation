package com.xunmeng.pinduoduo.wallet.common.accountbiz.fragment;

import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.aimi.android.common.stat.EventTrackInfo;
import com.google.gson.annotations.SerializedName;
import com.xunmeng.core.log.Logger;
import com.xunmeng.core.track.ITracker;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.app_base_ui.widget.PddTitleBar;
import com.xunmeng.pinduoduo.basekit.http.entity.HttpError;
import com.xunmeng.pinduoduo.basekit.util.CollectionUtils;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.glide.GlideUtils;
import com.xunmeng.pinduoduo.util.ImString;
import com.xunmeng.pinduoduo.util.aa;
import com.xunmeng.pinduoduo.wallet.common.accountbiz.fragment.BoundCardVerifyFragment;
import com.xunmeng.pinduoduo.wallet.common.b.c;
import com.xunmeng.pinduoduo.wallet.common.base.WalletBaseFragment;
import com.xunmeng.pinduoduo.wallet.common.network.Action;
import com.xunmeng.pinduoduo.wallet.common.util.n;
import com.xunmeng.pinduoduo.wallet.common.widget.SafeSupportView;
import java.util.Iterator;
import java.util.List;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class BoundCardVerifyFragment extends WalletBaseFragment implements View.OnClickListener {
    private SafeSupportView k;
    private LinearLayout l;
    private View m;
    private TextView n;
    private String o = ImString.get(R.string.wallet_common_bind_bank_yourself);
    private c p;
    @EventTrackInfo(key = "page_name", value = "forgetpassword_checkcard")
    private String pageName;
    @EventTrackInfo(key = "page_sn", value = "92464")
    private String pageSn;

    /* compiled from: Pdd */
    /* loaded from: classes6.dex */
    public static class a {
        @SerializedName("bind_id")

        /* renamed from: a  reason: collision with root package name */
        String f25392a;
        @SerializedName("bank_short")
        String b;
        @SerializedName("card_type")
        int c;
        @SerializedName("card_enc")
        String d;
        @SerializedName("card_scene")
        int e;
        @SerializedName("icon_url")
        String f;
    }

    /* compiled from: Pdd */
    /* loaded from: classes6.dex */
    public static class b {
        @SerializedName("card_name")

        /* renamed from: a  reason: collision with root package name */
        String f25393a;
        @SerializedName("bind_card_list")
        List<a> b;
        @SerializedName("only_bind_foreign_card")
        public boolean c;
    }

    /* compiled from: Pdd */
    /* loaded from: classes6.dex */
    public interface c {
        void b(a aVar, String str);

        void c(String str);

        void d(boolean z);
    }

    private void r() {
        loadingWithDelay(com.pushsdk.a.d);
        n.h(null, new com.xunmeng.pinduoduo.wallet.common.network.g().c("service_code", 100108), new com.xunmeng.pinduoduo.wallet.common.network.a<b>() { // from class: com.xunmeng.pinduoduo.wallet.common.accountbiz.fragment.BoundCardVerifyFragment.1
            @Override // com.xunmeng.pinduoduo.wallet.common.network.i
            /* renamed from: b */
            public void onResponseErrorWithAction(int i, HttpError httpError, b bVar, Action action) {
                Context context;
                BoundCardVerifyFragment.this.hideLoading();
                BoundCardVerifyFragment.this.showErrorStateView(-1);
                if (httpError != null) {
                    String error_msg = httpError.getError_msg();
                    if (TextUtils.isEmpty(error_msg) || (context = BoundCardVerifyFragment.this.getContext()) == null) {
                        return;
                    }
                    com.xunmeng.pinduoduo.wallet.common.widget.dialog.e.c(context, error_msg);
                }
            }

            @Override // com.xunmeng.pinduoduo.wallet.common.network.i
            /* renamed from: c */
            public void onResponseSuccess(int i, b bVar) {
                int i2;
                BoundCardVerifyFragment.this.hideLoading();
                if (!BoundCardVerifyFragment.this.isAdded()) {
                    Logger.logW(com.pushsdk.a.d, "\u0005\u00075Be", "0");
                    return;
                }
                BoundCardVerifyFragment.this.dismissErrorStateView();
                if (bVar == null) {
                    Logger.logW(com.pushsdk.a.d, "\u0005\u00075Bf", "0");
                    return;
                }
                if (!TextUtils.isEmpty(bVar.f25393a)) {
                    BoundCardVerifyFragment.this.o = bVar.f25393a;
                }
                BoundCardVerifyFragment.this.s(bVar.b);
                if (BoundCardVerifyFragment.this.k != null) {
                    SafeSupportView safeSupportView = BoundCardVerifyFragment.this.k;
                    if (bVar.c) {
                        i2 = 8;
                    } else {
                        i2 = 0;
                    }
                    safeSupportView.setVisibility(i2);
                }
                if (BoundCardVerifyFragment.this.p != null) {
                    BoundCardVerifyFragment.this.p.d(bVar.c);
                }
                String format = ImString.format(R.string.wallet_common_bind_card_verify_info_join, "#shield", BoundCardVerifyFragment.this.o);
                int dip2px = ScreenUtil.dip2px(21.0f);
                int dip2px2 = ScreenUtil.dip2px(4.0f);
                new c.a(BoundCardVerifyFragment.this.getContext()).u(BoundCardVerifyFragment.this.n).v(dip2px2).w(dip2px2).E(R.drawable.pdd_res_0x7f0700dc, dip2px, dip2px).C(0).y("#shield").x(format).H().a();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void s(List<a> list) {
        if (this.l == null) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00075Bs", "0");
        } else if (list != null && !list.isEmpty()) {
            CollectionUtils.removeNull(list);
            ITracker.event().with(getContext()).pageElSn(4804164).impr().track();
            this.l.removeAllViews();
            LayoutInflater from = LayoutInflater.from(this.l.getContext());
            Iterator V = l.V(list);
            while (V.hasNext()) {
                final a aVar = (a) V.next();
                View inflate = from.inflate(R.layout.pdd_res_0x7f0c0920, (ViewGroup) this.l, false);
                inflate.setOnClickListener(new View.OnClickListener(this, aVar) { // from class: com.xunmeng.pinduoduo.wallet.common.accountbiz.fragment.i

                    /* renamed from: a  reason: collision with root package name */
                    private final BoundCardVerifyFragment f25400a;
                    private final BoundCardVerifyFragment.a b;

                    @Override // android.view.View.OnClickListener
                    public void onClick(View view) {
                        this.f25400a.b(this.b, view);
                    }

                    /* JADX INFO: Access modifiers changed from: package-private */
                    {
                        this.f25400a = this;
                        this.b = aVar;
                    }
                });
                String e = com.xunmeng.pinduoduo.wallet.common.a.a.e(aVar.b, aVar.c, aVar.d, aVar.e);
                ImageView imageView = (ImageView) inflate.findViewById(R.id.pdd_res_0x7f0909e0);
                l.O((TextView) inflate.findViewById(R.id.pdd_res_0x7f09173b), e);
                if (!TextUtils.isEmpty(aVar.f)) {
                    GlideUtils.with(this).load(aVar.f).into(imageView);
                }
                this.l.addView(inflate);
            }
        } else {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00075Bt", "0");
        }
    }

    private void q(View view) {
        this.l = (LinearLayout) view.findViewById(R.id.pdd_res_0x7f090db3);
        this.m = view.findViewById(R.id.pdd_res_0x7f090454);
        this.n = (TextView) view.findViewById(R.id.pdd_res_0x7f0919c3);
        this.k = (SafeSupportView) view.findViewById(R.id.pdd_res_0x7f0914ab);
        ITracker.event().with(getContext()).pageElSn(4804209).impr().track();
        this.m.setOnClickListener(this);
        initPddTitleBar((PddTitleBar) view.findViewById(R.id.pdd_res_0x7f091d53));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void b(a aVar, View view) {
        if (aa.a()) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00075C2", "0");
            return;
        }
        ITracker.event().with(getContext()).pageElSn(4804164).click().track();
        c cVar = this.p;
        if (cVar != null) {
            cVar.b(aVar, this.o);
        }
    }

    @Override // com.xunmeng.pinduoduo.wallet.common.base.WalletBaseFragment, com.xunmeng.pinduoduo.base.fragment.PDDFragment
    protected View initView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View inflate = layoutInflater.inflate(R.layout.pdd_res_0x7f0c091f, viewGroup, false);
        q(inflate);
        return inflate;
    }

    @Override // com.xunmeng.pinduoduo.wallet.common.base.WalletBaseFragment, com.xunmeng.pinduoduo.base.fragment.SlidePDDFragment, com.xunmeng.pinduoduo.base.fragment.BaseFragment, android.support.v4.app.Fragment
    public void onActivityCreated(Bundle bundle) {
        super.onActivityCreated(bundle);
        r();
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (view.getId() == R.id.pdd_res_0x7f090454) {
            if (aa.a()) {
                Logger.logI(com.pushsdk.a.d, "\u0005\u00075Bo", "0");
                return;
            }
            ITracker.event().with(getContext()).pageElSn(4804209).click().track();
            c cVar = this.p;
            if (cVar != null) {
                cVar.c(this.o);
            }
        }
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.BaseFragment, com.xunmeng.pinduoduo.app_base_ui.widget.OnRetryListener
    public void onRetry() {
        super.onRetry();
        r();
    }

    public void a(c cVar) {
        this.p = cVar;
    }
}
