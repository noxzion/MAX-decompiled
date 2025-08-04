package defpackage;

import com.google.android.exoplayer2.ParserException;
import java.util.ArrayList;
import java.util.Arrays;

/* loaded from: classes.dex */
public final class zdf extends lzd {
    public ope o;
    public int p;
    public boolean q;
    public bef r;
    public fte s;

    @Override // defpackage.lzd
    public final void a(long j) {
        this.d = j;
        this.q = j != 0;
        bef befVar = this.r;
        this.p = befVar != null ? befVar.e : 0;
    }

    @Override // defpackage.lzd
    public final long c(yze yzeVar) {
        byte b = yzeVar.a[0];
        if ((b & 1) == 1) {
            return -1L;
        }
        ope opeVar = this.o;
        swb.i(opeVar);
        boolean z = ((ga3[]) opeVar.c)[(b >> 1) & (255 >>> (8 - opeVar.b))].b;
        bef befVar = (bef) opeVar.o;
        int i = !z ? befVar.e : befVar.f;
        long j = this.q ? (this.p + i) / 4 : 0;
        byte[] bArr = yzeVar.a;
        int length = bArr.length;
        int i2 = yzeVar.c + 4;
        if (length < i2) {
            byte[] bArrCopyOf = Arrays.copyOf(bArr, i2);
            yzeVar.F(bArrCopyOf.length, bArrCopyOf);
        } else {
            yzeVar.G(i2);
        }
        byte[] bArr2 = yzeVar.a;
        int i3 = yzeVar.c;
        bArr2[i3 - 4] = (byte) (j & 255);
        bArr2[i3 - 3] = (byte) ((j >>> 8) & 255);
        bArr2[i3 - 2] = (byte) ((j >>> 16) & 255);
        bArr2[i3 - 1] = (byte) ((j >>> 24) & 255);
        this.q = true;
        this.p = i;
        return j;
    }

    @Override // defpackage.lzd
    public final boolean e(yze yzeVar, long j, v2b v2bVar) throws ParserException {
        ope opeVar;
        byte[] bArr;
        int i;
        byte[] bArr2;
        if (this.o != null) {
            ((vu5) v2bVar.b).getClass();
            return false;
        }
        bef befVar = this.r;
        if (befVar == null) {
            r1g.F(1, yzeVar, false);
            yzeVar.n();
            int iV = yzeVar.v();
            int iN = yzeVar.n();
            int iJ = yzeVar.j();
            int i2 = iJ <= 0 ? -1 : iJ;
            int iJ2 = yzeVar.j();
            int i3 = iJ2 <= 0 ? -1 : iJ2;
            yzeVar.j();
            int iV2 = yzeVar.v();
            int iPow = (int) Math.pow(2.0d, iV2 & 15);
            int iPow2 = (int) Math.pow(2.0d, (iV2 & 240) >> 4);
            yzeVar.v();
            this.r = new bef(iV, iN, i2, i3, iPow, iPow2, Arrays.copyOf(yzeVar.a, yzeVar.c));
        } else {
            fte fteVar = this.s;
            if (fteVar == null) {
                this.s = r1g.C(yzeVar, true, true);
            } else {
                int i4 = yzeVar.c;
                byte[] bArr3 = new byte[i4];
                System.arraycopy(yzeVar.a, 0, bArr3, 0, i4);
                int i5 = 5;
                r1g.F(5, yzeVar, false);
                int iV3 = yzeVar.v() + 1;
                wx1 wx1Var = new wx1(5, yzeVar.a);
                wx1Var.t(yzeVar.b * 8);
                int i6 = 0;
                while (i6 < iV3) {
                    if (wx1Var.i(24) != 5653314) {
                        int i7 = (wx1Var.d * 8) + wx1Var.e;
                        StringBuilder sb = new StringBuilder(66);
                        sb.append("expected code book to start with [0x56, 0x43, 0x42] at ");
                        sb.append(i7);
                        throw ParserException.a(null, sb.toString());
                    }
                    int i8 = wx1Var.i(16);
                    int i9 = wx1Var.i(24);
                    long[] jArr = new long[i9];
                    long jFloor = 0;
                    if (wx1Var.h()) {
                        bArr = bArr3;
                        int i10 = wx1Var.i(i5) + 1;
                        int i11 = 0;
                        while (i11 < i9) {
                            int i12 = wx1Var.i(r1g.n(i9 - i11));
                            int i13 = 0;
                            while (i13 < i12 && i11 < i9) {
                                jArr[i11] = i10;
                                i11++;
                                i13++;
                                i12 = i12;
                                fteVar = fteVar;
                            }
                            i10++;
                            fteVar = fteVar;
                        }
                    } else {
                        boolean zH = wx1Var.h();
                        int i14 = 0;
                        while (i14 < i9) {
                            if (zH) {
                                if (wx1Var.h()) {
                                    bArr2 = bArr3;
                                    jArr[i14] = wx1Var.i(i5) + 1;
                                } else {
                                    bArr2 = bArr3;
                                    jArr[i14] = 0;
                                }
                                i = 5;
                            } else {
                                i = i5;
                                bArr2 = bArr3;
                                jArr[i14] = wx1Var.i(i) + 1;
                            }
                            i14++;
                            i5 = i;
                            bArr3 = bArr2;
                        }
                        bArr = bArr3;
                    }
                    fte fteVar2 = fteVar;
                    int i15 = wx1Var.i(4);
                    if (i15 > 2) {
                        StringBuilder sb2 = new StringBuilder(53);
                        sb2.append("lookup type greater than 2 not decodable: ");
                        sb2.append(i15);
                        throw ParserException.a(null, sb2.toString());
                    }
                    if (i15 == 1 || i15 == 2) {
                        wx1Var.t(32);
                        wx1Var.t(32);
                        int i16 = wx1Var.i(4) + 1;
                        wx1Var.t(1);
                        if (i15 != 1) {
                            jFloor = i9 * i8;
                        } else if (i8 != 0) {
                            jFloor = (long) Math.floor(Math.pow(i9, 1.0d / i8));
                        }
                        wx1Var.t((int) (i16 * jFloor));
                    }
                    i6++;
                    bArr3 = bArr;
                    fteVar = fteVar2;
                    i5 = 5;
                }
                fte fteVar3 = fteVar;
                byte[] bArr4 = bArr3;
                int i17 = 6;
                int i18 = wx1Var.i(6) + 1;
                for (int i19 = 0; i19 < i18; i19++) {
                    if (wx1Var.i(16) != 0) {
                        throw ParserException.a(null, "placeholder of time domain transforms not zeroed out");
                    }
                }
                int i20 = wx1Var.i(6) + 1;
                int i21 = 0;
                while (true) {
                    int i22 = 3;
                    if (i21 < i20) {
                        int i23 = wx1Var.i(16);
                        if (i23 == 0) {
                            int i24 = 8;
                            wx1Var.t(8);
                            wx1Var.t(16);
                            wx1Var.t(16);
                            wx1Var.t(6);
                            wx1Var.t(8);
                            int i25 = wx1Var.i(4) + 1;
                            int i26 = 0;
                            while (i26 < i25) {
                                wx1Var.t(i24);
                                i26++;
                                i24 = 8;
                            }
                        } else {
                            if (i23 != 1) {
                                StringBuilder sb3 = new StringBuilder(52);
                                sb3.append("floor type greater than 1 not decodable: ");
                                sb3.append(i23);
                                throw ParserException.a(null, sb3.toString());
                            }
                            int i27 = wx1Var.i(5);
                            int[] iArr = new int[i27];
                            int i28 = -1;
                            for (int i29 = 0; i29 < i27; i29++) {
                                int i30 = wx1Var.i(4);
                                iArr[i29] = i30;
                                if (i30 > i28) {
                                    i28 = i30;
                                }
                            }
                            int i31 = i28 + 1;
                            int[] iArr2 = new int[i31];
                            int i32 = 0;
                            while (i32 < i31) {
                                iArr2[i32] = wx1Var.i(i22) + 1;
                                int i33 = wx1Var.i(2);
                                int i34 = 8;
                                if (i33 > 0) {
                                    wx1Var.t(8);
                                }
                                int i35 = 0;
                                while (i35 < (1 << i33)) {
                                    wx1Var.t(i34);
                                    i35++;
                                    i34 = 8;
                                }
                                i32++;
                                i22 = 3;
                            }
                            wx1Var.t(2);
                            int i36 = wx1Var.i(4);
                            int i37 = 0;
                            int i38 = 0;
                            for (int i39 = 0; i39 < i27; i39++) {
                                i37 += iArr2[iArr[i39]];
                                while (i38 < i37) {
                                    wx1Var.t(i36);
                                    i38++;
                                }
                            }
                        }
                        i21++;
                        i17 = 6;
                    } else {
                        int i40 = wx1Var.i(i17) + 1;
                        int i41 = 0;
                        while (i41 < i40) {
                            if (wx1Var.i(16) > 2) {
                                throw ParserException.a(null, "residueType greater than 2 is not decodable");
                            }
                            wx1Var.t(24);
                            wx1Var.t(24);
                            wx1Var.t(24);
                            int i42 = wx1Var.i(i17) + 1;
                            int i43 = 8;
                            wx1Var.t(8);
                            int[] iArr3 = new int[i42];
                            for (int i44 = 0; i44 < i42; i44++) {
                                iArr3[i44] = ((wx1Var.h() ? wx1Var.i(5) : 0) * 8) + wx1Var.i(3);
                            }
                            int i45 = 0;
                            while (i45 < i42) {
                                int i46 = 0;
                                while (i46 < i43) {
                                    if ((iArr3[i45] & (1 << i46)) != 0) {
                                        wx1Var.t(i43);
                                    }
                                    i46++;
                                    i43 = 8;
                                }
                                i45++;
                                i43 = 8;
                            }
                            i41++;
                            i17 = 6;
                        }
                        int i47 = wx1Var.i(i17) + 1;
                        for (int i48 = 0; i48 < i47; i48++) {
                            if (wx1Var.i(16) == 0) {
                                int i49 = wx1Var.h() ? wx1Var.i(4) + 1 : 1;
                                boolean zH2 = wx1Var.h();
                                int i50 = befVar.a;
                                if (zH2) {
                                    int i51 = wx1Var.i(8) + 1;
                                    for (int i52 = 0; i52 < i51; i52++) {
                                        int i53 = i50 - 1;
                                        wx1Var.t(r1g.n(i53));
                                        wx1Var.t(r1g.n(i53));
                                    }
                                }
                                if (wx1Var.i(2) != 0) {
                                    throw ParserException.a(null, "to reserved bits must be zero after mapping coupling steps");
                                }
                                if (i49 > 1) {
                                    for (int i54 = 0; i54 < i50; i54++) {
                                        wx1Var.t(4);
                                    }
                                }
                                for (int i55 = 0; i55 < i49; i55++) {
                                    wx1Var.t(8);
                                    wx1Var.t(8);
                                    wx1Var.t(8);
                                }
                            }
                        }
                        int i56 = wx1Var.i(6);
                        int i57 = i56 + 1;
                        ga3[] ga3VarArr = new ga3[i57];
                        for (int i58 = 0; i58 < i57; i58++) {
                            boolean zH3 = wx1Var.h();
                            wx1Var.i(16);
                            wx1Var.i(16);
                            wx1Var.i(8);
                            ga3VarArr[i58] = new ga3(9, zH3, false);
                        }
                        if (!wx1Var.h()) {
                            throw ParserException.a(null, "framing bit after modes not set as expected");
                        }
                        opeVar = new ope(befVar, fteVar3, bArr4, ga3VarArr, r1g.n(i56), 13);
                    }
                }
            }
        }
        opeVar = null;
        this.o = opeVar;
        if (opeVar == null) {
            return true;
        }
        ArrayList arrayList = new ArrayList();
        bef befVar2 = (bef) opeVar.o;
        arrayList.add(befVar2.g);
        arrayList.add((byte[]) opeVar.Y);
        y29 y29VarZ = r1g.z(ws6.k((String[]) ((fte) opeVar.X).a));
        tu5 tu5Var = new tu5();
        tu5Var.k = "audio/vorbis";
        tu5Var.f = befVar2.d;
        tu5Var.g = befVar2.c;
        tu5Var.x = befVar2.a;
        tu5Var.y = befVar2.b;
        tu5Var.m = arrayList;
        tu5Var.i = y29VarZ;
        v2bVar.b = new vu5(tu5Var);
        return true;
    }

    @Override // defpackage.lzd
    public final void f(boolean z) {
        super.f(z);
        if (z) {
            this.o = null;
            this.r = null;
            this.s = null;
        }
        this.p = 0;
        this.q = false;
    }
}
