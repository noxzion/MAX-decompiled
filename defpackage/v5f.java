package defpackage;

/* loaded from: classes2.dex */
public final /* synthetic */ class v5f implements s16 {
    public final /* synthetic */ int a;
    public final /* synthetic */ a6f b;

    public /* synthetic */ v5f(a6f a6fVar, int i) {
        this.a = i;
        this.b = a6fVar;
    }

    @Override // defpackage.s16
    public final Object invoke() {
        switch (this.a) {
            case 0:
                t97 t97Var = (t97) this.b.o.c;
                if (t97Var.a()) {
                    f9f f9fVar = (f9f) t97Var.getValue();
                    f9fVar.setAlpha(1.0f);
                    f9fVar.setVisibility(0);
                }
                return jue.a;
            case 1:
                return a6f.b(this.b);
            case 2:
                return a6f.d(this.b);
            default:
                return a6f.a(this.b);
        }
    }
}
