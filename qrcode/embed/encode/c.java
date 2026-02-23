package com.xunmeng.pinduoduo.qrcode.embed.encode;

import com.xunmeng.pinduoduo.qrcode.embed.encode.oned.Code128Writer;
import com.xunmeng.pinduoduo.qrcode.embed.encode.oned.g;
import com.xunmeng.pinduoduo.qrcode.embed.encode.oned.i;
import com.xunmeng.pinduoduo.qrcode.embed.encode.oned.j;
import com.xunmeng.pinduoduo.qrcode.embed.encode.oned.l;
import com.xunmeng.pinduoduo.qrcode.embed.encode.oned.o;
import com.xunmeng.pinduoduo.qrcode.embed.encode.oned.s;
import java.util.Map;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public final class c implements e {

    /* compiled from: Pdd */
    /* renamed from: com.xunmeng.pinduoduo.qrcode.embed.encode.c$1  reason: invalid class name */
    /* loaded from: classes5.dex */
    static /* synthetic */ class AnonymousClass1 {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f19675a;

        static {
            int[] iArr = new int[EmbedBarcodeFormat.values().length];
            f19675a = iArr;
            try {
                iArr[EmbedBarcodeFormat.EAN_8.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f19675a[EmbedBarcodeFormat.UPC_E.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f19675a[EmbedBarcodeFormat.EAN_13.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f19675a[EmbedBarcodeFormat.UPC_A.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f19675a[EmbedBarcodeFormat.QR_CODE.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f19675a[EmbedBarcodeFormat.CODE_39.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f19675a[EmbedBarcodeFormat.CODE_93.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f19675a[EmbedBarcodeFormat.CODE_128.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f19675a[EmbedBarcodeFormat.ITF.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f19675a[EmbedBarcodeFormat.PDF_417.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                f19675a[EmbedBarcodeFormat.CODABAR.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                f19675a[EmbedBarcodeFormat.DATA_MATRIX.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                f19675a[EmbedBarcodeFormat.AZTEC.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
        }
    }

    @Override // com.xunmeng.pinduoduo.qrcode.embed.encode.e
    public com.xunmeng.pinduoduo.qrcode.embed.encode.common.b a(String str, EmbedBarcodeFormat embedBarcodeFormat, int i, int i2, Map<EmbedEncodeHintType, ?> map) throws WriterException {
        e jVar;
        switch (AnonymousClass1.f19675a[embedBarcodeFormat.ordinal()]) {
            case 1:
                jVar = new j();
                break;
            case 2:
                jVar = new s();
                break;
            case 3:
                jVar = new i();
                break;
            case 4:
                jVar = new o();
                break;
            case 5:
                jVar = new com.xunmeng.pinduoduo.qrcode.embed.encode.qrcode.a();
                break;
            case 6:
                jVar = new com.xunmeng.pinduoduo.qrcode.embed.encode.oned.e();
                break;
            case 7:
                jVar = new g();
                break;
            case 8:
                jVar = new Code128Writer();
                break;
            case 9:
                jVar = new l();
                break;
            case 10:
                jVar = new com.xunmeng.pinduoduo.qrcode.embed.encode.pdf417.a();
                break;
            case 11:
                jVar = new com.xunmeng.pinduoduo.qrcode.embed.encode.oned.b();
                break;
            case 12:
                jVar = new com.xunmeng.pinduoduo.qrcode.embed.encode.datamatrix.a();
                break;
            case 13:
                jVar = new com.xunmeng.pinduoduo.qrcode.embed.encode.a.a();
                break;
            default:
                throw new IllegalArgumentException("No encoder available for format " + embedBarcodeFormat);
        }
        return jVar.a(str, embedBarcodeFormat, i, i2, map);
    }
}
