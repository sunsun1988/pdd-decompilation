package com.xunmeng.pinduoduo.qrcode;

import android.graphics.Bitmap;
import com.pushsdk.a;
import com.xunmeng.core.ab.AbTest;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pdd_av_foundation.pddvideocapturekitapi.base.monitor.Consts;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.aop_defensor.p;
import com.xunmeng.pinduoduo.pxing.reader.MultiFormatReader;
import com.xunmeng.pinduoduo.pxing.writer.MultiFormatWriter;
import com.xunmeng.pinduoduo.qrcode.a.a;
import com.xunmeng.pinduoduo.qrcode.api.QRCodeService;
import com.xunmeng.pinduoduo.qrcode.api.b;
import com.xunmeng.pinduoduo.qrcode.api.c;
import com.xunmeng.pinduoduo.qrcode.api.d;
import com.xunmeng.pinduoduo.qrcode.embed.encode.EmbedBarcodeFormat;
import com.xunmeng.pinduoduo.qrcode.embed.encode.EmbedEncodeHintType;
import com.xunmeng.pinduoduo.qrcode.embed.encode.WriterException;
import com.xunmeng.pinduoduo.qrcode.embed.encode.qrcode.decoder.ErrorCorrectionLevel;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class QRCodeServiceImpl implements QRCodeService {
    @Override // com.xunmeng.pinduoduo.qrcode.api.QRCodeService
    public Bitmap encodeCode128(c cVar) {
        return encode(4, cVar);
    }

    private d decode(List<Integer> list, b bVar) {
        Logger.logI(a.d, "\u0005\u00074CY\u0005\u0007%s", "0", list);
        if (bVar == null) {
            Logger.logE(a.d, "\u0005\u00074D7", "0");
            return null;
        }
        a.C0800a b = a.C0800a.a().b("operation", "decode").b("implementation", "pxing");
        if (list.contains(11)) {
            b.b("code_type", "qr_code");
        }
        Iterator V = l.V(com.xunmeng.pinduoduo.qrcode.api.a.a());
        while (V.hasNext()) {
            if (list.contains(Integer.valueOf(p.b((Integer) V.next())))) {
                b.b("code_type", "code_one_d");
                break;
            }
        }
        try {
            MultiFormatReader multiFormatReader = new MultiFormatReader();
            long currentTimeMillis = System.currentTimeMillis();
            d a2 = multiFormatReader.a(bVar.f19668a, com.xunmeng.pinduoduo.pxing.utils.a.b(list));
            long currentTimeMillis2 = System.currentTimeMillis() - currentTimeMillis;
            Logger.logI(com.pushsdk.a.d, "\u0005\u00074Dv\u0005\u0007%d\u0005\u0007%s", "0", Long.valueOf(currentTimeMillis2), a2.b);
            b.d("time_cost", (float) currentTimeMillis2).b("result", d.e(a2)).d("decode_result_format", a2.d());
            return a2;
        } catch (Throwable th) {
            try {
                Logger.e("QRCodeService.Impl", th);
                b.b("result", "failure");
                b.c(Consts.ERROR_MSG, l.r(th));
                return null;
            } finally {
                b.e();
            }
        }
    }

    private Bitmap encode(int i, c cVar) {
        Bitmap a2;
        Logger.logI(com.pushsdk.a.d, "\u0005\u00074BR\u0005\u0007%d", "0", Integer.valueOf(i));
        if (cVar == null) {
            Logger.logE(com.pushsdk.a.d, "\u0005\u00074BS", "0");
            return null;
        }
        a.C0800a b = a.C0800a.a().b("operation", "encode");
        if (i != 4) {
            if (i != 11) {
                Logger.logE(com.pushsdk.a.d, "\u0005\u00074Cq", "0");
                return null;
            }
            b.b("code_type", "qr_code");
        } else {
            b.b("code_type", "code_128");
        }
        try {
            String str = cVar.f19669a;
            int i2 = cVar.b;
            int i3 = cVar.c;
            int i4 = cVar.d;
            Logger.logI(com.pushsdk.a.d, "\u0005\u00074Cy\u0005\u0007%s\u0005\u0007%d\u0005\u0007%d\u0005\u0007%d", "0", str, Integer.valueOf(i2), Integer.valueOf(i3), Integer.valueOf(i4));
            b.c("encode_width_height", "width:" + i2 + " height:" + i3);
            HashMap hashMap = new HashMap();
            hashMap.put("MARGIN", 0);
            hashMap.put("ERROR_CORRECTION", Integer.valueOf(i4));
            hashMap.put("CHARACTER_SET", 29);
            MultiFormatWriter multiFormatWriter = new MultiFormatWriter();
            long currentTimeMillis = System.currentTimeMillis();
            if (AbTest.instance().isFlowControl("ab_qrcode_embed_encode_6220", true)) {
                a2 = embedEncode(str, i, i2, i3, i4);
                b.b("implementation", "pxing_embed");
            } else {
                a2 = multiFormatWriter.a(str, i, i2, i3, hashMap);
                b.b("implementation", "pxing");
            }
            long currentTimeMillis2 = System.currentTimeMillis() - currentTimeMillis;
            Logger.logI(com.pushsdk.a.d, "\u0005\u00074Cz\u0005\u0007%d", "0", Long.valueOf(currentTimeMillis2));
            b.d("time_cost", (float) currentTimeMillis2).b("result", "success");
            return a2;
        } catch (Throwable th) {
            try {
                Logger.e("QRCodeService.Impl", th);
                b.b("result", "failure").c("encode_failure_text", cVar.f19669a);
                b.e();
                return null;
            } finally {
                b.e();
            }
        }
    }

    @Override // com.xunmeng.pinduoduo.qrcode.api.QRCodeService
    public d decode1DImage(b bVar) {
        return decode(new ArrayList<Integer>() { // from class: com.xunmeng.pinduoduo.qrcode.QRCodeServiceImpl.3
            {
                addAll(com.xunmeng.pinduoduo.qrcode.api.a.a());
            }
        }, bVar);
    }

    @Override // com.xunmeng.pinduoduo.qrcode.api.QRCodeService
    public d decodeQRImage(b bVar) {
        return decode(new ArrayList<Integer>() { // from class: com.xunmeng.pinduoduo.qrcode.QRCodeServiceImpl.2
            {
                add(11);
            }
        }, bVar);
    }

    @Override // com.xunmeng.pinduoduo.qrcode.api.QRCodeService
    public Bitmap encodeQRImage(c cVar) {
        return encode(11, cVar);
    }

    @Override // com.xunmeng.pinduoduo.qrcode.api.QRCodeService
    public d scanImage(b bVar) {
        return decode(new ArrayList<Integer>() { // from class: com.xunmeng.pinduoduo.qrcode.QRCodeServiceImpl.1
            {
                add(11);
                addAll(com.xunmeng.pinduoduo.qrcode.api.a.a());
            }
        }, bVar);
    }

    private Bitmap embedEncode(String str, int i, int i2, int i3, int i4) throws WriterException {
        ErrorCorrectionLevel errorCorrectionLevel;
        int i5;
        EmbedBarcodeFormat embedBarcodeFormat = EmbedBarcodeFormat.values()[i];
        if (i4 == 4) {
            errorCorrectionLevel = ErrorCorrectionLevel.M;
        } else if (i4 == 6) {
            errorCorrectionLevel = ErrorCorrectionLevel.Q;
        } else if (i4 == 8) {
            errorCorrectionLevel = ErrorCorrectionLevel.H;
        } else {
            errorCorrectionLevel = ErrorCorrectionLevel.L;
        }
        HashMap hashMap = new HashMap();
        l.I(hashMap, EmbedEncodeHintType.MARGIN, 0);
        l.I(hashMap, EmbedEncodeHintType.ERROR_CORRECTION, errorCorrectionLevel);
        l.I(hashMap, EmbedEncodeHintType.CHARACTER_SET, "utf-8");
        com.xunmeng.pinduoduo.qrcode.embed.encode.common.b a2 = new com.xunmeng.pinduoduo.qrcode.embed.encode.c().a(str, embedBarcodeFormat, i2, i3, hashMap);
        int[] iArr = new int[i2 * i3];
        for (int i6 = 0; i6 < i3; i6++) {
            for (int i7 = 0; i7 < i2; i7++) {
                int i8 = (i6 * i2) + i7;
                if (a2.a(i7, i6)) {
                    i5 = -16777216;
                } else {
                    i5 = -1;
                }
                iArr[i8] = i5;
            }
        }
        Bitmap createBitmap = Bitmap.createBitmap(i2, i3, Bitmap.Config.ARGB_8888);
        createBitmap.setPixels(iArr, 0, i2, 0, 0, i2, i3);
        return createBitmap;
    }
}
