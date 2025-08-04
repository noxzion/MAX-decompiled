package defpackage;

import android.media.MediaCodec;
import android.media.MediaCrypto;
import android.media.MediaCryptoException;
import android.media.MediaFormat;
import android.os.Bundle;
import android.os.SystemClock;
import androidx.media3.decoder.DecoderInputBuffer$InsufficientCapacityException;
import androidx.media3.exoplayer.ExoPlaybackException;
import androidx.media3.exoplayer.mediacodec.MediaCodecDecoderException;
import androidx.media3.exoplayer.mediacodec.MediaCodecRenderer$DecoderInitializationException;
import androidx.media3.exoplayer.mediacodec.MediaCodecUtil$DecoderQueryException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/* loaded from: classes.dex */
public abstract class x28 extends qi0 {
    public static final byte[] T1 = {0, 0, 1, 103, 66, -64, 11, -38, 37, -112, 0, 0, 1, 104, -50, 15, 19, 32, 0, 0, 1, 101, -120, -124, 13, -50, 113, 24, -96, 0, 47, -65, 28, 49, -61, 39, 93, 120};
    public boolean A1;
    public boolean B1;
    public int C1;
    public int D1;
    public int E1;
    public boolean F1;
    public final h28 G0;
    public boolean G1;
    public final pv0 H0;
    public boolean H1;
    public final boolean I0;
    public long I1;
    public final float J0;
    public long J1;
    public final n24 K0;
    public boolean K1;
    public final n24 L0;
    public boolean L1;
    public final n24 M0;
    public boolean M1;
    public final zj0 N0;
    public boolean N1;
    public final MediaCodec.BufferInfo O0;
    public ExoPlaybackException O1;
    public final ArrayDeque P0;
    public l24 P1;
    public final hw9 Q0;
    public v28 Q1;
    public xu5 R0;
    public long R1;
    public xu5 S0;
    public boolean S1;
    public zn4 T0;
    public zn4 U0;
    public p45 V0;
    public MediaCrypto W0;
    public final long X0;
    public float Y0;
    public float Z0;
    public j28 a1;
    public xu5 b1;
    public MediaFormat c1;
    public boolean d1;
    public float e1;
    public ArrayDeque f1;
    public MediaCodecRenderer$DecoderInitializationException g1;
    public p28 h1;
    public int i1;
    public boolean j1;
    public boolean k1;
    public boolean l1;
    public boolean m1;
    public boolean n1;
    public boolean o1;
    public boolean p1;
    public boolean q1;
    public boolean r1;
    public long s1;
    public int t1;
    public int u1;
    public ByteBuffer v1;
    public boolean w1;
    public boolean x1;
    public boolean y1;
    public boolean z1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x28(int i, h28 h28Var, float f) {
        super(i);
        pv0 pv0Var = pv0.Z;
        this.G0 = h28Var;
        this.H0 = pv0Var;
        this.I0 = false;
        this.J0 = f;
        this.K0 = new n24(0);
        this.L0 = new n24(0);
        this.M0 = new n24(2);
        zj0 zj0Var = new zj0(2);
        zj0Var.B0 = 32;
        this.N0 = zj0Var;
        this.O0 = new MediaCodec.BufferInfo();
        this.Y0 = 1.0f;
        this.Z0 = 1.0f;
        this.X0 = -9223372036854775807L;
        this.P0 = new ArrayDeque();
        this.Q1 = v28.e;
        zj0Var.x(0);
        zj0Var.X.order(ByteOrder.nativeOrder());
        hw9 hw9Var = new hw9(0);
        hw9Var.o = k50.a;
        hw9Var.c = 0;
        hw9Var.b = 2;
        this.Q0 = hw9Var;
        this.e1 = -1.0f;
        this.i1 = 0;
        this.C1 = 0;
        this.t1 = -1;
        this.u1 = -1;
        this.s1 = -9223372036854775807L;
        this.I1 = -9223372036854775807L;
        this.J1 = -9223372036854775807L;
        this.R1 = -9223372036854775807L;
        this.D1 = 0;
        this.E1 = 0;
        this.P1 = new l24(1);
    }

    @Override // defpackage.qi0
    public void C(float f, float f2) throws ExoPlaybackException {
        this.Y0 = f;
        this.Z0 = f2;
        w0(this.b1);
    }

    @Override // defpackage.qi0
    public final int D(xu5 xu5Var) throws ExoPlaybackException {
        try {
            return v0(this.H0, xu5Var);
        } catch (MediaCodecUtil$DecoderQueryException e) {
            throw this.c(e, xu5Var);
        }
    }

    @Override // defpackage.qi0
    public final int E() {
        return 8;
    }

    /* JADX WARN: Code restructure failed: missing block: B:35:0x00b0, code lost:
    
        r7 = r1;
        r1 = r2;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:116:0x030c  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x0314  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x0324  */
    /* JADX WARN: Type inference failed for: r1v2, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r1v29 */
    /* JADX WARN: Type inference failed for: r1v8 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean F(long r27, long r29) throws androidx.media3.exoplayer.ExoPlaybackException {
        /*
            Method dump skipped, instructions count: 852
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.x28.F(long, long):boolean");
    }

    public abstract q24 G(p28 p28Var, xu5 xu5Var, xu5 xu5Var2);

    public MediaCodecDecoderException H(IllegalStateException illegalStateException, p28 p28Var) {
        return new MediaCodecDecoderException(illegalStateException, p28Var);
    }

    public final void J() {
        this.A1 = false;
        this.N0.v();
        this.M0.v();
        this.z1 = false;
        this.y1 = false;
        hw9 hw9Var = this.Q0;
        hw9Var.getClass();
        hw9Var.o = k50.a;
        hw9Var.c = 0;
        hw9Var.b = 2;
    }

    public final boolean K() throws MediaCryptoException, ExoPlaybackException {
        if (this.F1) {
            this.D1 = 1;
            if (this.k1 || this.m1) {
                this.E1 = 3;
                return false;
            }
            this.E1 = 2;
        } else {
            x0();
        }
        return true;
    }

    public final boolean L(long j, long j2) throws MediaCryptoException, ExoPlaybackException {
        boolean z;
        boolean z2;
        MediaCodec.BufferInfo bufferInfo;
        boolean zL0;
        ByteBuffer byteBuffer;
        int i;
        int i2;
        long j3;
        boolean z3;
        boolean z4;
        xu5 xu5Var;
        int iG;
        j28 j28Var = this.a1;
        j28Var.getClass();
        boolean z5 = this.u1 >= 0;
        MediaCodec.BufferInfo bufferInfo2 = this.O0;
        if (!z5) {
            if (this.n1 && this.G1) {
                try {
                    iG = j28Var.g(bufferInfo2);
                } catch (IllegalStateException unused) {
                    k0();
                    if (this.L1) {
                        n0();
                    }
                    return false;
                }
            } else {
                iG = j28Var.g(bufferInfo2);
            }
            if (iG < 0) {
                if (iG != -2) {
                    if (this.r1 && (this.K1 || this.D1 == 2)) {
                        k0();
                    }
                    return false;
                }
                this.H1 = true;
                j28 j28Var2 = this.a1;
                j28Var2.getClass();
                MediaFormat outputFormat = j28Var2.getOutputFormat();
                if (this.i1 != 0 && outputFormat.getInteger("width") == 32 && outputFormat.getInteger("height") == 32) {
                    this.q1 = true;
                } else {
                    this.c1 = outputFormat;
                    this.d1 = true;
                }
                return true;
            }
            if (this.q1) {
                this.q1 = false;
                j28Var.releaseOutputBuffer(iG, false);
                return true;
            }
            if (bufferInfo2.size == 0 && (bufferInfo2.flags & 4) != 0) {
                k0();
                return false;
            }
            this.u1 = iG;
            ByteBuffer outputBuffer = j28Var.getOutputBuffer(iG);
            this.v1 = outputBuffer;
            if (outputBuffer != null) {
                outputBuffer.position(bufferInfo2.offset);
                this.v1.limit(bufferInfo2.offset + bufferInfo2.size);
            }
            if (this.o1 && bufferInfo2.presentationTimeUs == 0 && (bufferInfo2.flags & 4) != 0 && this.I1 != -9223372036854775807L) {
                bufferInfo2.presentationTimeUs = this.J1;
            }
            long j4 = bufferInfo2.presentationTimeUs;
            this.w1 = j4 < this.A0;
            long j5 = this.J1;
            this.x1 = j5 != -9223372036854775807L && j5 <= j4;
            y0(j4);
        }
        if (this.n1 && this.G1) {
            try {
                byteBuffer = this.v1;
                i = this.u1;
                i2 = bufferInfo2.flags;
                j3 = bufferInfo2.presentationTimeUs;
                z3 = this.w1;
                z4 = this.x1;
                xu5Var = this.S0;
                xu5Var.getClass();
                z = true;
                z2 = false;
            } catch (IllegalStateException unused2) {
                z2 = false;
            }
            try {
                zL0 = l0(j, j2, j28Var, byteBuffer, i, i2, 1, j3, z3, z4, xu5Var);
                bufferInfo = bufferInfo2;
            } catch (IllegalStateException unused3) {
                k0();
                if (this.L1) {
                    n0();
                }
                return z2;
            }
        } else {
            z = true;
            z2 = false;
            ByteBuffer byteBuffer2 = this.v1;
            int i3 = this.u1;
            int i4 = bufferInfo2.flags;
            long j6 = bufferInfo2.presentationTimeUs;
            boolean z6 = this.w1;
            boolean z7 = this.x1;
            xu5 xu5Var2 = this.S0;
            xu5Var2.getClass();
            bufferInfo = bufferInfo2;
            zL0 = l0(j, j2, j28Var, byteBuffer2, i3, i4, 1, j6, z6, z7, xu5Var2);
        }
        if (zL0) {
            g0(bufferInfo.presentationTimeUs);
            boolean z8 = (bufferInfo.flags & 4) != 0 ? z : z2;
            this.u1 = -1;
            this.v1 = null;
            if (!z8) {
                return z;
            }
            k0();
        }
        return z2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [qi0, x28] */
    /* JADX WARN: Type inference failed for: r1v1, types: [qi0, x28] */
    /* JADX WARN: Type inference failed for: r1v3, types: [int] */
    public final boolean M() throws MediaCryptoException, ExoPlaybackException {
        ?? r1 = this;
        j28 j28Var = r1.a1;
        if (j28Var == null || r1.D1 == 2 || r1.K1) {
            return false;
        }
        int i = r1.t1;
        n24 n24Var = r1.L0;
        if (i < 0) {
            int iF = j28Var.f();
            r1.t1 = iF;
            if (iF < 0) {
                return false;
            }
            n24Var.X = j28Var.getInputBuffer(iF);
            n24Var.v();
        }
        if (r1.D1 == 1) {
            if (!r1.r1) {
                r1.G1 = true;
                j28Var.b(0L, r1.t1, 0, 4);
                r1.t1 = -1;
                n24Var.X = null;
            }
            r1.D1 = 2;
            return false;
        }
        if (r1.p1) {
            r1.p1 = false;
            ByteBuffer byteBuffer = n24Var.X;
            byteBuffer.getClass();
            byteBuffer.put(T1);
            j28Var.b(0L, r1.t1, 38, 0);
            r1.t1 = -1;
            n24Var.X = null;
            r1.F1 = true;
            return true;
        }
        if (r1.C1 == 1) {
            int i2 = 0;
            while (true) {
                xu5 xu5Var = r1.b1;
                xu5Var.getClass();
                if (i2 >= xu5Var.q.size()) {
                    break;
                }
                byte[] bArr = (byte[]) r1.b1.q.get(i2);
                ByteBuffer byteBuffer2 = n24Var.X;
                byteBuffer2.getClass();
                byteBuffer2.put(bArr);
                i2++;
            }
            r1.C1 = 2;
        }
        ByteBuffer byteBuffer3 = n24Var.X;
        byteBuffer3.getClass();
        int iPosition = byteBuffer3.position();
        qe4 qe4Var = r1.c;
        qe4Var.t();
        try {
            int iY = r1.y(qe4Var, n24Var, 0);
            if (iY == -3) {
                if (m()) {
                    r1.J1 = r1.I1;
                }
                return false;
            }
            if (iY == -5) {
                if (r1.C1 == 2) {
                    n24Var.v();
                    r1.C1 = 1;
                }
                r1.d0(qe4Var);
                return true;
            }
            if (n24Var.f(4)) {
                r1.J1 = r1.I1;
                if (r1.C1 == 2) {
                    n24Var.v();
                    r1.C1 = 1;
                }
                r1.K1 = true;
                if (!r1.F1) {
                    k0();
                    return false;
                }
                try {
                    if (!r1.r1) {
                        r1.G1 = true;
                        j28Var.b(0L, r1.t1, 0, 4);
                        r1.t1 = -1;
                        n24Var.X = null;
                    }
                    return false;
                } catch (MediaCodec.CryptoException e) {
                    throw r1.g(e, r1.R0, false, oze.x(e.getErrorCode()));
                }
            }
            if (!r1.F1 && !n24Var.f(1)) {
                n24Var.v();
                if (r1.C1 == 2) {
                    r1.C1 = 1;
                }
                return true;
            }
            boolean zF = n24Var.f(1073741824);
            if (zF) {
                nw3 nw3Var = n24Var.o;
                if (iPosition == 0) {
                    nw3Var.getClass();
                } else {
                    if (((int[]) nw3Var.d) == null) {
                        int[] iArr = new int[1];
                        nw3Var.d = iArr;
                        ((MediaCodec.CryptoInfo) nw3Var.i).numBytesOfClearData = iArr;
                    }
                    int[] iArr2 = (int[]) nw3Var.d;
                    iArr2[0] = iArr2[0] + iPosition;
                }
            }
            if (r1.j1 && !zF) {
                ByteBuffer byteBuffer4 = n24Var.X;
                byteBuffer4.getClass();
                int iPosition2 = byteBuffer4.position();
                int i3 = 0;
                int i4 = 0;
                while (true) {
                    int i5 = i3 + 1;
                    if (i5 >= iPosition2) {
                        byteBuffer4.clear();
                        break;
                    }
                    int i6 = byteBuffer4.get(i3) & 255;
                    if (i4 == 3) {
                        if (i6 == 1 && (byteBuffer4.get(i5) & 31) == 7) {
                            ByteBuffer byteBufferDuplicate = byteBuffer4.duplicate();
                            byteBufferDuplicate.position(i3 - 3);
                            byteBufferDuplicate.limit(iPosition2);
                            byteBuffer4.position(0);
                            byteBuffer4.put(byteBufferDuplicate);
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
                ByteBuffer byteBuffer5 = n24Var.X;
                byteBuffer5.getClass();
                if (byteBuffer5.position() == 0) {
                    return true;
                }
                r1.j1 = false;
            }
            long j = n24Var.Z;
            if (r1.M1) {
                ArrayDeque arrayDeque = r1.P0;
                if (arrayDeque.isEmpty()) {
                    mje mjeVar = r1.Q1.d;
                    xu5 xu5Var2 = r1.R0;
                    xu5Var2.getClass();
                    mjeVar.a(j, xu5Var2);
                } else {
                    mje mjeVar2 = ((v28) arrayDeque.peekLast()).d;
                    xu5 xu5Var3 = r1.R0;
                    xu5Var3.getClass();
                    mjeVar2.a(j, xu5Var3);
                }
                r1.M1 = false;
            }
            r1.I1 = Math.max(r1.I1, j);
            if (m() || n24Var.f(536870912)) {
                r1.J1 = r1.I1;
            }
            n24Var.y();
            if (n24Var.f(268435456)) {
                r1.V(n24Var);
            }
            r1.i0(n24Var);
            int iQ = r1.Q(n24Var);
            try {
                if (zF) {
                    j28Var.i(r1.t1, n24Var.o, j, iQ);
                } else {
                    int i7 = r1.t1;
                    ByteBuffer byteBuffer6 = n24Var.X;
                    byteBuffer6.getClass();
                    j28Var.b(j, i7, byteBuffer6.limit(), iQ);
                }
                r1.t1 = -1;
                n24Var.X = null;
                r1.F1 = true;
                r1.C1 = 0;
                l24 l24Var = r1.P1;
                r1 = l24Var.d + 1;
                l24Var.d = r1;
                return true;
            } catch (MediaCodec.CryptoException e2) {
                throw r1.g(e2, r1.R0, false, oze.x(e2.getErrorCode()));
            }
        } catch (DecoderInputBuffer$InsufficientCapacityException e3) {
            r1.a0(e3);
            r1.m0(0);
            N();
            return true;
        }
    }

    public final void N() {
        try {
            j28 j28Var = this.a1;
            oyb.l(j28Var);
            j28Var.flush();
        } finally {
            p0();
        }
    }

    public final boolean O() throws MediaCryptoException {
        if (this.a1 == null) {
            return false;
        }
        int i = this.E1;
        if (i == 3 || this.k1 || ((this.l1 && !this.H1) || (this.m1 && this.G1))) {
            n0();
            return true;
        }
        if (i == 2) {
            int i2 = oze.a;
            oyb.k(i2 >= 23);
            if (i2 >= 23) {
                try {
                    x0();
                } catch (ExoPlaybackException e) {
                    ez3.k0("Failed to update the DRM session, releasing the codec instead.", e);
                    n0();
                    return true;
                }
            }
        }
        N();
        return false;
    }

    public final List P(boolean z) {
        xu5 xu5Var = this.R0;
        xu5Var.getClass();
        pv0 pv0Var = this.H0;
        ArrayList arrayListT = T(pv0Var, xu5Var, z);
        if (arrayListT.isEmpty() && z) {
            arrayListT = T(pv0Var, xu5Var, false);
            if (!arrayListT.isEmpty()) {
                ez3.j0("Drm session requires secure decoder for " + xu5Var.n + ", but no secure decoder available. Trying to proceed with " + arrayListT + ".");
            }
        }
        return arrayListT;
    }

    public int Q(n24 n24Var) {
        return 0;
    }

    public boolean R() {
        return false;
    }

    public abstract float S(float f, xu5[] xu5VarArr);

    public abstract ArrayList T(pv0 pv0Var, xu5 xu5Var, boolean z);

    public abstract f28 U(p28 p28Var, xu5 xu5Var, MediaCrypto mediaCrypto, float f);

    public abstract void V(n24 n24Var);

    /* JADX WARN: Removed duplicated region for block: B:115:0x01f0  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00dd  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0115  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0194  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void W(defpackage.p28 r17, android.media.MediaCrypto r18) {
        /*
            Method dump skipped, instructions count: 641
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.x28.W(p28, android.media.MediaCrypto):void");
    }

    public final boolean X(long j, long j2) {
        xu5 xu5Var;
        return j2 < j && ((xu5Var = this.S0) == null || !Objects.equals(xu5Var.n, "audio/opus") || j - j2 > 80000);
    }

    /* JADX WARN: Removed duplicated region for block: B:44:0x0089  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00b2 A[Catch: MediaCodecRenderer$DecoderInitializationException -> 0x00bc, TryCatch #1 {MediaCodecRenderer$DecoderInitializationException -> 0x00bc, blocks: (B:56:0x00ae, B:58:0x00b2, B:64:0x00bf), top: B:76:0x00ae }] */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00be  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void Y() throws androidx.media3.exoplayer.ExoPlaybackException {
        /*
            Method dump skipped, instructions count: 219
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.x28.Y():void");
    }

    public final void Z(MediaCrypto mediaCrypto, boolean z) throws MediaCodecRenderer$DecoderInitializationException {
        String diagnosticInfo;
        xu5 xu5Var = this.R0;
        xu5Var.getClass();
        if (this.f1 == null) {
            try {
                List listP = P(z);
                ArrayDeque arrayDeque = new ArrayDeque();
                this.f1 = arrayDeque;
                if (this.I0) {
                    arrayDeque.addAll(listP);
                } else if (!listP.isEmpty()) {
                    this.f1.add((p28) listP.get(0));
                }
                this.g1 = null;
            } catch (MediaCodecUtil$DecoderQueryException e) {
                throw new MediaCodecRenderer$DecoderInitializationException(xu5Var, e, z, -49998);
            }
        }
        if (this.f1.isEmpty()) {
            throw new MediaCodecRenderer$DecoderInitializationException(xu5Var, null, z, -49999);
        }
        ArrayDeque arrayDeque2 = this.f1;
        arrayDeque2.getClass();
        while (this.a1 == null) {
            p28 p28Var = (p28) arrayDeque2.peekFirst();
            p28Var.getClass();
            if (!t0(p28Var)) {
                return;
            }
            try {
                W(p28Var, mediaCrypto);
            } catch (Exception e2) {
                ez3.k0("Failed to initialize decoder: " + p28Var, e2);
                arrayDeque2.removeFirst();
                String str = "Decoder init failed: " + p28Var.a + ", " + xu5Var;
                if (oze.a >= 21) {
                    diagnosticInfo = e2 instanceof MediaCodec.CodecException ? ((MediaCodec.CodecException) e2).getDiagnosticInfo() : null;
                } else {
                    diagnosticInfo = null;
                }
                MediaCodecRenderer$DecoderInitializationException mediaCodecRenderer$DecoderInitializationException = new MediaCodecRenderer$DecoderInitializationException(str, e2, xu5Var.n, z, p28Var, diagnosticInfo);
                a0(mediaCodecRenderer$DecoderInitializationException);
                MediaCodecRenderer$DecoderInitializationException mediaCodecRenderer$DecoderInitializationException2 = this.g1;
                if (mediaCodecRenderer$DecoderInitializationException2 == null) {
                    this.g1 = mediaCodecRenderer$DecoderInitializationException;
                } else {
                    this.g1 = new MediaCodecRenderer$DecoderInitializationException(mediaCodecRenderer$DecoderInitializationException2.getMessage(), mediaCodecRenderer$DecoderInitializationException2.getCause(), mediaCodecRenderer$DecoderInitializationException2.a, mediaCodecRenderer$DecoderInitializationException2.b, mediaCodecRenderer$DecoderInitializationException2.c, mediaCodecRenderer$DecoderInitializationException2.o);
                }
                if (arrayDeque2.isEmpty()) {
                    throw this.g1;
                }
            }
        }
        this.f1 = null;
    }

    public abstract void a0(Exception exc);

    public abstract void b0(long j, String str, long j2);

    public abstract void c0(String str);

    /* JADX WARN: Code restructure failed: missing block: B:56:0x00cf, code lost:
    
        if (r4.c(r3) != false) goto L131;
     */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0100  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public defpackage.q24 d0(defpackage.qe4 r13) throws androidx.media3.exoplayer.ExoPlaybackException {
        /*
            Method dump skipped, instructions count: 438
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.x28.d0(qe4):q24");
    }

    public abstract void e0(xu5 xu5Var, MediaFormat mediaFormat);

    public void f0() {
    }

    public void g0(long j) {
        this.R1 = j;
        while (true) {
            ArrayDeque arrayDeque = this.P0;
            if (arrayDeque.isEmpty() || j < ((v28) arrayDeque.peek()).a) {
                return;
            }
            v28 v28Var = (v28) arrayDeque.poll();
            v28Var.getClass();
            s0(v28Var);
            h0();
        }
    }

    public abstract void h0();

    public void i0(n24 n24Var) {
    }

    public void j0(xu5 xu5Var) {
    }

    public final void k0() throws MediaCryptoException, ExoPlaybackException {
        int i = this.E1;
        if (i == 1) {
            N();
            return;
        }
        if (i == 2) {
            N();
            x0();
        } else if (i != 3) {
            this.L1 = true;
            o0();
        } else {
            n0();
            Y();
        }
    }

    public abstract boolean l0(long j, long j2, j28 j28Var, ByteBuffer byteBuffer, int i, int i2, int i3, long j3, boolean z, boolean z2, xu5 xu5Var);

    public final boolean m0(int i) throws MediaCryptoException, ExoPlaybackException {
        qe4 qe4Var = this.c;
        qe4Var.t();
        n24 n24Var = this.K0;
        n24Var.v();
        int iY = y(qe4Var, n24Var, i | 4);
        if (iY == -5) {
            d0(qe4Var);
            return true;
        }
        if (iY != -4 || !n24Var.f(4)) {
            return false;
        }
        this.K1 = true;
        k0();
        return false;
    }

    public final void n0() {
        try {
            j28 j28Var = this.a1;
            if (j28Var != null) {
                j28Var.release();
                this.P1.c++;
                p28 p28Var = this.h1;
                p28Var.getClass();
                c0(p28Var.a);
            }
            this.a1 = null;
            try {
                MediaCrypto mediaCrypto = this.W0;
                if (mediaCrypto != null) {
                    mediaCrypto.release();
                }
            } finally {
            }
        } catch (Throwable th) {
            this.a1 = null;
            try {
                MediaCrypto mediaCrypto2 = this.W0;
                if (mediaCrypto2 != null) {
                    mediaCrypto2.release();
                }
                throw th;
            } finally {
            }
        }
    }

    public void o0() {
    }

    @Override // defpackage.qi0
    public boolean p() {
        boolean zD;
        if (this.R0 == null) {
            return false;
        }
        if (m()) {
            zD = this.C0;
        } else {
            yjc yjcVar = this.x0;
            yjcVar.getClass();
            zD = yjcVar.d();
        }
        if (!zD) {
            if (!(this.u1 >= 0)) {
                if (this.s1 == -9223372036854775807L) {
                    return false;
                }
                this.Z.getClass();
                if (SystemClock.elapsedRealtime() >= this.s1) {
                    return false;
                }
            }
        }
        return true;
    }

    public void p0() {
        this.t1 = -1;
        this.L0.X = null;
        this.u1 = -1;
        this.v1 = null;
        this.s1 = -9223372036854775807L;
        this.G1 = false;
        this.F1 = false;
        this.p1 = false;
        this.q1 = false;
        this.w1 = false;
        this.x1 = false;
        this.I1 = -9223372036854775807L;
        this.J1 = -9223372036854775807L;
        this.R1 = -9223372036854775807L;
        this.D1 = 0;
        this.E1 = 0;
        this.C1 = this.B1 ? 1 : 0;
    }

    @Override // defpackage.qi0
    public void q() throws MediaCryptoException {
        this.R0 = null;
        s0(v28.e);
        this.P0.clear();
        O();
    }

    public final void q0() {
        p0();
        this.O1 = null;
        this.f1 = null;
        this.h1 = null;
        this.b1 = null;
        this.c1 = null;
        this.d1 = false;
        this.H1 = false;
        this.e1 = -1.0f;
        this.i1 = 0;
        this.j1 = false;
        this.k1 = false;
        this.l1 = false;
        this.m1 = false;
        this.n1 = false;
        this.o1 = false;
        this.r1 = false;
        this.B1 = false;
        this.C1 = 0;
    }

    public final void r0(zn4 zn4Var) {
        zn4 zn4Var2 = this.T0;
        if (zn4Var2 != zn4Var) {
            if (zn4Var != null) {
                zn4Var.g(null);
            }
            if (zn4Var2 != null) {
                zn4Var2.f(null);
            }
        }
        this.T0 = zn4Var;
    }

    @Override // defpackage.qi0
    public void s(long j, boolean z) throws ExoPlaybackException {
        this.K1 = false;
        this.L1 = false;
        this.N1 = false;
        if (this.y1) {
            this.N0.v();
            this.M0.v();
            this.z1 = false;
            hw9 hw9Var = this.Q0;
            hw9Var.getClass();
            hw9Var.o = k50.a;
            hw9Var.c = 0;
            hw9Var.b = 2;
        } else if (O()) {
            Y();
        }
        if (this.Q1.d.h() > 0) {
            this.M1 = true;
        }
        this.Q1.d.b();
        this.P0.clear();
    }

    public final void s0(v28 v28Var) {
        this.Q1 = v28Var;
        if (v28Var.c != -9223372036854775807L) {
            this.S1 = true;
            f0();
        }
    }

    public boolean t0(p28 p28Var) {
        return true;
    }

    public boolean u0(xu5 xu5Var) {
        return false;
    }

    public abstract int v0(pv0 pv0Var, xu5 xu5Var);

    public final boolean w0(xu5 xu5Var) throws ExoPlaybackException {
        if (oze.a >= 23 && this.a1 != null && this.E1 != 3 && this.w0 != 0) {
            float f = this.Z0;
            xu5Var.getClass();
            xu5[] xu5VarArr = this.y0;
            xu5VarArr.getClass();
            float fS = S(f, xu5VarArr);
            float f2 = this.e1;
            if (f2 == fS) {
                return true;
            }
            if (fS == -1.0f) {
                if (this.F1) {
                    this.D1 = 1;
                    this.E1 = 3;
                    return false;
                }
                n0();
                Y();
                return false;
            }
            if (f2 == -1.0f && fS <= this.J0) {
                return true;
            }
            Bundle bundle = new Bundle();
            bundle.putFloat("operating-rate", fS);
            j28 j28Var = this.a1;
            j28Var.getClass();
            j28Var.setParameters(bundle);
            this.e1 = fS;
        }
        return true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x0036, code lost:
    
        if (r7 >= r5) goto L13;
     */
    @Override // defpackage.qi0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void x(defpackage.xu5[] r13, long r14, long r16) {
        /*
            r12 = this;
            r0 = r12
            v28 r1 = r0.Q1
            long r1 = r1.c
            r3 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            int r1 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r1 != 0) goto L20
            v28 r1 = new v28
            r6 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            r5 = r1
            r8 = r14
            r10 = r16
            r5.<init>(r6, r8, r10)
            r12.s0(r1)
            goto L63
        L20:
            java.util.ArrayDeque r1 = r0.P0
            boolean r2 = r1.isEmpty()
            if (r2 == 0) goto L55
            long r5 = r0.I1
            int r2 = (r5 > r3 ? 1 : (r5 == r3 ? 0 : -1))
            if (r2 == 0) goto L38
            long r7 = r0.R1
            int r2 = (r7 > r3 ? 1 : (r7 == r3 ? 0 : -1))
            if (r2 == 0) goto L55
            int r2 = (r7 > r5 ? 1 : (r7 == r5 ? 0 : -1))
            if (r2 < 0) goto L55
        L38:
            v28 r1 = new v28
            r6 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            r5 = r1
            r8 = r14
            r10 = r16
            r5.<init>(r6, r8, r10)
            r12.s0(r1)
            v28 r1 = r0.Q1
            long r1 = r1.c
            int r1 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r1 == 0) goto L63
            r12.h0()
            goto L63
        L55:
            v28 r9 = new v28
            long r3 = r0.I1
            r2 = r9
            r5 = r14
            r7 = r16
            r2.<init>(r3, r5, r7)
            r1.add(r9)
        L63:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.x28.x(xu5[], long, long):void");
    }

    public final void x0() throws MediaCryptoException, ExoPlaybackException {
        zn4 zn4Var = this.U0;
        zn4Var.getClass();
        mw3 mw3VarE = zn4Var.e();
        if (mw3VarE instanceof jz5) {
            try {
                MediaCrypto mediaCrypto = this.W0;
                mediaCrypto.getClass();
                mediaCrypto.setMediaDrmSession(((jz5) mw3VarE).b);
            } catch (MediaCryptoException e) {
                throw g(e, this.R0, false, 6006);
            }
        }
        r0(this.U0);
        this.D1 = 0;
        this.E1 = 0;
    }

    public final void y0(long j) {
        xu5 xu5Var = (xu5) this.Q1.d.f(j);
        if (xu5Var == null && this.S1 && this.c1 != null) {
            xu5Var = (xu5) this.Q1.d.e();
        }
        if (xu5Var != null) {
            this.S0 = xu5Var;
        } else if (!this.d1 || this.S0 == null) {
            return;
        }
        xu5 xu5Var2 = this.S0;
        xu5Var2.getClass();
        e0(xu5Var2, this.c1);
        this.d1 = false;
        this.S1 = false;
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x0075 A[LOOP:1: B:29:0x0050->B:39:0x0075, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0096 A[LOOP:2: B:40:0x0076->B:50:0x0096, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0076 A[EDGE_INSN: B:87:0x0076->B:91:? BREAK  A[LOOP:1: B:29:0x0050->B:39:0x0075], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0097 A[EDGE_INSN: B:89:0x0097->B:51:0x0097 BREAK  A[LOOP:2: B:40:0x0076->B:50:0x0096], SYNTHETIC] */
    @Override // defpackage.qi0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void z(long r12, long r14) throws android.media.MediaCryptoException, androidx.media3.exoplayer.ExoPlaybackException {
        /*
            Method dump skipped, instructions count: 269
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.x28.z(long, long):void");
    }
}
