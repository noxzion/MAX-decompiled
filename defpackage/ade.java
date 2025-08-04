package defpackage;

import android.content.Context;
import android.view.View;

/* loaded from: classes2.dex */
public interface ade {
    default void E(View view) {
        wce wceVarE;
        if (view.isInEditMode()) {
            wceVarE = db4.e0;
        } else {
            Context context = view.getContext();
            r7e r7eVar = wce.a0;
            wceVarE = fja.E(context);
        }
        z(wceVarE);
        view.addOnAttachStateChangeListener(new q40(11, this));
    }

    void z(wce wceVar);
}
