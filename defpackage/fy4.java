package defpackage;

import android.widget.EditText;
import com.google.android.material.textfield.TextInputLayout;

/* loaded from: classes.dex */
public final class fy4 {
    public final /* synthetic */ gy4 a;

    public fy4(gy4 gy4Var) {
        this.a = gy4Var;
    }

    public final void a(TextInputLayout textInputLayout) {
        gy4 gy4Var = this.a;
        if (gy4Var.K0 == textInputLayout.getEditText()) {
            return;
        }
        EditText editText = gy4Var.K0;
        ey4 ey4Var = gy4Var.N0;
        if (editText != null) {
            editText.removeTextChangedListener(ey4Var);
            if (gy4Var.K0.getOnFocusChangeListener() == gy4Var.b().e()) {
                gy4Var.K0.setOnFocusChangeListener(null);
            }
        }
        EditText editText2 = textInputLayout.getEditText();
        gy4Var.K0 = editText2;
        if (editText2 != null) {
            editText2.addTextChangedListener(ey4Var);
        }
        gy4Var.b().m(gy4Var.K0);
        gy4Var.j(gy4Var.b());
    }
}
