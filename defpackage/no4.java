package defpackage;

import android.os.Looper;

/* loaded from: classes.dex */
public interface no4 {
    public static final jo4 a = new jo4();

    zn4 a(fo4 fo4Var, xu5 xu5Var);

    default lo4 b(fo4 fo4Var, xu5 xu5Var) {
        return lo4.q;
    }

    void c(Looper looper, cza czaVar);

    int d(xu5 xu5Var);

    default void prepare() {
    }

    default void release() {
    }
}
