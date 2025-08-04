package defpackage;

/* loaded from: classes2.dex */
public final /* synthetic */ class hme implements s16 {
    public final /* synthetic */ int a;
    public final /* synthetic */ jme b;

    public /* synthetic */ hme(jme jmeVar, int i) {
        this.a = i;
        this.b = jmeVar;
    }

    @Override // defpackage.s16
    public final Object invoke() {
        switch (this.a) {
            case 0:
                this.b.dismiss();
                return jue.a;
            default:
                jme jmeVar = this.b;
                return new eme(jmeVar.X, jmeVar.Y, jmeVar.c);
        }
    }
}
