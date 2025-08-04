package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public abstract class w02 extends p02 {
    public final pj5 o;

    public w02(pj5 pj5Var, hu3 hu3Var, int i, int i2) {
        super(hu3Var, i, i2);
        this.o = pj5Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0070  */
    @Override // defpackage.p02, defpackage.pj5
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object c(defpackage.rj5 r7, kotlin.coroutines.Continuation r8) {
        /*
            r6 = this;
            jue r0 = defpackage.jue.a
            pu3 r1 = defpackage.pu3.a
            int r2 = r6.b
            r3 = -3
            if (r2 != r3) goto L70
            hu3 r2 = r8.getContext()
            java.lang.Boolean r3 = java.lang.Boolean.FALSE
            vg0 r4 = new vg0
            r5 = 10
            r4.<init>(r5)
            hu3 r5 = r6.a
            java.lang.Object r3 = r5.fold(r3, r4)
            java.lang.Boolean r3 = (java.lang.Boolean) r3
            boolean r3 = r3.booleanValue()
            if (r3 != 0) goto L29
            hu3 r3 = r2.plus(r5)
            goto L2e
        L29:
            r3 = 0
            hu3 r3 = defpackage.xie.p(r2, r5, r3)
        L2e:
            boolean r4 = defpackage.hhd.f(r3, r2)
            if (r4 == 0) goto L3c
            java.lang.Object r6 = r6.m(r7, r8)
            if (r6 != r1) goto L77
        L3a:
            r0 = r6
            goto L77
        L3c:
            cqc r4 = defpackage.cqc.c
            fu3 r5 = r3.get(r4)
            fu3 r2 = r2.get(r4)
            boolean r2 = defpackage.hhd.f(r5, r2)
            if (r2 == 0) goto L70
            hu3 r2 = r8.getContext()
            boolean r4 = r7 instanceof defpackage.ayc
            if (r4 != 0) goto L5f
            boolean r4 = r7 instanceof defpackage.bl9
            if (r4 == 0) goto L59
            goto L5f
        L59:
            a40 r4 = new a40
            r4.<init>(r7, r2)
            r7 = r4
        L5f:
            v02 r2 = new v02
            r4 = 0
            r2.<init>(r6, r4)
            java.lang.Object r6 = kotlinx.coroutines.internal.ThreadContextKt.threadContextElements(r3)
            java.lang.Object r6 = defpackage.am7.E(r3, r7, r6, r2, r8)
            if (r6 != r1) goto L77
            goto L3a
        L70:
            java.lang.Object r6 = super.c(r7, r8)
            if (r6 != r1) goto L77
            goto L3a
        L77:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.w02.c(rj5, kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // defpackage.p02
    public final Object h(d5b d5bVar, Continuation continuation) {
        Object objM = m(new ayc(d5bVar), continuation);
        return objM == pu3.a ? objM : jue.a;
    }

    public abstract Object m(rj5 rj5Var, Continuation continuation);

    @Override // defpackage.p02
    public final String toString() {
        return this.o + " -> " + super.toString();
    }
}
