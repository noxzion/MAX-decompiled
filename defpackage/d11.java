package defpackage;

import ru.ok.android.externcalls.sdk.Conversation;
import ru.ok.android.externcalls.sdk.video.CameraManager;

/* loaded from: classes.dex */
public final class d11 {
    public final t97 a;

    public d11(t97 t97Var) {
        this.a = t97Var;
    }

    public final CameraManager a() {
        Conversation conversationA = ((bt3) this.a.getValue()).a();
        if (conversationA != null) {
            return conversationA.getCameraManager();
        }
        return null;
    }

    public final boolean b() {
        CameraManager cameraManagerA = a();
        return cameraManagerA != null && cameraManagerA.isCapturingFromFrontCamera();
    }
}
