package defpackage;

import android.opengl.GLES20;
import java.util.LinkedList;

/* loaded from: classes.dex */
public class z36 {
    public final LinkedList a = new LinkedList();
    public final String b = "attribute vec4 position;\nattribute vec4 inputTextureCoordinate;\n \nvarying vec2 textureCoordinate;\n \nvoid main()\n{\n    gl_Position = position;\n    textureCoordinate = inputTextureCoordinate.xy;\n}";
    public final String c;
    public int d;
    public int e;
    public int f;
    public int g;
    public boolean h;

    public z36(String str) {
        this.c = str;
    }

    public void a() {
        int[] iArr = new int[1];
        int[] iArr2 = new int[1];
        int iGlCreateShader = GLES20.glCreateShader(35633);
        GLES20.glShaderSource(iGlCreateShader, this.b);
        GLES20.glCompileShader(iGlCreateShader);
        int i = 0;
        GLES20.glGetShaderiv(iGlCreateShader, 35713, iArr2, 0);
        if (iArr2[0] == 0) {
            GLES20.glGetShaderInfoLog(iGlCreateShader);
            iGlCreateShader = 0;
        }
        if (iGlCreateShader != 0) {
            int[] iArr3 = new int[1];
            int iGlCreateShader2 = GLES20.glCreateShader(35632);
            GLES20.glShaderSource(iGlCreateShader2, this.c);
            GLES20.glCompileShader(iGlCreateShader2);
            GLES20.glGetShaderiv(iGlCreateShader2, 35713, iArr3, 0);
            if (iArr3[0] == 0) {
                GLES20.glGetShaderInfoLog(iGlCreateShader2);
                iGlCreateShader2 = 0;
            }
            if (iGlCreateShader2 != 0) {
                int iGlCreateProgram = GLES20.glCreateProgram();
                GLES20.glAttachShader(iGlCreateProgram, iGlCreateShader);
                GLES20.glAttachShader(iGlCreateProgram, iGlCreateShader2);
                GLES20.glLinkProgram(iGlCreateProgram);
                GLES20.glGetProgramiv(iGlCreateProgram, 35714, iArr, 0);
                if (iArr[0] > 0) {
                    GLES20.glDeleteShader(iGlCreateShader);
                    GLES20.glDeleteShader(iGlCreateShader2);
                    i = iGlCreateProgram;
                }
            }
        }
        this.d = i;
        this.e = GLES20.glGetAttribLocation(i, "position");
        this.f = GLES20.glGetUniformLocation(this.d, "inputImageTexture");
        this.g = GLES20.glGetAttribLocation(this.d, "inputTextureCoordinate");
        this.h = true;
    }

    public void b(int i, int i2) {
    }

    public final void c(Runnable runnable) {
        synchronized (this.a) {
            this.a.addLast(runnable);
        }
    }
}
