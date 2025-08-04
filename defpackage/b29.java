package defpackage;

import java.util.Collection;
import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class b29 {
    public final nec a;
    public final t97 b;
    public final t97 c;

    public b29(nec necVar, r7e r7eVar, t97 t97Var) {
        this.a = necVar;
        this.b = r7eVar;
        this.c = t97Var;
    }

    public final Object a(long j, Continuation continuation) {
        nec necVar = this.a;
        return xs7.U(((n3a) necVar.c()).b(), new iec(necVar, j, null), continuation);
    }

    public final Object b(Collection collection, Continuation continuation) {
        nec necVar = this.a;
        return xs7.U(((n3a) necVar.c()).b(), new jec(necVar, collection, null), continuation);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object c(long r18, long r20, long r22, boolean r24, int r25, defpackage.md4 r26, kotlin.coroutines.Continuation r27) throws java.lang.Throwable {
        /*
            r17 = this;
            r0 = r17
            r1 = r27
            boolean r2 = r1 instanceof defpackage.a29
            if (r2 == 0) goto L17
            r2 = r1
            a29 r2 = (defpackage.a29) r2
            int r3 = r2.Z
            r4 = -2147483648(0xffffffff80000000, float:-0.0)
            r5 = r3 & r4
            if (r5 == 0) goto L17
            int r3 = r3 - r4
            r2.Z = r3
            goto L1c
        L17:
            a29 r2 = new a29
            r2.<init>(r0, r1)
        L1c:
            java.lang.Object r1 = r2.X
            pu3 r3 = defpackage.pu3.a
            int r4 = r2.Z
            r5 = 1
            if (r4 == 0) goto L35
            if (r4 != r5) goto L2d
            boolean r0 = r2.o
            defpackage.wx3.H(r1)
            goto L6a
        L2d:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
            r0.<init>(r1)
            throw r0
        L35:
            defpackage.wx3.H(r1)
            r1 = r24
            r2.o = r1
            r2.Z = r5
            nec r6 = r0.a
            pae r0 = r6.c()
            n3a r0 = (defpackage.n3a) r0
            ju3 r0 = r0.b()
            lec r15 = new lec
            r16 = 0
            r4 = r15
            r5 = r26
            r7 = r18
            r9 = r20
            r11 = r22
            r13 = r25
            r14 = r24
            r1 = r15
            r15 = r16
            r4.<init>(r5, r6, r7, r9, r11, r13, r14, r15)
            java.lang.Object r1 = defpackage.xs7.U(r0, r1, r2)
            if (r1 != r3) goto L68
            return r3
        L68:
            r0 = r24
        L6a:
            r2 = r1
            java.util.List r2 = (java.util.List) r2
            if (r0 == 0) goto L72
            defpackage.o23.k0(r2)
        L72:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.b29.c(long, long, long, boolean, int, md4, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
