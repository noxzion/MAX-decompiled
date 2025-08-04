package defpackage;

import androidx.media3.common.ParserException;
import java.util.ArrayList;
import java.util.Arrays;

/* loaded from: classes.dex */
public final class aef extends lzd {
    public ope o;
    public int p;
    public boolean q;
    public bef r;
    public c9 s;

    @Override // defpackage.lzd
    public final void a(long j) {
        this.d = j;
        this.q = j != 0;
        bef befVar = this.r;
        this.p = befVar != null ? befVar.e : 0;
    }

    @Override // defpackage.lzd
    public final long b(ija ijaVar) {
        byte b = ijaVar.a[0];
        if ((b & 1) == 1) {
            return -1L;
        }
        ope opeVar = this.o;
        oyb.l(opeVar);
        boolean z = ((ga3[]) opeVar.c)[(b >> 1) & (255 >>> (8 - opeVar.b))].b;
        bef befVar = (bef) opeVar.o;
        int i = !z ? befVar.e : befVar.f;
        long j = this.q ? (this.p + i) / 4 : 0;
        byte[] bArr = ijaVar.a;
        int length = bArr.length;
        int i2 = ijaVar.c + 4;
        if (length < i2) {
            byte[] bArrCopyOf = Arrays.copyOf(bArr, i2);
            ijaVar.E(bArrCopyOf.length, bArrCopyOf);
        } else {
            ijaVar.F(i2);
        }
        byte[] bArr2 = ijaVar.a;
        int i3 = ijaVar.c;
        bArr2[i3 - 4] = (byte) (j & 255);
        bArr2[i3 - 3] = (byte) ((j >>> 8) & 255);
        bArr2[i3 - 2] = (byte) ((j >>> 16) & 255);
        bArr2[i3 - 1] = (byte) ((j >>> 24) & 255);
        this.q = true;
        this.p = i;
        return j;
    }

    @Override // defpackage.lzd
    public final boolean d(ija ijaVar, long j, j1c j1cVar) throws ParserException {
        ope opeVar;
        if (this.o != null) {
            ((xu5) j1cVar.b).getClass();
            return false;
        }
        bef befVar = this.r;
        int i = 4;
        if (befVar == null) {
            h2g.G(1, ijaVar, false);
            ijaVar.m();
            int iU = ijaVar.u();
            int iM = ijaVar.m();
            int i2 = ijaVar.i();
            int i3 = i2 <= 0 ? -1 : i2;
            int i4 = ijaVar.i();
            int i5 = i4 <= 0 ? -1 : i4;
            ijaVar.i();
            int iU2 = ijaVar.u();
            int iPow = (int) Math.pow(2.0d, iU2 & 15);
            int iPow2 = (int) Math.pow(2.0d, (iU2 & 240) >> 4);
            ijaVar.u();
            this.r = new bef(iU, iM, i3, i5, iPow, iPow2, Arrays.copyOf(ijaVar.a, ijaVar.c));
        } else {
            c9 c9Var = this.s;
            if (c9Var == null) {
                this.s = h2g.x(ijaVar, true, true);
            } else {
                int i6 = ijaVar.c;
                byte[] bArr = new byte[i6];
                System.arraycopy(ijaVar.a, 0, bArr, 0, i6);
                int i7 = 5;
                h2g.G(5, ijaVar, false);
                int iU3 = ijaVar.u() + 1;
                wx1 wx1Var = new wx1(6, ijaVar.a);
                wx1Var.t(ijaVar.b * 8);
                int i8 = 0;
                while (true) {
                    int i9 = 16;
                    if (i8 >= iU3) {
                        int i10 = 6;
                        int i11 = wx1Var.i(6) + 1;
                        for (int i12 = 0; i12 < i11; i12++) {
                            if (wx1Var.i(16) != 0) {
                                throw ParserException.a(null, "placeholder of time domain transforms not zeroed out");
                            }
                        }
                        int i13 = wx1Var.i(6) + 1;
                        int i14 = 0;
                        while (true) {
                            int i15 = 3;
                            if (i14 < i13) {
                                int i16 = wx1Var.i(i9);
                                if (i16 == 0) {
                                    int i17 = 8;
                                    wx1Var.t(8);
                                    wx1Var.t(16);
                                    wx1Var.t(16);
                                    wx1Var.t(6);
                                    wx1Var.t(8);
                                    int i18 = wx1Var.i(4) + 1;
                                    int i19 = 0;
                                    while (i19 < i18) {
                                        wx1Var.t(i17);
                                        i19++;
                                        i17 = 8;
                                    }
                                } else {
                                    if (i16 != 1) {
                                        throw ParserException.a(null, "floor type greater than 1 not decodable: " + i16);
                                    }
                                    int i20 = wx1Var.i(i7);
                                    int[] iArr = new int[i20];
                                    int i21 = -1;
                                    for (int i22 = 0; i22 < i20; i22++) {
                                        int i23 = wx1Var.i(i);
                                        iArr[i22] = i23;
                                        if (i23 > i21) {
                                            i21 = i23;
                                        }
                                    }
                                    int i24 = i21 + 1;
                                    int[] iArr2 = new int[i24];
                                    int i25 = 0;
                                    while (i25 < i24) {
                                        iArr2[i25] = wx1Var.i(i15) + 1;
                                        int i26 = wx1Var.i(2);
                                        int i27 = 8;
                                        if (i26 > 0) {
                                            wx1Var.t(8);
                                        }
                                        int i28 = i24;
                                        int i29 = 0;
                                        while (i29 < (1 << i26)) {
                                            wx1Var.t(i27);
                                            i29++;
                                            i27 = 8;
                                        }
                                        i25++;
                                        i24 = i28;
                                        i15 = 3;
                                    }
                                    wx1Var.t(2);
                                    int i30 = wx1Var.i(4);
                                    int i31 = 0;
                                    int i32 = 0;
                                    for (int i33 = 0; i33 < i20; i33++) {
                                        i31 += iArr2[iArr[i33]];
                                        while (i32 < i31) {
                                            wx1Var.t(i30);
                                            i32++;
                                        }
                                    }
                                }
                                i14++;
                                i10 = 6;
                                i = 4;
                                i9 = 16;
                                i7 = 5;
                            } else {
                                int i34 = wx1Var.i(i10) + 1;
                                int i35 = 0;
                                while (i35 < i34) {
                                    if (wx1Var.i(16) > 2) {
                                        throw ParserException.a(null, "residueType greater than 2 is not decodable");
                                    }
                                    wx1Var.t(24);
                                    wx1Var.t(24);
                                    wx1Var.t(24);
                                    int i36 = wx1Var.i(i10) + 1;
                                    int i37 = 8;
                                    wx1Var.t(8);
                                    int[] iArr3 = new int[i36];
                                    for (int i38 = 0; i38 < i36; i38++) {
                                        iArr3[i38] = ((wx1Var.h() ? wx1Var.i(5) : 0) * 8) + wx1Var.i(3);
                                    }
                                    int i39 = 0;
                                    while (i39 < i36) {
                                        int i40 = 0;
                                        while (i40 < i37) {
                                            if ((iArr3[i39] & (1 << i40)) != 0) {
                                                wx1Var.t(i37);
                                            }
                                            i40++;
                                            i37 = 8;
                                        }
                                        i39++;
                                        i37 = 8;
                                    }
                                    i35++;
                                    i10 = 6;
                                }
                                int i41 = wx1Var.i(i10) + 1;
                                for (int i42 = 0; i42 < i41; i42++) {
                                    int i43 = wx1Var.i(16);
                                    if (i43 != 0) {
                                        ez3.A("mapping type other than 0 not supported: " + i43);
                                    } else {
                                        int i44 = wx1Var.h() ? wx1Var.i(4) + 1 : 1;
                                        boolean zH = wx1Var.h();
                                        int i45 = befVar.a;
                                        if (zH) {
                                            int i46 = wx1Var.i(8) + 1;
                                            for (int i47 = 0; i47 < i46; i47++) {
                                                int i48 = i45 - 1;
                                                wx1Var.t(h2g.n(i48));
                                                wx1Var.t(h2g.n(i48));
                                            }
                                        }
                                        if (wx1Var.i(2) != 0) {
                                            throw ParserException.a(null, "to reserved bits must be zero after mapping coupling steps");
                                        }
                                        if (i44 > 1) {
                                            for (int i49 = 0; i49 < i45; i49++) {
                                                wx1Var.t(4);
                                            }
                                        }
                                        for (int i50 = 0; i50 < i44; i50++) {
                                            wx1Var.t(8);
                                            wx1Var.t(8);
                                            wx1Var.t(8);
                                        }
                                    }
                                }
                                int i51 = wx1Var.i(6);
                                int i52 = i51 + 1;
                                ga3[] ga3VarArr = new ga3[i52];
                                for (int i53 = 0; i53 < i52; i53++) {
                                    boolean zH2 = wx1Var.h();
                                    wx1Var.i(16);
                                    wx1Var.i(16);
                                    wx1Var.i(8);
                                    ga3VarArr[i53] = new ga3(10, zH2, false);
                                }
                                if (!wx1Var.h()) {
                                    throw ParserException.a(null, "framing bit after modes not set as expected");
                                }
                                opeVar = new ope(befVar, c9Var, bArr, ga3VarArr, h2g.n(i51), 14);
                            }
                        }
                    } else {
                        if (wx1Var.i(24) != 5653314) {
                            throw ParserException.a(null, "expected code book to start with [0x56, 0x43, 0x42] at " + ((wx1Var.d * 8) + wx1Var.e));
                        }
                        int i54 = wx1Var.i(16);
                        int i55 = wx1Var.i(24);
                        if (wx1Var.h()) {
                            wx1Var.t(5);
                            for (int i56 = 0; i56 < i55; i56 += wx1Var.i(h2g.n(i55 - i56))) {
                            }
                        } else {
                            boolean zH3 = wx1Var.h();
                            for (int i57 = 0; i57 < i55; i57++) {
                                if (!zH3) {
                                    wx1Var.t(5);
                                } else if (wx1Var.h()) {
                                    wx1Var.t(5);
                                }
                            }
                        }
                        int i58 = wx1Var.i(4);
                        if (i58 > 2) {
                            throw ParserException.a(null, "lookup type greater than 2 not decodable: " + i58);
                        }
                        if (i58 == 1 || i58 == 2) {
                            wx1Var.t(32);
                            wx1Var.t(32);
                            int i59 = wx1Var.i(4) + 1;
                            wx1Var.t(1);
                            wx1Var.t((int) ((i58 == 1 ? i54 != 0 ? (long) Math.floor(Math.pow(i55, 1.0d / i54)) : 0L : i54 * i55) * i59));
                        }
                        i8++;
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
        a39 a39VarV = h2g.v(ws6.k((String[]) ((c9) opeVar.X).b));
        uu5 uu5Var = new uu5();
        uu5Var.m = c49.l("audio/vorbis");
        uu5Var.g = befVar2.d;
        uu5Var.h = befVar2.c;
        uu5Var.A = befVar2.a;
        uu5Var.B = befVar2.b;
        uu5Var.p = arrayList;
        uu5Var.j = a39VarV;
        j1cVar.b = new xu5(uu5Var);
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
