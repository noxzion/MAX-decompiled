package defpackage;

import java.util.ArrayList;
import java.util.List;
import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class hr9 extends l5e implements i26 {
    public mr9 X;
    public List Y;
    public int Z;
    public final /* synthetic */ mr9 w0;
    public final /* synthetic */ List x0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hr9(mr9 mr9Var, ArrayList arrayList, Continuation continuation) {
        super(2, continuation);
        this.w0 = mr9Var;
        this.x0 = arrayList;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((hr9) n((ou3) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        return new hr9(this.w0, (ArrayList) this.x0, continuation);
    }

    /* JADX WARN: Removed duplicated region for block: B:38:0x00bb A[RETURN] */
    @Override // defpackage.bh0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object o(java.lang.Object r23) {
        /*
            r22 = this;
            r0 = r22
            pu3 r1 = defpackage.pu3.a
            int r2 = r0.Z
            java.util.List r3 = r0.x0
            mr9 r4 = r0.w0
            r5 = 3
            r6 = 2
            r7 = 1
            if (r2 == 0) goto L32
            if (r2 == r7) goto L2d
            if (r2 == r6) goto L22
            if (r2 != r5) goto L1a
            defpackage.wx3.H(r23)
            goto Lbc
        L1a:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
            r0.<init>(r1)
            throw r0
        L22:
            java.util.List r3 = r0.Y
            mr9 r4 = r0.X
            defpackage.wx3.H(r23)
            r2 = r23
            goto Lab
        L2d:
            defpackage.wx3.H(r23)
            goto L9e
        L32:
            defpackage.wx3.H(r23)
            java.util.ArrayList r2 = new java.util.ArrayList
            r9 = 10
            int r9 = defpackage.q23.H(r3, r9)
            r2.<init>(r9)
            java.util.Iterator r9 = r3.iterator()
        L44:
            boolean r10 = r9.hasNext()
            if (r10 == 0) goto L95
            java.lang.Object r10 = r9.next()
            qr9 r10 = (defpackage.qr9) r10
            rr9 r14 = new rr9
            boolean r11 = r10 instanceof defpackage.pr9
            if (r11 == 0) goto L5a
            r11 = r10
            pr9 r11 = (defpackage.pr9) r11
            goto L5b
        L5a:
            r11 = 0
        L5b:
            if (r11 == 0) goto L66
            boolean r11 = r11.d
            java.lang.Boolean r11 = java.lang.Boolean.valueOf(r11)
            r18 = r11
            goto L68
        L66:
            r18 = 0
        L68:
            boolean r11 = r10 instanceof defpackage.or9
            if (r11 == 0) goto L70
            r11 = r10
            or9 r11 = (defpackage.or9) r11
            goto L71
        L70:
            r11 = 0
        L71:
            if (r11 == 0) goto L78
            ep4 r11 = r11.d
            r19 = r11
            goto L7a
        L78:
            r19 = 0
        L7a:
            long r12 = r10.b
            r23 = r9
            long r8 = r10.c
            long r10 = r10.a
            r15 = r10
            r11 = r14
            r20 = r12
            r12 = r15
            r10 = r14
            r14 = r20
            r16 = r8
            r11.<init>(r12, r14, r16, r18, r19)
            r2.add(r10)
            r9 = r23
            goto L44
        L95:
            r0.Z = r7
            java.lang.Object r2 = defpackage.mr9.d(r4, r2, r0)
            if (r2 != r1) goto L9e
            return r1
        L9e:
            r0.X = r4
            r0.Y = r3
            r0.Z = r6
            java.lang.Object r2 = defpackage.mr9.a(r4, r3, r0)
            if (r2 != r1) goto Lab
            return r1
        Lab:
            java.util.List r2 = (java.util.List) r2
            r6 = 0
            r0.X = r6
            r0.Y = r6
            r0.Z = r5
            r5 = 0
            java.lang.Object r0 = defpackage.mr9.c(r4, r3, r2, r5, r0)
            if (r0 != r1) goto Lbc
            return r1
        Lbc:
            jue r0 = defpackage.jue.a
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hr9.o(java.lang.Object):java.lang.Object");
    }
}
