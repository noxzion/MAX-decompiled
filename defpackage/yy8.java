package defpackage;

import java.util.List;
import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class yy8 extends l5e implements i26 {
    public i22 X;
    public int Y;
    public final /* synthetic */ zz8 Z;
    public final /* synthetic */ List w0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yy8(zz8 zz8Var, List list, Continuation continuation) {
        super(2, continuation);
        this.Z = zz8Var;
        this.w0 = list;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((yy8) n((ou3) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        return new yy8(this.Z, this.w0, continuation);
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0074  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0076  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0091  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00a4  */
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
            jue r2 = defpackage.jue.a
            r3 = 1
            r4 = 0
            java.util.List r5 = r11.w0
            zz8 r6 = r11.Z
            if (r1 == 0) goto L1e
            if (r1 != r3) goto L16
            i22 r11 = r11.X
            defpackage.wx3.H(r12)
            goto L54
        L16:
            java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
            java.lang.String r12 = "call to 'resume' before 'invoke' with coroutine"
            r11.<init>(r12)
            throw r11
        L1e:
            defpackage.wx3.H(r12)
            t0c r12 = r6.r1
            zqd r12 = r12.a
            java.lang.Object r12 = r12.getValue()
            i22 r12 = (defpackage.i22) r12
            if (r12 != 0) goto L2e
            return r2
        L2e:
            f03 r1 = r6.D0
            lqc r1 = (defpackage.lqc) r1
            long r7 = r1.s()
            o62 r1 = r12.b
            boolean r1 = r1.f(r7)
            if (r1 != 0) goto L5f
            t97 r1 = r6.K0
            java.lang.Object r1 = r1.getValue()
            gn8 r1 = (defpackage.gn8) r1
            r11.X = r12
            r11.Y = r3
            java.lang.Object r11 = r1.a(r5, r11)
            if (r11 != r0) goto L51
            return r0
        L51:
            r10 = r12
            r12 = r11
            r11 = r10
        L54:
            java.lang.Boolean r12 = (java.lang.Boolean) r12
            boolean r12 = r12.booleanValue()
            if (r12 == 0) goto L5e
            r12 = r3
            goto L61
        L5e:
            r12 = r11
        L5f:
            r11 = r12
            r12 = r4
        L61:
            k77[] r0 = defpackage.zz8.I1
            t97 r0 = r6.K0
            java.lang.Object r0 = r0.getValue()
            gn8 r0 = (defpackage.gn8) r0
            r0.getClass()
            boolean r0 = r11.b0()
            if (r0 != 0) goto L76
        L74:
            r11 = r4
            goto L7e
        L76:
            boolean r11 = r11.G()
            if (r11 == 0) goto L7d
            goto L74
        L7d:
            r11 = r3
        L7e:
            kc3 r0 = defpackage.an8.a
            int r0 = r5.size()
            int r1 = defpackage.b7a.b
            dge r7 = new dge
            r7.<init>(r1, r0)
            lg7 r0 = defpackage.hwf.c()
            if (r11 == 0) goto La2
            kc3 r11 = new kc3
            int r1 = defpackage.a7a.m
            int r8 = defpackage.c7a.F
            hge r9 = new hge
            r9.<init>(r8)
            r11.<init>(r1, r9, r3, r4)
            r0.add(r11)
        La2:
            if (r12 == 0) goto Lb5
            kc3 r11 = new kc3
            int r12 = defpackage.a7a.n
            int r1 = defpackage.c7a.E
            hge r8 = new hge
            r8.<init>(r1)
            r11.<init>(r12, r8, r3, r4)
            r0.add(r11)
        Lb5:
            kc3 r11 = defpackage.an8.a
            r0.add(r11)
            lg7 r11 = defpackage.hwf.a(r0)
            ded r12 = new ded
            r0 = 0
            r12.<init>(r5, r7, r0, r11)
            l05 r11 = r6.y1
            defpackage.taf.o(r11, r12)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yy8.o(java.lang.Object):java.lang.Object");
    }
}
