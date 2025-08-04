package defpackage;

import android.net.Uri;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Set;
import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class s56 extends l5e implements i26 {
    public /* synthetic */ Object X;
    public final /* synthetic */ Set Y;
    public final /* synthetic */ m66 Z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s56(m66 m66Var, Set set, Continuation continuation) {
        super(2, continuation);
        this.Y = set;
        this.Z = m66Var;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((s56) n((ou3) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        s56 s56Var = new s56(this.Z, this.Y, continuation);
        s56Var.X = obj;
        return s56Var;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        wx3.H(obj);
        ou3 ou3Var = (ou3) this.X;
        ArrayList arrayList = new ArrayList(this.Y);
        m66 m66Var = this.Z;
        Iterable iterable = (Iterable) m66Var.A0.getValue();
        ArrayList arrayList2 = new ArrayList(q23.H(iterable, 10));
        Iterator it = iterable.iterator();
        boolean z = false;
        while (true) {
            boolean zHasNext = it.hasNext();
            jue jueVar = jue.a;
            if (!zHasNext) {
                if (n1g.A(ou3Var) && z) {
                    m66Var.A0.m(null, arrayList2);
                }
                return jueVar;
            }
            h56 h56VarB = (h56) it.next();
            if (!n1g.A(ou3Var)) {
                return jueVar;
            }
            if (!arrayList.isEmpty()) {
                Uri uri = h56VarB.c.b;
                Iterator it2 = arrayList.iterator();
                int i = 0;
                while (true) {
                    if (!it2.hasNext()) {
                        i = -1;
                        break;
                    }
                    Uri uriC = ((rwc) it2.next()).a.c();
                    if (ct0.c(uri, uriC) || String.valueOf(uriC).length() > 0) {
                        break;
                    }
                    i++;
                }
                if (i != -1) {
                    arrayList.remove(i);
                    int iT = m66Var.t(h56VarB.c);
                    if (h56VarB.h != iT) {
                        h56VarB = h56.b(h56VarB, null, null, null, iT, false, 0, null, 1983);
                        z = true;
                    }
                }
            }
            arrayList2.add(h56VarB);
        }
    }
}
