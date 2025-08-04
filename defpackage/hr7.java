package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.io.IOException;

/* loaded from: classes2.dex */
public final class hr7 extends chd {
    public final /* synthetic */ int J0;
    public final int K0;
    public ktd L0;

    public hr7(Context context, htd htdVar, int i, int i2) {
        this.J0 = i2;
        switch (i2) {
            case 1:
                tsd tsdVar = new tsd(context);
                super(tsdVar);
                this.K0 = i;
                int iX = i == 0 ? -2 : a24.X(i * dh4.c().getDisplayMetrics().density);
                tsdVar.setLayoutParams(new ViewGroup.LayoutParams(iX, iX));
                a24.Z(tsdVar, 300L, new p7d(this, 6, htdVar));
                tsdVar.setOnLongClickListener(new eb1(this, 7, htdVar));
                break;
            case 2:
                cqf cqfVar = new cqf(context);
                super(cqfVar);
                int iMin = Math.min(350, a24.X(i * dh4.c().getDisplayMetrics().density));
                this.K0 = iMin;
                cqfVar.setLayoutParams(new ViewGroup.LayoutParams(iMin, iMin));
                a24.Z(cqfVar, 300L, new p7d(this, 15, htdVar));
                cqfVar.setOnLongClickListener(new eb1(this, 9, htdVar));
                break;
            default:
                gr7 gr7Var = new gr7(context);
                super(gr7Var);
                int iMin2 = Math.min(350, a24.X(i * dh4.c().getDisplayMetrics().density));
                this.K0 = iMin2;
                gr7Var.setLayoutParams(new ViewGroup.LayoutParams(iMin2, iMin2));
                a24.Z(gr7Var, 300L, new xv5(this, 8, htdVar));
                gr7Var.setOnLongClickListener(new eb1(this, 3, htdVar));
                break;
        }
    }

    @Override // defpackage.chd
    public final void A(pg7 pg7Var) throws InterruptedException, IOException {
        switch (this.J0) {
            case 0:
                if (pg7Var instanceof ktd) {
                    ktd ktdVar = (ktd) pg7Var;
                    this.L0 = ktdVar;
                    View view = this.a;
                    ((gr7) view).a(ktdVar, this.K0);
                    ((gr7) view).setAlpha(ktdVar.A0 ? 0.3f : 1.0f);
                    break;
                }
                break;
            case 1:
                if (pg7Var instanceof ktd) {
                    ktd ktdVar2 = (ktd) pg7Var;
                    this.L0 = ktdVar2;
                    int i = this.K0;
                    View view2 = this.a;
                    if (i == 0) {
                        ((tsd) view2).setSizeConfigurator(new qud(view2));
                    }
                    ((tsd) view2).a(ktdVar2);
                    ((tsd) view2).setAlpha(ktdVar2.A0 ? 0.3f : 1.0f);
                    break;
                }
                break;
            default:
                if (pg7Var instanceof ktd) {
                    ktd ktdVar3 = (ktd) pg7Var;
                    this.L0 = ktdVar3;
                    View view3 = this.a;
                    ((cqf) view3).a(ktdVar3, this.K0);
                    ((cqf) view3).setAlpha(ktdVar3.A0 ? 0.3f : 1.0f);
                    break;
                }
                break;
        }
    }

    @Override // defpackage.chd
    public final void B(pg7 pg7Var, Object obj) throws InterruptedException, IOException {
        switch (this.J0) {
            case 0:
                if (!(obj instanceof jtd)) {
                    A(pg7Var);
                    break;
                } else {
                    ((gr7) this.a).setAlpha(((jtd) obj).a ? 0.3f : 1.0f);
                    break;
                }
            case 1:
                if (!(obj instanceof jtd)) {
                    A(pg7Var);
                    break;
                } else {
                    ((tsd) this.a).setAlpha(((jtd) obj).a ? 0.3f : 1.0f);
                    break;
                }
            default:
                if (!(obj instanceof jtd)) {
                    A(pg7Var);
                    break;
                } else {
                    ((cqf) this.a).setAlpha(((jtd) obj).a ? 0.3f : 1.0f);
                    break;
                }
        }
    }
}
