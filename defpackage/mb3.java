package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class mb3 extends l5e implements i26 {
    public Object X;
    public int Y;
    public final /* synthetic */ rb3 Z;
    public final /* synthetic */ String w0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mb3(rb3 rb3Var, String str, Continuation continuation) {
        super(2, continuation);
        this.Z = rb3Var;
        this.w0 = str;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((mb3) n((ou3) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        return new mb3(this.Z, this.w0, continuation);
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x008f A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00cb A[RETURN] */
    @Override // defpackage.bh0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object o(java.lang.Object r12) {
        /*
            r11 = this;
            pu3 r0 = defpackage.pu3.a
            int r1 = r11.Y
            r2 = 5
            r3 = 4
            r4 = 3
            r5 = 1
            r6 = 0
            r7 = 2
            rb3 r8 = r11.Z
            if (r1 == 0) goto L3e
            if (r1 == r5) goto L3a
            if (r1 == r7) goto L32
            if (r1 == r4) goto L2e
            if (r1 == r3) goto L25
            if (r1 != r2) goto L1d
            defpackage.wx3.H(r12)
            goto Lcc
        L1d:
            java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
            java.lang.String r12 = "call to 'resume' before 'invoke' with coroutine"
            r11.<init>(r12)
            throw r11
        L25:
            java.lang.Object r1 = r11.X
            x60 r1 = (defpackage.x60) r1
            defpackage.wx3.H(r12)
            goto Lad
        L2e:
            defpackage.wx3.H(r12)
            goto L90
        L32:
            java.lang.Object r1 = r11.X
            java.lang.String r1 = (java.lang.String) r1
            defpackage.wx3.H(r12)
            goto L7b
        L3a:
            defpackage.wx3.H(r12)
            goto L56
        L3e:
            defpackage.wx3.H(r12)
            t97 r12 = r8.Z
            java.lang.Object r12 = r12.getValue()
            e70 r12 = (defpackage.e70) r12
            java.lang.String r1 = r8.o
            r11.Y = r5
            java.lang.String r5 = r11.w0
            java.lang.Object r12 = r12.a(r5, r1, r11)
            if (r12 != r0) goto L56
            return r0
        L56:
            r1 = r12
            x60 r1 = (defpackage.x60) r1
            java.util.Map r12 = r1.c
            java.lang.String r5 = "LOGIN"
            boolean r12 = r12.containsKey(r5)
            mkd r9 = defpackage.mkd.a
            java.util.Map r10 = r1.c
            if (r12 == 0) goto L98
            java.lang.Object r12 = defpackage.ju7.Q(r10, r5)
            r1 = r12
            java.lang.String r1 = (java.lang.String) r1
            hcd r12 = r8.z0
            r11.X = r1
            r11.Y = r7
            java.lang.Object r12 = r12.a(r9, r11)
            if (r12 != r0) goto L7b
            return r0
        L7b:
            t97 r12 = r8.Y
            java.lang.Object r12 = r12.getValue()
            gp7 r12 = (defpackage.gp7) r12
            r11.X = r6
            r11.Y = r4
            java.lang.String r2 = r8.X
            java.lang.Object r11 = r12.a(r1, r2, r11)
            if (r11 != r0) goto L90
            return r0
        L90:
            l05 r11 = r8.B0
            za3 r12 = defpackage.za3.b
            defpackage.taf.o(r11, r12)
            goto Lcc
        L98:
            java.lang.String r12 = "REGISTER"
            boolean r12 = r10.containsKey(r12)
            if (r12 == 0) goto Lcc
            hcd r12 = r8.z0
            r11.X = r1
            r11.Y = r3
            java.lang.Object r12 = r12.a(r9, r11)
            if (r12 != r0) goto Lad
            return r0
        Lad:
            grd r12 = r8.F0
            lb3 r3 = new lb3
            r3.<init>(r7, r6)
            r4 = 2000(0x7d0, double:9.88E-321)
            bc r12 = defpackage.vx3.n(r12, r4, r3)
            ac r3 = new ac
            r4 = 15
            r3.<init>(r8, r4, r1)
            r11.X = r6
            r11.Y = r2
            java.lang.Object r11 = r12.c(r3, r11)
            if (r11 != r0) goto Lcc
            return r0
        Lcc:
            jue r11 = defpackage.jue.a
            return r11
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.mb3.o(java.lang.Object):java.lang.Object");
    }
}
