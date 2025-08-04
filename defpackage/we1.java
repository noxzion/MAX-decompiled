package defpackage;

import one.me.sdk.arch.Widget;
import one.me.sdk.bottomsheet.BottomSheetWidget;
import one.me.sdk.bottomsheet.ConfirmationBottomSheet;

/* loaded from: classes.dex */
public final class we1 {
    public final jrf a;
    public final r7e b = new r7e(new a01(21));
    public final t97 c = rna.a.b();
    public final t97 d;
    public final t97 e;
    public final t97 f;
    public final t97 g;
    public fpd h;
    public boolean i;
    public boolean j;
    public boolean k;
    public s16 l;
    public final r7e m;
    public final r7e n;

    public we1(r7e r7eVar, jrf jrfVar) {
        this.a = jrfVar;
        dq1 dq1Var = dq1.a;
        this.d = dq1Var.getAccessor().d(ed3.class);
        this.e = dq1Var.getAccessor().d(iq1.class);
        this.f = dq1Var.getAccessor().d(jb5.class);
        this.g = r7eVar;
        final int i = 0;
        this.m = new r7e(new s16(this) { // from class: ve1
            public final /* synthetic */ we1 b;

            {
                this.b = this;
            }

            @Override // defpackage.s16
            public final Object invoke() {
                switch (i) {
                    case 0:
                        return Boolean.valueOf(((kb5) ((jb5) this.b.f.getValue())).q());
                    default:
                        return Boolean.valueOf(((kb5) ((jb5) this.b.f.getValue())).r());
                }
            }
        });
        final int i2 = 1;
        this.n = new r7e(new s16(this) { // from class: ve1
            public final /* synthetic */ we1 b;

            {
                this.b = this;
            }

            @Override // defpackage.s16
            public final Object invoke() {
                switch (i2) {
                    case 0:
                        return Boolean.valueOf(((kb5) ((jb5) this.b.f.getValue())).q());
                    default:
                        return Boolean.valueOf(((kb5) ((jb5) this.b.f.getValue())).r());
                }
            }
        });
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void a(fpd fpdVar, s16 s16Var) {
        boolean zF = ((ed3) this.d.getValue()).f();
        if (s16Var == null) {
            c();
            return;
        }
        t97 t97Var = this.g;
        if (!zF && fpdVar != null && !((ep1) d()).f(fpdVar)) {
            if (!wp1.a((sgc) t97Var.getValue())) {
                xe1.c.Z1();
            }
            c();
            return;
        }
        jrf jrfVar = this.a;
        if (!zF) {
            jrfVar.b();
            return;
        }
        if (fpdVar == null) {
            ((ep1) d()).v();
            f(s16Var);
            return;
        }
        if ((fpdVar instanceof cpd) && !this.k && ((ep1) d()).f(fpdVar)) {
            xe1.c.P1().b(":call-join-preview?link=".concat(((cpd) fpdVar).a), null);
            return;
        }
        if (((ep1) d()).k().j instanceof w55) {
            f(s16Var);
            return;
        }
        if (!((ep1) d()).f(fpdVar)) {
            if (((ep1) d()).k().g) {
                ((ep1) d()).e();
            }
            if (!wp1.a((sgc) t97Var.getValue())) {
                xe1.c.Z1();
            }
            c();
            return;
        }
        this.l = s16Var;
        boolean z = this.i;
        jrfVar.getClass();
        int i = z ? l1a.d : l1a.c;
        k77[] k77VarArr = BottomSheetWidget.B0;
        jc3 jc3VarC = rf0.c(l1a.f, 4, null);
        jc3VarC.f(new hge(l1a.e));
        jc3VarC.d(k1a.b, new hge(i));
        jc3VarC.c(k1a.a, new hge(l1a.b));
        ConfirmationBottomSheet confirmationBottomSheetE = jc3VarC.e();
        Widget widget = jrfVar.b;
        confirmationBottomSheetE.setTargetController(widget);
        rr3 parentController = widget;
        while (parentController.getParentController() != null) {
            parentController = parentController.getParentController();
        }
        ygc ygcVar = parentController instanceof ygc ? (ygc) parentController : null;
        sgc sgcVarS = ygcVar != null ? ygcVar.S() : null;
        confirmationBottomSheetE.y0(widget);
        if (sgcVarS != null) {
            vgc vgcVar = new vgc(confirmationBottomSheetE, null, null, null, false, -1);
            rf0.k(false, vgcVar, true, "BottomSheetWidget");
            sgcVarS.G(vgcVar);
        }
    }

    public final boolean b(int i, String[] strArr, int[] iArr) {
        if (i != 178) {
            return false;
        }
        boolean zB = e().b(strArr);
        jrf jrfVar = this.a;
        if (!zB) {
            for (int i2 : iArr) {
                if (i2 == -1) {
                    c();
                    jrfVar.g(etb.permission_detail_dialog_title, etb.permission_detail_dialog_subtitile);
                }
            }
            c();
            return false;
        }
        if (this.j) {
            s16 s16Var = this.l;
            boolean zF = ((ed3) this.d.getValue()).f();
            if (s16Var == null) {
                c();
            } else if (zF) {
                s16Var.invoke();
            } else {
                jrfVar.b();
            }
        } else {
            a(this.h, this.l);
        }
        return true;
    }

    public final void c() {
        this.l = null;
        this.h = null;
        this.i = false;
        this.j = false;
        this.k = false;
    }

    public final so1 d() {
        return (so1) this.b.getValue();
    }

    public final qna e() {
        return (qna) this.c.getValue();
    }

    public final void f(s16 s16Var) {
        if (!wp1.a((sgc) this.g.getValue()) && s16Var != null) {
            s16Var.invoke();
        }
        c();
    }

    public final boolean g(int i) {
        if (i == tob.call_permission_dialog_check_continue) {
            ((ep1) z11.a.c()).v();
            f(this.l);
            return true;
        }
        if (i != tob.call_permission_dialog_check_cancel) {
            return false;
        }
        c();
        return true;
    }

    public final void h(boolean z) {
        String str = ((ep1) d()).k().c;
        boolean z2 = ((ep1) d()).k().h;
        t97 t97Var = this.e;
        if (z && !e().b(qna.l)) {
            iq1 iq1Var = (iq1) t97Var.getValue();
            iq1Var.getClass();
            iq1.c(iq1Var, "REQUEST_PERMISSION_CAM", str, "OUT_OF_CALL", null, null, null, z2, 56);
        }
        if (e().b(qna.h)) {
            return;
        }
        iq1 iq1Var2 = (iq1) t97Var.getValue();
        iq1Var2.getClass();
        iq1.c(iq1Var2, "REQUEST_PERMISSION_MIC", str, "AFTER_INITIATION", null, null, null, z2, 56);
    }

    public final void i(long j, boolean z, s16 s16Var) {
        c();
        boolean zBooleanValue = ((Boolean) this.m.getValue()).booleanValue();
        jrf jrfVar = this.a;
        if (!zBooleanValue) {
            jrfVar.a();
            return;
        }
        bpd bpdVar = new bpd(new tk1(j, z));
        if (e().a(z, jrfVar)) {
            a(bpdVar, s16Var);
            return;
        }
        h(z);
        this.h = bpdVar;
        this.l = s16Var;
        this.i = z;
    }

    public final void j(String str, boolean z, boolean z2, boolean z3, s16 s16Var) {
        c();
        this.k = z3;
        boolean zBooleanValue = ((Boolean) this.n.getValue()).booleanValue();
        jrf jrfVar = this.a;
        if (!zBooleanValue || h0e.c0(str)) {
            jrfVar.a();
            return;
        }
        cpd cpdVar = new cpd(str, z);
        if (e().a(z2, jrfVar)) {
            a(cpdVar, s16Var);
            return;
        }
        h(z2);
        this.h = cpdVar;
        this.l = s16Var;
        this.i = z2;
    }

    public final void l(long j, boolean z, s16 s16Var) {
        c();
        dpd dpdVar = new dpd(new vk1(j, z));
        if (e().a(z, this.a)) {
            a(dpdVar, s16Var);
            return;
        }
        h(z);
        this.h = dpdVar;
        this.l = s16Var;
        this.i = z;
    }
}
