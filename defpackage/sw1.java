package defpackage;

import java.util.Iterator;

/* loaded from: classes.dex */
public final class sw1 extends ps1 {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ sw1(int i, Object obj) {
        this.a = i;
        this.b = obj;
    }

    @Override // defpackage.ps1
    public void b(int i, ws1 ws1Var) {
        switch (this.a) {
            case 1:
                d39 d39Var = (d39) this.b;
                synchronized (d39Var.a) {
                    try {
                        if (d39Var.X) {
                            return;
                        }
                        d39Var.x0.put(ws1Var.getTimestamp(), new xs1(ws1Var));
                        d39Var.g();
                        return;
                    } finally {
                    }
                }
            case 2:
                Iterator it = ((zcf) this.b).a.iterator();
                while (it.hasNext()) {
                    c2d c2dVar = ((mye) it.next()).n;
                    Iterator it2 = c2dVar.g.e.iterator();
                    while (it2.hasNext()) {
                        ((ps1) it2.next()).b(i, new kg5(ws1Var, c2dVar.g.g, -1L));
                    }
                }
                return;
            default:
                return;
        }
    }

    @Override // defpackage.ps1
    public void d(int i) {
        switch (this.a) {
            case 0:
                pa2.A().execute(new ds1(5, this));
                break;
        }
    }
}
