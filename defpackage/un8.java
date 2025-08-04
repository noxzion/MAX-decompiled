package defpackage;

/* loaded from: classes2.dex */
public final /* synthetic */ class un8 implements u16 {
    public final /* synthetic */ int a;
    public final /* synthetic */ boolean b;

    public /* synthetic */ un8(boolean z, int i) {
        this.a = i;
        this.b = z;
    }

    @Override // defpackage.u16
    public final Object invoke(Object obj) {
        pda pdaVar = (pda) obj;
        switch (this.a) {
            case 0:
                return new a1f(0, this.b ? pdaVar.a().c().c.n : pdaVar.a().f().c.n);
            case 1:
                return new a1f(0, this.b ? pdaVar.a().c().c.l : pdaVar.a().f().c.l);
            default:
                return new a1f(0, this.b ? pdaVar.getIcon().a.c : pdaVar.a().o().b.a);
        }
    }
}
