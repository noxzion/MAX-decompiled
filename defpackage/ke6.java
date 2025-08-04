package defpackage;

import android.view.View;

/* loaded from: classes2.dex */
public interface ke6 {
    int a();

    default void d(View view) {
        Object kccVar;
        try {
            kccVar = Boolean.valueOf(lp.K(view, this));
        } catch (Throwable th) {
            kccVar = new kcc(th);
        }
        Object obj = Boolean.FALSE;
        if (kccVar instanceof kcc) {
            kccVar = obj;
        }
    }
}
