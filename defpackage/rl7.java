package defpackage;

import android.graphics.Bitmap;
import android.media.ThumbnailUtils;
import android.net.Uri;
import android.os.CancellationSignal;
import android.util.Size;
import com.facebook.fresco.middleware.HasExtraData;
import com.facebook.imagepipeline.image.CloseableStaticBitmap;
import java.io.File;
import java.io.IOException;
import java.util.Map;

/* loaded from: classes.dex */
public final class rl7 extends mrd {
    public final /* synthetic */ c5b Y;
    public final /* synthetic */ z4b Z;
    public final /* synthetic */ tr6 w0;
    public final /* synthetic */ CancellationSignal x0;
    public final /* synthetic */ sl7 y0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public rl7(sl7 sl7Var, ah0 ah0Var, c5b c5bVar, z4b z4bVar, c5b c5bVar2, z4b z4bVar2, tr6 tr6Var, CancellationSignal cancellationSignal) {
        super(ah0Var, c5bVar, z4bVar, "LocalThumbnailBitmapSdk29Producer");
        this.y0 = sl7Var;
        this.Y = c5bVar2;
        this.Z = z4bVar2;
        this.w0 = tr6Var;
        this.x0 = cancellationSignal;
    }

    @Override // defpackage.mrd
    public final void b(Object obj) {
        e13.S((e13) obj);
    }

    @Override // defpackage.mrd
    public final Map c(Object obj) {
        return at6.a("createdThumbnail", String.valueOf(((e13) obj) != null));
    }

    @Override // defpackage.mrd
    public final Object d() throws IOException {
        String strA;
        Bitmap bitmapLoadThumbnail;
        sl7 sl7Var = this.y0;
        tr6 tr6Var = this.w0;
        hbc hbcVar = tr6Var.i;
        int i = hbcVar != null ? hbcVar.a : 2048;
        Uri uri = tr6Var.b;
        Size size = new Size(i, hbcVar != null ? hbcVar.b : 2048);
        try {
            sl7Var.getClass();
            strA = fye.a(sl7Var.c, uri);
        } catch (IllegalArgumentException unused) {
            strA = null;
        }
        CancellationSignal cancellationSignal = this.x0;
        if (strA != null) {
            String strA2 = sh8.a(strA);
            bitmapLoadThumbnail = strA2 != null ? p0e.Q(strA2, "video/", false) : false ? ThumbnailUtils.createVideoThumbnail(new File(strA), size, cancellationSignal) : ThumbnailUtils.createImageThumbnail(new File(strA), size, cancellationSignal);
        } else {
            bitmapLoadThumbnail = null;
        }
        if (bitmapLoadThumbnail == null) {
            bitmapLoadThumbnail = sl7Var.c.loadThumbnail(uri, size, cancellationSignal);
        }
        if (bitmapLoadThumbnail == null) {
            return null;
        }
        CloseableStaticBitmap closeableStaticBitmapOf = CloseableStaticBitmap.of(bitmapLoadThumbnail, smc.j(), et6.d, 0);
        ji0 ji0Var = (ji0) this.Z;
        ji0Var.putExtra(HasExtraData.KEY_IMAGE_FORMAT, "thumbnail");
        closeableStaticBitmapOf.putExtras(ji0Var.Y);
        return e13.o0(closeableStaticBitmapOf);
    }

    @Override // defpackage.mrd
    public final void e() {
        super.e();
        this.x0.cancel();
    }

    @Override // defpackage.mrd
    public final void f(Exception exc) {
        super.f(exc);
        c5b c5bVar = this.Y;
        z4b z4bVar = this.Z;
        c5bVar.e(z4bVar, "LocalThumbnailBitmapSdk29Producer", false);
        ((ji0) z4bVar).h("local", "thumbnail_bitmap");
    }

    @Override // defpackage.mrd
    public final void g(Object obj) {
        e13 e13Var = (e13) obj;
        super.g(e13Var);
        boolean z = e13Var != null;
        c5b c5bVar = this.Y;
        z4b z4bVar = this.Z;
        c5bVar.e(z4bVar, "LocalThumbnailBitmapSdk29Producer", z);
        ((ji0) z4bVar).h("local", "thumbnail_bitmap");
    }
}
