package defpackage;

/* loaded from: classes.dex */
public final /* synthetic */ class we8 implements Runnable {
    public final /* synthetic */ i78 X;
    public final /* synthetic */ int a;
    public final /* synthetic */ jn b;
    public final /* synthetic */ cf8 c;
    public final /* synthetic */ yi7 o;

    public /* synthetic */ we8(jn jnVar, cf8 cf8Var, yi7 yi7Var, i78 i78Var, int i) {
        this.a = i;
        this.b = jnVar;
        this.c = cf8Var;
        this.o = yi7Var;
        this.X = i78Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                jn jnVar = this.b;
                this.c.x(jnVar.b, (se8) jnVar.c, this.o, this.X);
                break;
            case 1:
                jn jnVar2 = this.b;
                this.c.t(jnVar2.b, (se8) jnVar2.c, this.o, this.X);
                break;
            default:
                jn jnVar3 = this.b;
                this.c.r(jnVar3.b, (se8) jnVar3.c, this.o, this.X);
                break;
        }
    }
}
