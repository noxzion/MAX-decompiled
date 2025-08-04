package defpackage;

import android.app.Notification;
import android.opengl.GLES20;
import android.os.Build;
import androidx.work.impl.foreground.SystemForegroundService;
import java.nio.IntBuffer;
import jp.co.cyberagent.android.gpuimage.GPUImageNativeLibrary;

/* loaded from: classes.dex */
public final class a46 implements Runnable {
    public final /* synthetic */ Object X;
    public final /* synthetic */ int a = 1;
    public final /* synthetic */ int b;
    public final /* synthetic */ int c;
    public final /* synthetic */ Object o;

    public a46(SystemForegroundService systemForegroundService, int i, Notification notification, int i2) {
        this.X = systemForegroundService;
        this.b = i;
        this.o = notification;
        this.c = i2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        char c;
        switch (this.a) {
            case 0:
                b46 b46Var = (b46) this.X;
                int[] iArrArray = b46Var.Y.array();
                byte[] bArr = (byte[]) this.o;
                int i = this.b;
                int i2 = this.c;
                GPUImageNativeLibrary.YUVtoRBGA(bArr, i, i2, iArrArray);
                IntBuffer intBuffer = b46Var.Y;
                int i3 = b46Var.c;
                int[] iArr = new int[1];
                int i4 = this.b;
                int i5 = this.c;
                if (i3 == -1) {
                    GLES20.glGenTextures(1, iArr, 0);
                    GLES20.glBindTexture(3553, iArr[0]);
                    GLES20.glTexParameterf(3553, 10240, 9729.0f);
                    GLES20.glTexParameterf(3553, 10241, 9729.0f);
                    GLES20.glTexParameterf(3553, 10242, 33071.0f);
                    GLES20.glTexParameterf(3553, 10243, 33071.0f);
                    c = 0;
                    GLES20.glTexImage2D(3553, 0, 6408, i4, i5, 0, 6408, 5121, intBuffer);
                } else {
                    c = 0;
                    GLES20.glBindTexture(3553, i3);
                    GLES20.glTexSubImage2D(3553, 0, 0, 0, i4, i5, 6408, 5121, intBuffer);
                    iArr[0] = i3;
                }
                b46Var.c = iArr[c];
                if (b46Var.x0 != i) {
                    b46Var.x0 = i;
                    b46Var.y0 = i2;
                    b46Var.b();
                    break;
                }
                break;
            default:
                int i6 = Build.VERSION.SDK_INT;
                int i7 = this.c;
                Notification notification = (Notification) this.o;
                int i8 = this.b;
                SystemForegroundService systemForegroundService = (SystemForegroundService) this.X;
                if (i6 < 31) {
                    c8e.a(systemForegroundService, i8, notification, i7);
                    break;
                } else {
                    d8e.a(systemForegroundService, i8, notification, i7);
                    break;
                }
        }
    }

    public a46(b46 b46Var, byte[] bArr, int i, int i2) {
        this.X = b46Var;
        this.o = bArr;
        this.b = i;
        this.c = i2;
    }
}
