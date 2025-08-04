package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class lh3 extends l5e implements i26 {
    public /* synthetic */ Object X;
    public final /* synthetic */ yh3 Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public lh3(yh3 yh3Var, Continuation continuation) {
        super(2, continuation);
        this.Y = yh3Var;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        lh3 lh3Var = (lh3) n((tz1) obj, (Continuation) obj2);
        jue jueVar = jue.a;
        lh3Var.o(jueVar);
        return jueVar;
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        lh3 lh3Var = new lh3(this.Y, continuation);
        lh3Var.X = obj;
        return lh3Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:11:0x0031  */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0034  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0041  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0045  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0051  */
    @Override // defpackage.bh0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object o(java.lang.Object r8) {
        /*
            r7 = this;
            defpackage.wx3.H(r8)
            java.lang.Object r8 = r7.X
            tz1 r8 = (defpackage.tz1) r8
            yh3 r7 = r7.Y
            grd r0 = r7.c
            java.lang.Object r1 = r0.getValue()
            qz1 r1 = (defpackage.qz1) r1
            r2 = 0
            if (r1 == 0) goto L58
            grd r3 = r7.h
            java.lang.Object r3 = r3.getValue()
            tz1 r3 = (defpackage.tz1) r3
            r4 = 0
            r5 = 1
            if (r3 == 0) goto L31
            if (r8 == 0) goto L2c
            java.lang.String r6 = r8.b
            java.lang.String r3 = r3.b
            boolean r3 = defpackage.hhd.f(r3, r6)
            r3 = r3 ^ r5
            goto L2d
        L2c:
            r3 = r4
        L2d:
            if (r3 != r5) goto L31
            r3 = r5
            goto L32
        L31:
            r3 = r4
        L32:
            if (r8 == 0) goto L36
            java.lang.String r2 = r8.b
        L36:
            if (r2 == 0) goto L41
            int r2 = r2.length()
            if (r2 != 0) goto L3f
            goto L41
        L3f:
            r2 = r4
            goto L42
        L41:
            r2 = r5
        L42:
            r2 = r2 ^ r5
            if (r2 == 0) goto L51
            if (r8 == 0) goto L4d
            boolean r8 = r8.e
            if (r8 != 0) goto L4d
            r8 = r5
            goto L4e
        L4d:
            r8 = r4
        L4e:
            if (r8 == 0) goto L51
            goto L52
        L51:
            r5 = r4
        L52:
            r8 = 9
            qz1 r2 = defpackage.qz1.a(r1, r3, r5, r4, r8)
        L58:
            r0.setValue(r2)
            r7e r8 = r7.g
            java.lang.Object r8 = r8.getValue()
            jz1 r8 = (defpackage.jz1) r8
            java.util.List r8 = r8.a(r7)
            grd r7 = r7.d
            r7.setValue(r8)
            jue r7 = defpackage.jue.a
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.lh3.o(java.lang.Object):java.lang.Object");
    }
}
