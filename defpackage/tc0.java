package defpackage;

import com.google.android.exoplayer2.ParserException;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes.dex */
public final class tc0 {
    public final List a;
    public final int b;
    public final int c;
    public final int d;
    public final float e;
    public final String f;

    public tc0(ArrayList arrayList, int i, int i2, int i3, float f, String str) {
        this.a = arrayList;
        this.b = i;
        this.c = i2;
        this.d = i3;
        this.e = f;
        this.f = str;
    }

    public static tc0 a(yze yzeVar) throws ParserException {
        byte[] bArr;
        int i;
        int i2;
        float f;
        String str;
        try {
            yzeVar.I(4);
            int iV = (yzeVar.v() & 3) + 1;
            if (iV == 3) {
                throw new IllegalStateException();
            }
            ArrayList arrayList = new ArrayList();
            int iV2 = yzeVar.v() & 31;
            int i3 = 0;
            while (true) {
                bArr = ez3.a;
                if (i3 >= iV2) {
                    break;
                }
                int iA = yzeVar.A();
                int i4 = yzeVar.b;
                yzeVar.I(iA);
                byte[] bArr2 = yzeVar.a;
                byte[] bArr3 = new byte[iA + 4];
                System.arraycopy(bArr, 0, bArr3, 0, 4);
                System.arraycopy(bArr2, i4, bArr3, 4, iA);
                arrayList.add(bArr3);
                i3++;
            }
            int iV3 = yzeVar.v();
            for (int i5 = 0; i5 < iV3; i5++) {
                int iA2 = yzeVar.A();
                int i6 = yzeVar.b;
                yzeVar.I(iA2);
                byte[] bArr4 = yzeVar.a;
                byte[] bArr5 = new byte[iA2 + 4];
                System.arraycopy(bArr, 0, bArr5, 0, 4);
                System.arraycopy(bArr4, i6, bArr5, 4, iA2);
                arrayList.add(bArr5);
            }
            if (iV2 > 0) {
                xf9 xf9VarH = kjd.H(iV, (byte[]) arrayList.get(0), ((byte[]) arrayList.get(0)).length);
                int i7 = xf9VarH.e;
                int i8 = xf9VarH.f;
                float f2 = xf9VarH.g;
                str = String.format("avc1.%02X%02X%02X", Integer.valueOf(xf9VarH.a), Integer.valueOf(xf9VarH.b), Integer.valueOf(xf9VarH.c));
                i = i7;
                i2 = i8;
                f = f2;
            } else {
                i = -1;
                i2 = -1;
                f = 1.0f;
                str = null;
            }
            return new tc0(arrayList, iV, i, i2, f, str);
        } catch (ArrayIndexOutOfBoundsException e) {
            throw ParserException.a(e, "Error parsing AVC config");
        }
    }
}
