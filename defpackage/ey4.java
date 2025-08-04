package defpackage;

import android.text.Editable;

/* loaded from: classes.dex */
public final class ey4 extends zge {
    public final /* synthetic */ gy4 a;

    public ey4(gy4 gy4Var) {
        this.a = gy4Var;
    }

    @Override // android.text.TextWatcher
    public final void afterTextChanged(Editable editable) {
        this.a.b().a();
    }

    @Override // defpackage.zge, android.text.TextWatcher
    public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        this.a.b().b();
    }
}
