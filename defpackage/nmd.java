package defpackage;

import android.content.Context;
import android.graphics.SurfaceTexture;
import android.hardware.Sensor;
import android.hardware.SensorManager;
import android.opengl.GLSurfaceView;
import android.os.Handler;
import android.os.Looper;
import android.view.Surface;
import android.view.View;
import android.view.WindowManager;
import java.util.concurrent.CopyOnWriteArrayList;

/* loaded from: classes.dex */
public final class nmd extends GLSurfaceView {
    public boolean A0;
    public boolean B0;
    public boolean C0;
    public final CopyOnWriteArrayList a;
    public final SensorManager b;
    public final Sensor c;
    public final oga o;
    public final Handler w0;
    public final olc x0;
    public SurfaceTexture y0;
    public Surface z0;

    public nmd(Context context) {
        super(context, null);
        this.a = new CopyOnWriteArrayList();
        this.w0 = new Handler(Looper.getMainLooper());
        Object systemService = context.getSystemService("sensor");
        systemService.getClass();
        SensorManager sensorManager = (SensorManager) systemService;
        this.b = sensorManager;
        Sensor defaultSensor = mze.a >= 18 ? sensorManager.getDefaultSensor(15) : null;
        this.c = defaultSensor == null ? sensorManager.getDefaultSensor(11) : defaultSensor;
        olc olcVar = new olc();
        this.x0 = olcVar;
        mmd mmdVar = new mmd(this, olcVar);
        View.OnTouchListener jneVar = new jne(context, mmdVar);
        WindowManager windowManager = (WindowManager) context.getSystemService("window");
        windowManager.getClass();
        this.o = new oga(windowManager.getDefaultDisplay(), jneVar, mmdVar);
        this.A0 = true;
        setEGLContextClientVersion(2);
        setRenderer(mmdVar);
        setOnTouchListener(jneVar);
    }

    public final void a() {
        boolean z = this.A0 && this.B0;
        Sensor sensor = this.c;
        if (sensor == null || z == this.C0) {
            return;
        }
        oga ogaVar = this.o;
        SensorManager sensorManager = this.b;
        if (z) {
            sensorManager.registerListener(ogaVar, sensor, 0);
        } else {
            sensorManager.unregisterListener(ogaVar);
        }
        this.C0 = z;
    }

    public nu1 getCameraMotionListener() {
        return this.x0;
    }

    public e4f getVideoFrameMetadataListener() {
        return this.x0;
    }

    public Surface getVideoSurface() {
        return this.z0;
    }

    @Override // android.opengl.GLSurfaceView, android.view.SurfaceView, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.w0.post(new pzb(18, this));
    }

    @Override // android.opengl.GLSurfaceView
    public final void onPause() {
        this.B0 = false;
        a();
        super.onPause();
    }

    @Override // android.opengl.GLSurfaceView
    public final void onResume() {
        super.onResume();
        this.B0 = true;
        a();
    }

    public void setDefaultStereoMode(int i) {
        this.x0.z0 = i;
    }

    public void setUseSensorRotation(boolean z) {
        this.A0 = z;
        a();
    }
}
