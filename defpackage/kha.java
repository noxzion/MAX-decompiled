package defpackage;

import android.graphics.SurfaceTexture;
import android.opengl.GLES20;
import android.view.Surface;

/* loaded from: classes2.dex */
public final class kha implements SurfaceTexture.OnFrameAvailableListener {
    public hhe X;
    public SurfaceTexture a;
    public Surface b;
    public final Object c = new Object();
    public boolean o;

    public kha() {
        int iC;
        int iGlCreateProgram;
        hhe hheVar = new hhe(1.0f, true);
        this.X = hheVar;
        int iC2 = hhe.c(35633, "uniform mat4 uMVPMatrix;\nuniform mat4 uSTMatrix;\nattribute vec4 aPosition;\nattribute vec4 aTextureCoord;\nvarying vec2 vTextureCoord;\nvoid main() {\n  gl_Position = uMVPMatrix * aPosition;\n  vTextureCoord = (uSTMatrix * aTextureCoord).xy;\n}\n");
        if (iC2 == 0 || (iC = hhe.c(35632, "#extension GL_OES_EGL_image_external : require\nprecision mediump float;\nvarying vec2 vTextureCoord;\nuniform samplerExternalOES sTexture;\nvoid main() {\n  gl_FragColor = texture2D(sTexture, vTextureCoord);\n}\n")) == 0) {
            iGlCreateProgram = 0;
        } else {
            iGlCreateProgram = GLES20.glCreateProgram();
            hhe.a("glCreateProgram");
            GLES20.glAttachShader(iGlCreateProgram, iC2);
            hhe.a("glAttachShader");
            GLES20.glAttachShader(iGlCreateProgram, iC);
            hhe.a("glAttachShader");
            GLES20.glLinkProgram(iGlCreateProgram);
            int[] iArr = new int[1];
            GLES20.glGetProgramiv(iGlCreateProgram, 35714, iArr, 0);
            if (iArr[0] != 1) {
                GLES20.glGetProgramInfoLog(iGlCreateProgram);
                GLES20.glDeleteProgram(iGlCreateProgram);
                iGlCreateProgram = 0;
            }
        }
        hheVar.i = iGlCreateProgram;
        if (iGlCreateProgram == 0) {
            throw new RuntimeException("failed creating program");
        }
        hheVar.m = GLES20.glGetAttribLocation(iGlCreateProgram, "aPosition");
        hhe.a("glGetAttribLocation aPosition");
        if (hheVar.m == -1) {
            throw new RuntimeException("Could not get attrib location for aPosition");
        }
        hheVar.n = GLES20.glGetAttribLocation(hheVar.i, byf.VERTEX_SHADER_ATTR_TEXTURE_COORDINATES);
        hhe.a("glGetAttribLocation aTextureCoord");
        if (hheVar.n == -1) {
            throw new RuntimeException("Could not get attrib location for aTextureCoord");
        }
        hheVar.k = GLES20.glGetUniformLocation(hheVar.i, "uMVPMatrix");
        hhe.a("glGetUniformLocation uMVPMatrix");
        if (hheVar.k == -1) {
            throw new RuntimeException("Could not get attrib location for uMVPMatrix");
        }
        hheVar.l = GLES20.glGetUniformLocation(hheVar.i, "uSTMatrix");
        hhe.a("glGetUniformLocation uSTMatrix");
        if (hheVar.l == -1) {
            throw new RuntimeException("Could not get attrib location for uSTMatrix");
        }
        int[] iArr2 = new int[1];
        GLES20.glGenTextures(1, iArr2, 0);
        int i = iArr2[0];
        hheVar.j = i;
        GLES20.glBindTexture(36197, i);
        hhe.a("glBindTexture mTextureID");
        GLES20.glTexParameterf(36197, 10241, 9728.0f);
        GLES20.glTexParameterf(36197, 10240, 9729.0f);
        GLES20.glTexParameteri(36197, 10242, 33071);
        GLES20.glTexParameteri(36197, 10243, 33071);
        hhe.a("glTexParameter");
        SurfaceTexture surfaceTexture = new SurfaceTexture(this.X.j);
        this.a = surfaceTexture;
        surfaceTexture.setOnFrameAvailableListener(this);
        this.b = new Surface(this.a);
    }

    public final void a() {
        this.b.release();
        this.X = null;
        this.b = null;
        this.a = null;
    }

    @Override // android.graphics.SurfaceTexture.OnFrameAvailableListener
    public final void onFrameAvailable(SurfaceTexture surfaceTexture) {
        synchronized (this.c) {
            try {
                if (this.o) {
                    throw new RuntimeException("mFrameAvailable already set, frame could be dropped");
                }
                this.o = true;
                this.c.notifyAll();
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
