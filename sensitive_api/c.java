package com.xunmeng.pinduoduo.sensitive_api;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.media.ExifInterface;
import android.media.MediaExtractor;
import android.media.MediaMetadataRetriever;
import android.media.MediaPlayer;
import android.net.Uri;
import android.os.Bundle;
import android.os.CancellationSignal;
import android.provider.MediaStore;
import android.text.TextUtils;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.pddplaycontrol.data.LivePlayUrlEntity;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class c {
    private static Class<com.xunmeng.pinduoduo.sensitive_api.b.b> z;

    /* compiled from: Pdd */
    /* loaded from: classes5.dex */
    public static class a {

        /* renamed from: a  reason: collision with root package name */
        public String f20562a;
        public long b;
        public String c;
        public long d;
        public long e;
        public int f;
        public int g;
        public float h;
        public float i;
        private int q;
        private String r;
        private Uri s;

        public String j() {
            return l.a(this.r);
        }

        public String k() {
            String parent;
            if (TextUtils.isEmpty(this.r) || (parent = new File(this.r).getParent()) == null) {
                return com.pushsdk.a.d;
            }
            return l.a(parent);
        }

        public String n(String str, boolean z) {
            String str2;
            if (TextUtils.isEmpty(this.f20562a)) {
                str2 = new File(this.r).getName();
            } else {
                str2 = this.f20562a;
            }
            return StorageApi.u(new File(this.r), new File(str, str2), z);
        }

        public boolean p(List<String> list, long j, int i, int i2) {
            int i3;
            long j2 = this.e;
            if ((j2 > 0 && j2 < j) || System.currentTimeMillis() - this.e > 60000 || (i3 = this.f) > i || i3 > i2 || TextUtils.isEmpty(this.r)) {
                return false;
            }
            String lowerCase = this.r.toLowerCase();
            for (String str : list) {
                if (lowerCase.contains(str)) {
                    return true;
                }
            }
            return false;
        }

        public a(String str, String str2, long j, String str3, long j2, int i, long j3, int i2, int i3, float f, float f2, Uri uri) {
            this.r = str;
            this.f20562a = str2;
            this.b = j;
            this.c = str3;
            this.d = j2;
            this.q = i;
            this.e = j3;
            this.f = i2;
            this.g = i3;
            this.h = f;
            this.i = f2;
            this.s = uri;
        }

        public Bitmap o(BitmapFactory.Options options) {
            String j = j();
            if (TextUtils.isEmpty(j)) {
                return null;
            }
            return c.o(j, options);
        }

        public Uri l() {
            return this.s;
        }

        public int m() {
            return this.q;
        }
    }

    /* compiled from: Pdd */
    /* loaded from: classes5.dex */
    public static class b {

        /* renamed from: a  reason: collision with root package name */
        public String f20563a;
        public long b;
        public String c;
        public long d;
        public String e;
        public String f;
        private int k;
        private String l;
        private Uri m;

        public String g() {
            return l.a(this.l);
        }

        public String j() {
            String parent;
            if (TextUtils.isEmpty(this.l) || (parent = new File(this.l).getParent()) == null) {
                return com.pushsdk.a.d;
            }
            return l.a(parent);
        }

        public b(int i, String str, String str2, long j, String str3, String str4, long j2, String str5, Uri uri) {
            this.k = i;
            this.l = str;
            this.c = str2;
            this.d = j;
            this.e = str3;
            this.f20563a = str4;
            this.b = j2;
            this.f = str5;
            this.m = uri;
        }

        public int h() {
            return this.k;
        }

        public Uri i() {
            return this.m;
        }
    }

    private static com.xunmeng.pinduoduo.sensitive_api.b.b A() {
        Class<com.xunmeng.pinduoduo.sensitive_api.b.b> cls = z;
        if (cls != null) {
            try {
                return cls.newInstance();
            } catch (Exception e) {
                Logger.e("SAPDDAlbum", "exception in create Album service", e);
            }
        }
        Logger.logI(com.pushsdk.a.d, "\u0005\u00074N2", "0");
        return null;
    }

    private static void B() {
        z = com.xunmeng.pinduoduo.sensitive_api_impl.c.a.class;
    }

    public static a c(Context context, Uri uri, String str) {
        com.xunmeng.pinduoduo.sensitive_api.b.b A = A();
        if (A != null) {
            return A.a(context, uri, str);
        }
        return null;
    }

    public static String d(Context context, String str) {
        com.xunmeng.pinduoduo.sensitive_api.b.b A = A();
        if (A != null) {
            return A.f(context, str);
        }
        return null;
    }

    public static String e(Context context, String str) {
        com.xunmeng.pinduoduo.sensitive_api.b.b A = A();
        if (A != null) {
            return A.g(context, str);
        }
        return null;
    }

    public static void f(Context context, String str, String str2) {
        com.xunmeng.pinduoduo.sensitive_api.b.b A = A();
        if (A != null) {
            A.h(context, str, str2);
        }
    }

    public static void g(Context context, String str, String str2) {
        com.xunmeng.pinduoduo.sensitive_api.b.b A = A();
        if (A != null) {
            A.i(context, str, str2);
        }
    }

    public static List<a> h(Context context, Uri uri, String[] strArr, String str, String[] strArr2, String str2, String str3) {
        com.xunmeng.pinduoduo.sensitive_api.b.b A = A();
        if (A != null) {
            return A.b(context, uri, strArr, str, strArr2, str2, str3);
        }
        return new ArrayList();
    }

    public static List<a> i(Context context, Uri uri, String[] strArr, Bundle bundle, CancellationSignal cancellationSignal, String str) {
        com.xunmeng.pinduoduo.sensitive_api.b.b A = A();
        if (A != null) {
            return A.c(context, uri, strArr, bundle, cancellationSignal, str);
        }
        return new ArrayList();
    }

    public static List<b> j(Context context, Uri uri, String[] strArr, String str, String[] strArr2, String str2, String str3) {
        com.xunmeng.pinduoduo.sensitive_api.b.b A = A();
        if (A != null) {
            return A.d(context, uri, strArr, str, strArr2, str2, str3);
        }
        return new ArrayList();
    }

    public static List<b> k(Context context, Uri uri, String[] strArr, Bundle bundle, CancellationSignal cancellationSignal, String str) {
        com.xunmeng.pinduoduo.sensitive_api.b.b A = A();
        if (A != null) {
            return A.e(context, uri, strArr, bundle, cancellationSignal, str);
        }
        return new ArrayList();
    }

    public static boolean l(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        File file = new File(l.b(str));
        if (!file.exists() || file.length() <= 0) {
            return false;
        }
        return true;
    }

    public static boolean m(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        return new File(l.b(str)).exists();
    }

    public static long n(String str) {
        if (TextUtils.isEmpty(str)) {
            return 0L;
        }
        return new File(l.b(str)).length();
    }

    public static Bitmap o(String str, BitmapFactory.Options options) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        return BitmapFactory.decodeFile(l.b(str), options);
    }

    public static BitmapFactory.Options p(String str, int i, int i2) {
        String b2 = l.b(str);
        if (TextUtils.isEmpty(b2)) {
            return null;
        }
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inJustDecodeBounds = true;
        BitmapFactory.decodeFile(b2, options);
        Logger.logD("SAPDDAlbum", "calcMaxOptions:" + options.outWidth + LivePlayUrlEntity.PLUS_SIGN + options.outHeight, "0");
        if (options.outWidth <= i && options.outHeight <= i2) {
            options.inJustDecodeBounds = false;
            options.inSampleSize = 1;
        } else {
            options.inJustDecodeBounds = false;
            options.inSampleSize = (int) Math.pow(2.0d, Math.ceil(Math.log(Math.max((options.outWidth * 1.0f) / i, (options.outHeight * 1.0f) / i2)) / Math.log(2.0d)));
        }
        Logger.logD("SAPDDAlbum", "calcMaxOptions:inSampleSize " + options.inSampleSize, "0");
        return options;
    }

    public static MediaMetadataRetriever q(MediaMetadataRetriever mediaMetadataRetriever, String str) {
        if (TextUtils.isEmpty(str)) {
            return mediaMetadataRetriever;
        }
        mediaMetadataRetriever.setDataSource(l.b(str));
        return mediaMetadataRetriever;
    }

    public static MediaPlayer r(MediaPlayer mediaPlayer, String str) throws IOException {
        if (TextUtils.isEmpty(str)) {
            return mediaPlayer;
        }
        mediaPlayer.setDataSource(l.b(str));
        return mediaPlayer;
    }

    public static MediaExtractor s(MediaExtractor mediaExtractor, String str) throws IOException {
        if (TextUtils.isEmpty(str)) {
            return mediaExtractor;
        }
        mediaExtractor.setDataSource(l.b(str));
        return mediaExtractor;
    }

    public static FileInputStream t(String str) throws FileNotFoundException {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        return new FileInputStream(l.b(str));
    }

    public static ExifInterface u(String str) throws IOException {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        return new ExifInterface(l.b(str));
    }

    public static String v(String str, String str2, boolean z2) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        String b2 = l.b(str);
        return StorageApi.u(new File(b2), new File(str2, new File(b2).getName()), z2);
    }

    public static String w(String str, File file, boolean z2) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        return StorageApi.u(new File(l.b(str)), file, z2);
    }

    public static String x(String str) {
        return l.a(str);
    }

    public static boolean y(String str) {
        return l.c(str);
    }

    public static Uri a(String str) {
        return MediaStore.Images.Media.EXTERNAL_CONTENT_URI;
    }

    public static Uri b(String str) {
        return MediaStore.Video.Media.EXTERNAL_CONTENT_URI;
    }

    static {
        B();
    }
}
