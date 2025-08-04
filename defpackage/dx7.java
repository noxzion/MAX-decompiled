package defpackage;

/* loaded from: classes.dex */
public final class dx7 extends an5 {
    public final /* synthetic */ int b;
    public final ay7[] c;

    public /* synthetic */ dx7(ay7[] ay7VarArr, int i) {
        this.b = i;
        this.c = ay7VarArr;
    }

    @Override // defpackage.an5
    public final void g(b1e b1eVar) {
        switch (this.b) {
            case 0:
                cx7 cx7Var = new cx7(b1eVar, this.c);
                b1eVar.e(cx7Var);
                cx7Var.c();
                break;
            default:
                ay7[] ay7VarArr = this.c;
                int length = ay7VarArr.length;
                rx7 rx7Var = new rx7(b1eVar, length, length <= an5.a ? new sx7(length) : new qx7());
                b1eVar.e(rx7Var);
                ey eyVar = rx7Var.X;
                for (ay7 ay7Var : ay7VarArr) {
                    if (!rx7Var.Z && eyVar.get() == null) {
                        ay7Var.a(rx7Var);
                    }
                }
                break;
        }
    }
}
