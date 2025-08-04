package defpackage;

import java.util.List;

/* loaded from: classes2.dex */
public interface pk {
    default long a(gze gzeVar) {
        return ((gy9) this).t(gzeVar, false);
    }

    default void c(int i, List list) {
        gy9 gy9Var = (gy9) this;
        gy9.v(gy9Var, new gt(i, ((j2b) gy9Var.z()).a.n(), o23.t0(list)));
    }
}
