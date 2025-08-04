package defpackage;

import android.os.Looper;

/* loaded from: classes.dex */
public interface mo4 {
    public static final io4 a = new io4();

    yn4 a(eo4 eo4Var, vu5 vu5Var);

    int b(vu5 vu5Var);

    void c(Looper looper, bza bzaVar);

    default ko4 d(eo4 eo4Var, vu5 vu5Var) {
        return ko4.p;
    }

    default void prepare() {
    }

    default void release() {
    }
}
