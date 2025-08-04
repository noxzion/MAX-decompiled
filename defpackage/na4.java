package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Gainmap;
import android.opengl.GLES20;
import android.opengl.GLUtils;
import android.opengl.Matrix;
import androidx.media3.common.VideoFrameProcessingException;
import androidx.media3.common.util.GlUtil$GlException;
import java.io.IOException;
import java.lang.reflect.Array;
import java.util.Arrays;
import java.util.List;

/* loaded from: classes.dex */
public final class na4 extends lh0 implements u65, q9c {
    public static final e8c v;
    public static final float[] w;
    public static final float[] x;
    public final k96 h;
    public final ws6 i;
    public final ws6 j;
    public final boolean k;
    public final float[][] l;
    public final float[][] m;
    public final float[] n;
    public final float[] o;
    public final float[] p;
    public e8c q;
    public Gainmap r;
    public int s;
    public boolean t;
    public boolean u;

    static {
        po5 po5Var = ws6.b;
        Object[] objArr = {new float[]{-1.0f, -1.0f, 0.0f, 1.0f}, new float[]{-1.0f, 1.0f, 0.0f, 1.0f}, new float[]{1.0f, 1.0f, 0.0f, 1.0f}, new float[]{1.0f, -1.0f, 0.0f, 1.0f}};
        e07.n(4, objArr);
        v = ws6.h(4, objArr);
        w = new float[]{1.0f, 1.0f, 1.0f, 0.0f, -0.1646f, 1.8814f, 1.4746f, -0.5714f, 0.0f};
        x = new float[]{1.1689f, 1.1689f, 1.1689f, 0.0f, -0.1881f, 2.1502f, 1.6853f, -0.653f, 0.0f};
    }

    public na4(k96 k96Var, ws6 ws6Var, ws6 ws6Var2, int i, boolean z) {
        super(z);
        this.h = k96Var;
        this.i = ws6Var;
        this.j = ws6Var2;
        this.k = z;
        int[] iArr = {ws6Var.size(), 16};
        Class cls = Float.TYPE;
        this.l = (float[][]) Array.newInstance((Class<?>) cls, iArr);
        this.m = (float[][]) Array.newInstance((Class<?>) cls, ws6Var2.size(), 16);
        this.n = gt0.k();
        this.o = gt0.k();
        this.p = new float[16];
        this.q = v;
        this.s = -1;
    }

    public static na4 h(Context context, e8c e8cVar, e8c e8cVar2, boolean z) {
        return new na4(j(context, "shaders/vertex_shader_transformation_es2.glsl", e8cVar2.isEmpty() ? "shaders/fragment_shader_copy_es2.glsl" : "shaders/fragment_shader_transformation_es2.glsl"), ws6.j(e8cVar), ws6.j(e8cVar2), 1, z);
    }

    public static na4 i(Context context, e8c e8cVar, List list, z23 z23Var, int i) {
        boolean zG = z23.g(z23Var);
        boolean z = i == 2;
        k96 k96VarJ = j(context, zG ? "shaders/vertex_shader_transformation_es3.glsl" : "shaders/vertex_shader_transformation_es2.glsl", zG ? "shaders/fragment_shader_oetf_es3.glsl" : z ? "shaders/fragment_shader_transformation_sdr_oetf_es2.glsl" : list.isEmpty() ? "shaders/fragment_shader_copy_es2.glsl" : "shaders/fragment_shader_transformation_es2.glsl");
        int i2 = z23Var.c;
        if (zG) {
            oyb.d(i2 == 7 || i2 == 6);
            k96VarJ.t(i2, "uOutputColorTransfer");
        } else if (z) {
            oyb.d(i2 == 3 || i2 == 10);
            k96VarJ.t(i2, "uOutputColorTransfer");
        }
        return new na4(k96VarJ, ws6.j(e8cVar), ws6.j(list), z23Var.c, zG);
    }

    public static k96 j(Context context, String str, String str2) {
        try {
            k96 k96Var = new k96(context, str, str2);
            k96Var.p("uTexTransformationMatrix", gt0.k());
            return k96Var;
        } catch (GlUtil$GlException | IOException e) {
            throw new VideoFrameProcessingException(e);
        }
    }

    public static na4 k(k96 k96Var, z23 z23Var, z23 z23Var2, int i, e8c e8cVar) {
        boolean zG = z23.g(z23Var);
        int i2 = z23Var.a;
        boolean z = (i2 == 1 || i2 == 2) && z23Var2.a == 6;
        int i3 = z23Var2.c;
        if (zG) {
            if (i3 == 3) {
                i3 = 10;
            }
            oyb.d(i3 == 1 || i3 == 10 || i3 == 6 || i3 == 7);
            k96Var.t(i3, "uOutputColorTransfer");
        } else if (z) {
            oyb.d(i3 == 1 || i3 == 6 || i3 == 7);
            k96Var.t(i3, "uOutputColorTransfer");
        } else {
            k96Var.t(i, "uSdrWorkingColorSpace");
            oyb.d(i3 == 3 || i3 == 1);
            k96Var.t(i3, "uOutputColorTransfer");
        }
        return new na4(k96Var, e8cVar, e8c.X, z23Var2.c, zG || z);
    }

    public static boolean n(float[][] fArr, float[][] fArr2) {
        boolean z = false;
        for (int i = 0; i < fArr.length; i++) {
            float[] fArr3 = fArr[i];
            float[] fArr4 = fArr2[i];
            if (!Arrays.equals(fArr3, fArr4)) {
                oyb.j("A 4x4 transformation matrix must have 16 elements", fArr4.length == 16);
                System.arraycopy(fArr4, 0, fArr3, 0, fArr4.length);
                z = true;
            }
        }
        return z;
    }

    @Override // defpackage.lh0
    public final void d(int i, long j) throws VideoFrameProcessingException {
        boolean z;
        k96 k96Var = this.h;
        ws6 ws6Var = this.j;
        int[] iArr = {ws6Var.size(), 16};
        int i2 = 0;
        Class cls = Float.TYPE;
        float[][] fArr = (float[][]) Array.newInstance((Class<?>) cls, iArr);
        if (ws6Var.size() > 0) {
            hr1.r(ws6Var.get(0));
            throw null;
        }
        boolean zN = n(this.m, fArr);
        float[] fArr2 = this.o;
        if (zN) {
            gt0.K(fArr2);
            if (ws6Var.size() > 0) {
                hr1.r(ws6Var.get(0));
                throw null;
            }
            z = true;
        } else {
            z = false;
        }
        ws6 ws6Var2 = this.i;
        float[][] fArr3 = (float[][]) Array.newInstance((Class<?>) cls, ws6Var2.size(), 16);
        for (int i3 = 0; i3 < ws6Var2.size(); i3++) {
            fArr3[i3] = ((uw7) ws6Var2.get(i3)).b(j);
        }
        float[][] fArr4 = this.l;
        boolean zN2 = n(fArr4, fArr3);
        float[] fArr5 = this.n;
        if (zN2) {
            gt0.K(fArr5);
            this.q = v;
            int length = fArr4.length;
            int i4 = 0;
            while (true) {
                float[] fArr6 = this.p;
                if (i4 >= length) {
                    int i5 = i2;
                    Matrix.invertM(fArr6, i5, fArr5, i5);
                    this.q = x87.H0(fArr6, this.q);
                    break;
                }
                float[] fArr7 = fArr4[i4];
                Matrix.multiplyMM(fArr6, 0, fArr7, 0, this.n, 0);
                System.arraycopy(fArr6, i2, fArr5, i2, fArr6.length);
                e8c e8cVarH0 = x87.H0(fArr7, this.q);
                oyb.c("A polygon must have at least 3 vertices.", e8cVarH0.size() >= 3);
                ts6 ts6Var = new ts6();
                ts6Var.f(e8cVarH0);
                float[][] fArr8 = x87.b;
                int i6 = 0;
                while (i6 < 6) {
                    float[] fArr9 = fArr8[i6];
                    e8c e8cVarJ = ts6Var.j();
                    ts6 ts6Var2 = new ts6();
                    for (int i7 = 0; i7 < e8cVarJ.size(); i7++) {
                        float[] fArr10 = (float[]) e8cVarJ.get(i7);
                        float[] fArr11 = (float[]) e8cVarJ.get(((e8cVarJ.size() + i7) - 1) % e8cVarJ.size());
                        if (x87.j0(fArr10, fArr9)) {
                            if (!x87.j0(fArr11, fArr9)) {
                                float[] fArrG = x87.g(fArr9, fArr9, fArr11, fArr10);
                                if (!Arrays.equals(fArr10, fArrG)) {
                                    ts6Var2.d(fArrG);
                                }
                            }
                            ts6Var2.d(fArr10);
                        } else if (x87.j0(fArr11, fArr9)) {
                            float[] fArrG2 = x87.g(fArr9, fArr9, fArr11, fArr10);
                            if (!Arrays.equals(fArr11, fArrG2)) {
                                ts6Var2.d(fArrG2);
                            }
                        }
                    }
                    i6++;
                    ts6Var = ts6Var2;
                }
                e8c e8cVarJ2 = ts6Var.j();
                this.q = e8cVarJ2;
                if (e8cVarJ2.size() < 3) {
                    break;
                }
                i4++;
                i2 = 0;
            }
            i2 = 1;
        }
        boolean z2 = z || i2 != 0;
        if (this.q.size() < 3) {
            return;
        }
        if (this.t && !z2 && this.u) {
            return;
        }
        try {
            k96Var.w();
            m();
            k96Var.u(i, 0, "uTexSampler");
            k96Var.p("uTransformationMatrix", fArr5);
            k96Var.q(fArr2);
            k96Var.n(gt0.o(this.q));
            k96Var.h();
            GLES20.glDrawArrays(6, 0, this.q.size());
            gt0.g();
            this.u = true;
        } catch (GlUtil$GlException e) {
            throw new VideoFrameProcessingException(e);
        }
    }

    public final void l(Gainmap gainmap) throws GlUtil$GlException {
        if (this.k) {
            Gainmap gainmap2 = this.r;
            if (gainmap2 != null && gainmap2.getGamma() == gainmap.getGamma() && gainmap2.getRatioMax() == gainmap.getRatioMax() && gainmap2.getRatioMin() == gainmap.getRatioMin() && gainmap2.getEpsilonHdr() == gainmap.getEpsilonHdr() && gainmap2.getEpsilonSdr() == gainmap.getEpsilonSdr() && gainmap2.getDisplayRatioForFullHdr() == gainmap.getDisplayRatioForFullHdr() && gainmap2.getMinDisplayRatioForHdrTransition() == gainmap.getMinDisplayRatioForHdrTransition() && gainmap2.getGainmapContents() == gainmap.getGainmapContents() && gainmap2.getGainmapContents().getGenerationId() == gainmap.getGainmapContents().getGenerationId()) {
                return;
            }
            this.u = false;
            this.r = gainmap;
            int i = this.s;
            if (i != -1) {
                Bitmap gainmapContents = gainmap.getGainmapContents();
                gt0.d(gainmapContents.getWidth(), gainmapContents.getHeight());
                gt0.e(3553, i, 9729);
                GLUtils.texImage2D(3553, 0, gainmapContents, 0);
                gt0.g();
                return;
            }
            Bitmap gainmapContents2 = gainmap.getGainmapContents();
            int[] iArr = new int[1];
            GLES20.glGenTextures(1, iArr, 0);
            gt0.g();
            int i2 = iArr[0];
            gt0.d(gainmapContents2.getWidth(), gainmapContents2.getHeight());
            gt0.e(3553, i2, 9729);
            GLUtils.texImage2D(3553, 0, gainmapContents2, 0);
            gt0.g();
            this.s = i2;
        }
    }

    public final void m() throws GlUtil$GlException {
        if (this.r == null) {
            return;
        }
        if (oze.a < 34) {
            throw new IllegalStateException("Gainmaps not supported under API 34.");
        }
        int i = this.s;
        k96 k96Var = this.h;
        k96Var.u(i, 1, "uGainmapTexSampler");
        Gainmap gainmap = this.r;
        int i2 = gainmap.getGainmapContents().getConfig() == Bitmap.Config.ALPHA_8 ? 1 : 0;
        float[] gamma = gainmap.getGamma();
        int i3 = (gamma[0] == 1.0f && gamma[1] == 1.0f && gamma[2] == 1.0f) ? 1 : 0;
        int i4 = (udd.e(gamma) && udd.e(gainmap.getRatioMax()) && udd.e(gainmap.getRatioMin())) ? 1 : 0;
        k96Var.t(i2, "uGainmapIsAlpha");
        k96Var.t(i3, "uNoGamma");
        k96Var.t(i4, "uSingleChannel");
        float[] ratioMin = gainmap.getRatioMin();
        k96Var.p("uLogRatioMin", new float[]{(float) Math.log(ratioMin[0]), (float) Math.log(ratioMin[1]), (float) Math.log(ratioMin[2])});
        float[] ratioMax = gainmap.getRatioMax();
        k96Var.p("uLogRatioMax", new float[]{(float) Math.log(ratioMax[0]), (float) Math.log(ratioMax[1]), (float) Math.log(ratioMax[2])});
        k96Var.p("uEpsilonSdr", gainmap.getEpsilonSdr());
        k96Var.p("uEpsilonHdr", gainmap.getEpsilonHdr());
        k96Var.p("uGainmapGamma", gamma);
        k96Var.o("uDisplayRatioHdr", gainmap.getDisplayRatioForFullHdr());
        k96Var.o("uDisplayRatioSdr", gainmap.getMinDisplayRatioForHdrTransition());
        gt0.g();
    }

    @Override // defpackage.o96
    public final void release() {
        try {
            this.a.d();
            try {
                GLES20.glDeleteProgram(this.h.a);
                gt0.g();
                int i = this.s;
                if (i != -1) {
                    GLES20.glDeleteTextures(1, new int[]{i}, 0);
                    gt0.g();
                }
            } catch (GlUtil$GlException e) {
                throw new VideoFrameProcessingException(e);
            }
        } catch (GlUtil$GlException e2) {
            throw new VideoFrameProcessingException(e2);
        }
    }
}
