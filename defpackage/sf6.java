package defpackage;

import androidx.media3.common.ParserException;
import java.util.Collections;
import java.util.List;

/* loaded from: classes.dex */
public final class sf6 {
    public final List a;
    public final int b;
    public final int c;
    public final int d;
    public final int e;
    public final int f;
    public final int g;
    public final float h;
    public final int i;
    public final String j;

    public sf6(List list, int i, int i2, int i3, int i4, int i5, int i6, float f, int i7, String str) {
        this.a = list;
        this.b = i;
        this.c = i2;
        this.d = i3;
        this.e = i4;
        this.f = i5;
        this.g = i6;
        this.h = f;
        this.i = i7;
        this.j = str;
    }

    public static sf6 a(ija ijaVar) {
        int i;
        int i2;
        try {
            ijaVar.H(21);
            int iU = ijaVar.u() & 3;
            int iU2 = ijaVar.u();
            int i3 = ijaVar.b;
            int i4 = 0;
            int i5 = 0;
            for (int i6 = 0; i6 < iU2; i6++) {
                ijaVar.H(1);
                int iA = ijaVar.A();
                for (int i7 = 0; i7 < iA; i7++) {
                    int iA2 = ijaVar.A();
                    i5 += iA2 + 4;
                    ijaVar.H(iA2);
                }
            }
            ijaVar.G(i3);
            byte[] bArr = new byte[i5];
            int i8 = -1;
            int i9 = -1;
            int i10 = -1;
            int i11 = -1;
            int i12 = -1;
            int i13 = -1;
            float f = 1.0f;
            String strE = null;
            int i14 = 0;
            int i15 = 0;
            while (i14 < iU2) {
                int iU3 = ijaVar.u() & 63;
                int iA3 = ijaVar.A();
                int i16 = i4;
                while (i16 < iA3) {
                    int iA4 = ijaVar.A();
                    int i17 = iU2;
                    System.arraycopy(pfa.b, i4, bArr, i15, 4);
                    int i18 = i15 + 4;
                    System.arraycopy(ijaVar.a, ijaVar.b, bArr, i18, iA4);
                    if (iU3 == 33 && i16 == 0) {
                        uf9 uf9VarY = pfa.y(i18, bArr, i18 + iA4);
                        int i19 = uf9VarY.e + 8;
                        i9 = uf9VarY.f + 8;
                        i10 = uf9VarY.m;
                        int i20 = uf9VarY.n;
                        int i21 = uf9VarY.o;
                        float f2 = uf9VarY.k;
                        int i22 = uf9VarY.l;
                        i = iU3;
                        i2 = iA3;
                        i8 = i19;
                        strE = a24.e(uf9VarY.a, uf9VarY.b, uf9VarY.c, uf9VarY.d, uf9VarY.g, uf9VarY.h);
                        i12 = i21;
                        i11 = i20;
                        i13 = i22;
                        f = f2;
                    } else {
                        i = iU3;
                        i2 = iA3;
                    }
                    i15 = i18 + iA4;
                    ijaVar.H(iA4);
                    i16++;
                    iU2 = i17;
                    iU3 = i;
                    iA3 = i2;
                    i4 = 0;
                }
                i14++;
                i4 = 0;
            }
            return new sf6(i5 == 0 ? Collections.emptyList() : Collections.singletonList(bArr), iU + 1, i8, i9, i10, i11, i12, f, i13, strE);
        } catch (ArrayIndexOutOfBoundsException e) {
            throw ParserException.a(e, "Error parsing HEVC config");
        }
    }
}
