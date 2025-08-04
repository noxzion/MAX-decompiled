package defpackage;

import android.util.Base64;
import androidx.media3.effect.DefaultVideoFrameProcessor$Factory$Builder;
import java.lang.reflect.InvocationTargetException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;

/* loaded from: classes.dex */
public final /* synthetic */ class d93 implements p3e {
    public final /* synthetic */ int a;

    @Override // defpackage.p3e
    public final Object get() throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        switch (this.a) {
            case 0:
                try {
                    Object objInvoke = DefaultVideoFrameProcessor$Factory$Builder.class.getMethod("build", null).invoke(DefaultVideoFrameProcessor$Factory$Builder.class.getConstructor(null).newInstance(null), null);
                    objInvoke.getClass();
                    return (k4f) objInvoke;
                } catch (Exception e) {
                    throw new IllegalStateException(e);
                }
            case 1:
                ExecutorService executorServiceNewSingleThreadExecutor = Executors.newSingleThreadExecutor();
                if (executorServiceNewSingleThreadExecutor instanceof rh7) {
                    return (rh7) executorServiceNewSingleThreadExecutor;
                }
                return executorServiceNewSingleThreadExecutor instanceof ScheduledExecutorService ? new j69((ScheduledExecutorService) executorServiceNewSingleThreadExecutor) : new g69(executorServiceNewSingleThreadExecutor);
            case 2:
                byte[] bArr = new byte[12];
                y94.i.nextBytes(bArr);
                return Base64.encodeToString(bArr, 10);
            case 3:
                return new c94(new l34(0), 50000, 50000, 2500, 5000);
            case 4:
                return new d94(new l34(1), 50000, 50000, 2500, 5000, false);
            default:
                throw new IllegalStateException();
        }
    }
}
