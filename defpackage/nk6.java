package defpackage;

import java.io.EOFException;
import java.util.Arrays;

/* loaded from: classes.dex */
public final class nk6 {
    public boolean b;
    public int f;
    public int g;
    public final wr0 i;
    public final boolean h = true;
    public int a = Integer.MAX_VALUE;
    public int c = 4096;
    public re6[] d = new re6[8];
    public int e = 7;

    public nk6(wr0 wr0Var) {
        this.i = wr0Var;
    }

    public final void a(int i) {
        int i2;
        if (i > 0) {
            int length = this.d.length - 1;
            int i3 = 0;
            while (true) {
                i2 = this.e;
                if (length < i2 || i <= 0) {
                    break;
                }
                int i4 = this.d[length].a;
                i -= i4;
                this.g -= i4;
                this.f--;
                i3++;
                length--;
            }
            re6[] re6VarArr = this.d;
            int i5 = i2 + 1;
            System.arraycopy(re6VarArr, i5, re6VarArr, i5 + i3, this.f);
            re6[] re6VarArr2 = this.d;
            int i6 = this.e + 1;
            Arrays.fill(re6VarArr2, i6, i6 + i3, (Object) null);
            this.e += i3;
        }
    }

    public final void b(re6 re6Var) {
        int i = this.c;
        int i2 = re6Var.a;
        if (i2 > i) {
            cs.W(this.d, null);
            this.e = this.d.length - 1;
            this.f = 0;
            this.g = 0;
            return;
        }
        a((this.g + i2) - i);
        int i3 = this.f + 1;
        re6[] re6VarArr = this.d;
        if (i3 > re6VarArr.length) {
            re6[] re6VarArr2 = new re6[re6VarArr.length * 2];
            System.arraycopy(re6VarArr, 0, re6VarArr2, re6VarArr.length, re6VarArr.length);
            this.e = this.d.length - 1;
            this.d = re6VarArr2;
        }
        int i4 = this.e;
        this.e = i4 - 1;
        this.d[i4] = re6Var;
        this.f++;
        this.g += i2;
    }

    public final void c(uu0 uu0Var) throws EOFException {
        boolean z = this.h;
        wr0 wr0Var = this.i;
        if (z) {
            int[] iArr = zm6.a;
            int iC = uu0Var.c();
            long j = 0;
            for (int i = 0; i < iC; i++) {
                byte bF = uu0Var.f(i);
                byte[] bArr = nze.a;
                j += zm6.b[bF & 255];
            }
            if (((int) ((j + 7) >> 3)) < uu0Var.c()) {
                wr0 wr0Var2 = new wr0();
                int[] iArr2 = zm6.a;
                int iC2 = uu0Var.c();
                long j2 = 0;
                int i2 = 0;
                for (int i3 = 0; i3 < iC2; i3++) {
                    byte bF2 = uu0Var.f(i3);
                    byte[] bArr2 = nze.a;
                    int i4 = bF2 & 255;
                    int i5 = zm6.a[i4];
                    byte b = zm6.b[i4];
                    j2 = (j2 << b) | i5;
                    i2 += b;
                    while (i2 >= 8) {
                        i2 -= 8;
                        wr0Var2.u0((int) (j2 >> i2));
                    }
                }
                if (i2 > 0) {
                    wr0Var2.u0((int) ((255 >>> i2) | (j2 << (8 - i2))));
                }
                uu0 uu0VarE = wr0Var2.e(wr0Var2.b);
                e(uu0VarE.c(), 127, 128);
                wr0Var.getClass();
                uu0VarE.k(wr0Var, uu0VarE.c());
                return;
            }
        }
        e(uu0Var.c(), 127, 0);
        wr0Var.getClass();
        uu0Var.k(wr0Var, uu0Var.c());
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0069  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void d(java.util.ArrayList r14) throws java.io.EOFException {
        /*
            Method dump skipped, instructions count: 245
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.nk6.d(java.util.ArrayList):void");
    }

    public final void e(int i, int i2, int i3) {
        wr0 wr0Var = this.i;
        if (i < i2) {
            wr0Var.u0(i | i3);
            return;
        }
        wr0Var.u0(i3 | i2);
        int i4 = i - i2;
        while (i4 >= 128) {
            wr0Var.u0(128 | (i4 & 127));
            i4 >>>= 7;
        }
        wr0Var.u0(i4);
    }
}
