package defpackage;

import android.view.View;
import one.me.complaintbottomsheet.ComplaintBottomSheet;

/* loaded from: classes.dex */
public final class o63 extends pr3 {
    public final /* synthetic */ int a;
    public final Object b;

    public /* synthetic */ o63(int i, Object obj) {
        this.a = i;
        this.b = obj;
    }

    private final void u(rr3 rr3Var) {
    }

    @Override // defpackage.pr3
    public void d(rr3 rr3Var) {
        switch (this.a) {
            case 2:
                ((ds3) this.b).a.d(nb7.ON_CREATE);
                break;
        }
    }

    @Override // defpackage.pr3
    public void g(rr3 rr3Var) {
        switch (this.a) {
            case 1:
                ((iu1) this.b).b.d(nb7.ON_RESUME);
                break;
            case 2:
                ((ds3) this.b).a.d(nb7.ON_RESUME);
                break;
            case 3:
                tt6 tt6Var = (tt6) yr7.a.getAccessor().e();
                if (tt6Var != null) {
                    tt6Var.e(Integer.valueOf(((mnc) this.b).a));
                    break;
                }
                break;
        }
    }

    @Override // defpackage.pr3
    public void h(rr3 rr3Var) {
        switch (this.a) {
            case 1:
                ((iu1) this.b).b.d(nb7.ON_CREATE);
                break;
        }
    }

    @Override // defpackage.pr3
    public void j(rr3 rr3Var, View view) {
        switch (this.a) {
            case 1:
                ((iu1) this.b).b.d(nb7.ON_START);
                break;
            case 2:
                ds3 ds3Var = (ds3) this.b;
                xie.G(view, ds3Var);
                if (!x87.i0(rr3Var)) {
                    ds3Var.a.d(nb7.ON_CREATE);
                    break;
                }
                break;
        }
    }

    @Override // defpackage.pr3
    public void k(rr3 rr3Var) {
        Object obj = this.b;
        switch (this.a) {
            case 0:
                k77[] k77VarArr = ComplaintBottomSheet.X;
                ((ComplaintBottomSheet) obj).getClass();
                t63.c.P1().d();
                break;
            case 4:
                ((sgc) obj).d.remove(rr3Var);
                break;
        }
    }

    @Override // defpackage.pr3
    public void l(rr3 rr3Var) {
        switch (this.a) {
            case 2:
                ds3 ds3Var = (ds3) this.b;
                if (ds3Var.a.d.a(ob7.c)) {
                    ds3Var.a.d(nb7.ON_DESTROY);
                    break;
                }
                break;
        }
    }

    @Override // defpackage.pr3
    public void n(rr3 rr3Var, View view) {
        switch (this.a) {
            case 2:
                ((ds3) this.b).a.d(nb7.ON_START);
                break;
        }
    }

    @Override // defpackage.pr3
    public void p(rr3 rr3Var) {
        int i = this.a;
    }

    @Override // defpackage.pr3
    public void q(rr3 rr3Var) {
        switch (this.a) {
            case 2:
                ds3 ds3Var = (ds3) this.b;
                if (ds3Var.a.d == ob7.a) {
                    ds3Var.a = new pc7(ds3Var);
                    break;
                }
                break;
        }
    }

    @Override // defpackage.pr3
    public void r(rr3 rr3Var) {
        switch (this.a) {
            case 1:
                pc7 pc7Var = ((iu1) this.b).b;
                if (pc7Var.d != ob7.b) {
                    pc7Var.d(nb7.ON_DESTROY);
                    break;
                }
                break;
        }
    }

    @Override // defpackage.pr3
    public void s(rr3 rr3Var, View view) {
        switch (this.a) {
            case 1:
                ((iu1) this.b).b.d(nb7.ON_STOP);
                break;
            case 2:
                ((ds3) this.b).a.d(nb7.ON_STOP);
                break;
        }
    }

    @Override // defpackage.pr3
    public void t(rr3 rr3Var) {
        switch (this.a) {
            case 1:
                ((iu1) this.b).b.d(nb7.ON_PAUSE);
                break;
            case 2:
                ((ds3) this.b).a.d(nb7.ON_PAUSE);
                break;
        }
    }
}
