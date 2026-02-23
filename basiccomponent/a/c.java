package com.xunmeng.pinduoduo.basiccomponent.a;

import com.google.protobuf.CodedOutputStream;
import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.InvalidProtocolBufferException;
import com.google.protobuf.MapFieldLite;
import com.google.protobuf.WireFormat;
import com.google.protobuf.f;
import com.google.protobuf.h;
import com.google.protobuf.q;
import com.google.protobuf.u;
import com.xunmeng.pinduoduo.aop_defensor.l;
import java.io.IOException;
import java.util.Map;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public final class c {

    /* compiled from: Pdd */
    /* loaded from: classes.dex */
    public static final class a extends GeneratedMessageLite<a, C0501a> implements com.xunmeng.pinduoduo.basiccomponent.a.d {
        public static final a H;
        private static volatile u<a> ae;
        private int W;
        private long Y;
        private int ad;
        private MapFieldLite<String, String> Z = MapFieldLite.emptyMapField();
        private MapFieldLite<String, Float> aa = MapFieldLite.emptyMapField();
        private MapFieldLite<String, String> ab = MapFieldLite.emptyMapField();
        private MapFieldLite<String, Long> ac = MapFieldLite.emptyMapField();
        private String X = com.pushsdk.a.d;

        /* compiled from: Pdd */
        /* renamed from: com.xunmeng.pinduoduo.basiccomponent.a.c$a$a  reason: collision with other inner class name */
        /* loaded from: classes.dex */
        public static final class C0501a extends GeneratedMessageLite.a<a, C0501a> implements com.xunmeng.pinduoduo.basiccomponent.a.d {
            private C0501a() {
                super(a.H);
            }

            public C0501a A(long j) {
                p();
                ((a) this.m).M(j);
                return this;
            }

            public C0501a B(String str, String str2) {
                str.getClass();
                str2.getClass();
                p();
                l.I(((a) this.m).N(), str, str2);
                return this;
            }

            public C0501a C(Map<String, String> map) {
                p();
                ((a) this.m).N().putAll(map);
                return this;
            }

            public C0501a D(String str, float f) {
                str.getClass();
                p();
                l.I(((a) this.m).O(), str, Float.valueOf(f));
                return this;
            }

            public C0501a E(Map<String, Float> map) {
                p();
                ((a) this.m).O().putAll(map);
                return this;
            }

            public C0501a F(String str, String str2) {
                str.getClass();
                str2.getClass();
                p();
                l.I(((a) this.m).Q(), str, str2);
                return this;
            }

            public C0501a H(Map<String, String> map) {
                p();
                ((a) this.m).Q().putAll(map);
                return this;
            }

            public C0501a I(String str, long j) {
                str.getClass();
                p();
                l.I(((a) this.m).R(), str, Long.valueOf(j));
                return this;
            }

            public C0501a J(Map<String, Long> map) {
                p();
                ((a) this.m).R().putAll(map);
                return this;
            }

            public C0501a K(int i) {
                p();
                ((a) this.m).S(i);
                return this;
            }

            public C0501a z(String str) {
                p();
                ((a) this.m).L(str);
                return this;
            }

            /* synthetic */ C0501a(AnonymousClass1 anonymousClass1) {
                this();
            }
        }

        /* compiled from: Pdd */
        /* loaded from: classes.dex */
        private static final class b {

            /* renamed from: a  reason: collision with root package name */
            static final q<String, String> f8816a = q.a(WireFormat.FieldType.STRING, com.pushsdk.a.d, WireFormat.FieldType.STRING, com.pushsdk.a.d);
        }

        /* compiled from: Pdd */
        /* renamed from: com.xunmeng.pinduoduo.basiccomponent.a.c$a$c  reason: collision with other inner class name */
        /* loaded from: classes.dex */
        private static final class C0502c {

            /* renamed from: a  reason: collision with root package name */
            static final q<String, Float> f8817a = q.a(WireFormat.FieldType.STRING, com.pushsdk.a.d, WireFormat.FieldType.FLOAT, Float.valueOf(0.0f));
        }

        /* compiled from: Pdd */
        /* loaded from: classes.dex */
        private static final class d {

            /* renamed from: a  reason: collision with root package name */
            static final q<String, Long> f8818a = q.a(WireFormat.FieldType.STRING, com.pushsdk.a.d, WireFormat.FieldType.SINT64, 0L);
        }

        /* compiled from: Pdd */
        /* loaded from: classes.dex */
        private static final class e {

            /* renamed from: a  reason: collision with root package name */
            static final q<String, String> f8819a = q.a(WireFormat.FieldType.STRING, com.pushsdk.a.d, WireFormat.FieldType.STRING, com.pushsdk.a.d);
        }

        static {
            a aVar = new a();
            H = aVar;
            aVar.m();
        }

        public static a T(byte[] bArr) throws InvalidProtocolBufferException {
            return (a) GeneratedMessageLite.C(H, bArr);
        }

        public static C0501a U() {
            return H.E();
        }

        public static u<a> V() {
            return H.h();
        }

        private MapFieldLite<String, String> ag() {
            if (!this.Z.isMutable()) {
                this.Z = this.Z.mutableCopy();
            }
            return this.Z;
        }

        private MapFieldLite<String, Float> ai() {
            if (!this.aa.isMutable()) {
                this.aa = this.aa.mutableCopy();
            }
            return this.aa;
        }

        private MapFieldLite<String, String> ak() {
            if (!this.ab.isMutable()) {
                this.ab = this.ab.mutableCopy();
            }
            return this.ab;
        }

        private MapFieldLite<String, Long> am() {
            if (!this.ac.isMutable()) {
                this.ac = this.ac.mutableCopy();
            }
            return this.ac;
        }

        @Override // com.google.protobuf.r
        public void I(CodedOutputStream codedOutputStream) throws IOException {
            if (!this.X.isEmpty()) {
                codedOutputStream.p(1, K());
            }
            long j = this.Y;
            if (j != 0) {
                codedOutputStream.k(2, j);
            }
            for (Map.Entry<String, String> entry : af().entrySet()) {
                e.f8819a.e(codedOutputStream, 3, entry.getKey(), entry.getValue());
            }
            for (Map.Entry<String, Float> entry2 : ah().entrySet()) {
                C0502c.f8817a.e(codedOutputStream, 4, entry2.getKey(), entry2.getValue());
            }
            for (Map.Entry<String, String> entry3 : aj().entrySet()) {
                b.f8816a.e(codedOutputStream, 5, entry3.getKey(), entry3.getValue());
            }
            for (Map.Entry<String, Long> entry4 : al().entrySet()) {
                d.f8818a.e(codedOutputStream, 6, entry4.getKey(), entry4.getValue());
            }
            int i = this.ad;
            if (i != 0) {
                codedOutputStream.h(7, i);
            }
        }

        @Override // com.google.protobuf.r
        public int J() {
            int i = this.g;
            if (i != -1) {
                return i;
            }
            int i2 = 0;
            if (!this.X.isEmpty()) {
                i2 = 0 + CodedOutputStream.R(1, K());
            }
            long j = this.Y;
            if (j != 0) {
                i2 += CodedOutputStream.N(2, j);
            }
            for (Map.Entry<String, String> entry : af().entrySet()) {
                i2 += e.f8819a.f(3, entry.getKey(), entry.getValue());
            }
            for (Map.Entry<String, Float> entry2 : ah().entrySet()) {
                i2 += C0502c.f8817a.f(4, entry2.getKey(), entry2.getValue());
            }
            for (Map.Entry<String, String> entry3 : aj().entrySet()) {
                i2 += b.f8816a.f(5, entry3.getKey(), entry3.getValue());
            }
            for (Map.Entry<String, Long> entry4 : al().entrySet()) {
                i2 += d.f8818a.f(6, entry4.getKey(), entry4.getValue());
            }
            int i3 = this.ad;
            if (i3 != 0) {
                i2 += CodedOutputStream.L(7, i3);
            }
            this.g = i2;
            return i2;
        }

        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        @Override // com.google.protobuf.GeneratedMessageLite
        protected final Object p(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
            boolean z;
            boolean z2;
            boolean z3;
            boolean z4 = false;
            switch (l.b(AnonymousClass1.f8815a, methodToInvoke.ordinal())) {
                case 1:
                    return new a();
                case 2:
                    return H;
                case 3:
                    this.Z.makeImmutable();
                    this.aa.makeImmutable();
                    this.ab.makeImmutable();
                    this.ac.makeImmutable();
                    return null;
                case 4:
                    return new C0501a(null);
                case 5:
                    GeneratedMessageLite.g gVar = (GeneratedMessageLite.g) obj;
                    a aVar = (a) obj2;
                    this.X = gVar.f(!this.X.isEmpty(), this.X, !aVar.X.isEmpty(), aVar.X);
                    long j = this.Y;
                    if (j != 0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    long j2 = aVar.Y;
                    if (j2 != 0) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    this.Y = gVar.e(z, j, z2, j2);
                    this.Z = gVar.o(this.Z, aVar.af());
                    this.aa = gVar.o(this.aa, aVar.ah());
                    this.ab = gVar.o(this.ab, aVar.aj());
                    this.ac = gVar.o(this.ac, aVar.al());
                    int i = this.ad;
                    if (i != 0) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    int i2 = aVar.ad;
                    if (i2 != 0) {
                        z4 = true;
                    }
                    this.ad = gVar.d(z3, i, z4, i2);
                    if (gVar == GeneratedMessageLite.f.f1645a) {
                        this.W |= aVar.W;
                    }
                    return this;
                case 6:
                    f fVar = (f) obj;
                    h hVar = (h) obj2;
                    while (!z4) {
                        try {
                            int i3 = fVar.i();
                            if (i3 != 0) {
                                if (i3 != 10) {
                                    if (i3 != 16) {
                                        if (i3 != 26) {
                                            if (i3 != 34) {
                                                if (i3 != 42) {
                                                    if (i3 != 50) {
                                                        if (i3 != 56) {
                                                            if (!fVar.k(i3)) {
                                                            }
                                                        } else {
                                                            this.ad = fVar.q();
                                                        }
                                                    } else {
                                                        if (!this.ac.isMutable()) {
                                                            this.ac = this.ac.mutableCopy();
                                                        }
                                                        d.f8818a.g(this.ac, fVar, hVar);
                                                    }
                                                } else {
                                                    if (!this.ab.isMutable()) {
                                                        this.ab = this.ab.mutableCopy();
                                                    }
                                                    b.f8816a.g(this.ab, fVar, hVar);
                                                }
                                            } else {
                                                if (!this.aa.isMutable()) {
                                                    this.aa = this.aa.mutableCopy();
                                                }
                                                C0502c.f8817a.g(this.aa, fVar, hVar);
                                            }
                                        } else {
                                            if (!this.Z.isMutable()) {
                                                this.Z = this.Z.mutableCopy();
                                            }
                                            e.f8819a.g(this.Z, fVar, hVar);
                                        }
                                    } else {
                                        this.Y = fVar.p();
                                    }
                                } else {
                                    this.X = fVar.v();
                                }
                            }
                            z4 = true;
                        } catch (InvalidProtocolBufferException e2) {
                            throw new RuntimeException(e2.setUnfinishedMessage(this));
                        } catch (IOException e3) {
                            throw new RuntimeException(new InvalidProtocolBufferException(e3.getMessage()).setUnfinishedMessage(this));
                        }
                    }
                    break;
                case 7:
                    break;
                case 8:
                    if (ae == null) {
                        synchronized (a.class) {
                            if (ae == null) {
                                ae = new GeneratedMessageLite.b(H);
                            }
                        }
                    }
                    return ae;
                default:
                    throw new UnsupportedOperationException();
            }
            return H;
        }

        private a() {
        }

        public void L(String str) {
            str.getClass();
            this.X = str;
        }

        public Map<String, String> N() {
            return ag();
        }

        public Map<String, Float> O() {
            return ai();
        }

        public String P(String str, String str2) {
            str.getClass();
            MapFieldLite<String, String> aj = aj();
            if (aj.containsKey(str)) {
                return (String) l.h(aj, str);
            }
            return str2;
        }

        public Map<String, String> Q() {
            return ak();
        }

        public Map<String, Long> R() {
            return am();
        }

        private MapFieldLite<String, String> af() {
            return this.Z;
        }

        private MapFieldLite<String, Float> ah() {
            return this.aa;
        }

        private MapFieldLite<String, String> aj() {
            return this.ab;
        }

        private MapFieldLite<String, Long> al() {
            return this.ac;
        }

        public String K() {
            return this.X;
        }

        public void M(long j) {
            this.Y = j;
        }

        public void S(int i) {
            this.ad = i;
        }
    }

    /* compiled from: Pdd */
    /* renamed from: com.xunmeng.pinduoduo.basiccomponent.a.c$1  reason: invalid class name */
    /* loaded from: classes.dex */
    static /* synthetic */ class AnonymousClass1 {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f8815a;

        static {
            int[] iArr = new int[GeneratedMessageLite.MethodToInvoke.values().length];
            f8815a = iArr;
            try {
                iArr[GeneratedMessageLite.MethodToInvoke.NEW_MUTABLE_INSTANCE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f8815a[GeneratedMessageLite.MethodToInvoke.IS_INITIALIZED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f8815a[GeneratedMessageLite.MethodToInvoke.MAKE_IMMUTABLE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f8815a[GeneratedMessageLite.MethodToInvoke.NEW_BUILDER.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f8815a[GeneratedMessageLite.MethodToInvoke.VISIT.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f8815a[GeneratedMessageLite.MethodToInvoke.MERGE_FROM_STREAM.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f8815a[GeneratedMessageLite.MethodToInvoke.GET_DEFAULT_INSTANCE.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f8815a[GeneratedMessageLite.MethodToInvoke.GET_PARSER.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
        }
    }
}
