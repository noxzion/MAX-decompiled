package defpackage;

import android.os.Bundle;

/* loaded from: classes2.dex */
public final /* synthetic */ class xp implements tx9, of3, d1a, au, yx5 {
    public final /* synthetic */ int a;
    public final /* synthetic */ u16 b;

    public /* synthetic */ xp(int i, u16 u16Var) {
        this.a = i;
        this.b = u16Var;
    }

    @Override // defpackage.tx9
    public void a(Object obj) {
        switch (this.a) {
            case 0:
                this.b.invoke(obj);
                break;
            default:
                this.b.invoke(obj);
                break;
        }
    }

    @Override // defpackage.of3
    public void accept(Object obj) {
        switch (this.a) {
            case 1:
                this.b.invoke((y52) obj);
                break;
            case 2:
            default:
                this.b.invoke((m00) obj);
                break;
            case 3:
                p10 p10Var = (p10) obj;
                vw6 vw6Var = p10Var.b;
                if (vw6Var != null) {
                    uw6 uw6Var = new uw6();
                    uw6Var.a = vw6Var.a;
                    uw6Var.b = vw6Var.b;
                    this.b.invoke(uw6Var);
                    p10Var.b = new vw6(uw6Var);
                    break;
                }
                break;
        }
    }

    @Override // defpackage.au
    public ch7 apply(Object obj) {
        return (ch7) this.b.invoke(obj);
    }

    @Override // defpackage.yx5
    public void b(String str, Bundle bundle) {
        bmc bmcVar = (bmc) bundle.getParcelable(str);
        if (bmcVar == null) {
            return;
        }
        this.b.invoke(bmcVar);
    }

    @Override // defpackage.d1a
    public void c(int i) {
        this.b.invoke(Integer.valueOf(i));
    }
}
