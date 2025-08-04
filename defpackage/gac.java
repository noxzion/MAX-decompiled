package defpackage;

import java.util.ArrayList;
import java.util.List;

/* loaded from: classes.dex */
public final class gac extends kac implements wy3 {
    public final muc Y;

    public gac(long j, xu5 xu5Var, List list, muc mucVar, ArrayList arrayList) {
        super(xu5Var, list, mucVar, arrayList);
        this.Y = mucVar;
    }

    @Override // defpackage.wy3
    public final boolean A() {
        return this.Y.j();
    }

    @Override // defpackage.wy3
    public final long C() {
        return this.Y.d;
    }

    @Override // defpackage.wy3
    public final long D(long j) {
        return this.Y.e(j);
    }

    @Override // defpackage.wy3
    public final long E(long j, long j2) {
        return this.Y.c(j, j2);
    }

    @Override // defpackage.kac
    public final String a() {
        return null;
    }

    @Override // defpackage.wy3
    public final long b(long j) {
        return this.Y.h(j);
    }

    @Override // defpackage.kac
    public final wy3 c() {
        return this;
    }

    @Override // defpackage.kac
    public final nxb d() {
        return null;
    }

    @Override // defpackage.wy3
    public final long j(long j, long j2) {
        return this.Y.f(j, j2);
    }

    @Override // defpackage.wy3
    public final long l(long j, long j2) {
        return this.Y.d(j, j2);
    }

    @Override // defpackage.wy3
    public final long n(long j, long j2) {
        muc mucVar = this.Y;
        if (mucVar.f != null) {
            return -9223372036854775807L;
        }
        long jC = mucVar.c(j, j2) + mucVar.d(j, j2);
        return (mucVar.f(jC, j) + mucVar.h(jC)) - mucVar.i;
    }

    @Override // defpackage.wy3
    /* renamed from: p */
    public final nxb mo131p(long j) {
        return this.Y.i(j, this);
    }

    @Override // defpackage.wy3
    public final long v(long j, long j2) {
        return this.Y.g(j, j2);
    }
}
