package defpackage;

/* loaded from: classes.dex */
public interface ape {
    int a(iz3 iz3Var, int i, boolean z);

    void b(long j, int i, int i2, int i3, yoe yoeVar);

    void c(int i, yze yzeVar);

    void d(vu5 vu5Var);

    default int e(iz3 iz3Var, int i, boolean z) {
        return a(iz3Var, i, z);
    }

    default void f(int i, yze yzeVar) {
        c(i, yzeVar);
    }
}
