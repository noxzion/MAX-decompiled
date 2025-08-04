package defpackage;

import javax.inject.Provider;

/* loaded from: classes2.dex */
public abstract class mw9 {
    public final l83 a;

    public mw9(l83 l83Var) {
        this.a = l83Var;
    }

    public abstract uk a();

    public abstract nw9 b();

    public abstract jic c();

    public final l83 d() {
        l83 l83Var = new l83();
        l83 l83Var2 = this.a;
        l83Var.a = (ya3) l83Var2.a;
        l83Var.d = (hl) l83Var2.d;
        l83Var.b = (mle) l83Var2.b;
        l83Var.c = (Provider) l83Var2.c;
        l83Var.g = (nl) l83Var2.g;
        l83Var.f = (rl) l83Var2.f;
        l83Var.e = (jj7) l83Var2.e;
        return l83Var;
    }
}
