package defpackage;

import android.content.Context;
import android.graphics.Point;
import android.media.MediaCodecInfo;
import android.media.MediaCrypto;
import android.media.MediaFormat;
import android.os.Bundle;
import android.os.Handler;
import android.os.SystemClock;
import android.util.Pair;
import android.view.Surface;
import com.google.android.exoplayer2.mediacodec.MediaCodecDecoderException;
import com.google.android.exoplayer2.mediacodec.MediaCodecUtil$DecoderQueryException;
import com.google.android.exoplayer2.video.MediaCodecVideoDecoderException;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.regex.Pattern;
import org.apache.commons.logging.LogFactory;

/* loaded from: classes.dex */
public final class j38 extends w28 {
    public static final int[] D2 = {1920, 1600, 1440, 1280, 960, 854, 640, 540, 480};
    public static boolean E2;
    public static boolean F2;
    public int A2;
    public i38 B2;
    public e4f C2;
    public final Context U1;
    public final u4f V1;
    public final d4b W1;
    public final long X1;
    public final int Y1;
    public final boolean Z1;
    public x3 a2;
    public boolean b2;
    public boolean c2;
    public Surface d2;
    public wp4 e2;
    public boolean f2;
    public int g2;
    public boolean h2;
    public boolean i2;
    public boolean j2;
    public long k2;
    public long l2;
    public long m2;
    public int n2;
    public int o2;
    public int p2;
    public long q2;
    public long r2;
    public long s2;
    public int t2;
    public int u2;
    public int v2;
    public int w2;
    public float x2;
    public q8f y2;
    public boolean z2;

    public j38(Context context, g28 g28Var, pv0 pv0Var, long j, Handler handler, g45 g45Var) {
        super(2, g28Var, pv0Var, 30.0f);
        this.X1 = j;
        this.Y1 = 50;
        Context applicationContext = context.getApplicationContext();
        this.U1 = applicationContext;
        this.V1 = new u4f(applicationContext, 0);
        this.W1 = new d4b(handler, 13, g45Var);
        this.Z1 = "NVIDIA".equals(mze.c);
        this.l2 = -9223372036854775807L;
        this.u2 = -1;
        this.v2 = -1;
        this.x2 = -1.0f;
        this.g2 = 1;
        this.A2 = 0;
        this.y2 = null;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:14:0x002f  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x008d A[FALL_THROUGH] */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0090  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00ab  */
    /* JADX WARN: Removed duplicated region for block: B:622:0x0845  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static boolean s0(java.lang.String r15) {
        /*
            Method dump skipped, instructions count: 3090
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.j38.s0(java.lang.String):boolean");
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0040  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static int t0(defpackage.o28 r11, defpackage.vu5 r12) {
        /*
            r0 = 4
            r1 = 3
            java.lang.String r2 = "video/hevc"
            java.lang.String r3 = "video/avc"
            r4 = 1
            r5 = 2
            int r6 = r12.F0
            r7 = -1
            if (r6 == r7) goto Lc1
            int r8 = r12.G0
            if (r8 != r7) goto L13
            goto Lc1
        L13:
            java.lang.String r9 = "video/dolby-vision"
            java.lang.String r10 = r12.A0
            boolean r9 = r9.equals(r10)
            if (r9 == 0) goto L36
            android.util.Pair r12 = defpackage.f38.d(r12)
            if (r12 == 0) goto L35
            java.lang.Object r12 = r12.first
            java.lang.Integer r12 = (java.lang.Integer) r12
            int r12 = r12.intValue()
            r9 = 512(0x200, float:7.17E-43)
            if (r12 == r9) goto L33
            if (r12 == r4) goto L33
            if (r12 != r5) goto L35
        L33:
            r10 = r3
            goto L36
        L35:
            r10 = r2
        L36:
            r10.getClass()
            int r12 = r10.hashCode()
            switch(r12) {
                case -1664118616: goto L73;
                case -1662541442: goto L6c;
                case 1187890754: goto L61;
                case 1331836730: goto L58;
                case 1599127256: goto L4d;
                case 1599127257: goto L42;
                default: goto L40;
            }
        L40:
            r4 = r7
            goto L7d
        L42:
            java.lang.String r12 = "video/x-vnd.on2.vp9"
            boolean r12 = r10.equals(r12)
            if (r12 != 0) goto L4b
            goto L40
        L4b:
            r4 = 5
            goto L7d
        L4d:
            java.lang.String r12 = "video/x-vnd.on2.vp8"
            boolean r12 = r10.equals(r12)
            if (r12 != 0) goto L56
            goto L40
        L56:
            r4 = r0
            goto L7d
        L58:
            boolean r12 = r10.equals(r3)
            if (r12 != 0) goto L5f
            goto L40
        L5f:
            r4 = r1
            goto L7d
        L61:
            java.lang.String r12 = "video/mp4v-es"
            boolean r12 = r10.equals(r12)
            if (r12 != 0) goto L6a
            goto L40
        L6a:
            r4 = r5
            goto L7d
        L6c:
            boolean r12 = r10.equals(r2)
            if (r12 != 0) goto L7d
            goto L40
        L73:
            java.lang.String r12 = "video/3gpp"
            boolean r12 = r10.equals(r12)
            if (r12 != 0) goto L7c
            goto L40
        L7c:
            r4 = 0
        L7d:
            switch(r4) {
                case 0: goto L81;
                case 1: goto Lbc;
                case 2: goto L81;
                case 3: goto L84;
                case 4: goto L81;
                case 5: goto Lbc;
                default: goto L80;
            }
        L80:
            return r7
        L81:
            int r6 = r6 * r8
        L82:
            r0 = r5
            goto Lbd
        L84:
            java.lang.String r12 = defpackage.mze.d
            java.lang.String r0 = "BRAVIA 4K 2015"
            boolean r0 = r0.equals(r12)
            if (r0 != 0) goto Lbb
            java.lang.String r0 = "Amazon"
            java.lang.String r2 = defpackage.mze.c
            boolean r0 = r0.equals(r2)
            if (r0 == 0) goto Lad
            java.lang.String r0 = "KFSOWI"
            boolean r0 = r0.equals(r12)
            if (r0 != 0) goto Lbb
            java.lang.String r0 = "AFTS"
            boolean r12 = r0.equals(r12)
            if (r12 == 0) goto Lad
            boolean r11 = r11.f
            if (r11 == 0) goto Lad
            goto Lbb
        Lad:
            r11 = 16
            int r12 = defpackage.mze.g(r6, r11)
            int r11 = defpackage.mze.g(r8, r11)
            int r11 = r11 * r12
            int r6 = r11 * 256
            goto L82
        Lbb:
            return r7
        Lbc:
            int r6 = r6 * r8
        Lbd:
            int r6 = r6 * r1
            int r0 = r0 * r5
            int r6 = r6 / r0
            return r6
        Lc1:
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.j38.t0(o28, vu5):int");
    }

    public static ws6 u0(pv0 pv0Var, vu5 vu5Var, boolean z, boolean z2) {
        String str = vu5Var.A0;
        if (str == null) {
            po5 po5Var = ws6.b;
            return e8c.X;
        }
        pv0Var.getClass();
        List listE = f38.e(str, z, z2);
        String strB = f38.b(vu5Var);
        if (strB == null) {
            return ws6.j(listE);
        }
        List listE2 = f38.e(strB, z, z2);
        ts6 ts6VarI = ws6.i();
        ts6VarI.e(listE);
        ts6VarI.e(listE2);
        return ts6VarI.j();
    }

    public static int v0(o28 o28Var, vu5 vu5Var) {
        if (vu5Var.B0 == -1) {
            return t0(o28Var, vu5Var);
        }
        List list = vu5Var.C0;
        int size = list.size();
        int length = 0;
        for (int i = 0; i < size; i++) {
            length += ((byte[]) list.get(i)).length;
        }
        return vu5Var.B0 + length;
    }

    public final void A0(i28 i28Var, int i, long j) {
        y0();
        xs7.e("releaseOutputBuffer");
        i28Var.d(i, j);
        xs7.l();
        this.r2 = SystemClock.elapsedRealtime() * 1000;
        this.P1.f++;
        this.o2 = 0;
        x0();
    }

    public final boolean B0(o28 o28Var) {
        return mze.a >= 23 && !this.z2 && !s0(o28Var.a) && (!o28Var.f || wp4.b(this.U1));
    }

    public final void C0(i28 i28Var, int i) {
        xs7.e("skipVideoBuffer");
        i28Var.releaseOutputBuffer(i, false);
        xs7.l();
        this.P1.g++;
    }

    @Override // defpackage.w28
    public final p24 D(o28 o28Var, vu5 vu5Var, vu5 vu5Var2) {
        p24 p24VarB = o28Var.b(vu5Var, vu5Var2);
        x3 x3Var = this.a2;
        int i = x3Var.a;
        int i2 = p24VarB.e;
        if (vu5Var2.F0 > i || vu5Var2.G0 > x3Var.b) {
            i2 |= 256;
        }
        if (v0(o28Var, vu5Var2) > this.a2.c) {
            i2 |= 64;
        }
        int i3 = i2;
        return new p24(o28Var.a, vu5Var, vu5Var2, i3 != 0 ? 0 : p24VarB.d, i3);
    }

    public final void D0(int i, int i2) {
        l24 l24Var = this.P1;
        l24Var.i += i;
        int i3 = i + i2;
        l24Var.h += i3;
        this.n2 += i3;
        int i4 = this.o2 + i3;
        this.o2 = i4;
        l24Var.j = Math.max(i4, l24Var.j);
        int i5 = this.Y1;
        if (i5 <= 0 || this.n2 < i5) {
            return;
        }
        w0();
    }

    @Override // defpackage.w28
    public final MediaCodecDecoderException E(IllegalStateException illegalStateException, o28 o28Var) {
        Surface surface = this.d2;
        MediaCodecVideoDecoderException mediaCodecVideoDecoderException = new MediaCodecVideoDecoderException(illegalStateException, o28Var);
        System.identityHashCode(surface);
        if (surface != null) {
            surface.isValid();
        }
        return mediaCodecVideoDecoderException;
    }

    public final void E0(long j) {
        l24 l24Var = this.P1;
        l24Var.l += j;
        l24Var.m++;
        this.s2 += j;
        this.t2++;
    }

    @Override // defpackage.w28
    public final boolean M() {
        return this.z2 && mze.a < 23;
    }

    @Override // defpackage.w28
    public final float N(float f, vu5[] vu5VarArr) {
        float fMax = -1.0f;
        for (vu5 vu5Var : vu5VarArr) {
            float f2 = vu5Var.H0;
            if (f2 != -1.0f) {
                fMax = Math.max(fMax, f2);
            }
        }
        if (fMax == -1.0f) {
            return -1.0f;
        }
        return fMax * f;
    }

    @Override // defpackage.w28
    public final ArrayList O(pv0 pv0Var, vu5 vu5Var, boolean z) {
        ws6 ws6VarU0 = u0(pv0Var, vu5Var, z, this.z2);
        Pattern pattern = f38.a;
        ArrayList arrayList = new ArrayList(ws6VarU0);
        Collections.sort(arrayList, new i63(3, new hy5(17, vu5Var)));
        return arrayList;
    }

    @Override // defpackage.w28
    public final e28 Q(o28 o28Var, vu5 vu5Var, MediaCrypto mediaCrypto, float f) {
        y23 y23Var;
        x3 x3Var;
        Point point;
        float f2;
        MediaCodecInfo.VideoCapabilities videoCapabilities;
        Point point2;
        int i;
        char c;
        boolean z;
        Pair pairD;
        int iT0;
        wp4 wp4Var = this.e2;
        if (wp4Var != null && wp4Var.a != o28Var.f) {
            if (this.d2 == wp4Var) {
                this.d2 = null;
            }
            wp4Var.release();
            this.e2 = null;
        }
        String str = o28Var.c;
        vu5[] vu5VarArr = this.w0;
        vu5VarArr.getClass();
        int iMax = vu5Var.F0;
        int iV0 = v0(o28Var, vu5Var);
        int length = vu5VarArr.length;
        float f3 = vu5Var.H0;
        int i2 = vu5Var.F0;
        y23 y23Var2 = vu5Var.M0;
        int i3 = vu5Var.G0;
        if (length == 1) {
            if (iV0 != -1 && (iT0 = t0(o28Var, vu5Var)) != -1) {
                iV0 = Math.min((int) (iV0 * 1.5f), iT0);
            }
            x3Var = new x3(iMax, i3, iV0);
            y23Var = y23Var2;
        } else {
            int length2 = vu5VarArr.length;
            int iMax2 = i3;
            int i4 = 0;
            boolean z2 = false;
            while (i4 < length2) {
                vu5 vu5Var2 = vu5VarArr[i4];
                vu5[] vu5VarArr2 = vu5VarArr;
                if (y23Var2 != null && vu5Var2.M0 == null) {
                    tu5 tu5VarA = vu5Var2.a();
                    tu5VarA.w = y23Var2;
                    vu5Var2 = new vu5(tu5VarA);
                }
                if (o28Var.b(vu5Var, vu5Var2).d != 0) {
                    int i5 = vu5Var2.G0;
                    i = length2;
                    int i6 = vu5Var2.F0;
                    c = 65535;
                    z2 |= i6 == -1 || i5 == -1;
                    iMax = Math.max(iMax, i6);
                    iMax2 = Math.max(iMax2, i5);
                    iV0 = Math.max(iV0, v0(o28Var, vu5Var2));
                } else {
                    i = length2;
                    c = 65535;
                }
                i4++;
                vu5VarArr = vu5VarArr2;
                length2 = i;
            }
            if (z2) {
                boolean z3 = i3 > i2;
                int i7 = z3 ? i3 : i2;
                int i8 = z3 ? i2 : i3;
                float f4 = i8 / i7;
                int[] iArr = D2;
                y23Var = y23Var2;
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
                    if (mze.a >= 21) {
                        int i14 = z3 ? i11 : i10;
                        if (!z3) {
                            i10 = i11;
                        }
                        MediaCodecInfo.CodecCapabilities codecCapabilities = o28Var.d;
                        if (codecCapabilities == null || (videoCapabilities = codecCapabilities.getVideoCapabilities()) == null) {
                            f2 = f4;
                            point2 = null;
                        } else {
                            int widthAlignment = videoCapabilities.getWidthAlignment();
                            int heightAlignment = videoCapabilities.getHeightAlignment();
                            f2 = f4;
                            point2 = new Point(mze.g(i14, widthAlignment) * widthAlignment, mze.g(i10, heightAlignment) * heightAlignment);
                        }
                        Point point3 = point2;
                        if (o28Var.e(point2.x, point2.y, f3)) {
                            point = point3;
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
                            int iG = mze.g(i10, 16) * 16;
                            int iG2 = mze.g(i11, 16) * 16;
                            if (iG * iG2 <= f38.i()) {
                                int i15 = z3 ? iG2 : iG;
                                if (!z3) {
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
                    tu5 tu5VarA2 = vu5Var.a();
                    tu5VarA2.p = iMax;
                    tu5VarA2.q = iMax2;
                    iV0 = Math.max(iV0, t0(o28Var, new vu5(tu5VarA2)));
                }
            } else {
                y23Var = y23Var2;
            }
            x3Var = new x3(iMax, iMax2, iV0);
        }
        this.a2 = x3Var;
        int i16 = this.z2 ? this.A2 : 0;
        MediaFormat mediaFormat = new MediaFormat();
        mediaFormat.setString("mime", str);
        mediaFormat.setInteger("width", i2);
        mediaFormat.setInteger("height", i3);
        at7.R(mediaFormat, vu5Var.C0);
        if (f3 != -1.0f) {
            mediaFormat.setFloat("frame-rate", f3);
        }
        at7.E(mediaFormat, "rotation-degrees", vu5Var.I0);
        if (y23Var != null) {
            y23 y23Var3 = y23Var;
            at7.E(mediaFormat, "color-transfer", y23Var3.c);
            at7.E(mediaFormat, "color-standard", y23Var3.a);
            at7.E(mediaFormat, "color-range", y23Var3.b);
            byte[] bArr = y23Var3.o;
            if (bArr != null) {
                mediaFormat.setByteBuffer("hdr-static-info", ByteBuffer.wrap(bArr));
            }
        }
        if ("video/dolby-vision".equals(vu5Var.A0) && (pairD = f38.d(vu5Var)) != null) {
            at7.E(mediaFormat, "profile", ((Integer) pairD.first).intValue());
        }
        mediaFormat.setInteger("max-width", x3Var.a);
        mediaFormat.setInteger("max-height", x3Var.b);
        at7.E(mediaFormat, "max-input-size", x3Var.c);
        if (mze.a >= 23) {
            mediaFormat.setInteger(LogFactory.PRIORITY_KEY, 0);
            if (f != -1.0f) {
                mediaFormat.setFloat("operating-rate", f);
            }
        }
        if (this.Z1) {
            z = true;
            mediaFormat.setInteger("no-post-process", 1);
            mediaFormat.setInteger("auto-frc", 0);
        } else {
            z = true;
        }
        if (i16 != 0) {
            mediaFormat.setFeatureEnabled("tunneled-playback", z);
            mediaFormat.setInteger("audio-session-id", i16);
        }
        if (this.d2 == null) {
            if (!B0(o28Var)) {
                throw new IllegalStateException();
            }
            if (this.e2 == null) {
                this.e2 = wp4.c(this.U1, o28Var.f);
            }
            this.d2 = this.e2;
        }
        return new e28(o28Var, mediaFormat, vu5Var, this.d2, mediaCrypto);
    }

    @Override // defpackage.w28
    public final void R(m24 m24Var) {
        if (this.c2) {
            ByteBuffer byteBuffer = m24Var.Z;
            byteBuffer.getClass();
            if (byteBuffer.remaining() >= 7) {
                byte b = byteBuffer.get();
                short s = byteBuffer.getShort();
                short s2 = byteBuffer.getShort();
                byte b2 = byteBuffer.get();
                byte b3 = byteBuffer.get();
                byteBuffer.position(0);
                if (b == -75 && s == 60 && s2 == 1 && b2 == 4 && b3 == 0) {
                    byte[] bArr = new byte[byteBuffer.remaining()];
                    byteBuffer.get(bArr);
                    byteBuffer.position(0);
                    i28 i28Var = this.Y0;
                    Bundle bundle = new Bundle();
                    bundle.putByteArray("hdr10-plus-info", bArr);
                    i28Var.setParameters(bundle);
                }
            }
        }
    }

    @Override // defpackage.w28
    public final void V(Exception exc) {
        oyb.b("Video codec error", exc);
        d4b d4bVar = this.W1;
        Handler handler = (Handler) d4bVar.b;
        if (handler != null) {
            handler.post(new zbe(d4bVar, 16, exc));
        }
    }

    @Override // defpackage.w28
    public final void W(long j, String str, long j2) {
        MediaCodecInfo.CodecProfileLevel[] codecProfileLevelArr;
        d4b d4bVar = this.W1;
        Handler handler = (Handler) d4bVar.b;
        if (handler != null) {
            handler.post(new u50(d4bVar, str, j, j2, 4));
        }
        this.b2 = s0(str);
        o28 o28Var = this.f1;
        o28Var.getClass();
        boolean z = false;
        if (mze.a >= 29 && "video/x-vnd.on2.vp9".equals(o28Var.b)) {
            MediaCodecInfo.CodecCapabilities codecCapabilities = o28Var.d;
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
        this.c2 = z;
        if (mze.a < 23 || !this.z2) {
            return;
        }
        i28 i28Var = this.Y0;
        i28Var.getClass();
        this.B2 = new i38(this, i28Var);
    }

    @Override // defpackage.w28
    public final void X(String str) {
        d4b d4bVar = this.W1;
        Handler handler = (Handler) d4bVar.b;
        if (handler != null) {
            handler.post(new zbe(d4bVar, 15, str));
        }
    }

    @Override // defpackage.w28
    public final p24 Y(otf otfVar) {
        p24 p24VarY = super.Y(otfVar);
        vu5 vu5Var = (vu5) otfVar.b;
        d4b d4bVar = this.W1;
        Handler handler = (Handler) d4bVar.b;
        if (handler != null) {
            handler.post(new ncd(d4bVar, vu5Var, p24VarY, 14));
        }
        return p24VarY;
    }

    @Override // defpackage.w28
    public final void Z(vu5 vu5Var, MediaFormat mediaFormat) {
        i28 i28Var = this.Y0;
        if (i28Var != null) {
            i28Var.h(this.g2);
        }
        if (this.z2) {
            this.u2 = vu5Var.F0;
            this.v2 = vu5Var.G0;
        } else {
            mediaFormat.getClass();
            boolean z = mediaFormat.containsKey("crop-right") && mediaFormat.containsKey("crop-left") && mediaFormat.containsKey("crop-bottom") && mediaFormat.containsKey("crop-top");
            this.u2 = z ? (mediaFormat.getInteger("crop-right") - mediaFormat.getInteger("crop-left")) + 1 : mediaFormat.getInteger("width");
            this.v2 = z ? (mediaFormat.getInteger("crop-bottom") - mediaFormat.getInteger("crop-top")) + 1 : mediaFormat.getInteger("height");
        }
        float f = vu5Var.J0;
        this.x2 = f;
        int i = mze.a;
        int i2 = vu5Var.I0;
        if (i < 21) {
            this.w2 = i2;
        } else if (i2 == 90 || i2 == 270) {
            int i3 = this.u2;
            this.u2 = this.v2;
            this.v2 = i3;
            this.x2 = 1.0f / f;
        }
        u4f u4fVar = this.V1;
        u4fVar.d = vu5Var.H0;
        hi5 hi5Var = (hi5) u4fVar.p;
        ((gi5) hi5Var.e).c();
        ((gi5) hi5Var.f).c();
        hi5Var.b = false;
        hi5Var.c = -9223372036854775807L;
        hi5Var.d = 0;
        u4fVar.c();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v11, types: [android.view.Surface] */
    @Override // defpackage.pi0, defpackage.iza
    public final void a(int i, Object obj) {
        Handler handler;
        Handler handler2;
        int iIntValue;
        u4f u4fVar = this.V1;
        if (i != 1) {
            if (i == 7) {
                this.C2 = (e4f) obj;
                return;
            }
            if (i == 10) {
                int iIntValue2 = ((Integer) obj).intValue();
                if (this.A2 != iIntValue2) {
                    this.A2 = iIntValue2;
                    if (this.z2) {
                        g0();
                        return;
                    }
                    return;
                }
                return;
            }
            if (i != 4) {
                if (i == 5 && u4fVar.h != (iIntValue = ((Integer) obj).intValue())) {
                    u4fVar.h = iIntValue;
                    u4fVar.d(true);
                    return;
                }
                return;
            }
            int iIntValue3 = ((Integer) obj).intValue();
            this.g2 = iIntValue3;
            i28 i28Var = this.Y0;
            if (i28Var != null) {
                i28Var.h(iIntValue3);
                return;
            }
            return;
        }
        wp4 wp4VarC = obj instanceof Surface ? (Surface) obj : null;
        if (wp4VarC == null) {
            wp4 wp4Var = this.e2;
            if (wp4Var != null) {
                wp4VarC = wp4Var;
            } else {
                o28 o28Var = this.f1;
                if (o28Var != null && B0(o28Var)) {
                    wp4VarC = wp4.c(this.U1, o28Var.f);
                    this.e2 = wp4VarC;
                }
            }
        }
        Surface surface = this.d2;
        d4b d4bVar = this.W1;
        if (surface == wp4VarC) {
            if (wp4VarC == null || wp4VarC == this.e2) {
                return;
            }
            q8f q8fVar = this.y2;
            if (q8fVar != null && (handler = (Handler) d4bVar.b) != null) {
                handler.post(new zbe(d4bVar, 13, q8fVar));
            }
            if (this.f2) {
                Surface surface2 = this.d2;
                Handler handler3 = (Handler) d4bVar.b;
                if (handler3 != null) {
                    handler3.post(new v82(d4bVar, surface2, SystemClock.elapsedRealtime(), 7));
                    return;
                }
                return;
            }
            return;
        }
        this.d2 = wp4VarC;
        u4fVar.getClass();
        wp4 wp4Var2 = wp4VarC instanceof wp4 ? null : wp4VarC;
        if (u4fVar.c != wp4Var2) {
            u4fVar.b();
            u4fVar.c = wp4Var2;
            u4fVar.d(true);
        }
        this.f2 = false;
        int i2 = this.Y;
        i28 i28Var2 = this.Y0;
        if (i28Var2 != null) {
            if (mze.a < 23 || wp4VarC == null || this.b2) {
                g0();
                T();
            } else {
                i28Var2.j(wp4VarC);
            }
        }
        if (wp4VarC == null || wp4VarC == this.e2) {
            this.y2 = null;
            r0();
            return;
        }
        q8f q8fVar2 = this.y2;
        if (q8fVar2 != null && (handler2 = (Handler) d4bVar.b) != null) {
            handler2.post(new zbe(d4bVar, 13, q8fVar2));
        }
        r0();
        if (i2 == 2) {
            long j = this.X1;
            this.l2 = j > 0 ? SystemClock.elapsedRealtime() + j : -9223372036854775807L;
        }
    }

    @Override // defpackage.w28
    public final void a0(long j) {
        super.a0(j);
        if (this.z2) {
            return;
        }
        this.p2--;
    }

    @Override // defpackage.w28
    public final void b0() {
        r0();
    }

    @Override // defpackage.w28
    public final void c0(m24 m24Var) {
        boolean z = this.z2;
        if (!z) {
            this.p2++;
        }
        if (mze.a >= 23 || !z) {
            return;
        }
        long j = m24Var.Y;
        q0(j);
        y0();
        this.P1.f++;
        x0();
        a0(j);
    }

    /* JADX WARN: Removed duplicated region for block: B:123:0x020d  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x023f  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x0241  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x024d  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x0250  */
    /* JADX WARN: Removed duplicated region for block: B:157:0x0292  */
    /* JADX WARN: Removed duplicated region for block: B:158:0x0294  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x029b  */
    /* JADX WARN: Removed duplicated region for block: B:164:0x029e  */
    /* JADX WARN: Removed duplicated region for block: B:169:0x02bc  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x007b  */
    @Override // defpackage.w28
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean e0(long r28, long r30, defpackage.i28 r32, java.nio.ByteBuffer r33, int r34, int r35, int r36, long r37, boolean r39, boolean r40, defpackage.vu5 r41) throws java.lang.InterruptedException {
        /*
            Method dump skipped, instructions count: 795
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.j38.e0(long, long, i28, java.nio.ByteBuffer, int, int, int, long, boolean, boolean, vu5):boolean");
    }

    @Override // defpackage.w28
    public final void i0() {
        super.i0();
        this.p2 = 0;
    }

    @Override // defpackage.pi0
    public final String k() {
        return "MediaCodecVideoRenderer";
    }

    @Override // defpackage.w28
    public final boolean l0(o28 o28Var) {
        return this.d2 != null || B0(o28Var);
    }

    @Override // defpackage.w28, defpackage.pi0
    public final boolean n() {
        wp4 wp4Var;
        if (super.n() && (this.h2 || (((wp4Var = this.e2) != null && this.d2 == wp4Var) || this.Y0 == null || this.z2))) {
            this.l2 = -9223372036854775807L;
            return true;
        }
        if (this.l2 == -9223372036854775807L) {
            return false;
        }
        if (SystemClock.elapsedRealtime() < this.l2) {
            return true;
        }
        this.l2 = -9223372036854775807L;
        return false;
    }

    @Override // defpackage.w28
    public final int n0(pv0 pv0Var, vu5 vu5Var) {
        boolean z;
        int i = 3;
        int i2 = 0;
        if (!b49.j(vu5Var.A0)) {
            return pi0.b(0, 0, 0);
        }
        boolean z2 = vu5Var.D0 != null;
        ws6 ws6VarU0 = u0(pv0Var, vu5Var, z2, false);
        if (z2 && ws6VarU0.isEmpty()) {
            ws6VarU0 = u0(pv0Var, vu5Var, false, false);
        }
        if (ws6VarU0.isEmpty()) {
            return pi0.b(1, 0, 0);
        }
        int i3 = vu5Var.T0;
        if (i3 != 0 && i3 != 2) {
            return pi0.b(2, 0, 0);
        }
        o28 o28Var = (o28) ws6VarU0.get(0);
        boolean zC = o28Var.c(vu5Var);
        if (zC) {
            z = true;
        } else {
            for (int i4 = 1; i4 < ws6VarU0.size(); i4++) {
                o28 o28Var2 = (o28) ws6VarU0.get(i4);
                if (o28Var2.c(vu5Var)) {
                    zC = true;
                    z = false;
                    o28Var = o28Var2;
                    break;
                }
            }
            z = true;
        }
        int i5 = zC ? 4 : 3;
        int i6 = o28Var.d(vu5Var) ? 16 : 8;
        int i7 = o28Var.g ? 64 : 0;
        int i8 = z ? 128 : 0;
        if (zC) {
            ws6 ws6VarU02 = u0(pv0Var, vu5Var, z2, true);
            if (!ws6VarU02.isEmpty()) {
                Pattern pattern = f38.a;
                ArrayList arrayList = new ArrayList(ws6VarU02);
                Collections.sort(arrayList, new i63(i, new hy5(17, vu5Var)));
                o28 o28Var3 = (o28) arrayList.get(0);
                if (o28Var3.c(vu5Var) && o28Var3.d(vu5Var)) {
                    i2 = 32;
                }
            }
        }
        return i5 | i6 | i2 | i7 | i8;
    }

    @Override // defpackage.pi0
    public final void o() {
        d4b d4bVar = this.W1;
        this.y2 = null;
        r0();
        this.f2 = false;
        this.B2 = null;
        try {
            this.P0 = null;
            this.Q1 = -9223372036854775807L;
            this.R1 = -9223372036854775807L;
            this.S1 = 0;
            K();
            l24 l24Var = this.P1;
            d4bVar.getClass();
            synchronized (l24Var) {
            }
            Handler handler = (Handler) d4bVar.b;
            if (handler != null) {
                handler.post(new h8f(d4bVar, l24Var, 0));
            }
        } catch (Throwable th) {
            l24 l24Var2 = this.P1;
            d4bVar.getClass();
            synchronized (l24Var2) {
                Handler handler2 = (Handler) d4bVar.b;
                if (handler2 != null) {
                    handler2.post(new h8f(d4bVar, l24Var2, 0));
                }
                throw th;
            }
        }
    }

    @Override // defpackage.pi0
    public final void p(boolean z, boolean z2) {
        this.P1 = new l24(0);
        i9c i9cVar = this.c;
        i9cVar.getClass();
        boolean z3 = i9cVar.a;
        swb.h((z3 && this.A2 == 0) ? false : true);
        if (this.z2 != z3) {
            this.z2 = z3;
            g0();
        }
        l24 l24Var = this.P1;
        d4b d4bVar = this.W1;
        Handler handler = (Handler) d4bVar.b;
        if (handler != null) {
            handler.post(new h8f(d4bVar, l24Var, 1));
        }
        this.i2 = z2;
        this.j2 = false;
    }

    @Override // defpackage.w28, defpackage.pi0
    public final void q(long j, boolean z) {
        super.q(j, z);
        r0();
        u4f u4fVar = this.V1;
        u4fVar.k = 0L;
        u4fVar.n = -1L;
        u4fVar.l = -1L;
        this.q2 = -9223372036854775807L;
        this.k2 = -9223372036854775807L;
        this.o2 = 0;
        if (!z) {
            this.l2 = -9223372036854775807L;
        } else {
            long j2 = this.X1;
            this.l2 = j2 > 0 ? SystemClock.elapsedRealtime() + j2 : -9223372036854775807L;
        }
    }

    @Override // defpackage.pi0
    public final void r() {
        try {
            try {
                F();
                g0();
                yn4 yn4Var = this.S0;
                if (yn4Var != null) {
                    yn4Var.f(null);
                }
                this.S0 = null;
            } catch (Throwable th) {
                yn4 yn4Var2 = this.S0;
                if (yn4Var2 != null) {
                    yn4Var2.f(null);
                }
                this.S0 = null;
                throw th;
            }
        } finally {
            wp4 wp4Var = this.e2;
            if (wp4Var != null) {
                if (this.d2 == wp4Var) {
                    this.d2 = null;
                }
                wp4Var.release();
                this.e2 = null;
            }
        }
    }

    public final void r0() {
        i28 i28Var;
        this.h2 = false;
        if (mze.a < 23 || !this.z2 || (i28Var = this.Y0) == null) {
            return;
        }
        this.B2 = new i38(this, i28Var);
    }

    @Override // defpackage.pi0
    public final void s() {
        this.n2 = 0;
        this.m2 = SystemClock.elapsedRealtime();
        this.r2 = SystemClock.elapsedRealtime() * 1000;
        this.s2 = 0L;
        this.t2 = 0;
        u4f u4fVar = this.V1;
        u4fVar.b = true;
        u4fVar.k = 0L;
        u4fVar.n = -1L;
        u4fVar.l = -1L;
        q4f q4fVar = u4fVar.q;
        if (q4fVar != null) {
            s4f s4fVar = (s4f) u4fVar.r;
            s4fVar.getClass();
            s4fVar.b.sendEmptyMessage(1);
            q4fVar.b(new xle(10, u4fVar));
        }
        u4fVar.d(false);
    }

    @Override // defpackage.pi0
    public final void t() {
        this.l2 = -9223372036854775807L;
        w0();
        int i = this.t2;
        if (i != 0) {
            long j = this.s2;
            d4b d4bVar = this.W1;
            Handler handler = (Handler) d4bVar.b;
            if (handler != null) {
                handler.post(new pfe(d4bVar, j, i, 13));
            }
            this.s2 = 0L;
            this.t2 = 0;
        }
        u4f u4fVar = this.V1;
        u4fVar.b = false;
        q4f q4fVar = u4fVar.q;
        if (q4fVar != null) {
            q4fVar.c();
            s4f s4fVar = (s4f) u4fVar.r;
            s4fVar.getClass();
            s4fVar.b.sendEmptyMessage(2);
        }
        u4fVar.b();
    }

    public final void w0() {
        if (this.n2 > 0) {
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            long j = jElapsedRealtime - this.m2;
            int i = this.n2;
            d4b d4bVar = this.W1;
            Handler handler = (Handler) d4bVar.b;
            if (handler != null) {
                handler.post(new g8f(d4bVar, i, j, 0));
            }
            this.n2 = 0;
            this.m2 = jElapsedRealtime;
        }
    }

    public final void x0() {
        this.j2 = true;
        if (this.h2) {
            return;
        }
        this.h2 = true;
        Surface surface = this.d2;
        d4b d4bVar = this.W1;
        Handler handler = (Handler) d4bVar.b;
        if (handler != null) {
            handler.post(new v82(d4bVar, surface, SystemClock.elapsedRealtime(), 7));
        }
        this.f2 = true;
    }

    public final void y0() {
        int i = this.u2;
        if (i == -1 && this.v2 == -1) {
            return;
        }
        q8f q8fVar = this.y2;
        if (q8fVar != null && q8fVar.a == i && q8fVar.b == this.v2 && q8fVar.c == this.w2 && q8fVar.o == this.x2) {
            return;
        }
        q8f q8fVar2 = new q8f(this.x2, i, this.v2, this.w2);
        this.y2 = q8fVar2;
        d4b d4bVar = this.W1;
        Handler handler = (Handler) d4bVar.b;
        if (handler != null) {
            handler.post(new zbe(d4bVar, 13, q8fVar2));
        }
    }

    @Override // defpackage.w28, defpackage.pi0
    public final void z(float f, float f2) {
        super.z(f, f2);
        u4f u4fVar = this.V1;
        u4fVar.g = f;
        u4fVar.k = 0L;
        u4fVar.n = -1L;
        u4fVar.l = -1L;
        u4fVar.d(false);
    }

    public final void z0(i28 i28Var, int i) {
        y0();
        xs7.e("releaseOutputBuffer");
        i28Var.releaseOutputBuffer(i, true);
        xs7.l();
        this.r2 = SystemClock.elapsedRealtime() * 1000;
        this.P1.f++;
        this.o2 = 0;
        x0();
    }
}
