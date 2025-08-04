package defpackage;

import android.graphics.Rect;
import android.hardware.camera2.CameraCharacteristics;
import android.hardware.camera2.CaptureRequest;
import android.hardware.camera2.TotalCaptureResult;
import android.os.Build;
import android.util.Range;
import androidx.camera.core.CameraControl$OperationCanceledException;

/* loaded from: classes.dex */
public final class ae implements uvf {
    public final boolean Y;
    public final et1 a;
    public final Range b;
    public sn1 o;
    public float c = 1.0f;
    public float X = 1.0f;

    public ae(et1 et1Var) {
        boolean z = false;
        this.Y = false;
        this.a = et1Var;
        this.b = (Range) et1Var.a(CameraCharacteristics.CONTROL_ZOOM_RATIO_RANGE);
        if (Build.VERSION.SDK_INT >= 34) {
            int[] iArr = (int[]) ((CameraCharacteristics) et1Var.b.a).get(CameraCharacteristics.CONTROL_AVAILABLE_SETTINGS_OVERRIDES);
            if (iArr != null) {
                int length = iArr.length;
                int i = 0;
                while (true) {
                    if (i >= length) {
                        break;
                    }
                    if (iArr[i] == 1) {
                        z = true;
                        break;
                    }
                    i++;
                }
            }
        }
        this.Y = z;
    }

    @Override // defpackage.uvf
    public final void a(TotalCaptureResult totalCaptureResult) {
        if (this.o != null) {
            CaptureRequest request = totalCaptureResult.getRequest();
            Float f = request == null ? null : (Float) request.get(CaptureRequest.CONTROL_ZOOM_RATIO);
            if (f == null) {
                return;
            }
            if (this.X == f.floatValue()) {
                this.o.b(null);
                this.o = null;
            }
        }
    }

    @Override // defpackage.uvf
    public final float b() {
        return ((Float) this.b.getUpper()).floatValue();
    }

    @Override // defpackage.uvf
    public final float c() {
        return ((Float) this.b.getLower()).floatValue();
    }

    @Override // defpackage.uvf
    public final void e(mv4 mv4Var) {
        mv4Var.P(CaptureRequest.CONTROL_ZOOM_RATIO, Float.valueOf(this.c));
        if (!this.Y || Build.VERSION.SDK_INT < 34) {
            return;
        }
        mv4Var.P(CaptureRequest.CONTROL_SETTINGS_OVERRIDE, 1);
    }

    @Override // defpackage.uvf
    public final Rect f() {
        Rect rect = (Rect) this.a.a(CameraCharacteristics.SENSOR_INFO_ACTIVE_ARRAY_SIZE);
        rect.getClass();
        return rect;
    }

    @Override // defpackage.uvf
    public final void h(float f, sn1 sn1Var) {
        this.c = f;
        sn1 sn1Var2 = this.o;
        if (sn1Var2 != null) {
            sn1Var2.d(new CameraControl$OperationCanceledException("There is a new zoomRatio being set"));
        }
        this.X = this.c;
        this.o = sn1Var;
    }

    @Override // defpackage.uvf
    public final void l() {
        this.c = 1.0f;
        sn1 sn1Var = this.o;
        if (sn1Var != null) {
            sn1Var.d(new CameraControl$OperationCanceledException("Camera is not active."));
            this.o = null;
        }
    }
}
