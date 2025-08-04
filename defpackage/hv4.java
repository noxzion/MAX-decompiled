package defpackage;

import android.text.InputFilter;
import android.text.method.TransformationMethod;
import android.widget.TextView;

/* loaded from: classes.dex */
public final class hv4 extends e07 {
    public final gv4 g;

    public hv4(TextView textView) {
        this.g = new gv4(textView);
    }

    @Override // defpackage.e07
    public final void L(boolean z) {
        if (!(pt4.p != null)) {
            return;
        }
        this.g.L(z);
    }

    @Override // defpackage.e07
    public final void M(boolean z) {
        boolean z2 = !(pt4.p != null);
        gv4 gv4Var = this.g;
        if (z2) {
            gv4Var.i = z;
        } else {
            gv4Var.M(z);
        }
    }

    @Override // defpackage.e07
    public final TransformationMethod N(TransformationMethod transformationMethod) {
        return (pt4.p != null) ^ true ? transformationMethod : this.g.N(transformationMethod);
    }

    @Override // defpackage.e07
    public final InputFilter[] t(InputFilter[] inputFilterArr) {
        return (pt4.p != null) ^ true ? inputFilterArr : this.g.t(inputFilterArr);
    }

    @Override // defpackage.e07
    public final boolean z() {
        return this.g.i;
    }
}
