package defpackage;

import androidx.media3.transformer.ExportException;
import java.util.Objects;

/* loaded from: classes.dex */
public final class o55 {
    public final long a;
    public final long b;
    public final int c;
    public final int d;
    public final int e;
    public final String f;
    public final String g;
    public final int h;
    public final z23 i;
    public final int j;
    public final int k;
    public final int l;
    public final String m;
    public final String n;
    public final int o;
    public final ExportException p;
    public final ws6 q;

    public o55(e8c e8cVar, long j, long j2, int i, int i2, int i3, String str, String str2, int i4, z23 z23Var, int i5, int i6, int i7, String str3, String str4, int i8, ExportException exportException) {
        this.q = e8cVar;
        this.a = j;
        this.b = j2;
        this.c = i;
        this.d = i2;
        this.e = i3;
        this.f = str;
        this.g = str2;
        this.h = i4;
        this.i = z23Var;
        this.j = i5;
        this.k = i6;
        this.l = i7;
        this.m = str3;
        this.n = str4;
        this.o = i8;
        this.p = exportException;
        a(str2, i8, e8cVar, 1);
        a(str4, i8, e8cVar, 2);
    }

    public static void a(String str, int i, e8c e8cVar, int i2) {
        if (str == null || i == 1) {
            return;
        }
        char c = 0;
        po5 po5VarListIterator = e8cVar.listIterator(0);
        while (po5VarListIterator.hasNext()) {
            n55 n55Var = (n55) po5VarListIterator.next();
            if ((i2 == 1 ? n55Var.a : n55Var.b) == null) {
                if (c == 1) {
                    return;
                } else {
                    c = 2;
                }
            } else if (c == 2) {
                return;
            } else {
                c = 1;
            }
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof o55)) {
            return false;
        }
        o55 o55Var = (o55) obj;
        return Objects.equals(this.q, o55Var.q) && this.a == o55Var.a && this.b == o55Var.b && this.c == o55Var.c && this.d == o55Var.d && this.e == o55Var.e && Objects.equals(this.f, o55Var.f) && Objects.equals(this.g, o55Var.g) && this.h == o55Var.h && Objects.equals(this.i, o55Var.i) && this.j == o55Var.j && this.k == o55Var.k && this.l == o55Var.l && Objects.equals(this.m, o55Var.m) && Objects.equals(this.n, o55Var.n) && this.o == o55Var.o && Objects.equals(this.p, o55Var.p);
    }

    public final int hashCode() {
        return Objects.hashCode(this.p) + ((((Objects.hashCode(this.n) + ((Objects.hashCode(this.m) + ((((((((Objects.hashCode(this.i) + ((((Objects.hashCode(this.g) + ((Objects.hashCode(this.f) + (((((((((((Objects.hashCode(this.q) * 31) + ((int) this.a)) * 31) + ((int) this.b)) * 31) + this.c) * 31) + this.d) * 31) + this.e) * 31)) * 31)) * 31) + this.h) * 31)) * 31) + this.j) * 31) + this.k) * 31) + this.l) * 31)) * 31)) * 31) + this.o) * 31);
    }
}
