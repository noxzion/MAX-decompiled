package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class z62 extends l5e implements i26 {
    public /* synthetic */ Object X;
    public final /* synthetic */ n72 Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z62(n72 n72Var, Continuation continuation) {
        super(2, continuation);
        this.Y = n72Var;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        z62 z62Var = (z62) n((rr4) obj, (Continuation) obj2);
        jue jueVar = jue.a;
        z62Var.o(jueVar);
        return jueVar;
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        z62 z62Var = new z62(this.Y, continuation);
        z62Var.X = obj;
        return z62Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0033  */
    @Override // defpackage.bh0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object o(java.lang.Object r11) {
        /*
            r10 = this;
            defpackage.wx3.H(r11)
            java.lang.Object r11 = r10.X
            rr4 r11 = (defpackage.rr4) r11
            n72 r10 = r10.Y
            k77[] r0 = defpackage.n72.E
            r10.getClass()
            x7b r0 = new x7b
            java.lang.String r2 = r11.a
            long r3 = r11.b
            java.lang.String r5 = r11.d
            java.lang.CharSequence r6 = r11.c
            grd r11 = r10.i
            java.lang.Object r11 = r11.getValue()
            rr4 r11 = (defpackage.rr4) r11
            r1 = 0
            if (r11 == 0) goto L33
            grd r7 = r10.j
            java.lang.Object r7 = r7.getValue()
            es4 r7 = (defpackage.es4) r7
            boolean r11 = r11.a(r7)
            r7 = 1
            if (r11 != r7) goto L33
            goto L34
        L33:
            r7 = r1
        L34:
            boolean r8 = r10.p
            r9 = 1
            r1 = r0
            r1.<init>(r2, r3, r5, r6, r7, r8, r9)
            ur4 r11 = r10.f()
            java.util.List r11 = r11.a(r10)
            grd r1 = r10.b
        L45:
            java.lang.Object r2 = r1.getValue()
            r3 = r2
            x7b r3 = (defpackage.x7b) r3
            boolean r2 = r1.b(r2, r0)
            if (r2 == 0) goto L45
            grd r2 = r10.c
        L54:
            java.lang.Object r10 = r2.getValue()
            r0 = r10
            java.util.List r0 = (java.util.List) r0
            boolean r10 = r2.b(r10, r11)
            if (r10 == 0) goto L54
            jue r10 = defpackage.jue.a
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.z62.o(java.lang.Object):java.lang.Object");
    }
}
