package defpackage;

import java.util.Iterator;

/* loaded from: classes2.dex */
public final class wre extends ure {
    public final Iterator b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wre(lf5 lf5Var, Object obj) {
        super(obj);
        ase aseVar = (ase) lf5Var.X;
        dyc dycVar = (dyc) aseVar.b.invoke(obj);
        this.b = dycVar != null ? dycVar.iterator() : null;
    }

    @Override // defpackage.zre
    public final Object a() {
        Iterator it = this.b;
        if (it == null || !it.hasNext()) {
            return null;
        }
        return it.next();
    }
}
