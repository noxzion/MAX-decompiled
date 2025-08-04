package defpackage;

import java.util.List;
import java.util.Objects;

/* loaded from: classes2.dex */
public final /* synthetic */ class lu4 implements j26, of3 {
    public final /* synthetic */ int a;
    public final /* synthetic */ mu4 b;

    public /* synthetic */ lu4(mu4 mu4Var, int i) {
        this.a = i;
        this.b = mu4Var;
    }

    @Override // defpackage.of3
    public void accept(Object obj) {
        List list = (List) obj;
        mu4 mu4Var = this.b;
        mu4Var.d = list;
        mu4Var.a.c(list);
    }

    @Override // defpackage.j26
    /* renamed from: apply */
    public Object mo45apply(Object obj) {
        switch (this.a) {
            case 0:
                au4 au4Var = (au4) obj;
                mu4 mu4Var = this.b;
                mu4Var.getClass();
                return new au9(ms9.j(au4Var.a), new lu4(mu4Var, 2), 1).v().h(new r34(8, au4Var));
            default:
                gt4 gt4Var = (gt4) obj;
                mu4 mu4Var2 = this.b;
                mu4Var2.getClass();
                n73 n73VarJ = ms9.j(gt4Var.d);
                nu4 nu4Var = mu4Var2.c;
                Objects.requireNonNull(nu4Var);
                return new au9(n73VarJ, new r34(9, nu4Var), 3).v().h(new e44(mu4Var2, 8, gt4Var));
        }
    }
}
