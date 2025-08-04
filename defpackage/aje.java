package defpackage;

import android.content.Context;
import android.view.View;
import androidx.appcompat.widget.AppCompatTextView;

/* loaded from: classes2.dex */
public final class aje extends b7c implements ade {
    public final AppCompatTextView J0;

    public aje(View view) {
        wce wceVarE;
        super(view);
        this.J0 = (AppCompatTextView) view;
        if (view.isInEditMode()) {
            wceVarE = db4.e0;
        } else {
            Context context = view.getContext();
            r7e r7eVar = wce.a0;
            wceVarE = fja.E(context);
        }
        z(wceVarE);
    }

    @Override // defpackage.ade
    public final void z(wce wceVar) {
        this.J0.setTextColor(wceVar.F);
    }
}
