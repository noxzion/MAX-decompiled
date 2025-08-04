package defpackage;

import java.util.Collections;
import java.util.concurrent.TimeUnit;

/* loaded from: classes2.dex */
public final class y0d extends f1d {
    public static final /* synthetic */ int H0 = 0;
    public final dm7 D0;
    public final float E0;
    public final boolean F0;
    public final long G0;

    /* JADX WARN: Code restructure failed: missing block: B:10:0x002a, code lost:
    
        if (r0.b == 0.0d) goto L11;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public y0d(defpackage.x0d r6) {
        /*
            r5 = this;
            r5.<init>(r6)
            dm7 r0 = r6.m
            r5.D0 = r0
            float r1 = r6.n
            r5.E0 = r1
            long r1 = r6.o
            r5.G0 = r1
            r3 = 0
            int r1 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r1 == 0) goto L30
            boolean r0 = r0.a()
            if (r0 == 0) goto L2c
            dm7 r0 = r6.m
            double r1 = r0.a
            r3 = 0
            int r1 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r1 != 0) goto L26
            goto L2c
        L26:
            double r0 = r0.b
            int r0 = (r0 > r3 ? 1 : (r0 == r3 ? 0 : -1))
            if (r0 != 0) goto L30
        L2c:
            r6 = 1
            r5.F0 = r6
            goto L34
        L30:
            boolean r6 = r6.l
            r5.F0 = r6
        L34:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.y0d.<init>(x0d):void");
    }

    @Override // defpackage.f1d
    public final uo8 y() {
        p10 p10Var = new p10();
        long jM = ((lqc) i()).m();
        long j = this.G0;
        long millis = j != Long.MAX_VALUE ? TimeUnit.SECONDS.toMillis(j) + jM : Long.MAX_VALUE;
        w00 w00Var = new w00();
        w00Var.a = this.D0;
        w00Var.g = this.E0;
        w00Var.b = j;
        w00Var.c = jM;
        w00Var.d = millis;
        d0d d0dVar = this.a;
        if (d0dVar == null) {
            d0dVar = null;
        }
        w00Var.f = ((rf4) d0dVar.d.getValue()).a();
        x00 x00VarA = w00Var.a();
        m00 m00Var = new m00();
        m00Var.v = x00VarA;
        m00Var.a = j10.B0;
        if (this.F0) {
            m00Var.i = g10.X;
        }
        p10Var.a = Collections.singletonList(m00Var.a());
        jj7 jj7VarC = p10Var.c();
        uo8 uo8Var = new uo8();
        uo8Var.g = null;
        uo8Var.n = jj7VarC;
        return uo8Var;
    }

    @Override // defpackage.f1d
    public final long z(long j, i22 i22Var) {
        long jZ = super.z(j, i22Var);
        if (this.F0) {
            udd.q("y0d", "specifyLocation, start TaskLocationRequest to define location");
            u().b(new r0d(((lqc) i()).n(), j, this.G0 != 0));
        }
        return jZ;
    }
}
