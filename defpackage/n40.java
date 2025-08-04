package defpackage;

import android.view.View;

/* loaded from: classes2.dex */
public final /* synthetic */ class n40 implements View.OnClickListener {
    public final /* synthetic */ int a;
    public final /* synthetic */ r40 b;
    public final /* synthetic */ m40 c;

    public /* synthetic */ n40(r40 r40Var, m40 m40Var, int i) {
        this.a = i;
        this.b = r40Var;
        this.c = m40Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.a) {
            case 0:
                m40 m40Var = this.c;
                this.b.a.invoke(new qv8(m40Var.b, m40Var));
                break;
            default:
                m40 m40Var2 = this.c;
                this.b.a.invoke(new qv8(m40Var2.b, m40Var2));
                break;
        }
    }
}
