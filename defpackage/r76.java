package defpackage;

/* loaded from: classes2.dex */
public final class r76 {
    public volatile long a;
    public volatile long b;
    public final /* synthetic */ s76 c;

    public r76(s76 s76Var) {
        this.c = s76Var;
    }

    @a1e
    public final void onEvent(o92 o92Var) {
        if (o92Var.a != this.b) {
            return;
        }
        udd.q("s76", "onEvent " + o92Var);
        this.c.d.makeCompleting$kotlinx_coroutines_core(this.c.c.y(this.a));
    }
}
