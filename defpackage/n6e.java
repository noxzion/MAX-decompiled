package defpackage;

/* loaded from: classes2.dex */
public final class n6e {
    public final t97 a;
    public final t97 b;
    public final t97 c;
    public final t97 d;

    public n6e(t97 t97Var, t97 t97Var2, t97 t97Var3, t97 t97Var4) {
        this.a = t97Var;
        this.b = t97Var4;
        this.c = t97Var2;
        this.d = t97Var3;
    }

    public static final fwe a(n6e n6eVar, ys8 ys8Var) {
        n6eVar.getClass();
        af8 af8Var = new af8();
        String str = ys8Var.f;
        if (str.length() == 0) {
            str = ys8Var.a.c;
        }
        af8Var.d = str;
        af8Var.c = ys8Var.b;
        af8Var.b = ys8Var.d;
        af8Var.a = ys8Var.c;
        return new fwe(af8Var);
    }
}
