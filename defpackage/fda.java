package defpackage;

/* loaded from: classes.dex */
public final class fda extends u2 {
    public final /* synthetic */ int c = 1;
    public final /* synthetic */ gda o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fda(sz9 sz9Var, gda gdaVar) {
        super(9, sz9Var);
        this.o = gdaVar;
    }

    @Override // defpackage.u2
    public final void L1(Object obj, Object obj2) {
        switch (this.c) {
            case 0:
                if (!hhd.f((sz9) obj, (sz9) obj2)) {
                    gda.a(this.o);
                    break;
                }
                break;
            default:
                if (!hhd.f(obj, obj2)) {
                    ((Boolean) obj2).getClass();
                    ((Boolean) obj).getClass();
                    gda.a(this.o);
                    break;
                }
                break;
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public fda(gda gdaVar) {
        Boolean bool = Boolean.TRUE;
        this.o = gdaVar;
        super(9, bool);
    }
}
