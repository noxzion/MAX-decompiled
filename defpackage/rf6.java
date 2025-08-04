package defpackage;

import com.google.android.exoplayer2.ParserException;
import java.util.Collections;
import java.util.List;

/* loaded from: classes.dex */
public final class rf6 {
    public final List a;
    public final int b;
    public final float c;
    public final String d;

    public rf6(List list, int i, float f, String str) {
        this.a = list;
        this.b = i;
        this.c = f;
        this.d = str;
    }

    public static rf6 a(yze yzeVar) throws ParserException {
        int i;
        try {
            yzeVar.I(21);
            int iV = yzeVar.v() & 3;
            int iV2 = yzeVar.v();
            int i2 = yzeVar.b;
            int i3 = 0;
            int i4 = 0;
            for (int i5 = 0; i5 < iV2; i5++) {
                yzeVar.I(1);
                int iA = yzeVar.A();
                for (int i6 = 0; i6 < iA; i6++) {
                    int iA2 = yzeVar.A();
                    i4 += iA2 + 4;
                    yzeVar.I(iA2);
                }
            }
            yzeVar.H(i2);
            byte[] bArr = new byte[i4];
            float f = 1.0f;
            String strG = null;
            int i7 = 0;
            int i8 = 0;
            while (i7 < iV2) {
                int iV3 = yzeVar.v() & 127;
                int iA3 = yzeVar.A();
                int i9 = i3;
                while (i9 < iA3) {
                    int iA4 = yzeVar.A();
                    System.arraycopy(kjd.l, i3, bArr, i8, 4);
                    int i10 = i8 + 4;
                    System.arraycopy(yzeVar.a, yzeVar.b, bArr, i10, iA4);
                    if (iV3 == 33 && i9 == 0) {
                        tf9 tf9VarG = kjd.G(i10, bArr, i10 + iA4);
                        float f2 = tf9VarG.g;
                        i = iV2;
                        strG = ez3.g(tf9VarG.a, tf9VarG.b, tf9VarG.c, tf9VarG.d, tf9VarG.e, tf9VarG.f);
                        f = f2;
                    } else {
                        i = iV2;
                    }
                    i8 = i10 + iA4;
                    yzeVar.I(iA4);
                    i9++;
                    iV2 = i;
                    i3 = 0;
                }
                i7++;
                i3 = 0;
            }
            return new rf6(i4 == 0 ? Collections.emptyList() : Collections.singletonList(bArr), iV + 1, f, strG);
        } catch (ArrayIndexOutOfBoundsException e) {
            throw ParserException.a(e, "Error parsing HEVC config");
        }
    }
}
