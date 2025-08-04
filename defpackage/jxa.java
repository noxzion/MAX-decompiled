package defpackage;

import java.io.IOException;
import java.io.InputStreamReader;
import java.io.Writer;
import java.util.NoSuchElementException;
import ru.ok.android.api.json.JsonStateException;
import ru.ok.android.api.json.JsonSyntaxException;

/* loaded from: classes2.dex */
public final class jxa extends t1 {
    public final Writer a;
    public final og0 b;

    public jxa(Writer writer) {
        og0 og0Var = new og0(18, (byte) 0);
        this.b = og0Var;
        this.a = writer;
        og0Var.w(0);
    }

    public static String o(og0 og0Var) {
        int[] iArr;
        StringBuilder sb = new StringBuilder();
        int i = og0Var.b;
        if (i < 0) {
            throw new IllegalArgumentException(wn6.h(i, "Illegal Capacity: "));
        }
        int[] iArr2 = new int[Math.max(i, 8)];
        int i2 = 0;
        while (og0Var.b != 0) {
            int iU = og0Var.u();
            int length = iArr2.length;
            if (i2 < length) {
                iArr = iArr2;
            } else {
                iArr = new int[length * 2];
                System.arraycopy(iArr2, 0, iArr, 0, length);
                iArr2 = iArr;
            }
            iArr2[i2] = iU;
            i2++;
            iArr2 = iArr;
        }
        while (i2 != 0) {
            if (i2 == 0) {
                throw new NoSuchElementException();
            }
            i2--;
            int i3 = iArr2[i2];
            String str = "";
            switch (i3) {
                case 0:
                case 1:
                    break;
                case 2:
                case 3:
                    str = "[";
                    break;
                case 4:
                case 6:
                    str = "{";
                    break;
                case 5:
                    str = "{:";
                    break;
                default:
                    throw new IllegalArgumentException(wn6.h(i3, ""));
            }
            sb.append(str);
            og0Var.w(i3);
        }
        return sb.toString();
    }

    @Override // defpackage.t1
    public final void a(String str) throws IOException {
        m();
        this.a.write(str);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        this.a.close();
        if (this.b.t() != 1) {
            throw new JsonStateException("Unfinished document");
        }
    }

    @Override // java.io.Flushable
    public final void flush() throws IOException {
        this.a.flush();
    }

    @Override // defpackage.t67
    public final t67 g0(String str) throws IOException {
        og0 og0Var = this.b;
        int iT = og0Var.t();
        Writer writer = this.a;
        if (iT == 6) {
            writer.write(44);
        } else if (iT != 4) {
            throw new JsonStateException("Nesting problem: " + o(og0Var));
        }
        og0Var.v(5);
        z3d.R(str, writer);
        return this;
    }

    @Override // defpackage.t67
    public final void i(String str) throws IOException {
        m();
        z3d.R(str, this.a);
    }

    @Override // defpackage.t67
    public final void l(InputStreamReader inputStreamReader) throws IOException {
        m();
        og0 og0Var = this.b;
        int iT = og0Var.t();
        Writer writer = this.a;
        if (iT == 2 || iT == 3) {
            d67 d67Var = new d67(inputStreamReader);
            gt0.L(d67Var, writer);
            while (d67Var.S() != 0) {
                d67Var.d(44);
                d67Var.a(writer);
                gt0.L(d67Var, writer);
            }
            return;
        }
        if (iT != 6) {
            throw new JsonStateException("Nesting problem: " + o(og0Var));
        }
        d67 d67Var2 = new d67(inputStreamReader);
        gt0.L(d67Var2, writer);
        if (d67Var2.S() == 0) {
            return;
        }
        throw JsonSyntaxException.b(d67Var2.o, d67Var2.m(), d67Var2.S());
    }

    public final void m() throws IOException {
        og0 og0Var = this.b;
        int iT = og0Var.t();
        if (iT == 0) {
            og0Var.v(1);
            return;
        }
        Writer writer = this.a;
        if (iT == 5) {
            writer.write(":");
            og0Var.v(6);
        } else if (iT == 2) {
            og0Var.v(3);
        } else if (iT == 3) {
            writer.write(44);
        } else {
            throw new JsonStateException("Nesting problem: " + o(og0Var));
        }
    }

    public final void n(int i, int i2) {
        og0 og0Var = this.b;
        int iT = og0Var.t();
        if (iT == i2 || iT == i) {
            og0Var.u();
        } else {
            throw new JsonStateException("Nesting problem: " + o(og0Var));
        }
    }

    @Override // defpackage.t67
    public final void q() throws IOException {
        n(4, 6);
        this.a.write(125);
    }

    @Override // defpackage.t67
    public final void s() throws IOException {
        m();
        this.b.w(4);
        this.a.write(123);
    }

    @Override // defpackage.t67
    public final void t() throws IOException {
        n(2, 3);
        this.a.write(93);
    }

    @Override // defpackage.t67
    public final void u() throws IOException {
        m();
        this.b.w(2);
        this.a.write(91);
    }
}
