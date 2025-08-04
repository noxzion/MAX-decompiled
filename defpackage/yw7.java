package defpackage;

import android.support.v4.media.session.PlaybackStateCompat;
import android.util.SparseArray;
import androidx.media3.common.ParserException;
import java.io.EOFException;
import java.io.InterruptedIOException;
import java.math.RoundingMode;
import java.nio.ByteBuffer;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import java.util.UUID;

/* loaded from: classes.dex */
public final class yw7 implements e75 {
    public static final byte[] t1 = {49, 10, 48, 48, 58, 48, 48, 58, 48, 48, 44, 48, 48, 48, 32, 45, 45, 62, 32, 48, 48, 58, 48, 48, 58, 48, 48, 44, 48, 48, 48, 10};
    public static final byte[] u1;
    public static final byte[] v1;
    public static final byte[] w1;
    public static final UUID x1;
    public static final Map y1;
    public final ija A0;
    public final ija B0;
    public final ija C0;
    public final ija D0;
    public final ija E0;
    public ByteBuffer F0;
    public long G0;
    public long H0;
    public long I0;
    public long J0;
    public long K0;
    public ww7 L0;
    public boolean M0;
    public int N0;
    public long O0;
    public boolean P0;
    public long Q0;
    public long R0;
    public long S0;
    public lq7 T0;
    public lq7 U0;
    public boolean V0;
    public boolean W0;
    public final boolean X;
    public int X0;
    public final s1e Y;
    public long Y0;
    public final ija Z;
    public long Z0;
    public final c74 a;
    public int a1;
    public final yze b;
    public int b1;
    public final SparseArray c;
    public int[] c1;
    public int d1;
    public int e1;
    public int f1;
    public int g1;
    public boolean h1;
    public long i1;
    public int j1;
    public int k1;
    public int l1;
    public boolean m1;
    public boolean n1;
    public final boolean o;
    public boolean o1;
    public int p1;
    public byte q1;
    public boolean r1;
    public i75 s1;
    public final ija w0;
    public final ija x0;
    public final ija y0;
    public final ija z0;

    static {
        int i = oze.a;
        u1 = "Format: Start, End, ReadOrder, Layer, Style, Name, MarginL, MarginR, MarginV, Effect, Text".getBytes(f22.c);
        v1 = new byte[]{68, 105, 97, 108, 111, 103, 117, 101, 58, 32, 48, 58, 48, 48, 58, 48, 48, 58, 48, 48, 44, 48, 58, 48, 48, 58, 48, 48, 58, 48, 48, 44};
        w1 = new byte[]{87, 69, 66, 86, 84, 84, 10, 10, 48, 48, 58, 48, 48, 58, 48, 48, 46, 48, 48, 48, 32, 45, 45, 62, 32, 48, 48, 58, 48, 48, 58, 48, 48, 46, 48, 48, 48, 10};
        x1 = new UUID(72057594037932032L, -9223371306706625679L);
        HashMap map = new HashMap();
        th2.k(0, map, "htc_video_rotA-000", 90, "htc_video_rotA-090");
        th2.k(180, map, "htc_video_rotA-180", 270, "htc_video_rotA-270");
        y1 = Collections.unmodifiableMap(map);
    }

    public yw7(int i, s1e s1eVar) {
        c74 c74Var = new c74(1);
        this.H0 = -1L;
        this.I0 = -9223372036854775807L;
        this.J0 = -9223372036854775807L;
        this.K0 = -9223372036854775807L;
        this.Q0 = -1L;
        this.R0 = -1L;
        this.S0 = -9223372036854775807L;
        this.a = c74Var;
        c74Var.g = new ea6(19, this);
        this.Y = s1eVar;
        this.o = (i & 1) == 0;
        this.X = (i & 2) == 0;
        this.b = new yze(1, false);
        this.c = new SparseArray();
        this.x0 = new ija(4);
        this.y0 = new ija(ByteBuffer.allocate(4).putInt(-1).array());
        this.z0 = new ija(4);
        this.Z = new ija(pfa.b);
        this.w0 = new ija(4);
        this.A0 = new ija();
        this.B0 = new ija();
        this.C0 = new ija(8);
        this.D0 = new ija();
        this.E0 = new ija();
        this.c1 = new int[1];
    }

    public static byte[] e(long j, String str, long j2) {
        oyb.d(j != -9223372036854775807L);
        int i = (int) (j / 3600000000L);
        long j3 = j - (i * 3600000000L);
        int i2 = (int) (j3 / 60000000);
        long j4 = j3 - (i2 * 60000000);
        int i3 = (int) (j4 / 1000000);
        String str2 = String.format(Locale.US, str, Integer.valueOf(i), Integer.valueOf(i2), Integer.valueOf(i3), Integer.valueOf((int) ((j4 - (i3 * 1000000)) / j2)));
        int i4 = oze.a;
        return str2.getBytes(f22.c);
    }

    @Override // defpackage.e75
    public final void S(i75 i75Var) {
        this.s1 = i75Var;
        if (this.X) {
            i75Var = new it4(i75Var, this.Y);
        }
        this.s1 = i75Var;
    }

    public final void a(int i) {
        if (this.T0 == null || this.U0 == null) {
            throw ParserException.a(null, "Element " + i + " must be in a Cues");
        }
    }

    public final void b(int i) {
        if (this.L0 != null) {
            return;
        }
        throw ParserException.a(null, "Element " + i + " must be in a TrackEntry");
    }

    /* JADX WARN: Removed duplicated region for block: B:49:0x00d2  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void c(defpackage.ww7 r18, long r19, int r21, int r22, int r23) {
        /*
            Method dump skipped, instructions count: 270
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yw7.c(ww7, long, int, int, int):void");
    }

    @Override // defpackage.e75
    public final void d(long j, long j2) {
        this.S0 = -9223372036854775807L;
        this.X0 = 0;
        c74 c74Var = this.a;
        c74Var.c = 0;
        c74Var.b.clear();
        yze yzeVar = (yze) c74Var.f;
        yzeVar.b = 0;
        yzeVar.c = 0;
        yze yzeVar2 = this.b;
        yzeVar2.b = 0;
        yzeVar2.c = 0;
        h();
        int i = 0;
        while (true) {
            SparseArray sparseArray = this.c;
            if (i >= sparseArray.size()) {
                return;
            }
            fse fseVar = ((ww7) sparseArray.valueAt(i)).U;
            if (fseVar != null) {
                fseVar.b = false;
                fseVar.c = 0;
            }
            i++;
        }
    }

    public final void f(r74 r74Var, int i) {
        ija ijaVar = this.x0;
        if (ijaVar.c >= i) {
            return;
        }
        byte[] bArr = ijaVar.a;
        if (bArr.length < i) {
            ijaVar.b(Math.max(bArr.length * 2, i));
        }
        byte[] bArr2 = ijaVar.a;
        int i2 = ijaVar.c;
        r74Var.i(bArr2, i2, i - i2, false);
        ijaVar.F(i);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:661:0x0d93, code lost:
    
        r19 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:788:0x1079, code lost:
    
        if (r19 == false) goto L799;
     */
    /* JADX WARN: Code restructure failed: missing block: B:789:0x107b, code lost:
    
        r4 = ((defpackage.r74) r44).o;
        r0 = r43;
     */
    /* JADX WARN: Code restructure failed: missing block: B:790:0x1085, code lost:
    
        if (r0.P0 == false) goto L793;
     */
    /* JADX WARN: Code restructure failed: missing block: B:791:0x1087, code lost:
    
        r0.R0 = r4;
        r45.a = r0.Q0;
        r0.P0 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:792:0x1092, code lost:
    
        return 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:793:0x1094, code lost:
    
        r4 = r45;
     */
    /* JADX WARN: Code restructure failed: missing block: B:794:0x1098, code lost:
    
        if (r0.M0 == false) goto L800;
     */
    /* JADX WARN: Code restructure failed: missing block: B:795:0x109a, code lost:
    
        r12 = r0.R0;
        r31 = r2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:796:0x10a2, code lost:
    
        if (r12 == (-1)) goto L850;
     */
    /* JADX WARN: Code restructure failed: missing block: B:797:0x10a4, code lost:
    
        r4.a = r12;
        r0.R0 = -1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:799:0x10aa, code lost:
    
        r0 = r43;
        r4 = r45;
     */
    /* JADX WARN: Code restructure failed: missing block: B:800:0x10ae, code lost:
    
        r31 = r2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:801:0x10b0, code lost:
    
        r4 = r17;
        r10 = r31;
        r2 = r32;
        r3 = r33;
        r5 = r35;
     */
    /* JADX WARN: Code restructure failed: missing block: B:875:?, code lost:
    
        return 1;
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:236:0x0472 A[PHI: r31
  0x0472: PHI (r31v41 java.lang.String) = 
  (r31v7 java.lang.String)
  (r31v8 java.lang.String)
  (r31v9 java.lang.String)
  (r31v10 java.lang.String)
  (r31v11 java.lang.String)
  (r31v12 java.lang.String)
  (r31v13 java.lang.String)
  (r31v14 java.lang.String)
  (r31v15 java.lang.String)
  (r31v16 java.lang.String)
  (r31v17 java.lang.String)
  (r31v18 java.lang.String)
  (r31v19 java.lang.String)
  (r31v20 java.lang.String)
  (r31v21 java.lang.String)
  (r31v22 java.lang.String)
  (r31v23 java.lang.String)
  (r31v24 java.lang.String)
  (r31v25 java.lang.String)
  (r31v26 java.lang.String)
  (r31v27 java.lang.String)
  (r31v28 java.lang.String)
  (r31v29 java.lang.String)
  (r31v30 java.lang.String)
  (r31v31 java.lang.String)
  (r31v32 java.lang.String)
  (r31v33 java.lang.String)
  (r31v34 java.lang.String)
  (r31v35 java.lang.String)
  (r31v36 java.lang.String)
  (r31v37 java.lang.String)
  (r31v38 java.lang.String)
  (r31v42 java.lang.String)
 binds: [B:366:0x0659, B:362:0x064e, B:358:0x0643, B:354:0x0638, B:350:0x062d, B:346:0x0622, B:342:0x0617, B:338:0x060a, B:334:0x05fa, B:330:0x05ea, B:326:0x05da, B:322:0x05ca, B:318:0x05ba, B:314:0x05aa, B:310:0x059a, B:306:0x058a, B:302:0x057a, B:298:0x056a, B:294:0x055a, B:290:0x054a, B:286:0x053a, B:282:0x052a, B:278:0x051a, B:274:0x050a, B:270:0x04fa, B:266:0x04ea, B:262:0x04da, B:258:0x04ca, B:254:0x04ba, B:250:0x04aa, B:246:0x049a, B:242:0x048a, B:235:0x0470] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:529:0x0a9d  */
    /* JADX WARN: Removed duplicated region for block: B:534:0x0ab4  */
    /* JADX WARN: Removed duplicated region for block: B:535:0x0ab6  */
    /* JADX WARN: Removed duplicated region for block: B:538:0x0ac7  */
    /* JADX WARN: Removed duplicated region for block: B:539:0x0ad6  */
    /* JADX WARN: Removed duplicated region for block: B:630:0x0cac  */
    /* JADX WARN: Type inference failed for: r0v106 */
    /* JADX WARN: Type inference failed for: r0v107, types: [java.lang.RuntimeException] */
    /* JADX WARN: Type inference failed for: r0v86, types: [r74] */
    /* JADX WARN: Type inference failed for: r0v99, types: [java.lang.Object, ww7] */
    /* JADX WARN: Type inference failed for: r1v33, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r1v35 */
    /* JADX WARN: Type inference failed for: r1v6 */
    @Override // defpackage.e75
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final int g(defpackage.g75 r44, defpackage.le4 r45) throws androidx.media3.common.ParserException, java.io.EOFException, java.io.InterruptedIOException {
        /*
            Method dump skipped, instructions count: 5176
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yw7.g(g75, le4):int");
    }

    public final void h() {
        this.j1 = 0;
        this.k1 = 0;
        this.l1 = 0;
        this.m1 = false;
        this.n1 = false;
        this.o1 = false;
        this.p1 = 0;
        this.q1 = (byte) 0;
        this.r1 = false;
        this.A0.D(0);
    }

    public final long i(long j) throws ParserException {
        long j2 = this.I0;
        if (j2 == -9223372036854775807L) {
            throw ParserException.a(null, "Can't scale timecode prior to timecodeScale being set.");
        }
        int i = oze.a;
        return oze.a0(j, j2, 1000L, RoundingMode.FLOOR);
    }

    public final int j(r74 r74Var, ww7 ww7Var, int i, boolean z) throws ParserException, EOFException, InterruptedIOException {
        int iC;
        int iC2;
        int i2;
        if ("S_TEXT/UTF8".equals(ww7Var.b)) {
            k(r74Var, t1, i);
            int i3 = this.k1;
            h();
            return i3;
        }
        if ("S_TEXT/ASS".equals(ww7Var.b)) {
            k(r74Var, v1, i);
            int i4 = this.k1;
            h();
            return i4;
        }
        if ("S_TEXT/WEBVTT".equals(ww7Var.b)) {
            k(r74Var, w1, i);
            int i5 = this.k1;
            h();
            return i5;
        }
        bpe bpeVar = ww7Var.Y;
        boolean z2 = this.m1;
        ija ijaVar = this.A0;
        if (!z2) {
            boolean z3 = ww7Var.h;
            ija ijaVar2 = this.x0;
            if (z3) {
                this.f1 &= -1073741825;
                if (!this.n1) {
                    r74Var.i(ijaVar2.a, 0, 1, false);
                    this.j1++;
                    byte b = ijaVar2.a[0];
                    if ((b & 128) == 128) {
                        throw ParserException.a(null, "Extension bit is set in signal byte");
                    }
                    this.q1 = b;
                    this.n1 = true;
                }
                byte b2 = this.q1;
                if ((b2 & 1) == 1) {
                    boolean z4 = (b2 & 2) == 2;
                    this.f1 |= 1073741824;
                    if (!this.r1) {
                        ija ijaVar3 = this.C0;
                        r74Var.i(ijaVar3.a, 0, 8, false);
                        this.j1 += 8;
                        this.r1 = true;
                        ijaVar2.a[0] = (byte) ((z4 ? 128 : 0) | 8);
                        ijaVar2.G(0);
                        bpeVar.b(ijaVar2, 1, 1);
                        this.k1++;
                        ijaVar3.G(0);
                        bpeVar.b(ijaVar3, 8, 1);
                        this.k1 += 8;
                    }
                    if (z4) {
                        if (!this.o1) {
                            r74Var.i(ijaVar2.a, 0, 1, false);
                            this.j1++;
                            ijaVar2.G(0);
                            this.p1 = ijaVar2.u();
                            this.o1 = true;
                        }
                        int i6 = this.p1 * 4;
                        ijaVar2.D(i6);
                        r74Var.i(ijaVar2.a, 0, i6, false);
                        this.j1 += i6;
                        short s = (short) ((this.p1 / 2) + 1);
                        int i7 = (s * 6) + 2;
                        ByteBuffer byteBuffer = this.F0;
                        if (byteBuffer == null || byteBuffer.capacity() < i7) {
                            this.F0 = ByteBuffer.allocate(i7);
                        }
                        this.F0.position(0);
                        this.F0.putShort(s);
                        int i8 = 0;
                        int i9 = 0;
                        while (true) {
                            i2 = this.p1;
                            if (i8 >= i2) {
                                break;
                            }
                            int iY = ijaVar2.y();
                            if (i8 % 2 == 0) {
                                this.F0.putShort((short) (iY - i9));
                            } else {
                                this.F0.putInt(iY - i9);
                            }
                            i8++;
                            i9 = iY;
                        }
                        int i10 = (i - this.j1) - i9;
                        if (i2 % 2 == 1) {
                            this.F0.putInt(i10);
                        } else {
                            this.F0.putShort((short) i10);
                            this.F0.putInt(0);
                        }
                        byte[] bArrArray = this.F0.array();
                        ija ijaVar4 = this.D0;
                        ijaVar4.E(i7, bArrArray);
                        bpeVar.b(ijaVar4, i7, 1);
                        this.k1 += i7;
                    }
                }
            } else {
                byte[] bArr = ww7Var.i;
                if (bArr != null) {
                    ijaVar.E(bArr.length, bArr);
                }
            }
            if ("A_OPUS".equals(ww7Var.b) ? z : ww7Var.f > 0) {
                this.f1 |= 268435456;
                this.E0.D(0);
                int i11 = (ijaVar.c + i) - this.j1;
                ijaVar2.D(4);
                byte[] bArr2 = ijaVar2.a;
                bArr2[0] = (byte) ((i11 >> 24) & 255);
                bArr2[1] = (byte) ((i11 >> 16) & 255);
                bArr2[2] = (byte) ((i11 >> 8) & 255);
                bArr2[3] = (byte) (i11 & 255);
                bpeVar.b(ijaVar2, 4, 2);
                this.k1 += 4;
            }
            this.m1 = true;
        }
        int i12 = i + ijaVar.c;
        if (!"V_MPEG4/ISO/AVC".equals(ww7Var.b) && !"V_MPEGH/ISO/HEVC".equals(ww7Var.b)) {
            if (ww7Var.U != null) {
                oyb.k(ijaVar.c == 0);
                ww7Var.U.f(r74Var);
            }
            while (true) {
                int i13 = this.j1;
                if (i13 >= i12) {
                    break;
                }
                int i14 = i12 - i13;
                int iA = ijaVar.a();
                if (iA > 0) {
                    iC2 = Math.min(i14, iA);
                    bpeVar.b(ijaVar, iC2, 0);
                } else {
                    iC2 = bpeVar.c(r74Var, i14, false);
                }
                this.j1 += iC2;
                this.k1 += iC2;
            }
        } else {
            ija ijaVar5 = this.w0;
            byte[] bArr3 = ijaVar5.a;
            bArr3[0] = 0;
            bArr3[1] = 0;
            bArr3[2] = 0;
            int i15 = ww7Var.Z;
            int i16 = 4 - i15;
            while (this.j1 < i12) {
                int i17 = this.l1;
                if (i17 == 0) {
                    int iMin = Math.min(i15, ijaVar.a());
                    r74Var.i(bArr3, i16 + iMin, i15 - iMin, false);
                    if (iMin > 0) {
                        ijaVar.e(i16, bArr3, iMin);
                    }
                    this.j1 += i15;
                    ijaVar5.G(0);
                    this.l1 = ijaVar5.y();
                    ija ijaVar6 = this.Z;
                    ijaVar6.G(0);
                    bpeVar.b(ijaVar6, 4, 0);
                    this.k1 += 4;
                } else {
                    int iA2 = ijaVar.a();
                    if (iA2 > 0) {
                        iC = Math.min(i17, iA2);
                        bpeVar.b(ijaVar, iC, 0);
                    } else {
                        iC = bpeVar.c(r74Var, i17, false);
                    }
                    this.j1 += iC;
                    this.k1 += iC;
                    this.l1 -= iC;
                }
            }
        }
        if ("A_VORBIS".equals(ww7Var.b)) {
            ija ijaVar7 = this.y0;
            ijaVar7.G(0);
            bpeVar.b(ijaVar7, 4, 0);
            this.k1 += 4;
        }
        int i18 = this.k1;
        h();
        return i18;
    }

    public final void k(r74 r74Var, byte[] bArr, int i) throws EOFException, InterruptedIOException {
        int length = bArr.length + i;
        ija ijaVar = this.B0;
        byte[] bArr2 = ijaVar.a;
        if (bArr2.length < length) {
            byte[] bArrCopyOf = Arrays.copyOf(bArr, length + i);
            ijaVar.E(bArrCopyOf.length, bArrCopyOf);
        } else {
            System.arraycopy(bArr, 0, bArr2, 0, bArr.length);
        }
        r74Var.i(ijaVar.a, bArr.length, i, false);
        ijaVar.G(0);
        ijaVar.F(length);
    }

    @Override // defpackage.e75
    public final boolean n(g75 g75Var) throws EOFException, InterruptedIOException {
        og0 og0Var = new og0(20, (byte) 0);
        long j = ((r74) g75Var).c;
        long j2 = PlaybackStateCompat.ACTION_PLAY_FROM_MEDIA_ID;
        if (j != -1 && j <= PlaybackStateCompat.ACTION_PLAY_FROM_MEDIA_ID) {
            j2 = j;
        }
        int i = (int) j2;
        ija ijaVar = (ija) og0Var.c;
        r74 r74Var = (r74) g75Var;
        r74Var.r(ijaVar.a, 0, 4, false);
        og0Var.b = 4;
        for (long jW = ijaVar.w(); jW != 440786851; jW = ((jW << 8) & (-256)) | (ijaVar.a[0] & 255)) {
            int i2 = og0Var.b + 1;
            og0Var.b = i2;
            if (i2 == i) {
                return false;
            }
            r74Var.r(ijaVar.a, 0, 1, false);
        }
        long jY = og0Var.y(r74Var);
        long j3 = og0Var.b;
        if (jY == Long.MIN_VALUE) {
            return false;
        }
        if (j != -1 && j3 + jY >= j) {
            return false;
        }
        while (true) {
            long j4 = og0Var.b;
            long j5 = j3 + jY;
            if (j4 >= j5) {
                return j4 == j5;
            }
            if (og0Var.y(r74Var) == Long.MIN_VALUE) {
                return false;
            }
            long jY2 = og0Var.y(r74Var);
            if (jY2 < 0 || jY2 > 2147483647L) {
                return false;
            }
            if (jY2 != 0) {
                int i3 = (int) jY2;
                r74Var.b(i3, false);
                og0Var.b += i3;
            }
        }
    }

    @Override // defpackage.e75
    public final void release() {
    }
}
