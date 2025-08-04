package defpackage;

/* loaded from: classes2.dex */
public final /* synthetic */ class r0b implements s16 {
    public final /* synthetic */ int a;
    public final /* synthetic */ z0b b;

    public /* synthetic */ r0b(z0b z0bVar, int i) {
        this.a = i;
        this.b = z0bVar;
    }

    @Override // defpackage.s16
    public final Object invoke() {
        switch (this.a) {
            case 0:
                t0b t0bVar = this.b.a;
                if (t0bVar != null) {
                    t0bVar.k();
                }
                return jue.a;
            case 1:
                t0b t0bVar2 = this.b.a;
                if (t0bVar2 != null) {
                    t0bVar2.h();
                }
                return jue.a;
            case 2:
                return new q0b(this.b.a);
            default:
                t0b t0bVar3 = this.b.a;
                if (t0bVar3 != null) {
                    t0bVar3.k();
                }
                return jue.a;
        }
    }
}
