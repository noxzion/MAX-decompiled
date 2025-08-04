package defpackage;

import android.view.View;

/* loaded from: classes.dex */
public final /* synthetic */ class z75 implements View.OnClickListener {
    public final /* synthetic */ int a;
    public final /* synthetic */ a85 b;
    public final /* synthetic */ y75 c;

    public /* synthetic */ z75(a85 a85Var, y75 y75Var, int i) {
        this.a = i;
        this.b = a85Var;
        this.c = y75Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.a) {
            case 0:
                u16 u16Var = this.b.J0;
                if (u16Var != null) {
                    u16Var.invoke(Long.valueOf(this.c.a));
                    break;
                }
                break;
            case 1:
                u16 u16Var2 = this.b.K0;
                if (u16Var2 != null) {
                    u16Var2.invoke(Long.valueOf(this.c.a));
                    break;
                }
                break;
            case 2:
                u16 u16Var3 = this.b.J0;
                if (u16Var3 != null) {
                    u16Var3.invoke(Long.valueOf(this.c.a));
                    break;
                }
                break;
            default:
                u16 u16Var4 = this.b.K0;
                if (u16Var4 != null) {
                    u16Var4.invoke(Long.valueOf(this.c.a));
                    break;
                }
                break;
        }
    }
}
