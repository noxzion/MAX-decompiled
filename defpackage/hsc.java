package defpackage;

/* loaded from: classes.dex */
public final class hsc implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ tsc b;

    public /* synthetic */ hsc(tsc tscVar, int i) {
        this.a = i;
        this.b = tscVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                dx3 dx3Var = this.b.mSuggestionsAdapter;
                if (dx3Var instanceof w2e) {
                    dx3Var.b(null);
                    break;
                }
                break;
            default:
                this.b.updateFocusedState();
                break;
        }
    }
}
