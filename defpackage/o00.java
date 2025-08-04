package defpackage;

import java.util.Collections;
import java.util.List;

/* loaded from: classes2.dex */
public final class o00 {
    public final String a;
    public final String b;
    public final int c;
    public final int d;
    public final long e;
    public final List f;

    static {
        n00 n00Var = new n00();
        if (n00Var.e == null) {
            n00Var.e = Collections.emptyList();
        }
        new o00(n00Var);
    }

    public o00(n00 n00Var) {
        this.a = n00Var.a;
        this.b = n00Var.c;
        this.c = n00Var.d;
        this.d = n00Var.f;
        this.e = n00Var.b;
        this.f = n00Var.e;
    }

    public final boolean a() {
        return this.d == 3;
    }

    public final boolean b() {
        return c() || a() || this.d == 4;
    }

    public final boolean c() {
        return this.d == 5;
    }

    public final boolean d() {
        return this.c == 2;
    }
}
