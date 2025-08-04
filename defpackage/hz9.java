package defpackage;

/* loaded from: classes2.dex */
public final class hz9 implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ mz9 b;

    public /* synthetic */ hz9(mz9 mz9Var, int i) {
        this.a = i;
        this.b = mz9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                mz9 mz9Var = this.b;
                s16 s16Var = mz9Var.G0;
                if (s16Var != null) {
                    s16Var.invoke();
                }
                mz9Var.invalidate();
                break;
            default:
                mz9 mz9Var2 = this.b;
                s16 s16Var2 = mz9Var2.G0;
                if (s16Var2 != null) {
                    s16Var2.invoke();
                }
                mz9Var2.invalidate();
                break;
        }
    }
}
