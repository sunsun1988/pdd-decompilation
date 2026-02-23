package com.xunmeng.pinduoduo.apm.common.a;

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
/* loaded from: classes.dex */
public final class c {

    /* compiled from: Pdd */
    /* loaded from: classes.dex */
    public static final class a extends GeneratedMessageLite<a, C0360a> implements com.xunmeng.pinduoduo.apm.common.a.d {
        public static final a H;
        private static volatile u<a> aa;
        private int T;
        private long V;
        private MapFieldLite<String, String> W = MapFieldLite.emptyMapField();
        private MapFieldLite<String, Float> X = MapFieldLite.emptyMapField();
        private MapFieldLite<String, String> Y = MapFieldLite.emptyMapField();
        private MapFieldLite<String, Long> Z = MapFieldLite.emptyMapField();
        private String U = com.pushsdk.a.d;

        /* compiled from: Pdd */
        /* renamed from: com.xunmeng.pinduoduo.apm.common.a.c$a$a  reason: collision with other inner class name */
        /* loaded from: classes.dex */
        public static final class C0360a extends GeneratedMessageLite.a<a, C0360a> implements com.xunmeng.pinduoduo.apm.common.a.d {
            private C0360a() {
                super(a.H);
            }

            public C0360a A(long j) {
                p();
                ((a) this.m).M(j);
                return this;
            }

            public C0360a B(Map<String, String> map) {
                p();
                ((a) this.m).N().putAll(map);
                return this;
            }

            public C0360a C(Map<String, Float> map) {
                p();
                ((a) this.m).O().putAll(map);
                return this;
            }

            public C0360a D(Map<String, String> map) {
                p();
                ((a) this.m).P().putAll(map);
                return this;
            }

            public C0360a z(String str) {
                p();
                ((a) this.m).L(str);
                return this;
            }

            /* synthetic */ C0360a(AnonymousClass1 anonymousClass1) {
                this();
            }
        }

        /* compiled from: Pdd */
        /* loaded from: classes.dex */
        private static final class b {

            /* renamed from: a  reason: collision with root package name */
            static final q<String, String> f6535a = q.a(WireFormat.FieldType.STRING, com.pushsdk.a.d, WireFormat.FieldType.STRING, com.pushsdk.a.d);
        }

        /* compiled from: Pdd */
        /* renamed from: com.xunmeng.pinduoduo.apm.common.a.c$a$c  reason: collision with other inner class name */
        /* loaded from: classes.dex */
        private static final class C0361c {

            /* renamed from: a  reason: collision with root package name */
            static final q<String, Float> f6536a = q.a(WireFormat.FieldType.STRING, com.pushsdk.a.d, WireFormat.FieldType.FLOAT, Float.valueOf(0.0f));
        }

        /* compiled from: Pdd */
        /* loaded from: classes.dex */
        private static final class d {

            /* renamed from: a  reason: collision with root package name */
            static final q<String, Long> f6537a = q.a(WireFormat.FieldType.STRING, com.pushsdk.a.d, WireFormat.FieldType.SINT64, 0L);
        }

        /* compiled from: Pdd */
        /* loaded from: classes.dex */
        private static final class e {

            /* renamed from: a  reason: collision with root package name */
            static final q<String, String> f6538a = q.a(WireFormat.FieldType.STRING, com.pushsdk.a.d, WireFormat.FieldType.STRING, com.pushsdk.a.d);
        }

        static {
            a aVar = new a();
            H = aVar;
            aVar.m();
        }

        public static a Q(byte[] bArr) throws InvalidProtocolBufferException {
            return (a) GeneratedMessageLite.C(H, bArr);
        }

        public static C0360a R() {
            return H.E();
        }

        public static u<a> S() {
            return H.h();
        }

        private MapFieldLite<String, String> ac() {
            if (!this.W.isMutable()) {
                this.W = this.W.mutableCopy();
            }
            return this.W;
        }

        private MapFieldLite<String, Float> ae() {
            if (!this.X.isMutable()) {
                this.X = this.X.mutableCopy();
            }
            return this.X;
        }

        private MapFieldLite<String, String> ag() {
            if (!this.Y.isMutable()) {
                this.Y = this.Y.mutableCopy();
            }
            return this.Y;
        }

        @Override // com.google.protobuf.r
        public void I(CodedOutputStream codedOutputStream) throws IOException {
            if (!this.U.isEmpty()) {
                codedOutputStream.p(1, K());
            }
            long j = this.V;
            if (j != 0) {
                codedOutputStream.k(2, j);
            }
            for (Map.Entry<String, String> entry : ab().entrySet()) {
                e.f6538a.e(codedOutputStream, 3, entry.getKey(), entry.getValue());
            }
            for (Map.Entry<String, Float> entry2 : ad().entrySet()) {
                C0361c.f6536a.e(codedOutputStream, 4, entry2.getKey(), entry2.getValue());
            }
            for (Map.Entry<String, String> entry3 : af().entrySet()) {
                b.f6535a.e(codedOutputStream, 5, entry3.getKey(), entry3.getValue());
            }
            for (Map.Entry<String, Long> entry4 : ah().entrySet()) {
                d.f6537a.e(codedOutputStream, 6, entry4.getKey(), entry4.getValue());
            }
        }

        @Override // com.google.protobuf.r
        public int J() {
            int i = this.g;
            if (i != -1) {
                return i;
            }
            int i2 = 0;
            if (!this.U.isEmpty()) {
                i2 = 0 + CodedOutputStream.R(1, K());
            }
            long j = this.V;
            if (j != 0) {
                i2 += CodedOutputStream.N(2, j);
            }
            for (Map.Entry<String, String> entry : ab().entrySet()) {
                i2 += e.f6538a.f(3, entry.getKey(), entry.getValue());
            }
            for (Map.Entry<String, Float> entry2 : ad().entrySet()) {
                i2 += C0361c.f6536a.f(4, entry2.getKey(), entry2.getValue());
            }
            for (Map.Entry<String, String> entry3 : af().entrySet()) {
                i2 += b.f6535a.f(5, entry3.getKey(), entry3.getValue());
            }
            for (Map.Entry<String, Long> entry4 : ah().entrySet()) {
                i2 += d.f6537a.f(6, entry4.getKey(), entry4.getValue());
            }
            this.g = i2;
            return i2;
        }

        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        @Override // com.google.protobuf.GeneratedMessageLite
        protected final Object p(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
            boolean z;
            boolean z2;
            boolean z3 = false;
            switch (l.b(AnonymousClass1.f6534a, methodToInvoke.ordinal())) {
                case 1:
                    return new a();
                case 2:
                    return H;
                case 3:
                    this.W.makeImmutable();
                    this.X.makeImmutable();
                    this.Y.makeImmutable();
                    this.Z.makeImmutable();
                    return null;
                case 4:
                    return new C0360a(null);
                case 5:
                    GeneratedMessageLite.g gVar = (GeneratedMessageLite.g) obj;
                    a aVar = (a) obj2;
                    this.U = gVar.f(!this.U.isEmpty(), this.U, !aVar.U.isEmpty(), aVar.U);
                    long j = this.V;
                    if (j != 0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    long j2 = aVar.V;
                    if (j2 != 0) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    this.V = gVar.e(z, j, z2, j2);
                    this.W = gVar.o(this.W, aVar.ab());
                    this.X = gVar.o(this.X, aVar.ad());
                    this.Y = gVar.o(this.Y, aVar.af());
                    this.Z = gVar.o(this.Z, aVar.ah());
                    if (gVar == GeneratedMessageLite.f.f1645a) {
                        this.T |= aVar.T;
                    }
                    return this;
                case 6:
                    f fVar = (f) obj;
                    h hVar = (h) obj2;
                    while (!z3) {
                        try {
                            int i = fVar.i();
                            if (i != 0) {
                                if (i != 10) {
                                    if (i != 16) {
                                        if (i != 26) {
                                            if (i != 34) {
                                                if (i != 42) {
                                                    if (i != 50) {
                                                        if (!fVar.k(i)) {
                                                        }
                                                    } else {
                                                        if (!this.Z.isMutable()) {
                                                            this.Z = this.Z.mutableCopy();
                                                        }
                                                        d.f6537a.g(this.Z, fVar, hVar);
                                                    }
                                                } else {
                                                    if (!this.Y.isMutable()) {
                                                        this.Y = this.Y.mutableCopy();
                                                    }
                                                    b.f6535a.g(this.Y, fVar, hVar);
                                                }
                                            } else {
                                                if (!this.X.isMutable()) {
                                                    this.X = this.X.mutableCopy();
                                                }
                                                C0361c.f6536a.g(this.X, fVar, hVar);
                                            }
                                        } else {
                                            if (!this.W.isMutable()) {
                                                this.W = this.W.mutableCopy();
                                            }
                                            e.f6538a.g(this.W, fVar, hVar);
                                        }
                                    } else {
                                        this.V = fVar.p();
                                    }
                                } else {
                                    this.U = fVar.v();
                                }
                            }
                            z3 = true;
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
                    if (aa == null) {
                        synchronized (a.class) {
                            if (aa == null) {
                                aa = new GeneratedMessageLite.b(H);
                            }
                        }
                    }
                    return aa;
                default:
                    throw new UnsupportedOperationException();
            }
            return H;
        }

        private a() {
        }

        public void L(String str) {
            str.getClass();
            this.U = str;
        }

        public Map<String, String> N() {
            return ac();
        }

        public Map<String, Float> O() {
            return ae();
        }

        public Map<String, String> P() {
            return ag();
        }

        private MapFieldLite<String, String> ab() {
            return this.W;
        }

        private MapFieldLite<String, Float> ad() {
            return this.X;
        }

        private MapFieldLite<String, String> af() {
            return this.Y;
        }

        private MapFieldLite<String, Long> ah() {
            return this.Z;
        }

        public String K() {
            return this.U;
        }

        public void M(long j) {
            this.V = j;
        }
    }

    /* compiled from: Pdd */
    /* renamed from: com.xunmeng.pinduoduo.apm.common.a.c$1  reason: invalid class name */
    /* loaded from: classes.dex */
    static /* synthetic */ class AnonymousClass1 {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f6534a;

        static {
            int[] iArr = new int[GeneratedMessageLite.MethodToInvoke.values().length];
            f6534a = iArr;
            try {
                iArr[GeneratedMessageLite.MethodToInvoke.NEW_MUTABLE_INSTANCE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f6534a[GeneratedMessageLite.MethodToInvoke.IS_INITIALIZED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f6534a[GeneratedMessageLite.MethodToInvoke.MAKE_IMMUTABLE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f6534a[GeneratedMessageLite.MethodToInvoke.NEW_BUILDER.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f6534a[GeneratedMessageLite.MethodToInvoke.VISIT.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f6534a[GeneratedMessageLite.MethodToInvoke.MERGE_FROM_STREAM.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f6534a[GeneratedMessageLite.MethodToInvoke.GET_DEFAULT_INSTANCE.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f6534a[GeneratedMessageLite.MethodToInvoke.GET_PARSER.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
        }
    }
}
