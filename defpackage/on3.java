package defpackage;

import java.util.Collections;
import kotlin.NoWhenBranchMatchedException;
import ru.ok.tamtam.nano.Tasks;

/* loaded from: classes2.dex */
public final class on3 extends ol implements qce, tna {
    public final int X;
    public final String Y;
    public final String Z;
    public final long o;
    public final String w0;
    public final String x0;

    public on3(int i, long j, long j2, String str, String str2, String str3, String str4) {
        super(j);
        this.o = j2;
        this.X = i;
        this.Y = str;
        this.Z = str2;
        this.w0 = str3;
        this.x0 = str4;
    }

    @Override // defpackage.qce
    public final void c(lbe lbeVar) {
        pn3 pn3Var = (pn3) lbeVar;
        if (pn3Var.c != null) {
            n().u(Collections.singletonList(pn3Var.c));
            ((gy9) j()).u(Collections.singletonList(Long.valueOf(pn3Var.c.a)));
        }
        t52 t52VarM = m();
        long j = this.o;
        i22 i22VarE = t52VarM.E(j);
        if (i22VarE == null) {
            return;
        }
        int iT = hr1.t(this.X);
        long j2 = i22VarE.a;
        if (iT == 0) {
            m().j(j, m62.o);
            l().c(new mw2(Collections.singletonList(Long.valueOf(j2)), true, false, null, null, 124));
            return;
        }
        o62 o62Var = i22VarE.b;
        if (iT == 1) {
            m().j(j, m62.a);
            ((gy9) j()).j(o62Var.a);
            l().c(new mw2(Collections.singletonList(Long.valueOf(j2)), true, false, null, null, 124));
            return;
        }
        if (iT != 2 && iT != 3 && iT != 4) {
            throw new NoWhenBranchMatchedException();
        }
        ((gy9) j()).j(o62Var.a);
        l().c(new mw2(Collections.singletonList(Long.valueOf(j2)), true, false, null, null, 124));
    }

    @Override // defpackage.qce
    public final void d(uae uaeVar) {
        String str = uaeVar.b;
        boolean zF = iu7.F(str);
        long j = this.a;
        if (!zF) {
            int iT = hr1.t(this.X);
            Object obj = null;
            long j2 = this.o;
            if (iT == 0) {
                di3 di3VarN = n();
                di3VarN.getClass();
                udd.q("ContactController", "undo block, id = " + j2);
                di3VarN.c(j2, new zx1(16, obj));
                ((nae) di3VarN.l.get()).f(Collections.singletonList(Long.valueOf(j2)));
                di3VarN.g.c(new lp3(j2));
            } else if (iT == 1) {
                di3 di3VarN2 = n();
                di3VarN2.getClass();
                udd.q("ContactController", "undo unblock, id = " + j2);
                di3VarN2.c(j2, new zx1(16, li3.a));
                ((nae) di3VarN2.l.get()).f(Collections.singletonList(Long.valueOf(j2)));
                di3VarN2.g.c(new lp3(j2));
            } else if (iT == 2) {
                di3 di3VarN3 = n();
                di3VarN3.getClass();
                udd.q("ContactController", "undo remove, id = " + j2);
                di3VarN3.c(j2, new j9(mi3.a, 20, obj));
                di3VarN3.r(j2, false);
                ((nae) di3VarN3.l.get()).f(Collections.singletonList(Long.valueOf(j2)));
                di3VarN3.g.c(new lp3(j2));
            } else if (iT == 3) {
                di3 di3VarN4 = n();
                di3VarN4.getClass();
                udd.q("ContactController", "undo add, id = " + j2);
                di3VarN4.c(j2, new j9(mi3.b, 20, obj));
                ((nae) di3VarN4.l.get()).f(Collections.singletonList(Long.valueOf(j2)));
                di3VarN4.g.c(new lp3(j2));
            } else {
                if (iT != 4) {
                    throw new NoWhenBranchMatchedException();
                }
                di3 di3VarN5 = n();
                di3VarN5.getClass();
                Long lValueOf = Long.valueOf(j2);
                String str2 = this.Y;
                String str3 = this.Z;
                udd.p("ContactController", "undo rename, id = %d => %s %s", lValueOf, str2, str3);
                di3VarN5.c(j2, new ai3(str2, str3, 0));
                lp3 lp3Var = new lp3(j2);
                tt0 tt0Var = di3VarN5.g;
                tt0Var.c(lp3Var);
                ((nae) di3VarN5.l.get()).f(Collections.singletonList(Long.valueOf(j2)));
                tt0Var.c(new lp3(j2));
            }
            if ("not.found".equals(str)) {
                n().o(j2);
            }
            t().d(j);
        }
        l().c(new jh0(j, uaeVar));
    }

    @Override // defpackage.tna
    public final int e() {
        return 1;
    }

    @Override // defpackage.tna
    public final void f() {
    }

    @Override // defpackage.tna
    public final byte[] g() {
        Tasks.ContactUpdate contactUpdate = new Tasks.ContactUpdate();
        contactUpdate.requestId = this.a;
        contactUpdate.contactId = this.o;
        String str = this.Y;
        if (str != null) {
            contactUpdate.oldName = str;
        }
        String str2 = this.Z;
        if (str2 != null) {
            contactUpdate.oldLastName = str2;
        }
        String str3 = this.w0;
        if (str3 != null) {
            contactUpdate.newName = str3;
        }
        String str4 = this.x0;
        if (str4 != null) {
            contactUpdate.lastName = str4;
        }
        contactUpdate.action = th2.d(this.X);
        return gr8.toByteArray(contactUpdate);
    }

    @Override // defpackage.tna
    public final long getId() {
        return this.a;
    }

    @Override // defpackage.tna
    public final una getType() {
        return una.Y;
    }

    @Override // defpackage.tna
    public final int h() {
        return 1000000;
    }

    @Override // defpackage.ol
    public final ibe i() {
        pn2 pn2Var = new pn2((dfa) null, 10);
        pn2Var.n(this.o, "contactId");
        int i = this.X;
        if (i != 0) {
            pn2Var.s("action", th2.d(i));
        }
        String str = this.w0;
        if (!r1g.p(str)) {
            pn2Var.s("firstName", str);
        }
        String str2 = this.x0;
        if (r1g.q(str2)) {
            pn2Var.s("lastName", str2);
        }
        return pn2Var;
    }
}
