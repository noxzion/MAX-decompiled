package defpackage;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.BitmapRegionDecoder;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.RectF;
import android.os.Build;
import android.util.Size;
import androidx.camera.core.ImageCaptureException;
import androidx.camera.core.ImageProcessingUtil;
import androidx.camera.core.internal.compat.quirk.IncorrectJpegMetadataQuirk;
import androidx.camera.core.internal.compat.quirk.LowMemoryQuirk;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.Objects;
import java.util.concurrent.Executor;

/* loaded from: classes.dex */
public final class r4b {
    public final Executor a;
    public ia0 b;
    public m54 c;
    public x3a d;
    public m54 e;
    public zl3 f;
    public qr4 g;
    public m54 h;
    public xhd i;
    public final xe6 j;
    public final boolean k;

    public r4b(Executor executor) {
        xe6 xe6Var = wf4.a;
        if (wf4.a.j(LowMemoryQuirk.class) != null) {
            this.a = new ryc(executor);
        } else {
            this.a = executor;
        }
        this.j = xe6Var;
        this.k = xe6Var.i(IncorrectJpegMetadataQuirk.class);
    }

    public final ea0 a(ea0 ea0Var, int i) throws ImageCaptureException, IOException {
        e07.p(null, am7.u(ea0Var.c));
        this.f.getClass();
        byte[] bArr = (byte[]) ea0Var.a;
        try {
            BitmapRegionDecoder bitmapRegionDecoderNewInstance = BitmapRegionDecoder.newInstance(bArr, 0, bArr.length, false);
            BitmapFactory.Options options = new BitmapFactory.Options();
            Bitmap bitmapDecodeRegion = bitmapRegionDecoderNewInstance.decodeRegion(ea0Var.e, options);
            i25 i25Var = ea0Var.b;
            Objects.requireNonNull(i25Var);
            Rect rect = new Rect(0, 0, bitmapDecodeRegion.getWidth(), bitmapDecodeRegion.getHeight());
            RectF rectF = hqe.a;
            Matrix matrix = new Matrix(ea0Var.g);
            matrix.postTranslate(-r3.left, -r3.top);
            Size size = new Size(bitmapDecodeRegion.getWidth(), bitmapDecodeRegion.getHeight());
            ws1 ws1Var = ea0Var.h;
            if (ws1Var == null) {
                throw new NullPointerException("Null cameraCaptureResult");
            }
            this.e.getClass();
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            bitmapDecodeRegion.compress(Bitmap.CompressFormat.JPEG, i, byteArrayOutputStream);
            byte[] byteArray = byteArrayOutputStream.toByteArray();
            Objects.requireNonNull(i25Var);
            return new ea0(byteArray, i25Var, (Build.VERSION.SDK_INT < 34 || !km0.d(bitmapDecodeRegion)) ? 256 : 4101, size, rect, ea0Var.f, matrix, ws1Var);
        } catch (IOException e) {
            throw new ImageCaptureException("Failed to decode JPEG.", e);
        }
    }

    public final lr6 b(ja0 ja0Var) {
        s4b s4bVar = ja0Var.a;
        ea0 ea0Var = (ea0) this.c.e(ja0Var);
        if ((ea0Var.c == 35 || this.k) && this.b.d == 256) {
            ea0 ea0Var2 = (ea0) this.d.j(new p90(ea0Var, s4bVar.d));
            this.h.getClass();
            Size size = ea0Var2.d;
            yic yicVar = new yic(x87.n(size.getWidth(), size.getHeight(), 256, 2));
            lr6 lr6VarA = ImageProcessingUtil.a(yicVar, (byte[]) ea0Var2.a);
            yicVar.a();
            Objects.requireNonNull(lr6VarA);
            i25 i25Var = ea0Var2.b;
            Objects.requireNonNull(i25Var);
            qw5 qw5Var = (qw5) lr6VarA;
            Size size2 = new Size(qw5Var.getWidth(), qw5Var.getHeight());
            qw5Var.k0();
            ea0Var = new ea0(lr6VarA, i25Var, qw5Var.k0(), size2, ea0Var2.e, ea0Var2.f, ea0Var2.g, ea0Var2.h);
        }
        this.g.getClass();
        lr6 lr6Var = (lr6) ea0Var.a;
        c4d c4dVar = new c4d(lr6Var, ea0Var.d, new q90(lr6Var.getImageInfo().e(), lr6Var.getImageInfo().getTimestamp(), ea0Var.f, ea0Var.g));
        c4dVar.d(ea0Var.e);
        return c4dVar;
    }
}
