package defpackage;

/* loaded from: classes.dex */
public abstract class esf {
    public final nsf a;
    public qy6[] b;

    public esf() {
        this(new nsf());
    }

    public final void a() {
        qy6[] qy6VarArr = this.b;
        if (qy6VarArr != null) {
            qy6 qy6VarF = qy6VarArr[0];
            qy6 qy6VarF2 = qy6VarArr[1];
            nsf nsfVar = this.a;
            if (qy6VarF2 == null) {
                qy6VarF2 = nsfVar.a.f(2);
            }
            if (qy6VarF == null) {
                qy6VarF = nsfVar.a.f(1);
            }
            f(qy6.a(qy6VarF, qy6VarF2));
            qy6 qy6Var = this.b[4];
            if (qy6Var != null) {
                e(qy6Var);
            }
            qy6 qy6Var2 = this.b[5];
            if (qy6Var2 != null) {
                d(qy6Var2);
            }
            qy6 qy6Var3 = this.b[6];
            if (qy6Var3 != null) {
                g(qy6Var3);
            }
        }
    }

    public abstract nsf b();

    public void c(int i, qy6 qy6Var) {
        char c;
        if (this.b == null) {
            this.b = new qy6[9];
        }
        for (int i2 = 1; i2 <= 256; i2 <<= 1) {
            if ((i & i2) != 0) {
                qy6[] qy6VarArr = this.b;
                if (i2 != 1) {
                    c = 2;
                    if (i2 == 2) {
                        c = 1;
                    } else if (i2 != 4) {
                        c = '\b';
                        if (i2 == 8) {
                            c = 3;
                        } else if (i2 == 16) {
                            c = 4;
                        } else if (i2 == 32) {
                            c = 5;
                        } else if (i2 == 64) {
                            c = 6;
                        } else if (i2 == 128) {
                            c = 7;
                        } else if (i2 != 256) {
                            throw new IllegalArgumentException(wn6.h(i2, "type needs to be >= FIRST and <= LAST, type="));
                        }
                    }
                } else {
                    c = 0;
                }
                qy6VarArr[c] = qy6Var;
            }
        }
    }

    public abstract void d(qy6 qy6Var);

    public abstract void e(qy6 qy6Var);

    public abstract void f(qy6 qy6Var);

    public abstract void g(qy6 qy6Var);

    public void h(int i, boolean z) {
    }

    public esf(nsf nsfVar) {
        this.a = nsfVar;
    }
}
