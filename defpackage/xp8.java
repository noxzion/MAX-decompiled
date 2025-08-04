package defpackage;

import android.view.View;

/* loaded from: classes2.dex */
public final /* synthetic */ class xp8 implements View.OnFocusChangeListener {
    public final /* synthetic */ int a;
    public final /* synthetic */ u16 b;

    public /* synthetic */ xp8(int i, u16 u16Var) {
        this.a = i;
        this.b = u16Var;
    }

    @Override // android.view.View.OnFocusChangeListener
    public final void onFocusChange(View view, boolean z) {
        switch (this.a) {
            case 0:
                this.b.invoke(Boolean.valueOf(z));
                break;
            default:
                this.b.invoke(Boolean.valueOf(z));
                break;
        }
    }
}
