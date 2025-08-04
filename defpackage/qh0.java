package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import ru.ok.tamtam.contacts.ContactController$ContactNotFoundException;

/* loaded from: classes2.dex */
public final /* synthetic */ class qh0 implements of3, w1b, bid {
    public final /* synthetic */ int a;
    public final /* synthetic */ long b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ Object o;

    public /* synthetic */ qh0(long j, boolean z, ak0 ak0Var) {
        this.a = 1;
        this.b = j;
        this.c = z;
        this.o = ak0Var;
    }

    @Override // defpackage.of3
    public void accept(Object obj) {
        Map map = (Map) obj;
        nt7 nt7Var = (nt7) this.o;
        nt7Var.getClass();
        boolean z = this.c;
        om0 om0Var = z ? (om0) map.get(rt7.a) : (om0) map.get(rt7.c);
        for (sh0 sh0Var : nt7Var.b.values()) {
            long j = sh0Var.b.j;
            long j2 = this.b;
            c9 c9Var = sh0Var.a;
            if (j != j2) {
                c9Var.w(om0Var);
            } else if (z) {
                c9Var.w((om0) map.get(rt7.b));
            } else {
                c9Var.w((om0) map.get(rt7.o));
            }
            c9Var.y();
        }
    }

    @Override // defpackage.bid
    public void j(ihd ihdVar) {
        long j = this.b;
        Object obj = this.o;
        switch (this.a) {
            case 2:
                bd2 bd2Var = (bd2) obj;
                bd2Var.getClass();
                udd.q("bd2", "loadNetworkPrevPage, messageId = " + j);
                to8 to8Var = bd2Var.r;
                vo8 vo8VarQ = to8Var.q(j);
                ArrayList arrayListL = ((hz3) to8Var.a).c.l(bd2Var.a, vo8VarQ != null ? vo8VarQ.o : Long.MAX_VALUE, bd2Var.f, null, this.c);
                ArrayList arrayListB = bd2Var.u.b(arrayListL);
                Iterator it = arrayListL.iterator();
                while (it.hasNext()) {
                    bd2Var.t.e((vo8) it.next());
                }
                ihdVar.a(arrayListB);
                break;
            default:
                di3 di3Var = (di3) obj;
                di3Var.b();
                tf3 tf3VarH = di3Var.h(j, this.c);
                if (tf3VarH == null) {
                    if (!ihdVar.h()) {
                        ihdVar.onError(new ContactController$ContactNotFoundException(us8.i(j, "contact not found: ")));
                        break;
                    }
                } else if (!ihdVar.h()) {
                    ihdVar.a(tf3VarH);
                    break;
                }
                break;
        }
    }

    @Override // defpackage.w1b
    public boolean test(Object obj) {
        i22 i22Var = (i22) obj;
        if (i22Var.b.f(this.b)) {
            if (!this.c || i22Var.b.k <= 0) {
                return false;
            }
        } else {
            if (!t52.N.test(i22Var)) {
                return false;
            }
            w1b w1bVar = (w1b) this.o;
            if (w1bVar != null && !w1bVar.test(i22Var)) {
                return false;
            }
        }
        return true;
    }

    public /* synthetic */ qh0(bd2 bd2Var, long j, boolean z) {
        this.a = 2;
        this.o = bd2Var;
        this.b = j;
        this.c = z;
    }

    public /* synthetic */ qh0(di3 di3Var, long j) {
        this.a = 3;
        this.o = di3Var;
        this.b = j;
        this.c = false;
    }

    public /* synthetic */ qh0(nt7 nt7Var, boolean z, long j) {
        this.a = 0;
        this.o = nt7Var;
        this.c = z;
        this.b = j;
    }
}
