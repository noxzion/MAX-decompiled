package defpackage;

/* loaded from: classes.dex */
public abstract class p18 extends n18 {
    public final /* synthetic */ wd8 f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p18(wd8 wd8Var) {
        super(wd8Var);
        this.f = wd8Var;
    }

    public final void J() {
        o18 o18Var = new o18(this, this.f);
        this.b = o18Var;
        o18Var.onCreate();
    }
}
