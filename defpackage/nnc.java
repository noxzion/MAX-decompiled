package defpackage;

import ru.ok.android.externcalls.sdk.Conversation;
import ru.ok.android.externcalls.sdk.video.ScreenCaptureManager;

/* loaded from: classes.dex */
public final class nnc {
    public final t97 a;
    public final grd b = hrd.a(Boolean.FALSE);

    public nnc(t97 t97Var) {
        this.a = t97Var;
    }

    public final void a(boolean z) {
        Object value;
        grd grdVar = this.b;
        do {
            value = grdVar.getValue();
            ((Boolean) value).getClass();
        } while (!grdVar.b(value, Boolean.valueOf(z)));
        Conversation conversationA = ((bt3) this.a.getValue()).a();
        ScreenCaptureManager screenCaptureManager = conversationA != null ? conversationA.getScreenCaptureManager() : null;
        if (screenCaptureManager != null) {
            screenCaptureManager.setAudioCaptureEnabled(z);
        }
    }

    public final void b(boolean z) {
        Conversation conversationA = ((bt3) this.a.getValue()).a();
        ScreenCaptureManager screenCaptureManager = conversationA != null ? conversationA.getScreenCaptureManager() : null;
        if (screenCaptureManager != null) {
            screenCaptureManager.setScreenCaptureEnabled(z, false);
        }
        if (z) {
            a(((Boolean) this.b.getValue()).booleanValue());
        } else {
            a(false);
        }
    }

    public final boolean c() {
        t97 t97Var = this.a;
        Conversation conversationA = ((bt3) t97Var.getValue()).a();
        if (conversationA != null && conversationA.isPrepared()) {
            Conversation conversationA2 = ((bt3) t97Var.getValue()).a();
            ScreenCaptureManager screenCaptureManager = conversationA2 != null ? conversationA2.getScreenCaptureManager() : null;
            if (screenCaptureManager != null && screenCaptureManager.isScreenCaptureEnabled()) {
                return true;
            }
        }
        return false;
    }
}
