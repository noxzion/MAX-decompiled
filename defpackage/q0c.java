package defpackage;

import java.util.Set;

/* loaded from: classes.dex */
public interface q0c extends ia3 {
    @Override // defpackage.ia3
    default void b(j9 j9Var) {
        getConfig().b(j9Var);
    }

    @Override // defpackage.ia3
    default Object d(z80 z80Var, Object obj) {
        return getConfig().d(z80Var, obj);
    }

    @Override // defpackage.ia3
    default Set f() {
        return getConfig().f();
    }

    ia3 getConfig();

    @Override // defpackage.ia3
    default Object h(z80 z80Var) {
        return getConfig().h(z80Var);
    }

    @Override // defpackage.ia3
    default Set i(z80 z80Var) {
        return getConfig().i(z80Var);
    }

    @Override // defpackage.ia3
    default Object k(z80 z80Var, ha3 ha3Var) {
        return getConfig().k(z80Var, ha3Var);
    }

    @Override // defpackage.ia3
    default boolean l(z80 z80Var) {
        return getConfig().l(z80Var);
    }

    @Override // defpackage.ia3
    default ha3 m(z80 z80Var) {
        return getConfig().m(z80Var);
    }
}
