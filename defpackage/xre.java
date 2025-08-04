package defpackage;

/* loaded from: classes2.dex */
public final class xre extends zre {
    public boolean b;
    public final /* synthetic */ lf5 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xre(lf5 lf5Var, Object obj) {
        super(obj);
        this.c = lf5Var;
        dyc dycVar = lf5Var.X;
    }

    @Override // defpackage.zre
    public final Object a() {
        boolean z = this.b;
        lf5 lf5Var = this.c;
        Object obj = this.a;
        if (z) {
            u16 u16Var = ((ase) lf5Var.X).e;
            if (u16Var == null) {
                return null;
            }
            u16Var.invoke(obj);
            return null;
        }
        this.b = true;
        u16 u16Var2 = ((ase) lf5Var.X).d;
        if (u16Var2 != null) {
        }
        return obj;
    }
}
