package defpackage;

import java.util.concurrent.TimeUnit;
import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class lk5 extends l5e implements i26 {
    public long X;
    public int Y;
    public /* synthetic */ Object Z;
    public final /* synthetic */ TimeUnit w0;
    public final /* synthetic */ long x0 = 0;
    public final /* synthetic */ long y0 = 100;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public lk5(TimeUnit timeUnit, Continuation continuation) {
        super(2, continuation);
        this.w0 = timeUnit;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        ((lk5) n((rj5) obj, (Continuation) obj2)).o(jue.a);
        return pu3.a;
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        lk5 lk5Var = new lk5(this.w0, continuation);
        lk5Var.Z = obj;
        return lk5Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0064 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0078 A[RETURN] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:21:0x0076 -> B:16:0x0050). Please report as a decompilation issue!!! */
    @Override // defpackage.bh0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object o(java.lang.Object r10) {
        /*
            r9 = this;
            pu3 r0 = defpackage.pu3.a
            int r1 = r9.Y
            java.util.concurrent.TimeUnit r2 = r9.w0
            r3 = 3
            r4 = 2
            r5 = 1
            if (r1 == 0) goto L35
            if (r1 == r5) goto L2d
            if (r1 == r4) goto L23
            if (r1 != r3) goto L1b
            long r5 = r9.X
            java.lang.Object r1 = r9.Z
            rj5 r1 = (defpackage.rj5) r1
            defpackage.wx3.H(r10)
            goto L50
        L1b:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
            r9.<init>(r10)
            throw r9
        L23:
            long r5 = r9.X
            java.lang.Object r1 = r9.Z
            rj5 r1 = (defpackage.rj5) r1
            defpackage.wx3.H(r10)
            goto L66
        L2d:
            java.lang.Object r1 = r9.Z
            rj5 r1 = (defpackage.rj5) r1
            defpackage.wx3.H(r10)
            goto L4e
        L35:
            defpackage.wx3.H(r10)
            java.lang.Object r10 = r9.Z
            r1 = r10
            rj5 r1 = (defpackage.rj5) r1
            long r6 = r9.x0
            long r6 = r2.toMillis(r6)
            r9.Z = r1
            r9.Y = r5
            java.lang.Object r10 = defpackage.ek8.q(r6, r9)
            if (r10 != r0) goto L4e
            return r0
        L4e:
            r5 = 0
        L50:
            r7 = 1
            long r7 = r7 + r5
            java.lang.Long r10 = new java.lang.Long
            r10.<init>(r5)
            r9.Z = r1
            r9.X = r7
            r9.Y = r4
            java.lang.Object r10 = r1.a(r10, r9)
            if (r10 != r0) goto L65
            return r0
        L65:
            r5 = r7
        L66:
            long r7 = r9.y0
            long r7 = r2.toMillis(r7)
            r9.Z = r1
            r9.X = r5
            r9.Y = r3
            java.lang.Object r10 = defpackage.ek8.q(r7, r9)
            if (r10 != r0) goto L50
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.lk5.o(java.lang.Object):java.lang.Object");
    }
}
