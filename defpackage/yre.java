package defpackage;

import java.util.Iterator;

/* loaded from: classes2.dex */
public final class yre extends ure {
    public boolean b;
    public Iterator c;
    public final /* synthetic */ lf5 d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yre(lf5 lf5Var, Object obj) {
        super(obj);
        this.d = lf5Var;
        dyc dycVar = lf5Var.X;
    }

    @Override // defpackage.zre
    public final Object a() {
        i26 i26Var;
        boolean z = this.b;
        lf5 lf5Var = this.d;
        Object obj = this.a;
        if (!z) {
            u16 u16Var = ((ase) lf5Var.X).d;
            if (u16Var != null && !((Boolean) u16Var.invoke(obj)).booleanValue()) {
                return null;
            }
            this.b = true;
            return obj;
        }
        Iterator it = this.c;
        if (it != null && !it.hasNext()) {
            u16 u16Var2 = ((ase) lf5Var.X).e;
            if (u16Var2 == null) {
                return null;
            }
            u16Var2.invoke(obj);
            return null;
        }
        if (this.c == null) {
            dyc dycVar = (dyc) ((ase) lf5Var.X).b.invoke(obj);
            Iterator it2 = dycVar != null ? dycVar.iterator() : null;
            this.c = it2;
            if (it2 == null && (i26Var = ((ase) lf5Var.X).f) != null) {
                i26Var.invoke(obj, new IllegalStateException("Cannot list leafs of " + obj));
            }
            Iterator it3 = this.c;
            if (it3 == null || !it3.hasNext()) {
                u16 u16Var3 = ((ase) lf5Var.X).e;
                if (u16Var3 != null) {
                    u16Var3.invoke(obj);
                }
                return null;
            }
        }
        return this.c.next();
    }
}
