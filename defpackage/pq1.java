package defpackage;

import android.content.Context;
import org.webrtc.Camera1Enumerator;
import org.webrtc.Camera2Enumerator;
import org.webrtc.CameraEnumerator;

/* loaded from: classes2.dex */
public final class pq1 extends ibe {
    public final CameraEnumerator X;
    public final /* synthetic */ int o = 1;

    public pq1(xwb xwbVar, boolean z) {
        super(xwbVar);
        this.X = new Camera1Enumerator(z);
    }

    @Override // defpackage.ibe
    public final CameraEnumerator H() {
        switch (this.o) {
            case 0:
                return (Camera1Enumerator) this.X;
            default:
                return (Camera2Enumerator) this.X;
        }
    }

    public pq1(Context context, xwb xwbVar) {
        super(xwbVar);
        this.X = new Camera2Enumerator(context);
    }
}
