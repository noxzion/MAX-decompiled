package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class yz7 extends l5e implements i26 {
    public int X;
    public final /* synthetic */ i08 Y;
    public final /* synthetic */ long Z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yz7(i08 i08Var, long j, Continuation continuation) {
        super(2, continuation);
        this.Y = i08Var;
        this.Z = j;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((yz7) n((ou3) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        return new yz7(this.Y, this.Z, continuation);
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x00ca A[RETURN] */
    @Override // defpackage.bh0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object o(java.lang.Object r12) {
        /*
            r11 = this;
            pu3 r0 = defpackage.pu3.a
            int r1 = r11.X
            jue r2 = defpackage.jue.a
            r3 = 1
            r4 = 2
            i08 r5 = r11.Y
            if (r1 == 0) goto L21
            if (r1 == r3) goto L1d
            if (r1 != r4) goto L15
            defpackage.wx3.H(r12)
            goto Lcb
        L15:
            java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
            java.lang.String r12 = "call to 'resume' before 'invoke' with coroutine"
            r11.<init>(r12)
            throw r11
        L1d:
            defpackage.wx3.H(r12)
            goto L37
        L21:
            defpackage.wx3.H(r12)
            t97 r12 = r5.c
            java.lang.Object r12 = r12.getValue()
            b29 r12 = (defpackage.b29) r12
            r11.X = r3
            long r6 = r11.Z
            java.lang.Object r12 = r12.a(r6, r11)
            if (r12 != r0) goto L37
            return r0
        L37:
            vo8 r12 = (defpackage.vo8) r12
            if (r12 != 0) goto L3c
            return r2
        L3c:
            wk7 r1 = defpackage.i08.q(r5)
            pwc r1 = r1.f
            java.lang.CharSequence r1 = r1.k
            t97 r6 = r5.o
            java.lang.Object r6 = r6.getValue()
            wk7 r6 = (defpackage.wk7) r6
            pwc r6 = r6.f
            r7 = 0
            r6.k = r7
            pwc r6 = r5.r()
            java.util.ArrayList r6 = r6.d()
            pwc r7 = r5.r()
            r7.getClass()
            boolean r8 = r12.m()
            r9 = 0
            if (r8 == 0) goto L7d
            jj7 r12 = r12.D0
            java.lang.Object r12 = r12.a
            java.util.List r12 = (java.util.List) r12
            lpa r8 = new lpa
            r10 = 25
            r8.<init>(r10)
            java.util.List r12 = defpackage.ek8.s(r12, r8)
            int r12 = r12.size()
            goto L7e
        L7d:
            r12 = r9
        L7e:
            java.util.concurrent.CopyOnWriteArraySet r7 = r7.a
            int r8 = r7.size()
            if (r12 == r8) goto L88
        L86:
            r9 = r3
            goto Lb1
        L88:
            java.util.Iterator r12 = r7.iterator()
        L8c:
            boolean r7 = r12.hasNext()
            if (r7 == 0) goto Lb1
            java.lang.Object r7 = r12.next()
            rwc r7 = (defpackage.rwc) r7
            boolean r8 = r7.f
            tk7 r10 = r7.a
            if (r8 != 0) goto La3
            boolean r8 = r10 instanceof defpackage.mz
            if (r8 == 0) goto La3
            goto L86
        La3:
            kpa r7 = r7.c
            boolean r7 = defpackage.kpa.b(r7, r10)
            if (r7 == 0) goto Lac
            goto L86
        Lac:
            boolean r7 = r10 instanceof defpackage.mz
            if (r7 != 0) goto L8c
            goto L86
        Lb1:
            pz7 r12 = new pz7
            r12.<init>(r1, r6, r9)
            l05 r1 = r5.A0
            defpackage.taf.o(r1, r12)
            vy7 r12 = new vy7
            r12.<init>(r3)
            r11.X = r4
            us0 r1 = r5.x0
            java.lang.Object r11 = r1.o(r12, r11)
            if (r11 != r0) goto Lcb
            return r0
        Lcb:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yz7.o(java.lang.Object):java.lang.Object");
    }
}
