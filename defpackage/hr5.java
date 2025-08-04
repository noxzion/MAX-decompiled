package defpackage;

import android.view.View;

/* loaded from: classes.dex */
public final /* synthetic */ class hr5 implements View.OnClickListener {
    public final /* synthetic */ int a;
    public final /* synthetic */ u16 b;
    public final /* synthetic */ xye c;

    public /* synthetic */ hr5(u16 u16Var, xye xyeVar, int i) {
        this.a = i;
        this.b = u16Var;
        this.c = xyeVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.a) {
            case 0:
                this.b.invoke(this.c);
                break;
            default:
                this.b.invoke(this.c);
                break;
        }
    }
}
