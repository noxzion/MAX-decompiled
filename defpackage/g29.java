package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class g29 extends l5e implements i26 {
    public final /* synthetic */ jv5 A0;
    public Object X;
    public int Y;
    public final /* synthetic */ h29 Z;
    public final /* synthetic */ long w0;
    public final /* synthetic */ CharSequence x0;
    public final /* synthetic */ Long y0;
    public final /* synthetic */ boolean z0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g29(h29 h29Var, long j, CharSequence charSequence, Long l, boolean z, jv5 jv5Var, Continuation continuation) {
        super(2, continuation);
        this.Z = h29Var;
        this.w0 = j;
        this.x0 = charSequence;
        this.y0 = l;
        this.z0 = z;
        this.A0 = jv5Var;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((g29) n((ou3) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        return new g29(this.Z, this.w0, this.x0, this.y0, this.z0, this.A0, continuation);
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0099  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x00a8  */
    @Override // defpackage.bh0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object o(java.lang.Object r17) {
        /*
            r16 = this;
            r0 = r16
            pu3 r1 = defpackage.pu3.a
            int r2 = r0.Y
            r3 = 1
            boolean r4 = r0.z0
            java.lang.CharSequence r5 = r0.x0
            r6 = 2
            long r7 = r0.w0
            h29 r9 = r0.Z
            if (r2 == 0) goto L33
            if (r2 == r3) goto L29
            if (r2 != r6) goto L21
            java.lang.Object r0 = r0.X
            j1d r0 = (defpackage.j1d) r0
            defpackage.wx3.H(r17)
            r2 = r0
            r0 = r17
            goto L8f
        L21:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
            r0.<init>(r1)
            throw r0
        L29:
            java.lang.Object r2 = r0.X
            java.util.List r2 = (java.util.List) r2
            defpackage.wx3.H(r17)
            r3 = r17
            goto L57
        L33:
            defpackage.wx3.H(r17)
            t97 r2 = r9.e
            java.lang.Object r2 = r2.getValue()
            m86 r2 = (defpackage.m86) r2
            java.util.List r2 = r2.b(r5, r7)
            t97 r10 = r9.d
            java.lang.Object r10 = r10.getValue()
            gw8 r10 = (defpackage.gw8) r10
            r0.X = r2
            r0.Y = r3
            java.lang.Long r3 = r0.y0
            java.lang.Object r3 = r10.a(r7, r3, r0)
            if (r3 != r1) goto L57
            return r1
        L57:
            sq8 r3 = (defpackage.sq8) r3
            java.lang.CharSequence r5 = defpackage.h0e.B0(r5)
            java.lang.String r13 = r5.toString()
            h1d r5 = new h1d
            if (r2 != 0) goto L67
            hw4 r2 = defpackage.hw4.a
        L67:
            r15 = r2
            long r11 = r0.w0
            r14 = 1
            r10 = r5
            r10.<init>(r11, r13, r14, r15)
            r5.b = r3
            r2 = r4 ^ 1
            r5.e = r2
            j1d r2 = new j1d
            r2.<init>(r5)
            t97 r3 = r9.c
            java.lang.Object r3 = r3.getValue()
            g86 r3 = (defpackage.g86) r3
            r0.X = r2
            r0.Y = r6
            jv5 r5 = r0.A0
            java.lang.Object r0 = r3.b(r5, r0)
            if (r0 != r1) goto L8f
            return r1
        L8f:
            java.util.List r0 = (java.util.List) r0
            boolean r1 = r0.isEmpty()
            jue r3 = defpackage.jue.a
            if (r1 == 0) goto La8
            t97 r0 = r9.b
            java.lang.Object r0 = r0.getValue()
            luf r0 = (defpackage.luf) r0
            r2.getClass()
            r0.a(r2)
            return r3
        La8:
            lg7 r1 = defpackage.hwf.c()
            r1.add(r2)
            r1.addAll(r0)
            lg7 r0 = defpackage.hwf.a(r1)
            java.util.LinkedList r1 = new java.util.LinkedList
            r1.<init>(r0)
            g0d r0 = new g0d
            r2 = 2
            r0.<init>(r7, r1, r2)
            r0.e = r4
            g1d r1 = new g1d
            r1.<init>(r0)
            t97 r0 = r9.b
            java.lang.Object r0 = r0.getValue()
            luf r0 = (defpackage.luf) r0
            r0.a(r1)
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.g29.o(java.lang.Object):java.lang.Object");
    }
}
