package android.support.v4.app;

import androidx.core.app.RemoteActionCompat;
import defpackage.g1f;
import java.lang.reflect.InvocationTargetException;

/* loaded from: classes.dex */
public final class RemoteActionCompatParcelizer extends androidx.core.app.RemoteActionCompatParcelizer {
    public static RemoteActionCompat read(g1f g1fVar) {
        return androidx.core.app.RemoteActionCompatParcelizer.read(g1fVar);
    }

    public static void write(RemoteActionCompat remoteActionCompat, g1f g1fVar) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        androidx.core.app.RemoteActionCompatParcelizer.write(remoteActionCompat, g1fVar);
    }
}
