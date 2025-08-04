package defpackage;

import android.view.View;

/* loaded from: classes2.dex */
public final /* synthetic */ class ba2 implements View.OnLongClickListener {
    public final /* synthetic */ int a;
    public final /* synthetic */ i26 b;
    public final /* synthetic */ ph8 c;
    public final /* synthetic */ ca2 o;

    public /* synthetic */ ba2(i26 i26Var, ph8 ph8Var, ca2 ca2Var, int i) {
        this.a = i;
        this.b = i26Var;
        this.c = ph8Var;
        this.o = ca2Var;
    }

    @Override // android.view.View.OnLongClickListener
    public final boolean onLongClick(View view) {
        switch (this.a) {
            case 0:
                this.b.invoke(this.c, this.o.a);
                break;
            default:
                this.b.invoke(this.c, this.o.a);
                break;
        }
        return true;
    }
}
