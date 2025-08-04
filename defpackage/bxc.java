package defpackage;

import java.util.Iterator;
import java.util.Set;
import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class bxc extends l5e implements i26 {
    public Set X;
    public j54 Y;
    public Iterator Z;
    public int w0;
    public final /* synthetic */ j54 x0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bxc(j54 j54Var, Continuation continuation) {
        super(2, continuation);
        this.x0 = j54Var;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((bxc) n((ou3) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        return new bxc(this.x0, continuation);
    }

    /* JADX WARN: Code restructure failed: missing block: B:30:0x0099, code lost:
    
        r5 = new java.lang.Long(r7);
     */
    /* JADX WARN: Removed duplicated region for block: B:11:0x003b  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0084  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x008c  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x009b  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00a8 A[RETURN] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:19:0x007d -> B:21:0x0080). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:25:0x008e -> B:27:0x0099). Please report as a decompilation issue!!! */
    @Override // defpackage.bh0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object o(java.lang.Object r10) throws java.lang.Throwable {
        /*
            r9 = this;
            pu3 r0 = defpackage.pu3.a
            int r1 = r9.w0
            r2 = 1
            if (r1 == 0) goto L1b
            if (r1 != r2) goto L13
            java.util.Iterator r1 = r9.Z
            j54 r3 = r9.Y
            java.util.Set r4 = r9.X
            defpackage.wx3.H(r10)
            goto L80
        L13:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
            r9.<init>(r10)
            throw r9
        L1b:
            defpackage.wx3.H(r10)
            j54 r10 = r9.x0
            java.lang.Object r1 = r10.X
            java.util.concurrent.atomic.AtomicReference r1 = (java.util.concurrent.atomic.AtomicReference) r1
            java.lang.Object r1 = r1.get()
            java.util.Set r1 = (java.util.Set) r1
            java.util.LinkedHashSet r3 = new java.util.LinkedHashSet
            r3.<init>()
            java.util.Iterator r1 = r1.iterator()
            r4 = r3
            r3 = r10
        L35:
            boolean r10 = r1.hasNext()
            if (r10 == 0) goto La8
            java.lang.Object r10 = r1.next()
            zta r10 = (defpackage.zta) r10
            yta r5 = r10.b
            yta r6 = defpackage.yta.a
            long r7 = r10.a
            if (r5 == r6) goto L94
            java.lang.Object r10 = r3.a
            t97 r10 = (defpackage.t97) r10
            if (r10 != 0) goto L50
            goto L94
        L50:
            yta r10 = defpackage.yta.b
            if (r5 != r10) goto L8e
            java.lang.Object r10 = r3.c
            t97 r10 = (defpackage.t97) r10
            java.lang.Object r10 = r10.getValue()
            f03 r10 = (defpackage.f03) r10
            lqc r10 = (defpackage.lqc) r10
            long r5 = r10.s()
            long r5 = r5 ^ r7
            java.lang.Object r10 = r3.a
            t97 r10 = (defpackage.t97) r10
            java.lang.Object r10 = r10.getValue()
            bv2 r10 = (defpackage.bv2) r10
            r9.X = r4
            r9.Y = r3
            r9.Z = r1
            r9.w0 = r2
            aw2 r10 = (defpackage.aw2) r10
            java.lang.Object r10 = r10.u(r5, r9)
            if (r10 != r0) goto L80
            return r0
        L80:
            i22 r10 = (defpackage.i22) r10
            if (r10 == 0) goto L8c
            java.lang.Long r5 = new java.lang.Long
            long r6 = r10.a
            r5.<init>(r6)
            goto L99
        L8c:
            r5 = 0
            goto L99
        L8e:
            java.lang.Long r5 = new java.lang.Long
            r5.<init>(r7)
            goto L99
        L94:
            java.lang.Long r5 = new java.lang.Long
            r5.<init>(r7)
        L99:
            if (r5 == 0) goto L35
            long r5 = r5.longValue()
            java.lang.Long r10 = new java.lang.Long
            r10.<init>(r5)
            r4.add(r10)
            goto L35
        La8:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bxc.o(java.lang.Object):java.lang.Object");
    }
}
