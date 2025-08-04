package defpackage;

import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Locale;

/* loaded from: classes.dex */
public final class wo6 extends at7 {
    public static final yc5 C0 = new yc5(24);
    public final to6 B0;

    public wo6(to6 to6Var) {
        super(17);
        this.B0 = to6Var;
    }

    public static ul a0(ija ijaVar, int i, int i2) {
        int iS0;
        String strConcat;
        int iU = ijaVar.u();
        Charset charsetP0 = p0(iU);
        int i3 = i - 1;
        byte[] bArr = new byte[i3];
        ijaVar.e(0, bArr, i3);
        if (i2 == 2) {
            strConcat = "image/" + fja.A(new String(bArr, 0, 3, f22.b));
            if ("image/jpg".equals(strConcat)) {
                strConcat = "image/jpeg";
            }
            iS0 = 2;
        } else {
            iS0 = s0(0, bArr);
            String strA = fja.A(new String(bArr, 0, iS0, f22.b));
            strConcat = strA.indexOf(47) == -1 ? "image/".concat(strA) : strA;
        }
        int i4 = bArr[iS0 + 1] & 255;
        int i5 = iS0 + 2;
        int iR0 = r0(i5, bArr, iU);
        String str = new String(bArr, i5, iR0 - i5, charsetP0);
        int iO0 = o0(iU) + iR0;
        return new ul(strConcat, str, i4, i3 <= iO0 ? oze.f : Arrays.copyOfRange(bArr, iO0, i3));
    }

    public static q12 b0(ija ijaVar, int i, int i2, boolean z, int i3, to6 to6Var) {
        int i4 = ijaVar.b;
        int iS0 = s0(i4, ijaVar.a);
        String str = new String(ijaVar.a, i4, iS0 - i4, f22.b);
        ijaVar.G(iS0 + 1);
        int iG = ijaVar.g();
        int iG2 = ijaVar.g();
        long jW = ijaVar.w();
        long j = jW == 4294967295L ? -1L : jW;
        long jW2 = ijaVar.w();
        long j2 = jW2 == 4294967295L ? -1L : jW2;
        ArrayList arrayList = new ArrayList();
        int i5 = i4 + i;
        while (ijaVar.b < i5) {
            yo6 yo6VarE0 = e0(i2, ijaVar, z, i3, to6Var);
            if (yo6VarE0 != null) {
                arrayList.add(yo6VarE0);
            }
        }
        return new q12(str, iG, iG2, j, j2, (yo6[]) arrayList.toArray(new yo6[0]));
    }

    public static s12 c0(ija ijaVar, int i, int i2, boolean z, int i3, to6 to6Var) {
        int i4 = ijaVar.b;
        int iS0 = s0(i4, ijaVar.a);
        String str = new String(ijaVar.a, i4, iS0 - i4, f22.b);
        ijaVar.G(iS0 + 1);
        int iU = ijaVar.u();
        boolean z2 = (iU & 2) != 0;
        boolean z3 = (iU & 1) != 0;
        int iU2 = ijaVar.u();
        String[] strArr = new String[iU2];
        for (int i5 = 0; i5 < iU2; i5++) {
            int i6 = ijaVar.b;
            int iS02 = s0(i6, ijaVar.a);
            strArr[i5] = new String(ijaVar.a, i6, iS02 - i6, f22.b);
            ijaVar.G(iS02 + 1);
        }
        ArrayList arrayList = new ArrayList();
        int i7 = i4 + i;
        while (ijaVar.b < i7) {
            yo6 yo6VarE0 = e0(i2, ijaVar, z, i3, to6Var);
            if (yo6VarE0 != null) {
                arrayList.add(yo6VarE0);
            }
        }
        return new s12(str, z2, z3, strArr, (yo6[]) arrayList.toArray(new yo6[0]));
    }

    public static y33 d0(int i, ija ijaVar) {
        if (i < 4) {
            return null;
        }
        int iU = ijaVar.u();
        Charset charsetP0 = p0(iU);
        byte[] bArr = new byte[3];
        ijaVar.e(0, bArr, 3);
        String str = new String(bArr, 0, 3);
        int i2 = i - 4;
        byte[] bArr2 = new byte[i2];
        ijaVar.e(0, bArr2, i2);
        int iR0 = r0(0, bArr2, iU);
        String str2 = new String(bArr2, 0, iR0, charsetP0);
        int iO0 = o0(iU) + iR0;
        return new y33(str, str2, i0(bArr2, iO0, r0(iO0, bArr2, iU), charsetP0));
    }

    /* JADX WARN: Removed duplicated region for block: B:142:0x0197  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x01b1  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x01c9  */
    /* JADX WARN: Removed duplicated region for block: B:159:0x01d8 A[Catch: all -> 0x010d, Exception | OutOfMemoryError -> 0x0110, TRY_LEAVE, TryCatch #2 {Exception | OutOfMemoryError -> 0x0110, all -> 0x010d, blocks: (B:91:0x0107, B:97:0x0115, B:104:0x012b, B:106:0x0133, B:114:0x014d, B:123:0x0165, B:134:0x0180, B:141:0x0192, B:147:0x01a1, B:152:0x01b9, B:158:0x01d3, B:159:0x01d8), top: B:170:0x00fd }] */
    /* JADX WARN: Removed duplicated region for block: B:166:0x01fb  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static defpackage.yo6 e0(int r18, defpackage.ija r19, boolean r20, int r21, defpackage.to6 r22) {
        /*
            Method dump skipped, instructions count: 546
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wo6.e0(int, ija, boolean, int, to6):yo6");
    }

    public static e76 f0(int i, ija ijaVar) {
        int iU = ijaVar.u();
        Charset charsetP0 = p0(iU);
        int i2 = i - 1;
        byte[] bArr = new byte[i2];
        ijaVar.e(0, bArr, i2);
        int iS0 = s0(0, bArr);
        String strL = c49.l(new String(bArr, 0, iS0, f22.b));
        int i3 = iS0 + 1;
        int iR0 = r0(i3, bArr, iU);
        String strI0 = i0(bArr, i3, iR0, charsetP0);
        int iO0 = o0(iU) + iR0;
        int iR02 = r0(iO0, bArr, iU);
        String strI02 = i0(bArr, iO0, iR02, charsetP0);
        int iO02 = o0(iU) + iR02;
        return new e76(strL, i2 <= iO02 ? oze.f : Arrays.copyOfRange(bArr, iO02, i2), strI0, strI02);
    }

    public static u59 g0(int i, ija ijaVar) {
        int iA = ijaVar.A();
        int iX = ijaVar.x();
        int iX2 = ijaVar.x();
        int iU = ijaVar.u();
        int iU2 = ijaVar.u();
        wx1 wx1Var = new wx1(2);
        wx1Var.p(ijaVar);
        int i2 = ((i - 10) * 8) / (iU + iU2);
        int[] iArr = new int[i2];
        int[] iArr2 = new int[i2];
        for (int i3 = 0; i3 < i2; i3++) {
            int i4 = wx1Var.i(iU);
            int i5 = wx1Var.i(iU2);
            iArr[i3] = i4;
            iArr2[i3] = i5;
        }
        return new u59(iA, iX, iX2, iArr, iArr2);
    }

    public static z3b h0(int i, ija ijaVar) {
        byte[] bArr = new byte[i];
        ijaVar.e(0, bArr, i);
        int iS0 = s0(0, bArr);
        String str = new String(bArr, 0, iS0, f22.b);
        int i2 = iS0 + 1;
        return new z3b(i <= i2 ? oze.f : Arrays.copyOfRange(bArr, i2, i), str);
    }

    public static String i0(byte[] bArr, int i, int i2, Charset charset) {
        return (i2 <= i || i2 > bArr.length) ? "" : new String(bArr, i, i2 - i, charset);
    }

    public static ofe j0(int i, ija ijaVar, String str) {
        if (i < 1) {
            return null;
        }
        int iU = ijaVar.u();
        int i2 = i - 1;
        byte[] bArr = new byte[i2];
        ijaVar.e(0, bArr, i2);
        return new ofe(str, null, k0(iU, bArr, 0));
    }

    public static e8c k0(int i, byte[] bArr, int i2) {
        if (i2 >= bArr.length) {
            return ws6.n("");
        }
        ts6 ts6VarI = ws6.i();
        int iR0 = r0(i2, bArr, i);
        while (i2 < iR0) {
            ts6VarI.a(new String(bArr, i2, iR0 - i2, p0(i)));
            i2 = o0(i) + iR0;
            iR0 = r0(i2, bArr, i);
        }
        e8c e8cVarJ = ts6VarI.j();
        return e8cVarJ.isEmpty() ? ws6.n("") : e8cVarJ;
    }

    public static ofe l0(int i, ija ijaVar) {
        if (i < 1) {
            return null;
        }
        int iU = ijaVar.u();
        int i2 = i - 1;
        byte[] bArr = new byte[i2];
        ijaVar.e(0, bArr, i2);
        int iR0 = r0(0, bArr, iU);
        return new ofe("TXXX", new String(bArr, 0, iR0, p0(iU)), k0(iU, bArr, o0(iU) + iR0));
    }

    public static jye m0(int i, ija ijaVar, String str) {
        byte[] bArr = new byte[i];
        ijaVar.e(0, bArr, i);
        return new jye(str, null, new String(bArr, 0, s0(0, bArr), f22.b));
    }

    public static jye n0(int i, ija ijaVar) {
        if (i < 1) {
            return null;
        }
        int iU = ijaVar.u();
        int i2 = i - 1;
        byte[] bArr = new byte[i2];
        ijaVar.e(0, bArr, i2);
        int iR0 = r0(0, bArr, iU);
        String str = new String(bArr, 0, iR0, p0(iU));
        int iO0 = o0(iU) + iR0;
        return new jye("WXXX", str, i0(bArr, iO0, s0(iO0, bArr), f22.b));
    }

    public static int o0(int i) {
        return (i == 0 || i == 3) ? 1 : 2;
    }

    public static Charset p0(int i) {
        return i != 1 ? i != 2 ? i != 3 ? f22.b : f22.c : f22.d : f22.f;
    }

    public static String q0(int i, int i2, int i3, int i4, int i5) {
        return i == 2 ? String.format(Locale.US, "%c%c%c", Integer.valueOf(i2), Integer.valueOf(i3), Integer.valueOf(i4)) : String.format(Locale.US, "%c%c%c%c", Integer.valueOf(i2), Integer.valueOf(i3), Integer.valueOf(i4), Integer.valueOf(i5));
    }

    public static int r0(int i, byte[] bArr, int i2) {
        int iS0 = s0(i, bArr);
        if (i2 == 0 || i2 == 3) {
            return iS0;
        }
        while (iS0 < bArr.length - 1) {
            if ((iS0 - i) % 2 == 0 && bArr[iS0 + 1] == 0) {
                return iS0;
            }
            iS0 = s0(iS0 + 1, bArr);
        }
        return bArr.length;
    }

    public static int s0(int i, byte[] bArr) {
        while (i < bArr.length) {
            if (bArr[i] == 0) {
                return i;
            }
            i++;
        }
        return bArr.length;
    }

    public static int t0(int i, ija ijaVar) {
        byte[] bArr = ijaVar.a;
        int i2 = ijaVar.b;
        int i3 = i2;
        while (true) {
            int i4 = i3 + 1;
            if (i4 >= i2 + i) {
                return i;
            }
            if ((bArr[i3] & 255) == 255 && bArr[i4] == 0) {
                System.arraycopy(bArr, i3 + 2, bArr, i4, (i - (i3 - i2)) - 2);
                i--;
            }
            i3 = i4;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x007a A[PHI: r3
  0x007a: PHI (r3v16 int) = (r3v5 int), (r3v19 int) binds: [B:42:0x0087, B:33:0x0077] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static boolean u0(defpackage.ija r18, int r19, int r20, boolean r21) {
        /*
            r1 = r18
            r0 = r19
            int r2 = r1.b
        L6:
            int r3 = r18.a()     // Catch: java.lang.Throwable -> L20
            r4 = 1
            r5 = r20
            if (r3 < r5) goto Lac
            r3 = 3
            r6 = 0
            if (r0 < r3) goto L23
            int r7 = r18.g()     // Catch: java.lang.Throwable -> L20
            long r8 = r18.w()     // Catch: java.lang.Throwable -> L20
            int r10 = r18.A()     // Catch: java.lang.Throwable -> L20
            goto L2d
        L20:
            r0 = move-exception
            goto Lb0
        L23:
            int r7 = r18.x()     // Catch: java.lang.Throwable -> L20
            int r8 = r18.x()     // Catch: java.lang.Throwable -> L20
            long r8 = (long) r8
            r10 = r6
        L2d:
            r11 = 0
            if (r7 != 0) goto L3b
            int r7 = (r8 > r11 ? 1 : (r8 == r11 ? 0 : -1))
            if (r7 != 0) goto L3b
            if (r10 != 0) goto L3b
            r1.G(r2)
            return r4
        L3b:
            r7 = 4
            if (r0 != r7) goto L6c
            if (r21 != 0) goto L6c
            r13 = 8421504(0x808080, double:4.160776E-317)
            long r13 = r13 & r8
            int r11 = (r13 > r11 ? 1 : (r13 == r11 ? 0 : -1))
            if (r11 == 0) goto L4c
            r1.G(r2)
            return r6
        L4c:
            r11 = 255(0xff, double:1.26E-321)
            long r13 = r8 & r11
            r15 = 8
            long r15 = r8 >> r15
            long r15 = r15 & r11
            r17 = 7
            long r15 = r15 << r17
            long r13 = r13 | r15
            r15 = 16
            long r15 = r8 >> r15
            long r15 = r15 & r11
            r17 = 14
            long r15 = r15 << r17
            long r13 = r13 | r15
            r15 = 24
            long r8 = r8 >> r15
            long r8 = r8 & r11
            r11 = 21
            long r8 = r8 << r11
            long r8 = r8 | r13
        L6c:
            if (r0 != r7) goto L7c
            r3 = r10 & 64
            if (r3 == 0) goto L74
            r3 = r4
            goto L75
        L74:
            r3 = r6
        L75:
            r7 = r10 & 1
            if (r7 == 0) goto L7a
            goto L8c
        L7a:
            r4 = r6
            goto L8c
        L7c:
            if (r0 != r3) goto L8a
            r3 = r10 & 32
            if (r3 == 0) goto L84
            r3 = r4
            goto L85
        L84:
            r3 = r6
        L85:
            r7 = r10 & 128(0x80, float:1.8E-43)
            if (r7 == 0) goto L7a
            goto L8c
        L8a:
            r3 = r6
            r4 = r3
        L8c:
            if (r4 == 0) goto L90
            int r3 = r3 + 4
        L90:
            long r3 = (long) r3
            int r3 = (r8 > r3 ? 1 : (r8 == r3 ? 0 : -1))
            if (r3 >= 0) goto L99
            r1.G(r2)
            return r6
        L99:
            int r3 = r18.a()     // Catch: java.lang.Throwable -> L20
            long r3 = (long) r3
            int r3 = (r3 > r8 ? 1 : (r3 == r8 ? 0 : -1))
            if (r3 >= 0) goto La6
            r1.G(r2)
            return r6
        La6:
            int r3 = (int) r8
            r1.H(r3)     // Catch: java.lang.Throwable -> L20
            goto L6
        Lac:
            r1.G(r2)
            return r4
        Lb0:
            r1.G(r2)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wo6.u0(ija, int, int, boolean):boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x008a  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0099 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:35:0x009a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final defpackage.a39 Z(int r12, byte[] r13) {
        /*
            r11 = this;
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            ija r1 = new ija
            r1.<init>(r12, r13)
            int r12 = r1.a()
            r13 = 4
            r2 = 2
            r3 = 10
            r4 = 0
            r5 = 1
            r6 = 0
            if (r12 >= r3) goto L1f
            java.lang.String r12 = "Data too short to be an ID3 tag"
            defpackage.ez3.j0(r12)
        L1c:
            r9 = r6
            goto L97
        L1f:
            int r12 = r1.x()
            r7 = 4801587(0x494433, float:6.728456E-39)
            if (r12 == r7) goto L40
            java.lang.Integer r12 = java.lang.Integer.valueOf(r12)
            java.lang.Object[] r12 = new java.lang.Object[]{r12}
            java.lang.String r7 = "%06X"
            java.lang.String r12 = java.lang.String.format(r7, r12)
            java.lang.String r7 = "Unexpected first three bytes of ID3 tag header: 0x"
            java.lang.String r12 = r7.concat(r12)
            defpackage.ez3.j0(r12)
            goto L1c
        L40:
            int r12 = r1.u()
            r1.H(r5)
            int r7 = r1.u()
            int r8 = r1.t()
            if (r12 != r2) goto L5b
            r9 = r7 & 64
            if (r9 == 0) goto L82
            java.lang.String r12 = "Skipped ID3 tag with majorVersion=2 and undefined compression scheme"
            defpackage.ez3.j0(r12)
            goto L1c
        L5b:
            r9 = 3
            if (r12 != r9) goto L6c
            r9 = r7 & 64
            if (r9 == 0) goto L82
            int r9 = r1.g()
            r1.H(r9)
            int r9 = r9 + r13
            int r8 = r8 - r9
            goto L82
        L6c:
            if (r12 != r13) goto L91
            r9 = r7 & 64
            if (r9 == 0) goto L7c
            int r9 = r1.t()
            int r10 = r9 + (-4)
            r1.H(r10)
            int r8 = r8 - r9
        L7c:
            r9 = r7 & 16
            if (r9 == 0) goto L82
            int r8 = r8 + (-10)
        L82:
            if (r12 >= r13) goto L8a
            r7 = r7 & 128(0x80, float:1.8E-43)
            if (r7 == 0) goto L8a
            r7 = r5
            goto L8b
        L8a:
            r7 = r4
        L8b:
            uo6 r9 = new uo6
            r9.<init>(r12, r8, r7)
            goto L97
        L91:
            java.lang.String r7 = "Skipped ID3 tag with unsupported majorVersion="
            defpackage.us8.l(r12, r7)
            goto L1c
        L97:
            if (r9 != 0) goto L9a
            return r6
        L9a:
            int r12 = r1.b
            int r7 = r9.a
            if (r7 != r2) goto La1
            r3 = 6
        La1:
            boolean r2 = r9.b
            int r8 = r9.c
            if (r2 == 0) goto Lab
            int r8 = t0(r8, r1)
        Lab:
            int r12 = r12 + r8
            r1.F(r12)
            boolean r12 = u0(r1, r7, r3, r4)
            if (r12 != 0) goto Lc5
            if (r7 != r13) goto Lbf
            boolean r12 = u0(r1, r13, r3, r5)
            if (r12 == 0) goto Lbf
            r4 = r5
            goto Lc5
        Lbf:
            java.lang.String r11 = "Failed to validate ID3 tag with majorVersion="
            defpackage.us8.l(r7, r11)
            return r6
        Lc5:
            int r12 = r1.a()
            if (r12 < r3) goto Ld7
            to6 r12 = r11.B0
            yo6 r12 = e0(r7, r1, r4, r3, r12)
            if (r12 == 0) goto Lc5
            r0.add(r12)
            goto Lc5
        Ld7:
            a39 r11 = new a39
            r11.<init>(r0)
            return r11
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wo6.Z(int, byte[]):a39");
    }

    @Override // defpackage.at7
    public final a39 m(f39 f39Var, ByteBuffer byteBuffer) {
        return Z(byteBuffer.limit(), byteBuffer.array());
    }
}
