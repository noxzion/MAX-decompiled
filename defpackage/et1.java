package defpackage;

import android.hardware.camera2.CameraCharacteristics;
import android.hardware.camera2.params.StreamConfigurationMap;
import java.util.HashMap;

/* loaded from: classes.dex */
public final class et1 {
    public final za6 b;
    public final String c;
    public final HashMap a = new HashMap();
    public j8e d = null;

    public et1(CameraCharacteristics cameraCharacteristics, String str) {
        this.b = new za6(cameraCharacteristics);
        this.c = str;
    }

    public final Object a(CameraCharacteristics.Key key) {
        if (key.equals(CameraCharacteristics.SENSOR_ORIENTATION)) {
            return ((CameraCharacteristics) this.b.a).get(key);
        }
        synchronized (this) {
            try {
                Object obj = this.a.get(key);
                if (obj != null) {
                    return obj;
                }
                Object obj2 = ((CameraCharacteristics) this.b.a).get(key);
                if (obj2 != null) {
                    this.a.put(key, obj2);
                }
                return obj2;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final j8e b() {
        if (this.d == null) {
            try {
                StreamConfigurationMap streamConfigurationMap = (StreamConfigurationMap) a(CameraCharacteristics.SCALER_STREAM_CONFIGURATION_MAP);
                if (streamConfigurationMap == null) {
                    throw new IllegalArgumentException("StreamConfigurationMap is null!");
                }
                qe4 qe4Var = new qe4(this.c);
                j8e j8eVar = new j8e();
                j8eVar.c = new HashMap();
                j8eVar.o = new HashMap();
                new HashMap();
                j8eVar.a = new fzd(0, streamConfigurationMap);
                j8eVar.b = qe4Var;
                this.d = j8eVar;
            } catch (AssertionError | NullPointerException e) {
                throw new IllegalArgumentException(e.getMessage());
            }
        }
        return this.d;
    }
}
