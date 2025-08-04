package defpackage;

import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import one.me.messages.list.loader.MessageModel;
import one.me.messages.list.ui.recycler.MessagesLayoutManager;
import one.me.sdk.lists.widgets.EndlessRecyclerView2;

/* loaded from: classes2.dex */
public final class f29 {
    public final RecyclerView a;
    public final f19 b;
    public final epc c;
    public final uw8 d;
    public final nx8 e;
    public final String f = f29.class.getName();

    public f29(EndlessRecyclerView2 endlessRecyclerView2, f19 f19Var, epc epcVar, uw8 uw8Var, nx8 nx8Var) {
        this.a = endlessRecyclerView2;
        this.b = f19Var;
        this.c = epcVar;
        this.d = uw8Var;
        this.e = nx8Var;
    }

    public final boolean a(long j) {
        MessageModel messageModelK;
        LinearLayoutManager linearLayoutManagerQ = gp0.q(this.a);
        if (linearLayoutManagerQ == null) {
            throw new IllegalStateException("Only linear layout is supported".toString());
        }
        int iT0 = linearLayoutManagerQ.T0();
        uw8 uw8Var = this.d;
        MessageModel messageModelK2 = uw8Var.K(iT0);
        return messageModelK2 != null && (messageModelK = uw8Var.K(linearLayoutManagerQ.X0())) != null && messageModelK2.c <= j && j <= messageModelK.c;
    }

    public final boolean b() {
        Object value;
        int i;
        MessageModel messageModelK;
        bpc bpcVar = (bpc) this.c.a.getValue();
        long j = bpcVar != null ? bpcVar.a : 0L;
        epc epcVar = this.c;
        boolean z = epcVar.b;
        bpc bpcVar2 = (bpc) epcVar.a.getValue();
        boolean z2 = bpcVar2 != null && bpcVar2.e;
        bpc bpcVar3 = (bpc) this.c.a.getValue();
        int iJ = (bpcVar3 == null || !bpcVar3.c) ? this.d.J(j) : this.d.f(j);
        if (z2 && (messageModelK = this.d.K((i = iJ + 1))) != null && messageModelK.c == j) {
            Iterator it = gwf.S(i, this.d.j()).iterator();
            boolean z3 = false;
            Object obj = null;
            while (true) {
                ez6 ez6Var = (ez6) it;
                if (!ez6Var.c) {
                    break;
                }
                Object next = ez6Var.next();
                MessageModel messageModelK2 = this.d.K(((Number) next).intValue());
                if (messageModelK2 != null && messageModelK2.c == j) {
                    z3 = true;
                    obj = next;
                }
            }
            if (!z3) {
                throw new NoSuchElementException("Collection contains no element matching the predicate.");
            }
            iJ = ((Number) obj).intValue();
        }
        if (iJ < 0) {
            String str = this.f;
            fn6 fn6Var = udd.e;
            if (fn6Var != null && fn6Var.c()) {
                tn7 tn7Var = tn7.Z;
                bpc bpcVar4 = (bpc) this.c.a.getValue();
                fn6Var.d(tn7Var, str, "Scroll: Got non-existing pos=" + iJ + " wasExact=" + (bpcVar4 != null && bpcVar4.c), null);
            }
            return false;
        }
        epc epcVar2 = this.c;
        mc9 mc9Var = epcVar2.a;
        bpc bpcVar5 = (bpc) mc9Var.getValue();
        if (bpcVar5 != null) {
            epcVar2.b = false;
            mc9Var.setValue(null);
        } else {
            bpcVar5 = null;
        }
        String str2 = this.f;
        fn6 fn6Var2 = udd.e;
        if (fn6Var2 != null && fn6Var2.c()) {
            fn6Var2.d(tn7.X, str2, "Scroll: vh for pos #" + iJ + "=" + this.a.M(iJ) + ", event=" + bpcVar5, null);
        }
        if (bpcVar5 == null) {
            udd.T(this.f, "Scroll: No events for scrolling, skip event", new Object[0]);
            return true;
        }
        LinearLayoutManager linearLayoutManagerQ = gp0.q(this.a);
        MessagesLayoutManager messagesLayoutManager = linearLayoutManagerQ instanceof MessagesLayoutManager ? (MessagesLayoutManager) linearLayoutManagerQ : null;
        if (messagesLayoutManager != null) {
            messagesLayoutManager.F = z2;
        }
        if (z) {
            f19 f19Var = this.b;
            if (f19Var.c != 0 && ((!f19Var.d.isEmpty()) || f19Var.e)) {
                RecyclerView recyclerView = this.a;
                if (!recyclerView.isLaidOut() || recyclerView.isLayoutRequested()) {
                    recyclerView.addOnLayoutChangeListener(new mp0(6, this));
                } else {
                    String str3 = this.f;
                    fn6 fn6Var3 = udd.e;
                    if (fn6Var3 != null && fn6Var3.c()) {
                        fn6Var3.d(tn7.X, str3, us8.i(this.b.c, "Scroll: Highlighted from args message with id="), null);
                    }
                    nx8 nx8Var = this.e;
                    f19 f19Var2 = this.b;
                    long j2 = f19Var2.c;
                    List list = f19Var2.d;
                    grd grdVar = nx8Var.o;
                    do {
                        value = grdVar.getValue();
                    } while (!grdVar.b(value, new fg6(j2, list)));
                }
            }
        }
        if (a(j)) {
            String str4 = this.f;
            fn6 fn6Var4 = udd.e;
            if (fn6Var4 != null && fn6Var4.c()) {
                fn6Var4.d(tn7.X, str4, "Scroll: vh is already visible on screen, skip event", null);
            }
            return true;
        }
        if (bpcVar5.d) {
            this.a.B0(iJ);
        } else {
            this.a.x0(iJ);
        }
        String str5 = this.f;
        fn6 fn6Var5 = udd.e;
        if (fn6Var5 != null && fn6Var5.c()) {
            tn7 tn7Var2 = tn7.X;
            MessageModel messageModelK3 = this.d.K(iJ);
            fn6Var5.d(tn7Var2, str5, rf0.h("Scroll: Scrolled to message=", messageModelK3 != null ? messageModelK3.m() : null), null);
        }
        return true;
    }
}
