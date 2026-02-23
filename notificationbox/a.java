package com.xunmeng.pinduoduo.notificationbox;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.ColorDrawable;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.aimi.android.common.util.RandomUtils;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.pinduoduo.app_base_ui.widget.PDDRecyclerView;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.glide.GlideUtils;
import com.xunmeng.pinduoduo.glide.target.EmptyTarget;
import com.xunmeng.pinduoduo.notificationbox.entity.BrandInfo;
import com.xunmeng.pinduoduo.notificationbox.entity.NotificationItem;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class a extends com.xunmeng.pinduoduo.notificationbox.a.b implements PDDRecyclerView.IRecycleHolder {

    /* renamed from: a  reason: collision with root package name */
    public int f18371a;
    private BrandInfo n;

    public void b(View.OnLongClickListener onLongClickListener, NotificationItem notificationItem) {
        if (notificationItem != null && notificationItem.pushEntity != null && notificationItem.getBrandInfo() != null) {
            if (TextUtils.isEmpty(notificationItem.getBrandInfo().getBack_image())) {
                m(false);
                return;
            }
            m(true);
            final int nextInt = RandomUtils.getInstance().nextInt();
            this.f18371a = nextInt;
            this.n = notificationItem.getBrandInfo();
            View findById = findById(R.id.pdd_res_0x7f091dc1);
            final ImageView imageView = (ImageView) findById(R.id.pdd_res_0x7f0909da);
            if (this.n.getBack_image_height() > 0 && this.n.getBack_image_width() > 0) {
                BrandInfo o = o(this.itemView.getContext(), this.n);
                ViewGroup.LayoutParams layoutParams = findById.getLayoutParams();
                ViewGroup.LayoutParams layoutParams2 = imageView.getLayoutParams();
                int back_image_height = o.getBack_image_height();
                layoutParams2.height = back_image_height;
                layoutParams.height = back_image_height;
                ViewGroup.LayoutParams layoutParams3 = findById.getLayoutParams();
                ViewGroup.LayoutParams layoutParams4 = imageView.getLayoutParams();
                int back_image_width = o.getBack_image_width();
                layoutParams4.width = back_image_width;
                layoutParams3.width = back_image_width;
            } else {
                PLog.logW(com.pushsdk.a.d, "\u0005\u00074cs", "0");
            }
            imageView.setImageDrawable(new ColorDrawable(com.xunmeng.pinduoduo.aop_defensor.h.a("#FCFCFC")));
            GlideUtils.with(this.itemView.getContext()).load(this.n.getBack_image()).isWebp(true).width(ScreenUtil.getDisplayWidth(this.itemView.getContext())).error(R.drawable.pdd_res_0x7f070570).hd(true).asBitmap().build().into(new EmptyTarget<Bitmap>() { // from class: com.xunmeng.pinduoduo.notificationbox.a.1
                @Override // com.xunmeng.pinduoduo.glide.target.EmptyTarget
                /* renamed from: d */
                public void onResourceReady(Bitmap bitmap) {
                    if (a.this.f18371a != nextInt) {
                        return;
                    }
                    imageView.setImageBitmap(bitmap);
                }
            });
            return;
        }
        m(false);
    }

    private BrandInfo o(Context context, BrandInfo brandInfo) {
        int dip2px = ScreenUtil.dip2px(200.0f);
        int displayWidth = ScreenUtil.getDisplayWidth(context) - ScreenUtil.dip2px(24.0f);
        int back_image_height = (int) ((displayWidth * brandInfo.getBack_image_height()) / brandInfo.getBack_image_width());
        if (back_image_height < dip2px) {
            PLog.logW(com.pushsdk.a.d, "\u0005\u00074cY\u0005\u0007%d", "0", Integer.valueOf(back_image_height));
        } else {
            dip2px = back_image_height;
        }
        BrandInfo brandInfo2 = new BrandInfo();
        brandInfo2.setBack_image(brandInfo.getBack_image());
        brandInfo2.setBack_image_width(displayWidth);
        brandInfo2.setBack_image_height(dip2px);
        return brandInfo2;
    }

    @Override // com.xunmeng.pinduoduo.app_base_ui.widget.PDDRecyclerView.IRecycleHolder
    public void onRecycle() {
        ImageView imageView = (ImageView) findById(R.id.pdd_res_0x7f0909da);
        if (imageView != null) {
            GlideUtils.clear(imageView);
            imageView.setImageDrawable(null);
        }
        TextView textView = (TextView) findById(R.id.pdd_res_0x7f091be2);
        if (textView != null) {
            com.xunmeng.pinduoduo.aop_defensor.l.O(textView, com.pushsdk.a.d);
        }
    }

    public a(View view) {
        super(view);
    }
}
