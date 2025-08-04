package defpackage;

import java.util.List;
import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class ca1 extends l5e implements k26 {
    public int X;
    public /* synthetic */ rj5 Y;
    public /* synthetic */ Object[] Z;
    public final /* synthetic */ ou3 w0;
    public final /* synthetic */ List x0;
    public final /* synthetic */ ga1 y0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ca1(Continuation continuation, ou3 ou3Var, List list, ga1 ga1Var) {
        super(3, continuation);
        this.w0 = ou3Var;
        this.x0 = list;
        this.y0 = ga1Var;
    }

    @Override // defpackage.k26
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        ca1 ca1Var = new ca1((Continuation) obj3, this.w0, this.x0, this.y0);
        ca1Var.Y = (rj5) obj;
        ca1Var.Z = (Object[]) obj2;
        return ca1Var.o(jue.a);
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x008b A[RETURN] */
    @Override // defpackage.bh0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object o(java.lang.Object r12) {
        /*
            r11 = this;
            r0 = 1
            pu3 r1 = defpackage.pu3.a
            int r2 = r11.X
            r3 = 2
            r4 = 0
            if (r2 == 0) goto L24
            if (r2 == r0) goto L1a
            if (r2 != r3) goto L12
            defpackage.wx3.H(r12)
            goto L8c
        L12:
            java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
            java.lang.String r12 = "call to 'resume' before 'invoke' with coroutine"
            r11.<init>(r12)
            throw r11
        L1a:
            java.lang.Object[] r0 = r11.Z
            tf3[] r0 = (defpackage.tf3[]) r0
            rj5 r2 = r11.Y
            defpackage.wx3.H(r12)     // Catch: java.lang.Throwable -> L7e
            goto L7e
        L24:
            defpackage.wx3.H(r12)
            rj5 r2 = r11.Y
            java.lang.Object[] r12 = r11.Z
            tf3[] r12 = (defpackage.tf3[]) r12
            java.util.ArrayList r5 = new java.util.ArrayList
            r5.<init>()
            int r6 = r12.length
            r7 = 0
            r8 = r7
        L35:
            if (r7 >= r6) goto L53
            r9 = r12[r7]
            int r10 = r8 + 1
            boolean r9 = defpackage.e07.A(r9)
            if (r9 == 0) goto L4a
            java.util.List r9 = r11.x0
            java.lang.Object r8 = r9.get(r8)
            java.lang.Long r8 = (java.lang.Long) r8
            goto L4b
        L4a:
            r8 = r4
        L4b:
            if (r8 == 0) goto L50
            r5.add(r8)
        L50:
            int r7 = r7 + r0
            r8 = r10
            goto L35
        L53:
            zb9 r5 = defpackage.lp.V(r5)
            boolean r6 = r5.j()
            if (r6 == 0) goto L7f
            ga1 r6 = r11.y0     // Catch: java.lang.Throwable -> L7d
            t97 r6 = r6.x0     // Catch: java.lang.Throwable -> L7d
            java.lang.Object r6 = r6.getValue()     // Catch: java.lang.Throwable -> L7d
            r59 r6 = (defpackage.r59) r6     // Catch: java.lang.Throwable -> L7d
            int r7 = defpackage.zp4.o     // Catch: java.lang.Throwable -> L7d
            eq4 r7 = defpackage.eq4.SECONDS     // Catch: java.lang.Throwable -> L7d
            r8 = 5
            long r7 = defpackage.mt0.P(r8, r7)     // Catch: java.lang.Throwable -> L7d
            r11.Y = r2     // Catch: java.lang.Throwable -> L7d
            r11.Z = r12     // Catch: java.lang.Throwable -> L7d
            r11.X = r0     // Catch: java.lang.Throwable -> L7d
            java.lang.Object r0 = r6.t(r5, r7, r11)     // Catch: java.lang.Throwable -> L7d
            if (r0 != r1) goto L7d
            return r1
        L7d:
            r0 = r12
        L7e:
            r12 = r0
        L7f:
            r11.Y = r4
            r11.Z = r4
            r11.X = r3
            java.lang.Object r11 = r2.a(r12, r11)
            if (r11 != r1) goto L8c
            return r1
        L8c:
            jue r11 = defpackage.jue.a
            return r11
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ca1.o(java.lang.Object):java.lang.Object");
    }
}
