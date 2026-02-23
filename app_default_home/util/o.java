package com.xunmeng.pinduoduo.app_default_home.util;

import android.content.Context;
import android.text.TextUtils;
import android.view.ViewGroup;
import android.view.animation.AnimationUtils;
import android.widget.ImageView;
import android.widget.TextView;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.pinduoduo.app_base_ui.holder.LoadingFooterHolder;
import com.xunmeng.pinduoduo.app_default_home.dualcolumn.body.HomeBodyEntity;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.util.ImString;
import java.util.List;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class o {
    private static int e(List<HomeBodyEntity> list) {
        int i = -1;
        if (list != null && com.xunmeng.pinduoduo.aop_defensor.l.u(list) > 0) {
            int u = com.xunmeng.pinduoduo.aop_defensor.l.u(list);
            int i2 = 0;
            for (int i3 = 0; i3 < u; i3++) {
                HomeBodyEntity homeBodyEntity = (HomeBodyEntity) com.xunmeng.pinduoduo.aop_defensor.l.y(list, i3);
                if (homeBodyEntity != null && !homeBodyEntity.fullSpan) {
                    i2++;
                }
                if (homeBodyEntity != null && homeBodyEntity.fullSpan && i2 % 2 != 0) {
                    PLog.logI("SubGoodsAdapter", "sortHomeBodyList, swap, i = " + i3 + ", dbCardCount= " + i2, "0");
                    int i4 = i3 + 1;
                    while (true) {
                        if (i4 >= u) {
                            break;
                        } else if (com.xunmeng.pinduoduo.aop_defensor.l.y(list, i4) != null && !((HomeBodyEntity) com.xunmeng.pinduoduo.aop_defensor.l.y(list, i4)).fullSpan) {
                            PLog.logI("SubGoodsAdapter", "sortHomeBodyList, swap, i = " + i3 + ", j= " + i4, "0");
                            com.xunmeng.pinduoduo.aop_defensor.l.C(list, i3, list.remove(i4));
                            if (i >= 0) {
                                i = Math.min(i3, i);
                            } else {
                                i = i3;
                            }
                            i2++;
                        } else {
                            i4++;
                        }
                    }
                }
            }
        }
        return i;
    }

    public static void a(TextView textView) {
        if (textView == null) {
            return;
        }
        textView.getPaint().setFakeBoldText(true);
    }

    public static void c(Context context, LoadingFooterHolder loadingFooterHolder, String str) {
        int dip2px;
        PLog.logI(com.pushsdk.a.d, "\u0005\u000723I", "0");
        ImageView imageView = loadingFooterHolder.loadingImage;
        if (imageView != null) {
            imageView.getLayoutParams().width = ScreenUtil.dip2px(20.0f);
            imageView.getLayoutParams().height = ScreenUtil.dip2px(20.0f);
            imageView.requestLayout();
            com.xunmeng.pinduoduo.aop_defensor.l.U(imageView, 0);
            imageView.startAnimation(AnimationUtils.loadAnimation(context, R.anim.pdd_res_0x7f01002c));
        }
        TextView textView = loadingFooterHolder.loadingText;
        if (textView != null) {
            if (TextUtils.isEmpty(str)) {
                str = ImString.get(R.string.app_default_home_loading_more_hint);
            }
            com.xunmeng.pinduoduo.aop_defensor.l.O(textView, str);
            textView.setTextSize(1, 14.0f);
            textView.setVisibility(0);
        }
        ViewGroup.LayoutParams layoutParams = loadingFooterHolder.itemView.getLayoutParams();
        if (layoutParams != null && layoutParams.height != (dip2px = ScreenUtil.dip2px(31.0f))) {
            layoutParams.height = dip2px;
            loadingFooterHolder.itemView.setLayoutParams(layoutParams);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:24:0x0069, code lost:
        if (r7 < r3) goto L43;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x009c, code lost:
        r7 = r3;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static int b(java.util.List<com.xunmeng.pinduoduo.app_default_home.dualcolumn.body.HomeBodyEntity> r6, int r7) {
        /*
            boolean r0 = com.xunmeng.pinduoduo.app_default_home.util.c.j()
            if (r0 == 0) goto L7
            return r7
        L7:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r1 = "adjustAlignedList, notifyIdx = "
            r0.append(r1)
            r0.append(r7)
            java.lang.String r0 = r0.toString()
            java.lang.String r1 = "SubGoodsAdapter"
            java.lang.String r2 = "0"
            com.tencent.mars.xlog.PLog.logI(r1, r0, r2)
            int r0 = com.xunmeng.pinduoduo.aop_defensor.l.u(r6)
            if (r0 <= 0) goto L9d
            int r3 = e(r6)
            if (r3 < 0) goto L31
            if (r3 >= r0) goto L31
            int r7 = java.lang.Math.min(r7, r3)
        L31:
            r3 = 0
            r3 = r7
            r7 = 0
        L34:
            int r4 = r0 + (-1)
            if (r7 > r4) goto L9c
            java.lang.Object r5 = com.xunmeng.pinduoduo.aop_defensor.l.y(r6, r7)
            com.xunmeng.pinduoduo.app_default_home.dualcolumn.body.HomeBodyEntity r5 = (com.xunmeng.pinduoduo.app_default_home.dualcolumn.body.HomeBodyEntity) r5
            if (r7 != r4) goto L6c
            if (r5 == 0) goto L9c
            boolean r6 = r5.fullSpan
            if (r6 != 0) goto L9c
            boolean r6 = r5.hasCell()
            if (r6 == 0) goto L9c
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            r6.<init>()
            java.lang.String r0 = "adjustAlignedList, deal with lastHomeBodyEntity, start = "
            r6.append(r0)
            r6.append(r7)
            java.lang.String r6 = r6.toString()
            com.tencent.mars.xlog.PLog.logI(r1, r6, r2)
            com.xunmeng.pinduoduo.app_default_home.entity.HomeGoods r6 = r5.goods
            if (r6 == 0) goto L9c
            com.xunmeng.pinduoduo.app_default_home.entity.HomeGoods r6 = r5.goods
            r6.clearCell()
            if (r7 >= r3) goto L9c
            goto L9d
        L6c:
            if (r5 == 0) goto L89
            boolean r4 = r5.fullSpan
            if (r4 == 0) goto L89
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            r4.<init>()
            java.lang.String r5 = "adjustAlignedList, leftEntity is fullSpan, i = "
            r4.append(r5)
            r4.append(r7)
            java.lang.String r4 = r4.toString()
            com.tencent.mars.xlog.PLog.logI(r1, r4, r2)
            int r7 = r7 + 1
            goto L34
        L89:
            int r4 = r7 + 1
            java.lang.Object r4 = com.xunmeng.pinduoduo.aop_defensor.l.y(r6, r4)
            com.xunmeng.pinduoduo.app_default_home.dualcolumn.body.HomeBodyEntity r4 = (com.xunmeng.pinduoduo.app_default_home.dualcolumn.body.HomeBodyEntity) r4
            if (r5 == 0) goto L99
            if (r4 == 0) goto L99
            int r3 = d(r5, r4, r7, r3)
        L99:
            int r7 = r7 + 2
            goto L34
        L9c:
            r7 = r3
        L9d:
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            r6.<init>()
            java.lang.String r0 = "adjustAlignedList,  return changeIdx = "
            r6.append(r0)
            r6.append(r7)
            java.lang.String r6 = r6.toString()
            com.tencent.mars.xlog.PLog.logI(r1, r6, r2)
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xunmeng.pinduoduo.app_default_home.util.o.b(java.util.List, int):int");
    }

    private static int d(HomeBodyEntity homeBodyEntity, HomeBodyEntity homeBodyEntity2, int i, int i2) {
        boolean hasCell = homeBodyEntity.hasCell();
        if (homeBodyEntity2.hasCell() ^ hasCell) {
            if (hasCell) {
                if (homeBodyEntity.goods != null) {
                    homeBodyEntity.goods.clearCell();
                    if (i < i2) {
                        return i;
                    }
                }
            } else if (homeBodyEntity2.goods != null) {
                homeBodyEntity2.goods.clearCell();
                int i3 = i + 1;
                if (i3 < i2) {
                    return i3;
                }
            }
        }
        return i2;
    }
}
