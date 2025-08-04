package defpackage;

import one.me.pinbars.PinBarsWidget;

/* loaded from: classes2.dex */
public final /* synthetic */ class tua implements s16 {
    public final /* synthetic */ int a;
    public final /* synthetic */ PinBarsWidget b;

    public /* synthetic */ tua(PinBarsWidget pinBarsWidget, int i) {
        this.a = i;
        this.b = pinBarsWidget;
    }

    @Override // defpackage.s16
    public final Object invoke() {
        PinBarsWidget pinBarsWidget = this.b;
        switch (this.a) {
            case 0:
                int i = PinBarsWidget.x0;
                tc6 tc6Var = pinBarsWidget.l0().X;
                if (tc6Var != null) {
                    i22 i22Var = (i22) tc6Var.a.getValue();
                    String str = null;
                    if (i22Var != null) {
                        o62 o62Var = i22Var.b;
                        n00 n00Var = o62Var == null ? null : o62Var.T;
                        if (n00Var != null) {
                            str = n00Var.c;
                        }
                    }
                    if (str == null || str.length() == 0) {
                        udd.q(tc6.class.getName(), "Can't join to group call in chat because joinLink is empty");
                    } else {
                        tc6Var.g.g(new yc6(str));
                    }
                }
                return jue.a;
            case 1:
                int i2 = PinBarsWidget.x0;
                return pinBarsWidget.getRouter();
            case 2:
                int i3 = PinBarsWidget.x0;
                qua quaVar = qua.a;
                pae paeVar = (pae) quaVar.getAccessor().c(pae.class);
                r7e r7eVarD = quaVar.getAccessor().d(ho2.class);
                r7e r7eVarD2 = quaVar.getAccessor().d(pj2.class);
                r7e r7eVarD3 = quaVar.getAccessor().d(kp2.class);
                va9 va9Var = (va9) quaVar.getAccessor().c(va9.class);
                r7e r7eVarD4 = quaVar.getAccessor().d(hba.class);
                rua ruaVar = (rua) pinBarsWidget.b.getValue();
                return new sua(paeVar, r7eVarD, r7eVarD2, r7eVarD3, quaVar.getAccessor().d(ap3.class), quaVar.getAccessor().d(ch3.class), quaVar.getAccessor().d(xf3.class), quaVar.getAccessor().d(so1.class), quaVar.getAccessor().d(r59.class), quaVar.getAccessor().d(f03.class), quaVar.getAccessor().d(jb5.class), va9Var, r7eVarD4, ruaVar);
            default:
                int i4 = PinBarsWidget.x0;
                return new we1(new r7e(new tua(pinBarsWidget, 1)), new jrf(pinBarsWidget, 0));
        }
    }
}
