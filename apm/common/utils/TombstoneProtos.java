package com.xunmeng.pinduoduo.apm.common.utils;

import com.google.protobuf.ByteString;
import com.google.protobuf.CodedOutputStream;
import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.InvalidProtocolBufferException;
import com.google.protobuf.MapFieldLite;
import com.google.protobuf.WireFormat;
import com.google.protobuf.l;
import com.xunmeng.basiccomponent.titan.jni.DataStructure.TDnsSourceType;
import com.xunmeng.pdd_av_foundation.pddvideocapturekitapi.base.VideoShootType;
import com.xunmeng.pinduoduo.timeline.constant.Consts;
import java.io.IOException;
import java.io.InputStream;
import java.util.Collections;
import java.util.List;
import java.util.Map;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public final class TombstoneProtos {

    /* compiled from: Pdd */
    /* loaded from: classes.dex */
    public enum Architecture implements l.a {
        ARM32(0),
        ARM64(1),
        X86(2),
        X86_64(3),
        RISCV64(4),
        UNRECOGNIZED(-1);
        
        private static final l.b<Architecture> internalValueMap = new l.b<Architecture>() { // from class: com.xunmeng.pinduoduo.apm.common.utils.TombstoneProtos.Architecture.1
        };
        private final int value;

        public static Architecture forNumber(int i) {
            if (i != 0) {
                if (i != 1) {
                    if (i != 2) {
                        if (i != 3) {
                            if (i != 4) {
                                return null;
                            }
                            return RISCV64;
                        }
                        return X86_64;
                    }
                    return X86;
                }
                return ARM64;
            }
            return ARM32;
        }

        Architecture(int i) {
            this.value = i;
        }

        @Deprecated
        public static Architecture valueOf(int i) {
            return forNumber(i);
        }

        public static l.b<Architecture> internalGetValueMap() {
            return internalValueMap;
        }

        @Override // com.google.protobuf.l.a
        public final int getNumber() {
            return this.value;
        }
    }

    /* compiled from: Pdd */
    /* loaded from: classes.dex */
    public static final class Cause extends GeneratedMessageLite<Cause, a> implements p {
        public static final Cause H;
        private static volatile com.google.protobuf.u<Cause> Q;
        private Object O;
        private int N = 0;
        private String P = com.pushsdk.a.d;

        /* compiled from: Pdd */
        /* loaded from: classes.dex */
        public enum DetailsCase implements l.a {
            MEMORY_ERROR(2),
            DETAILS_NOT_SET(0);
            
            private final int value;

            public static DetailsCase forNumber(int i) {
                if (i != 0) {
                    if (i != 2) {
                        return null;
                    }
                    return MEMORY_ERROR;
                }
                return DETAILS_NOT_SET;
            }

            DetailsCase(int i) {
                this.value = i;
            }

            @Deprecated
            public static DetailsCase valueOf(int i) {
                return forNumber(i);
            }

            @Override // com.google.protobuf.l.a
            public int getNumber() {
                return this.value;
            }
        }

        /* compiled from: Pdd */
        /* loaded from: classes.dex */
        public static final class a extends GeneratedMessageLite.a<Cause, a> implements p {
            private a() {
                super(Cause.H);
            }

            /* synthetic */ a(AnonymousClass1 anonymousClass1) {
                this();
            }
        }

        static {
            Cause cause = new Cause();
            H = cause;
            cause.m();
        }

        public static com.google.protobuf.u<Cause> M() {
            return H.h();
        }

        @Override // com.google.protobuf.r
        public void I(CodedOutputStream codedOutputStream) throws IOException {
            if (!this.P.isEmpty()) {
                codedOutputStream.p(1, L());
            }
            if (this.N == 2) {
                codedOutputStream.r(2, (MemoryError) this.O);
            }
        }

        @Override // com.google.protobuf.r
        public int J() {
            int i = this.g;
            if (i != -1) {
                return i;
            }
            int i2 = 0;
            if (!this.P.isEmpty()) {
                i2 = 0 + CodedOutputStream.R(1, L());
            }
            if (this.N == 2) {
                i2 += CodedOutputStream.T(2, (MemoryError) this.O);
            }
            this.g = i2;
            return i2;
        }

        public DetailsCase K() {
            return DetailsCase.forNumber(this.N);
        }

        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        @Override // com.google.protobuf.GeneratedMessageLite
        protected final Object p(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
            int i;
            MemoryError.a aVar;
            boolean z = false;
            switch (AnonymousClass1.f6559a[methodToInvoke.ordinal()]) {
                case 1:
                    return new Cause();
                case 2:
                    return H;
                case 3:
                    return null;
                case 4:
                    return new a(null);
                case 5:
                    GeneratedMessageLite.g gVar = (GeneratedMessageLite.g) obj;
                    Cause cause = (Cause) obj2;
                    this.P = gVar.f(!this.P.isEmpty(), this.P, !cause.P.isEmpty(), cause.P);
                    int i2 = AnonymousClass1.c[cause.K().ordinal()];
                    if (i2 != 1) {
                        if (i2 == 2) {
                            if (this.N != 0) {
                                z = true;
                            }
                            gVar.i(z);
                        }
                    } else {
                        if (this.N == 2) {
                            z = true;
                        }
                        this.O = gVar.h(z, this.O, cause.O);
                    }
                    if (gVar == GeneratedMessageLite.f.f1645a && (i = cause.N) != 0) {
                        this.N = i;
                    }
                    return this;
                case 6:
                    com.google.protobuf.f fVar = (com.google.protobuf.f) obj;
                    com.google.protobuf.h hVar = (com.google.protobuf.h) obj2;
                    while (!z) {
                        try {
                            int i3 = fVar.i();
                            if (i3 != 0) {
                                if (i3 != 10) {
                                    if (i3 != 18) {
                                        if (!fVar.k(i3)) {
                                        }
                                    } else {
                                        if (this.N == 2) {
                                            aVar = ((MemoryError) this.O).E();
                                        } else {
                                            aVar = null;
                                        }
                                        com.google.protobuf.r x = fVar.x(MemoryError.L(), hVar);
                                        this.O = x;
                                        if (aVar != null) {
                                            aVar.u((MemoryError) x);
                                            this.O = aVar.x();
                                        }
                                        this.N = 2;
                                    }
                                } else {
                                    this.P = fVar.v();
                                }
                            }
                            z = true;
                        } catch (InvalidProtocolBufferException e) {
                            throw new RuntimeException(e.setUnfinishedMessage(this));
                        } catch (IOException e2) {
                            throw new RuntimeException(new InvalidProtocolBufferException(e2.getMessage()).setUnfinishedMessage(this));
                        }
                    }
                    break;
                case 7:
                    break;
                case 8:
                    if (Q == null) {
                        synchronized (Cause.class) {
                            if (Q == null) {
                                Q = new GeneratedMessageLite.b(H);
                            }
                        }
                    }
                    return Q;
                default:
                    throw new UnsupportedOperationException();
            }
            return H;
        }

        private Cause() {
        }

        public String L() {
            return this.P;
        }
    }

    /* compiled from: Pdd */
    /* loaded from: classes.dex */
    public static final class MemoryDump extends GeneratedMessageLite<MemoryDump, a> implements u {
        public static final MemoryDump H;
        private static volatile com.google.protobuf.u<MemoryDump> U;
        private Object P;
        private long S;
        private int O = 0;
        private String Q = com.pushsdk.a.d;
        private String R = com.pushsdk.a.d;
        private ByteString T = ByteString.EMPTY;

        /* compiled from: Pdd */
        /* loaded from: classes.dex */
        public enum MetadataCase implements l.a {
            ARM_MTE_METADATA(6),
            METADATA_NOT_SET(0);
            
            private final int value;

            public static MetadataCase forNumber(int i) {
                if (i != 0) {
                    if (i != 6) {
                        return null;
                    }
                    return ARM_MTE_METADATA;
                }
                return METADATA_NOT_SET;
            }

            MetadataCase(int i) {
                this.value = i;
            }

            @Deprecated
            public static MetadataCase valueOf(int i) {
                return forNumber(i);
            }

            @Override // com.google.protobuf.l.a
            public int getNumber() {
                return this.value;
            }
        }

        /* compiled from: Pdd */
        /* loaded from: classes.dex */
        public static final class a extends GeneratedMessageLite.a<MemoryDump, a> implements u {
            private a() {
                super(MemoryDump.H);
            }

            /* synthetic */ a(AnonymousClass1 anonymousClass1) {
                this();
            }
        }

        static {
            MemoryDump memoryDump = new MemoryDump();
            H = memoryDump;
            memoryDump.m();
        }

        public static com.google.protobuf.u<MemoryDump> N() {
            return H.h();
        }

        @Override // com.google.protobuf.r
        public void I(CodedOutputStream codedOutputStream) throws IOException {
            if (!this.Q.isEmpty()) {
                codedOutputStream.p(1, L());
            }
            if (!this.R.isEmpty()) {
                codedOutputStream.p(2, M());
            }
            long j = this.S;
            if (j != 0) {
                codedOutputStream.l(3, j);
            }
            if (!this.T.isEmpty()) {
                codedOutputStream.q(4, this.T);
            }
            if (this.O == 6) {
                codedOutputStream.r(6, (a) this.P);
            }
        }

        @Override // com.google.protobuf.r
        public int J() {
            int i = this.g;
            if (i != -1) {
                return i;
            }
            int i2 = 0;
            if (!this.Q.isEmpty()) {
                i2 = 0 + CodedOutputStream.R(1, L());
            }
            if (!this.R.isEmpty()) {
                i2 += CodedOutputStream.R(2, M());
            }
            long j = this.S;
            if (j != 0) {
                i2 += CodedOutputStream.O(3, j);
            }
            if (!this.T.isEmpty()) {
                i2 += CodedOutputStream.S(4, this.T);
            }
            if (this.O == 6) {
                i2 += CodedOutputStream.T(6, (a) this.P);
            }
            this.g = i2;
            return i2;
        }

        public MetadataCase K() {
            return MetadataCase.forNumber(this.O);
        }

        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        @Override // com.google.protobuf.GeneratedMessageLite
        protected final Object p(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
            boolean z;
            boolean z2;
            boolean z3;
            boolean z4;
            int i;
            a.C0362a c0362a;
            boolean z5 = false;
            switch (AnonymousClass1.f6559a[methodToInvoke.ordinal()]) {
                case 1:
                    return new MemoryDump();
                case 2:
                    return H;
                case 3:
                    return null;
                case 4:
                    return new a(null);
                case 5:
                    GeneratedMessageLite.g gVar = (GeneratedMessageLite.g) obj;
                    MemoryDump memoryDump = (MemoryDump) obj2;
                    this.Q = gVar.f(!this.Q.isEmpty(), this.Q, !memoryDump.Q.isEmpty(), memoryDump.Q);
                    this.R = gVar.f(!this.R.isEmpty(), this.R, !memoryDump.R.isEmpty(), memoryDump.R);
                    long j = this.S;
                    if (j != 0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    long j2 = memoryDump.S;
                    if (j2 != 0) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    this.S = gVar.e(z, j, z2, j2);
                    if (this.T != ByteString.EMPTY) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    ByteString byteString = this.T;
                    if (memoryDump.T != ByteString.EMPTY) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    this.T = gVar.g(z3, byteString, z4, memoryDump.T);
                    int i2 = AnonymousClass1.d[memoryDump.K().ordinal()];
                    if (i2 != 1) {
                        if (i2 == 2) {
                            if (this.O != 0) {
                                z5 = true;
                            }
                            gVar.i(z5);
                        }
                    } else {
                        if (this.O == 6) {
                            z5 = true;
                        }
                        this.P = gVar.h(z5, this.P, memoryDump.P);
                    }
                    if (gVar == GeneratedMessageLite.f.f1645a && (i = memoryDump.O) != 0) {
                        this.O = i;
                    }
                    return this;
                case 6:
                    com.google.protobuf.f fVar = (com.google.protobuf.f) obj;
                    com.google.protobuf.h hVar = (com.google.protobuf.h) obj2;
                    while (!z5) {
                        try {
                            int i3 = fVar.i();
                            if (i3 != 0) {
                                if (i3 != 10) {
                                    if (i3 != 18) {
                                        if (i3 != 24) {
                                            if (i3 != 34) {
                                                if (i3 != 50) {
                                                    if (!fVar.k(i3)) {
                                                    }
                                                } else {
                                                    if (this.O == 6) {
                                                        c0362a = ((a) this.P).E();
                                                    } else {
                                                        c0362a = null;
                                                    }
                                                    com.google.protobuf.r x = fVar.x(a.K(), hVar);
                                                    this.P = x;
                                                    if (c0362a != null) {
                                                        c0362a.u((a) x);
                                                        this.P = c0362a.x();
                                                    }
                                                    this.O = 6;
                                                }
                                            } else {
                                                this.T = fVar.y();
                                            }
                                        } else {
                                            this.S = fVar.o();
                                        }
                                    } else {
                                        this.R = fVar.v();
                                    }
                                } else {
                                    this.Q = fVar.v();
                                }
                            }
                            z5 = true;
                        } catch (InvalidProtocolBufferException e) {
                            throw new RuntimeException(e.setUnfinishedMessage(this));
                        } catch (IOException e2) {
                            throw new RuntimeException(new InvalidProtocolBufferException(e2.getMessage()).setUnfinishedMessage(this));
                        }
                    }
                    break;
                case 7:
                    break;
                case 8:
                    if (U == null) {
                        synchronized (MemoryDump.class) {
                            if (U == null) {
                                U = new GeneratedMessageLite.b(H);
                            }
                        }
                    }
                    return U;
                default:
                    throw new UnsupportedOperationException();
            }
            return H;
        }

        private MemoryDump() {
        }

        public String L() {
            return this.Q;
        }

        public String M() {
            return this.R;
        }
    }

    /* compiled from: Pdd */
    /* loaded from: classes.dex */
    public static final class MemoryError extends GeneratedMessageLite<MemoryError, a> implements v {
        public static final MemoryError H;
        private static volatile com.google.protobuf.u<MemoryError> Q;
        private int M = 0;
        private Object N;
        private int O;
        private int P;

        /* compiled from: Pdd */
        /* loaded from: classes.dex */
        public enum LocationCase implements l.a {
            HEAP(3),
            LOCATION_NOT_SET(0);
            
            private final int value;

            public static LocationCase forNumber(int i) {
                if (i != 0) {
                    if (i != 3) {
                        return null;
                    }
                    return HEAP;
                }
                return LOCATION_NOT_SET;
            }

            LocationCase(int i) {
                this.value = i;
            }

            @Deprecated
            public static LocationCase valueOf(int i) {
                return forNumber(i);
            }

            @Override // com.google.protobuf.l.a
            public int getNumber() {
                return this.value;
            }
        }

        /* compiled from: Pdd */
        /* loaded from: classes.dex */
        public enum Tool implements l.a {
            GWP_ASAN(0),
            SCUDO(1),
            UNRECOGNIZED(-1);
            
            private static final l.b<Tool> internalValueMap = new l.b<Tool>() { // from class: com.xunmeng.pinduoduo.apm.common.utils.TombstoneProtos.MemoryError.Tool.1
            };
            private final int value;

            public static Tool forNumber(int i) {
                if (i != 0) {
                    if (i != 1) {
                        return null;
                    }
                    return SCUDO;
                }
                return GWP_ASAN;
            }

            Tool(int i) {
                this.value = i;
            }

            @Deprecated
            public static Tool valueOf(int i) {
                return forNumber(i);
            }

            public static l.b<Tool> internalGetValueMap() {
                return internalValueMap;
            }

            @Override // com.google.protobuf.l.a
            public final int getNumber() {
                return this.value;
            }
        }

        /* compiled from: Pdd */
        /* loaded from: classes.dex */
        public enum Type implements l.a {
            UNKNOWN(0),
            USE_AFTER_FREE(1),
            DOUBLE_FREE(2),
            INVALID_FREE(3),
            BUFFER_OVERFLOW(4),
            BUFFER_UNDERFLOW(5),
            UNRECOGNIZED(-1);
            
            private static final l.b<Type> internalValueMap = new l.b<Type>() { // from class: com.xunmeng.pinduoduo.apm.common.utils.TombstoneProtos.MemoryError.Type.1
            };
            private final int value;

            public static Type forNumber(int i) {
                if (i != 0) {
                    if (i != 1) {
                        if (i != 2) {
                            if (i != 3) {
                                if (i != 4) {
                                    if (i != 5) {
                                        return null;
                                    }
                                    return BUFFER_UNDERFLOW;
                                }
                                return BUFFER_OVERFLOW;
                            }
                            return INVALID_FREE;
                        }
                        return DOUBLE_FREE;
                    }
                    return USE_AFTER_FREE;
                }
                return UNKNOWN;
            }

            Type(int i) {
                this.value = i;
            }

            @Deprecated
            public static Type valueOf(int i) {
                return forNumber(i);
            }

            public static l.b<Type> internalGetValueMap() {
                return internalValueMap;
            }

            @Override // com.google.protobuf.l.a
            public final int getNumber() {
                return this.value;
            }
        }

        /* compiled from: Pdd */
        /* loaded from: classes.dex */
        public static final class a extends GeneratedMessageLite.a<MemoryError, a> implements v {
            private a() {
                super(MemoryError.H);
            }

            /* synthetic */ a(AnonymousClass1 anonymousClass1) {
                this();
            }
        }

        static {
            MemoryError memoryError = new MemoryError();
            H = memoryError;
            memoryError.m();
        }

        public static com.google.protobuf.u<MemoryError> L() {
            return H.h();
        }

        @Override // com.google.protobuf.r
        public void I(CodedOutputStream codedOutputStream) throws IOException {
            if (this.O != Tool.GWP_ASAN.getNumber()) {
                codedOutputStream.o(1, this.O);
            }
            if (this.P != Type.UNKNOWN.getNumber()) {
                codedOutputStream.o(2, this.P);
            }
            if (this.M == 3) {
                codedOutputStream.r(3, (d) this.N);
            }
        }

        @Override // com.google.protobuf.r
        public int J() {
            int i = this.g;
            if (i != -1) {
                return i;
            }
            int i2 = 0;
            if (this.O != Tool.GWP_ASAN.getNumber()) {
                i2 = 0 + CodedOutputStream.Q(1, this.O);
            }
            if (this.P != Type.UNKNOWN.getNumber()) {
                i2 += CodedOutputStream.Q(2, this.P);
            }
            if (this.M == 3) {
                i2 += CodedOutputStream.T(3, (d) this.N);
            }
            this.g = i2;
            return i2;
        }

        public LocationCase K() {
            return LocationCase.forNumber(this.M);
        }

        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        @Override // com.google.protobuf.GeneratedMessageLite
        protected final Object p(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
            boolean z;
            boolean z2;
            boolean z3;
            boolean z4;
            int i;
            d.a aVar;
            boolean z5 = false;
            switch (AnonymousClass1.f6559a[methodToInvoke.ordinal()]) {
                case 1:
                    return new MemoryError();
                case 2:
                    return H;
                case 3:
                    return null;
                case 4:
                    return new a(null);
                case 5:
                    GeneratedMessageLite.g gVar = (GeneratedMessageLite.g) obj;
                    MemoryError memoryError = (MemoryError) obj2;
                    int i2 = this.O;
                    if (i2 != 0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    int i3 = memoryError.O;
                    if (i3 != 0) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    this.O = gVar.d(z, i2, z2, i3);
                    int i4 = this.P;
                    if (i4 != 0) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    int i5 = memoryError.P;
                    if (i5 != 0) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    this.P = gVar.d(z3, i4, z4, i5);
                    int i6 = AnonymousClass1.b[memoryError.K().ordinal()];
                    if (i6 != 1) {
                        if (i6 == 2) {
                            if (this.M != 0) {
                                z5 = true;
                            }
                            gVar.i(z5);
                        }
                    } else {
                        if (this.M == 3) {
                            z5 = true;
                        }
                        this.N = gVar.h(z5, this.N, memoryError.N);
                    }
                    if (gVar == GeneratedMessageLite.f.f1645a && (i = memoryError.M) != 0) {
                        this.M = i;
                    }
                    return this;
                case 6:
                    com.google.protobuf.f fVar = (com.google.protobuf.f) obj;
                    com.google.protobuf.h hVar = (com.google.protobuf.h) obj2;
                    while (!z5) {
                        try {
                            int i7 = fVar.i();
                            if (i7 != 0) {
                                if (i7 != 8) {
                                    if (i7 != 16) {
                                        if (i7 != 26) {
                                            if (!fVar.k(i7)) {
                                            }
                                        } else {
                                            if (this.M == 3) {
                                                aVar = ((d) this.N).E();
                                            } else {
                                                aVar = null;
                                            }
                                            com.google.protobuf.r x = fVar.x(d.K(), hVar);
                                            this.N = x;
                                            if (aVar != null) {
                                                aVar.u((d) x);
                                                this.N = aVar.x();
                                            }
                                            this.M = 3;
                                        }
                                    } else {
                                        this.P = fVar.A();
                                    }
                                } else {
                                    this.O = fVar.A();
                                }
                            }
                            z5 = true;
                        } catch (InvalidProtocolBufferException e) {
                            throw new RuntimeException(e.setUnfinishedMessage(this));
                        } catch (IOException e2) {
                            throw new RuntimeException(new InvalidProtocolBufferException(e2.getMessage()).setUnfinishedMessage(this));
                        }
                    }
                    break;
                case 7:
                    break;
                case 8:
                    if (Q == null) {
                        synchronized (MemoryError.class) {
                            if (Q == null) {
                                Q = new GeneratedMessageLite.b(H);
                            }
                        }
                    }
                    return Q;
                default:
                    throw new UnsupportedOperationException();
            }
            return H;
        }

        private MemoryError() {
        }
    }

    /* compiled from: Pdd */
    /* loaded from: classes.dex */
    public static final class a extends GeneratedMessageLite<a, C0362a> implements n {
        public static final a H;
        private static volatile com.google.protobuf.u<a> M;
        private ByteString L = ByteString.EMPTY;

        /* compiled from: Pdd */
        /* renamed from: com.xunmeng.pinduoduo.apm.common.utils.TombstoneProtos$a$a  reason: collision with other inner class name */
        /* loaded from: classes.dex */
        public static final class C0362a extends GeneratedMessageLite.a<a, C0362a> implements n {
            private C0362a() {
                super(a.H);
            }

            /* synthetic */ C0362a(AnonymousClass1 anonymousClass1) {
                this();
            }
        }

        static {
            a aVar = new a();
            H = aVar;
            aVar.m();
        }

        public static com.google.protobuf.u<a> K() {
            return H.h();
        }

        @Override // com.google.protobuf.r
        public void I(CodedOutputStream codedOutputStream) throws IOException {
            if (!this.L.isEmpty()) {
                codedOutputStream.q(1, this.L);
            }
        }

        @Override // com.google.protobuf.r
        public int J() {
            int i = this.g;
            if (i != -1) {
                return i;
            }
            int i2 = 0;
            if (!this.L.isEmpty()) {
                i2 = 0 + CodedOutputStream.S(1, this.L);
            }
            this.g = i2;
            return i2;
        }

        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        @Override // com.google.protobuf.GeneratedMessageLite
        protected final Object p(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
            boolean z;
            boolean z2 = false;
            switch (AnonymousClass1.f6559a[methodToInvoke.ordinal()]) {
                case 1:
                    return new a();
                case 2:
                    return H;
                case 3:
                    return null;
                case 4:
                    return new C0362a(null);
                case 5:
                    GeneratedMessageLite.g gVar = (GeneratedMessageLite.g) obj;
                    a aVar = (a) obj2;
                    if (this.L != ByteString.EMPTY) {
                        z = true;
                    } else {
                        z = false;
                    }
                    ByteString byteString = this.L;
                    if (aVar.L != ByteString.EMPTY) {
                        z2 = true;
                    }
                    this.L = gVar.g(z, byteString, z2, aVar.L);
                    GeneratedMessageLite.f fVar = GeneratedMessageLite.f.f1645a;
                    return this;
                case 6:
                    com.google.protobuf.f fVar2 = (com.google.protobuf.f) obj;
                    com.google.protobuf.h hVar = (com.google.protobuf.h) obj2;
                    while (!z2) {
                        try {
                            int i = fVar2.i();
                            if (i != 0) {
                                if (i != 10) {
                                    if (!fVar2.k(i)) {
                                    }
                                } else {
                                    this.L = fVar2.y();
                                }
                            }
                            z2 = true;
                        } catch (InvalidProtocolBufferException e) {
                            throw new RuntimeException(e.setUnfinishedMessage(this));
                        } catch (IOException e2) {
                            throw new RuntimeException(new InvalidProtocolBufferException(e2.getMessage()).setUnfinishedMessage(this));
                        }
                    }
                    break;
                case 7:
                    break;
                case 8:
                    if (M == null) {
                        synchronized (a.class) {
                            if (M == null) {
                                M = new GeneratedMessageLite.b(H);
                            }
                        }
                    }
                    return M;
                default:
                    throw new UnsupportedOperationException();
            }
            return H;
        }

        private a() {
        }
    }

    /* compiled from: Pdd */
    /* loaded from: classes.dex */
    public static final class b extends GeneratedMessageLite<b, a> implements o {
        public static final b H;
        private static volatile com.google.protobuf.u<b> Y;
        private long Q;
        private long R;
        private long S;
        private long U;
        private long W;
        private String T = com.pushsdk.a.d;
        private String V = com.pushsdk.a.d;
        private String X = com.pushsdk.a.d;

        /* compiled from: Pdd */
        /* loaded from: classes.dex */
        public static final class a extends GeneratedMessageLite.a<b, a> implements o {
            private a() {
                super(b.H);
            }

            /* synthetic */ a(AnonymousClass1 anonymousClass1) {
                this();
            }
        }

        static {
            b bVar = new b();
            H = bVar;
            bVar.m();
        }

        public static com.google.protobuf.u<b> P() {
            return H.h();
        }

        @Override // com.google.protobuf.r
        public void I(CodedOutputStream codedOutputStream) throws IOException {
            long j = this.Q;
            if (j != 0) {
                codedOutputStream.l(1, j);
            }
            long j2 = this.R;
            if (j2 != 0) {
                codedOutputStream.l(2, j2);
            }
            long j3 = this.S;
            if (j3 != 0) {
                codedOutputStream.l(3, j3);
            }
            if (!this.T.isEmpty()) {
                codedOutputStream.p(4, L());
            }
            long j4 = this.U;
            if (j4 != 0) {
                codedOutputStream.l(5, j4);
            }
            if (!this.V.isEmpty()) {
                codedOutputStream.p(6, N());
            }
            long j5 = this.W;
            if (j5 != 0) {
                codedOutputStream.l(7, j5);
            }
            if (!this.X.isEmpty()) {
                codedOutputStream.p(8, O());
            }
        }

        @Override // com.google.protobuf.r
        public int J() {
            int i = this.g;
            if (i != -1) {
                return i;
            }
            int i2 = 0;
            long j = this.Q;
            if (j != 0) {
                i2 = 0 + CodedOutputStream.O(1, j);
            }
            long j2 = this.R;
            if (j2 != 0) {
                i2 += CodedOutputStream.O(2, j2);
            }
            long j3 = this.S;
            if (j3 != 0) {
                i2 += CodedOutputStream.O(3, j3);
            }
            if (!this.T.isEmpty()) {
                i2 += CodedOutputStream.R(4, L());
            }
            long j4 = this.U;
            if (j4 != 0) {
                i2 += CodedOutputStream.O(5, j4);
            }
            if (!this.V.isEmpty()) {
                i2 += CodedOutputStream.R(6, N());
            }
            long j5 = this.W;
            if (j5 != 0) {
                i2 += CodedOutputStream.O(7, j5);
            }
            if (!this.X.isEmpty()) {
                i2 += CodedOutputStream.R(8, O());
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
            boolean z4;
            boolean z5;
            boolean z6;
            boolean z7;
            boolean z8;
            boolean z9;
            boolean z10;
            boolean z11 = false;
            switch (AnonymousClass1.f6559a[methodToInvoke.ordinal()]) {
                case 1:
                    return new b();
                case 2:
                    return H;
                case 3:
                    return null;
                case 4:
                    return new a(null);
                case 5:
                    GeneratedMessageLite.g gVar = (GeneratedMessageLite.g) obj;
                    b bVar = (b) obj2;
                    long j = this.Q;
                    if (j != 0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    long j2 = bVar.Q;
                    if (j2 != 0) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    this.Q = gVar.e(z, j, z2, j2);
                    long j3 = this.R;
                    if (j3 != 0) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    long j4 = bVar.R;
                    if (j4 != 0) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    this.R = gVar.e(z3, j3, z4, j4);
                    long j5 = this.S;
                    if (j5 != 0) {
                        z5 = true;
                    } else {
                        z5 = false;
                    }
                    long j6 = bVar.S;
                    if (j6 != 0) {
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                    this.S = gVar.e(z5, j5, z6, j6);
                    this.T = gVar.f(!this.T.isEmpty(), this.T, !bVar.T.isEmpty(), bVar.T);
                    long j7 = this.U;
                    if (j7 != 0) {
                        z7 = true;
                    } else {
                        z7 = false;
                    }
                    long j8 = bVar.U;
                    if (j8 != 0) {
                        z8 = true;
                    } else {
                        z8 = false;
                    }
                    this.U = gVar.e(z7, j7, z8, j8);
                    this.V = gVar.f(!this.V.isEmpty(), this.V, !bVar.V.isEmpty(), bVar.V);
                    long j9 = this.W;
                    if (j9 != 0) {
                        z9 = true;
                    } else {
                        z9 = false;
                    }
                    long j10 = bVar.W;
                    if (j10 != 0) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    this.W = gVar.e(z9, j9, z10, j10);
                    this.X = gVar.f(!this.X.isEmpty(), this.X, !bVar.X.isEmpty(), bVar.X);
                    GeneratedMessageLite.f fVar = GeneratedMessageLite.f.f1645a;
                    return this;
                case 6:
                    com.google.protobuf.f fVar2 = (com.google.protobuf.f) obj;
                    com.google.protobuf.h hVar = (com.google.protobuf.h) obj2;
                    while (!z11) {
                        try {
                            int i = fVar2.i();
                            if (i != 0) {
                                if (i != 8) {
                                    if (i != 16) {
                                        if (i != 24) {
                                            if (i != 34) {
                                                if (i != 40) {
                                                    if (i != 50) {
                                                        if (i != 56) {
                                                            if (i != 66) {
                                                                if (!fVar2.k(i)) {
                                                                }
                                                            } else {
                                                                this.X = fVar2.v();
                                                            }
                                                        } else {
                                                            this.W = fVar2.o();
                                                        }
                                                    } else {
                                                        this.V = fVar2.v();
                                                    }
                                                } else {
                                                    this.U = fVar2.o();
                                                }
                                            } else {
                                                this.T = fVar2.v();
                                            }
                                        } else {
                                            this.S = fVar2.o();
                                        }
                                    } else {
                                        this.R = fVar2.o();
                                    }
                                } else {
                                    this.Q = fVar2.o();
                                }
                            }
                            z11 = true;
                        } catch (InvalidProtocolBufferException e) {
                            throw new RuntimeException(e.setUnfinishedMessage(this));
                        } catch (IOException e2) {
                            throw new RuntimeException(new InvalidProtocolBufferException(e2.getMessage()).setUnfinishedMessage(this));
                        }
                    }
                    break;
                case 7:
                    break;
                case 8:
                    if (Y == null) {
                        synchronized (b.class) {
                            if (Y == null) {
                                Y = new GeneratedMessageLite.b(H);
                            }
                        }
                    }
                    return Y;
                default:
                    throw new UnsupportedOperationException();
            }
            return H;
        }

        private b() {
        }

        public long K() {
            return this.Q;
        }

        public String L() {
            return this.T;
        }

        public long M() {
            return this.U;
        }

        public String N() {
            return this.V;
        }

        public String O() {
            return this.X;
        }
    }

    /* compiled from: Pdd */
    /* loaded from: classes.dex */
    public static final class c extends GeneratedMessageLite<c, a> implements q {
        public static final c H;
        private static volatile com.google.protobuf.u<c> R;
        private int N;
        private String O = com.pushsdk.a.d;
        private String P = com.pushsdk.a.d;
        private long Q;

        /* compiled from: Pdd */
        /* loaded from: classes.dex */
        public static final class a extends GeneratedMessageLite.a<c, a> implements q {
            private a() {
                super(c.H);
            }

            /* synthetic */ a(AnonymousClass1 anonymousClass1) {
                this();
            }
        }

        static {
            c cVar = new c();
            H = cVar;
            cVar.m();
        }

        public static com.google.protobuf.u<c> M() {
            return H.h();
        }

        @Override // com.google.protobuf.r
        public void I(CodedOutputStream codedOutputStream) throws IOException {
            int i = this.N;
            if (i != 0) {
                codedOutputStream.h(1, i);
            }
            if (!this.O.isEmpty()) {
                codedOutputStream.p(2, K());
            }
            if (!this.P.isEmpty()) {
                codedOutputStream.p(3, L());
            }
            long j = this.Q;
            if (j != 0) {
                codedOutputStream.l(4, j);
            }
        }

        @Override // com.google.protobuf.r
        public int J() {
            int i = this.g;
            if (i != -1) {
                return i;
            }
            int i2 = 0;
            int i3 = this.N;
            if (i3 != 0) {
                i2 = 0 + CodedOutputStream.L(1, i3);
            }
            if (!this.O.isEmpty()) {
                i2 += CodedOutputStream.R(2, K());
            }
            if (!this.P.isEmpty()) {
                i2 += CodedOutputStream.R(3, L());
            }
            long j = this.Q;
            if (j != 0) {
                i2 += CodedOutputStream.O(4, j);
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
            boolean z4;
            boolean z5 = false;
            switch (AnonymousClass1.f6559a[methodToInvoke.ordinal()]) {
                case 1:
                    return new c();
                case 2:
                    return H;
                case 3:
                    return null;
                case 4:
                    return new a(null);
                case 5:
                    GeneratedMessageLite.g gVar = (GeneratedMessageLite.g) obj;
                    c cVar = (c) obj2;
                    int i = this.N;
                    if (i != 0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    int i2 = cVar.N;
                    if (i2 != 0) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    this.N = gVar.d(z, i, z2, i2);
                    this.O = gVar.f(!this.O.isEmpty(), this.O, !cVar.O.isEmpty(), cVar.O);
                    this.P = gVar.f(!this.P.isEmpty(), this.P, !cVar.P.isEmpty(), cVar.P);
                    long j = this.Q;
                    if (j != 0) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    long j2 = cVar.Q;
                    if (j2 != 0) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    this.Q = gVar.e(z3, j, z4, j2);
                    GeneratedMessageLite.f fVar = GeneratedMessageLite.f.f1645a;
                    return this;
                case 6:
                    com.google.protobuf.f fVar2 = (com.google.protobuf.f) obj;
                    com.google.protobuf.h hVar = (com.google.protobuf.h) obj2;
                    while (!z5) {
                        try {
                            try {
                                int i3 = fVar2.i();
                                if (i3 != 0) {
                                    if (i3 != 8) {
                                        if (i3 != 18) {
                                            if (i3 != 26) {
                                                if (i3 != 32) {
                                                    if (!fVar2.k(i3)) {
                                                    }
                                                } else {
                                                    this.Q = fVar2.o();
                                                }
                                            } else {
                                                this.P = fVar2.v();
                                            }
                                        } else {
                                            this.O = fVar2.v();
                                        }
                                    } else {
                                        this.N = fVar2.q();
                                    }
                                }
                                z5 = true;
                            } catch (IOException e) {
                                throw new RuntimeException(new InvalidProtocolBufferException(e.getMessage()).setUnfinishedMessage(this));
                            }
                        } catch (InvalidProtocolBufferException e2) {
                            throw new RuntimeException(e2.setUnfinishedMessage(this));
                        }
                    }
                    break;
                case 7:
                    break;
                case 8:
                    if (R == null) {
                        synchronized (c.class) {
                            if (R == null) {
                                R = new GeneratedMessageLite.b(H);
                            }
                        }
                    }
                    return R;
                default:
                    throw new UnsupportedOperationException();
            }
            return H;
        }

        private c() {
        }

        public String K() {
            return this.O;
        }

        public String L() {
            return this.P;
        }
    }

    /* compiled from: Pdd */
    /* loaded from: classes.dex */
    public static final class d extends GeneratedMessageLite<d, a> implements r {
        public static final d H;
        private static volatile com.google.protobuf.u<d> S;
        private int L;
        private long M;
        private long N;
        private long O;
        private long Q;
        private l.e<b> P = z();
        private l.e<b> R = z();

        /* compiled from: Pdd */
        /* loaded from: classes.dex */
        public static final class a extends GeneratedMessageLite.a<d, a> implements r {
            private a() {
                super(d.H);
            }

            /* synthetic */ a(AnonymousClass1 anonymousClass1) {
                this();
            }
        }

        static {
            d dVar = new d();
            H = dVar;
            dVar.m();
        }

        public static com.google.protobuf.u<d> K() {
            return H.h();
        }

        @Override // com.google.protobuf.r
        public void I(CodedOutputStream codedOutputStream) throws IOException {
            long j = this.M;
            if (j != 0) {
                codedOutputStream.l(1, j);
            }
            long j2 = this.N;
            if (j2 != 0) {
                codedOutputStream.l(2, j2);
            }
            long j3 = this.O;
            if (j3 != 0) {
                codedOutputStream.l(3, j3);
            }
            for (int i = 0; i < this.P.size(); i++) {
                codedOutputStream.r(4, this.P.get(i));
            }
            long j4 = this.Q;
            if (j4 != 0) {
                codedOutputStream.l(5, j4);
            }
            for (int i2 = 0; i2 < this.R.size(); i2++) {
                codedOutputStream.r(6, this.R.get(i2));
            }
        }

        @Override // com.google.protobuf.r
        public int J() {
            int i;
            int i2 = this.g;
            if (i2 != -1) {
                return i2;
            }
            long j = this.M;
            if (j != 0) {
                i = CodedOutputStream.O(1, j) + 0;
            } else {
                i = 0;
            }
            long j2 = this.N;
            if (j2 != 0) {
                i += CodedOutputStream.O(2, j2);
            }
            long j3 = this.O;
            if (j3 != 0) {
                i += CodedOutputStream.O(3, j3);
            }
            for (int i3 = 0; i3 < this.P.size(); i3++) {
                i += CodedOutputStream.T(4, this.P.get(i3));
            }
            long j4 = this.Q;
            if (j4 != 0) {
                i += CodedOutputStream.O(5, j4);
            }
            for (int i4 = 0; i4 < this.R.size(); i4++) {
                i += CodedOutputStream.T(6, this.R.get(i4));
            }
            this.g = i;
            return i;
        }

        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        @Override // com.google.protobuf.GeneratedMessageLite
        protected final Object p(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
            boolean z;
            boolean z2;
            boolean z3;
            boolean z4;
            boolean z5;
            boolean z6;
            boolean z7;
            boolean z8;
            boolean z9 = false;
            switch (AnonymousClass1.f6559a[methodToInvoke.ordinal()]) {
                case 1:
                    return new d();
                case 2:
                    return H;
                case 3:
                    this.P.b();
                    this.R.b();
                    return null;
                case 4:
                    return new a(null);
                case 5:
                    GeneratedMessageLite.g gVar = (GeneratedMessageLite.g) obj;
                    d dVar = (d) obj2;
                    long j = this.M;
                    if (j != 0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    long j2 = dVar.M;
                    if (j2 != 0) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    this.M = gVar.e(z, j, z2, j2);
                    long j3 = this.N;
                    if (j3 != 0) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    long j4 = dVar.N;
                    if (j4 != 0) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    this.N = gVar.e(z3, j3, z4, j4);
                    long j5 = this.O;
                    if (j5 != 0) {
                        z5 = true;
                    } else {
                        z5 = false;
                    }
                    long j6 = dVar.O;
                    if (j6 != 0) {
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                    this.O = gVar.e(z5, j5, z6, j6);
                    this.P = gVar.k(this.P, dVar.P);
                    long j7 = this.Q;
                    if (j7 != 0) {
                        z7 = true;
                    } else {
                        z7 = false;
                    }
                    long j8 = dVar.Q;
                    if (j8 != 0) {
                        z8 = true;
                    } else {
                        z8 = false;
                    }
                    this.Q = gVar.e(z7, j7, z8, j8);
                    this.R = gVar.k(this.R, dVar.R);
                    if (gVar == GeneratedMessageLite.f.f1645a) {
                        this.L |= dVar.L;
                    }
                    return this;
                case 6:
                    com.google.protobuf.f fVar = (com.google.protobuf.f) obj;
                    com.google.protobuf.h hVar = (com.google.protobuf.h) obj2;
                    while (!z9) {
                        try {
                            int i = fVar.i();
                            if (i != 0) {
                                if (i != 8) {
                                    if (i != 16) {
                                        if (i != 24) {
                                            if (i != 34) {
                                                if (i != 40) {
                                                    if (i != 50) {
                                                        if (!fVar.k(i)) {
                                                        }
                                                    } else {
                                                        if (!this.R.a()) {
                                                            this.R = GeneratedMessageLite.A(this.R);
                                                        }
                                                        this.R.add((b) fVar.x(b.P(), hVar));
                                                    }
                                                } else {
                                                    this.Q = fVar.o();
                                                }
                                            } else {
                                                if (!this.P.a()) {
                                                    this.P = GeneratedMessageLite.A(this.P);
                                                }
                                                this.P.add((b) fVar.x(b.P(), hVar));
                                            }
                                        } else {
                                            this.O = fVar.o();
                                        }
                                    } else {
                                        this.N = fVar.o();
                                    }
                                } else {
                                    this.M = fVar.o();
                                }
                            }
                            z9 = true;
                        } catch (InvalidProtocolBufferException e) {
                            throw new RuntimeException(e.setUnfinishedMessage(this));
                        } catch (IOException e2) {
                            throw new RuntimeException(new InvalidProtocolBufferException(e2.getMessage()).setUnfinishedMessage(this));
                        }
                    }
                    break;
                case 7:
                    break;
                case 8:
                    if (S == null) {
                        synchronized (d.class) {
                            if (S == null) {
                                S = new GeneratedMessageLite.b(H);
                            }
                        }
                    }
                    return S;
                default:
                    throw new UnsupportedOperationException();
            }
            return H;
        }

        private d() {
        }
    }

    /* compiled from: Pdd */
    /* loaded from: classes.dex */
    public static final class e extends GeneratedMessageLite<e, a> implements s {
        public static final e H;
        private static volatile com.google.protobuf.u<e> P;
        private int M;
        private String N = com.pushsdk.a.d;
        private l.e<f> O = z();

        /* compiled from: Pdd */
        /* loaded from: classes.dex */
        public static final class a extends GeneratedMessageLite.a<e, a> implements s {
            private a() {
                super(e.H);
            }

            /* synthetic */ a(AnonymousClass1 anonymousClass1) {
                this();
            }
        }

        static {
            e eVar = new e();
            H = eVar;
            eVar.m();
        }

        public static com.google.protobuf.u<e> L() {
            return H.h();
        }

        @Override // com.google.protobuf.r
        public void I(CodedOutputStream codedOutputStream) throws IOException {
            if (!this.N.isEmpty()) {
                codedOutputStream.p(1, K());
            }
            for (int i = 0; i < this.O.size(); i++) {
                codedOutputStream.r(2, this.O.get(i));
            }
        }

        @Override // com.google.protobuf.r
        public int J() {
            int i;
            int i2 = this.g;
            if (i2 != -1) {
                return i2;
            }
            if (!this.N.isEmpty()) {
                i = CodedOutputStream.R(1, K()) + 0;
            } else {
                i = 0;
            }
            for (int i3 = 0; i3 < this.O.size(); i3++) {
                i += CodedOutputStream.T(2, this.O.get(i3));
            }
            this.g = i;
            return i;
        }

        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        @Override // com.google.protobuf.GeneratedMessageLite
        protected final Object p(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
            switch (AnonymousClass1.f6559a[methodToInvoke.ordinal()]) {
                case 1:
                    return new e();
                case 2:
                    return H;
                case 3:
                    this.O.b();
                    return null;
                case 4:
                    return new a(null);
                case 5:
                    GeneratedMessageLite.g gVar = (GeneratedMessageLite.g) obj;
                    e eVar = (e) obj2;
                    this.N = gVar.f(!this.N.isEmpty(), this.N, true ^ eVar.N.isEmpty(), eVar.N);
                    this.O = gVar.k(this.O, eVar.O);
                    if (gVar == GeneratedMessageLite.f.f1645a) {
                        this.M |= eVar.M;
                    }
                    return this;
                case 6:
                    com.google.protobuf.f fVar = (com.google.protobuf.f) obj;
                    com.google.protobuf.h hVar = (com.google.protobuf.h) obj2;
                    boolean z = false;
                    while (!z) {
                        try {
                            try {
                                int i = fVar.i();
                                if (i != 0) {
                                    if (i != 10) {
                                        if (i != 18) {
                                            if (!fVar.k(i)) {
                                            }
                                        } else {
                                            if (!this.O.a()) {
                                                this.O = GeneratedMessageLite.A(this.O);
                                            }
                                            this.O.add((f) fVar.x(f.N(), hVar));
                                        }
                                    } else {
                                        this.N = fVar.v();
                                    }
                                }
                                z = true;
                            } catch (InvalidProtocolBufferException e) {
                                throw new RuntimeException(e.setUnfinishedMessage(this));
                            }
                        } catch (IOException e2) {
                            throw new RuntimeException(new InvalidProtocolBufferException(e2.getMessage()).setUnfinishedMessage(this));
                        }
                    }
                    break;
                case 7:
                    break;
                case 8:
                    if (P == null) {
                        synchronized (e.class) {
                            if (P == null) {
                                P = new GeneratedMessageLite.b(H);
                            }
                        }
                    }
                    return P;
                default:
                    throw new UnsupportedOperationException();
            }
            return H;
        }

        private e() {
        }

        public String K() {
            return this.N;
        }
    }

    /* compiled from: Pdd */
    /* loaded from: classes.dex */
    public static final class f extends GeneratedMessageLite<f, a> implements t {
        public static final f H;
        private static volatile com.google.protobuf.u<f> U;
        private int P;
        private int Q;
        private int R;
        private String O = com.pushsdk.a.d;
        private String S = com.pushsdk.a.d;
        private String T = com.pushsdk.a.d;

        /* compiled from: Pdd */
        /* loaded from: classes.dex */
        public static final class a extends GeneratedMessageLite.a<f, a> implements t {
            private a() {
                super(f.H);
            }

            /* synthetic */ a(AnonymousClass1 anonymousClass1) {
                this();
            }
        }

        static {
            f fVar = new f();
            H = fVar;
            fVar.m();
        }

        public static com.google.protobuf.u<f> N() {
            return H.h();
        }

        @Override // com.google.protobuf.r
        public void I(CodedOutputStream codedOutputStream) throws IOException {
            if (!this.O.isEmpty()) {
                codedOutputStream.p(1, K());
            }
            int i = this.P;
            if (i != 0) {
                codedOutputStream.i(2, i);
            }
            int i2 = this.Q;
            if (i2 != 0) {
                codedOutputStream.i(3, i2);
            }
            int i3 = this.R;
            if (i3 != 0) {
                codedOutputStream.i(4, i3);
            }
            if (!this.S.isEmpty()) {
                codedOutputStream.p(5, L());
            }
            if (!this.T.isEmpty()) {
                codedOutputStream.p(6, M());
            }
        }

        @Override // com.google.protobuf.r
        public int J() {
            int i = this.g;
            if (i != -1) {
                return i;
            }
            int i2 = 0;
            if (!this.O.isEmpty()) {
                i2 = 0 + CodedOutputStream.R(1, K());
            }
            int i3 = this.P;
            if (i3 != 0) {
                i2 += CodedOutputStream.M(2, i3);
            }
            int i4 = this.Q;
            if (i4 != 0) {
                i2 += CodedOutputStream.M(3, i4);
            }
            int i5 = this.R;
            if (i5 != 0) {
                i2 += CodedOutputStream.M(4, i5);
            }
            if (!this.S.isEmpty()) {
                i2 += CodedOutputStream.R(5, L());
            }
            if (!this.T.isEmpty()) {
                i2 += CodedOutputStream.R(6, M());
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
            boolean z4;
            boolean z5;
            boolean z6 = false;
            switch (AnonymousClass1.f6559a[methodToInvoke.ordinal()]) {
                case 1:
                    return new f();
                case 2:
                    return H;
                case 3:
                    return null;
                case 4:
                    return new a(null);
                case 5:
                    GeneratedMessageLite.g gVar = (GeneratedMessageLite.g) obj;
                    f fVar = (f) obj2;
                    this.O = gVar.f(!this.O.isEmpty(), this.O, !fVar.O.isEmpty(), fVar.O);
                    int i = this.P;
                    if (i != 0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    int i2 = fVar.P;
                    if (i2 != 0) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    this.P = gVar.d(z, i, z2, i2);
                    int i3 = this.Q;
                    if (i3 != 0) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    int i4 = fVar.Q;
                    if (i4 != 0) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    this.Q = gVar.d(z3, i3, z4, i4);
                    int i5 = this.R;
                    if (i5 != 0) {
                        z5 = true;
                    } else {
                        z5 = false;
                    }
                    int i6 = fVar.R;
                    if (i6 != 0) {
                        z6 = true;
                    }
                    this.R = gVar.d(z5, i5, z6, i6);
                    this.S = gVar.f(!this.S.isEmpty(), this.S, !fVar.S.isEmpty(), fVar.S);
                    this.T = gVar.f(!this.T.isEmpty(), this.T, !fVar.T.isEmpty(), fVar.T);
                    GeneratedMessageLite.f fVar2 = GeneratedMessageLite.f.f1645a;
                    return this;
                case 6:
                    com.google.protobuf.f fVar3 = (com.google.protobuf.f) obj;
                    com.google.protobuf.h hVar = (com.google.protobuf.h) obj2;
                    while (!z6) {
                        try {
                            int i7 = fVar3.i();
                            if (i7 != 0) {
                                if (i7 != 10) {
                                    if (i7 != 16) {
                                        if (i7 != 24) {
                                            if (i7 != 32) {
                                                if (i7 != 42) {
                                                    if (i7 != 50) {
                                                        if (!fVar3.k(i7)) {
                                                        }
                                                    } else {
                                                        this.T = fVar3.v();
                                                    }
                                                } else {
                                                    this.S = fVar3.v();
                                                }
                                            } else {
                                                this.R = fVar3.z();
                                            }
                                        } else {
                                            this.Q = fVar3.z();
                                        }
                                    } else {
                                        this.P = fVar3.z();
                                    }
                                } else {
                                    this.O = fVar3.v();
                                }
                            }
                            z6 = true;
                        } catch (InvalidProtocolBufferException e) {
                            throw new RuntimeException(e.setUnfinishedMessage(this));
                        } catch (IOException e2) {
                            throw new RuntimeException(new InvalidProtocolBufferException(e2.getMessage()).setUnfinishedMessage(this));
                        }
                    }
                    break;
                case 7:
                    break;
                case 8:
                    if (U == null) {
                        synchronized (f.class) {
                            if (U == null) {
                                U = new GeneratedMessageLite.b(H);
                            }
                        }
                    }
                    return U;
                default:
                    throw new UnsupportedOperationException();
            }
            return H;
        }

        private f() {
        }

        public String K() {
            return this.O;
        }

        public String L() {
            return this.S;
        }

        public String M() {
            return this.T;
        }
    }

    /* compiled from: Pdd */
    /* loaded from: classes.dex */
    public static final class g extends GeneratedMessageLite<g, a> implements w {
        public static final g H;
        private static volatile com.google.protobuf.u<g> W;
        private long N;
        private long O;
        private long P;
        private boolean Q;
        private boolean R;
        private boolean S;
        private String T = com.pushsdk.a.d;
        private String U = com.pushsdk.a.d;
        private long V;

        /* compiled from: Pdd */
        /* loaded from: classes.dex */
        public static final class a extends GeneratedMessageLite.a<g, a> implements w {
            private a() {
                super(g.H);
            }

            /* synthetic */ a(AnonymousClass1 anonymousClass1) {
                this();
            }
        }

        static {
            g gVar = new g();
            H = gVar;
            gVar.m();
        }

        public static com.google.protobuf.u<g> M() {
            return H.h();
        }

        @Override // com.google.protobuf.r
        public void I(CodedOutputStream codedOutputStream) throws IOException {
            long j = this.N;
            if (j != 0) {
                codedOutputStream.l(1, j);
            }
            long j2 = this.O;
            if (j2 != 0) {
                codedOutputStream.l(2, j2);
            }
            long j3 = this.P;
            if (j3 != 0) {
                codedOutputStream.l(3, j3);
            }
            boolean z = this.Q;
            if (z) {
                codedOutputStream.n(4, z);
            }
            boolean z2 = this.R;
            if (z2) {
                codedOutputStream.n(5, z2);
            }
            boolean z3 = this.S;
            if (z3) {
                codedOutputStream.n(6, z3);
            }
            if (!this.T.isEmpty()) {
                codedOutputStream.p(7, K());
            }
            if (!this.U.isEmpty()) {
                codedOutputStream.p(8, L());
            }
            long j4 = this.V;
            if (j4 != 0) {
                codedOutputStream.l(9, j4);
            }
        }

        @Override // com.google.protobuf.r
        public int J() {
            int i = this.g;
            if (i != -1) {
                return i;
            }
            int i2 = 0;
            long j = this.N;
            if (j != 0) {
                i2 = 0 + CodedOutputStream.O(1, j);
            }
            long j2 = this.O;
            if (j2 != 0) {
                i2 += CodedOutputStream.O(2, j2);
            }
            long j3 = this.P;
            if (j3 != 0) {
                i2 += CodedOutputStream.O(3, j3);
            }
            boolean z = this.Q;
            if (z) {
                i2 += CodedOutputStream.P(4, z);
            }
            boolean z2 = this.R;
            if (z2) {
                i2 += CodedOutputStream.P(5, z2);
            }
            boolean z3 = this.S;
            if (z3) {
                i2 += CodedOutputStream.P(6, z3);
            }
            if (!this.T.isEmpty()) {
                i2 += CodedOutputStream.R(7, K());
            }
            if (!this.U.isEmpty()) {
                i2 += CodedOutputStream.R(8, L());
            }
            long j4 = this.V;
            if (j4 != 0) {
                i2 += CodedOutputStream.O(9, j4);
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
            boolean z4;
            boolean z5;
            boolean z6;
            boolean z7;
            boolean z8;
            boolean z9 = false;
            switch (AnonymousClass1.f6559a[methodToInvoke.ordinal()]) {
                case 1:
                    return new g();
                case 2:
                    return H;
                case 3:
                    return null;
                case 4:
                    return new a(null);
                case 5:
                    GeneratedMessageLite.g gVar = (GeneratedMessageLite.g) obj;
                    g gVar2 = (g) obj2;
                    long j = this.N;
                    if (j != 0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    long j2 = gVar2.N;
                    if (j2 != 0) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    this.N = gVar.e(z, j, z2, j2);
                    long j3 = this.O;
                    if (j3 != 0) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    long j4 = gVar2.O;
                    if (j4 != 0) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    this.O = gVar.e(z3, j3, z4, j4);
                    long j5 = this.P;
                    if (j5 != 0) {
                        z5 = true;
                    } else {
                        z5 = false;
                    }
                    long j6 = gVar2.P;
                    if (j6 != 0) {
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                    this.P = gVar.e(z5, j5, z6, j6);
                    boolean z10 = this.Q;
                    boolean z11 = gVar2.Q;
                    this.Q = gVar.c(z10, z10, z11, z11);
                    boolean z12 = this.R;
                    boolean z13 = gVar2.R;
                    this.R = gVar.c(z12, z12, z13, z13);
                    boolean z14 = this.S;
                    boolean z15 = gVar2.S;
                    this.S = gVar.c(z14, z14, z15, z15);
                    this.T = gVar.f(!this.T.isEmpty(), this.T, !gVar2.T.isEmpty(), gVar2.T);
                    this.U = gVar.f(!this.U.isEmpty(), this.U, !gVar2.U.isEmpty(), gVar2.U);
                    long j7 = this.V;
                    if (j7 != 0) {
                        z7 = true;
                    } else {
                        z7 = false;
                    }
                    long j8 = gVar2.V;
                    if (j8 != 0) {
                        z8 = true;
                    } else {
                        z8 = false;
                    }
                    this.V = gVar.e(z7, j7, z8, j8);
                    GeneratedMessageLite.f fVar = GeneratedMessageLite.f.f1645a;
                    return this;
                case 6:
                    com.google.protobuf.f fVar2 = (com.google.protobuf.f) obj;
                    com.google.protobuf.h hVar = (com.google.protobuf.h) obj2;
                    while (!z9) {
                        try {
                            int i = fVar2.i();
                            if (i != 0) {
                                if (i != 8) {
                                    if (i != 16) {
                                        if (i != 24) {
                                            if (i != 32) {
                                                if (i != 40) {
                                                    if (i != 48) {
                                                        if (i != 58) {
                                                            if (i != 66) {
                                                                if (i != 72) {
                                                                    if (!fVar2.k(i)) {
                                                                    }
                                                                } else {
                                                                    this.V = fVar2.o();
                                                                }
                                                            } else {
                                                                this.U = fVar2.v();
                                                            }
                                                        } else {
                                                            this.T = fVar2.v();
                                                        }
                                                    } else {
                                                        this.S = fVar2.t();
                                                    }
                                                } else {
                                                    this.R = fVar2.t();
                                                }
                                            } else {
                                                this.Q = fVar2.t();
                                            }
                                        } else {
                                            this.P = fVar2.o();
                                        }
                                    } else {
                                        this.O = fVar2.o();
                                    }
                                } else {
                                    this.N = fVar2.o();
                                }
                            }
                            z9 = true;
                        } catch (InvalidProtocolBufferException e) {
                            throw new RuntimeException(e.setUnfinishedMessage(this));
                        } catch (IOException e2) {
                            throw new RuntimeException(new InvalidProtocolBufferException(e2.getMessage()).setUnfinishedMessage(this));
                        }
                    }
                    break;
                case 7:
                    break;
                case 8:
                    if (W == null) {
                        synchronized (g.class) {
                            if (W == null) {
                                W = new GeneratedMessageLite.b(H);
                            }
                        }
                    }
                    return W;
                default:
                    throw new UnsupportedOperationException();
            }
            return H;
        }

        private g() {
        }

        public String K() {
            return this.T;
        }

        public String L() {
            return this.U;
        }
    }

    /* compiled from: Pdd */
    /* loaded from: classes.dex */
    public static final class h extends GeneratedMessageLite<h, a> implements x {
        public static final h H;
        private static volatile com.google.protobuf.u<h> O;
        private String M = com.pushsdk.a.d;
        private long N;

        /* compiled from: Pdd */
        /* loaded from: classes.dex */
        public static final class a extends GeneratedMessageLite.a<h, a> implements x {
            private a() {
                super(h.H);
            }

            /* synthetic */ a(AnonymousClass1 anonymousClass1) {
                this();
            }
        }

        static {
            h hVar = new h();
            H = hVar;
            hVar.m();
        }

        public static com.google.protobuf.u<h> L() {
            return H.h();
        }

        @Override // com.google.protobuf.r
        public void I(CodedOutputStream codedOutputStream) throws IOException {
            if (!this.M.isEmpty()) {
                codedOutputStream.p(1, K());
            }
            long j = this.N;
            if (j != 0) {
                codedOutputStream.l(2, j);
            }
        }

        @Override // com.google.protobuf.r
        public int J() {
            int i = this.g;
            if (i != -1) {
                return i;
            }
            int i2 = 0;
            if (!this.M.isEmpty()) {
                i2 = 0 + CodedOutputStream.R(1, K());
            }
            long j = this.N;
            if (j != 0) {
                i2 += CodedOutputStream.O(2, j);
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
            switch (AnonymousClass1.f6559a[methodToInvoke.ordinal()]) {
                case 1:
                    return new h();
                case 2:
                    return H;
                case 3:
                    return null;
                case 4:
                    return new a(null);
                case 5:
                    GeneratedMessageLite.g gVar = (GeneratedMessageLite.g) obj;
                    h hVar = (h) obj2;
                    this.M = gVar.f(!this.M.isEmpty(), this.M, !hVar.M.isEmpty(), hVar.M);
                    long j = this.N;
                    if (j != 0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    long j2 = hVar.N;
                    if (j2 != 0) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    this.N = gVar.e(z, j, z2, j2);
                    GeneratedMessageLite.f fVar = GeneratedMessageLite.f.f1645a;
                    return this;
                case 6:
                    com.google.protobuf.f fVar2 = (com.google.protobuf.f) obj;
                    com.google.protobuf.h hVar2 = (com.google.protobuf.h) obj2;
                    while (!z3) {
                        try {
                            int i = fVar2.i();
                            if (i != 0) {
                                if (i != 10) {
                                    if (i != 16) {
                                        if (!fVar2.k(i)) {
                                        }
                                    } else {
                                        this.N = fVar2.o();
                                    }
                                } else {
                                    this.M = fVar2.v();
                                }
                            }
                            z3 = true;
                        } catch (InvalidProtocolBufferException e) {
                            throw new RuntimeException(e.setUnfinishedMessage(this));
                        } catch (IOException e2) {
                            throw new RuntimeException(new InvalidProtocolBufferException(e2.getMessage()).setUnfinishedMessage(this));
                        }
                    }
                    break;
                case 7:
                    break;
                case 8:
                    if (O == null) {
                        synchronized (h.class) {
                            if (O == null) {
                                O = new GeneratedMessageLite.b(H);
                            }
                        }
                    }
                    return O;
                default:
                    throw new UnsupportedOperationException();
            }
            return H;
        }

        private h() {
        }

        public String K() {
            return this.M;
        }
    }

    /* compiled from: Pdd */
    /* loaded from: classes.dex */
    public static final class i extends GeneratedMessageLite<i, a> implements y {
        public static final i H;
        private static volatile com.google.protobuf.u<i> Z;
        private int P;
        private int R;
        private boolean T;
        private int U;
        private int V;
        private boolean W;
        private long X;
        private MemoryDump Y;
        private String Q = com.pushsdk.a.d;
        private String S = com.pushsdk.a.d;

        /* compiled from: Pdd */
        /* loaded from: classes.dex */
        public static final class a extends GeneratedMessageLite.a<i, a> implements y {
            private a() {
                super(i.H);
            }

            /* synthetic */ a(AnonymousClass1 anonymousClass1) {
                this();
            }
        }

        static {
            i iVar = new i();
            H = iVar;
            iVar.m();
        }

        public static com.google.protobuf.u<i> O() {
            return H.h();
        }

        @Override // com.google.protobuf.r
        public void I(CodedOutputStream codedOutputStream) throws IOException {
            int i = this.P;
            if (i != 0) {
                codedOutputStream.h(1, i);
            }
            if (!this.Q.isEmpty()) {
                codedOutputStream.p(2, L());
            }
            int i2 = this.R;
            if (i2 != 0) {
                codedOutputStream.h(3, i2);
            }
            if (!this.S.isEmpty()) {
                codedOutputStream.p(4, M());
            }
            boolean z = this.T;
            if (z) {
                codedOutputStream.n(5, z);
            }
            int i3 = this.U;
            if (i3 != 0) {
                codedOutputStream.h(6, i3);
            }
            int i4 = this.V;
            if (i4 != 0) {
                codedOutputStream.h(7, i4);
            }
            boolean z2 = this.W;
            if (z2) {
                codedOutputStream.n(8, z2);
            }
            long j = this.X;
            if (j != 0) {
                codedOutputStream.l(9, j);
            }
            if (this.Y != null) {
                codedOutputStream.r(10, N());
            }
        }

        @Override // com.google.protobuf.r
        public int J() {
            int i = this.g;
            if (i != -1) {
                return i;
            }
            int i2 = 0;
            int i3 = this.P;
            if (i3 != 0) {
                i2 = 0 + CodedOutputStream.L(1, i3);
            }
            if (!this.Q.isEmpty()) {
                i2 += CodedOutputStream.R(2, L());
            }
            int i4 = this.R;
            if (i4 != 0) {
                i2 += CodedOutputStream.L(3, i4);
            }
            if (!this.S.isEmpty()) {
                i2 += CodedOutputStream.R(4, M());
            }
            boolean z = this.T;
            if (z) {
                i2 += CodedOutputStream.P(5, z);
            }
            int i5 = this.U;
            if (i5 != 0) {
                i2 += CodedOutputStream.L(6, i5);
            }
            int i6 = this.V;
            if (i6 != 0) {
                i2 += CodedOutputStream.L(7, i6);
            }
            boolean z2 = this.W;
            if (z2) {
                i2 += CodedOutputStream.P(8, z2);
            }
            long j = this.X;
            if (j != 0) {
                i2 += CodedOutputStream.O(9, j);
            }
            if (this.Y != null) {
                i2 += CodedOutputStream.T(10, N());
            }
            this.g = i2;
            return i2;
        }

        public MemoryDump N() {
            MemoryDump memoryDump = this.Y;
            if (memoryDump == null) {
                return MemoryDump.H;
            }
            return memoryDump;
        }

        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        @Override // com.google.protobuf.GeneratedMessageLite
        protected final Object p(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
            boolean z;
            boolean z2;
            boolean z3;
            boolean z4;
            boolean z5;
            boolean z6;
            boolean z7;
            boolean z8;
            boolean z9;
            boolean z10;
            MemoryDump.a aVar;
            boolean z11 = false;
            switch (AnonymousClass1.f6559a[methodToInvoke.ordinal()]) {
                case 1:
                    return new i();
                case 2:
                    return H;
                case 3:
                    return null;
                case 4:
                    return new a(null);
                case 5:
                    GeneratedMessageLite.g gVar = (GeneratedMessageLite.g) obj;
                    i iVar = (i) obj2;
                    int i = this.P;
                    if (i != 0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    int i2 = iVar.P;
                    if (i2 != 0) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    this.P = gVar.d(z, i, z2, i2);
                    this.Q = gVar.f(!this.Q.isEmpty(), this.Q, !iVar.Q.isEmpty(), iVar.Q);
                    int i3 = this.R;
                    if (i3 != 0) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    int i4 = iVar.R;
                    if (i4 != 0) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    this.R = gVar.d(z3, i3, z4, i4);
                    this.S = gVar.f(!this.S.isEmpty(), this.S, !iVar.S.isEmpty(), iVar.S);
                    boolean z12 = this.T;
                    boolean z13 = iVar.T;
                    this.T = gVar.c(z12, z12, z13, z13);
                    int i5 = this.U;
                    if (i5 != 0) {
                        z5 = true;
                    } else {
                        z5 = false;
                    }
                    int i6 = iVar.U;
                    if (i6 != 0) {
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                    this.U = gVar.d(z5, i5, z6, i6);
                    int i7 = this.V;
                    if (i7 != 0) {
                        z7 = true;
                    } else {
                        z7 = false;
                    }
                    int i8 = iVar.V;
                    if (i8 != 0) {
                        z8 = true;
                    } else {
                        z8 = false;
                    }
                    this.V = gVar.d(z7, i7, z8, i8);
                    boolean z14 = this.W;
                    boolean z15 = iVar.W;
                    this.W = gVar.c(z14, z14, z15, z15);
                    long j = this.X;
                    if (j != 0) {
                        z9 = true;
                    } else {
                        z9 = false;
                    }
                    long j2 = iVar.X;
                    if (j2 != 0) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    this.X = gVar.e(z9, j, z10, j2);
                    this.Y = (MemoryDump) gVar.j(this.Y, iVar.Y);
                    GeneratedMessageLite.f fVar = GeneratedMessageLite.f.f1645a;
                    return this;
                case 6:
                    com.google.protobuf.f fVar2 = (com.google.protobuf.f) obj;
                    com.google.protobuf.h hVar = (com.google.protobuf.h) obj2;
                    while (!z11) {
                        try {
                            int i9 = fVar2.i();
                            switch (i9) {
                                case 0:
                                    break;
                                case 8:
                                    this.P = fVar2.q();
                                    continue;
                                case 18:
                                    this.Q = fVar2.v();
                                    continue;
                                case VideoShootType.VideoShootTypeMusicAlbum /* 24 */:
                                    this.R = fVar2.q();
                                    continue;
                                case 34:
                                    this.S = fVar2.v();
                                    continue;
                                case 40:
                                    this.T = fVar2.t();
                                    continue;
                                case 48:
                                    this.U = fVar2.q();
                                    continue;
                                case 56:
                                    this.V = fVar2.q();
                                    continue;
                                case TDnsSourceType.kDSourceGwOffline /* 64 */:
                                    this.W = fVar2.t();
                                    continue;
                                case 72:
                                    this.X = fVar2.o();
                                    continue;
                                case 82:
                                    MemoryDump memoryDump = this.Y;
                                    if (memoryDump != null) {
                                        aVar = memoryDump.E();
                                    } else {
                                        aVar = null;
                                    }
                                    MemoryDump memoryDump2 = (MemoryDump) fVar2.x(MemoryDump.N(), hVar);
                                    this.Y = memoryDump2;
                                    if (aVar != null) {
                                        aVar.u(memoryDump2);
                                        this.Y = aVar.x();
                                    } else {
                                        continue;
                                    }
                                default:
                                    if (!fVar2.k(i9)) {
                                        break;
                                    } else {
                                        continue;
                                    }
                            }
                            z11 = true;
                        } catch (InvalidProtocolBufferException e) {
                            throw new RuntimeException(e.setUnfinishedMessage(this));
                        } catch (IOException e2) {
                            throw new RuntimeException(new InvalidProtocolBufferException(e2.getMessage()).setUnfinishedMessage(this));
                        }
                    }
                    break;
                case 7:
                    break;
                case 8:
                    if (Z == null) {
                        synchronized (i.class) {
                            if (Z == null) {
                                Z = new GeneratedMessageLite.b(H);
                            }
                        }
                    }
                    return Z;
                default:
                    throw new UnsupportedOperationException();
            }
            return H;
        }

        private i() {
        }

        public int K() {
            return this.P;
        }

        public String L() {
            return this.Q;
        }

        public String M() {
            return this.S;
        }
    }

    /* compiled from: Pdd */
    /* loaded from: classes.dex */
    public static final class j extends GeneratedMessageLite<j, a> implements z {
        public static final j H;
        private static volatile com.google.protobuf.u<j> Y;
        private int O;
        private int P;
        private String Q = com.pushsdk.a.d;
        private l.e<h> R = z();
        private l.e<String> S = GeneratedMessageLite.z();
        private l.e<String> T = GeneratedMessageLite.z();
        private l.e<b> U = z();
        private l.e<MemoryDump> V = z();
        private long W;
        private long X;

        /* compiled from: Pdd */
        /* loaded from: classes.dex */
        public static final class a extends GeneratedMessageLite.a<j, a> implements z {
            private a() {
                super(j.H);
            }

            /* synthetic */ a(AnonymousClass1 anonymousClass1) {
                this();
            }
        }

        static {
            j jVar = new j();
            H = jVar;
            jVar.m();
        }

        @Override // com.google.protobuf.r
        public void I(CodedOutputStream codedOutputStream) throws IOException {
            int i = this.P;
            if (i != 0) {
                codedOutputStream.h(1, i);
            }
            if (!this.Q.isEmpty()) {
                codedOutputStream.p(2, K());
            }
            for (int i2 = 0; i2 < this.R.size(); i2++) {
                codedOutputStream.r(3, this.R.get(i2));
            }
            for (int i3 = 0; i3 < this.U.size(); i3++) {
                codedOutputStream.r(4, this.U.get(i3));
            }
            for (int i4 = 0; i4 < this.V.size(); i4++) {
                codedOutputStream.r(5, this.V.get(i4));
            }
            long j = this.W;
            if (j != 0) {
                codedOutputStream.k(6, j);
            }
            for (int i5 = 0; i5 < this.S.size(); i5++) {
                codedOutputStream.p(7, this.S.get(i5));
            }
            long j2 = this.X;
            if (j2 != 0) {
                codedOutputStream.k(8, j2);
            }
            for (int i6 = 0; i6 < this.T.size(); i6++) {
                codedOutputStream.p(9, this.T.get(i6));
            }
        }

        @Override // com.google.protobuf.r
        public int J() {
            int i;
            int i2 = this.g;
            if (i2 != -1) {
                return i2;
            }
            int i3 = this.P;
            if (i3 != 0) {
                i = CodedOutputStream.L(1, i3) + 0;
            } else {
                i = 0;
            }
            if (!this.Q.isEmpty()) {
                i += CodedOutputStream.R(2, K());
            }
            for (int i4 = 0; i4 < this.R.size(); i4++) {
                i += CodedOutputStream.T(3, this.R.get(i4));
            }
            for (int i5 = 0; i5 < this.U.size(); i5++) {
                i += CodedOutputStream.T(4, this.U.get(i5));
            }
            for (int i6 = 0; i6 < this.V.size(); i6++) {
                i += CodedOutputStream.T(5, this.V.get(i6));
            }
            long j = this.W;
            if (j != 0) {
                i += CodedOutputStream.N(6, j);
            }
            int i7 = 0;
            for (int i8 = 0; i8 < this.S.size(); i8++) {
                i7 += CodedOutputStream.aj(this.S.get(i8));
            }
            int u = i + i7 + (com.xunmeng.pinduoduo.aop_defensor.l.u(L()) * 1);
            long j2 = this.X;
            if (j2 != 0) {
                u += CodedOutputStream.N(8, j2);
            }
            int i9 = 0;
            for (int i10 = 0; i10 < this.T.size(); i10++) {
                i9 += CodedOutputStream.aj(this.T.get(i10));
            }
            int u2 = u + i9 + (com.xunmeng.pinduoduo.aop_defensor.l.u(M()) * 1);
            this.g = u2;
            return u2;
        }

        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        @Override // com.google.protobuf.GeneratedMessageLite
        protected final Object p(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
            boolean z;
            boolean z2;
            boolean z3;
            boolean z4;
            boolean z5;
            boolean z6;
            boolean z7 = false;
            switch (com.xunmeng.pinduoduo.aop_defensor.l.b(AnonymousClass1.f6559a, methodToInvoke.ordinal())) {
                case 1:
                    return new j();
                case 2:
                    return H;
                case 3:
                    this.R.b();
                    this.S.b();
                    this.T.b();
                    this.U.b();
                    this.V.b();
                    return null;
                case 4:
                    return new a(null);
                case 5:
                    GeneratedMessageLite.g gVar = (GeneratedMessageLite.g) obj;
                    j jVar = (j) obj2;
                    int i = this.P;
                    if (i != 0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    int i2 = jVar.P;
                    if (i2 != 0) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    this.P = gVar.d(z, i, z2, i2);
                    this.Q = gVar.f(!this.Q.isEmpty(), this.Q, !jVar.Q.isEmpty(), jVar.Q);
                    this.R = gVar.k(this.R, jVar.R);
                    this.S = gVar.k(this.S, jVar.S);
                    this.T = gVar.k(this.T, jVar.T);
                    this.U = gVar.k(this.U, jVar.U);
                    this.V = gVar.k(this.V, jVar.V);
                    long j = this.W;
                    if (j != 0) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    long j2 = jVar.W;
                    if (j2 != 0) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    this.W = gVar.e(z3, j, z4, j2);
                    long j3 = this.X;
                    if (j3 != 0) {
                        z5 = true;
                    } else {
                        z5 = false;
                    }
                    long j4 = jVar.X;
                    if (j4 != 0) {
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                    this.X = gVar.e(z5, j3, z6, j4);
                    if (gVar == GeneratedMessageLite.f.f1645a) {
                        this.O |= jVar.O;
                    }
                    return this;
                case 6:
                    com.google.protobuf.f fVar = (com.google.protobuf.f) obj;
                    com.google.protobuf.h hVar = (com.google.protobuf.h) obj2;
                    while (!z7) {
                        try {
                            int i3 = fVar.i();
                            if (i3 != 0) {
                                if (i3 != 8) {
                                    if (i3 != 18) {
                                        if (i3 != 26) {
                                            if (i3 != 34) {
                                                if (i3 != 42) {
                                                    if (i3 != 48) {
                                                        if (i3 != 58) {
                                                            if (i3 != 64) {
                                                                if (i3 != 74) {
                                                                    if (!fVar.k(i3)) {
                                                                    }
                                                                } else {
                                                                    String v = fVar.v();
                                                                    if (!this.T.a()) {
                                                                        this.T = GeneratedMessageLite.A(this.T);
                                                                    }
                                                                    this.T.add(v);
                                                                }
                                                            } else {
                                                                this.X = fVar.p();
                                                            }
                                                        } else {
                                                            String v2 = fVar.v();
                                                            if (!this.S.a()) {
                                                                this.S = GeneratedMessageLite.A(this.S);
                                                            }
                                                            this.S.add(v2);
                                                        }
                                                    } else {
                                                        this.W = fVar.p();
                                                    }
                                                } else {
                                                    if (!this.V.a()) {
                                                        this.V = GeneratedMessageLite.A(this.V);
                                                    }
                                                    this.V.add((MemoryDump) fVar.x(MemoryDump.N(), hVar));
                                                }
                                            } else {
                                                if (!this.U.a()) {
                                                    this.U = GeneratedMessageLite.A(this.U);
                                                }
                                                this.U.add((b) fVar.x(b.P(), hVar));
                                            }
                                        } else {
                                            if (!this.R.a()) {
                                                this.R = GeneratedMessageLite.A(this.R);
                                            }
                                            this.R.add((h) fVar.x(h.L(), hVar));
                                        }
                                    } else {
                                        this.Q = fVar.v();
                                    }
                                } else {
                                    this.P = fVar.q();
                                }
                            }
                            z7 = true;
                        } catch (InvalidProtocolBufferException e) {
                            throw new RuntimeException(e.setUnfinishedMessage(this));
                        } catch (IOException e2) {
                            throw new RuntimeException(new InvalidProtocolBufferException(e2.getMessage()).setUnfinishedMessage(this));
                        }
                    }
                    break;
                case 7:
                    break;
                case 8:
                    if (Y == null) {
                        synchronized (j.class) {
                            if (Y == null) {
                                Y = new GeneratedMessageLite.b(H);
                            }
                        }
                    }
                    return Y;
                default:
                    throw new UnsupportedOperationException();
            }
            return H;
        }

        private j() {
        }

        public String K() {
            return this.Q;
        }

        public List<String> L() {
            return this.S;
        }

        public List<String> M() {
            return this.T;
        }

        public List<b> N() {
            return this.U;
        }
    }

    /* compiled from: Pdd */
    /* loaded from: classes.dex */
    public static final class k extends GeneratedMessageLite<k, a> implements aa {
        public static final k H;
        private static volatile com.google.protobuf.u<k> an;
        private int V;
        private int W;
        private int aa;
        private int ab;
        private int ac;
        private int af;
        private i ag;
        private MapFieldLite<Integer, j> aj = MapFieldLite.emptyMapField();
        private String X = com.pushsdk.a.d;
        private String Y = com.pushsdk.a.d;
        private String Z = com.pushsdk.a.d;
        private String ad = com.pushsdk.a.d;
        private l.e<String> ae = GeneratedMessageLite.z();
        private String ah = com.pushsdk.a.d;
        private l.e<Cause> ai = z();
        private l.e<g> ak = z();
        private l.e<e> al = z();
        private l.e<c> am = z();

        /* compiled from: Pdd */
        /* loaded from: classes.dex */
        public static final class a extends GeneratedMessageLite.a<k, a> implements aa {
            private a() {
                super(k.H);
            }

            /* synthetic */ a(AnonymousClass1 anonymousClass1) {
                this();
            }
        }

        /* compiled from: Pdd */
        /* loaded from: classes.dex */
        private static final class b {

            /* renamed from: a  reason: collision with root package name */
            static final com.google.protobuf.q<Integer, j> f6560a = com.google.protobuf.q.a(WireFormat.FieldType.UINT32, 0, WireFormat.FieldType.MESSAGE, j.H);
        }

        static {
            k kVar = new k();
            H = kVar;
            kVar.m();
        }

        public static k U(InputStream inputStream) throws IOException {
            return (k) GeneratedMessageLite.D(H, inputStream);
        }

        @Override // com.google.protobuf.r
        public void I(CodedOutputStream codedOutputStream) throws IOException {
            if (this.W != Architecture.ARM32.getNumber()) {
                codedOutputStream.o(1, this.W);
            }
            if (!this.X.isEmpty()) {
                codedOutputStream.p(2, K());
            }
            if (!this.Y.isEmpty()) {
                codedOutputStream.p(3, L());
            }
            if (!this.Z.isEmpty()) {
                codedOutputStream.p(4, M());
            }
            int i = this.aa;
            if (i != 0) {
                codedOutputStream.i(5, i);
            }
            int i2 = this.ab;
            if (i2 != 0) {
                codedOutputStream.i(6, i2);
            }
            int i3 = this.ac;
            if (i3 != 0) {
                codedOutputStream.i(7, i3);
            }
            if (!this.ad.isEmpty()) {
                codedOutputStream.p(8, O());
            }
            for (int i4 = 0; i4 < this.ae.size(); i4++) {
                codedOutputStream.p(9, this.ae.get(i4));
            }
            if (this.ag != null) {
                codedOutputStream.r(10, Q());
            }
            if (!this.ah.isEmpty()) {
                codedOutputStream.p(14, R());
            }
            for (int i5 = 0; i5 < this.ai.size(); i5++) {
                codedOutputStream.r(15, this.ai.get(i5));
            }
            for (Map.Entry<Integer, j> entry : ao().entrySet()) {
                b.f6560a.e(codedOutputStream, 16, entry.getKey(), entry.getValue());
            }
            for (int i6 = 0; i6 < this.ak.size(); i6++) {
                codedOutputStream.r(17, this.ak.get(i6));
            }
            for (int i7 = 0; i7 < this.al.size(); i7++) {
                codedOutputStream.r(18, this.al.get(i7));
            }
            for (int i8 = 0; i8 < this.am.size(); i8++) {
                codedOutputStream.r(19, this.am.get(i8));
            }
            int i9 = this.af;
            if (i9 != 0) {
                codedOutputStream.i(20, i9);
            }
        }

        @Override // com.google.protobuf.r
        public int J() {
            int i;
            int i2 = this.g;
            if (i2 != -1) {
                return i2;
            }
            if (this.W != Architecture.ARM32.getNumber()) {
                i = CodedOutputStream.Q(1, this.W) + 0;
            } else {
                i = 0;
            }
            if (!this.X.isEmpty()) {
                i += CodedOutputStream.R(2, K());
            }
            if (!this.Y.isEmpty()) {
                i += CodedOutputStream.R(3, L());
            }
            if (!this.Z.isEmpty()) {
                i += CodedOutputStream.R(4, M());
            }
            int i3 = this.aa;
            if (i3 != 0) {
                i += CodedOutputStream.M(5, i3);
            }
            int i4 = this.ab;
            if (i4 != 0) {
                i += CodedOutputStream.M(6, i4);
            }
            int i5 = this.ac;
            if (i5 != 0) {
                i += CodedOutputStream.M(7, i5);
            }
            if (!this.ad.isEmpty()) {
                i += CodedOutputStream.R(8, O());
            }
            int i6 = 0;
            for (int i7 = 0; i7 < this.ae.size(); i7++) {
                i6 += CodedOutputStream.aj(this.ae.get(i7));
            }
            int u = i + i6 + (com.xunmeng.pinduoduo.aop_defensor.l.u(P()) * 1);
            if (this.ag != null) {
                u += CodedOutputStream.T(10, Q());
            }
            if (!this.ah.isEmpty()) {
                u += CodedOutputStream.R(14, R());
            }
            for (int i8 = 0; i8 < this.ai.size(); i8++) {
                u += CodedOutputStream.T(15, this.ai.get(i8));
            }
            for (Map.Entry<Integer, j> entry : ao().entrySet()) {
                u += b.f6560a.f(16, entry.getKey(), entry.getValue());
            }
            for (int i9 = 0; i9 < this.ak.size(); i9++) {
                u += CodedOutputStream.T(17, this.ak.get(i9));
            }
            for (int i10 = 0; i10 < this.al.size(); i10++) {
                u += CodedOutputStream.T(18, this.al.get(i10));
            }
            for (int i11 = 0; i11 < this.am.size(); i11++) {
                u += CodedOutputStream.T(19, this.am.get(i11));
            }
            int i12 = this.af;
            if (i12 != 0) {
                u += CodedOutputStream.M(20, i12);
            }
            this.g = u;
            return u;
        }

        public i Q() {
            i iVar = this.ag;
            if (iVar == null) {
                return i.H;
            }
            return iVar;
        }

        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        @Override // com.google.protobuf.GeneratedMessageLite
        protected final Object p(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
            boolean z;
            boolean z2;
            boolean z3;
            boolean z4;
            boolean z5;
            boolean z6;
            boolean z7;
            i.a aVar;
            boolean z8 = false;
            switch (com.xunmeng.pinduoduo.aop_defensor.l.b(AnonymousClass1.f6559a, methodToInvoke.ordinal())) {
                case 1:
                    return new k();
                case 2:
                    return H;
                case 3:
                    this.ae.b();
                    this.ai.b();
                    this.aj.makeImmutable();
                    this.ak.b();
                    this.al.b();
                    this.am.b();
                    return null;
                case 4:
                    return new a(null);
                case 5:
                    GeneratedMessageLite.g gVar = (GeneratedMessageLite.g) obj;
                    k kVar = (k) obj2;
                    int i = this.W;
                    if (i != 0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    int i2 = kVar.W;
                    if (i2 != 0) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    this.W = gVar.d(z, i, z2, i2);
                    this.X = gVar.f(!this.X.isEmpty(), this.X, !kVar.X.isEmpty(), kVar.X);
                    this.Y = gVar.f(!this.Y.isEmpty(), this.Y, !kVar.Y.isEmpty(), kVar.Y);
                    this.Z = gVar.f(!this.Z.isEmpty(), this.Z, !kVar.Z.isEmpty(), kVar.Z);
                    int i3 = this.aa;
                    if (i3 != 0) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    int i4 = kVar.aa;
                    this.aa = gVar.d(z3, i3, i4 != 0, i4);
                    int i5 = this.ab;
                    if (i5 != 0) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    int i6 = kVar.ab;
                    if (i6 != 0) {
                        z5 = true;
                    } else {
                        z5 = false;
                    }
                    this.ab = gVar.d(z4, i5, z5, i6);
                    int i7 = this.ac;
                    if (i7 != 0) {
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                    int i8 = kVar.ac;
                    if (i8 != 0) {
                        z7 = true;
                    } else {
                        z7 = false;
                    }
                    this.ac = gVar.d(z6, i7, z7, i8);
                    this.ad = gVar.f(!this.ad.isEmpty(), this.ad, !kVar.ad.isEmpty(), kVar.ad);
                    this.ae = gVar.k(this.ae, kVar.ae);
                    int i9 = this.af;
                    boolean z9 = i9 != 0;
                    int i10 = kVar.af;
                    if (i10 != 0) {
                        z8 = true;
                    }
                    this.af = gVar.d(z9, i9, z8, i10);
                    this.ag = (i) gVar.j(this.ag, kVar.ag);
                    this.ah = gVar.f(!this.ah.isEmpty(), this.ah, !kVar.ah.isEmpty(), kVar.ah);
                    this.ai = gVar.k(this.ai, kVar.ai);
                    this.aj = gVar.o(this.aj, kVar.ao());
                    this.ak = gVar.k(this.ak, kVar.ak);
                    this.al = gVar.k(this.al, kVar.al);
                    this.am = gVar.k(this.am, kVar.am);
                    if (gVar == GeneratedMessageLite.f.f1645a) {
                        this.V |= kVar.V;
                    }
                    return this;
                case 6:
                    com.google.protobuf.f fVar = (com.google.protobuf.f) obj;
                    com.google.protobuf.h hVar = (com.google.protobuf.h) obj2;
                    while (!z8) {
                        try {
                            int i11 = fVar.i();
                            switch (i11) {
                                case 0:
                                    break;
                                case 8:
                                    this.W = fVar.A();
                                    continue;
                                case 18:
                                    this.X = fVar.v();
                                    continue;
                                case 26:
                                    this.Y = fVar.v();
                                    continue;
                                case 34:
                                    this.Z = fVar.v();
                                    continue;
                                case 40:
                                    this.aa = fVar.z();
                                    continue;
                                case 48:
                                    this.ab = fVar.z();
                                    continue;
                                case 56:
                                    this.ac = fVar.z();
                                    continue;
                                case 66:
                                    this.ad = fVar.v();
                                    continue;
                                case 74:
                                    String v = fVar.v();
                                    if (!this.ae.a()) {
                                        this.ae = GeneratedMessageLite.A(this.ae);
                                    }
                                    this.ae.add(v);
                                    continue;
                                case 82:
                                    i iVar = this.ag;
                                    if (iVar != null) {
                                        aVar = iVar.E();
                                    } else {
                                        aVar = null;
                                    }
                                    i iVar2 = (i) fVar.x(i.O(), hVar);
                                    this.ag = iVar2;
                                    if (aVar != null) {
                                        aVar.u(iVar2);
                                        this.ag = aVar.x();
                                    } else {
                                        continue;
                                    }
                                case Consts.IPublishPanelSource.LUCKY_WEALTHY_LEGO_SEND_MOMENTS /* 114 */:
                                    this.ah = fVar.v();
                                    continue;
                                case 122:
                                    if (!this.ai.a()) {
                                        this.ai = GeneratedMessageLite.A(this.ai);
                                    }
                                    this.ai.add((Cause) fVar.x(Cause.M(), hVar));
                                    continue;
                                case 130:
                                    if (!this.aj.isMutable()) {
                                        this.aj = this.aj.mutableCopy();
                                    }
                                    b.f6560a.g(this.aj, fVar, hVar);
                                    continue;
                                case 138:
                                    if (!this.ak.a()) {
                                        this.ak = GeneratedMessageLite.A(this.ak);
                                    }
                                    this.ak.add((g) fVar.x(g.M(), hVar));
                                    continue;
                                case 146:
                                    if (!this.al.a()) {
                                        this.al = GeneratedMessageLite.A(this.al);
                                    }
                                    this.al.add((e) fVar.x(e.L(), hVar));
                                    continue;
                                case 154:
                                    if (!this.am.a()) {
                                        this.am = GeneratedMessageLite.A(this.am);
                                    }
                                    this.am.add((c) fVar.x(c.M(), hVar));
                                    continue;
                                case 160:
                                    this.af = fVar.z();
                                    continue;
                                default:
                                    if (!fVar.k(i11)) {
                                        break;
                                    } else {
                                        continue;
                                    }
                            }
                            z8 = true;
                        } catch (InvalidProtocolBufferException e) {
                            throw new RuntimeException(e.setUnfinishedMessage(this));
                        } catch (IOException e2) {
                            throw new RuntimeException(new InvalidProtocolBufferException(e2.getMessage()).setUnfinishedMessage(this));
                        }
                    }
                    break;
                case 7:
                    break;
                case 8:
                    if (an == null) {
                        synchronized (k.class) {
                            if (an == null) {
                                an = new GeneratedMessageLite.b(H);
                            }
                        }
                    }
                    return an;
                default:
                    throw new UnsupportedOperationException();
            }
            return H;
        }

        private k() {
        }

        public Map<Integer, j> T() {
            return Collections.unmodifiableMap(ao());
        }

        private MapFieldLite<Integer, j> ao() {
            return this.aj;
        }

        public String K() {
            return this.X;
        }

        public String L() {
            return this.Y;
        }

        public String M() {
            return this.Z;
        }

        public int N() {
            return this.ab;
        }

        public String O() {
            return this.ad;
        }

        public List<String> P() {
            return this.ae;
        }

        public String R() {
            return this.ah;
        }

        public List<Cause> S() {
            return this.ai;
        }
    }

    /* compiled from: Pdd */
    /* renamed from: com.xunmeng.pinduoduo.apm.common.utils.TombstoneProtos$1  reason: invalid class name */
    /* loaded from: classes.dex */
    static /* synthetic */ class AnonymousClass1 {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f6559a;
        static final /* synthetic */ int[] b;
        static final /* synthetic */ int[] c;
        static final /* synthetic */ int[] d;

        static {
            int[] iArr = new int[MemoryDump.MetadataCase.values().length];
            d = iArr;
            try {
                iArr[MemoryDump.MetadataCase.ARM_MTE_METADATA.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                d[MemoryDump.MetadataCase.METADATA_NOT_SET.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            int[] iArr2 = new int[Cause.DetailsCase.values().length];
            c = iArr2;
            try {
                iArr2[Cause.DetailsCase.MEMORY_ERROR.ordinal()] = 1;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                c[Cause.DetailsCase.DETAILS_NOT_SET.ordinal()] = 2;
            } catch (NoSuchFieldError unused4) {
            }
            int[] iArr3 = new int[MemoryError.LocationCase.values().length];
            b = iArr3;
            try {
                iArr3[MemoryError.LocationCase.HEAP.ordinal()] = 1;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                b[MemoryError.LocationCase.LOCATION_NOT_SET.ordinal()] = 2;
            } catch (NoSuchFieldError unused6) {
            }
            int[] iArr4 = new int[GeneratedMessageLite.MethodToInvoke.values().length];
            f6559a = iArr4;
            try {
                iArr4[GeneratedMessageLite.MethodToInvoke.NEW_MUTABLE_INSTANCE.ordinal()] = 1;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f6559a[GeneratedMessageLite.MethodToInvoke.IS_INITIALIZED.ordinal()] = 2;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f6559a[GeneratedMessageLite.MethodToInvoke.MAKE_IMMUTABLE.ordinal()] = 3;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f6559a[GeneratedMessageLite.MethodToInvoke.NEW_BUILDER.ordinal()] = 4;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                f6559a[GeneratedMessageLite.MethodToInvoke.VISIT.ordinal()] = 5;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                f6559a[GeneratedMessageLite.MethodToInvoke.MERGE_FROM_STREAM.ordinal()] = 6;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                f6559a[GeneratedMessageLite.MethodToInvoke.GET_DEFAULT_INSTANCE.ordinal()] = 7;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                f6559a[GeneratedMessageLite.MethodToInvoke.GET_PARSER.ordinal()] = 8;
            } catch (NoSuchFieldError unused14) {
            }
        }
    }
}
