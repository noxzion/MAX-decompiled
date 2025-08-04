package defpackage;

/* loaded from: classes2.dex */
public final class wp6 extends u2 {
    public final /* synthetic */ int c;
    public final /* synthetic */ xp6 o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ wp6(xp6 xp6Var, int i) {
        super(9, (Object) null);
        this.c = i;
        this.o = xp6Var;
    }

    @Override // defpackage.u2
    public final void L1(Object obj, Object obj2) throws NumberFormatException {
        switch (this.c) {
            case 0:
                oq6 oq6Var = (oq6) obj2;
                oq6 oq6Var2 = (oq6) obj;
                if (hhd.f(oq6Var2 != null ? Integer.valueOf(oq6Var2.getWidth()) : null, oq6Var != null ? Integer.valueOf(oq6Var.getWidth()) : null)) {
                    if (hhd.f(oq6Var2 != null ? Integer.valueOf(oq6Var2.getHeight()) : null, oq6Var != null ? Integer.valueOf(oq6Var.getHeight()) : null)) {
                    }
                }
                xp6 xp6Var = this.o;
                xp6Var.post(new vp6(0, xp6Var));
                break;
            case 1:
                if (!hhd.f(obj, obj2)) {
                    xp6 xp6Var2 = this.o;
                    ((y66) xp6Var2.getHierarchy()).k(xp6Var2.getOverlayDrawable());
                    break;
                }
                break;
            default:
                if (!hhd.f(obj, obj2)) {
                    this.o.setup((tp6) obj2);
                    break;
                }
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wp6(Object obj, xp6 xp6Var) {
        super(9, obj);
        this.c = 2;
        this.o = xp6Var;
    }
}
