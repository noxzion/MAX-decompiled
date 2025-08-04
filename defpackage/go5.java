package defpackage;

/* loaded from: classes.dex */
public final class go5 extends p0 {
    public final Object X;
    public final /* synthetic */ int c;
    public final boolean o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ go5(an5 an5Var, Object obj, int i) {
        super(an5Var);
        this.c = i;
        this.X = obj;
        this.o = true;
    }

    @Override // defpackage.an5
    public final void g(b1e b1eVar) {
        switch (this.c) {
            case 0:
                this.b.d(new fo5(b1eVar, this.X, this.o));
                break;
            default:
                omc omcVarA = ((qmc) this.X).a();
                jo5 jo5Var = new jo5(b1eVar, omcVarA, this.b, this.o);
                b1eVar.e(jo5Var);
                omcVarA.b(jo5Var);
                break;
        }
    }
}
