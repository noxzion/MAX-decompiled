package defpackage;

import android.view.View;

/* loaded from: classes2.dex */
public interface h9f {
    default View getPreviewView() {
        return null;
    }

    default boolean j() {
        return false;
    }

    boolean m();

    void o(b9f b9fVar, rz rzVar, long j, boolean z, boolean z2);

    boolean r();

    void setVideoClickListener(i26 i26Var);

    void setVideoLongClickListener(i26 i26Var);

    void t();
}
