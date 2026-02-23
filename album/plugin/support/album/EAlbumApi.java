package com.xunmeng.pinduoduo.album.plugin.support.album;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.media.ExifInterface;
import com.xunmeng.effect_core_api.foundation.d;
import java.io.IOException;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class EAlbumApi {
    public static ExifInterface createExifInterface(String str) throws IOException {
        return d.a().ALBUM_API().c(str);
    }

    public static Bitmap decodeFile(String str, BitmapFactory.Options options) {
        return d.a().ALBUM_API().b(str, options);
    }

    public static boolean isFileExists(String str) {
        return d.a().ALBUM_API().a(str);
    }
}
