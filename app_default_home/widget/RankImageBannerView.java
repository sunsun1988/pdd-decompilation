package com.xunmeng.pinduoduo.app_default_home.widget;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Shader;
import android.support.constraint.ConstraintLayout;
import android.text.TextPaint;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.android.efix.d;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.pinduoduo.aop_defensor.h;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.app_default_home.entity.HomeGoods;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.entity.Goods;
import com.xunmeng.pinduoduo.glide.GlideUtils;
import com.xunmeng.pinduoduo.util.r;
import java.util.Map;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class RankImageBannerView extends ConstraintLayout {
    public static com.android.efix.a n;
    private HomeGoods q;
    private ImageView r;
    private ImageView s;
    private TextView t;
    private ConstraintLayout u;
    private Paint v;

    private void w(int i, int i2, String str, ImageView imageView) {
        if (d.c(new Object[]{new Integer(i), new Integer(i2), str, imageView}, this, n, false, 3759).f1422a) {
            return;
        }
        GlideUtils.with(getContext()).load(str).into(imageView);
        imageView.getLayoutParams().width = ScreenUtil.dip2px((i * 17.0f) / i2);
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        if (d.c(new Object[]{canvas}, this, n, false, 3762).f1422a) {
            return;
        }
        super.onDraw(canvas);
        if (this.v != null) {
            canvas.drawRect(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), this.v);
        }
    }

    public void p(Map<String, String> map) {
        HomeGoods homeGoods;
        if (!d.c(new Object[]{map}, this, n, false, 3765).f1422a && (homeGoods = this.q) != null && homeGoods.getImageBanner() != null && this.q.getImageBanner().getType() == 3 && this.q.getImageBanner().getTrack() != null) {
            l.I(map, "image_banner_track_info", this.q.getImageBanner().getTrack());
        }
    }

    public void o(HomeGoods homeGoods, int i) {
        ConstraintLayout constraintLayout;
        if (d.c(new Object[]{homeGoods, new Integer(i)}, this, n, false, 3753).f1422a) {
            return;
        }
        this.q = homeGoods;
        if (homeGoods != null && homeGoods.getImageBanner() != null && this.q.getImageBanner().getType() == 3) {
            Goods.LeftPart leftPart = this.q.getImageBanner().getLeftPart();
            Goods.RightPart rightPart = this.q.getImageBanner().getRightPart();
            Goods.MiddlePart middlePart = this.q.getImageBanner().getMiddlePart();
            if (leftPart != null && rightPart != null && middlePart != null && !TextUtils.isEmpty(middlePart.getTextName()) && !TextUtils.isEmpty(middlePart.getBackStartColor()) && !TextUtils.isEmpty(middlePart.getBackEndColor()) && !TextUtils.isEmpty(middlePart.getTextColor()) && this.q.getImageBanner().getHeight() > 0) {
                ConstraintLayout constraintLayout2 = this.u;
                if (constraintLayout2 != null && constraintLayout2.getLayoutParams() != null) {
                    this.u.getLayoutParams().height = ScreenUtil.dip2px(this.q.getImageBanner().getHeight());
                }
                if (this.v == null) {
                    this.v = new Paint();
                }
                if (Math.abs(middlePart.getxEnd()) <= 1.0f && Math.abs(middlePart.getyEnd()) <= 1.0f && (constraintLayout = this.u) != null && constraintLayout.getLayoutParams() != null) {
                    this.v.setShader(new LinearGradient(0.0f, 0.0f, i * middlePart.getxEnd(), middlePart.getyEnd() * this.u.getLayoutParams().height, r.b(middlePart.getBackStartColor(), -45512), r.b(middlePart.getBackEndColor(), -39865), Shader.TileMode.CLAMP));
                }
                if (this.r != null && leftPart.getIcon() != null && leftPart.getWidth() > 0 && leftPart.getHeight() > 0) {
                    w(leftPart.getWidth(), leftPart.getHeight(), leftPart.getIcon(), this.r);
                }
                if (this.s != null && rightPart.getIcon() != null && rightPart.getWidth() > 0 && rightPart.getHeight() > 0) {
                    w(rightPart.getWidth(), rightPart.getHeight(), rightPart.getIcon(), this.s);
                }
                if (this.t != null && middlePart.getTextName() != null && middlePart.getGoodsCategoryName() != null) {
                    TextPaint paint = this.t.getPaint();
                    if (paint.measureText(middlePart.getGoodsCategoryName() + middlePart.getTextName()) >= i - ScreenUtil.dip2px(38.0f)) {
                        l.O(this.t, middlePart.getTextName());
                    } else {
                        l.O(this.t, h.h("%s%s", middlePart.getGoodsCategoryName(), middlePart.getTextName()));
                    }
                    this.t.setTextColor(r.b(middlePart.getTextColor(), 16777215));
                    setVisibility(0);
                    return;
                }
                PLog.logW(com.pushsdk.a.d, "\u0005\u000723P", "0");
                setVisibility(8);
                return;
            }
            PLog.logW(com.pushsdk.a.d, "\u0005\u000723P", "0");
            setVisibility(8);
            return;
        }
        PLog.logW(com.pushsdk.a.d, "\u0005\u000723P", "0");
        setVisibility(8);
    }

    public RankImageBannerView(Context context) {
        super(context);
        this.v = null;
        View inflate = LayoutInflater.from(context).inflate(R.layout.pdd_res_0x7f0c01c8, (ViewGroup) this, true);
        this.r = (ImageView) inflate.findViewById(R.id.pdd_res_0x7f090ce6);
        this.t = (TextView) inflate.findViewById(R.id.pdd_res_0x7f09031c);
        this.s = (ImageView) inflate.findViewById(R.id.pdd_res_0x7f0900be);
        this.u = (ConstraintLayout) inflate.findViewById(R.id.pdd_res_0x7f0912d8);
        setWillNotDraw(false);
    }
}
