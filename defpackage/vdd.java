package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class vdd extends l5e implements i26 {
    public ArrayList X;
    public Iterator Y;
    public int Z;
    public /* synthetic */ Object w0;
    public final /* synthetic */ ydd x0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vdd(ydd yddVar, Continuation continuation) {
        super(2, continuation);
        this.x0 = yddVar;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((vdd) n((ou3) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        vdd vddVar = new vdd(this.x0, continuation);
        vddVar.w0 = obj;
        return vddVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x007d  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x00a2  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:20:0x009b -> B:22:0x009e). Please report as a decompilation issue!!! */
    @Override // defpackage.bh0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object o(java.lang.Object r10) throws java.lang.NumberFormatException {
        /*
            r9 = this;
            pu3 r0 = defpackage.pu3.a
            int r1 = r9.Z
            r2 = 0
            r3 = 2
            r4 = 1
            if (r1 == 0) goto L2c
            if (r1 == r4) goto L22
            if (r1 != r3) goto L1a
            java.util.Iterator r1 = r9.Y
            java.util.ArrayList r4 = r9.X
            java.lang.Object r5 = r9.w0
            ou3 r5 = (defpackage.ou3) r5
            defpackage.wx3.H(r10)
            goto L9e
        L1a:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
            r9.<init>(r10)
            throw r9
        L22:
            java.util.ArrayList r1 = r9.X
            java.lang.Object r4 = r9.w0
            ou3 r4 = (defpackage.ou3) r4
            defpackage.wx3.H(r10)
            goto L65
        L2c:
            defpackage.wx3.H(r10)
            java.lang.Object r10 = r9.w0
            ou3 r10 = (defpackage.ou3) r10
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
            ydd r5 = r9.x0
            r7e r5 = r5.x0
            java.lang.Object r5 = r5.getValue()
            sdd r5 = (defpackage.sdd) r5
            r1.add(r5)
            ydd r5 = r9.x0
            t97 r5 = r5.c
            java.lang.Object r5 = r5.getValue()
            bv2 r5 = (defpackage.bv2) r5
            r9.w0 = r10
            r9.X = r1
            r9.Z = r4
            aw2 r5 = (defpackage.aw2) r5
            t52 r4 = r5.l()
            java.util.ArrayList r4 = r4.w(r2)
            if (r4 != r0) goto L62
            return r0
        L62:
            r8 = r4
            r4 = r10
            r10 = r8
        L65:
            java.lang.Iterable r10 = (java.lang.Iterable) r10
            yz r5 = defpackage.t52.I
            java.util.List r10 = defpackage.o23.m0(r10, r5)
            defpackage.n1g.k(r4)
            java.util.Iterator r10 = r10.iterator()
            r5 = r4
            r4 = r1
            r1 = r10
        L77:
            boolean r10 = r1.hasNext()
            if (r10 == 0) goto La6
            java.lang.Object r10 = r1.next()
            i22 r10 = (defpackage.i22) r10
            int r6 = r4.size()
            r7 = 5
            if (r6 >= r7) goto La6
            defpackage.n1g.k(r5)
            ydd r6 = r9.x0
            r9.w0 = r5
            r9.X = r4
            r9.Y = r1
            r9.Z = r3
            java.lang.Object r10 = defpackage.ydd.b(r6, r10, r9)
            if (r10 != r0) goto L9e
            return r0
        L9e:
            sdd r10 = (defpackage.sdd) r10
            if (r10 == 0) goto L77
            r4.add(r10)
            goto L77
        La6:
            ydd r9 = r9.x0
            java.lang.String r9 = r9.y0
            fn6 r10 = defpackage.udd.e
            if (r10 != 0) goto Laf
            goto Lc4
        Laf:
            boolean r0 = r10.c()
            if (r0 == 0) goto Lc4
            tn7 r0 = defpackage.tn7.X
            int r1 = r4.size()
            java.lang.String r3 = "buildShortcuts: result size: "
            java.lang.String r1 = defpackage.wn6.h(r1, r3)
            r10.d(r0, r9, r1, r2)
        Lc4:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.vdd.o(java.lang.Object):java.lang.Object");
    }
}
