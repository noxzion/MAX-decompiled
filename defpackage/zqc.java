package defpackage;

import android.view.View;
import android.widget.FrameLayout;
import android.widget.ProgressBar;

/* loaded from: classes.dex */
public final class zqc extends FrameLayout implements mhe {
    @Override // defpackage.mhe
    public final void onThemeChanged(pda pdaVar) {
        View childAt = getChildAt(0);
        ProgressBar progressBar = childAt instanceof ProgressBar ? (ProgressBar) childAt : null;
        if (progressBar != null) {
            js.E(progressBar, pdaVar.getIcon().h);
        }
    }
}
