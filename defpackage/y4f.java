package defpackage;

import org.webrtc.Size;

/* loaded from: classes2.dex */
public final class y4f {
    public final boolean a;
    public final u16 b;
    public final int c;
    public volatile Integer d;
    public volatile Integer e;
    public zna f;
    public Integer g;
    public Integer h;
    public Integer i;

    public y4f(boolean z, int i, h87 h87Var) {
        this.a = z;
        this.b = h87Var;
        this.c = gwf.j(i - (i % 16), 320, 4096);
    }

    public final zna a(int i, int i2) {
        wia wiaVar;
        float f;
        boolean z;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        Integer num = this.d;
        Integer num2 = this.e;
        int iIntValue = this.c;
        if (num != null && num2 != null) {
            iIntValue = Math.min(num.intValue(), num2.intValue());
        } else if (num != null) {
            iIntValue = num.intValue();
        } else if (num2 != null) {
            iIntValue = num2.intValue();
        }
        int iMax = Math.max(i, i2);
        if (iMax > iIntValue) {
            f = iIntValue / iMax;
            int iMin = Math.min(i, i2);
            if (iMin > 0) {
                float f2 = iMin;
                int iX = a24.X(f * f2);
                int i9 = iX % 16;
                if (i9 > 0) {
                    int i10 = (iX - i9) + 16;
                    if (i9 > i10 - iX) {
                        f = i10 / f2;
                    }
                }
            }
            wiaVar = new wia(Integer.valueOf(a24.X(i * f)), Integer.valueOf(a24.X(i2 * f)));
            z = true;
        } else {
            wiaVar = new wia(Integer.valueOf(i), Integer.valueOf(i2));
            f = 1.0f;
            z = false;
        }
        int iIntValue2 = ((Number) wiaVar.a).intValue();
        int iIntValue3 = ((Number) wiaVar.b).intValue();
        int iMax2 = Math.max(iIntValue2, iIntValue3);
        int iMax3 = iMax2 < 320 ? Math.max(320 / iMax2, 2) : 1;
        int i11 = iMax3 == 1 ? iMax2 : iMax2 * iMax3;
        int iMin2 = Math.min(iIntValue2, iIntValue3);
        int i12 = iMax3 == 1 ? iMin2 : iMin2 * iMax3;
        if (i11 < iIntValue) {
            iIntValue = i11 - (i11 % 16);
        }
        int i13 = iIntValue / 16;
        int i14 = i13 * 9;
        int iA = i14 > i12 ? iu7.a(i12, i13, 0) : iu7.a(i14, i13, i12);
        if (iMax3 == 1) {
            iMax2 = iIntValue;
        } else if (iIntValue != i11) {
            iMax2 = a24.X(iIntValue / iMax3);
        }
        if (z) {
            iMax2 = a24.X(iMax2 / f);
        }
        if (iMax3 == 1) {
            iMin2 = iA;
        } else if (iA != i12) {
            iMin2 = a24.X(iA / iMax3);
        }
        if (z) {
            iMin2 = a24.X(iMin2 / f);
        }
        if (i >= i2) {
            i3 = (i - iMax2) / 2;
            i4 = (i2 - iMin2) / 2;
            i6 = iIntValue;
            i5 = iA;
            i8 = iMin2;
            i7 = iMax2;
        } else {
            i3 = (i - iMin2) / 2;
            i4 = (i2 - iMax2) / 2;
            i5 = iIntValue;
            i6 = iA;
            i7 = iMin2;
            i8 = iMax2;
        }
        return new zna(i3, i4, i7, i8, i6, i5, this.a);
    }

    public final Size b(int i, int i2) {
        if (i != 0 && i2 != 0) {
            zna znaVarA = a(i, i2);
            return new Size(znaVarA.g, znaVarA.h);
        }
        this.b.invoke(me4.g("Wrong frame size: ", i, i2, "x"));
        return null;
    }
}
