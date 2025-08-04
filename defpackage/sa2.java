package defpackage;

import java.util.Collections;
import java.util.Set;

/* loaded from: classes2.dex */
public final class sa2 extends ol implements qce {
    public final long X;
    public final long Y;
    public final long Z;
    public final long o;
    public final int w0;
    public final int x0;
    public final Set y0;
    public final String z0;

    public sa2(long j, long j2, long j3, long j4, long j5, int i, int i2, Set set) {
        super(j);
        this.o = j2;
        this.X = j3;
        this.Y = j4;
        this.Z = j5;
        this.w0 = i;
        this.x0 = i2;
        this.y0 = set;
        this.z0 = sa2.class.getName();
    }

    @Override // defpackage.qce
    public final void c(lbe lbeVar) {
        final eb2 eb2Var = (eb2) lbeVar;
        udd.q(this.z0, "onSuccess: " + eb2Var);
        if (m().B(this.o) == null) {
            return;
        }
        p().g(this.o, ((j2b) r()).a.s(), eb2Var.c());
        final t52 t52VarM = m();
        t52VarM.getClass();
        final int i = eb2Var.X;
        udd.q("t52", "onChatMedia: totalCount = " + i);
        final int i2 = this.x0;
        final int i3 = this.w0;
        final Set set = this.y0;
        final long j = this.Y;
        final long j2 = this.o;
        t52VarM.h(j2, false, new of3() { // from class: y42
            /* JADX WARN: Removed duplicated region for block: B:44:0x012a  */
            /* JADX WARN: Removed duplicated region for block: B:45:0x0137  */
            /* JADX WARN: Removed duplicated region for block: B:48:0x013d  */
            /* JADX WARN: Removed duplicated region for block: B:55:0x016a  */
            /* JADX WARN: Removed duplicated region for block: B:56:0x016d  */
            @Override // defpackage.of3
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct code enable 'Show inconsistent code' option in preferences
            */
            public final void accept(java.lang.Object r20) throws java.lang.Throwable {
                /*
                    Method dump skipped, instructions count: 472
                    To view this dump change 'Code comments level' option to 'DEBUG'
                */
                throw new UnsupportedOperationException("Method not decompiled: defpackage.y42.accept(java.lang.Object):void");
            }
        });
        t52VarM.m.c(new mw2(Collections.singletonList(Long.valueOf(j2)), false));
        l().c(new hc2(this.a, this.Y, this.w0, this.x0, eb2Var.c().size(), this.y0));
    }

    @Override // defpackage.qce
    public final void d(uae uaeVar) {
        l().c(new jh0(this.a, uaeVar));
    }

    @Override // defpackage.ol
    public final ibe i() {
        return new dt(this.X, Long.valueOf(this.Z), this.y0, Integer.valueOf(this.w0), Integer.valueOf(this.x0));
    }
}
