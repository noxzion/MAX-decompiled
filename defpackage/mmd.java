package defpackage;

import android.graphics.SurfaceTexture;
import android.opengl.GLES20;
import android.opengl.GLSurfaceView;
import android.opengl.Matrix;
import java.nio.Buffer;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.FloatBuffer;
import javax.microedition.khronos.egl.EGLConfig;
import javax.microedition.khronos.opengles.GL10;

/* loaded from: classes.dex */
public final class mmd implements GLSurfaceView.Renderer, nga {
    public final float[] X;
    public final float[] Y;
    public float Z;
    public final olc a;
    public final float[] o;
    public float w0;
    public final /* synthetic */ nmd z0;
    public final float[] b = new float[16];
    public final float[] c = new float[16];
    public final float[] x0 = new float[16];
    public final float[] y0 = new float[16];

    public mmd(nmd nmdVar, olc olcVar) {
        this.z0 = nmdVar;
        float[] fArr = new float[16];
        this.o = fArr;
        float[] fArr2 = new float[16];
        this.X = fArr2;
        float[] fArr3 = new float[16];
        this.Y = fArr3;
        this.a = olcVar;
        Matrix.setIdentityM(fArr, 0);
        Matrix.setIdentityM(fArr2, 0);
        Matrix.setIdentityM(fArr3, 0);
        this.w0 = 3.1415927f;
    }

    @Override // defpackage.nga
    public final synchronized void a(float[] fArr, float f) {
        float[] fArr2 = this.o;
        System.arraycopy(fArr, 0, fArr2, 0, fArr2.length);
        float f2 = -f;
        this.w0 = f2;
        Matrix.setRotateM(this.X, 0, -this.Z, (float) Math.cos(f2), (float) Math.sin(this.w0), 0.0f);
    }

    @Override // android.opengl.GLSurfaceView.Renderer
    public final void onDrawFrame(GL10 gl10) {
        Object objD;
        Object objD2;
        Object objD3;
        synchronized (this) {
            Matrix.multiplyMM(this.y0, 0, this.o, 0, this.Y, 0);
            Matrix.multiplyMM(this.x0, 0, this.X, 0, this.y0, 0);
        }
        Matrix.multiplyMM(this.c, 0, this.b, 0, this.x0, 0);
        olc olcVar = this.a;
        float[] fArr = this.c;
        olcVar.getClass();
        GLES20.glClear(16384);
        ete.k();
        if (olcVar.a.compareAndSet(true, false)) {
            SurfaceTexture surfaceTexture = olcVar.y0;
            surfaceTexture.getClass();
            surfaceTexture.updateTexImage();
            ete.k();
            if (olcVar.b.compareAndSet(true, false)) {
                Matrix.setIdentityM(olcVar.Z, 0);
            }
            long timestamp = olcVar.y0.getTimestamp();
            mje mjeVar = olcVar.X;
            synchronized (mjeVar) {
                objD = mjeVar.d(timestamp, false);
            }
            Long l = (Long) objD;
            if (l != null) {
                e06 e06Var = olcVar.o;
                float[] fArr2 = olcVar.Z;
                long jLongValue = l.longValue();
                mje mjeVar2 = (mje) e06Var.o;
                synchronized (mjeVar2) {
                    objD3 = mjeVar2.d(jLongValue, true);
                }
                float[] fArr3 = (float[]) objD3;
                if (fArr3 != null) {
                    float f = fArr3[0];
                    float f2 = -fArr3[1];
                    float f3 = -fArr3[2];
                    float length = Matrix.length(f, f2, f3);
                    float[] fArr4 = (float[]) e06Var.c;
                    if (length != 0.0f) {
                        Matrix.setRotateM(fArr4, 0, (float) Math.toDegrees(length), f / length, f2 / length, f3 / length);
                    } else {
                        Matrix.setIdentityM(fArr4, 0);
                    }
                    if (!e06Var.a) {
                        e06.b((float[]) e06Var.b, (float[]) e06Var.c);
                        e06Var.a = true;
                    }
                    Matrix.multiplyMM(fArr2, 0, (float[]) e06Var.b, 0, (float[]) e06Var.c, 0);
                }
            }
            mje mjeVar3 = olcVar.Y;
            synchronized (mjeVar3) {
                objD2 = mjeVar3.d(timestamp, true);
            }
            fhb fhbVar = (fhb) objD2;
            if (fhbVar != null) {
                ghb ghbVar = olcVar.c;
                ghbVar.getClass();
                if (ghb.b(fhbVar)) {
                    ghbVar.a = fhbVar.c;
                    wx wxVar = fhbVar.a.a[0];
                    wx wxVar2 = new wx();
                    float[] fArr5 = (float[]) wxVar.c;
                    wxVar2.a = fArr5.length / 3;
                    wxVar2.c = (FloatBuffer) ByteBuffer.allocateDirect(fArr5.length * 4).order(ByteOrder.nativeOrder()).asFloatBuffer().put(fArr5).flip();
                    float[] fArr6 = (float[]) wxVar.o;
                    wxVar2.o = (FloatBuffer) ByteBuffer.allocateDirect(fArr6.length * 4).order(ByteOrder.nativeOrder()).asFloatBuffer().put(fArr6).flip();
                    int i = wxVar.b;
                    if (i == 1) {
                        wxVar2.b = 5;
                    } else if (i != 2) {
                        wxVar2.b = 4;
                    } else {
                        wxVar2.b = 6;
                    }
                    ghbVar.g = wxVar2;
                    if (!fhbVar.d) {
                        wx wxVar3 = fhbVar.b.a[0];
                        float[] fArr7 = (float[]) wxVar3.c;
                        int length2 = fArr7.length;
                        float[] fArr8 = (float[]) wxVar3.o;
                    }
                }
            }
        }
        Matrix.multiplyMM(olcVar.w0, 0, fArr, 0, olcVar.Z, 0);
        ghb ghbVar2 = olcVar.c;
        int i2 = olcVar.x0;
        float[] fArr9 = olcVar.w0;
        wx wxVar4 = (wx) ghbVar2.g;
        if (wxVar4 == null) {
            return;
        }
        int i3 = ghbVar2.a;
        GLES20.glUniformMatrix3fv(ghbVar2.c, 1, false, i3 == 1 ? ghb.j : i3 == 2 ? ghb.k : ghb.i, 0);
        GLES20.glUniformMatrix4fv(ghbVar2.b, 1, false, fArr9, 0);
        GLES20.glActiveTexture(33984);
        GLES20.glBindTexture(36197, i2);
        GLES20.glUniform1i(ghbVar2.f, 0);
        ete.k();
        GLES20.glVertexAttribPointer(ghbVar2.d, 3, 5126, false, 12, (Buffer) wxVar4.c);
        ete.k();
        GLES20.glVertexAttribPointer(ghbVar2.e, 2, 5126, false, 8, (Buffer) wxVar4.o);
        ete.k();
        GLES20.glDrawArrays(wxVar4.b, 0, wxVar4.a);
        ete.k();
    }

    @Override // android.opengl.GLSurfaceView.Renderer
    public final void onSurfaceChanged(GL10 gl10, int i, int i2) {
        GLES20.glViewport(0, 0, i, i2);
        float f = i / i2;
        Matrix.perspectiveM(this.b, 0, f > 1.0f ? (float) (Math.toDegrees(Math.atan(Math.tan(Math.toRadians(45.0d)) / f)) * 2.0d) : 90.0f, f, 0.1f, 100.0f);
    }

    @Override // android.opengl.GLSurfaceView.Renderer
    public final synchronized void onSurfaceCreated(GL10 gl10, EGLConfig eGLConfig) {
        nmd nmdVar = this.z0;
        nmdVar.w0.post(new sbc(nmdVar, 22, this.a.a()));
    }
}
