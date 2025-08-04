package defpackage;

import android.view.View;

/* loaded from: classes.dex */
public final /* synthetic */ class bw6 implements View.OnClickListener {
    public final /* synthetic */ int a;
    public final /* synthetic */ cw6 b;

    public /* synthetic */ bw6(cw6 cw6Var, int i) {
        this.a = i;
        this.b = cw6Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.a) {
            case 0:
                this.b.F0.g(es3.a);
                break;
            default:
                this.b.F0.g(fs3.a);
                break;
        }
    }
}
