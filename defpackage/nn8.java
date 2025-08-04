package defpackage;

/* loaded from: classes2.dex */
public final class nn8 extends u2 {
    public final /* synthetic */ int c;
    public final /* synthetic */ on8 o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ nn8(Object obj, on8 on8Var, int i) {
        super(9, obj);
        this.c = i;
        this.o = on8Var;
    }

    @Override // defpackage.u2
    public final void L1(Object obj, Object obj2) {
        switch (this.c) {
            case 0:
                if (!hhd.f(obj, obj2)) {
                    on8 on8Var = this.o;
                    on8Var.c((int[]) obj2, on8Var.getBounds());
                    break;
                }
                break;
            default:
                if (!hhd.f(obj, obj2)) {
                    on8 on8Var2 = this.o;
                    on8Var2.d((int[]) obj2, on8Var2.getBounds());
                    break;
                }
                break;
        }
    }
}
