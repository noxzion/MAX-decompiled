package defpackage;

import android.media.MediaCodec;
import android.media.MediaCrypto;
import android.media.MediaCryptoException;
import android.media.MediaFormat;
import android.os.Bundle;
import android.os.SystemClock;
import com.google.android.exoplayer2.ExoPlaybackException;
import com.google.android.exoplayer2.decoder.DecoderInputBuffer$InsufficientCapacityException;
import com.google.android.exoplayer2.drm.DrmSession$DrmSessionException;
import com.google.android.exoplayer2.mediacodec.MediaCodecDecoderException;
import com.google.android.exoplayer2.mediacodec.MediaCodecRenderer$DecoderInitializationException;
import com.google.android.exoplayer2.mediacodec.MediaCodecUtil$DecoderQueryException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes.dex */
public abstract class w28 extends pi0 {
    public static final byte[] T1 = {0, 0, 1, 103, 66, -64, 11, -38, 37, -112, 0, 0, 1, 104, -50, 15, 19, 32, 0, 0, 1, 101, -120, -124, 13, -50, 113, 24, -96, 0, 47, -65, 28, 49, -61, 39, 93, 120};
    public boolean A1;
    public final g28 B0;
    public boolean B1;
    public final pv0 C0;
    public int C1;
    public final boolean D0;
    public int D1;
    public final float E0;
    public int E1;
    public final m24 F0;
    public boolean F1;
    public final m24 G0;
    public boolean G1;
    public final m24 H0;
    public boolean H1;
    public final yj0 I0;
    public long I1;
    public final mje J0;
    public long J1;
    public final ArrayList K0;
    public boolean K1;
    public final MediaCodec.BufferInfo L0;
    public boolean L1;
    public final long[] M0;
    public boolean M1;
    public final long[] N0;
    public boolean N1;
    public final long[] O0;
    public ExoPlaybackException O1;
    public vu5 P0;
    public l24 P1;
    public vu5 Q0;
    public long Q1;
    public yn4 R0;
    public long R1;
    public yn4 S0;
    public int S1;
    public MediaCrypto T0;
    public boolean U0;
    public final long V0;
    public float W0;
    public float X0;
    public i28 Y0;
    public vu5 Z0;
    public MediaFormat a1;
    public boolean b1;
    public float c1;
    public ArrayDeque d1;
    public MediaCodecRenderer$DecoderInitializationException e1;
    public o28 f1;
    public int g1;
    public boolean h1;
    public boolean i1;
    public boolean j1;
    public boolean k1;
    public boolean l1;
    public boolean m1;
    public boolean n1;
    public boolean o1;
    public boolean p1;
    public boolean q1;
    public xu0 r1;
    public long s1;
    public int t1;
    public int u1;
    public ByteBuffer v1;
    public boolean w1;
    public boolean x1;
    public boolean y1;
    public boolean z1;

    public w28(int i, g28 g28Var, pv0 pv0Var, float f) {
        super(i);
        this.B0 = g28Var;
        pv0Var.getClass();
        this.C0 = pv0Var;
        this.D0 = false;
        this.E0 = f;
        this.F0 = new m24(0);
        this.G0 = new m24(0);
        this.H0 = new m24(2);
        yj0 yj0Var = new yj0(2);
        yj0Var.A0 = 32;
        this.I0 = yj0Var;
        this.J0 = new mje(0);
        this.K0 = new ArrayList();
        this.L0 = new MediaCodec.BufferInfo();
        this.W0 = 1.0f;
        this.X0 = 1.0f;
        this.V0 = -9223372036854775807L;
        this.M0 = new long[10];
        this.N0 = new long[10];
        this.O0 = new long[10];
        this.Q1 = -9223372036854775807L;
        this.R1 = -9223372036854775807L;
        yj0Var.x(0);
        yj0Var.o.order(ByteOrder.nativeOrder());
        this.c1 = -1.0f;
        this.g1 = 0;
        this.C1 = 0;
        this.t1 = -1;
        this.u1 = -1;
        this.s1 = -9223372036854775807L;
        this.I1 = -9223372036854775807L;
        this.J1 = -9223372036854775807L;
        this.D1 = 0;
        this.E1 = 0;
    }

    @Override // defpackage.pi0
    public final int A(vu5 vu5Var) throws ExoPlaybackException {
        try {
            return n0(this.C0, vu5Var);
        } catch (MediaCodecUtil$DecoderQueryException e) {
            throw this.c(e, vu5Var);
        }
    }

    @Override // defpackage.pi0
    public final int B() {
        return 8;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0 */
    /* JADX WARN: Type inference failed for: r1v1, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r1v5 */
    public final boolean C(long j, long j2) {
        boolean z;
        yj0 yj0Var;
        swb.h(!this.L1);
        yj0 yj0Var2 = this.I0;
        int i = yj0Var2.z0;
        if (!(i > 0)) {
            z = 0;
            yj0Var = yj0Var2;
        } else {
            if (!e0(j, j2, null, yj0Var2.o, this.u1, 0, i, yj0Var2.Y, yj0Var2.f(Integer.MIN_VALUE), yj0Var2.f(4), this.Q0)) {
                return false;
            }
            yj0Var = yj0Var2;
            a0(yj0Var.y0);
            yj0Var.v();
            z = 0;
        }
        if (this.K1) {
            this.L1 = true;
            return z;
        }
        boolean z2 = this.z1;
        m24 m24Var = this.H0;
        if (z2) {
            swb.h(yj0Var.z(m24Var));
            this.z1 = z;
        }
        if (this.A1) {
            if (yj0Var.z0 > 0) {
                return true;
            }
            F();
            this.A1 = z;
            T();
            if (!this.y1) {
                return z;
            }
        }
        swb.h(!this.K1);
        otf otfVar = this.b;
        otfVar.w();
        m24Var.v();
        while (true) {
            m24Var.v();
            int iV = v(otfVar, m24Var, z);
            if (iV == -5) {
                Y(otfVar);
                break;
            }
            if (iV != -4) {
                if (iV != -3) {
                    throw new IllegalStateException();
                }
            } else {
                if (m24Var.f(4)) {
                    this.K1 = true;
                    break;
                }
                if (this.M1) {
                    vu5 vu5Var = this.P0;
                    vu5Var.getClass();
                    this.Q0 = vu5Var;
                    Z(vu5Var, null);
                    this.M1 = z;
                }
                m24Var.y();
                if (!yj0Var.z(m24Var)) {
                    this.z1 = true;
                    break;
                }
            }
        }
        if (yj0Var.z0 > 0) {
            yj0Var.y();
        }
        if (yj0Var.z0 > 0 || this.K1 || this.A1) {
            return true;
        }
        return z;
    }

    public abstract p24 D(o28 o28Var, vu5 vu5Var, vu5 vu5Var2);

    public MediaCodecDecoderException E(IllegalStateException illegalStateException, o28 o28Var) {
        return new MediaCodecDecoderException(illegalStateException, o28Var);
    }

    public final void F() {
        this.A1 = false;
        this.I0.v();
        this.H0.v();
        this.z1 = false;
        this.y1 = false;
    }

    public final boolean G() throws ExoPlaybackException, MediaCryptoException {
        if (this.F1) {
            this.D1 = 1;
            if (this.i1 || this.k1) {
                this.E1 = 3;
                return false;
            }
            this.E1 = 2;
        } else {
            p0();
        }
        return true;
    }

    public final boolean H(long j, long j2) throws ExoPlaybackException, MediaCryptoException {
        boolean z;
        boolean z2;
        MediaCodec.BufferInfo bufferInfo;
        boolean zE0;
        int iG;
        boolean z3;
        boolean z4 = this.u1 >= 0;
        MediaCodec.BufferInfo bufferInfo2 = this.L0;
        if (!z4) {
            if (this.l1 && this.G1) {
                try {
                    iG = this.Y0.g(bufferInfo2);
                } catch (IllegalStateException unused) {
                    d0();
                    if (this.L1) {
                        g0();
                    }
                    return false;
                }
            } else {
                iG = this.Y0.g(bufferInfo2);
            }
            if (iG < 0) {
                if (iG != -2) {
                    if (this.q1 && (this.K1 || this.D1 == 2)) {
                        d0();
                    }
                    return false;
                }
                this.H1 = true;
                MediaFormat outputFormat = this.Y0.getOutputFormat();
                if (this.g1 != 0 && outputFormat.getInteger("width") == 32 && outputFormat.getInteger("height") == 32) {
                    this.p1 = true;
                } else {
                    if (this.n1) {
                        outputFormat.setInteger("channel-count", 1);
                    }
                    this.a1 = outputFormat;
                    this.b1 = true;
                }
                return true;
            }
            if (this.p1) {
                this.p1 = false;
                this.Y0.releaseOutputBuffer(iG, false);
                return true;
            }
            if (bufferInfo2.size == 0 && (bufferInfo2.flags & 4) != 0) {
                d0();
                return false;
            }
            this.u1 = iG;
            ByteBuffer outputBuffer = this.Y0.getOutputBuffer(iG);
            this.v1 = outputBuffer;
            if (outputBuffer != null) {
                outputBuffer.position(bufferInfo2.offset);
                this.v1.limit(bufferInfo2.offset + bufferInfo2.size);
            }
            if (this.m1 && bufferInfo2.presentationTimeUs == 0 && (bufferInfo2.flags & 4) != 0) {
                long j3 = this.I1;
                if (j3 != -9223372036854775807L) {
                    bufferInfo2.presentationTimeUs = j3;
                }
            }
            long j4 = bufferInfo2.presentationTimeUs;
            ArrayList arrayList = this.K0;
            int size = arrayList.size();
            int i = 0;
            while (true) {
                if (i >= size) {
                    z3 = false;
                    break;
                }
                if (((Long) arrayList.get(i)).longValue() == j4) {
                    arrayList.remove(i);
                    z3 = true;
                    break;
                }
                i++;
            }
            this.w1 = z3;
            long j5 = this.J1;
            long j6 = bufferInfo2.presentationTimeUs;
            this.x1 = j5 == j6;
            q0(j6);
        }
        if (this.l1 && this.G1) {
            try {
                z = true;
                z2 = false;
                try {
                    zE0 = e0(j, j2, this.Y0, this.v1, this.u1, bufferInfo2.flags, 1, bufferInfo2.presentationTimeUs, this.w1, this.x1, this.Q0);
                    bufferInfo = bufferInfo2;
                } catch (IllegalStateException unused2) {
                    d0();
                    if (this.L1) {
                        g0();
                    }
                    return z2;
                }
            } catch (IllegalStateException unused3) {
                z2 = false;
            }
        } else {
            z = true;
            z2 = false;
            bufferInfo = bufferInfo2;
            zE0 = e0(j, j2, this.Y0, this.v1, this.u1, bufferInfo2.flags, 1, bufferInfo2.presentationTimeUs, this.w1, this.x1, this.Q0);
        }
        if (zE0) {
            a0(bufferInfo.presentationTimeUs);
            boolean z5 = (bufferInfo.flags & 4) != 0 ? z : z2;
            this.u1 = -1;
            this.v1 = null;
            if (!z5) {
                return z;
            }
            d0();
        }
        return z2;
    }

    public final boolean I() throws ExoPlaybackException, MediaCryptoException {
        boolean z;
        nw3 nw3Var;
        i28 i28Var = this.Y0;
        if (i28Var == null || this.D1 == 2 || this.K1) {
            return false;
        }
        int i = this.t1;
        m24 m24Var = this.G0;
        if (i < 0) {
            int iF = i28Var.f();
            this.t1 = iF;
            if (iF < 0) {
                return false;
            }
            m24Var.o = this.Y0.getInputBuffer(iF);
            m24Var.v();
        }
        if (this.D1 == 1) {
            if (!this.q1) {
                this.G1 = true;
                this.Y0.b(0L, this.t1, 0, 4);
                this.t1 = -1;
                m24Var.o = null;
            }
            this.D1 = 2;
            return false;
        }
        if (this.o1) {
            this.o1 = false;
            m24Var.o.put(T1);
            this.Y0.b(0L, this.t1, 38, 0);
            this.t1 = -1;
            m24Var.o = null;
            this.F1 = true;
            return true;
        }
        if (this.C1 == 1) {
            for (int i2 = 0; i2 < this.Z0.C0.size(); i2++) {
                m24Var.o.put((byte[]) this.Z0.C0.get(i2));
            }
            this.C1 = 2;
        }
        int iPosition = m24Var.o.position();
        otf otfVar = this.b;
        otfVar.w();
        try {
            int iV = v(otfVar, m24Var, 0);
            if (l()) {
                this.J1 = this.I1;
            }
            if (iV == -3) {
                return false;
            }
            if (iV == -5) {
                if (this.C1 == 2) {
                    m24Var.v();
                    this.C1 = 1;
                }
                Y(otfVar);
                return true;
            }
            if (m24Var.f(4)) {
                if (this.C1 == 2) {
                    m24Var.v();
                    this.C1 = 1;
                }
                this.K1 = true;
                if (!this.F1) {
                    d0();
                    return false;
                }
                try {
                    if (!this.q1) {
                        this.G1 = true;
                        this.Y0.b(0L, this.t1, 0, 4);
                        this.t1 = -1;
                        m24Var.o = null;
                    }
                    return false;
                } catch (MediaCodec.CryptoException e) {
                    throw f(e, this.P0, false, mze.r(e.getErrorCode()));
                }
            }
            if (!this.F1 && !m24Var.f(1)) {
                m24Var.v();
                if (this.C1 == 2) {
                    this.C1 = 1;
                }
                return true;
            }
            boolean zF = m24Var.f(1073741824);
            nw3 nw3Var2 = m24Var.c;
            if (zF) {
                if (iPosition == 0) {
                    nw3Var2.getClass();
                } else {
                    if (((int[]) nw3Var2.d) == null) {
                        int[] iArr = new int[1];
                        nw3Var2.d = iArr;
                        ((MediaCodec.CryptoInfo) nw3Var2.i).numBytesOfClearData = iArr;
                    }
                    int[] iArr2 = (int[]) nw3Var2.d;
                    iArr2[0] = iArr2[0] + iPosition;
                }
            }
            if (this.h1 && !zF) {
                ByteBuffer byteBuffer = m24Var.o;
                int iPosition2 = byteBuffer.position();
                int i3 = 0;
                int i4 = 0;
                while (true) {
                    int i5 = i3 + 1;
                    if (i5 >= iPosition2) {
                        byteBuffer.clear();
                        break;
                    }
                    int i6 = byteBuffer.get(i3) & 255;
                    if (i4 == 3) {
                        if (i6 == 1 && (byteBuffer.get(i5) & 31) == 7) {
                            ByteBuffer byteBufferDuplicate = byteBuffer.duplicate();
                            byteBufferDuplicate.position(i3 - 3);
                            byteBufferDuplicate.limit(iPosition2);
                            byteBuffer.position(0);
                            byteBuffer.put(byteBufferDuplicate);
                            break;
                        }
                    } else if (i6 == 0) {
                        i4++;
                    }
                    if (i6 != 0) {
                        i4 = 0;
                    }
                    i3 = i5;
                }
                if (m24Var.o.position() == 0) {
                    return true;
                }
                this.h1 = false;
            }
            long jMax = m24Var.Y;
            xu0 xu0Var = this.r1;
            if (xu0Var != null) {
                vu5 vu5Var = this.P0;
                if (xu0Var.c == 0) {
                    xu0Var.b = jMax;
                }
                if (xu0Var.a) {
                    z = zF;
                    long j = this.I1;
                    xu0 xu0Var2 = this.r1;
                    vu5 vu5Var2 = this.P0;
                    xu0Var2.getClass();
                    nw3Var = nw3Var2;
                    this.I1 = Math.max(j, Math.max(0L, ((xu0Var2.c - 529) * 1000000) / vu5Var2.O0) + xu0Var2.b);
                } else {
                    ByteBuffer byteBuffer2 = m24Var.o;
                    byteBuffer2.getClass();
                    int i7 = 0;
                    int i8 = 0;
                    for (int i9 = 4; i7 < i9; i9 = 4) {
                        i8 = (i8 << 8) | (byteBuffer2.get(i7) & 255);
                        i7++;
                    }
                    int iN = iu7.N(i8);
                    if (iN == -1) {
                        xu0Var.a = true;
                        xu0Var.c = 0L;
                        jMax = m24Var.Y;
                        xu0Var.b = jMax;
                        z = zF;
                        long j2 = this.I1;
                        xu0 xu0Var22 = this.r1;
                        vu5 vu5Var22 = this.P0;
                        xu0Var22.getClass();
                        nw3Var = nw3Var2;
                        this.I1 = Math.max(j2, Math.max(0L, ((xu0Var22.c - 529) * 1000000) / vu5Var22.O0) + xu0Var22.b);
                    } else {
                        z = zF;
                        jMax = Math.max(0L, ((xu0Var.c - 529) * 1000000) / vu5Var.O0) + xu0Var.b;
                        xu0Var.c += iN;
                        long j22 = this.I1;
                        xu0 xu0Var222 = this.r1;
                        vu5 vu5Var222 = this.P0;
                        xu0Var222.getClass();
                        nw3Var = nw3Var2;
                        this.I1 = Math.max(j22, Math.max(0L, ((xu0Var222.c - 529) * 1000000) / vu5Var222.O0) + xu0Var222.b);
                    }
                }
            } else {
                z = zF;
                nw3Var = nw3Var2;
            }
            if (m24Var.f(Integer.MIN_VALUE)) {
                this.K0.add(Long.valueOf(jMax));
            }
            if (this.M1) {
                this.J0.a(jMax, this.P0);
                this.M1 = false;
            }
            this.I1 = Math.max(this.I1, jMax);
            m24Var.y();
            if (m24Var.f(268435456)) {
                R(m24Var);
            }
            c0(m24Var);
            try {
                if (z) {
                    this.Y0.l(this.t1, nw3Var, jMax);
                } else {
                    this.Y0.b(jMax, this.t1, m24Var.o.limit(), 0);
                }
                this.t1 = -1;
                m24Var.o = null;
                this.F1 = true;
                this.C1 = 0;
                this.P1.d++;
                return true;
            } catch (MediaCodec.CryptoException e2) {
                throw f(e2, this.P0, false, mze.r(e2.getErrorCode()));
            }
        } catch (DecoderInputBuffer$InsufficientCapacityException e3) {
            V(e3);
            f0(0);
            J();
            return true;
        }
    }

    public final void J() {
        try {
            this.Y0.flush();
        } finally {
            i0();
        }
    }

    public final boolean K() {
        if (this.Y0 == null) {
            return false;
        }
        if (this.E1 == 3 || this.i1 || ((this.j1 && !this.H1) || (this.k1 && this.G1))) {
            g0();
            return true;
        }
        J();
        return false;
    }

    public final List L(boolean z) {
        vu5 vu5Var = this.P0;
        pv0 pv0Var = this.C0;
        ArrayList arrayListO = O(pv0Var, vu5Var, z);
        if (arrayListO.isEmpty() && z) {
            arrayListO = O(pv0Var, this.P0, false);
            if (!arrayListO.isEmpty()) {
                String str = this.P0.A0;
                String strValueOf = String.valueOf(arrayListO);
                new StringBuilder(strValueOf.length() + me4.e(99, str));
            }
        }
        return arrayListO;
    }

    public boolean M() {
        return false;
    }

    public abstract float N(float f, vu5[] vu5VarArr);

    public abstract ArrayList O(pv0 pv0Var, vu5 vu5Var, boolean z);

    public final iz5 P(yn4 yn4Var) throws ExoPlaybackException {
        lw3 lw3VarE = yn4Var.e();
        if (lw3VarE == null || (lw3VarE instanceof iz5)) {
            return (iz5) lw3VarE;
        }
        String strValueOf = String.valueOf(lw3VarE);
        StringBuilder sb = new StringBuilder(strValueOf.length() + 43);
        sb.append("Expecting FrameworkCryptoConfig but found: ");
        sb.append(strValueOf);
        throw f(new IllegalArgumentException(sb.toString()), this.P0, false, 6001);
    }

    public abstract e28 Q(o28 o28Var, vu5 vu5Var, MediaCrypto mediaCrypto, float f);

    public void R(m24 m24Var) {
    }

    /* JADX WARN: Removed duplicated region for block: B:120:0x01c9  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00a0  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00d8  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x016d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void S(defpackage.o28 r17, android.media.MediaCrypto r18) {
        /*
            Method dump skipped, instructions count: 615
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.w28.S(o28, android.media.MediaCrypto):void");
    }

    public final void T() {
        vu5 vu5Var;
        if (this.Y0 != null || this.y1 || (vu5Var = this.P0) == null) {
            return;
        }
        if (this.S0 == null && m0(vu5Var)) {
            vu5 vu5Var2 = this.P0;
            F();
            String str = vu5Var2.A0;
            boolean zEquals = "audio/mp4a-latm".equals(str);
            yj0 yj0Var = this.I0;
            if (zEquals || "audio/mpeg".equals(str) || "audio/opus".equals(str)) {
                yj0Var.getClass();
                yj0Var.A0 = 32;
            } else {
                yj0Var.getClass();
                yj0Var.A0 = 1;
            }
            this.y1 = true;
            return;
        }
        k0(this.S0);
        String str2 = this.P0.A0;
        yn4 yn4Var = this.R0;
        if (yn4Var != null) {
            if (this.T0 == null) {
                iz5 iz5VarP = P(yn4Var);
                if (iz5VarP != null) {
                    try {
                        MediaCrypto mediaCrypto = new MediaCrypto(iz5VarP.a, iz5VarP.b);
                        this.T0 = mediaCrypto;
                        this.U0 = !iz5VarP.c && mediaCrypto.requiresSecureDecoderComponent(str2);
                    } catch (MediaCryptoException e) {
                        throw f(e, this.P0, false, 6006);
                    }
                } else if (this.R0.d() == null) {
                    return;
                }
            }
            if (iz5.d) {
                int state = this.R0.getState();
                if (state == 1) {
                    DrmSession$DrmSessionException drmSession$DrmSessionExceptionD = this.R0.d();
                    drmSession$DrmSessionExceptionD.getClass();
                    throw f(drmSession$DrmSessionExceptionD, this.P0, false, drmSession$DrmSessionExceptionD.a);
                }
                if (state != 4) {
                    return;
                }
            }
        }
        try {
            U(this.T0, this.U0);
        } catch (MediaCodecRenderer$DecoderInitializationException e2) {
            throw f(e2, this.P0, false, 4001);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x00cb  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00da  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00e7  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00ea  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x010c A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:68:0x004a A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void U(android.media.MediaCrypto r12, boolean r13) throws java.lang.Exception {
        /*
            Method dump skipped, instructions count: 285
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.w28.U(android.media.MediaCrypto, boolean):void");
    }

    public abstract void V(Exception exc);

    public abstract void W(long j, String str, long j2);

    public abstract void X(String str);

    /* JADX WARN: Code restructure failed: missing block: B:42:0x007f, code lost:
    
        if (r13 != false) goto L117;
     */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00b0  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x00e3  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public defpackage.p24 Y(defpackage.otf r13) {
        /*
            Method dump skipped, instructions count: 361
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.w28.Y(otf):p24");
    }

    public abstract void Z(vu5 vu5Var, MediaFormat mediaFormat);

    public void a0(long j) {
        while (true) {
            int i = this.S1;
            if (i == 0) {
                return;
            }
            long[] jArr = this.O0;
            if (j < jArr[0]) {
                return;
            }
            long[] jArr2 = this.M0;
            this.Q1 = jArr2[0];
            long[] jArr3 = this.N0;
            this.R1 = jArr3[0];
            int i2 = i - 1;
            this.S1 = i2;
            System.arraycopy(jArr2, 1, jArr2, 0, i2);
            System.arraycopy(jArr3, 1, jArr3, 0, this.S1);
            System.arraycopy(jArr, 1, jArr, 0, this.S1);
            b0();
        }
    }

    public abstract void b0();

    public abstract void c0(m24 m24Var);

    public final void d0() throws ExoPlaybackException, MediaCryptoException {
        int i = this.E1;
        if (i == 1) {
            J();
            return;
        }
        if (i == 2) {
            J();
            p0();
        } else if (i != 3) {
            this.L1 = true;
            h0();
        } else {
            g0();
            T();
        }
    }

    public abstract boolean e0(long j, long j2, i28 i28Var, ByteBuffer byteBuffer, int i, int i2, int i3, long j3, boolean z, boolean z2, vu5 vu5Var);

    public final boolean f0(int i) throws ExoPlaybackException, MediaCryptoException {
        otf otfVar = this.b;
        otfVar.w();
        m24 m24Var = this.F0;
        m24Var.v();
        int iV = v(otfVar, m24Var, i | 4);
        if (iV == -5) {
            Y(otfVar);
            return true;
        }
        if (iV != -4 || !m24Var.f(4)) {
            return false;
        }
        this.K1 = true;
        d0();
        return false;
    }

    public final void g0() {
        try {
            i28 i28Var = this.Y0;
            if (i28Var != null) {
                i28Var.release();
                this.P1.c++;
                X(this.f1.a);
            }
            this.Y0 = null;
            try {
                MediaCrypto mediaCrypto = this.T0;
                if (mediaCrypto != null) {
                    mediaCrypto.release();
                }
            } finally {
            }
        } catch (Throwable th) {
            this.Y0 = null;
            try {
                MediaCrypto mediaCrypto2 = this.T0;
                if (mediaCrypto2 != null) {
                    mediaCrypto2.release();
                }
                throw th;
            } finally {
            }
        }
    }

    public void h0() {
    }

    public void i0() {
        this.t1 = -1;
        this.G0.o = null;
        this.u1 = -1;
        this.v1 = null;
        this.s1 = -9223372036854775807L;
        this.G1 = false;
        this.F1 = false;
        this.o1 = false;
        this.p1 = false;
        this.w1 = false;
        this.x1 = false;
        this.K0.clear();
        this.I1 = -9223372036854775807L;
        this.J1 = -9223372036854775807L;
        xu0 xu0Var = this.r1;
        if (xu0Var != null) {
            xu0Var.b = 0L;
            xu0Var.c = 0L;
            xu0Var.a = false;
        }
        this.D1 = 0;
        this.E1 = 0;
        this.C1 = this.B1 ? 1 : 0;
    }

    public final void j0() {
        i0();
        this.O1 = null;
        this.r1 = null;
        this.d1 = null;
        this.f1 = null;
        this.Z0 = null;
        this.a1 = null;
        this.b1 = false;
        this.H1 = false;
        this.c1 = -1.0f;
        this.g1 = 0;
        this.h1 = false;
        this.i1 = false;
        this.j1 = false;
        this.k1 = false;
        this.l1 = false;
        this.m1 = false;
        this.n1 = false;
        this.q1 = false;
        this.B1 = false;
        this.C1 = 0;
        this.U0 = false;
    }

    public final void k0(yn4 yn4Var) {
        yn4 yn4Var2 = this.R0;
        if (yn4Var2 != yn4Var) {
            if (yn4Var != null) {
                yn4Var.g(null);
            }
            if (yn4Var2 != null) {
                yn4Var2.f(null);
            }
        }
        this.R0 = yn4Var;
    }

    public boolean l0(o28 o28Var) {
        return true;
    }

    @Override // defpackage.pi0
    public boolean m() {
        return this.L1;
    }

    public boolean m0(vu5 vu5Var) {
        return false;
    }

    @Override // defpackage.pi0
    public boolean n() {
        boolean zD;
        if (this.P0 == null) {
            return false;
        }
        if (l()) {
            zD = this.z0;
        } else {
            xjc xjcVar = this.Z;
            xjcVar.getClass();
            zD = xjcVar.d();
        }
        if (!zD) {
            if (!(this.u1 >= 0) && (this.s1 == -9223372036854775807L || SystemClock.elapsedRealtime() >= this.s1)) {
                return false;
            }
        }
        return true;
    }

    public abstract int n0(pv0 pv0Var, vu5 vu5Var);

    public final boolean o0(vu5 vu5Var) {
        if (mze.a >= 23 && this.Y0 != null && this.E1 != 3 && this.Y != 0) {
            float f = this.X0;
            vu5[] vu5VarArr = this.w0;
            vu5VarArr.getClass();
            float fN = N(f, vu5VarArr);
            float f2 = this.c1;
            if (f2 == fN) {
                return true;
            }
            if (fN == -1.0f) {
                if (this.F1) {
                    this.D1 = 1;
                    this.E1 = 3;
                    return false;
                }
                g0();
                T();
                return false;
            }
            if (f2 == -1.0f && fN <= this.E0) {
                return true;
            }
            Bundle bundle = new Bundle();
            bundle.putFloat("operating-rate", fN);
            this.Y0.setParameters(bundle);
            this.c1 = fN;
        }
        return true;
    }

    public final void p0() throws ExoPlaybackException, MediaCryptoException {
        try {
            this.T0.setMediaDrmSession(P(this.S0).b);
            k0(this.S0);
            this.D1 = 0;
            this.E1 = 0;
        } catch (MediaCryptoException e) {
            throw f(e, this.P0, false, 6006);
        }
    }

    @Override // defpackage.pi0
    public void q(long j, boolean z) {
        int i;
        this.K1 = false;
        this.L1 = false;
        this.N1 = false;
        if (this.y1) {
            this.I0.v();
            this.H0.v();
            this.z1 = false;
        } else if (K()) {
            T();
        }
        mje mjeVar = this.J0;
        synchronized (mjeVar) {
            i = mjeVar.e;
        }
        if (i > 0) {
            this.M1 = true;
        }
        this.J0.b();
        int i2 = this.S1;
        if (i2 != 0) {
            int i3 = i2 - 1;
            this.R1 = this.N0[i3];
            this.Q1 = this.M0[i3];
            this.S1 = 0;
        }
    }

    public final void q0(long j) {
        Object objD;
        Object objG;
        mje mjeVar = this.J0;
        synchronized (mjeVar) {
            objD = mjeVar.d(j, true);
        }
        vu5 vu5Var = (vu5) objD;
        if (vu5Var == null && this.b1) {
            mje mjeVar2 = this.J0;
            synchronized (mjeVar2) {
                objG = mjeVar2.e == 0 ? null : mjeVar2.g();
            }
            vu5Var = (vu5) objG;
        }
        if (vu5Var != null) {
            this.Q0 = vu5Var;
        } else if (!this.b1 || this.Q0 == null) {
            return;
        }
        Z(this.Q0, this.a1);
        this.b1 = false;
    }

    @Override // defpackage.pi0
    public final void u(vu5[] vu5VarArr, long j, long j2) {
        if (this.R1 == -9223372036854775807L) {
            swb.h(this.Q1 == -9223372036854775807L);
            this.Q1 = j;
            this.R1 = j2;
            return;
        }
        int i = this.S1;
        long[] jArr = this.N0;
        if (i == jArr.length) {
            long j3 = jArr[i - 1];
        } else {
            this.S1 = i + 1;
        }
        int i2 = this.S1 - 1;
        this.M0[i2] = j;
        jArr[i2] = j2;
        this.O0[i2] = this.I1;
    }

    @Override // defpackage.pi0
    public final void w(long j, long j2) throws ExoPlaybackException, MediaCryptoException {
        boolean z = false;
        if (this.N1) {
            this.N1 = false;
            d0();
        }
        ExoPlaybackException exoPlaybackException = this.O1;
        if (exoPlaybackException != null) {
            this.O1 = null;
            throw exoPlaybackException;
        }
        try {
            if (this.L1) {
                h0();
                return;
            }
            if (this.P0 != null || f0(2)) {
                T();
                if (this.y1) {
                    xs7.e("bypassRender");
                    while (C(j, j2)) {
                    }
                    xs7.l();
                } else if (this.Y0 != null) {
                    long jElapsedRealtime = SystemClock.elapsedRealtime();
                    xs7.e("drainAndFeed");
                    while (H(j, j2)) {
                        long j3 = this.V0;
                        if (!(j3 == -9223372036854775807L || SystemClock.elapsedRealtime() - jElapsedRealtime < j3)) {
                            break;
                        }
                    }
                    while (I()) {
                        long j4 = this.V0;
                        if (!(j4 == -9223372036854775807L || SystemClock.elapsedRealtime() - jElapsedRealtime < j4)) {
                            break;
                        }
                    }
                    xs7.l();
                } else {
                    l24 l24Var = this.P1;
                    int i = l24Var.e;
                    xjc xjcVar = this.Z;
                    xjcVar.getClass();
                    l24Var.e = i + xjcVar.e(j - this.x0);
                    f0(1);
                }
                synchronized (this.P1) {
                }
            }
        } catch (IllegalStateException e) {
            int i2 = mze.a;
            if (i2 < 21 || !(e instanceof MediaCodec.CodecException)) {
                StackTraceElement[] stackTrace = e.getStackTrace();
                if (stackTrace.length <= 0 || !stackTrace[0].getClassName().equals("android.media.MediaCodec")) {
                    throw e;
                }
            }
            V(e);
            if (i2 >= 21) {
                if (e instanceof MediaCodec.CodecException ? ((MediaCodec.CodecException) e).isRecoverable() : false) {
                    z = true;
                }
            }
            if (z) {
                g0();
            }
            throw f(E(e, this.f1), this.P0, z, 4003);
        }
    }

    @Override // defpackage.pi0
    public void z(float f, float f2) {
        this.W0 = f;
        this.X0 = f2;
        o0(this.Z0);
    }
}
