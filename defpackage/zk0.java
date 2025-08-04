package defpackage;

import android.content.Context;
import android.net.Uri;
import com.facebook.drawee.view.SimpleDraweeView;

/* loaded from: classes.dex */
public final class zk0 extends chd {
    public final /* synthetic */ int J0 = 0;
    public final u16 K0;

    public zk0(Context context, lr5 lr5Var) {
        super(new yk0(context));
        this.K0 = lr5Var;
    }

    @Override // defpackage.chd
    public final void A(pg7 pg7Var) throws NumberFormatException {
        tr6 tr6VarA;
        tr6 tr6VarA2;
        switch (this.J0) {
            case 0:
                rr5 rr5Var = (rr5) pg7Var;
                yk0 yk0Var = (yk0) this.a;
                yk0Var.c.setText(rr5Var.b);
                yk0Var.o.setText(rr5Var.o);
                yk0Var.setBackgroundColor(rr5Var.c);
                String str = rr5Var.X;
                if (str != null) {
                    ur6 ur6VarD = ur6.d(Uri.parse(str));
                    ur6VarD.d = yk0Var.b;
                    tr6VarA = ur6VarD.a();
                } else {
                    tr6VarA = null;
                }
                SimpleDraweeView simpleDraweeView = yk0Var.w0;
                if (tr6VarA != null) {
                    fr6 fr6VarU = a06.u();
                    fr6VarU.getClass();
                    er6 er6Var = new er6(fr6VarU, tr6VarA, yk0Var);
                    qcc qccVar = yk0Var.a;
                    qccVar.a(er6Var);
                    if (simpleDraweeView.getController() == null) {
                        ywa ywaVar = a06.a.get();
                        ywaVar.g = qccVar;
                        ywaVar.k = true;
                        simpleDraweeView.setController(ywaVar.a());
                    }
                    simpleDraweeView.setVisibility(0);
                } else {
                    simpleDraweeView.setController(null);
                    simpleDraweeView.setVisibility(8);
                }
                a24.Z(yk0Var, 300L, new ub(this, 2, rr5Var));
                break;
            default:
                rr5 rr5Var2 = (rr5) pg7Var;
                sr5 sr5Var = (sr5) this.a;
                sr5Var.c.setText(rr5Var2.b);
                sr5Var.o.setText(rr5Var2.o);
                sr5Var.setBackgroundColor(rr5Var2.c);
                String str2 = rr5Var2.X;
                if (str2 != null) {
                    ur6 ur6VarD2 = ur6.d(Uri.parse(str2));
                    ur6VarD2.d = sr5Var.b;
                    tr6VarA2 = ur6VarD2.a();
                } else {
                    tr6VarA2 = null;
                }
                SimpleDraweeView simpleDraweeView2 = sr5Var.w0;
                if (tr6VarA2 != null) {
                    fr6 fr6VarU2 = a06.u();
                    fr6VarU2.getClass();
                    er6 er6Var2 = new er6(fr6VarU2, tr6VarA2, sr5Var);
                    qcc qccVar2 = sr5Var.a;
                    qccVar2.a(er6Var2);
                    if (simpleDraweeView2.getController() == null) {
                        ywa ywaVar2 = a06.a.get();
                        ywaVar2.g = qccVar2;
                        ywaVar2.k = true;
                        simpleDraweeView2.setController(ywaVar2.a());
                    }
                    simpleDraweeView2.setVisibility(0);
                } else {
                    simpleDraweeView2.setController(null);
                    simpleDraweeView2.setVisibility(8);
                }
                a24.Z(sr5Var, 300L, new ub(this, 29, rr5Var2));
                break;
        }
    }

    public zk0(Context context, u16 u16Var) {
        super(new sr5(context));
        this.K0 = u16Var;
    }
}
