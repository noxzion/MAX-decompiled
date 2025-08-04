package defpackage;

import android.view.View;

/* loaded from: classes.dex */
public final /* synthetic */ class gh3 implements View.OnClickListener {
    public final /* synthetic */ int a;
    public final /* synthetic */ u16 b;

    public /* synthetic */ gh3(int i, u16 u16Var) {
        this.a = i;
        this.b = u16Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.a) {
            case 0:
                this.b.invoke(Boolean.FALSE);
                break;
            case 1:
                this.b.invoke(Boolean.FALSE);
                break;
            case 2:
                this.b.invoke(Boolean.TRUE);
                break;
            default:
                this.b.invoke(Boolean.TRUE);
                break;
        }
    }
}
