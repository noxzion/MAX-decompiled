package defpackage;

import android.net.Uri;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class e66 extends l5e implements i26 {
    public final /* synthetic */ m66 X;
    public final /* synthetic */ rwc Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e66(m66 m66Var, rwc rwcVar, Continuation continuation) {
        super(2, continuation);
        this.X = m66Var;
        this.Y = rwcVar;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((e66) n((ou3) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        return new e66(this.X, this.Y, continuation);
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        rwc rwcVar;
        int i;
        Uri uriA;
        String path;
        wx3.H(obj);
        m66 m66Var = this.X;
        Iterator it = ((List) m66Var.A0.getValue()).iterator();
        int i2 = 0;
        while (true) {
            boolean zHasNext = it.hasNext();
            rwcVar = this.Y;
            if (!zHasNext) {
                i2 = -1;
                break;
            }
            if (ct0.c(((h56) it.next()).c.b, rwcVar.a.c())) {
                break;
            }
            i2++;
        }
        Integer num = new Integer(i2);
        if (num.intValue() < 0) {
            num = null;
        }
        jue jueVar = jue.a;
        if (num != null) {
            int iIntValue = num.intValue();
            grd grdVar = m66Var.A0;
            h56 h56Var = (h56) ((List) grdVar.getValue()).get(iIntValue);
            kpa kpaVar = rwcVar.c;
            f3f f3fVar = rwcVar.b;
            ArrayList arrayList = new ArrayList((Collection) grdVar.getValue());
            kpa kpaVar2 = rwcVar.c;
            Uri uri = kpaVar2 != null ? kpaVar2.X : null;
            tk7 tk7Var = rwcVar.a;
            int i3 = tk7Var.X;
            Uri uri2 = h56Var.l;
            if (kpa.b(kpaVar, tk7Var)) {
                uriA = kpa.a(kpaVar, tk7Var);
                if (uriA == null || (path = uriA.getPath()) == null || path.equals(tk7Var.c)) {
                    i = 0;
                } else {
                    i = 0;
                    arrayList.set(iIntValue, h56.b(h56Var, kpaVar, f3fVar, uri, 0, false, i, uriA, 455));
                    grdVar.m(null, arrayList);
                    ArrayList arrayListT = pfa.t(m66Var.J0);
                    f56 f56Var = m66Var.Y;
                    f56Var.getClass();
                    taf.o(f56Var.c, new z46(arrayListT));
                }
            } else {
                i = i3;
            }
            uriA = uri2;
            arrayList.set(iIntValue, h56.b(h56Var, kpaVar, f3fVar, uri, 0, false, i, uriA, 455));
            grdVar.m(null, arrayList);
            ArrayList arrayListT2 = pfa.t(m66Var.J0);
            f56 f56Var2 = m66Var.Y;
            f56Var2.getClass();
            taf.o(f56Var2.c, new z46(arrayListT2));
        }
        return jueVar;
    }
}
