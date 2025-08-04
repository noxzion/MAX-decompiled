package defpackage;

import android.view.View;
import java.util.Collections;

/* loaded from: classes.dex */
public final class rr2 implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ sr2 b;

    public /* synthetic */ rr2(View view, sr2 sr2Var, int i) {
        this.a = i;
        this.b = sr2Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                tp2.a.b().b(Collections.singletonList(new pma(1)));
                sr2 sr2Var = this.b;
                sr2Var.a.q0(sr2Var);
                break;
            default:
                sr2 sr2Var2 = this.b;
                if (((Boolean) sr2Var2.b.invoke()).booleanValue()) {
                    tp2.a.b().b(Collections.singletonList(new pma(1)));
                    sr2Var2.a.q0(sr2Var2);
                    break;
                }
                break;
        }
    }
}
