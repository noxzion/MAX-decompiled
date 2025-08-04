package defpackage;

import android.text.Editable;

/* loaded from: classes2.dex */
public final class jkd extends b7c implements hx6 {
    public final int J0;
    public final cx6 K0;
    public final bc3 L0;
    public final /* synthetic */ kkd M0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jkd(kkd kkdVar, int i, cx6 cx6Var, bc3 bc3Var) {
        super(bc3Var);
        this.M0 = kkdVar;
        this.J0 = i;
        this.K0 = cx6Var;
        this.L0 = bc3Var;
    }

    public final String A() {
        Editable text = this.L0.getText();
        String string = text != null ? text.toString() : null;
        return string == null ? "" : string;
    }

    public final void B(String str) {
        bc3 bc3Var = this.L0;
        bc3Var.setText(str);
        bc3Var.setSelection(bc3Var.length());
    }
}
