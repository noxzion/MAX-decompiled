package defpackage;

import android.content.Context;
import android.opengl.GLSurfaceView;

/* loaded from: classes2.dex */
public final class bad extends GLSurfaceView {
    public final aad a;

    public bad(Context context) {
        super(context, null);
        setEGLContextClientVersion(2);
        aad aadVar = new aad();
        aadVar.Y = System.currentTimeMillis();
        this.a = aadVar;
        setRenderer(aadVar);
    }

    public final aad getRenderer() {
        return this.a;
    }
}
