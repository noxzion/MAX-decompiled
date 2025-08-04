package defpackage;

import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.List;
import ru.ok.android.api.json.JsonStateException;
import ru.ok.android.api.json.JsonSyntaxException;

/* loaded from: classes2.dex */
public final class lm6 extends t1 {
    public static final byte[] x0 = {110, 117, 108, 108};
    public final MessageDigest X;
    public final jha Y;
    public int Z;
    public final OutputStream a;
    public final List b;
    public final String c;
    public final og0 o = new og0(18, (byte) 0);
    public boolean w0;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v1, types: [cp8] */
    public lm6(OutputStream outputStream, ArrayList arrayList, String str) throws NoSuchAlgorithmException {
        this.a = outputStream;
        this.b = arrayList;
        this.c = str;
        hye hyeVar = new hye(outputStream);
        if (str != null) {
            try {
                MessageDigest messageDigest = MessageDigest.getInstance("MD5");
                this.X = messageDigest;
                hyeVar = new cp8(hyeVar, messageDigest);
            } catch (NoSuchAlgorithmException e) {
                throw new AssertionError(e);
            }
        } else {
            this.X = cl9.a;
        }
        this.Y = new jha(hyeVar);
    }

    @Override // defpackage.t1
    public final void a(String str) {
        m();
        jha jhaVar = this.Y;
        jhaVar.getClass();
        jhaVar.write(str, 0, str.length());
    }

    @Override // defpackage.t1, defpackage.t67
    public final void c0() {
        m();
        if (this.o.t() == 2) {
            this.X.update(x0);
        } else {
            jha jhaVar = this.Y;
            jhaVar.getClass();
            jhaVar.write("null", 0, 4);
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        this.Y.close();
        int iT = this.o.t();
        if (iT != 0 && iT != 2) {
            throw new JsonStateException("Unfinished document");
        }
    }

    @Override // java.io.Flushable
    public final void flush() {
        this.Y.flush();
    }

    @Override // defpackage.t67
    public final t67 g0(String str) {
        int i;
        int iT = this.o.t();
        if ((iT == 0 || iT == 2) && (i = this.Z) >= 0) {
            this.Z = -1;
            while (true) {
                List list = this.b;
                if (i >= list.size()) {
                    break;
                }
                zzd zzdVar = (zzd) list.get(i);
                int iCompareTo = str.compareTo(zzdVar.a);
                if (iCompareTo < 0) {
                    break;
                }
                if (iCompareTo > 0) {
                    zzdVar.a(this);
                }
                i++;
            }
            this.Z = i;
        }
        n(str);
        return this;
    }

    @Override // defpackage.t67
    public final void i(String str) throws IOException {
        m();
        int iT = this.o.t();
        jha jhaVar = this.Y;
        if (iT != 2) {
            z3d.R(str, jhaVar);
            return;
        }
        if (str.length() == 0) {
            this.X.update(x0);
        }
        jhaVar.getClass();
        jhaVar.write(str, 0, str.length());
    }

    @Override // defpackage.t67
    public final void l(InputStreamReader inputStreamReader) throws JsonSyntaxException {
        m();
        og0 og0Var = this.o;
        int iT = og0Var.t();
        jha jhaVar = this.Y;
        if (iT == 2 || iT == 5) {
            d67 d67Var = new d67(inputStreamReader);
            gt0.L(d67Var, jhaVar);
            if (d67Var.S() == 0) {
                return;
            }
            throw JsonSyntaxException.b(d67Var.o, d67Var.m(), d67Var.S());
        }
        if (iT != 6 && iT != 7) {
            throw new JsonStateException("Nesting problem: ".concat(dr9.e(og0Var)));
        }
        d67 d67Var2 = new d67(inputStreamReader);
        gt0.L(d67Var2, jhaVar);
        while (d67Var2.S() != 0) {
            d67Var2.d(44);
            d67Var2.a(jhaVar);
            gt0.L(d67Var2, jhaVar);
        }
    }

    public final void m() {
        og0 og0Var = this.o;
        int iT = og0Var.t();
        if (iT == 1) {
            og0Var.v(2);
            this.a.write(61);
            this.X.update((byte) 61);
            return;
        }
        jha jhaVar = this.Y;
        if (iT == 4) {
            og0Var.v(5);
            jhaVar.write(58);
        } else if (iT == 6) {
            og0Var.v(7);
        } else {
            if (iT != 7) {
                throw new JsonStateException("Nesting problem: ".concat(dr9.e(og0Var)));
            }
            jhaVar.write(44);
        }
    }

    public final void n(String str) {
        og0 og0Var = this.o;
        int iT = og0Var.t();
        jha jhaVar = this.Y;
        if (iT == 0) {
            og0Var.v(1);
            jhaVar.write(str);
            return;
        }
        if (iT == 5) {
            jhaVar.write(44);
            og0Var.v(4);
            z3d.R(str, jhaVar);
        } else if (iT == 2) {
            this.a.write(38);
            og0Var.v(1);
            jhaVar.write(str);
        } else {
            if (iT != 3) {
                throw new JsonStateException("Nesting problem: ".concat(dr9.e(og0Var)));
            }
            og0Var.v(4);
            z3d.R(str, jhaVar);
        }
    }

    @Override // defpackage.t67
    public final void q() {
        og0 og0Var = this.o;
        int iT = og0Var.t();
        if (iT != 3 && iT != 5) {
            throw new JsonStateException("Nesting problem: ".concat(dr9.e(og0Var)));
        }
        og0Var.u();
        this.Y.write(125);
    }

    @Override // defpackage.t67
    public final void s() {
        m();
        this.o.w(3);
        this.Y.write(123);
    }

    @Override // defpackage.t67
    public final void t() {
        og0 og0Var = this.o;
        int iT = og0Var.t();
        if (iT != 6 && iT != 7) {
            throw new JsonStateException("Nesting problem: ".concat(dr9.e(og0Var)));
        }
        og0Var.u();
        this.Y.write(93);
    }

    @Override // defpackage.t67
    public final void u() {
        m();
        this.o.w(6);
        this.Y.write(91);
    }
}
