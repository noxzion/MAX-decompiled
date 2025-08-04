package defpackage;

import java.util.ArrayList;
import java.util.Collection;

/* loaded from: classes.dex */
public interface hu1 extends ms1, lye {
    @Override // defpackage.ms1
    default fu1 a() {
        return p();
    }

    default void b(ft1 ft1Var) {
    }

    default boolean d() {
        return p().g() == 0;
    }

    ns9 f();

    ot1 g();

    default ft1 h() {
        return it1.a;
    }

    default void j(boolean z) {
    }

    void k(Collection collection);

    void l(ArrayList arrayList);

    default boolean n() {
        return true;
    }

    default void o(boolean z) {
    }

    fu1 p();
}
