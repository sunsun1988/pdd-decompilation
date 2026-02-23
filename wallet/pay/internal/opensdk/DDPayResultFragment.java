package com.xunmeng.pinduoduo.wallet.pay.internal.opensdk;

import android.content.Intent;
import android.os.Bundle;
import android.support.v4.app.FragmentActivity;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.util.ImString;
import com.xunmeng.pinduoduo.util.aa;
import com.xunmeng.pinduoduo.wallet.common.base.WalletBaseFragment;
import com.xunmeng.pinduoduo.wallet.common.error.WalletMarmot;
import com.xunmeng.pinduoduo.wallet.pay.internal.opensdk.entity.PayResultArgs;
import java.io.Serializable;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class DDPayResultFragment extends WalletBaseFragment implements View.OnClickListener {
    private View b;
    private View c;
    private TextView d;
    private TextView e;
    private String f;

    public static DDPayResultFragment a(PayResultArgs payResultArgs) {
        DDPayResultFragment dDPayResultFragment = new DDPayResultFragment();
        Bundle bundle = new Bundle();
        bundle.putSerializable("__ddp_pay_result_args__", payResultArgs);
        dDPayResultFragment.setArguments(bundle);
        return dDPayResultFragment;
    }

    private void g(PayResultArgs payResultArgs) {
        this.f = payResultArgs.prepayId;
        String str = payResultArgs.orderAmount;
        if (!TextUtils.isEmpty(str)) {
            l.T(this.b, 0);
            TextView textView = this.d;
            l.O(textView, "¥" + str);
        } else {
            l.T(this.b, 8);
        }
        String str2 = payResultArgs.merchantName;
        if (!TextUtils.isEmpty(str)) {
            l.T(this.c, 0);
            l.O(this.e, str2);
            return;
        }
        l.T(this.c, 8);
    }

    private void h(int i) {
        com.xunmeng.pinduoduo.wallet_api.entity.a aVar = new com.xunmeng.pinduoduo.wallet_api.entity.a();
        aVar.f18616a = i;
        if (i == -2) {
            aVar.b = ImString.getString((int) R.string.wallet_pay_user_cancel_pay_result_msg);
        }
        aVar.e = this.f;
        Bundle bundle = new Bundle();
        aVar.d(bundle);
        Intent intent = new Intent();
        intent.putExtras(bundle);
        FragmentActivity activity = getActivity();
        if (activity != null) {
            activity.setResult(-1, intent);
        } else {
            Logger.logE(com.pushsdk.a.d, "\u0005\u00075MR", "0");
        }
        finish();
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.BaseFragment
    public boolean onBackPressed() {
        Logger.logI(com.pushsdk.a.d, "\u0005\u00075MQ", "0");
        h(0);
        return true;
    }

    @Override // com.xunmeng.pinduoduo.wallet.common.base.WalletBaseFragment, com.xunmeng.pinduoduo.base.fragment.SlidePDDFragment, com.xunmeng.pinduoduo.base.fragment.BaseFragment, android.support.v4.app.Fragment
    public void onActivityCreated(Bundle bundle) {
        super.onActivityCreated(bundle);
        Bundle arguments = getArguments();
        if (arguments == null) {
            WalletMarmot.d(WalletMarmot.MarmotError.OPEN_SDK_FRAGMENT_ARGS_ERROR).l();
            Logger.logE(com.pushsdk.a.d, "\u0005\u00075Ma", "0");
            h(-1);
            return;
        }
        Serializable serializable = arguments.getSerializable("__ddp_pay_result_args__");
        if (serializable instanceof PayResultArgs) {
            g((PayResultArgs) serializable);
            return;
        }
        WalletMarmot.d(WalletMarmot.MarmotError.OPEN_SDK_FRAGMENT_ARGS_ERROR).l();
        Logger.logE(com.pushsdk.a.d, "\u0005\u00075MN", "0");
        h(-1);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (view.getId() != R.id.pdd_res_0x7f091133 || aa.a()) {
            return;
        }
        Logger.logI(com.pushsdk.a.d, "\u0005\u00075MP", "0");
        h(0);
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.BaseFragment, android.support.v4.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        this.b = view.findViewById(R.id.pdd_res_0x7f091130);
        this.c = view.findViewById(R.id.pdd_res_0x7f091135);
        this.d = (TextView) view.findViewById(R.id.pdd_res_0x7f091131);
        this.e = (TextView) view.findViewById(R.id.pdd_res_0x7f091136);
        View findViewById = view.findViewById(R.id.pdd_res_0x7f091133);
        if (findViewById != null) {
            findViewById.setOnClickListener(this);
        }
    }

    @Override // com.xunmeng.pinduoduo.wallet.common.base.WalletBaseFragment
    protected int getPageLayoutResourceId() {
        return R.layout.pdd_res_0x7f0c094e;
    }
}
