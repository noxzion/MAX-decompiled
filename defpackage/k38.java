package defpackage;

import android.content.Context;
import android.graphics.Point;
import android.media.MediaCodecInfo;
import android.media.MediaCrypto;
import android.media.MediaCryptoException;
import android.media.MediaFormat;
import android.os.Bundle;
import android.os.Handler;
import android.os.SystemClock;
import android.os.Trace;
import android.util.Pair;
import android.util.SparseArray;
import android.view.Surface;
import androidx.media3.exoplayer.ExoPlaybackException;
import androidx.media3.exoplayer.mediacodec.MediaCodecDecoderException;
import androidx.media3.exoplayer.mediacodec.MediaCodecUtil$DecoderQueryException;
import androidx.media3.exoplayer.video.MediaCodecVideoDecoderException;
import androidx.media3.exoplayer.video.VideoSink$VideoSinkException;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.List;
import org.apache.commons.logging.LogFactory;

/* loaded from: classes.dex */
public final class k38 extends x28 {
    public static final int[] A2 = {1920, 1600, 1440, 1280, 960, 854, 640, 540, 480};
    public static boolean B2;
    public static boolean C2;
    public final Context U1;
    public final boolean V1;
    public final v4b W1;
    public final int X1;
    public final boolean Y1;
    public final n4f Z1;
    public final p7 a2;
    public x3 b2;
    public boolean c2;
    public boolean d2;
    public h93 e2;
    public boolean f2;
    public List g2;
    public Surface h2;
    public ixa i2;
    public gjd j2;
    public boolean k2;
    public int l2;
    public long m2;
    public int n2;
    public int o2;
    public int p2;
    public long q2;
    public int r2;
    public long s2;
    public r8f t2;
    public r8f u2;
    public int v2;
    public boolean w2;
    public int x2;
    public i38 y2;
    public j45 z2;

    public k38(Context context, h28 h28Var, Handler handler, h45 h45Var) {
        super(2, h28Var, 30.0f);
        Context applicationContext = context.getApplicationContext();
        this.U1 = applicationContext;
        this.X1 = 50;
        this.W1 = new v4b(handler, 13, h45Var);
        this.V1 = true;
        this.Z1 = new n4f(applicationContext, this);
        this.a2 = new p7(10);
        this.Y1 = "NVIDIA".equals(oze.c);
        this.j2 = gjd.c;
        this.l2 = 1;
        this.t2 = r8f.e;
        this.x2 = 0;
        this.u2 = null;
        this.v2 = -1000;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0040  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static int A0(defpackage.p28 r11, defpackage.xu5 r12) {
        /*
            Method dump skipped, instructions count: 266
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.k38.A0(p28, xu5):int");
    }

    public static List B0(Context context, pv0 pv0Var, xu5 xu5Var, boolean z, boolean z2) {
        List listE;
        String str = xu5Var.n;
        if (str == null) {
            return e8c.X;
        }
        if (oze.a >= 26 && "video/dolby-vision".equals(str) && !h38.a(context)) {
            String strB = g38.b(xu5Var);
            if (strB == null) {
                listE = e8c.X;
            } else {
                pv0Var.getClass();
                listE = g38.e(strB, z, z2);
            }
            if (!listE.isEmpty()) {
                return listE;
            }
        }
        return g38.g(pv0Var, xu5Var, z, z2);
    }

    public static int C0(p28 p28Var, xu5 xu5Var) {
        if (xu5Var.o == -1) {
            return A0(p28Var, xu5Var);
        }
        List list = xu5Var.q;
        int size = list.size();
        int length = 0;
        for (int i = 0; i < size; i++) {
            length += ((byte[]) list.get(i)).length;
        }
        return xu5Var.o + length;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0031  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x008f A[FALL_THROUGH] */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0092  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00ab  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0123  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static boolean z0(java.lang.String r17) {
        /*
            Method dump skipped, instructions count: 3206
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.k38.z0(java.lang.String):boolean");
    }

    @Override // defpackage.x28, defpackage.qi0
    public final void C(float f, float f2) throws ExoPlaybackException {
        super.C(f, f2);
        h93 h93Var = this.e2;
        if (h93Var == null) {
            n4f n4fVar = this.Z1;
            if (f == n4fVar.k) {
                return;
            }
            n4fVar.k = f;
            u4f u4fVar = n4fVar.b;
            u4fVar.g = f;
            u4fVar.k = 0L;
            u4fVar.n = -1L;
            u4fVar.l = -1L;
            u4fVar.d(false);
            return;
        }
        v4f v4fVar = h93Var.q.o;
        v4fVar.getClass();
        oyb.d(f > 0.0f);
        n4f n4fVar2 = v4fVar.b;
        if (f == n4fVar2.k) {
            return;
        }
        n4fVar2.k = f;
        u4f u4fVar2 = n4fVar2.b;
        u4fVar2.g = f;
        u4fVar2.k = 0L;
        u4fVar2.n = -1L;
        u4fVar2.l = -1L;
        u4fVar2.d(false);
    }

    public final void D0() {
        if (this.n2 > 0) {
            this.Z.getClass();
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            long j = jElapsedRealtime - this.m2;
            int i = this.n2;
            v4b v4bVar = this.W1;
            Handler handler = (Handler) v4bVar.b;
            if (handler != null) {
                handler.post(new g8f(v4bVar, i, j, 1));
            }
            this.n2 = 0;
            this.m2 = jElapsedRealtime;
        }
    }

    public final void E0(r8f r8fVar) {
        if (r8fVar.equals(r8f.e) || r8fVar.equals(this.u2)) {
            return;
        }
        this.u2 = r8fVar;
        this.W1.o(r8fVar);
    }

    public final void F0() {
        int i;
        j28 j28Var;
        if (!this.w2 || (i = oze.a) < 23 || (j28Var = this.a1) == null) {
            return;
        }
        this.y2 = new i38(this, j28Var);
        if (i >= 33) {
            Bundle bundle = new Bundle();
            bundle.putInt("tunnel-peek", 1);
            j28Var.setParameters(bundle);
        }
    }

    @Override // defpackage.x28
    public final q24 G(p28 p28Var, xu5 xu5Var, xu5 xu5Var2) {
        q24 q24VarB = p28Var.b(xu5Var, xu5Var2);
        x3 x3Var = this.b2;
        x3Var.getClass();
        int i = xu5Var2.t;
        int i2 = x3Var.a;
        int i3 = q24VarB.e;
        if (i > i2 || xu5Var2.u > x3Var.b) {
            i3 |= 256;
        }
        if (C0(p28Var, xu5Var2) > x3Var.c) {
            i3 |= 64;
        }
        int i4 = i3;
        return new q24(p28Var.a, xu5Var, xu5Var2, i4 != 0 ? 0 : q24VarB.d, i4);
    }

    public final void G0() {
        Surface surface = this.h2;
        ixa ixaVar = this.i2;
        if (surface == ixaVar) {
            this.h2 = null;
        }
        if (ixaVar != null) {
            ixaVar.release();
            this.i2 = null;
        }
    }

    @Override // defpackage.x28
    public final MediaCodecDecoderException H(IllegalStateException illegalStateException, p28 p28Var) {
        Surface surface = this.h2;
        MediaCodecVideoDecoderException mediaCodecVideoDecoderException = new MediaCodecVideoDecoderException(illegalStateException, p28Var);
        System.identityHashCode(surface);
        if (surface != null) {
            surface.isValid();
        }
        return mediaCodecVideoDecoderException;
    }

    public final void H0(j28 j28Var, int i) {
        Surface surface;
        Trace.beginSection("releaseOutputBuffer");
        j28Var.releaseOutputBuffer(i, true);
        Trace.endSection();
        this.P1.f++;
        this.o2 = 0;
        if (this.e2 == null) {
            E0(this.t2);
            n4f n4fVar = this.Z1;
            boolean z = n4fVar.e != 3;
            n4fVar.e = 3;
            n4fVar.l.getClass();
            n4fVar.g = oze.S(SystemClock.elapsedRealtime());
            if (!z || (surface = this.h2) == null) {
                return;
            }
            v4b v4bVar = this.W1;
            Handler handler = (Handler) v4bVar.b;
            if (handler != null) {
                handler.post(new v82(v4bVar, surface, SystemClock.elapsedRealtime(), 8));
            }
            this.k2 = true;
        }
    }

    public final void I0(j28 j28Var, int i, long j) {
        Surface surface;
        Trace.beginSection("releaseOutputBuffer");
        j28Var.d(i, j);
        Trace.endSection();
        this.P1.f++;
        this.o2 = 0;
        if (this.e2 == null) {
            E0(this.t2);
            n4f n4fVar = this.Z1;
            boolean z = n4fVar.e != 3;
            n4fVar.e = 3;
            n4fVar.l.getClass();
            n4fVar.g = oze.S(SystemClock.elapsedRealtime());
            if (!z || (surface = this.h2) == null) {
                return;
            }
            v4b v4bVar = this.W1;
            Handler handler = (Handler) v4bVar.b;
            if (handler != null) {
                handler.post(new v82(v4bVar, surface, SystemClock.elapsedRealtime(), 8));
            }
            this.k2 = true;
        }
    }

    public final boolean J0(p28 p28Var) {
        return oze.a >= 23 && !this.w2 && !z0(p28Var.a) && (!p28Var.f || ixa.a(this.U1));
    }

    public final void K0(j28 j28Var, int i) {
        Trace.beginSection("skipVideoBuffer");
        j28Var.releaseOutputBuffer(i, false);
        Trace.endSection();
        this.P1.g++;
    }

    public final void L0(int i, int i2) {
        l24 l24Var = this.P1;
        l24Var.i += i;
        int i3 = i + i2;
        l24Var.h += i3;
        this.n2 += i3;
        int i4 = this.o2 + i3;
        this.o2 = i4;
        l24Var.j = Math.max(i4, l24Var.j);
        int i5 = this.X1;
        if (i5 <= 0 || this.n2 < i5) {
            return;
        }
        D0();
    }

    public final void M0(long j) {
        l24 l24Var = this.P1;
        l24Var.l += j;
        l24Var.m++;
        this.q2 += j;
        this.r2++;
    }

    @Override // defpackage.x28
    public final int Q(n24 n24Var) {
        return (oze.a < 34 || !this.w2 || n24Var.Z >= this.A0) ? 0 : 32;
    }

    @Override // defpackage.x28
    public final boolean R() {
        return this.w2 && oze.a < 23;
    }

    @Override // defpackage.x28
    public final float S(float f, xu5[] xu5VarArr) {
        float fMax = -1.0f;
        for (xu5 xu5Var : xu5VarArr) {
            float f2 = xu5Var.v;
            if (f2 != -1.0f) {
                fMax = Math.max(fMax, f2);
            }
        }
        if (fMax == -1.0f) {
            return -1.0f;
        }
        return fMax * f;
    }

    @Override // defpackage.x28
    public final ArrayList T(pv0 pv0Var, xu5 xu5Var, boolean z) {
        return g38.h(xu5Var, B0(this.U1, pv0Var, xu5Var, z, this.w2));
    }

    @Override // defpackage.x28
    public final f28 U(p28 p28Var, xu5 xu5Var, MediaCrypto mediaCrypto, float f) {
        boolean z;
        z23 z23Var;
        x3 x3Var;
        Point point;
        float f2;
        MediaCodecInfo.VideoCapabilities videoCapabilities;
        boolean z2;
        int i;
        char c;
        boolean z3;
        Surface surfaceJ;
        Pair pairD;
        int iA0;
        ixa ixaVar = this.i2;
        boolean z4 = p28Var.f;
        if (ixaVar != null && ixaVar.a != z4) {
            G0();
        }
        xu5[] xu5VarArr = this.y0;
        xu5VarArr.getClass();
        int iMax = xu5Var.t;
        int iC0 = C0(p28Var, xu5Var);
        int length = xu5VarArr.length;
        float f3 = xu5Var.v;
        int i2 = xu5Var.t;
        z23 z23Var2 = xu5Var.A;
        int i3 = xu5Var.u;
        if (length == 1) {
            if (iC0 != -1 && (iA0 = A0(p28Var, xu5Var)) != -1) {
                iC0 = Math.min((int) (iC0 * 1.5f), iA0);
            }
            x3Var = new x3(iMax, i3, iC0);
            z = z4;
            z23Var = z23Var2;
        } else {
            int length2 = xu5VarArr.length;
            int iMax2 = i3;
            int i4 = 0;
            boolean z5 = false;
            while (i4 < length2) {
                xu5 xu5Var2 = xu5VarArr[i4];
                xu5[] xu5VarArr2 = xu5VarArr;
                if (z23Var2 != null && xu5Var2.A == null) {
                    uu5 uu5VarA = xu5Var2.a();
                    uu5VarA.z = z23Var2;
                    xu5Var2 = new xu5(uu5VarA);
                }
                if (p28Var.b(xu5Var, xu5Var2).d != 0) {
                    int i5 = xu5Var2.u;
                    i = length2;
                    int i6 = xu5Var2.t;
                    z2 = z4;
                    c = 65535;
                    z5 |= i6 == -1 || i5 == -1;
                    iMax = Math.max(iMax, i6);
                    iMax2 = Math.max(iMax2, i5);
                    iC0 = Math.max(iC0, C0(p28Var, xu5Var2));
                } else {
                    z2 = z4;
                    i = length2;
                    c = 65535;
                }
                i4++;
                xu5VarArr = xu5VarArr2;
                length2 = i;
                z4 = z2;
            }
            z = z4;
            if (z5) {
                ez3.j0("Resolutions unknown. Codec max resolution: " + iMax + "x" + iMax2);
                boolean z6 = i3 > i2;
                int i7 = z6 ? i3 : i2;
                int i8 = z6 ? i2 : i3;
                float f4 = i8 / i7;
                int[] iArr = A2;
                z23Var = z23Var2;
                int i9 = 0;
                while (i9 < 9) {
                    int i10 = iArr[i9];
                    int[] iArr2 = iArr;
                    int i11 = (int) (i10 * f4);
                    if (i10 <= i7 || i11 <= i8) {
                        break;
                    }
                    int i12 = i7;
                    int i13 = i8;
                    if (oze.a >= 21) {
                        int i14 = z6 ? i11 : i10;
                        if (!z6) {
                            i10 = i11;
                        }
                        MediaCodecInfo.CodecCapabilities codecCapabilities = p28Var.d;
                        if (codecCapabilities == null || (videoCapabilities = codecCapabilities.getVideoCapabilities()) == null) {
                            f2 = f4;
                            point = null;
                        } else {
                            int widthAlignment = videoCapabilities.getWidthAlignment();
                            int heightAlignment = videoCapabilities.getHeightAlignment();
                            f2 = f4;
                            point = new Point(oze.g(i14, widthAlignment) * widthAlignment, oze.g(i10, heightAlignment) * heightAlignment);
                        }
                        if (point != null && p28Var.f(point.x, point.y, f3)) {
                            break;
                        }
                        i9++;
                        iArr = iArr2;
                        i7 = i12;
                        i8 = i13;
                        f4 = f2;
                    } else {
                        f2 = f4;
                        try {
                            int iG = oze.g(i10, 16) * 16;
                            int iG2 = oze.g(i11, 16) * 16;
                            if (iG * iG2 <= g38.k()) {
                                int i15 = z6 ? iG2 : iG;
                                if (!z6) {
                                    iG = iG2;
                                }
                                point = new Point(i15, iG);
                            } else {
                                i9++;
                                iArr = iArr2;
                                i7 = i12;
                                i8 = i13;
                                f4 = f2;
                            }
                        } catch (MediaCodecUtil$DecoderQueryException unused) {
                        }
                    }
                }
                point = null;
                if (point != null) {
                    iMax = Math.max(iMax, point.x);
                    iMax2 = Math.max(iMax2, point.y);
                    uu5 uu5VarA2 = xu5Var.a();
                    uu5VarA2.s = iMax;
                    uu5VarA2.t = iMax2;
                    iC0 = Math.max(iC0, A0(p28Var, new xu5(uu5VarA2)));
                    ez3.j0("Codec max resolution adjusted to: " + iMax + "x" + iMax2);
                }
            } else {
                z23Var = z23Var2;
            }
            x3Var = new x3(iMax, iMax2, iC0);
        }
        this.b2 = x3Var;
        int i16 = this.w2 ? this.x2 : 0;
        MediaFormat mediaFormat = new MediaFormat();
        mediaFormat.setString("mime", p28Var.c);
        mediaFormat.setInteger("width", i2);
        mediaFormat.setInteger("height", i3);
        iu7.X(mediaFormat, xu5Var.q);
        if (f3 != -1.0f) {
            mediaFormat.setFloat("frame-rate", f3);
        }
        iu7.I(mediaFormat, "rotation-degrees", xu5Var.w);
        iu7.H(mediaFormat, z23Var);
        if ("video/dolby-vision".equals(xu5Var.n) && (pairD = g38.d(xu5Var)) != null) {
            iu7.I(mediaFormat, "profile", ((Integer) pairD.first).intValue());
        }
        mediaFormat.setInteger("max-width", x3Var.a);
        mediaFormat.setInteger("max-height", x3Var.b);
        iu7.I(mediaFormat, "max-input-size", x3Var.c);
        int i17 = oze.a;
        if (i17 >= 23) {
            mediaFormat.setInteger(LogFactory.PRIORITY_KEY, 0);
            if (f != -1.0f) {
                mediaFormat.setFloat("operating-rate", f);
            }
        }
        if (this.Y1) {
            z3 = true;
            mediaFormat.setInteger("no-post-process", 1);
            mediaFormat.setInteger("auto-frc", 0);
        } else {
            z3 = true;
        }
        if (i16 != 0) {
            mediaFormat.setFeatureEnabled("tunneled-playback", z3);
            mediaFormat.setInteger("audio-session-id", i16);
        }
        if (i17 >= 35) {
            mediaFormat.setInteger("importance", Math.max(0, -this.v2));
        }
        if (this.h2 == null) {
            if (!J0(p28Var)) {
                throw new IllegalStateException();
            }
            if (this.i2 == null) {
                this.i2 = ixa.b(this.U1, z);
            }
            this.h2 = this.i2;
        }
        h93 h93Var = this.e2;
        if (h93Var != null && !oze.M(h93Var.a)) {
            mediaFormat.setInteger("allow-frame-drop", 0);
        }
        h93 h93Var2 = this.e2;
        if (h93Var2 != null) {
            oyb.k(h93Var2.c());
            m4f m4fVar = h93Var2.e;
            oyb.l(m4fVar);
            SparseArray sparseArray = ((rc4) m4fVar).d.g;
            oyb.k(oze.l(sparseArray, 1));
            surfaceJ = ((my6) sparseArray.get(1)).a.j();
        } else {
            surfaceJ = this.h2;
        }
        return new f28(p28Var, mediaFormat, xu5Var, surfaceJ, mediaCrypto);
    }

    @Override // defpackage.x28
    public final void V(n24 n24Var) {
        if (this.d2) {
            ByteBuffer byteBuffer = n24Var.w0;
            byteBuffer.getClass();
            if (byteBuffer.remaining() >= 7) {
                byte b = byteBuffer.get();
                short s = byteBuffer.getShort();
                short s2 = byteBuffer.getShort();
                byte b2 = byteBuffer.get();
                byte b3 = byteBuffer.get();
                byteBuffer.position(0);
                if (b == -75 && s == 60 && s2 == 1 && b2 == 4) {
                    if (b3 == 0 || b3 == 1) {
                        byte[] bArr = new byte[byteBuffer.remaining()];
                        byteBuffer.get(bArr);
                        byteBuffer.position(0);
                        j28 j28Var = this.a1;
                        j28Var.getClass();
                        Bundle bundle = new Bundle();
                        bundle.putByteArray("hdr10-plus-info", bArr);
                        j28Var.setParameters(bundle);
                    }
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v11, types: [android.view.Surface] */
    @Override // defpackage.qi0, defpackage.jza
    public final void a(int i, Object obj) throws ExoPlaybackException {
        Handler handler;
        n4f n4fVar = this.Z1;
        if (i == 1) {
            ixa ixaVarB = obj instanceof Surface ? (Surface) obj : null;
            if (ixaVarB == null) {
                ixa ixaVar = this.i2;
                if (ixaVar != null) {
                    ixaVarB = ixaVar;
                } else {
                    p28 p28Var = this.h1;
                    if (p28Var != null && J0(p28Var)) {
                        ixaVarB = ixa.b(this.U1, p28Var.f);
                        this.i2 = ixaVarB;
                    }
                }
            }
            Surface surface = this.h2;
            v4b v4bVar = this.W1;
            if (surface == ixaVarB) {
                if (ixaVarB == null || ixaVarB == this.i2) {
                    return;
                }
                r8f r8fVar = this.u2;
                if (r8fVar != null) {
                    v4bVar.o(r8fVar);
                }
                Surface surface2 = this.h2;
                if (surface2 == null || !this.k2 || (handler = (Handler) v4bVar.b) == null) {
                    return;
                }
                handler.post(new v82(v4bVar, surface2, SystemClock.elapsedRealtime(), 8));
                return;
            }
            this.h2 = ixaVarB;
            if (this.e2 == null) {
                n4fVar.h(ixaVarB);
            }
            this.k2 = false;
            int i2 = this.w0;
            j28 j28Var = this.a1;
            if (j28Var != null && this.e2 == null) {
                if (oze.a < 23 || ixaVarB == null || this.c2) {
                    n0();
                    Y();
                } else {
                    j28Var.j(ixaVarB);
                }
            }
            if (ixaVarB == null || ixaVarB == this.i2) {
                this.u2 = null;
                h93 h93Var = this.e2;
                if (h93Var != null) {
                    i93 i93Var = h93Var.q;
                    i93Var.getClass();
                    gjd gjdVar = gjd.c;
                    i93Var.a(null, gjdVar.a, gjdVar.b);
                    i93Var.A0 = null;
                }
            } else {
                r8f r8fVar2 = this.u2;
                if (r8fVar2 != null) {
                    v4bVar.o(r8fVar2);
                }
                if (i2 == 2) {
                    n4fVar.c(true);
                }
            }
            F0();
            return;
        }
        if (i == 7) {
            obj.getClass();
            j45 j45Var = (j45) obj;
            this.z2 = j45Var;
            h93 h93Var2 = this.e2;
            if (h93Var2 != null) {
                h93Var2.q.x0 = j45Var;
                return;
            }
            return;
        }
        if (i == 10) {
            obj.getClass();
            int iIntValue = ((Integer) obj).intValue();
            if (this.x2 != iIntValue) {
                this.x2 = iIntValue;
                if (this.w2) {
                    n0();
                    return;
                }
                return;
            }
            return;
        }
        if (i == 16) {
            obj.getClass();
            this.v2 = ((Integer) obj).intValue();
            j28 j28Var2 = this.a1;
            if (j28Var2 != null && oze.a >= 35) {
                Bundle bundle = new Bundle();
                bundle.putInt("importance", Math.max(0, -this.v2));
                j28Var2.setParameters(bundle);
                return;
            }
            return;
        }
        if (i == 4) {
            obj.getClass();
            int iIntValue2 = ((Integer) obj).intValue();
            this.l2 = iIntValue2;
            j28 j28Var3 = this.a1;
            if (j28Var3 != null) {
                j28Var3.h(iIntValue2);
                return;
            }
            return;
        }
        if (i == 5) {
            obj.getClass();
            int iIntValue3 = ((Integer) obj).intValue();
            u4f u4fVar = n4fVar.b;
            if (u4fVar.h == iIntValue3) {
                return;
            }
            u4fVar.h = iIntValue3;
            u4fVar.d(true);
            return;
        }
        if (i == 13) {
            obj.getClass();
            List list = (List) obj;
            this.g2 = list;
            h93 h93Var3 = this.e2;
            if (h93Var3 != null) {
                ArrayList arrayList = h93Var3.c;
                if (arrayList.equals(list)) {
                    return;
                }
                arrayList.clear();
                arrayList.addAll(list);
                h93Var3.d();
                return;
            }
            return;
        }
        if (i != 14) {
            if (i == 11) {
                this.V0 = (p45) obj;
                return;
            }
            return;
        }
        obj.getClass();
        gjd gjdVar2 = (gjd) obj;
        if (gjdVar2.a == 0 || gjdVar2.b == 0) {
            return;
        }
        this.j2 = gjdVar2;
        h93 h93Var4 = this.e2;
        if (h93Var4 != null) {
            Surface surface3 = this.h2;
            oyb.l(surface3);
            h93Var4.f(surface3, gjdVar2);
        }
    }

    @Override // defpackage.x28
    public final void a0(Exception exc) {
        ez3.B("Video codec error", exc);
        v4b v4bVar = this.W1;
        Handler handler = (Handler) v4bVar.b;
        if (handler != null) {
            handler.post(new zbe(v4bVar, 17, exc));
        }
    }

    @Override // defpackage.x28
    public final void b0(long j, String str, long j2) {
        MediaCodecInfo.CodecProfileLevel[] codecProfileLevelArr;
        v4b v4bVar = this.W1;
        Handler handler = (Handler) v4bVar.b;
        if (handler != null) {
            handler.post(new u50(v4bVar, str, j, j2, 3));
        }
        this.c2 = z0(str);
        p28 p28Var = this.h1;
        p28Var.getClass();
        boolean z = false;
        if (oze.a >= 29 && "video/x-vnd.on2.vp9".equals(p28Var.b)) {
            MediaCodecInfo.CodecCapabilities codecCapabilities = p28Var.d;
            if (codecCapabilities == null || (codecProfileLevelArr = codecCapabilities.profileLevels) == null) {
                codecProfileLevelArr = new MediaCodecInfo.CodecProfileLevel[0];
            }
            int length = codecProfileLevelArr.length;
            int i = 0;
            while (true) {
                if (i >= length) {
                    break;
                }
                if (codecProfileLevelArr[i].profile == 16384) {
                    z = true;
                    break;
                }
                i++;
            }
        }
        this.d2 = z;
        F0();
    }

    @Override // defpackage.x28
    public final void c0(String str) {
        v4b v4bVar = this.W1;
        Handler handler = (Handler) v4bVar.b;
        if (handler != null) {
            handler.post(new zbe(v4bVar, 18, str));
        }
    }

    @Override // defpackage.x28
    public final q24 d0(qe4 qe4Var) throws ExoPlaybackException {
        q24 q24VarD0 = super.d0(qe4Var);
        xu5 xu5Var = (xu5) qe4Var.c;
        xu5Var.getClass();
        v4b v4bVar = this.W1;
        Handler handler = (Handler) v4bVar.b;
        if (handler != null) {
            handler.post(new ncd(v4bVar, xu5Var, q24VarD0, 13));
        }
        return q24VarD0;
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x0084  */
    @Override // defpackage.x28
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void e0(defpackage.xu5 r10, android.media.MediaFormat r11) throws java.lang.IllegalAccessException, java.lang.InstantiationException, java.lang.IllegalArgumentException, java.lang.reflect.InvocationTargetException {
        /*
            Method dump skipped, instructions count: 327
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.k38.e0(xu5, android.media.MediaFormat):void");
    }

    @Override // defpackage.x28
    public final void g0(long j) {
        super.g0(j);
        if (this.w2) {
            return;
        }
        this.p2--;
    }

    @Override // defpackage.qi0
    public final void h() {
        h93 h93Var = this.e2;
        if (h93Var != null) {
            n4f n4fVar = h93Var.q.c;
            if (n4fVar.e == 0) {
                n4fVar.e = 1;
                return;
            }
            return;
        }
        n4f n4fVar2 = this.Z1;
        if (n4fVar2.e == 0) {
            n4fVar2.e = 1;
        }
    }

    @Override // defpackage.x28
    public final void h0() {
        h93 h93Var = this.e2;
        if (h93Var != null) {
            long j = this.Q1.c;
            h93Var.j |= (h93Var.h == j && h93Var.i == 0) ? false : true;
            h93Var.h = j;
            h93Var.i = 0L;
        } else {
            this.Z1.d(2);
        }
        F0();
    }

    @Override // defpackage.x28
    public final void i0(n24 n24Var) {
        Surface surface;
        boolean z = this.w2;
        if (!z) {
            this.p2++;
        }
        if (oze.a >= 23 || !z) {
            return;
        }
        long j = n24Var.Z;
        y0(j);
        E0(this.t2);
        this.P1.f++;
        n4f n4fVar = this.Z1;
        boolean z2 = n4fVar.e != 3;
        n4fVar.e = 3;
        n4fVar.l.getClass();
        n4fVar.g = oze.S(SystemClock.elapsedRealtime());
        if (z2 && (surface = this.h2) != null) {
            v4b v4bVar = this.W1;
            Handler handler = (Handler) v4bVar.b;
            if (handler != null) {
                handler.post(new v82(v4bVar, surface, SystemClock.elapsedRealtime(), 8));
            }
            this.k2 = true;
        }
        g0(j);
    }

    @Override // defpackage.x28
    public final void j0(xu5 xu5Var) throws ExoPlaybackException {
        h93 h93Var = this.e2;
        if (h93Var == null || h93Var.c()) {
            return;
        }
        try {
            this.e2.b(xu5Var);
        } catch (VideoSink$VideoSinkException e) {
            throw g(e, xu5Var, false, 7000);
        }
    }

    @Override // defpackage.qi0
    public final String l() {
        return "MediaCodecVideoRenderer";
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x0092  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00a2  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00a7  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00ab  */
    @Override // defpackage.x28
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean l0(long r17, long r19, defpackage.j28 r21, java.nio.ByteBuffer r22, int r23, int r24, int r25, long r26, boolean r28, boolean r29, defpackage.xu5 r30) throws androidx.media3.exoplayer.ExoPlaybackException, java.lang.InterruptedException {
        /*
            Method dump skipped, instructions count: 420
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.k38.l0(long, long, j28, java.nio.ByteBuffer, int, int, int, long, boolean, boolean, xu5):boolean");
    }

    @Override // defpackage.qi0
    public final boolean n() {
        if (this.L1) {
            h93 h93Var = this.e2;
            if (h93Var != null) {
                if (h93Var.c()) {
                    long j = h93Var.k;
                    if (j != -9223372036854775807L) {
                        i93 i93Var = h93Var.q;
                        if (i93Var.B0 == 0) {
                            long j2 = i93Var.o.j;
                            if (j2 == -9223372036854775807L || j2 < j) {
                            }
                        }
                    }
                }
            }
            return true;
        }
        return false;
    }

    @Override // defpackage.x28, defpackage.qi0
    public final boolean p() {
        boolean z;
        ixa ixaVar;
        if (super.p()) {
            h93 h93Var = this.e2;
            if (h93Var != null) {
                if (h93Var.c()) {
                    i93 i93Var = h93Var.q;
                    if (i93Var.B0 != 0 || !i93Var.o.b.b(true)) {
                    }
                }
                z = false;
            }
            z = true;
        } else {
            z = false;
        }
        if (z && (((ixaVar = this.i2) != null && this.h2 == ixaVar) || this.a1 == null || this.w2)) {
            return true;
        }
        return this.Z1.b(z);
    }

    @Override // defpackage.x28
    public final void p0() {
        super.p0();
        this.p2 = 0;
    }

    @Override // defpackage.x28, defpackage.qi0
    public final void q() {
        v4b v4bVar = this.W1;
        this.u2 = null;
        h93 h93Var = this.e2;
        if (h93Var != null) {
            h93Var.q.c.d(0);
        } else {
            this.Z1.d(0);
        }
        F0();
        this.k2 = false;
        this.y2 = null;
        try {
            super.q();
            l24 l24Var = this.P1;
            v4bVar.getClass();
            synchronized (l24Var) {
            }
            Handler handler = (Handler) v4bVar.b;
            if (handler != null) {
                handler.post(new i8f(v4bVar, l24Var, 1));
            }
            v4bVar.o(r8f.e);
        } catch (Throwable th) {
            l24 l24Var2 = this.P1;
            v4bVar.getClass();
            synchronized (l24Var2) {
                Handler handler2 = (Handler) v4bVar.b;
                if (handler2 != null) {
                    handler2.post(new i8f(v4bVar, l24Var2, 1));
                }
                v4bVar.o(r8f.e);
                throw th;
            }
        }
    }

    @Override // defpackage.qi0
    public final void r(boolean z, boolean z2) {
        this.P1 = new l24(1);
        j9c j9cVar = this.o;
        j9cVar.getClass();
        boolean z3 = j9cVar.b;
        oyb.k((z3 && this.x2 == 0) ? false : true);
        if (this.w2 != z3) {
            this.w2 = z3;
            n0();
        }
        l24 l24Var = this.P1;
        v4b v4bVar = this.W1;
        Handler handler = (Handler) v4bVar.b;
        if (handler != null) {
            handler.post(new i8f(v4bVar, l24Var, 0));
        }
        boolean z4 = this.f2;
        n4f n4fVar = this.Z1;
        if (!z4) {
            if ((this.g2 != null || !this.V1) && this.e2 == null) {
                Context context = this.U1;
                pd pdVar = new pd();
                pdVar.b = context.getApplicationContext();
                pdVar.c = n4fVar;
                pdVar.Y = z7e.a;
                z7e z7eVar = this.Z;
                z7eVar.getClass();
                pdVar.Y = z7eVar;
                oyb.k(!pdVar.a);
                if (((f93) pdVar.X) == null) {
                    if (((e93) pdVar.o) == null) {
                        pdVar.o = new e93();
                    }
                    pdVar.X = new f93((e93) pdVar.o);
                }
                i93 i93Var = new i93(pdVar);
                pdVar.a = true;
                this.e2 = i93Var.b;
            }
            this.f2 = true;
        }
        h93 h93Var = this.e2;
        if (h93Var == null) {
            z7e z7eVar2 = this.Z;
            z7eVar2.getClass();
            n4fVar.l = z7eVar2;
            n4fVar.e = z2 ? 1 : 0;
            return;
        }
        mod modVar = new mod(21, this);
        lh4 lh4Var = lh4.a;
        h93Var.o = modVar;
        h93Var.p = lh4Var;
        j45 j45Var = this.z2;
        if (j45Var != null) {
            h93Var.q.x0 = j45Var;
        }
        if (this.h2 != null && !this.j2.equals(gjd.c)) {
            this.e2.f(this.h2, this.j2);
        }
        h93 h93Var2 = this.e2;
        float f = this.Y0;
        v4f v4fVar = h93Var2.q.o;
        v4fVar.getClass();
        oyb.d(f > 0.0f);
        n4f n4fVar2 = v4fVar.b;
        if (f != n4fVar2.k) {
            n4fVar2.k = f;
            u4f u4fVar = n4fVar2.b;
            u4fVar.g = f;
            u4fVar.k = 0L;
            u4fVar.n = -1L;
            u4fVar.l = -1L;
            u4fVar.d(false);
        }
        List list = this.g2;
        if (list != null) {
            h93 h93Var3 = this.e2;
            ArrayList arrayList = h93Var3.c;
            if (!arrayList.equals(list)) {
                arrayList.clear();
                arrayList.addAll(list);
                h93Var3.d();
            }
        }
        this.e2.q.c.e = z2 ? 1 : 0;
    }

    @Override // defpackage.x28, defpackage.qi0
    public final void s(long j, boolean z) throws ExoPlaybackException, InterruptedException {
        h93 h93Var = this.e2;
        if (h93Var != null) {
            h93Var.a(true);
            h93 h93Var2 = this.e2;
            long j2 = this.Q1.c;
            h93Var2.j |= (h93Var2.h == j2 && h93Var2.i == 0) ? false : true;
            h93Var2.h = j2;
            h93Var2.i = 0L;
        }
        super.s(j, z);
        h93 h93Var3 = this.e2;
        n4f n4fVar = this.Z1;
        if (h93Var3 == null) {
            u4f u4fVar = n4fVar.b;
            u4fVar.k = 0L;
            u4fVar.n = -1L;
            u4fVar.l = -1L;
            n4fVar.h = -9223372036854775807L;
            n4fVar.f = -9223372036854775807L;
            n4fVar.d(1);
            n4fVar.i = -9223372036854775807L;
        }
        if (z) {
            n4fVar.c(false);
        }
        F0();
        this.o2 = 0;
    }

    @Override // defpackage.qi0
    public final void t() {
        h93 h93Var = this.e2;
        if (h93Var == null || !this.V1) {
            return;
        }
        i93 i93Var = h93Var.q;
        if (i93Var.C0 == 2) {
            return;
        }
        h8e h8eVar = i93Var.y0;
        if (h8eVar != null) {
            h8eVar.a.removeCallbacksAndMessages(null);
        }
        m3b m3bVar = i93Var.z0;
        if (m3bVar != null) {
            m3bVar.release();
        }
        i93Var.A0 = null;
        i93Var.C0 = 2;
    }

    @Override // defpackage.x28
    public final boolean t0(p28 p28Var) {
        return this.h2 != null || J0(p28Var);
    }

    @Override // defpackage.qi0
    public final void u() {
        try {
            try {
                J();
                n0();
                zn4 zn4Var = this.U0;
                if (zn4Var != null) {
                    zn4Var.f(null);
                }
                this.U0 = null;
            } catch (Throwable th) {
                zn4 zn4Var2 = this.U0;
                if (zn4Var2 != null) {
                    zn4Var2.f(null);
                }
                this.U0 = null;
                throw th;
            }
        } finally {
            this.f2 = false;
            if (this.i2 != null) {
                G0();
            }
        }
    }

    @Override // defpackage.qi0
    public final void v() {
        this.n2 = 0;
        this.Z.getClass();
        this.m2 = SystemClock.elapsedRealtime();
        this.q2 = 0L;
        this.r2 = 0;
        h93 h93Var = this.e2;
        if (h93Var != null) {
            h93Var.q.c.e();
        } else {
            this.Z1.e();
        }
    }

    @Override // defpackage.x28
    public final int v0(pv0 pv0Var, xu5 xu5Var) {
        boolean z;
        int i = 0;
        if (!c49.k(xu5Var.n)) {
            return qi0.b(0, 0, 0, 0);
        }
        boolean z2 = xu5Var.r != null;
        Context context = this.U1;
        List listB0 = B0(context, pv0Var, xu5Var, z2, false);
        if (z2 && listB0.isEmpty()) {
            listB0 = B0(context, pv0Var, xu5Var, false, false);
        }
        if (listB0.isEmpty()) {
            return qi0.b(1, 0, 0, 0);
        }
        int i2 = xu5Var.K;
        if (i2 != 0 && i2 != 2) {
            return qi0.b(2, 0, 0, 0);
        }
        p28 p28Var = (p28) listB0.get(0);
        boolean zD = p28Var.d(xu5Var);
        if (zD) {
            z = true;
        } else {
            for (int i3 = 1; i3 < listB0.size(); i3++) {
                p28 p28Var2 = (p28) listB0.get(i3);
                if (p28Var2.d(xu5Var)) {
                    z = false;
                    zD = true;
                    p28Var = p28Var2;
                    break;
                }
            }
            z = true;
        }
        int i4 = zD ? 4 : 3;
        int i5 = p28Var.e(xu5Var) ? 16 : 8;
        int i6 = p28Var.g ? 64 : 0;
        int i7 = z ? 128 : 0;
        if (oze.a >= 26 && "video/dolby-vision".equals(xu5Var.n) && !h38.a(context)) {
            i7 = 256;
        }
        if (zD) {
            List listB02 = B0(context, pv0Var, xu5Var, z2, true);
            if (!listB02.isEmpty()) {
                p28 p28Var3 = (p28) g38.h(xu5Var, listB02).get(0);
                if (p28Var3.d(xu5Var) && p28Var3.e(xu5Var)) {
                    i = 32;
                }
            }
        }
        return i4 | i5 | i | i6 | i7;
    }

    @Override // defpackage.qi0
    public final void w() {
        D0();
        int i = this.r2;
        if (i != 0) {
            long j = this.q2;
            v4b v4bVar = this.W1;
            Handler handler = (Handler) v4bVar.b;
            if (handler != null) {
                handler.post(new pfe(v4bVar, j, i, 12));
            }
            this.q2 = 0L;
            this.r2 = 0;
        }
        h93 h93Var = this.e2;
        if (h93Var != null) {
            h93Var.q.c.f();
        } else {
            this.Z1.f();
        }
    }

    @Override // defpackage.x28, defpackage.qi0
    public final void z(long j, long j2) throws MediaCryptoException, ExoPlaybackException {
        super.z(j, j2);
        h93 h93Var = this.e2;
        if (h93Var != null) {
            try {
                h93Var.e(j, j2);
            } catch (VideoSink$VideoSinkException e) {
                throw g(e, e.a, false, 7001);
            }
        }
    }
}
