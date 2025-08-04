package defpackage;

import java.util.Iterator;

/* loaded from: classes2.dex */
public final class vre extends ure {
    public boolean b;
    public Iterator c;
    public boolean d;
    public final /* synthetic */ lf5 e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vre(lf5 lf5Var, Object obj) {
        super(obj);
        this.e = lf5Var;
        dyc dycVar = lf5Var.X;
    }

    @Override // defpackage.zre
    public final Object a() {
        boolean z = this.d;
        lf5 lf5Var = this.e;
        Object obj = this.a;
        if (!z && this.c == null) {
            u16 u16Var = ((ase) lf5Var.X).d;
            if (u16Var != null && !((Boolean) u16Var.invoke(obj)).booleanValue()) {
                return null;
            }
            dyc dycVar = (dyc) ((ase) lf5Var.X).b.invoke(obj);
            Iterator it = dycVar != null ? dycVar.iterator() : null;
            this.c = it;
            if (it == null) {
                i26 i26Var = ((ase) lf5Var.X).f;
                if (i26Var != null) {
                    i26Var.invoke(obj, new IllegalStateException("Cannot list leafs of " + obj));
                }
                this.d = true;
            }
        }
        Iterator it2 = this.c;
        if (it2 != null && it2.hasNext()) {
            return this.c.next();
        }
        if (!this.b) {
            this.b = true;
            return obj;
        }
        u16 u16Var2 = ((ase) lf5Var.X).e;
        if (u16Var2 == null) {
            return null;
        }
        u16Var2.invoke(obj);
        return null;
    }
}
