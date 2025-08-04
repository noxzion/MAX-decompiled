package defpackage;

/* loaded from: classes.dex */
public final class oc7 {
    public ob7 a;
    public dc7 b;

    public final void a(nc7 nc7Var, nb7 nb7Var) {
        ob7 ob7VarA = nb7Var.a();
        ob7 ob7Var = this.a;
        if (ob7VarA.compareTo(ob7Var) < 0) {
            ob7Var = ob7VarA;
        }
        this.a = ob7Var;
        this.b.m(nc7Var, nb7Var);
        this.a = ob7VarA;
    }
}
