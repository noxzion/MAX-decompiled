package defpackage;

import android.os.Parcelable;

/* loaded from: classes2.dex */
public interface ne7 extends Parcelable {
    default String m() {
        le7 le7Var = this instanceof le7 ? (le7) this : null;
        if (le7Var != null) {
            return le7Var.m();
        }
        return null;
    }
}
