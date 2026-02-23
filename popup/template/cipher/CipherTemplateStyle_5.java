package com.xunmeng.pinduoduo.popup.template.cipher;

import android.graphics.drawable.ColorDrawable;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import com.bumptech.glide.Priority;
import com.xunmeng.pinduoduo.glide.GlideUtils;
import com.xunmeng.pinduoduo.popup.entity.PopupEntity;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class CipherTemplateStyle_5 extends a {
    private TextView cipherJumpButton;
    private View couponDescView;
    private ImageView couponPriceTextBgView;
    private TextView couponPriceTextView;
    private ImageView descImageView;
    private TextView descTextView;
    private TextView goodsPriceTextView;

    @Override // com.xunmeng.pinduoduo.popup.template.cipher.a
    protected View createCipherView(FrameLayout frameLayout) {
        View inflate = LayoutInflater.from(this.hostActivity).inflate(R.layout.pdd_res_0x7f0c0415, (ViewGroup) frameLayout, false);
        this.descTextView = (TextView) inflate.findViewById(R.id.pdd_res_0x7f090445);
        this.descImageView = (ImageView) inflate.findViewById(R.id.pdd_res_0x7f090444);
        this.couponDescView = inflate.findViewById(R.id.pdd_res_0x7f090440);
        this.couponPriceTextView = (TextView) inflate.findViewById(R.id.pdd_res_0x7f090441);
        this.goodsPriceTextView = (TextView) inflate.findViewById(R.id.pdd_res_0x7f090447);
        this.cipherJumpButton = (TextView) inflate.findViewById(R.id.pdd_res_0x7f090448);
        this.couponPriceTextBgView = (ImageView) inflate.findViewById(R.id.pdd_res_0x7f090442);
        if (!TextUtils.isEmpty(this.cipherEntity.getAfwButton())) {
            com.xunmeng.pinduoduo.aop_defensor.l.O(this.cipherJumpButton, this.cipherEntity.getAfwButton());
        }
        TextView textView = this.descTextView;
        com.xunmeng.pinduoduo.aop_defensor.l.O(textView, "“" + this.cipherEntity.getTitle() + "”");
        GlideUtils.with(getHostActivity()).load("https://funimg.pddpic.com/popup/520fcbfb-f558-4430-83cf-132f657085f7.png").placeholder(new ColorDrawable(com.xunmeng.pinduoduo.aop_defensor.h.a("#FE7D00"))).into(this.couponPriceTextBgView);
        t ext = this.cipherEntity.getExt();
        if (ext == null) {
            com.xunmeng.pinduoduo.aop_defensor.l.T(this.couponDescView, 8);
        } else {
            TextView textView2 = this.couponPriceTextView;
            com.xunmeng.pinduoduo.aop_defensor.l.O(textView2, ext.a() + "元券");
            com.xunmeng.pinduoduo.aop_defensor.l.O(this.goodsPriceTextView, ext.b());
        }
        GlideUtils.with(this.hostActivity).load(this.cipherEntity.getPicUrl()).isWebp(true).priority(Priority.IMMEDIATE).into(this.descImageView);
        inflate.findViewById(R.id.pdd_res_0x7f09043f).setOnClickListener(new View.OnClickListener(this) { // from class: com.xunmeng.pinduoduo.popup.template.cipher.p

            /* renamed from: a  reason: collision with root package name */
            private final CipherTemplateStyle_5 f19495a;

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                this.f19495a.lambda$createCipherView$0$CipherTemplateStyle_5(view);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f19495a = this;
            }
        });
        inflate.findViewById(R.id.pdd_res_0x7f090448).setOnClickListener(new View.OnClickListener(this) { // from class: com.xunmeng.pinduoduo.popup.template.cipher.q

            /* renamed from: a  reason: collision with root package name */
            private final CipherTemplateStyle_5 f19496a;

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                this.f19496a.lambda$createCipherView$1$CipherTemplateStyle_5(view);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f19496a = this;
            }
        });
        return inflate;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void lambda$createCipherView$1$CipherTemplateStyle_5(View view) {
        if (!TextUtils.isEmpty(this.cipherEntity.getUrl())) {
            dismissAndForward(this.cipherEntity.getUrl());
        } else {
            dismiss(true);
        }
    }

    @Override // com.xunmeng.pinduoduo.popup.template.cipher.a
    protected View getReportButton() {
        return getCipherView().findViewById(R.id.pdd_res_0x7f09044b);
    }

    public CipherTemplateStyle_5(PopupEntity popupEntity) {
        super(popupEntity);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void lambda$createCipherView$0$CipherTemplateStyle_5(View view) {
        dismiss();
    }
}
