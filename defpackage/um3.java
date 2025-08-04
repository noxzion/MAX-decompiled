package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.RandomAccess;
import kotlin.NoWhenBranchMatchedException;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.internal.LockFreeTaskQueueCore;

/* loaded from: classes2.dex */
public final class um3 extends l5e implements i26 {
    public /* synthetic */ Object X;
    public final /* synthetic */ ym3 Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public um3(ym3 ym3Var, Continuation continuation) {
        super(2, continuation);
        this.Y = ym3Var;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        um3 um3Var = (um3) n((i53) obj, (Continuation) obj2);
        jue jueVar = jue.a;
        um3Var.o(jueVar);
        return jueVar;
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        um3 um3Var = new um3(this.Y, continuation);
        um3Var.X = obj;
        return um3Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v3, types: [java.util.List, lg7] */
    /* JADX WARN: Type inference failed for: r4v0 */
    /* JADX WARN: Type inference failed for: r4v1, types: [java.util.Collection, java.util.List] */
    /* JADX WARN: Type inference failed for: r4v2, types: [java.util.ArrayList] */
    @Override // defpackage.bh0
    public final Object o(Object obj) {
        ?? arrayList;
        d53 d53Var;
        Iterator it;
        Object fcbVar;
        wx3.H(obj);
        i53 i53Var = (i53) this.X;
        boolean zEquals = i53Var.equals(b53.a);
        RandomAccess randomAccess = hw4.a;
        if (zEquals || i53Var.equals(c53.a)) {
            arrayList = randomAccess;
        } else {
            if (!(i53Var instanceof d53)) {
                throw new NoWhenBranchMatchedException();
            }
            d53 d53Var2 = (d53) i53Var;
            List list = d53Var2.a;
            arrayList = new ArrayList(q23.H(list, 10));
            Iterator it2 = list.iterator();
            int i = 0;
            while (it2.hasNext()) {
                Object next = it2.next();
                int i2 = i + 1;
                if (i < 0) {
                    p23.G();
                    throw null;
                }
                h53 h53Var = (h53) next;
                int i3 = h53Var instanceof f53 ? LockFreeTaskQueueCore.MIN_ADD_SPIN_CAPACITY : 512;
                if (d53Var2.a.size() != 1) {
                    i3 |= i == 0 ? 536870912 : i == p23.A(d53Var2.a) ? Integer.MIN_VALUE : 1073741824;
                }
                if (hhd.f(h53Var, e53.a)) {
                    fcbVar = dcb.a;
                } else if (hhd.f(h53Var, f53.a)) {
                    fcbVar = new ecb(i3);
                } else {
                    if (!(h53Var instanceof g53)) {
                        throw new NoWhenBranchMatchedException();
                    }
                    g53 g53Var = (g53) h53Var;
                    i22 i22Var = g53Var.a;
                    long j = i22Var.a;
                    CharSequence charSequence = g53Var.b;
                    lge lgeVar = new lge(g53Var.c);
                    String strF = i22Var.f(fj0.c, ej0.a);
                    i22 i22Var2 = g53Var.a;
                    d53Var = d53Var2;
                    it = it2;
                    long j2 = i22Var2.b.a;
                    i22Var2.i0();
                    fcbVar = new fcb(new j6b(j, charSequence, lgeVar, strF, j2, i22Var2.B0), i3);
                    arrayList.add(fcbVar);
                    d53Var2 = d53Var;
                    i = i2;
                    it2 = it;
                }
                d53Var = d53Var2;
                it = it2;
                arrayList.add(fcbVar);
                d53Var2 = d53Var;
                i = i2;
                it2 = it;
            }
        }
        grd grdVar = this.Y.s;
        RandomAccess randomAccessA = randomAccess;
        if (!arrayList.isEmpty()) {
            sp2 sp2Var = this.Y.n;
            sp2Var.getClass();
            ?? C = hwf.c();
            C.add((xbb) sp2Var.a.getValue());
            C.addAll(arrayList);
            randomAccessA = hwf.a(C);
        }
        grdVar.setValue(randomAccessA);
        return jue.a;
    }
}
