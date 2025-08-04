package defpackage;

/* loaded from: classes2.dex */
public final class qy7 extends u2 {
    public final /* synthetic */ int c;
    public final /* synthetic */ ry7 o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ qy7(ry7 ry7Var, int i) {
        super(9, (Object) null);
        this.c = i;
        this.o = ry7Var;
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
                ry7 ry7Var = this.o;
                ry7Var.post(new vp6(9, ry7Var));
                break;
            case 1:
                if (!hhd.f(obj, obj2)) {
                    this.o.setup((tp6) obj2);
                    break;
                }
                break;
            default:
                if (!hhd.f(obj, obj2)) {
                    ry7 ry7Var2 = this.o;
                    ((y66) ry7Var2.getHierarchy()).k(ry7Var2.getOverlayDrawable());
                    break;
                }
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qy7(Object obj, ry7 ry7Var) {
        super(9, obj);
        this.c = 1;
        this.o = ry7Var;
    }
}
