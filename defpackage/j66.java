package defpackage;

import java.util.List;
import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class j66 extends l5e implements i26 {
    public final /* synthetic */ m66 X;
    public final /* synthetic */ yk7 Y;
    public final /* synthetic */ List Z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j66(m66 m66Var, yk7 yk7Var, List list, Continuation continuation) {
        super(2, continuation);
        this.X = m66Var;
        this.Y = yk7Var;
        this.Z = list;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((j66) n((ou3) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        return new j66(this.X, this.Y, this.Z, continuation);
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x006a  */
    @Override // defpackage.bh0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object o(java.lang.Object r15) {
        /*
            r14 = this;
            defpackage.wx3.H(r15)
            m66 r15 = r14.X
            q46 r0 = r15.b
            boolean r0 = r0.b
            yk7 r3 = r14.Y
            r1 = 0
            if (r0 != 0) goto L14
            int r0 = r3.A0
            r2 = 4
            if (r0 != r2) goto L14
            return r1
        L14:
            java.util.List r14 = r14.Z
            java.util.Iterator r14 = r14.iterator()
        L1a:
            boolean r0 = r14.hasNext()
            if (r0 == 0) goto L36
            java.lang.Object r0 = r14.next()
            r2 = r0
            rwc r2 = (defpackage.rwc) r2
            tk7 r2 = r2.a
            android.net.Uri r4 = r3.b
            android.net.Uri r2 = r2.c()
            boolean r2 = defpackage.ct0.c(r4, r2)
            if (r2 == 0) goto L1a
            goto L37
        L36:
            r0 = r1
        L37:
            rwc r0 = (defpackage.rwc) r0
            if (r0 == 0) goto L43
            kpa r14 = r0.c
            if (r14 == 0) goto L43
            android.net.Uri r14 = r14.X
            r7 = r14
            goto L44
        L43:
            r7 = r1
        L44:
            android.net.Uri r14 = r3.z0
            if (r0 == 0) goto L6a
            kpa r2 = r0.c
            tk7 r4 = r0.a
            boolean r2 = defpackage.kpa.b(r2, r4)
            if (r2 == 0) goto L6a
            kpa r2 = r0.c
            android.net.Uri r2 = defpackage.kpa.a(r2, r4)
            if (r2 == 0) goto L6a
            java.lang.String r5 = r2.getPath()
            if (r5 == 0) goto L6a
            java.lang.String r4 = r4.c
            boolean r4 = r5.equals(r4)
            if (r4 != 0) goto L6a
            r13 = r2
            goto L6b
        L6a:
            r13 = r14
        L6b:
            q46 r14 = r15.b
            boolean r2 = r14.c
            j56 r14 = r15.C0
            hbc r4 = r14.h
            tk7 r14 = defpackage.kjd.N(r3)
            pwc r15 = r15.J0
            int r8 = r15.g(r14)
            if (r0 == 0) goto L83
            f3f r14 = r0.b
            r6 = r14
            goto L84
        L83:
            r6 = r1
        L84:
            if (r0 == 0) goto L8a
            kpa r14 = r0.c
            r5 = r14
            goto L8b
        L8a:
            r5 = r1
        L8b:
            h56 r14 = new h56
            long r10 = r3.a
            r9 = 1
            r12 = 0
            r1 = r14
            r1.<init>(r2, r3, r4, r5, r6, r7, r8, r9, r10, r12, r13)
            return r14
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.j66.o(java.lang.Object):java.lang.Object");
    }
}
