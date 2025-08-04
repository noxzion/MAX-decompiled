package defpackage;

import android.os.Bundle;
import android.view.Window;

/* loaded from: classes2.dex */
public final class cmc extends fq0 {
    @Override // defpackage.fq0, defpackage.fn, defpackage.g83, android.app.Dialog
    public final void onCreate(Bundle bundle) {
        int dimensionPixelSize;
        super.onCreate(bundle);
        try {
            dimensionPixelSize = getContext().getResources().getDimensionPixelSize(omb.picker_width);
        } catch (Throwable unused) {
            dimensionPixelSize = -1;
        }
        Window window = getWindow();
        if (window != null) {
            window.setLayout(dimensionPixelSize, -1);
        }
    }
}
