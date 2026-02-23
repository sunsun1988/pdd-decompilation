package com.xunmeng.pinduoduo.share.d;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.text.SpannableString;
import android.text.TextUtils;
import android.text.style.AbsoluteSizeSpan;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.aimi.android.common.callback.ICommonCallBack;
import com.aimi.android.common.util.ToastUtil;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.share.aa;
import com.xunmeng.pinduoduo.share.utils.BigImageView;
import com.xunmeng.pinduoduo.share.utils.ac;
import com.xunmeng.pinduoduo.share.utils.u;
import org.json.JSONObject;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class b implements h {
    private static int g = 0;
    private static int h = 1;
    private static int i = 2;
    private Context j;
    private m k;
    private int l = 3;

    private boolean o(boolean[] zArr) {
        boolean z = true;
        for (boolean z2 : zArr) {
            z &= z2;
        }
        return z;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void b(boolean[] zArr, ImageView imageView, boolean[] zArr2, ICommonCallBack iCommonCallBack, Bitmap bitmap) {
        if (bitmap == null) {
            Logger.logE(com.pushsdk.a.d, "\u0005\u00074TT", "0");
            zArr[0] = false;
        } else {
            Logger.logI("AppShare.GoodsDetailTemplate", "[getBigImage] gen activity tag image successfullybitmap.isRecycled()=" + bitmap.isRecycled() + " bitmap.getByteCount=" + bitmap.getByteCount(), "0");
            int width = bitmap.getWidth();
            int height = bitmap.getHeight();
            imageView.setAdjustViewBounds(true);
            imageView.setMaxWidth((width / 3) * this.l);
            imageView.setMaxHeight((height / 3) * this.l);
            imageView.setImageBitmap(bitmap);
        }
        zArr2[2] = true;
        n(this.k, zArr2, zArr[0], iCommonCallBack);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void e(final aa aaVar, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, int i2, Bitmap bitmap) {
        if (h != i2) {
            if (i == i2) {
                u.a(12);
                this.l = 2;
                m(str, str2, str3, str4, str5, str6, str7, str8, new ICommonCallBack(aaVar) { // from class: com.xunmeng.pinduoduo.share.d.g

                    /* renamed from: a  reason: collision with root package name */
                    private final aa f20741a;

                    @Override // com.aimi.android.common.callback.ICommonCallBack
                    public void invoke(int i3, Object obj) {
                        b.f(this.f20741a, i3, (Bitmap) obj);
                    }

                    /* JADX INFO: Access modifiers changed from: package-private */
                    {
                        this.f20741a = aaVar;
                    }
                });
                return;
            }
            aaVar.a(bitmap);
            return;
        }
        ToastUtil.showCustomToast("网络连接失败，请重试");
        u.a(13);
        aaVar.a(null);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ void f(aa aaVar, int i2, Bitmap bitmap) {
        if (h == i2) {
            ToastUtil.showCustomToast("网络连接失败，请重试");
            u.a(13);
            aaVar.a(null);
        } else if (i == i2) {
            ToastUtil.showCustomToast("图片生成失败");
            u.a(14);
            aaVar.a(null);
        } else {
            aaVar.a(bitmap);
        }
    }

    private void m(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, final ICommonCallBack<Bitmap> iCommonCallBack) {
        String str9;
        String str10;
        boolean[] zArr;
        int i2;
        boolean[] zArr2;
        final String str11;
        int i3;
        final boolean[] zArr3 = {true};
        final boolean[] zArr4 = {false, false, false};
        m mVar = new m(this.j, (LinearLayout) LayoutInflater.from(this.j).inflate(R.layout.pdd_res_0x7f0c08ea, (ViewGroup) null));
        this.k = mVar;
        final ImageView imageView = (ImageView) mVar.findViewById(R.id.pdd_res_0x7f091522);
        ViewGroup.LayoutParams layoutParams = imageView.getLayoutParams();
        layoutParams.width *= this.l;
        layoutParams.height *= this.l;
        ViewGroup.LayoutParams layoutParams2 = this.k.findViewById(R.id.pdd_res_0x7f091532).getLayoutParams();
        layoutParams2.width *= this.l;
        layoutParams2.height *= this.l;
        if (TextUtils.isEmpty(str)) {
            str9 = "AppShare.GoodsDetailTemplate";
            str10 = com.pushsdk.a.d;
            zArr = zArr3;
            i2 = 0;
            Logger.logE(str10, "\u0005\u00074Sj", "0");
            ac.a.a().b(30600).d(str9, "drawImageHelper", "goodsImageUrl is empty").f("goods_name", str3).g();
            zArr2 = zArr4;
            zArr2[0] = true;
        } else {
            Logger.logI("AppShare.GoodsDetailTemplate", "[drawImageHelper] goodsImageUrl=" + str, "0");
            Context context = this.j;
            str9 = "AppShare.GoodsDetailTemplate";
            str10 = com.pushsdk.a.d;
            i2 = 0;
            zArr = zArr3;
            com.xunmeng.pinduoduo.share.utils.e.f(context, str, new aa(this, zArr3, imageView, zArr4, iCommonCallBack) { // from class: com.xunmeng.pinduoduo.share.d.d
                private final b b;
                private final boolean[] c;
                private final ImageView d;
                private final boolean[] e;
                private final ICommonCallBack f;

                @Override // com.xunmeng.pinduoduo.share.aa
                public void a(Object obj) {
                    this.b.d(this.c, this.d, this.e, this.f, (Bitmap) obj);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.b = this;
                    this.c = zArr3;
                    this.d = imageView;
                    this.e = zArr4;
                    this.f = iCommonCallBack;
                }
            });
            zArr2 = zArr4;
        }
        ViewGroup.LayoutParams layoutParams3 = this.k.findViewById(R.id.pdd_res_0x7f091518).getLayoutParams();
        layoutParams3.width *= this.l;
        layoutParams3.height *= this.l;
        TextView textView = (TextView) this.k.findViewById(R.id.pdd_res_0x7f091523);
        textView.setTextSize(i2, this.l * 17);
        RelativeLayout.LayoutParams layoutParams4 = (RelativeLayout.LayoutParams) textView.getLayoutParams();
        layoutParams4.width *= this.l;
        layoutParams4.leftMargin *= this.l;
        layoutParams4.topMargin *= this.l;
        if (str3 == null) {
            str11 = str10;
        } else {
            str11 = str3;
        }
        if (!TextUtils.isEmpty(str2)) {
            Logger.logI(str9, "[getBigImage] goodsTypeTagUrl=" + str2, "0");
            final boolean[] zArr5 = zArr;
            final boolean[] zArr6 = zArr2;
            com.xunmeng.pinduoduo.share.utils.e.f(this.j, str2, new aa(this, zArr5, str11, zArr6, iCommonCallBack) { // from class: com.xunmeng.pinduoduo.share.d.e
                private final b b;
                private final boolean[] c;
                private final String d;
                private final boolean[] e;
                private final ICommonCallBack f;

                @Override // com.xunmeng.pinduoduo.share.aa
                public void a(Object obj) {
                    this.b.c(this.c, this.d, this.e, this.f, (Bitmap) obj);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.b = this;
                    this.c = zArr5;
                    this.d = str11;
                    this.e = zArr6;
                    this.f = iCommonCallBack;
                }
            });
        } else {
            zArr2[1] = true;
            com.xunmeng.pinduoduo.aop_defensor.l.O((TextView) this.k.findViewById(R.id.pdd_res_0x7f091523), str11);
            ((TextView) this.k.findViewById(R.id.pdd_res_0x7f091523)).setLineSpacing(this.l * 4, 1.0f);
        }
        ((RelativeLayout.LayoutParams) this.k.findViewById(R.id.pdd_res_0x7f091530).getLayoutParams()).leftMargin *= this.l;
        TextView textView2 = (TextView) this.k.findViewById(R.id.pdd_res_0x7f091521);
        TextView textView3 = (TextView) this.k.findViewById(R.id.pdd_res_0x7f091531);
        if (TextUtils.isEmpty(str4)) {
            Logger.logI(str9, "[getBigImage] coupon=" + str4, "0");
            textView2.setVisibility(8);
            ((RelativeLayout.LayoutParams) textView3.getLayoutParams()).leftMargin = i2;
        } else {
            Logger.logI(str10, "\u0005\u00074Sz", "0");
            ((RelativeLayout.LayoutParams) textView2.getLayoutParams()).topMargin *= this.l;
            int i4 = this.l;
            textView2.setPadding(i4 * 4, i4 * 2, i4 * 2, i4 * 2);
            textView2.setTextSize(i2, this.l * 12);
            com.xunmeng.pinduoduo.aop_defensor.l.O(textView2, str4);
        }
        if (TextUtils.isEmpty(str5)) {
            Logger.logI(str10, "\u0005\u00074SA", "0");
            textView3.setVisibility(8);
            i3 = 0;
        } else {
            StringBuilder sb = new StringBuilder();
            sb.append("[getBigImage] serviceTagText=");
            i3 = 0;
            sb.append(str5);
            Logger.logI(str9, sb.toString(), "0");
            RelativeLayout.LayoutParams layoutParams5 = (RelativeLayout.LayoutParams) textView3.getLayoutParams();
            layoutParams5.topMargin *= this.l;
            layoutParams5.leftMargin *= this.l;
            int i5 = this.l;
            textView3.setPadding(i5 * 4, i5 * 2, i5 * 2, i5 * 2);
            textView3.setTextSize(0, this.l * 12);
            com.xunmeng.pinduoduo.aop_defensor.l.O(textView3, str5);
        }
        final ImageView imageView2 = (ImageView) this.k.findViewById(R.id.pdd_res_0x7f091515);
        if (TextUtils.isEmpty(str6)) {
            Logger.logI(str10, "\u0005\u00074SR", "0");
            com.xunmeng.pinduoduo.aop_defensor.l.T(this.k.findViewById(R.id.pdd_res_0x7f09152c), 8);
            ((RelativeLayout.LayoutParams) imageView2.getLayoutParams()).leftMargin = this.l * 15;
        } else {
            Logger.logI(str9, "[getBigImage] price=" + str6, "0");
            String str12 = "¥" + str6;
            SpannableString spannableString = new SpannableString(str12);
            spannableString.setSpan(new AbsoluteSizeSpan(this.l * 18), i3, 1, 17);
            spannableString.setSpan(new AbsoluteSizeSpan(this.l * 25), 1, com.xunmeng.pinduoduo.aop_defensor.l.m(str12), 18);
            TextView textView4 = (TextView) this.k.findViewById(R.id.pdd_res_0x7f09152c);
            RelativeLayout.LayoutParams layoutParams6 = (RelativeLayout.LayoutParams) textView4.getLayoutParams();
            layoutParams6.leftMargin *= this.l;
            layoutParams6.topMargin *= this.l;
            com.xunmeng.pinduoduo.aop_defensor.l.O(textView4, spannableString);
        }
        if (TextUtils.isEmpty(str7)) {
            Logger.logI(str10, "\u0005\u00074SS", "0");
            zArr2[2] = true;
            com.xunmeng.pinduoduo.aop_defensor.l.U(imageView2, 8);
        } else {
            Logger.logI(str9, "[getBigImage] activityTagUrl=" + str7, "0");
            final boolean[] zArr7 = zArr;
            final boolean[] zArr8 = zArr2;
            com.xunmeng.pinduoduo.share.utils.e.f(this.j, str7, new aa(this, zArr7, imageView2, zArr8, iCommonCallBack) { // from class: com.xunmeng.pinduoduo.share.d.f
                private final b b;
                private final boolean[] c;
                private final ImageView d;
                private final boolean[] e;
                private final ICommonCallBack f;

                @Override // com.xunmeng.pinduoduo.share.aa
                public void a(Object obj) {
                    this.b.b(this.c, this.d, this.e, this.f, (Bitmap) obj);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.b = this;
                    this.c = zArr7;
                    this.d = imageView2;
                    this.e = zArr8;
                    this.f = iCommonCallBack;
                }
            });
        }
        RelativeLayout.LayoutParams layoutParams7 = (RelativeLayout.LayoutParams) ((ImageView) this.k.findViewById(R.id.pdd_res_0x7f09152e)).getLayoutParams();
        layoutParams7.width *= this.l;
        layoutParams7.height *= this.l;
        layoutParams7.leftMargin *= this.l;
        layoutParams7.topMargin *= this.l;
        ImageView imageView3 = (ImageView) this.k.findViewById(R.id.pdd_res_0x7f09152d);
        RelativeLayout.LayoutParams layoutParams8 = (RelativeLayout.LayoutParams) imageView3.getLayoutParams();
        layoutParams8.width *= this.l;
        layoutParams8.height *= this.l;
        layoutParams8.leftMargin *= this.l;
        layoutParams8.topMargin *= this.l;
        StringBuilder sb2 = new StringBuilder();
        sb2.append("[getBigImage] qrText=");
        String str13 = str9;
        sb2.append(str8);
        Logger.logI(str13, sb2.toString(), "0");
        int i6 = this.l;
        Bitmap b = BigImageView.b(str8, i6 * 82, i6 * 82);
        if (b != null) {
            Logger.logI(str13, "[getBigImage] gen qr image successfullybitmap.isRecycled()=" + b.isRecycled() + " bitmap.getByteCount=" + b.getByteCount(), "0");
            imageView3.setImageBitmap(b);
        } else {
            Logger.logE(str13, "[getBigImage] gen qr image failed, qrText=" + str8 + "widthPix=" + (this.l * 82) + " heightPix=" + (this.l * 82), "0");
        }
        TextView textView5 = (TextView) this.k.findViewById(R.id.pdd_res_0x7f09152f);
        RelativeLayout.LayoutParams layoutParams9 = (RelativeLayout.LayoutParams) textView5.getLayoutParams();
        layoutParams9.height *= this.l;
        layoutParams9.leftMargin *= this.l;
        layoutParams9.topMargin *= this.l;
        textView5.setTextSize(i3, this.l * 13);
        n(this.k, zArr2, zArr[i3], iCommonCallBack);
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0061  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x007d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void n(com.xunmeng.pinduoduo.share.d.m r7, boolean[] r8, boolean r9, com.aimi.android.common.callback.ICommonCallBack<android.graphics.Bitmap> r10) {
        /*
            r6 = this;
            java.lang.String r0 = "AppShare.GoodsDetailTemplate"
            boolean r8 = r6.o(r8)
            if (r8 == 0) goto Lb1
            int r8 = r6.l
            int r1 = r8 * 375
            int r8 = r8 * 520
            r7.a(r1, r8)
            java.lang.String r2 = ""
            r3 = 0
            java.lang.String r4 = "0"
            if (r9 == 0) goto La7
            android.graphics.Bitmap$Config r9 = android.graphics.Bitmap.Config.ARGB_8888     // Catch: java.lang.Throwable -> L29
            android.graphics.Bitmap r8 = android.graphics.Bitmap.createBitmap(r1, r8, r9)     // Catch: java.lang.Throwable -> L29
            android.graphics.Canvas r9 = new android.graphics.Canvas     // Catch: java.lang.Throwable -> L27
            r9.<init>(r8)     // Catch: java.lang.Throwable -> L27
            r7.draw(r9)     // Catch: java.lang.Throwable -> L27
            goto L5f
        L27:
            r7 = move-exception
            goto L2b
        L29:
            r7 = move-exception
            r8 = r3
        L2b:
            r9 = 1
            java.lang.Object[] r9 = new java.lang.Object[r9]
            r1 = 0
            java.lang.String r5 = android.util.Log.getStackTraceString(r7)
            r9[r1] = r5
            java.lang.String r1 = "\u0005\u00074Tb\u0005\u0007%s"
            com.xunmeng.core.log.Logger.logE(r2, r1, r4, r9)
            com.xunmeng.pinduoduo.share.utils.ac$a r9 = com.xunmeng.pinduoduo.share.utils.ac.a.a()
            r1 = 30600(0x7788, float:4.288E-41)
            com.xunmeng.pinduoduo.share.utils.ac$a r9 = r9.b(r1)
            java.lang.String r1 = "tryDrawing"
            com.xunmeng.pinduoduo.share.utils.ac$a r9 = r9.c(r0, r1)
            int r1 = r6.l
            java.lang.String r2 = "times"
            com.xunmeng.pinduoduo.share.utils.ac$a r9 = r9.e(r2, r1)
            java.lang.String r7 = android.util.Log.getStackTraceString(r7)
            java.lang.String r1 = "stack"
            com.xunmeng.pinduoduo.share.utils.ac$a r7 = r9.f(r1, r7)
            r7.g()
        L5f:
            if (r8 != 0) goto L7d
            java.lang.StringBuilder r7 = new java.lang.StringBuilder
            r7.<init>()
            java.lang.String r8 = "[tryDrawing] gen image failed, times="
            r7.append(r8)
            int r8 = r6.l
            r7.append(r8)
            java.lang.String r7 = r7.toString()
            com.xunmeng.core.log.Logger.logE(r0, r7, r4)
            int r7 = com.xunmeng.pinduoduo.share.d.b.i
            r10.invoke(r7, r3)
            goto Lb1
        L7d:
            java.lang.StringBuilder r7 = new java.lang.StringBuilder
            r7.<init>()
            java.lang.String r9 = "[tryDrawing] gen image successfullybitmap.isRecycled()="
            r7.append(r9)
            boolean r9 = r8.isRecycled()
            r7.append(r9)
            java.lang.String r9 = " bitmap.getByteCount="
            r7.append(r9)
            int r9 = r8.getByteCount()
            r7.append(r9)
            java.lang.String r7 = r7.toString()
            com.xunmeng.core.log.Logger.logI(r0, r7, r4)
            int r7 = com.xunmeng.pinduoduo.share.d.b.g
            r10.invoke(r7, r8)
            goto Lb1
        La7:
            java.lang.String r7 = "\u0005\u00074Tv"
            com.xunmeng.core.log.Logger.logE(r2, r7, r4)
            int r7 = com.xunmeng.pinduoduo.share.d.b.h
            r10.invoke(r7, r3)
        Lb1:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xunmeng.pinduoduo.share.d.b.n(com.xunmeng.pinduoduo.share.d.m, boolean[], boolean, com.aimi.android.common.callback.ICommonCallBack):void");
    }

    @Override // com.xunmeng.pinduoduo.share.d.h
    public void a(com.xunmeng.pinduoduo.share.b.a aVar, JSONObject jSONObject, final aa<Bitmap> aaVar) {
        JSONObject optJSONObject = jSONObject.optJSONObject("image_params");
        if (optJSONObject == null) {
            aaVar.a(null);
            return;
        }
        final String optString = optJSONObject.optString("goods_image_url");
        final String optString2 = optJSONObject.optString("goods_type_tag_url");
        final String optString3 = optJSONObject.optString("goods_name");
        final String optString4 = optJSONObject.optString("coupon");
        final String optString5 = optJSONObject.optString("service_tag_text");
        final String optString6 = optJSONObject.optString("price");
        final String optString7 = optJSONObject.optString("activity_tag_url");
        final String str = aVar.l;
        m(optString, optString2, optString3, optString4, optString5, optString6, optString7, str, new ICommonCallBack(this, aaVar, optString, optString2, optString3, optString4, optString5, optString6, optString7, str) { // from class: com.xunmeng.pinduoduo.share.d.c

            /* renamed from: a  reason: collision with root package name */
            private final b f20740a;
            private final aa b;
            private final String c;
            private final String d;
            private final String e;
            private final String f;
            private final String g;
            private final String h;
            private final String i;
            private final String j;

            @Override // com.aimi.android.common.callback.ICommonCallBack
            public void invoke(int i2, Object obj) {
                this.f20740a.e(this.b, this.c, this.d, this.e, this.f, this.g, this.h, this.i, this.j, i2, (Bitmap) obj);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f20740a = this;
                this.b = aaVar;
                this.c = optString;
                this.d = optString2;
                this.e = optString3;
                this.f = optString4;
                this.g = optString5;
                this.h = optString6;
                this.i = optString7;
                this.j = str;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void c(boolean[] zArr, String str, boolean[] zArr2, ICommonCallBack iCommonCallBack, Bitmap bitmap) {
        if (bitmap == null) {
            Logger.logE(com.pushsdk.a.d, "\u0005\u00074TU", "0");
            zArr[0] = false;
        } else {
            Logger.logI("AppShare.GoodsDetailTemplate", "[getBigImage] gen goods type tag image successfullybitmap.isRecycled()=" + bitmap.isRecycled() + " bitmap.getByteCount=" + bitmap.getByteCount(), "0");
            StringBuilder sb = new StringBuilder();
            sb.append("xx");
            sb.append(str);
            SpannableString spannableString = new SpannableString(sb.toString());
            int width = (bitmap.getWidth() / 3) * this.l;
            int height = (bitmap.getHeight() / 3) * this.l;
            BitmapDrawable bitmapDrawable = new BitmapDrawable(bitmap);
            int i2 = this.l;
            bitmapDrawable.setBounds(i2 * 1, 0, (i2 * 1) + width, height);
            spannableString.setSpan(new a(bitmapDrawable), 0, 1, 17);
            Bitmap createBitmap = Bitmap.createBitmap(this.l * 2, 1, Bitmap.Config.ARGB_8888);
            createBitmap.eraseColor(-1);
            BitmapDrawable bitmapDrawable2 = new BitmapDrawable(createBitmap);
            bitmapDrawable2.setBounds(0, 0, this.l * 2, 1);
            spannableString.setSpan(new a(bitmapDrawable2), 1, 2, 17);
            com.xunmeng.pinduoduo.aop_defensor.l.O((TextView) this.k.findViewById(R.id.pdd_res_0x7f091523), spannableString);
            ((TextView) this.k.findViewById(R.id.pdd_res_0x7f091523)).setLineSpacing(this.l * 4, 1.0f);
        }
        zArr2[1] = true;
        n(this.k, zArr2, zArr[0], iCommonCallBack);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void d(boolean[] zArr, ImageView imageView, boolean[] zArr2, ICommonCallBack iCommonCallBack, Bitmap bitmap) {
        if (bitmap == null) {
            Logger.logE(com.pushsdk.a.d, "\u0005\u00074Ud", "0");
            zArr[0] = false;
        } else {
            Logger.logI("AppShare.GoodsDetailTemplate", "[drawImageHelper] gen goods image successful, bitmap.isRecycled()=" + bitmap.isRecycled() + " bitmap.getByteCount=" + bitmap.getByteCount(), "0");
            imageView.setImageBitmap(bitmap);
        }
        zArr2[0] = true;
        n(this.k, zArr2, zArr[0], iCommonCallBack);
    }

    public b(Context context) {
        this.j = context;
    }
}
