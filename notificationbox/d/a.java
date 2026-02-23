package com.xunmeng.pinduoduo.notificationbox.d;

import android.content.Context;
import android.graphics.Color;
import android.support.constraint.ConstraintLayout;
import android.support.v7.widget.LinearLayoutManager;
import android.support.v7.widget.RecyclerView;
import android.text.TextPaint;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.makeramen.roundedimageview.RoundedImageView;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.glide.GlideUtils;
import com.xunmeng.pinduoduo.notificationbox.a.b;
import com.xunmeng.pinduoduo.notificationbox.entity.ArticleItem;
import com.xunmeng.pinduoduo.notificationbox.entity.MainArticle;
import com.xunmeng.pinduoduo.notificationbox.entity.NotificationItem;
import com.xunmeng.pinduoduo.notificationbox.entity.SubArticle;
import com.xunmeng.pinduoduo.notificationbox.utils.i;
import com.xunmeng.pinduoduo.util.ImString;
import java.util.Iterator;
import java.util.List;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class a extends b {
    private ConstraintLayout b;
    private TextView n;
    private ImageView o;
    private FrameLayout p;
    private float q;
    private float r;
    private Context s;

    private int v(MainArticle.BgArea bgArea, int i, boolean z) {
        if (i == 0) {
            return 0;
        }
        int width = bgArea.getWidth();
        int height = bgArea.getHeight();
        if (width <= 0 || height <= 0) {
            return 0;
        }
        if (z) {
            return (int) (((i * this.q) / width) + 0.5f);
        }
        return (int) (((i * this.r) / height) + 0.5f);
    }

    private void t(Context context, ConstraintLayout constraintLayout, MainArticle mainArticle) {
        if (mainArticle != null) {
            constraintLayout.removeAllViews();
            List<ArticleItem> items = mainArticle.getItems();
            if (items != null) {
                PLog.logI(com.pushsdk.a.d, "\u0005\u00074dp\u0005\u0007%d", "0", Integer.valueOf(l.u(items)));
                Iterator V = l.V(items);
                while (V.hasNext()) {
                    u(context, constraintLayout, mainArticle.getBgArea(), (ArticleItem) V.next());
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void u(Context context, ConstraintLayout constraintLayout, MainArticle.BgArea bgArea, ArticleItem articleItem) {
        RoundedImageView roundedImageView;
        boolean z;
        if (context != null && articleItem != null) {
            int v = v(bgArea, articleItem.getWidth(), true);
            ViewGroup.LayoutParams layoutParams = new ViewGroup.LayoutParams(-2, -2);
            layoutParams.width = v;
            layoutParams.height = v(bgArea, articleItem.getHeight(), false);
            if (articleItem.isText()) {
                TextView textView = new TextView(context);
                l.O(textView, articleItem.getContent());
                textView.setTextSize(articleItem.getTextSize());
                textView.setTextColor(w(articleItem.getTextColor()));
                textView.setIncludeFontPadding(false);
                textView.setGravity(articleItem.getGravity());
                TextPaint paint = textView.getPaint();
                if (articleItem.notInterrupt() != 1) {
                    textView.setEllipsize(TextUtils.TruncateAt.END);
                } else if (paint.measureText(articleItem.getContent()) > v) {
                    layoutParams.width = -2;
                }
                textView.setLines(1);
                roundedImageView = textView;
            } else {
                RoundedImageView roundedImageView2 = new RoundedImageView(context);
                roundedImageView2.setScaleType(ImageView.ScaleType.FIT_XY);
                roundedImageView2.setCornerRadius(ScreenUtil.dip2px(articleItem.getRadius()));
                GlideUtils.with(context).load(articleItem.getContent()).build().into(roundedImageView2);
                roundedImageView = roundedImageView2;
            }
            if (articleItem.getRightToParent() >= 0) {
                z = true;
            } else {
                z = false;
            }
            constraintLayout.addView(roundedImageView, layoutParams);
            ConstraintLayout.LayoutParams layoutParams2 = (ConstraintLayout.LayoutParams) roundedImageView.getLayoutParams();
            layoutParams2.topToTop = R.id.pdd_res_0x7f09047e;
            layoutParams2.topMargin = v(bgArea, articleItem.getPositionY(), false);
            if (z) {
                layoutParams2.rightToRight = R.id.pdd_res_0x7f09047e;
                layoutParams2.rightMargin = v(bgArea, articleItem.getRightToParent(), true);
                return;
            }
            layoutParams2.leftToLeft = R.id.pdd_res_0x7f09047e;
            layoutParams2.leftMargin = v(bgArea, articleItem.getPositionX(), true);
        }
    }

    @Override // com.xunmeng.pinduoduo.ui.widget.SimpleHolder
    /* renamed from: a */
    public void bindData(NotificationItem notificationItem) {
        int i;
        JsonElement jsonElement;
        JsonElement showControl = notificationItem.pushEntity.getShowControl();
        if ((showControl instanceof JsonObject) && (jsonElement = ((JsonObject) showControl).get("box_style")) != null && jsonElement.isJsonPrimitive()) {
            i = jsonElement.getAsInt();
        } else {
            i = -1;
        }
        this.p.setOnClickListener(new com.xunmeng.pinduoduo.notificationbox.i.b(notificationItem));
        this.p.setTag(R.id.pdd_res_0x7f09161e, notificationItem);
        List<SubArticle> subArticles = notificationItem.getSubArticles();
        boolean s = com.xunmeng.pinduoduo.apollo.a.l().s(ImString.getString((int) R.string.ab_notification_subarticles_main_dynamic_4630), true);
        if (notificationItem.hasMainArticle() && i == 4 && s) {
            this.b.setVisibility(0);
            this.n.setVisibility(8);
            l.U(this.o, 8);
            MainArticle.BgArea bgArea = notificationItem.getMainArticle().getBgArea();
            if (bgArea != null) {
                int width = bgArea.getWidth();
                int height = bgArea.getHeight();
                if (width > 0 && height > 0) {
                    this.r = (this.q * height) / width;
                }
            }
            this.b.getLayoutParams().height = (int) (this.r + 0.5f);
            t(this.s, this.b, notificationItem.getMainArticle());
        } else {
            PLog.logI(com.pushsdk.a.d, "\u0005\u00074d7\u0005\u0007%d\u0005\u0007%s", "0", Integer.valueOf(i), Boolean.valueOf(s));
            this.n.setVisibility(0);
            l.U(this.o, 0);
            this.b.setVisibility(8);
            l.O(this.n, new com.xunmeng.pinduoduo.chat.api.service.messagebox.b(notificationItem.pushEntity, 2).a());
            if (notificationItem.hasBoxImage) {
                if (subArticles != null) {
                    if (l.u(subArticles) < 6) {
                        this.o.getLayoutParams().height = (int) ((this.q * 160.0f) / 343.0f);
                    } else {
                        this.o.getLayoutParams().height = (int) ((this.q * 141.0f) / 351.0f);
                    }
                }
                GlideUtils.with(this.o.getContext()).load(notificationItem.pushEntity.getBox_image()).error(i.a(Integer.toString(notificationItem.pushEntity.getMsg_group()), notificationItem.pushEntity.getMsg_type())).build().into(this.o);
            }
        }
        RecyclerView recyclerView = (RecyclerView) findById(R.id.pdd_res_0x7f091489);
        com.xunmeng.pinduoduo.notificationbox.i.a aVar = new com.xunmeng.pinduoduo.notificationbox.i.a(notificationItem.pushEntity, subArticles, notificationItem);
        recyclerView.setLayoutManager(new LinearLayoutManager(recyclerView.getContext(), 1, false));
        recyclerView.setOverScrollMode(2);
        recyclerView.setNestedScrollingEnabled(false);
        recyclerView.setFocusableInTouchMode(false);
        recyclerView.setAdapter(aVar);
    }

    public a(View view) {
        super(view);
        this.r = -1.0f;
        this.s = view.getContext();
        this.b = (ConstraintLayout) view.findViewById(R.id.pdd_res_0x7f09047e);
        this.p = (FrameLayout) view.findViewById(R.id.pdd_res_0x7f090ec2);
        this.n = (TextView) view.findViewById(R.id.tv_title);
        this.o = (ImageView) view.findViewById(R.id.pdd_res_0x7f090034);
        this.q = ScreenUtil.getDisplayWidth(view.getContext()) - ScreenUtil.dip2px(24.0f);
    }

    private int w(String str) {
        if (!TextUtils.isEmpty(str)) {
            try {
                return Color.parseColor(str);
            } catch (IllegalArgumentException unused) {
                PLog.logE("parseColor", " color parse error, color string: " + str, "0");
                return -1;
            }
        }
        return -1;
    }
}
