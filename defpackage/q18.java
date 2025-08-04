package defpackage;

/* loaded from: classes.dex */
public final class q18 extends p18 {
    public final /* synthetic */ wd8 g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q18(wd8 wd8Var) {
        super(wd8Var);
        this.g = wd8Var;
    }

    public final pd8 K() {
        wd8 wd8Var = this.g;
        l18 l18Var = wd8Var.Y;
        if (l18Var == null) {
            throw new IllegalStateException("This should be called inside of onGetRoot, onLoadChildren, onLoadItem, onSearch, or onCustomAction methods");
        }
        if (l18Var != wd8Var.c) {
            return l18Var.d;
        }
        o18 o18Var = (o18) this.b;
        o18Var.getClass();
        return new pd8(o18Var.getCurrentBrowserInfo());
    }
}
