package defpackage;

import android.text.method.PasswordTransformationMethod;
import android.view.View;
import android.widget.EditText;

/* loaded from: classes.dex */
public final class ska extends hy4 {
    public final int e;
    public EditText f;
    public final eu5 g;

    public ska(gy4 gy4Var, int i) {
        super(gy4Var);
        this.e = bob.design_password_eye;
        this.g = new eu5(23, this);
        if (i != 0) {
            this.e = i;
        }
    }

    @Override // defpackage.hy4
    public final void b() {
        q();
    }

    @Override // defpackage.hy4
    public final int c() {
        return wsb.password_toggle_content_description;
    }

    @Override // defpackage.hy4
    public final int d() {
        return this.e;
    }

    @Override // defpackage.hy4
    public final View.OnClickListener f() {
        return this.g;
    }

    @Override // defpackage.hy4
    public final boolean k() {
        return true;
    }

    @Override // defpackage.hy4
    public final boolean l() {
        EditText editText = this.f;
        return !(editText != null && (editText.getTransformationMethod() instanceof PasswordTransformationMethod));
    }

    @Override // defpackage.hy4
    public final void m(EditText editText) {
        this.f = editText;
        q();
    }

    @Override // defpackage.hy4
    public final void r() {
        EditText editText = this.f;
        if (editText != null) {
            if (editText.getInputType() == 16 || editText.getInputType() == 128 || editText.getInputType() == 144 || editText.getInputType() == 224) {
                this.f.setTransformationMethod(PasswordTransformationMethod.getInstance());
            }
        }
    }

    @Override // defpackage.hy4
    public final void s() {
        EditText editText = this.f;
        if (editText != null) {
            editText.setTransformationMethod(PasswordTransformationMethod.getInstance());
        }
    }
}
