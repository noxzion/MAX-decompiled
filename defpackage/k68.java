package defpackage;

/* loaded from: classes.dex */
public interface k68 extends pg7 {
    @Override // defpackage.pg7
    default boolean g(pg7 pg7Var) {
        if (!(pg7Var instanceof k68)) {
            return false;
        }
        k68 k68Var = (k68) pg7Var;
        return j() == k68Var.j() && h() == k68Var.h();
    }

    long h();

    long j();

    String x();
}
