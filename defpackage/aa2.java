package defpackage;

import android.view.View;

/* loaded from: classes2.dex */
public final /* synthetic */ class aa2 implements View.OnClickListener {
    public final /* synthetic */ int a;
    public final /* synthetic */ u16 b;
    public final /* synthetic */ ph8 c;

    public /* synthetic */ aa2(u16 u16Var, ph8 ph8Var, int i) {
        this.a = i;
        this.b = u16Var;
        this.c = ph8Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.a) {
            case 0:
                this.b.invoke(this.c);
                break;
            case 1:
                this.b.invoke(this.c);
                break;
            default:
                this.b.invoke(this.c);
                break;
        }
    }
}
