package defpackage;

/* loaded from: classes.dex */
public interface pi7 {
    boolean a();

    default boolean b(long j) {
        throw new IllegalStateException("shouldContinueLoading not implemented");
    }

    void c(cza czaVar);

    void d(cza czaVar);

    default boolean e(long j, boolean z) {
        throw new IllegalStateException("shouldStartPlayback not implemented");
    }

    long f();

    void g(cza czaVar);

    void h(cza czaVar, qi0[] qi0VarArr, g55[] g55VarArr);

    default boolean i(oi7 oi7Var) {
        return b(oi7Var.b);
    }

    l34 j();

    default boolean k(oi7 oi7Var) {
        return e(oi7Var.b, oi7Var.d);
    }
}
