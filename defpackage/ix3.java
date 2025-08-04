package defpackage;

import com.google.android.material.internal.CheckableImageButton;

/* loaded from: classes.dex */
public final class ix3 extends hy4 {
    public final /* synthetic */ int e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ix3(gy4 gy4Var, int i) {
        super(gy4Var);
        this.e = i;
    }

    @Override // defpackage.hy4
    public void r() {
        switch (this.e) {
            case 0:
                gy4 gy4Var = this.b;
                gy4Var.G0 = null;
                CheckableImageButton checkableImageButton = gy4Var.y0;
                checkableImageButton.setOnLongClickListener(null);
                n06.C(checkableImageButton, null);
                break;
        }
    }
}
