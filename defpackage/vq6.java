package defpackage;

import android.graphics.Bitmap;
import java.io.FileOutputStream;
import java.io.IOException;

/* loaded from: classes2.dex */
public final class vq6 extends sg0 {
    public final /* synthetic */ int a = 0;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public vq6(zv1 zv1Var, g0 g0Var, r8c r8cVar) {
        this.b = zv1Var;
        this.c = g0Var;
        this.d = r8cVar;
    }

    @Override // defpackage.gh0, defpackage.zz3
    public void d() {
        switch (this.a) {
            case 1:
                yv1 yv1Var = (yv1) this.b;
                if (yv1Var.isActive()) {
                    yv1Var.cancel(new Throwable("Cancelled with fresco pipeline"));
                    break;
                }
                break;
        }
    }

    @Override // defpackage.gh0
    public final void e(g0 g0Var) {
        switch (this.a) {
            case 0:
                ((xq6) this.d).b((wq6) this.b);
                break;
            default:
                yv1 yv1Var = (yv1) this.b;
                if (yv1Var.isActive()) {
                    yv1Var.resumeWith(null);
                    break;
                }
                break;
        }
    }

    @Override // defpackage.sg0
    public final void g(Bitmap bitmap) throws Throwable {
        Object obj = this.d;
        FileOutputStream fileOutputStream = null;
        Object obj2 = this.c;
        Object obj3 = this.b;
        switch (this.a) {
            case 0:
                wq6 wq6Var = (wq6) obj3;
                xq6 xq6Var = (xq6) obj;
                if (bitmap == null) {
                    udd.s("xq6", "onNewResultImpl: bitmap is null in shareWebpImage", null);
                    xq6Var.b(wq6Var);
                    return;
                }
                try {
                    String absolutePath = ((bf5) obj2).a("png").getAbsolutePath();
                    Bitmap.CompressFormat compressFormat = Bitmap.CompressFormat.PNG;
                    xq6Var.getClass();
                    try {
                        try {
                            FileOutputStream fileOutputStream2 = new FileOutputStream(absolutePath);
                            try {
                                bitmap.compress(compressFormat, 100, fileOutputStream2);
                                ete.n(fileOutputStream2);
                                if (wq6Var != null) {
                                    xq6Var.c(new zo5(wq6Var, 6, absolutePath));
                                    return;
                                }
                                return;
                            } catch (IOException e) {
                                e = e;
                                udd.s("xq6", "saveBitmap failure!", e);
                                throw e;
                            } catch (Throwable th) {
                                th = th;
                                fileOutputStream = fileOutputStream2;
                                ete.n(fileOutputStream);
                                throw th;
                            }
                        } catch (IOException e2) {
                            e = e2;
                        }
                    } catch (Throwable th2) {
                        th = th2;
                    }
                } catch (Exception e3) {
                    udd.s("xq6", "onNewResultImpl: failed to save webp image", e3);
                    xq6Var.b(wq6Var);
                    return;
                }
            default:
                yv1 yv1Var = (yv1) obj3;
                if (!yv1Var.isActive()) {
                    if (bitmap != null) {
                        bitmap.recycle();
                        return;
                    }
                    return;
                } else if (!((g0) obj2).h()) {
                    if (bitmap != null) {
                        bitmap.recycle();
                    }
                    yv1Var.resumeWith(null);
                    return;
                } else if (bitmap == null) {
                    yv1Var.resumeWith(null);
                    return;
                } else {
                    uy5 uy5Var = ((r8c) obj).c;
                    yv1Var.resumeWith(new vy5(uy5Var.b, uy5Var.c, bitmap));
                    return;
                }
        }
    }

    public vq6(xq6 xq6Var, wq6 wq6Var, bf5 bf5Var) {
        this.d = xq6Var;
        this.b = wq6Var;
        this.c = bf5Var;
    }
}
