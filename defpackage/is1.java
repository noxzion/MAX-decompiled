package defpackage;

import android.content.Context;
import androidx.camera.core.CameraUnavailableException;
import androidx.camera.core.InitializationException;
import java.util.LinkedHashSet;

/* loaded from: classes.dex */
public final /* synthetic */ class is1 {
    public static mn a(Context context, Object obj, LinkedHashSet linkedHashSet) throws InitializationException {
        try {
            return new mn(context, obj, linkedHashSet);
        } catch (CameraUnavailableException e) {
            throw new InitializationException(e);
        }
    }
}
