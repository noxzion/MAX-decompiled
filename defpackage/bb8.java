package defpackage;

import android.view.View;

/* loaded from: classes.dex */
public final class bb8 implements View.OnClickListener {
    public final /* synthetic */ int a;
    public final /* synthetic */ jb8 b;

    public /* synthetic */ bb8(jb8 jb8Var, int i) {
        this.a = i;
        this.b = jb8Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.a) {
            case 0:
                this.b.dismiss();
                break;
            default:
                jb8 jb8Var = this.b;
                if (jb8Var.x0.g()) {
                    jb8Var.Y.getClass();
                    yb8.g(2);
                }
                jb8Var.dismiss();
                break;
        }
    }
}
