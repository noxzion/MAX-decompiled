package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class l7f extends l5e implements i26 {
    public int X;
    public /* synthetic */ Object Y;
    public final /* synthetic */ k7f Z;
    public final /* synthetic */ long w0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l7f(k7f k7fVar, long j, Continuation continuation) {
        super(2, continuation);
        this.Z = k7fVar;
        this.w0 = j;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        ((l7f) n((rj5) obj, (Continuation) obj2)).o(jue.a);
        return pu3.a;
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        l7f l7fVar = new l7f(this.Z, this.w0, continuation);
        l7fVar.Y = obj;
        return l7fVar;
    }

    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0034  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x005a A[RETURN] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:17:0x0058 -> B:11:0x002c). Please report as a decompilation issue!!! */
    @Override // defpackage.bh0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object o(java.lang.Object r7) {
        /*
            r6 = this;
            pu3 r0 = defpackage.pu3.a
            int r1 = r6.X
            r2 = 2
            r3 = 1
            if (r1 == 0) goto L24
            if (r1 == r3) goto L1c
            if (r1 != r2) goto L14
            java.lang.Object r1 = r6.Y
            rj5 r1 = (defpackage.rj5) r1
            defpackage.wx3.H(r7)
            goto L2c
        L14:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L1c:
            java.lang.Object r1 = r6.Y
            rj5 r1 = (defpackage.rj5) r1
            defpackage.wx3.H(r7)
            goto L4e
        L24:
            defpackage.wx3.H(r7)
            java.lang.Object r7 = r6.Y
            rj5 r7 = (defpackage.rj5) r7
            r1 = r7
        L2c:
            k7f r7 = r6.Z
            boolean r4 = r7.a()
            if (r4 == 0) goto L4e
            long r4 = r7.F0()
            eq4 r7 = defpackage.eq4.MILLISECONDS
            long r4 = defpackage.mt0.Q(r4, r7)
            zp4 r7 = new zp4
            r7.<init>(r4)
            r6.Y = r1
            r6.X = r3
            java.lang.Object r7 = r1.a(r7, r6)
            if (r7 != r0) goto L4e
            return r0
        L4e:
            r6.Y = r1
            r6.X = r2
            long r4 = r6.w0
            java.lang.Object r7 = defpackage.ek8.r(r4, r6)
            if (r7 != r0) goto L2c
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.l7f.o(java.lang.Object):java.lang.Object");
    }
}
