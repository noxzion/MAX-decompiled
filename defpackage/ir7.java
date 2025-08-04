package defpackage;

import android.content.Context;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import java.io.IOException;

/* loaded from: classes2.dex */
public final class ir7 implements etd {
    public final /* synthetic */ int a;
    public final qud b;
    public final FrameLayout c;

    public ir7(Context context, int i) {
        this.a = i;
        switch (i) {
            case 1:
                tsd tsdVar = new tsd(context);
                this.c = tsdVar;
                this.b = new qud(tsdVar);
                break;
            case 2:
                cqf cqfVar = new cqf(context);
                this.c = cqfVar;
                this.b = new qud(cqfVar);
                break;
            default:
                gr7 gr7Var = new gr7(context);
                this.c = gr7Var;
                this.b = new qud(gr7Var);
                break;
        }
    }

    private final void c(er7 er7Var) {
    }

    @Override // defpackage.etd
    public final void a(ktd ktdVar) throws InterruptedException, IOException {
        switch (this.a) {
            case 0:
                qud qudVar = this.b;
                qudVar.b(ktdVar);
                qudVar.c();
                ((gr7) this.c).a(ktdVar, Math.max(350, qudVar.b ? qudVar.d : qudVar.c));
                break;
            case 1:
                qud qudVar2 = this.b;
                qudVar2.b(ktdVar);
                qudVar2.c();
                ((tsd) this.c).a(ktdVar);
                break;
            default:
                qud qudVar3 = this.b;
                qudVar3.b(ktdVar);
                qudVar3.c();
                ((cqf) this.c).a(ktdVar, Math.max(350, qudVar3.b ? qudVar3.d : qudVar3.c));
                break;
        }
    }

    @Override // defpackage.etd
    public final void b(er7 er7Var) {
        switch (this.a) {
            case 0:
                ((gr7) this.c).b(er7Var);
                break;
            case 1:
                break;
            default:
                ((cqf) this.c).b(er7Var);
                break;
        }
    }

    @Override // defpackage.etd
    public final void setParent(ViewGroup viewGroup) {
        switch (this.a) {
            case 0:
                qud qudVar = this.b;
                gr7 gr7Var = (gr7) this.c;
                gr7Var.setSizeConfigurator(qudVar);
                viewGroup.addView(gr7Var, new ViewGroup.LayoutParams(-1, -1));
                break;
            case 1:
                qud qudVar2 = this.b;
                tsd tsdVar = (tsd) this.c;
                tsdVar.setSizeConfigurator(qudVar2);
                viewGroup.addView(tsdVar, new ViewGroup.LayoutParams(-1, -1));
                break;
            default:
                qud qudVar3 = this.b;
                cqf cqfVar = (cqf) this.c;
                cqfVar.setSizeConfigurator(qudVar3);
                viewGroup.addView(cqfVar, new ViewGroup.LayoutParams(-1, -1));
                break;
        }
    }
}
