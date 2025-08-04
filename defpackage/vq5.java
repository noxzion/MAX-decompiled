package defpackage;

import java.util.Set;
import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class vq5 extends l5e implements i26 {
    public Set X;
    public int Y;
    public final /* synthetic */ wq5 Z;
    public final /* synthetic */ String w0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vq5(wq5 wq5Var, String str, Continuation continuation) {
        super(2, continuation);
        this.Z = wq5Var;
        this.w0 = str;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((vq5) n((ou3) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        return new vq5(this.Z, this.w0, continuation);
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x007f A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0080 A[RETURN] */
    @Override // defpackage.bh0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object o(java.lang.Object r13) throws java.lang.Throwable {
        /*
            r12 = this;
            pu3 r0 = defpackage.pu3.a
            int r1 = r12.Y
            jue r2 = defpackage.jue.a
            r3 = 3
            r4 = 2
            wq5 r5 = r12.Z
            r9 = 1
            if (r1 == 0) goto L29
            if (r1 == r9) goto L25
            if (r1 == r4) goto L1f
            if (r1 != r3) goto L17
            defpackage.wx3.H(r13)
            goto L80
        L17:
            java.lang.IllegalStateException r12 = new java.lang.IllegalStateException
            java.lang.String r13 = "call to 'resume' before 'invoke' with coroutine"
            r12.<init>(r13)
            throw r12
        L1f:
            java.util.Set r1 = r12.X
            defpackage.wx3.H(r13)
            goto L6d
        L25:
            defpackage.wx3.H(r13)
            goto L37
        L29:
            defpackage.wx3.H(r13)
            j54 r13 = r5.a
            r12.Y = r9
            java.lang.Object r13 = r13.F(r12)
            if (r13 != r0) goto L37
            return r0
        L37:
            r1 = r13
            java.util.Set r1 = (java.util.Set) r1
            java.lang.String r10 = r12.w0
            boolean r13 = defpackage.h0e.c0(r10)
            r13 = r13 ^ r9
            if (r13 == 0) goto L6d
            t97 r13 = r5.b
            java.lang.Object r13 = r13.getValue()
            v72 r13 = (defpackage.v72) r13
            java.util.List r7 = defpackage.o23.s0(r1)
            r12.X = r1
            r12.Y = r4
            b92 r13 = (defpackage.b92) r13
            r13.getClass()
            a82 r4 = new a82
            r11 = 0
            r6 = r4
            r8 = r13
            r6.<init>(r7, r8, r9, r10, r11)
            hu3 r13 = r13.Y
            java.lang.Object r13 = defpackage.xs7.U(r13, r4, r12)
            if (r13 != r0) goto L69
            goto L6a
        L69:
            r13 = r2
        L6a:
            if (r13 != r0) goto L6d
            return r0
        L6d:
            hcd r13 = r5.d
            uq5 r4 = new uq5
            r4.<init>(r1)
            r1 = 0
            r12.X = r1
            r12.Y = r3
            java.lang.Object r12 = r13.a(r4, r12)
            if (r12 != r0) goto L80
            return r0
        L80:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.vq5.o(java.lang.Object):java.lang.Object");
    }
}
