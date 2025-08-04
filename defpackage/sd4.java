package defpackage;

import java.util.Iterator;

/* loaded from: classes2.dex */
public final /* synthetic */ class sd4 implements iy7 {
    public final /* synthetic */ td4 a;

    @Override // defpackage.iy7
    public final void q(jy7 jy7Var) {
        td4 td4Var = this.a;
        td4Var.d = jy7Var;
        Iterator it = td4Var.c.iterator();
        while (it.hasNext()) {
            ((iy7) it.next()).q(jy7Var);
        }
    }
}
