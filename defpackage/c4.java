package defpackage;

import android.view.accessibility.AccessibilityManager;
import android.widget.AutoCompleteTextView;
import java.util.WeakHashMap;

/* loaded from: classes.dex */
public final class c4 implements AccessibilityManager.TouchExplorationStateChangeListener {
    public final r34 a;

    public c4(r34 r34Var) {
        this.a = r34Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof c4) {
            return this.a.equals(((c4) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    @Override // android.view.accessibility.AccessibilityManager.TouchExplorationStateChangeListener
    public final void onTouchExplorationStateChanged(boolean z) {
        kp4 kp4Var = (kp4) this.a.b;
        AutoCompleteTextView autoCompleteTextView = kp4Var.h;
        if (autoCompleteTextView == null || bm3.t(autoCompleteTextView)) {
            return;
        }
        int i = z ? 2 : 1;
        WeakHashMap weakHashMap = eaf.a;
        kp4Var.d.setImportantForAccessibility(i);
    }
}
