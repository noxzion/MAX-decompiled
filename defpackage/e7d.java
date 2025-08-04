package defpackage;

import java.util.BitSet;

/* loaded from: classes2.dex */
public interface e7d extends pg7 {
    public static final t6d U = t6d.a;

    Integer b();

    mge c();

    v6d d();

    mge e();

    b7d f();

    @Override // defpackage.pg7
    default boolean g(pg7 pg7Var) {
        return getItemId() == pg7Var.getItemId();
    }

    mge getTitle();

    default d7d getType() {
        return d7d.b;
    }

    @Override // defpackage.pg7
    /* renamed from: l */
    default int getL0() {
        return 0;
    }

    @Override // defpackage.pg7
    default Object n(Object obj) {
        pg7 pg7Var = (pg7) obj;
        c7d c7dVar = null;
        o7d o7dVar = pg7Var instanceof o7d ? (o7d) pg7Var : null;
        if (o7dVar != null) {
            c7dVar = new c7d(7);
            boolean z = u() != o7dVar.b;
            BitSet bitSet = (BitSet) c7dVar.b;
            bitSet.set(0, z);
            bitSet.set(1, !hhd.f(getTitle(), o7dVar.c));
            bitSet.set(2, getType() != o7dVar.o);
            bitSet.set(3, !hhd.f(c(), o7dVar.X));
            bitSet.set(4, !hhd.f(b(), o7dVar.Y));
            bitSet.set(5, !hhd.f(f(), o7dVar.Z));
            bitSet.set(6, !hhd.f(d(), o7dVar.w0));
            bitSet.set(7, !hhd.f(e(), o7dVar.x0));
            bitSet.set(8, q() != o7dVar.y0);
        }
        return c7dVar;
    }

    default int q() {
        return a24.X(8 * dh4.c().getDisplayMetrics().density);
    }

    default r6d s() {
        return null;
    }

    int u();
}
