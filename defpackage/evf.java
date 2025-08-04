package defpackage;

import com.fasterxml.jackson.core.JsonGenerationException;
import java.io.IOException;
import java.io.Writer;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.Arrays;

/* loaded from: classes.dex */
public final class evf extends c67 {
    public static final char[] F0 = (char[]) a22.a.clone();
    public char[] A0;
    public int B0;
    public int C0;
    public final int D0;
    public char[] E0;
    public final Writer y0;
    public final char z0;

    public evf(tn6 tn6Var, int i, Writer writer, char c) {
        super(tn6Var, i);
        this.y0 = writer;
        if (tn6Var.g != null) {
            throw new IllegalStateException("Trying to call same allocXxx() method second time");
        }
        char[] cArrA = tn6Var.d.a(1, 0);
        tn6Var.g = cArrA;
        this.A0 = cArrA;
        this.D0 = cArrA.length;
        this.z0 = c;
        if (c != '\"') {
            int[] iArrCopyOf = a22.h;
            if (c != '\"') {
                int[][] iArr = z12.b.a;
                int[] iArr2 = iArr[c];
                if (iArr2 == null) {
                    iArrCopyOf = Arrays.copyOf(iArrCopyOf, 128);
                    if (iArrCopyOf[c] == 0) {
                        iArrCopyOf[c] = -1;
                    }
                    iArr[c] = iArrCopyOf;
                } else {
                    iArrCopyOf = iArr2;
                }
            }
            this.X = iArrCopyOf;
        }
    }

    public final void A0(String str) throws IOException {
        char c;
        s67 s67Var = this.c;
        int i = s67Var.a;
        char c2 = 0;
        if (i == 2) {
            if (s67Var.g) {
                s67Var.g = false;
                s67Var.b++;
                c2 = 2;
            } else {
                c2 = 5;
            }
        } else if (i == 1) {
            int i2 = s67Var.b;
            s67Var.b = i2 + 1;
            if (i2 >= 0) {
                c2 = 1;
            }
        } else {
            int i3 = s67Var.b + 1;
            s67Var.b = i3;
            if (i3 != 0) {
                c2 = 3;
            }
        }
        if (c2 == 1) {
            c = ',';
        } else {
            if (c2 != 2) {
                if (c2 == 3) {
                    if (this.Z != null) {
                        E0(" ");
                        return;
                    }
                    return;
                } else {
                    if (c2 != 5) {
                        return;
                    }
                    b67.d("Can not " + str + ", expecting field name (context: " + s67Var.e() + ")");
                    throw null;
                }
            }
            c = ':';
        }
        if (this.C0 >= this.D0) {
            x0();
        }
        char[] cArr = this.A0;
        int i4 = this.C0;
        this.C0 = i4 + 1;
        cArr[i4] = c;
    }

    public final void B0() throws IOException {
        if (this.C0 + 4 >= this.D0) {
            x0();
        }
        int i = this.C0;
        char[] cArr = this.A0;
        cArr[i] = 'n';
        cArr[i + 1] = 'u';
        cArr[i + 2] = 'l';
        cArr[i + 3] = 'l';
        this.C0 = i + 4;
    }

    public final void C0(String str) throws IOException {
        int i = this.C0;
        int i2 = this.D0;
        if (i >= i2) {
            x0();
        }
        char[] cArr = this.A0;
        int i3 = this.C0;
        this.C0 = i3 + 1;
        char c = this.z0;
        cArr[i3] = c;
        E0(str);
        if (this.C0 >= i2) {
            x0();
        }
        char[] cArr2 = this.A0;
        int i4 = this.C0;
        this.C0 = i4 + 1;
        cArr2[i4] = c;
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x00e8 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00e5  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void D0(java.lang.String r20) throws java.io.IOException {
        /*
            Method dump skipped, instructions count: 302
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.evf.D0(java.lang.String):void");
    }

    public final void E0(String str) throws IOException {
        int length = str.length();
        int i = this.C0;
        int i2 = this.D0;
        int i3 = i2 - i;
        if (i3 == 0) {
            x0();
            i3 = i2 - this.C0;
        }
        if (i3 >= length) {
            str.getChars(0, length, this.A0, this.C0);
            this.C0 += length;
            return;
        }
        int i4 = this.C0;
        int i5 = i2 - i4;
        str.getChars(0, i5, this.A0, i4);
        this.C0 += i5;
        x0();
        int length2 = str.length() - i5;
        while (length2 > i2) {
            int i6 = i5 + i2;
            str.getChars(i5, i6, this.A0, 0);
            this.B0 = 0;
            this.C0 = i2;
            x0();
            length2 -= i2;
            i5 = i6;
        }
        str.getChars(i5, i5 + length2, this.A0, 0);
        this.B0 = 0;
        this.C0 = length2;
    }

    @Override // defpackage.b67
    public final void S(double d) throws IOException {
        if (!this.b) {
            String str = zr9.a;
            if ((!Double.isNaN(d) && !Double.isInfinite(d)) || !u0(a67.QUOTE_NON_NUMERIC_NUMBERS)) {
                A0("write a number");
                E0(String.valueOf(d));
                return;
            }
        }
        r0(String.valueOf(d));
    }

    @Override // defpackage.b67
    public final void U(float f) throws IOException {
        if (!this.b) {
            String str = zr9.a;
            if ((!Float.isNaN(f) && !Float.isInfinite(f)) || !u0(a67.QUOTE_NON_NUMERIC_NUMBERS)) {
                A0("write a number");
                E0(String.valueOf(f));
                return;
            }
        }
        r0(String.valueOf(f));
    }

    @Override // defpackage.b67, java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        if (this.A0 != null && u0(a67.AUTO_CLOSE_JSON_CONTENT)) {
            while (true) {
                s67 s67Var = this.c;
                if (!s67Var.b()) {
                    if (!s67Var.c()) {
                        break;
                    } else {
                        n();
                    }
                } else {
                    m();
                }
            }
        }
        x0();
        this.B0 = 0;
        this.C0 = 0;
        tn6 tn6Var = this.o;
        Writer writer = this.y0;
        if (writer != null) {
            if (tn6Var.c || u0(a67.AUTO_CLOSE_TARGET)) {
                writer.close();
            } else if (u0(a67.FLUSH_PASSED_TO_STREAM)) {
                writer.flush();
            }
        }
        char[] cArr = this.A0;
        if (cArr != null) {
            this.A0 = null;
            char[] cArr2 = tn6Var.g;
            if (cArr != cArr2 && cArr.length < cArr2.length) {
                throw new IllegalArgumentException("Trying to release buffer smaller than original");
            }
            tn6Var.g = null;
            tn6Var.d.b.set(1, cArr);
        }
    }

    @Override // defpackage.b67
    public final void e0(int i) throws IOException {
        A0("write a number");
        boolean z = this.b;
        int i2 = this.D0;
        if (!z) {
            if (this.C0 + 11 >= i2) {
                x0();
            }
            this.C0 = zr9.d(this.A0, i, this.C0);
            return;
        }
        if (this.C0 + 13 >= i2) {
            x0();
        }
        char[] cArr = this.A0;
        int i3 = this.C0;
        int i4 = i3 + 1;
        this.C0 = i4;
        char c = this.z0;
        cArr[i3] = c;
        int iD = zr9.d(cArr, i, i4);
        char[] cArr2 = this.A0;
        this.C0 = iD + 1;
        cArr2[iD] = c;
    }

    @Override // java.io.Flushable
    public final void flush() throws IOException {
        x0();
        Writer writer = this.y0;
        if (writer == null || !u0(a67.FLUSH_PASSED_TO_STREAM)) {
            return;
        }
        writer.flush();
    }

    @Override // defpackage.b67
    public final void g(boolean z) throws IOException {
        int i;
        A0("write a boolean value");
        if (this.C0 + 5 >= this.D0) {
            x0();
        }
        int i2 = this.C0;
        char[] cArr = this.A0;
        if (z) {
            cArr[i2] = 't';
            cArr[i2 + 1] = 'r';
            cArr[i2 + 2] = 'u';
            i = i2 + 3;
            cArr[i] = 'e';
        } else {
            cArr[i2] = 'f';
            cArr[i2 + 1] = 'a';
            cArr[i2 + 2] = 'l';
            cArr[i2 + 3] = 's';
            i = i2 + 4;
            cArr[i] = 'e';
        }
        this.C0 = i + 1;
    }

    @Override // defpackage.b67
    public final void m() throws IOException {
        if (!this.c.b()) {
            b67.d("Current context not Array but ".concat(this.c.e()));
            throw null;
        }
        if (this.C0 >= this.D0) {
            x0();
        }
        char[] cArr = this.A0;
        int i = this.C0;
        this.C0 = i + 1;
        cArr[i] = ']';
        this.c = this.c.c;
    }

    @Override // defpackage.b67
    public final void m0(long j) throws IOException {
        A0("write a number");
        boolean z = this.b;
        int i = this.D0;
        if (!z) {
            if (this.C0 + 21 >= i) {
                x0();
            }
            this.C0 = zr9.e(j, this.A0, this.C0);
            return;
        }
        if (this.C0 + 23 >= i) {
            x0();
        }
        char[] cArr = this.A0;
        int i2 = this.C0;
        int i3 = i2 + 1;
        this.C0 = i3;
        char c = this.z0;
        cArr[i2] = c;
        int iE = zr9.e(j, cArr, i3);
        char[] cArr2 = this.A0;
        this.C0 = iE + 1;
        cArr2[iE] = c;
    }

    @Override // defpackage.b67
    public final void n() throws IOException {
        if (!this.c.c()) {
            b67.d("Current context not Object but ".concat(this.c.e()));
            throw null;
        }
        if (this.C0 >= this.D0) {
            x0();
        }
        char[] cArr = this.A0;
        int i = this.C0;
        this.C0 = i + 1;
        cArr[i] = '}';
        this.c = this.c.c;
    }

    @Override // defpackage.b67
    public final void n0(BigDecimal bigDecimal) throws IOException {
        A0("write a number");
        if (bigDecimal == null) {
            B0();
        } else if (this.b) {
            C0(t0(bigDecimal));
        } else {
            E0(t0(bigDecimal));
        }
    }

    @Override // defpackage.b67
    public final void o(String str) throws IOException {
        char c;
        s67 s67Var = this.c;
        if (s67Var.a != 2 || s67Var.g) {
            c = 4;
        } else {
            s67Var.g = true;
            s67Var.f = str;
            nxc nxcVar = s67Var.d;
            if (nxcVar != null && nxcVar.M(str)) {
                String strI = wn6.i("Duplicate field '", str, "'");
                boolean z = nxcVar.b instanceof b67;
                throw new JsonGenerationException(strI, null, null);
            }
            c = s67Var.b < 0 ? (char) 0 : (char) 1;
        }
        if (c == 4) {
            b67.d("Can not write a field name, expecting a value");
            throw null;
        }
        boolean z2 = c == 1;
        int i = this.C0 + 1;
        int i2 = this.D0;
        if (i >= i2) {
            x0();
        }
        if (z2) {
            char[] cArr = this.A0;
            int i3 = this.C0;
            this.C0 = i3 + 1;
            cArr[i3] = ',';
        }
        if (this.w0) {
            D0(str);
            return;
        }
        char[] cArr2 = this.A0;
        int i4 = this.C0;
        this.C0 = i4 + 1;
        char c2 = this.z0;
        cArr2[i4] = c2;
        D0(str);
        if (this.C0 >= i2) {
            x0();
        }
        char[] cArr3 = this.A0;
        int i5 = this.C0;
        this.C0 = i5 + 1;
        cArr3[i5] = c2;
    }

    @Override // defpackage.b67
    public final void o0(BigInteger bigInteger) throws IOException {
        A0("write a number");
        if (bigInteger == null) {
            B0();
        } else if (this.b) {
            C0(bigInteger.toString());
        } else {
            E0(bigInteger.toString());
        }
    }

    @Override // defpackage.b67
    public final void p0() throws IOException {
        A0("start an array");
        s67 s67Var = this.c;
        s67 s67Var2 = s67Var.e;
        if (s67Var2 == null) {
            nxc nxcVar = s67Var.d;
            s67Var2 = new s67(1, s67Var, nxcVar != null ? new nxc(nxcVar.b) : null);
            s67Var.e = s67Var2;
        } else {
            s67Var2.a = 1;
            s67Var2.b = -1;
            s67Var2.f = null;
            s67Var2.g = false;
            nxc nxcVar2 = s67Var2.d;
            if (nxcVar2 != null) {
                nxcVar2.a = null;
                nxcVar2.c = null;
                nxcVar2.o = null;
            }
        }
        this.c = s67Var2;
        if (this.C0 >= this.D0) {
            x0();
        }
        char[] cArr = this.A0;
        int i = this.C0;
        this.C0 = i + 1;
        cArr[i] = '[';
    }

    @Override // defpackage.b67
    public final void q0() throws IOException {
        A0("start an object");
        s67 s67Var = this.c;
        s67 s67Var2 = s67Var.e;
        if (s67Var2 == null) {
            nxc nxcVar = s67Var.d;
            s67Var2 = new s67(2, s67Var, nxcVar != null ? new nxc(nxcVar.b) : null);
            s67Var.e = s67Var2;
        } else {
            s67Var2.a = 2;
            s67Var2.b = -1;
            s67Var2.f = null;
            s67Var2.g = false;
            nxc nxcVar2 = s67Var2.d;
            if (nxcVar2 != null) {
                nxcVar2.a = null;
                nxcVar2.c = null;
                nxcVar2.o = null;
            }
        }
        this.c = s67Var2;
        if (this.C0 >= this.D0) {
            x0();
        }
        char[] cArr = this.A0;
        int i = this.C0;
        this.C0 = i + 1;
        cArr[i] = '{';
    }

    @Override // defpackage.b67
    public final void r0(String str) throws IOException {
        A0("write a string");
        if (str == null) {
            B0();
            return;
        }
        int i = this.C0;
        int i2 = this.D0;
        if (i >= i2) {
            x0();
        }
        char[] cArr = this.A0;
        int i3 = this.C0;
        this.C0 = i3 + 1;
        char c = this.z0;
        cArr[i3] = c;
        D0(str);
        if (this.C0 >= i2) {
            x0();
        }
        char[] cArr2 = this.A0;
        int i4 = this.C0;
        this.C0 = i4 + 1;
        cArr2[i4] = c;
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0045 A[PHI: r11
  0x0045: PHI (r11v6 int) = (r11v3 int), (r11v7 int) binds: [B:15:0x0041, B:13:0x003e] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // defpackage.b67
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void s0(char[] r17, int r18, int r19) throws java.io.IOException {
        /*
            Method dump skipped, instructions count: 206
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.evf.s0(char[], int, int):void");
    }

    public final char[] v0() {
        char[] cArr = {'\\', 0, '\\', 'u', '0', '0', 0, 0, '\\', 'u', 0, 0, 0, 0};
        this.E0 = cArr;
        return cArr;
    }

    public final void w0(char c, int i) throws IOException {
        int i2;
        int i3 = this.D0;
        if (i >= 0) {
            if (this.C0 + 2 > i3) {
                x0();
            }
            char[] cArr = this.A0;
            int i4 = this.C0;
            int i5 = i4 + 1;
            this.C0 = i5;
            cArr[i4] = '\\';
            this.C0 = i4 + 2;
            cArr[i5] = (char) i;
            return;
        }
        if (i == -2) {
            throw null;
        }
        if (this.C0 + 5 >= i3) {
            x0();
        }
        int i6 = this.C0;
        char[] cArr2 = this.A0;
        cArr2[i6] = '\\';
        int i7 = i6 + 2;
        cArr2[i6 + 1] = 'u';
        char[] cArr3 = F0;
        if (c > 255) {
            int i8 = c >> '\b';
            int i9 = i6 + 3;
            cArr2[i7] = cArr3[(i8 & 255) >> 4];
            i2 = i6 + 4;
            cArr2[i9] = cArr3[i8 & 15];
            c = (char) (c & 255);
        } else {
            int i10 = i6 + 3;
            cArr2[i7] = '0';
            i2 = i6 + 4;
            cArr2[i10] = '0';
        }
        cArr2[i2] = cArr3[c >> 4];
        cArr2[i2 + 1] = cArr3[c & 15];
        this.C0 = i2 + 2;
    }

    public final void x0() throws IOException {
        int i = this.C0;
        int i2 = this.B0;
        int i3 = i - i2;
        if (i3 > 0) {
            this.B0 = 0;
            this.C0 = 0;
            this.y0.write(this.A0, i2, i3);
        }
    }

    public final int y0(char[] cArr, int i, int i2, char c, int i3) throws IOException {
        int i4;
        Writer writer = this.y0;
        if (i3 >= 0) {
            if (i > 1 && i < i2) {
                int i5 = i - 2;
                cArr[i5] = '\\';
                cArr[i - 1] = (char) i3;
                return i5;
            }
            char[] cArrV0 = this.E0;
            if (cArrV0 == null) {
                cArrV0 = v0();
            }
            cArrV0[1] = (char) i3;
            writer.write(cArrV0, 0, 2);
            return i;
        }
        if (i3 == -2) {
            throw null;
        }
        char[] cArr2 = F0;
        if (i <= 5 || i >= i2) {
            char[] cArrV02 = this.E0;
            if (cArrV02 == null) {
                cArrV02 = v0();
            }
            this.B0 = this.C0;
            if (c <= 255) {
                cArrV02[6] = cArr2[c >> 4];
                cArrV02[7] = cArr2[c & 15];
                writer.write(cArrV02, 2, 6);
                return i;
            }
            int i6 = c >> '\b';
            cArrV02[10] = cArr2[(i6 & 255) >> 4];
            cArrV02[11] = cArr2[i6 & 15];
            cArrV02[12] = cArr2[(c & 255) >> 4];
            cArrV02[13] = cArr2[c & 15];
            writer.write(cArrV02, 8, 6);
            return i;
        }
        cArr[i - 6] = '\\';
        int i7 = i - 4;
        cArr[i - 5] = 'u';
        if (c > 255) {
            int i8 = c >> '\b';
            int i9 = i - 3;
            cArr[i7] = cArr2[(i8 & 255) >> 4];
            i4 = i - 2;
            cArr[i9] = cArr2[i8 & 15];
            c = (char) (c & 255);
        } else {
            int i10 = i - 3;
            cArr[i7] = '0';
            i4 = i - 2;
            cArr[i10] = '0';
        }
        cArr[i4] = cArr2[c >> 4];
        cArr[i4 + 1] = cArr2[c & 15];
        return i4 - 4;
    }

    public final void z0(char c, int i) throws IOException {
        int i2;
        Writer writer = this.y0;
        if (i >= 0) {
            int i3 = this.C0;
            if (i3 >= 2) {
                int i4 = i3 - 2;
                this.B0 = i4;
                char[] cArr = this.A0;
                cArr[i4] = '\\';
                cArr[i3 - 1] = (char) i;
                return;
            }
            char[] cArrV0 = this.E0;
            if (cArrV0 == null) {
                cArrV0 = v0();
            }
            this.B0 = this.C0;
            cArrV0[1] = (char) i;
            writer.write(cArrV0, 0, 2);
            return;
        }
        if (i == -2) {
            throw null;
        }
        int i5 = this.C0;
        char[] cArr2 = F0;
        if (i5 < 6) {
            char[] cArrV02 = this.E0;
            if (cArrV02 == null) {
                cArrV02 = v0();
            }
            this.B0 = this.C0;
            if (c <= 255) {
                cArrV02[6] = cArr2[c >> 4];
                cArrV02[7] = cArr2[c & 15];
                writer.write(cArrV02, 2, 6);
                return;
            } else {
                int i6 = c >> '\b';
                cArrV02[10] = cArr2[(i6 & 255) >> 4];
                cArrV02[11] = cArr2[i6 & 15];
                cArrV02[12] = cArr2[(c & 255) >> 4];
                cArrV02[13] = cArr2[c & 15];
                writer.write(cArrV02, 8, 6);
                return;
            }
        }
        char[] cArr3 = this.A0;
        int i7 = i5 - 6;
        this.B0 = i7;
        cArr3[i7] = '\\';
        cArr3[i5 - 5] = 'u';
        if (c > 255) {
            int i8 = c >> '\b';
            cArr3[i5 - 4] = cArr2[(i8 & 255) >> 4];
            i2 = i5 - 3;
            cArr3[i2] = cArr2[i8 & 15];
            c = (char) (c & 255);
        } else {
            cArr3[i5 - 4] = '0';
            i2 = i5 - 3;
            cArr3[i2] = '0';
        }
        cArr3[i2 + 1] = cArr2[c >> 4];
        cArr3[i2 + 2] = cArr2[c & 15];
    }
}
