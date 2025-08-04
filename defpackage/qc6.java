package defpackage;

import java.util.List;
import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class qc6 extends l5e implements k26 {
    public int X;
    public /* synthetic */ rj5 Y;
    public /* synthetic */ Object[] Z;
    public final /* synthetic */ List w0;
    public final /* synthetic */ tc6 x0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qc6(Continuation continuation, List list, tc6 tc6Var) {
        super(3, continuation);
        this.w0 = list;
        this.x0 = tc6Var;
    }

    @Override // defpackage.k26
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        qc6 qc6Var = new qc6((Continuation) obj3, this.w0, this.x0);
        qc6Var.Y = (rj5) obj;
        qc6Var.Z = (Object[]) obj2;
        return qc6Var.o(jue.a);
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x007c A[RETURN] */
    @Override // defpackage.bh0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object o(java.lang.Object r11) {
        /*
            r10 = this;
            pu3 r0 = defpackage.pu3.a
            int r1 = r10.X
            r2 = 1
            r3 = 0
            r4 = 2
            if (r1 == 0) goto L23
            if (r1 == r2) goto L19
            if (r1 != r4) goto L11
            defpackage.wx3.H(r11)
            goto L7d
        L11:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            java.lang.String r11 = "call to 'resume' before 'invoke' with coroutine"
            r10.<init>(r11)
            throw r10
        L19:
            java.lang.Object[] r1 = r10.Z
            tf3[] r1 = (defpackage.tf3[]) r1
            rj5 r2 = r10.Y
            defpackage.wx3.H(r11)     // Catch: java.lang.Throwable -> L6f
            goto L6f
        L23:
            defpackage.wx3.H(r11)
            rj5 r11 = r10.Y
            java.lang.Object[] r1 = r10.Z
            tf3[] r1 = (defpackage.tf3[]) r1
            zb9 r5 = new zb9
            r5.<init>(r3)
            int r6 = r1.length
            r7 = 0
        L33:
            if (r7 >= r6) goto L4f
            r8 = r1[r7]
            boolean r8 = defpackage.e07.A(r8)
            if (r8 == 0) goto L4c
            java.util.List r8 = r10.w0
            java.lang.Object r8 = r8.get(r7)
            java.lang.Number r8 = (java.lang.Number) r8
            long r8 = r8.longValue()
            r5.a(r8)
        L4c:
            int r7 = r7 + 1
            goto L33
        L4f:
            boolean r6 = r5.j()
            if (r6 == 0) goto L70
            tc6 r6 = r10.x0
            t97 r6 = r6.c     // Catch: java.lang.Throwable -> L6e
            java.lang.Object r6 = r6.getValue()     // Catch: java.lang.Throwable -> L6e
            r59 r6 = (defpackage.r59) r6     // Catch: java.lang.Throwable -> L6e
            long r7 = defpackage.tc6.i     // Catch: java.lang.Throwable -> L6e
            r10.Y = r11     // Catch: java.lang.Throwable -> L6e
            r10.Z = r1     // Catch: java.lang.Throwable -> L6e
            r10.X = r2     // Catch: java.lang.Throwable -> L6e
            java.lang.Object r2 = r6.t(r5, r7, r10)     // Catch: java.lang.Throwable -> L6e
            if (r2 != r0) goto L6e
            return r0
        L6e:
            r2 = r11
        L6f:
            r11 = r2
        L70:
            r10.Y = r3
            r10.Z = r3
            r10.X = r4
            java.lang.Object r10 = r11.a(r1, r10)
            if (r10 != r0) goto L7d
            return r0
        L7d:
            jue r10 = defpackage.jue.a
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qc6.o(java.lang.Object):java.lang.Object");
    }
}
