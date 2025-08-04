package defpackage;

import java.util.Iterator;

/* loaded from: classes.dex */
public class ch4 extends se4 {
    public int m;

    public ch4(lrf lrfVar) {
        super(lrfVar);
        if (lrfVar instanceof ak6) {
            this.e = 2;
        } else {
            this.e = 3;
        }
    }

    @Override // defpackage.se4
    public final void d(int i) {
        if (this.j) {
            return;
        }
        this.j = true;
        this.g = i;
        Iterator it = this.k.iterator();
        while (it.hasNext()) {
            pe4 pe4Var = (pe4) it.next();
            pe4Var.a(pe4Var);
        }
    }
}
