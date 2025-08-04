package defpackage;

import java.io.IOException;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class mk6 {
    public final v0c b;
    public int e;
    public int f;
    public int g = 4096;
    public final ArrayList a = new ArrayList();
    public re6[] c = new re6[8];
    public int d = 7;

    public mk6(il6 il6Var) {
        this.b = new v0c(il6Var);
    }

    public final int a(int i) {
        int i2;
        int i3 = 0;
        if (i > 0) {
            int length = this.c.length;
            while (true) {
                length--;
                i2 = this.d;
                if (length < i2 || i <= 0) {
                    break;
                }
                int i4 = this.c[length].a;
                i -= i4;
                this.f -= i4;
                this.e--;
                i3++;
            }
            re6[] re6VarArr = this.c;
            System.arraycopy(re6VarArr, i2 + 1, re6VarArr, i2 + 1 + i3, this.e);
            this.d += i3;
        }
        return i3;
    }

    public final uu0 b(int i) throws IOException {
        if (i >= 0) {
            re6[] re6VarArr = ok6.a;
            if (i <= re6VarArr.length - 1) {
                return re6VarArr[i].b;
            }
        }
        int length = this.d + 1 + (i - ok6.a.length);
        if (length >= 0) {
            re6[] re6VarArr2 = this.c;
            if (length < re6VarArr2.length) {
                return re6VarArr2[length].b;
            }
        }
        throw new IOException("Header index too large " + (i + 1));
    }

    public final void c(re6 re6Var) {
        this.a.add(re6Var);
        int i = this.g;
        int i2 = re6Var.a;
        if (i2 > i) {
            cs.W(this.c, null);
            this.d = this.c.length - 1;
            this.e = 0;
            this.f = 0;
            return;
        }
        a((this.f + i2) - i);
        int i3 = this.e + 1;
        re6[] re6VarArr = this.c;
        if (i3 > re6VarArr.length) {
            re6[] re6VarArr2 = new re6[re6VarArr.length * 2];
            System.arraycopy(re6VarArr, 0, re6VarArr2, re6VarArr.length, re6VarArr.length);
            this.d = this.c.length - 1;
            this.c = re6VarArr2;
        }
        int i4 = this.d;
        this.d = i4 - 1;
        this.c[i4] = re6Var;
        this.e++;
        this.f += i2;
    }

    public final uu0 d() {
        int i;
        v0c v0cVar = this.b;
        byte b = v0cVar.readByte();
        byte[] bArr = nze.a;
        int i2 = b & 255;
        int i3 = 0;
        boolean z = (b & 128) == 128;
        long jE = e(i2, 127);
        if (!z) {
            return v0cVar.e(jE);
        }
        wr0 wr0Var = new wr0();
        hw9 hw9Var = zm6.c;
        hw9 hw9Var2 = hw9Var;
        int i4 = 0;
        for (long j = 0; j < jE; j++) {
            byte b2 = v0cVar.readByte();
            byte[] bArr2 = nze.a;
            i3 = (i3 << 8) | (b2 & 255);
            i4 += 8;
            while (i4 >= 8) {
                int i5 = i4 - 8;
                hw9Var2 = ((hw9[]) hw9Var2.o)[(i3 >>> i5) & 255];
                if (((hw9[]) hw9Var2.o) == null) {
                    wr0Var.u0(hw9Var2.b);
                    i4 -= hw9Var2.c;
                    hw9Var2 = hw9Var;
                } else {
                    i4 = i5;
                }
            }
        }
        while (i4 > 0) {
            hw9 hw9Var3 = ((hw9[]) hw9Var2.o)[(i3 << (8 - i4)) & 255];
            if (((hw9[]) hw9Var3.o) != null || (i = hw9Var3.c) > i4) {
                break;
            }
            wr0Var.u0(hw9Var3.b);
            i4 -= i;
            hw9Var2 = hw9Var;
        }
        return wr0Var.e(wr0Var.b);
    }

    public final int e(int i, int i2) {
        int i3 = i & i2;
        if (i3 < i2) {
            return i3;
        }
        int i4 = 0;
        while (true) {
            byte b = this.b.readByte();
            byte[] bArr = nze.a;
            int i5 = b & 255;
            if ((b & 128) == 0) {
                return i2 + (i5 << i4);
            }
            i2 += (b & Byte.MAX_VALUE) << i4;
            i4 += 7;
        }
    }
}
