package defpackage;

import java.util.ArrayList;
import org.json.JSONArray;
import org.webrtc.CameraVideoCapturer;

/* loaded from: classes2.dex */
public final class zja implements CameraVideoCapturer.CameraEventsHandler {
    public final xwb a;

    public /* synthetic */ zja(xwb xwbVar) {
        this.a = xwbVar;
    }

    public ArrayList a(JSONArray jSONArray) {
        ArrayList arrayList = new ArrayList();
        int length = jSONArray.length();
        for (int i = 0; i < length; i++) {
            String string = jSONArray.getString(i);
            try {
                arrayList.add(ge1.a(string));
            } catch (Throwable th) {
                this.a.logException("ParticipantParser", rf0.h("Can't parse id ", string), th);
            }
        }
        return arrayList;
    }

    @Override // org.webrtc.CameraVideoCapturer.CameraEventsHandler
    public void onCameraClosed() {
    }

    @Override // org.webrtc.CameraVideoCapturer.CameraEventsHandler
    public void onCameraDisconnected() {
    }

    @Override // org.webrtc.CameraVideoCapturer.CameraEventsHandler
    public void onCameraError(String str) {
        this.a.reportException("OKRTCSvcFactory", rf0.h("onCameraError(): ", str), new RuntimeException(rf0.h("Camera error: ", str)));
    }

    @Override // org.webrtc.CameraVideoCapturer.CameraEventsHandler
    public void onCameraFreezed(String str) {
        this.a.log("OKRTCSvcFactory", "onCameraFreezed(): " + str);
    }

    @Override // org.webrtc.CameraVideoCapturer.CameraEventsHandler
    public void onCameraOpening(String str) {
    }

    @Override // org.webrtc.CameraVideoCapturer.CameraEventsHandler
    public void onFirstFrameAvailable() {
    }
}
