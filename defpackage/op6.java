package defpackage;

import java.lang.ref.WeakReference;

/* loaded from: classes.dex */
public final /* synthetic */ class op6 implements pw5 {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ op6(int i, Object obj) {
        this.a = i;
        this.b = obj;
    }

    @Override // defpackage.pw5
    public final void a(lr6 lr6Var) {
        pw5 pw5Var;
        switch (this.a) {
            case 0:
                qp6 qp6Var = (qp6) ((WeakReference) ((pp6) this.b).X).get();
                if (qp6Var != null) {
                    qp6Var.C0.execute(new oc4(29, qp6Var));
                    return;
                }
                return;
            default:
                yic yicVar = (yic) this.b;
                synchronized (yicVar.a) {
                    try {
                        int i = yicVar.b - 1;
                        yicVar.b = i;
                        if (yicVar.c && i == 0) {
                            yicVar.close();
                        }
                        pw5Var = yicVar.Y;
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                if (pw5Var != null) {
                    pw5Var.a(lr6Var);
                    return;
                }
                return;
        }
    }
}
