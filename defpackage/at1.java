package defpackage;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArraySet;
import org.webrtc.CameraEnumerationAndroid;
import org.webrtc.CameraVideoCapturer;

/* loaded from: classes2.dex */
public final class at1 {
    public final ArrayList a;
    public final ArrayList b;
    public final ea6 c;
    public final ibe d;
    public final xwb e;
    public final CopyOnWriteArraySet f;
    public final Object g;
    public volatile String h;
    public volatile boolean i;
    public volatile boolean j;
    public volatile boolean k;
    public int l;
    public int m;
    public int n;

    public at1(cs9 cs9Var, CameraVideoCapturer cameraVideoCapturer, ibe ibeVar, ArrayList arrayList, ArrayList arrayList2, boolean z, xwb xwbVar) {
        ArrayList arrayList3 = new ArrayList();
        this.a = arrayList3;
        ArrayList arrayList4 = new ArrayList();
        this.b = arrayList4;
        this.f = new CopyOnWriteArraySet();
        this.g = new Object();
        this.h = null;
        this.e = xwbVar;
        xwb xwbVar2 = ((n54) cs9Var).a;
        this.c = new ea6(22, new vka(cameraVideoCapturer, new xu1(xwbVar2), xwbVar2));
        this.d = ibeVar;
        arrayList3.addAll(arrayList);
        arrayList4.addAll(arrayList2);
        this.i = z;
    }

    public final void a() {
        boolean z;
        ArrayList<CameraEnumerationAndroid.CaptureFormat> arrayList;
        synchronized (this.g) {
            try {
                z = this.i;
                arrayList = z ? this.a : this.b;
            } catch (Throwable th) {
                throw th;
            }
        }
        this.e.log("CameraCapturerAdapter", "select capture format for ".concat(z ? "front camera" : "back camera"));
        boolean z2 = d59.a;
        if (arrayList.isEmpty()) {
            throw new IllegalArgumentException();
        }
        gu6 gu6Var = new gu6(17);
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        for (CameraEnumerationAndroid.CaptureFormat captureFormat : arrayList) {
            int i = captureFormat.width;
            if (i >= 500) {
                int i2 = captureFormat.height;
                if (i * i2 <= 921600) {
                    float f = i / i2;
                    if (Math.abs(f - 1.7777778f) < 0.1f) {
                        arrayList2.add(captureFormat);
                    } else if (f > 1.1d && !z) {
                        arrayList3.add(captureFormat);
                    }
                }
            }
        }
        Collections.sort(arrayList2, gu6Var);
        Collections.sort(arrayList3, gu6Var);
        CameraEnumerationAndroid.CaptureFormat captureFormat2 = arrayList2.size() > 0 ? (CameraEnumerationAndroid.CaptureFormat) arrayList2.get(0) : arrayList3.size() > 0 ? (CameraEnumerationAndroid.CaptureFormat) arrayList3.get(0) : (CameraEnumerationAndroid.CaptureFormat) arrayList.get(arrayList.size() - 1);
        int iRound = Math.round(captureFormat2.framerate.max / 1000.0f);
        int i3 = (iRound <= 0 || iRound > 60) ? 30 : iRound;
        xwb xwbVar = this.e;
        StringBuilder sb = new StringBuilder("capture format selected, size: ");
        sb.append(captureFormat2.width);
        sb.append("x");
        th2.l(sb, captureFormat2.height, ", frame rate: ", iRound, ", actual frame rate: ");
        sb.append(i3);
        xwbVar.log("CameraCapturerAdapter", sb.toString());
        int i4 = captureFormat2.width;
        int i5 = captureFormat2.height;
        int iRound2 = i3 < 1000 ? i3 : Math.round(i3 / 1000.0f);
        if (iRound2 != i3) {
            String strG = me4.g("Unexpected frame rate requested: ", i3, iRound2, ", truncated to ");
            this.e.reportException("CameraCapturerAdapter", strG, new IllegalArgumentException(strG));
        }
        xwb xwbVar2 = this.e;
        StringBuilder sbI = rf0.i("changeFormat, ", i4, "x", i5, "@");
        sbI.append(iRound2);
        xwbVar2.log("CameraCapturerAdapter", sbI.toString());
        if (this.n != i4 || this.m != i5 || this.l != iRound2) {
            this.l = iRound2;
            this.m = i5;
            this.n = i4;
            Iterator it = this.f.iterator();
            while (it.hasNext()) {
                jl7 jl7Var = (jl7) it.next();
                if (this != jl7Var.r) {
                    jl7Var.n.reportException("OKRTCLmsAdapter", "camera.format.change", new RuntimeException("Wrong camera capturer"));
                }
                z7f z7fVar = jl7Var.y;
                ((xwb) z7fVar.c).log("VideoRecord", me4.g("Camera capture dimensions were changed to ", i4, i5, "x"));
                z7fVar.z0.width = i4;
                z7fVar.z0.height = i5;
                z7fVar.u();
            }
            if (this.k) {
                this.e.log("CameraCapturerAdapter", "Camera is already started, just change capture format");
                ((CameraVideoCapturer) this.c.b).changeCaptureFormat(i4, i5, iRound2);
            }
        }
        this.e.log("CameraCapturerAdapter", "start");
        if (this.k) {
            this.e.log("CameraCapturerAdapter", "Camera is already started");
            return;
        }
        if (this.n == 0 || this.m == 0 || this.l == 0) {
            this.e.log("CameraCapturerAdapter", "start camera capture invalid arguments: " + this.n + "x" + this.m + "@" + this.l);
        }
        try {
            ((CameraVideoCapturer) this.c.b).startCapture(this.n, this.m, this.l);
            this.k = true;
        } catch (RuntimeException e) {
            this.e.reportException("CameraCapturerAdapter", "Camera start was interrupted", e);
            Thread.currentThread().interrupt();
        }
    }

    public final void b() {
        this.e.log("CameraCapturerAdapter", "stop");
        if (!this.k) {
            this.e.log("CameraCapturerAdapter", "Camera is already stopped");
            return;
        }
        try {
            ((CameraVideoCapturer) this.c.b).stopCapture();
            this.k = false;
        } catch (InterruptedException e) {
            this.e.reportException("CameraCapturerAdapter", "Camera stop was interrupted", e);
            Thread.currentThread().interrupt();
        }
    }
}
